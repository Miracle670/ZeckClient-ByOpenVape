# ZeckClient

> **Language:** [中文](README.md) | English

An external Windows x64 client for Minecraft: Java Edition, delivered by DLL injection.
The Java layer carries modules, rendering and the event bus; the native layer handles
process injection, JVM attach and JVMTI bytecode transformation.

This repository is a personal learning fork. The codebase originates from a public
Vape 4.21 recovery project and has been rebranded (`gg.zeck` packages, `Zeck*` artifacts,
rewritten resources and documentation). The native layer additionally ships a MinGW build
path that does not require MSVC — see [Building the native layer](#building-the-native-layer).

## Scope

This project exists for studying injection technique and for testing in environments you own:

- Use it only on isolated instances you own and are permitted to test
- Check your local law, the game licence and the target server's rules before use
- Cheating on public servers violates their rules and risks a ban; that is on you

This repository is not official source code, a release package or a signed build of any
commercial client, and does not promise behaviour identical to the original product.

## Artifacts

| File | Description |
| --- | --- |
| `Zeck-v<version>.exe` | Single-file GUI loader (DLL + Java payload + icon embedded) |
| `ZeckNative.dll` | Optional standalone native layer; takes priority over the embedded copy when placed beside the exe |

**Optional external DLL**: if `ZeckNative.dll` sits next to the exe it is injected instead of
the embedded copy, which makes swapping the native layer easy. With no external DLL the
loader unpacks its own copy, so the bundle can be a single file.

**Usage**

- Double-click → GUI (window title "Zeck v4"), pick the Minecraft process, inject. No login.
- Console injector: `Zeck-v<version>.exe -nogui [pid]` — without a pid it opens a live process picker.
- Press Right Shift (default) in game to open the GUI.

## Features

**GUI loader**

- GDI+ custom-drawn UI: process picker, injection progress, completion
- No login screen: pick a process and inject
- **External DLL support**: prefers `ZeckNative.dll` beside the exe, falls back to the embedded copy
- Window title "Zeck v4", matching icon
- All writes are confined to a hidden `.zeckclient` directory beside the exe (DLL/JAR, logs, config, service data, texture cache)

**Injection**

- Defaults to **manual map**: the injector writes the DLL into the target, performs section
  mapping, relocation, import resolution and section permissions itself, then calls the entry
  point — **never `LoadLibrary`**. The module therefore does not appear in the target's module
  list (Process Explorer and `EnumProcessModules` cannot see it) and leaves no image-load trace
- **Automatic fallback**: if any manual-map step fails it falls back to
  `CreateRemoteThread` + `LoadLibraryW`. Both paths load the same DLL with identical behaviour
- Composes with compile-time class renaming (enabled by default for local builds):
  injection footprint plus randomized class names; release builds are not obfuscated

**Motion blur**

- HUD module "MotionBlur": frame-blend post-process producing view-motion trails
- Tunables: strength (default 5, ×2 scaling, cap 0.95), speed adaptation, soft blur,
  frame-rate modulation, grayscale trails, apply inside menus
- Supports **1.17 through 26.1** on Vanilla / Forge / NeoForge / Fabric (26.2 has no frame-end
  hook and is unsupported)
- Runs at the `RenderTarget.blitToScreen` exit (after the frame is presented, before swap) and
  syncs the `GlStateManager` cache to avoid texture/font sampling corruption

**Integrated features**

- Embedded local service (HTTP 8080 + TCP 8091) started in the background in game:
  - Accounts, settings, profiles, friends, parties and location sharing work locally
  - Service data lives in `.zeckclient\zeck-service.json`, separate from `.zeckclient\config.json`
  - Ports auto-probe upward when busy; failures degrade silently without affecting the game
  - Configurable via environment variables, see [Service configuration](#service-configuration)

**Localisation**

- 2600+ language keys covering module names, value names, tooltips, tutorials, dialogs, potion and item names
- Chinese by default; language options are Chinese / English
- Module search matches both English and Chinese names

**Fonts and display**

- `noto.ttf` is a static Noto Sans SC subset (SemiBold 600) covering every translated glyph
- The injector console outputs UTF-8

**Engineering and stability**

- Render pipeline support for 1.21.0+ / 26.x (`blitToScreen` frame-end hook)
- Runtime detection distinguishes Vanilla / Forge / NeoForge / Fabric
- Local persistence for module settings, profiles, friends and frame positions in `.zeckclient\config.json`
- Native and Java logs unified under `.zeckclient\log\`, one file per injection
- Single-file injector with the full DLL and Java payload embedded

## Scripting

Mozilla Rhino 1.7.15 is embedded (relocated to `gg.zeck.shaded.org.mozilla`, interpreted, no
bytecode generation). Scripts load from `.zeckclient\scripts\`:

```text
.zeckclient/
  scripts/
    example.json      module descriptor (required)
    example.js        entry point (defaults to the json name, override with "main")
    mylib.js          other scripts, pulled in with load("mylib.js")
    data/             storage persistence, one json per script
  extension.log       load / run / error log
```

- `example.json` and `example.js` are generated on first launch
- Capabilities: read/write modules and settings (including colours and keybinds), player and
  entity queries (including entity `id`), screen drawing, `inv` for the full 41-slot inventory
  (hotbar / backpack / armour / offhand, query, switch, equip), `world` (time / blocks),
  `attack()` / `swing()` / `useItem()` / `util.*`, plus `onEnable` / `onDisable` / `onTick` /
  `onRender2D` / `onKeyPress` / `onChat` / `onAttack` / `onMove` / `onWorldChange` /
  `onPacketSend` / `onPacketReceive` callbacks, `storage`, `after()` timers and multi-file `load()`
- Built-in **script console** for evaluating arbitrary JS expressions with history and output,
  isolated from module scope, with an instruction budget against infinite loops
- The "Reload scripts" module hot-reloads: recompiles existing scripts, registers new json files
  and disables modules whose json was removed
- Load or runtime errors raise an in-game toast and are written to `.zeckclient\extension.log`

Full reference (JSON fields, every API, examples, version whitelist, limits and security) is in
[`docs/scripting.md`](docs/scripting.md).

> ⚠️ **Security warning: scripts are not sandboxed.** Scripts run with Rhino's full standard
> object set and can reach `Packages.java.*`, which is equivalent to executing arbitrary Java code
> inside the Minecraft process with your Windows user's privileges — spawning processes, reading
> and writing files, loading native libraries. **Only run scripts you wrote or fully trust.**
> Downloading a third-party script is no different from running a binary of unknown origin.

## Minecraft compatibility

| Minecraft | Vanilla | Forge | Fabric |
| --- | :---: | :---: | :---: |
| 1.7.10 | ✓ | ✓ | - |
| 1.8.9 | ✓ | ✓ | - |
| 1.12.2 | ✓ | ✓ | - |
| 1.16.5 | △ experimental | - | - |
| 1.20.1 | △ experimental | △ experimental | - |
| 1.21.1 | △ experimental | △ experimental | - |
| 1.21.10 | △ experimental | △ experimental | - |
| 1.21.11 | ✓ | ✓ | ✓ |
| 26.1.2 | ✓ | ✓ | ✓ |
| 26.2 | △ experimental | △ experimental | △ experimental |

Every target must run a **64-bit JVM**.

**1.16.5 is experimental**: some mappings, rendering and modules may not work; that version only
exposes a `getInstance()` singleton, so some static field mappings may be missing.

**1.20.1 / 1.21.1 are experimental**: **Fabric is unsupported** on these versions (Knot class
isolation plus slf4j conflicts) — use Forge / NeoForge. Some HUD overlay positions may be off.

**26.2 requires the OpenGL backend**: 26.2 introduced a Vulkan backend, while this client renders
through OpenGL. Under Vulkan, injection either triggers a JVM fatal error
(`No context is current`) or the GUI never opens. Switch "Graphics API" to **OpenGL** in video
settings (or set `preferredGraphicsBackend` to `"opengl"` in `options.txt`) and restart. 26.1.2
and earlier have no such option.

**On 26.1.2 and 26.2, inject after joining a server or a single-player world.**

## Known hard-to-fix issues

The 1.20.1 wiring problems (projection matrix mapping, blend state, draw order) are fixed:
2D/3D ESP boxes, tracers, arrow direction and the GUI backdrop all render correctly. The
following remain, because **1.20.1 mappings diverge substantially from the code's target
versions (1.21.x / 26.x)**:

**1.20.1 (Forge / NeoForge)**

- **World text missing**: item tooltip text, name tags, indicator distance labels. The text
  component bridge cannot be resolved on 1.20.1, so the client draws nothing instead of throwing
- **Storage ESP and block search show nothing**: the block-entity table mapping is unavailable
- **Potion / armour icons missing**: `getBakedModel` / `getSpriteTexture` mappings fail; handled
  by skipping gracefully (no crash, no stutter, no icon)

**26.2**

- The first notification after injection may render as boxes until the ClickGUI is opened
- Under Fabric with the RT pipeline some render hooks may be unstable
- Some HUD element positions may be slightly off

## FAQ

### 1. The loader does not see the game

The loader discovers targets by process name (`java.exe` / `javaw.exe`) with a visible window
title. Wait until the game reaches the main menu, confirm a 64-bit JVM, and double-check the PID
and version. Do not inject into launcher helper JVMs or unrelated Java processes.

### 2. The loader hangs after picking a process

This happens when the same process is injected twice. The DLL holds a single-instance mutex
against a second load; if the first attempt failed, fully close the game and start it again
rather than retrying in the same process.

### 3. "ZeckNative.dll not found"

Refers to `ZeckNative.dll` in the loader's directory. Place it beside the loader, or use the
embedded-copy mode.

### 4. "DLL did not acknowledge" / "Unexpected…"

Injection failed. Confirm the Minecraft version is supported, restart the game and retry; if it
persists, read `.zeckclient\log\zeck-native-<pid>-<timestamp>.log`.

### 5. The loader reports completion but nothing appears in game

Same as above — check the log to see whether injection or the attach step failed.

### 6. Injection error code, or field / method mapping failures

Mapping failures usually mean the version is unsupported, or another mod has heavily reshaped
the class structure.

### 7. ClickGUI opens but clicks do not register, the cursor is offset, or keys stick

Record the reproduction steps and the game version.

### 8. Render modules cause OpenGL 1283, a missing HUD or a crash

Verified combinations: 1.21.11 Forge 61.0.8, 1.21.11 Fabric Loader 0.19.3, 26.2 Forge 65.1.0,
26.2 Fabric Loader 0.19.3. Compatibility with other 1.16+ versions is poor.

### 9. Settings vanish, saving fails, friend state is wrong

The local service stores accounts and settings in a single JSON file resolved relative to the
working directory, so launching from a different directory looks like a brand-new account. File
corruption, missing write permission, a full disk or an abnormal exit can all break saving. Use
an explicit `--data-file` path and keep backups.

### 10. Why are release class names not randomised?

Release builds keep original class names for easier debugging. To get randomised package and
class names, build locally: `gradlew.bat build verifyInjectionPayload` enables compile-time
renaming by default (`gg.zeck.*` classes become random names, except the few the native layer
references by name). The mapping is written to `build/rename-mapping.txt` for de-obfuscating
crash logs.

## Service configuration

The local service starts automatically in game and listens on `127.0.0.1:8080` (HTTP) and
`127.0.0.1:8091` (TCP) by default. Override with environment variables:

| Variable | Default | Description |
| --- | --- | --- |
| `ZECK_BIND_ADDRESS` | `127.0.0.1` | Bind address; `0.0.0.0` exposes it to the LAN |
| `ZECK_HTTP_PORT` | `8080` | HTTP port |
| `ZECK_ZEUS_PORT` | `8091` | TCP port |
| `ZECK_DATA_FILE` | `<exe>/.zeckclient/zeck-service.json` | Service data file |

The client side also honours `ZECK_ONLINE_BASE_URL` / `ZECK_ZEUS_ADDRESS` to override service
addresses.

## Requirements

**Java layer** (build and verification):

- JDK 17 as the Gradle toolchain; output defaults to Java 17 bytecode, pass `-PtargetRelease=8`
  for Java 8
- The bundled Gradle Wrapper (the build pins Gradle 8.8)
- Network access to Maven Central and the Gradle Plugin Portal

**Native layer**, either path:

| Path | Requires |
| --- | --- |
| MSVC (original) | Windows x64 + Visual Studio 2022 C++ toolchain + Windows SDK + CMake 3.21+ |
| MinGW (new) | MinGW-w64 (gcc 16 verified) + a JDK with JNI/JVMTI headers |

Both need a JDK with `jni.h` and `jvmti.h` (JDK 8 recommended for 1.7.10 / 1.8.9 / 1.12.2).

## Quick start

From the repository root in PowerShell:

```powershell
.\gradlew.bat clean build verifyInjectionPayload
```

This compiles the sources and processes all resources, checks source counts and leftover
decompiler markers, produces the self-contained injection JAR, and verifies that the payload
contains the required packages and that every class loads on Java 8.

Java artifacts land in `build/libs/`. To generate IntelliJ IDEA project files:

```powershell
.\gradlew.bat idea
```

## Building the native layer

### Option 1: MinGW (experimental, not fully validated)

> **Not for release builds.** This path produces `injector.exe` and `ZeckNative.dll`, but has never
> been validated against a real injection: the 34 safe-CRT replacements in
> `native/compat/msvc_secure.h` are only aligned to MSVC's documented semantics, and the VEH +
> setjmp exception guard in `native_bridge.c` is untested. The GUI loader is not covered at all.
> Use option 2 or 3 for anything you intend to ship.

In Git Bash:

```bash
export ZECK_JAVA_HOME="D:/path/to/jdk8"      # must contain jni.h and jvmti.h (a JDK, not a JRE)
bash native/build_mingw.sh all                # or injector / dll / clean
```

Outputs go to `native/build/mingw/`: `injector.exe` and `ZeckNative.dll`.

To embed the Java payload as well:

```bash
export ZECK_PRODUCT_JAR="build/libs/<payload>.jar"
bash native/build_mingw.sh dll
```

> The MinGW path works thanks to `native/compat/msvc_secure.h`: this toolchain provides none of
> MSVC's `_snwprintf_s` / `wcsncpy_s` family, so the header supplies standard-C equivalents and is
> force-included with `-include` without touching any source file. The GUI loader (GDI+
> custom drawing, C++17) is not part of the MinGW build yet.

### Option 2: MSVC + CMake

```powershell
.\gradlew.bat prepareInjectionBundle -PtargetRelease=8 `
  -PnativeJavaHome="C:\Program Files\Java\jdk1.8.0_301"
```

The test bundle is written to `build/injection/`:

```text
Zeck-v<version>.exe   single-file GUI loader (DLL and all resources embedded)
README.md
```

The DLL embeds the Java payload as `RCDATA`, so nothing has to be placed alongside it. The native
bridge registers the `RegisterNatives` table and installs safe stubs for native declarations the
sample never implemented, avoiding `UnsatisfiedLinkError`. Details in
[`native/README.md`](native/README.md).

### Option 3: GitHub Actions

Two workflows ship in the repository. Both are started manually from the Actions tab, and the
artifact one also runs on branch pushes.

| Workflow | Trigger | Result |
| --- | --- | --- |
| **Build (download only)** | manual / push to `main` / PR | Artifacts attached to the run, kept 30 days, no Release |
| **Build and release** | manual only | Artifacts published as Release assets; an empty tag defaults to `v<version from build.gradle>` |

Both run on `windows-latest`; the toolchain is provisioned by the workflow itself:

- **MSVC v143 + Windows SDK + CMake** — part of the runner image, satisfying the MSVC x64
  requirement enforced at line 13 of `native/CMakeLists.txt`
- **JDK 17** — runs Gradle and compiles the Java payload
- **JDK 8** — passed to CMake via `-PnativeJavaHome` for the native layer's `jni.h` / `jvmti.h`

The artifacts are not code-signed: CI has no certificate and `scripts/sign-native.ps1` exits
cleanly when none is found, so the build still succeeds. For a signed build, run it locally with
the Zeck certificate and upload the files manually.

## Injecting and running

Start a supported instance on a 64-bit JVM, run `Zeck-v<version>.exe`, pick the process and inject.

```powershell
# by process id
.\Zeck-v<version>.exe -nogui <pid>
# without a pid: live process picker (↑/↓ to move, Enter to inject, Esc to exit)
.\Zeck-v<version>.exe -nogui
```

After loading, the native layer waits for the JVM and the game's main thread
(`Client thread` / `Render thread`), then attaches the payload through that thread's context
ClassLoader; Forge and Fabric instances take their own ClassLoader branches. It then registers
the native methods and calls `gg.zeck.runtime.NativeBridge.start()`.
Logs are written to `.zeckclient\log\zeck-native-<pid>-<timestamp>.log`.

## Verification tasks

| Command | Purpose |
| --- | --- |
| `.\gradlew.bat check` | Compile, source coverage and quality checks |
| `.\gradlew.bat injectionJar` | Build the self-contained Java payload |
| `.\gradlew.bat verifyInjectionPayload` | Check dependency completeness and Java 8 bytecode level |
| `.\gradlew.bat buildNative` | Build the x64 DLL and injector (MSVC path) |
| `.\gradlew.bat prepareInjectionBundle` | Assemble a native bundle for isolated testing |

## Upstream and credits

- **Upstream repository**: [`RSSeeker/Vape-v4`](https://github.com/RSSeeker/Vape-v4)
- The Java layer and native bridge originate from a public Vape 4.21 recovery project; this
  repository adds rebranding, rewritten documentation and a MinGW build path
- The loader UI scheme (borderless window, transparent edge, rounded panels, custom −/× buttons,
  draggable title area) follows **Vinject**'s design
  ([Bilibili](https://space.bilibili.com/3747587773433948))
- `docs/reverse/` keeps the original reverse-engineering write-ups as technical reference and is
  deliberately left unbranded

## Licence

This repository is released under [CC0 1.0 Universal](LICENSE). To the extent permitted, CC0
covers only what the contributors are entitled to dedicate; third-party libraries, trademarks,
fonts, textures and other pre-existing material remain under their own terms.

## Changelog

See [CHANGELOG.md](CHANGELOG.md).
