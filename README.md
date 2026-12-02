# ZeckClient

> **语言 / Language:** 中文 | [English](README_EN.md)

Minecraft Java 版的 Windows x64 外部客户端，DLL 注入式。Java 层承载模块、渲染与事件总线，
原生层负责进程注入、JVM 附着与 JVMTI 字节码改写。

本仓库是个人学习用途的分支：代码库起源于一份公开的 Vape 4.21 恢复工程，现已完成品牌化重构
（包名 `gg.zeck`、产物名 `Zeck*`、资源与文档全部重写）。原生层另有一版不依赖 MSVC 的
MinGW 构建脚本，见[构建原生层](#构建原生层)。

## 适用范围

本项目用于软件注入技术的学习与自有环境测试：

- 仅在你自己拥有、并获准测试的隔离实例上使用
- 使用前请自行确认当地法律、游戏许可协议与目标服务器的规则
- 公开服务器使用外挂违反服务器规则，有封号风险，与本项目无关

本仓库不是任何商业客户端的官方源码、原始发布包或签名产物，也不保证与原产品行为一致。

## 主要产物

| 文件 | 说明 |
| --- | --- |
| `Zeck-v<版本>.exe` | GUI 单文件加载器（内嵌完整 DLL 与 Java 载荷 + 图标） |
| `ZeckNative.dll` | 可选的独立原生层，放在 exe 旁时会优先于内嵌副本被加载 |

**可选外部 DLL**：exe 旁放置 `ZeckNative.dll` 时**优先加载外部 DLL**（便于单独替换原生层）；
没有外部 DLL 时自动解压内嵌副本，因此整包只带一个文件也能用。

**使用方式**：

- 双击运行 → GUI 界面（窗口标题「Zeck v4」），选择 Minecraft 进程注入，无需登录
- 命令行注入器：`Zeck-v<版本>.exe -nogui [pid]` —— 不带 pid 时弹出进程选择器，带 pid 直接注入
- 注入完成后游戏中按 右Shift（默认）打开功能界面

## 特性

**GUI 加载器**

- GDI+ 自绘界面（全中文）：进程选择 / 注入进度 / 加载完成
- 无登录页：启动即选进程注入
- **支持加载外部 DLL**：exe 旁存在 `ZeckNative.dll` 时优先注入，否则解压内嵌副本
- 窗口标题「Zeck v4」，图标与产品一致
- 落盘全部收拢进 exe 旁隐藏的 `.zeckclient` 目录（解压的 DLL/JAR、日志、配置、服务数据、纹理缓存）

**注入方式**

- 默认使用 **manual map（内存手工映射）**：注入器把 DLL 内容写入目标进程并自行完成节映射、
  重定位、导入解析与节权限设置，再调用入口点，**不经过 `LoadLibrary`**——因此在目标进程的
  模块表里看不到本 DLL（Process Explorer、`EnumProcessModules` 均枚举不到），也不产生
  image-load 类加载痕迹
- **失败自动回退**：手工映射任一步失败即退回 `CreateRemoteThread` + `LoadLibraryW`，
  可用性优先；两种方式加载的是同一份 DLL，功能与性能一致
- 可与编译期类名混淆叠加使用（自行编译时默认开启）：注入痕迹 + 随机类名；发布包不混淆

**动态模糊（MotionBlur）**

- **HUD 模块「动态模糊」**（显示/Game 分组，与方块彩色边框同区域）：帧混合后处理，
  按视角移动产生残影拖尾
- 可调项：模糊强度（默认 5，×2 强度，上限 0.95）、速度自适应、柔和模糊、帧率调制、
  灰度拖影、菜单 / 游戏菜单中是否生效
- 支持 **1.17+ 至 26.1** 的 Vanilla / Forge / NeoForge / Fabric 运行时（26.2 无帧末钩子，暂不支持）
- 渲染时机经专门适配：在 `RenderTarget.blitToScreen` 出口（画面已呈现、swap 前）执行，
  并同步 `GlStateManager` 缓存，避免字体/贴图采样错乱

**功能集成**

- 内嵌本地服务（HTTP 8080 + TCP 8091），游戏内自动后台启动：
  - 账号 / 设置 / 配置档 / 好友 / 小队 / 位置共享等在线功能本地跑通
  - 服务数据存于 `.zeckclient\zeck-service.json`，与本地配置 `.zeckclient\config.json` 分离
  - 端口占用自动向上探测空闲端口；启动失败静默降级，不影响游戏
  - 支持环境变量配置，见[内嵌服务配置](#内嵌服务配置)

**本地化**

- 语言包 2600+ 键，模块名、值名、提示、教程、确认框、药水与物品名全覆盖
- 默认中文；语言选项为「中文 / English」
- 模块搜索同时匹配英文名与中文名

**字体与显示**

- `noto.ttf` 为覆盖全部翻译字符的 Noto Sans SC 静态子集（SemiBold 600 字重）
- 注入器控制台启用 UTF-8 输出

**工程与稳定性**

- 1.21.0+ / 26.x 渲染管线适配（`blitToScreen` 帧末钩子），后处理可跨版本工作
- 版本探测区分 Vanilla / Forge / NeoForge / Fabric，避免旧版 Fabric 误判
- 配置本地持久化：模块设置、配置档、好友、框架位置保存至 `.zeckclient\config.json`
- 原生与 Java 日志统一到 `.zeckclient\log\`，每次注入生成独立日志文件
- 单文件注入器：`Zeck-v<版本>.exe` 内嵌完整 DLL 与 Java 载荷

## 脚本扩展

客户端内嵌 Mozilla Rhino 1.7.15（重定位到 `gg.zeck.shaded.org.mozilla`，解释执行、不生成字节码），
可从 `.zeckclient\scripts\` 加载自定义模块脚本：

```text
.zeckclient/
  scripts/
    example.json      模块描述（必需）
    example.js        脚本入口（默认与 json 同名，可用 main 指定）
    mylib.js          其他脚本，用 load("mylib.js") 引入
    data/             storage 持久化数据（每个脚本一个 json）
  extension.log       脚本加载 / 运行 / 报错日志
```

- 首次启动自动生成 `example.json` + `example.js` 示例
- 脚本能力：读写模块与设置项（含颜色、快捷键）、玩家与实体查询（含实体 `id`）、屏幕绘制、
  `inv` 完整物品栏（41 格：热栏 / 背包 / 装备 / 副手，可查、可切、可装备）、
  `world`（时间 / 方块）、`attack()` / `swing()` / `useItem()` / `util.*`，以及
  `onEnable` / `onDisable` / `onTick` / `onRender2D` / `onKeyPress` / `onChat` / `onAttack` /
  `onMove` / `onWorldChange` / `onPacketSend` / `onPacketReceive` 回调、`storage` 持久化、
  `after()` 定时器、`load()` 多文件
- 内置**脚本控制台**：临时执行任意 JS 表达式、翻历史、打印结果；带指令预算防死循环
- 「重新加载脚本」模块可热重载：重新编译已有脚本、注册新增 json、禁用已删除 json 对应的模块
- 脚本出错会在游戏内弹提示，并写入 `.zeckclient\extension.log`

完整开发文档（JSON 字段、全部 API、示例、版本白名单、限制与安全）见
[`docs/scripting.md`](docs/scripting.md)。

> ⚠️ **安全警告：脚本没有沙箱。** 当前使用 Rhino 的完整标准对象集加载脚本，脚本可以访问
> `Packages.java.*`，等价于在 Minecraft 进程（即你当前 Windows 用户权限）里执行任意 Java 代码——
> 起进程、读写任意文件、加载原生库等。**只运行你自己写的或完全信任的脚本**；从网络下载的第三方
> 脚本等同于运行来源不明的程序。

## Minecraft 兼容性

| Minecraft | Vanilla | Forge | Fabric |
| --- | :---: | :---: | :---: |
| 1.7.10 | ✓ | ✓ | - |
| 1.8.9 | ✓ | ✓ | - |
| 1.12.2 | ✓ | ✓ | - |
| 1.16.5 | △ 实验性 | - | - |
| 1.20.1 | △ 实验性 | △ 实验性 | - |
| 1.21.1 | △ 实验性 | △ 实验性 | - |
| 1.21.10 | △ 实验性 | △ 实验性 | - |
| 1.21.11 | ✓ | ✓ | ✓ |
| 26.1.2 | ✓ | ✓ | ✓ |
| 26.2 | △ 实验性 | △ 实验性 | △ 实验性 |

所有目标实例均须使用 **64 位 JVM**。

**1.16.5 为实验性适配**：部分映射、渲染与模块功能可能不工作；该版本原版仅暴露 `getInstance()`
单例（无静态 instance 字段），部分静态字段映射可能缺失。

**1.20.1 / 1.21.1 为实验性适配**：这两个版本的 **Fabric 运行时不受支持**（Knot 类加载隔离 +
slf4j 冲突），请使用 Forge / NeoForge；部分 HUD 覆盖层定位可能异常。

**26.2 必须使用 OpenGL 图形后端**：26.2 引入 Vulkan 后端，而本客户端渲染基于 OpenGL，
在 Vulkan 下注入会触发 JVM 致命错误（`No context is current`）或 GUI 无法打开。请在视频设置中
把「图形 API」切为 **OpenGL**（或改 `options.txt` 的 `preferredGraphicsBackend` 为 `"opengl"`），
重启后注入。26.1.2 及更早无此选项。

**对于 26.1.2 与 26.2，请在进入服务器或单人世界后再注入。**

## 已知难以修复的问题

1.20.1 的接线问题（投影矩阵映射、混合状态、绘制顺序）已修复：ESP 2D/3D 方框、射线、箭头方向、
GUI 黑底均正常。下列问题仍然存在，根因是 **1.20.1 的映射与代码目标版本（1.21.x / 26.x）差异较大**：

**1.20.1（Forge / NeoForge）**

- **世界文字不显示**：物品标签框内文字、名牌、Indicators 与箭头的距离文字。文字组件构造桥在
  1.20.1 取不到，当前策略是「取不到就不画字、不抛异常」
- **箱子 ESP 与寻找方块不显示**：容器 ESP 依赖的方块实体表映射在 1.20.1 取不到
- **药水 / 盔甲图标不显示**：`getBakedModel` / `getSpriteTexture` 等映射在 1.20.1 失效，
  以优雅跳过处理（不崩、不卡，但不显示）

**26.2**

- 注入后首条通知文字可能显示为方块，打开 ClickGUI 后字体恢复正常
- Fabric 下使用 RT 光线追踪管线时，部分渲染钩子可能不稳定
- 部分 HUD 元素位置可能略有偏差

## 常见问题

### 1. 加载器看不到游戏

加载器通过 Java 进程名（`java.exe` / `javaw.exe`）与可见窗口标题来发现游戏，只有存在可见窗口的
进程才会被列出。请等待游戏进入主菜单，确认用的是 64 位 JVM，并核对所选 PID 与游戏版本。

不要向标题相似的启动器辅助 JVM 或其他 Java 程序注入。

### 2. 加载器选择进程后卡死

同一进程被重复注入时会出现。DLL 内置单实例互斥体防止二次加载；若首次注入失败，请**完全关闭游戏**
后重新启动再注入，不要在同一进程里连续尝试。

### 3. 提示未找到 ZeckNative.dll

指的是加载器同目录下的 `ZeckNative.dll`。DLL 必须与加载器放在同一目录，或直接用内嵌副本模式。

### 4. 提示 DLL 未响应 / Unexpected…

说明注入失败。请确认 Minecraft 版本在支持列表内，重启游戏后重新注入；若问题依旧，
检查 `.zeckclient\log\zeck-native-<pid>-<时间戳>.log`。

### 5. 加载器显示加载完成，但游戏内没有提示

同上，先看日志确认是注入阶段失败还是挂载阶段失败。

### 6. 出现 injection error code，或字段 / 方法映射失败

映射失败通常意味着版本不在支持范围，或该版本的类结构被其他 mod 大幅改动。

### 7. ClickGUI 能打开但点不动 / 鼠标位置错 / 按键卡住

请记录复现步骤与游戏版本。

### 8. Render 模块导致 OpenGL 1283、HUD 消失或崩溃

已验证的组合：1.21.11 Forge 61.0.8、1.21.11 Fabric Loader 0.19.3、26.2 Forge 65.1.0、
26.2 Fabric Loader 0.19.3。其他 1.16+ 版本兼容性不佳。

### 9. 配置消失、保存失败、好友状态异常

本地服务使用单个 JSON 文件保存账户与配置，路径相对于启动目录——换目录启动会看起来像新建了账户。
文件损坏、无写权限、磁盘已满或异常退出都可能影响保存。建议用明确的 `--data-file` 路径并定期备份。

### 10. 构建产物的类名为什么不是随机的？

发布包按原类名编译，不做混淆，便于排查。想要每次构建都得到随机包名与类名，自行执行
`gradlew.bat build verifyInjectionPayload` 时会默认开启编译期混淆（`gg.zeck.*` 类重命名为随机
名字，被原生层硬编码引用的几个类保留原名），映射表写入 `build/rename-mapping.txt`，
用于反混淆崩溃日志。

## 内嵌服务配置

本地服务在游戏内自动启动，默认监听 `127.0.0.1:8080`（HTTP）与 `127.0.0.1:8091`（TCP）。
可通过环境变量调整：

| 环境变量 | 默认值 | 说明 |
| --- | --- | --- |
| `ZECK_BIND_ADDRESS` | `127.0.0.1` | 绑定地址；设为 `0.0.0.0` 可允许局域网访问 |
| `ZECK_HTTP_PORT` | `8080` | HTTP 端口 |
| `ZECK_ZEUS_PORT` | `8091` | TCP 端口 |
| `ZECK_DATA_FILE` | `<exe>/.zeckclient/zeck-service.json` | 服务数据文件路径 |

客户端侧另有 `ZECK_ONLINE_BASE_URL` / `ZECK_ZEUS_ADDRESS` 可覆盖服务地址。

## 环境要求

**Java 层**（编译、校验）：

- JDK 17 作为 Gradle toolchain；默认输出 Java 17 字节码，传 `-PtargetRelease=8` 输出 Java 8
- 项目自带的 Gradle Wrapper（构建脚本固定要求 Gradle 8.8）
- 可访问 Maven Central 与 Gradle Plugin Portal 的网络连接

**原生层**，两条路任选：

| 方式 | 需要 |
| --- | --- |
| MSVC（原路径） | Windows x64 + Visual Studio 2022 C++ 工具链 + Windows SDK + CMake 3.21+ |
| MinGW（本仓库新增） | MinGW-w64（gcc 16 已验证）+ 含 JNI/JVMTI 头文件的 JDK |

两条路都需要一套带 `jni.h` / `jvmti.h` 的 JDK（面向 1.7.10 / 1.8.9 / 1.12.2 建议 JDK 8）。

## 快速开始

在 PowerShell 中进入仓库根目录：

```powershell
.\gradlew.bat clean build verifyInjectionPayload
```

该命令会：

1. 编译源码并处理全部资源
2. 检查源码数量与残留的反编译标记
3. 生成包含运行时依赖的 injection JAR
4. 确认载荷包含必要包，且所有 class 均可由 Java 8 加载

主要 Java 产物位于 `build/libs/`。生成 IntelliJ IDEA 工程配置：

```powershell
.\gradlew.bat idea
```

## 构建原生层

### 方式一：MinGW（实验性，未经完整验证）

> **不用于发布。** 这条路径能产出 `injector.exe` 与 `ZeckNative.dll`，但从未在真实注入中跑通过：
> `native/compat/msvc_secure.h` 的 34 处安全 CRT 替代实现只按 MSVC 文档对齐，
> `native_bridge.c` 的 VEH + setjmp 异常保护分支也未验证；GUI 加载器完全未纳入。
> 正式构建请用方式二或方式三。

在 Git Bash 中：

```bash
export ZECK_JAVA_HOME="D:/path/to/jdk8"      # 需含 jni.h 与 jvmti.h（JDK，不是 JRE）
bash native/build_mingw.sh all                # 或 injector / dll / clean
```

产物在 `native/build/mingw/`：`injector.exe`、`ZeckNative.dll`。

若还要把 Java 载荷嵌进 DLL：

```bash
export ZECK_PRODUCT_JAR="build/libs/<载荷>.jar"
bash native/build_mingw.sh dll
```

> MinGW 下这层能编过，靠的是 `native/compat/msvc_secure.h`：本工具链不提供 MSVC 那组
> `_snwprintf_s` / `wcsncpy_s` 等安全 CRT 函数，该头文件用标准 C 补齐，通过 `-include`
> 强制包含，不改动任何源码。GUI 加载器（GDI+ 自绘 + C++17）暂未纳入 MinGW 构建。

### 方式二：MSVC + CMake

```powershell
.\gradlew.bat prepareInjectionBundle -PtargetRelease=8 `
  -PnativeJavaHome="C:\Program Files\Java\jdk1.8.0_301"
```

测试包输出到 `build/injection/`：

```text
Zeck-v<版本>.exe   GUI 单文件加载器（内嵌 DLL 与全部资源）
README.md
```

DLL 把 Java 载荷作为 `RCDATA` 嵌入，不需要单独放置。原生桥接层会注册 `RegisterNatives`
接口表，并把样本未实现的 native 声明注册为安全占位桩，避免 `UnsatisfiedLinkError`。
细节见 [`native/README.md`](native/README.md)。

### 方式三：GitHub Actions

仓库内置两个 workflow，在 Actions 页面手工触发，也可以直接在分支上推送触发构建。

| Workflow | 触发 | 结果 |
| --- | --- | --- |
| **构建（仅下载）** | 手工 / push `main` / PR | 产物挂成 artifact，保留 30 天，不创建 Release |
| **构建并发布** | 仅手工 | 产物作为 Release 资产发布；标签留空时自动用 `v<build.gradle 的 version>` |

两条都在 `windows-latest` 上跑，环境由 workflow 现场装配：

- **MSVC v143 + Windows SDK + CMake** —— runner 镜像自带，满足 `native/CMakeLists.txt`
  第 13 行的 MSVC x64 硬性校验
- **JDK 17** —— 运行 Gradle、编译 Java 载荷
- **JDK 8** —— 通过 `-PnativeJavaHome` 传给 CMake，提供原生层的 `jni.h` / `jvmti.h`

产物未做代码签名：CI 没有证书，`scripts/sign-native.ps1` 检测不到证书时会静默跳过签名，
不会让构建失败。需要签名版请在本机用 Zeck 证书构建后手工上传。

## 注入与运行

启动使用 64 位 JVM 的目标实例后，直接运行 `Zeck-v<版本>.exe` 打开 GUI，选择进程注入。

```powershell
# 指定进程 ID
.\Zeck-v<版本>.exe -nogui <pid>
# 不带 pid：弹出自动刷新的进程选择器（↑/↓ 选择，回车注入，Esc 退出）
.\Zeck-v<版本>.exe -nogui
```

原生层加载后会等待 JVM 与游戏主线程（`Client thread` / `Render thread`），
通过该线程的上下文 ClassLoader 挂载内嵌载荷；Forge / Fabric 实例走各自的 ClassLoader 分支。
随后注册原生方法并调用 `gg.zeck.runtime.NativeBridge.start()`。
日志位于 `.zeckclient\log\zeck-native-<pid>-<时间戳>.log`。

## 常用校验任务

| 命令 | 用途 |
| --- | --- |
| `.\gradlew.bat check` | 编译、源码覆盖与质量检查 |
| `.\gradlew.bat injectionJar` | 构建自包含 Java 注入载荷 |
| `.\gradlew.bat verifyInjectionPayload` | 检查依赖完整性与 Java 8 字节码版本 |
| `.\gradlew.bat buildNative` | 构建 x64 DLL 与注入器（MSVC 路径） |
| `.\gradlew.bat prepareInjectionBundle` | 汇总可供测试的 native bundle |

## 上游与致谢

- **上游仓库**：[`RSSeeker/Vape-v4`](https://github.com/RSSeeker/Vape-v4)
- Java 层与原生桥接层的原始代码来自公开的 Vape 4.21 恢复工程，本仓库在此基础上做品牌化重构、
  文档重写与 MinGW 构建支持
- 加载器界面方案（无边框窗口、透明外缘、圆角面板、自绘 −/× 按钮、可拖动标题区）参考了
  **Vinject**（[Bilibili](https://space.bilibili.com/3747587773433948)）的 UI 设计
- `docs/reverse/` 下保留了对原版客户端的逆向分析资料，作为技术参考原样留存，未做品牌替换

## 许可证

本仓库以 [CC0 1.0 Universal](LICENSE) 方式提供。在适用范围内，CC0 仅覆盖仓库贡献者有权处分的
内容；第三方库、商标、字体、纹理以及其他既有材料仍受其各自权利约束。

## 版本更新日志

详见 [CHANGELOG.md](CHANGELOG.md)。
