# 更新日志

本仓库自上游 4.21.62 代码库分叉而来，并完成了品牌化重构。上游（Vape 4.21 恢复工程）的
4.21.x 条目不在本仓库继续维护；需要追溯请查阅上游仓库历史。

产物版本号现为 **4.21.63**（`build.gradle` 的 `version`），只作用于产物命名
（`Zeck-v4.21.63.exe`、`zeck-client-4.21.63-injection.jar`）、签名与 Release 标签。
应用内显示名保持 `Zeck v4`，`gg.zeck.Zeck.VERSION` 与配置档版本标记维持 `4.21` 不变。

## Zeck 品牌化分支（基于上游 4.21.62）

### 品牌与命名

- Java 包 `gg.vape` → `gg.zeck`，主类 `gg.zeck.Zeck`（原 `gg.vape.Vape`）
- 产物 `Zeck-v<版本>.exe`、`ZeckNative.dll`；落盘根目录 `.zeckclient`
- 原生宏 `VAPE421_*` → `ZECK_*`，环境变量 `VAPE_*` → `ZECK_*`
- 全量替换 3052 个文本文件、约 4.7 万处品牌字眼，`docs/reverse` 定向保留
- 应用内显示名统一为 `Zeck v4`（加载器窗口标题、设置页右下角、语言包条目）；包名与产物名保持 `Zeck` / `ZeckClient` 体系

### 品牌图重制

- `textures/zecklogo.png`（178×53）：白色 `ZECK` 字标，字高 45、基线 49，与原图包围盒一致
- `loader_gui/assets/logo.png`（111×22）：白色 `ZECK` + 绿色 `v4` 角标（沿用原版 v4 版本标识，与 4.21.63 的产物版本对应）
- `assets/zeck-icon.png`（1024）：`#0A0A0A` 圆角底（半径 177）+ 白色 `Z` 标记
- `native/zeck.ico`：16/24/32/48/64/128/256 七尺寸，≤128 用 32bpp BMP、256 用内嵌 PNG
- 配色沿用原版：`#FFFFFF` / `#0A0A0A` / `#5EC19B`

### 原生层

- 新增 `native/build_mingw.sh`：不依赖 MSVC 与 CMake 的构建路径，产出 `injector.exe` 与 `ZeckNative.dll`
- 新增 `native/compat/msvc_secure.h`：补齐本工具链缺失的安全 CRT 函数
  （`_snwprintf_s` / `_vsnwprintf_s` / `swprintf_s` / `wcsncpy_s` / `strcpy_s` / `_wfopen_s`），
  通过 `-include` 强制包含，不修改原有源码
- 新增 `native/injector_main.c`：独立控制台注入器入口（原 `console_main` 只由 GUI 调用）
- 修复 `dllmain.c` 单实例互斥体名的转义错误：`L"Local\..."` 中单反斜杠后接字母会被当成
  转义序列，导致互斥体名混入控制字符，改为双反斜杠

### 文档

- 重写 `README.md` / `README_EN.md`：去掉上游发布渠道与授权声明，保留技术内容，补充 MinGW 构建说明
- 重写 `native/README.md` / `native/README_EN.md`：保留桥接接口表与运行时接入说明，
  移除已不适用的令牌交接设计
- 修正 `docs/scripting.md` 中残留的旧路径（`.vapeclient` → `.zeckclient`）

### 持续集成

- 新增 `.github/workflows/build.yml`（构建，仅下载）：手工触发或 push `main` / PR，
  产物挂成 artifact 保留 30 天
- 重写 `.github/workflows/release.yml`（构建并发布）：手工触发，标签留空时自动取
  `build.gradle` 的 `version` 生成 `v<版本>`，资产覆盖式发布
- 两条均使用 `windows-latest` 自带 MSVC v143 + CMake + Windows SDK，JDK 8 / 17 由
  `actions/setup-java` 现场安装；JDK 8 通过 `-PnativeJavaHome` 传给 CMake
- 构建前把 `gradle-wrapper.properties` 的腾讯云源临时切回官方源（runner 在海外），
  只影响当次运行，不提交回仓库
- 原 `ci.yml` 合并进 `build.yml`，不再单独保留

### 编码修复

- 修复三处编码损坏：`build.gradle` 两行注释、`english.properties.txt` 一处、
  `french.properties.txt` 两行——`§` 颜色控制符被错误写成替换字符，会导致对应
  tooltip 的颜色标记失效

### 通知字体修复

注入完成的通知在中文环境下显示为方框。原因是标题走 `FontManager.W()` 取到 Proxima Bold，
正文走 Proxima 常规，两者都只打包了拉丁字形；而 `"Loaded"` 经 `NotificationText.localize`
翻成"加载完成"后没有任何字形可用。ClickGUI 不受影响是因为那里的中文走的是另一条路径。

- `FontManager` 新增 `needsWideFont(String)` 与 `noto(double)`：前者按 U+2E80 判定是否含
  宽字形，后者复用同一套字号换算返回 Noto 渲染器（子集字体，3996 个字形，覆盖中文语言包全部汉字）
- `Notification` 标题按文本内容在 Proxima Bold / Noto 之间切换，纯英文外观不变
- `WrappedTextComponent` 新增 `setForceNoto(boolean)`，换行测量与绘制强制用同一字体，
  避免两侧字体不一致导致换行错位
- `TextNotificationContent` 在构造与 `setText` 时按本地化后的文本自动开关上述标志

### 上游 4.21.63 同步

只摘取功能改动，品牌、CI、MinGW 兼容层、`§` 编码修复全部保留。

- `utils/render/PotionEffectIconTexture.java` 整文件替换：药水图标不再把精灵画进 18x18
  帧缓冲再 `glReadPixels` 读回（1.21.11 + NVIDIA 驱动上会触发 `nvoglv64.dll` 访问越界崩溃），
  改为直接记录图集纹理 id 与 UV。顺带消除每帧一次 GPU 同步读回
- `module/combat/AimAssist.java` 新增「始终运行」（`alwaysRun`，默认关闭），
  三个 submodule 同步接入：界面打开或失焦时仍可瞄准
- `module/extension/ScriptModule.java` 新增 `onPostTick` 事件回调，脚本可在位移/旋转包
  发出后攻击，避免攻击包排在位移包前；`docs/scripting.md` 已补说明
- `native/loader_gui/controller_model.cpp`：「游戏启动时自动注入」默认值由开改为关
- 五个语言包补入 `aimassist.always_run` 与 `aimassist.always_run.tooltip`

**未跟随上游**：4.21.63 把落盘路径与资源名统一加了 `-v4.21` 后缀
（`VapeNative.dll` → `Vape-v4.21Native.dll`、`VapeRecovery` → `Vape-v4.21Recovery`），
并把显示名从 `Vape v4` 改为 `Vape 4.21`。本仓库保持原有的 `ZeckNative.dll` / `ZeckRecovery` /
`Zeck v4`，避免旧版本注入产生的目录变成孤儿。

### 已知状态

- **MinGW 构建路径为实验性**，未在真实注入中验证：`compat/msvc_secure.h` 的 34 处安全 CRT
  替代实现只按 MSVC 文档对齐，`native_bridge.c` 的 VEH + setjmp 分支未跑通。
  `native/build_mingw.sh` 与 README 已标注，发布构建只走 CMake + MSVC
- GUI 加载器（GDI+ 自绘 + C++17）未纳入 MinGW 构建，仍走 MSVC + CMake
- 本地服务与在线功能保留代码，但域名已随品牌替换，联网流程不可用
- CI 产物未做代码签名（工作流内无证书）
