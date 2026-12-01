# 原生层（ZeckNative.dll）

> **语言 / Language:** 中文 | [English](README_EN.md)

Windows x64 的 JNI / JVMTI 桥接层。它只做四件事：**注入、附着 JVM、挂载 Java 载荷、
提供原生方法**。所有游戏逻辑都在 Java 层，这层不含任何模块实现。

```
injector.exe ──manual map / LoadLibraryW──▶ 游戏进程
                                              │
                        DllMain → 引导线程 ────┤
                                              │
              等 jvm.dll → JNI_GetCreatedJavaVMs
                                              │
                       AttachCurrentThreadAsDaemon → JVMTI
                                              │
                  按线程名取 ClassLoader → 挂载载荷 JAR
                                              │
                        RegisterNatives → NativeBridge.start()
```

## 文件

| 文件 | 职责 |
| --- | --- |
| `injector.c` | 进程枚举、x64 校验、远程注入、内嵌 DLL 解压 |
| `injector_main.c` | 独立控制台入口（把参数裁掉 exe 名后交给 `console_main`） |
| `reflective_loader.c` / `manual_map.h` | 手工映射：节映射、重定位、导入解析、调用入口 |
| `dllmain.c` | 引导线程：等 JVM、附着、找 ClassLoader、挂 JAR、注册原生方法 |
| `native_bridge.c` | JVMTI 类转换引擎 + 9 个原生方法 + Win32 窗口子类化 |
| `loader_bootstrap.c` | 进程内握手对象（单实例、进度上报） |
| `compat/msvc_secure.h` | MinGW 下补齐 MSVC 安全 CRT 函数，`-include` 强制包含 |
| `loader_gui/` | GDI+ 自绘加载器（仅 MSVC 路径构建） |

## 桥接接口

Java 侧 `gg.zeck.runtime.NativeBridge` 声明并由 `RegisterNatives` 注册的 9 个方法：

```text
scb(Class, byte[]) : int          提交类字节（自定义 ClassLoader 定义）
smd(int, int) : void              设置映射元数据
gks(int) : short                  取短整型常量
gkn(long) : String                取字符串常量
mvk(int, int) : int               取映射键值
gcb(Class) : byte[]               取类的当前字节
gfb(String) : byte[]              按名字取资源字节
trs(int) : void                   加载进度上报
inv(Method, Object, Object[]) : Object   反射调用
```

载荷里还有若干 native 声明是样本未注册的，这里**注册为安全占位桩**而不是臆造实现，
避免 `UnsatisfiedLinkError`。

## 挂载 Java 载荷的分支

挂载失败是注入失败最常见的原因，核心约束是**类身份一致**：被转换的游戏字节码里插入的回调
必须是同一个 ClassLoader 里的类，否则 `NoClassDefFoundError`。`dllmain.c` 的
`add_jar_to_loader` 按运行时依次尝试：

1. **Vanilla** — `URLClassLoader.addURL` 追加到系统 ClassLoader 的搜索路径
2. **Forge / NeoForge** — 优先 `delegatedClassLoader`，其次在 `ModuleClassLoader` 上装
   `packageToParentLoader` 包路由
3. **Fabric** — 用 Fabric Launcher API 加入 Knot 目标 ClassLoader
4. **兜底** — `AddToSystemClassLoaderSearch`，再不行建 child loader

找 ClassLoader 不走"猜类名"，而是 JVMTI `GetAllThreads` 遍历，命中线程名
`Client thread` / `Render thread` 就取它的 `context_class_loader`——比反射猜
`net/minecraft/client/Minecraft` 稳得多。

## 类转换

`native_bridge.c` 安装 `ClassFileLoadHook`，对指定类做字节码改写后回填；需要重新加载的类走
`RetransformClasses`。改写目标是往游戏方法里插事件回调，具体改哪个类、怎么插由 Java 层
`gg.zeck.mapping` 下的 `MappingTask` 决定，原生层只负责执行。

Badlion 1.8.9 会在类重定义后重跑自己的转换器，桥接层为此保留了含 `gg/zeck/` 回调的成功
定义，并在同一类被重新转换时再次提供。

## 构建

### MinGW（无需 MSVC / CMake）

在 Git Bash 中：

```bash
export ZECK_JAVA_HOME="D:/path/to/jdk8"   # 需含 jni.h 与 jvmti.h（JDK，不是 JRE）
bash build_mingw.sh all                   # all | injector | dll | clean
```

产物在 `build/mingw/`。要内嵌 Java 载荷：

```bash
export ZECK_PRODUCT_JAR="build/libs/<载荷>.jar"
bash build_mingw.sh dll
```

注意事项：

- 本工具链**没有** `MINGW_HAS_SECURE_API`，`_snwprintf_s` 等一律不可用，靠
  `compat/msvc_secure.h` 补齐；该头在 `_MSC_VER` 下编译为空，两边可共用同一份源码
- 所有目标静态链接（`-static -static-libgcc`），避免往目标进程塞 MinGW 运行时 DLL
- `reflective_loader.c` 用 `-fno-stack-protector` 单独编译：它在自己的导入解析完成前就在运行
- `_wfopen_s` 的 `ccs=UTF-8` 是 MSVC 专有扩展，MinGW 会忽略，日志编码可能不同

### MSVC + CMake

```powershell
cmake -S native -B build/native -A x64 `
  -DZECK_JAVA_HOME="C:\Program Files\Java\jdk1.8.0_301" `
  -DZECK_PRODUCT_JAR="build\libs\<载荷>.jar" `
  -DZECK_VERSION=4.21.62
cmake --build build/native --config Release
```

产物写入 `build/native/dist`：

- `ZeckNative.dll` —— 以 `RCDATA` 资源内含 Java 载荷
- `Zeck-v<版本>.exe` —— 单文件 GUI 加载器（内嵌上面的 DLL）

原生组件测试：`ctest --test-dir build/native -C Release --output-on-failure`

## 注入

```powershell
Zeck-v<版本>.exe            # GUI 加载器，选进程注入
Zeck-v<版本>.exe -nogui <pid>
Zeck-v<版本>.exe -nogui     # 自动刷新的进程选择器
```

GUI 模式优先加载 exe 旁的外部 `ZeckNative.dll`，没有时解压内嵌副本；控制台模式始终用内嵌副本，
解压到 `<exe>\.zeckclient\ZeckRecovery\ZeckNative-<pid>.dll` 再注入。

注入器只对 x64 目标生效（`IsWow64Process2` 判定），非 x64 直接拒绝。加载后 DLL 在独立线程里
等待 JVM 与游戏主线程——**绝不在 `DllMain` 里做这些事**，loader lock 会死锁。

日志：`.zeckclient\log\zeck-native-<pid>-<时间戳>.log`
