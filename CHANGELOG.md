# 更新日志

本仓库自上游 4.21.62 代码库分叉而来，并完成了品牌化重构。上游（Vape 4.21 恢复工程）的
4.21.x 条目不在本仓库继续维护；需要追溯请查阅上游仓库历史。

版本号目前沿用 **4.21.62**（`build.gradle` 的 `version` 与 `gg.zeck.Zeck.VERSION`），
尚未重新编号——改动它会同时影响产物名、配置档版本标记与本地服务上报的版本字段。

## Zeck 品牌化分支（基于上游 4.21.62）

### 品牌与命名

- Java 包 `gg.vape` → `gg.zeck`，主类 `gg.zeck.Zeck`（原 `gg.vape.Vape`）
- 产物 `Zeck-v<版本>.exe`、`ZeckNative.dll`；落盘根目录 `.zeckclient`
- 原生宏 `VAPE421_*` → `ZECK_*`，环境变量 `VAPE_*` → `ZECK_*`
- 全量替换 3052 个文本文件、约 4.7 万处品牌字眼，`docs/reverse` 定向保留
- 应用内显示名统一为 `Zeck v4`（加载器窗口标题、设置页右下角、语言包条目）；包名与产物名保持 `Zeck` / `ZeckClient` 体系

### 品牌图重制

- `textures/zecklogo.png`（178×53）：白色 `ZECK` 字标，字高 45、基线 49，与原图包围盒一致
- `loader_gui/assets/logo.png`（111×22）：白色 `ZECK` + 绿色 `v4` 角标（沿用原版 v4 版本标识，与保留的 4.21.62 版本号一致）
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

### 已知状态

- **MinGW 构建路径尚未实际编译验证**，`compat/msvc_secure.h` 的语义按 MSVC 文档对齐但未跑通
- GUI 加载器（GDI+ 自绘 + C++17）未纳入 MinGW 构建，仍走 MSVC + CMake
- 本地服务与在线功能保留代码，但域名已随品牌替换，联网流程不可用
- CI 产物未做代码签名（工作流内无证书）
