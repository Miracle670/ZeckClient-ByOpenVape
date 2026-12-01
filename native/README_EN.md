# Native layer (ZeckNative.dll)

> **Language:** [中文](README.md) | English

An x64 Windows JNI / JVMTI bridge. It does exactly four things: **inject, attach to the JVM,
mount the Java payload, expose native methods**. Every game feature lives in the Java layer;
this layer contains no module implementations.

```
injector.exe ──manual map / LoadLibraryW──▶ game process
                                              │
                        DllMain → bootstrap thread
                                              │
              wait for jvm.dll → JNI_GetCreatedJavaVMs
                                              │
                       AttachCurrentThreadAsDaemon → JVMTI
                                              │
              resolve ClassLoader by thread name → mount payload JAR
                                              │
                        RegisterNatives → NativeBridge.start()
```

## Files

| File | Responsibility |
| --- | --- |
| `injector.c` | Process enumeration, x64 check, remote injection, embedded-DLL extraction |
| `injector_main.c` | Standalone console entry (strips the exe name, then calls `console_main`) |
| `reflective_loader.c` / `manual_map.h` | Manual map: sections, relocations, imports, entry call |
| `dllmain.c` | Bootstrap thread: wait for the JVM, attach, find the ClassLoader, mount the JAR |
| `native_bridge.c` | JVMTI class-transform engine, nine native methods, Win32 window subclassing |
| `loader_bootstrap.c` | In-process handshake objects (single instance, progress reporting) |
| `compat/msvc_secure.h` | Supplies MSVC secure-CRT functions under MinGW via `-include` |
| `loader_gui/` | GDI+ custom-drawn loader (MSVC build path only) |

## Bridge interface

Nine methods declared by `gg.zeck.runtime.NativeBridge` on the Java side and registered through
`RegisterNatives`:

```text
scb(Class, byte[]) : int          define class from bytes
smd(int, int) : void              set mapping metadata
gks(int) : short                  read a short constant
gkn(long) : String                read a string constant
mvk(int, int) : int               read a mapping key
gcb(Class) : byte[]               current bytes of a class
gfb(String) : byte[]              resource bytes by name
trs(int) : void                   loader progress reporting
inv(Method, Object, Object[]) : Object   reflective invocation
```

The payload also contains native declarations the original sample never registered. Those are
installed as **safe stubs** rather than invented implementations, so `UnsatisfiedLinkError`
never fires.

## Mounting the Java payload

Mounting failure is the most common cause of a failed injection. The hard constraint is **class
identity**: callbacks inserted into transformed game bytecode must live in the same ClassLoader,
otherwise `NoClassDefFoundError`. `add_jar_to_loader` in `dllmain.c` tries, in order:

1. **Vanilla** — `URLClassLoader.addURL` on the system ClassLoader search path
2. **Forge / NeoForge** — `delegatedClassLoader` first, then `packageToParentLoader` routing on
   the `ModuleClassLoader`
3. **Fabric** — the Fabric Launcher API, adding to the Knot target ClassLoader
4. **Fallback** — `AddToSystemClassLoaderSearch`, then a child loader

The ClassLoader is never guessed from class names: JVMTI `GetAllThreads` walks every thread, and
the one named `Client thread` / `Render thread` supplies its `context_class_loader`. That is far
more robust than reflecting on `net/minecraft/client/Minecraft`.

## Class transformation

`native_bridge.c` installs `ClassFileLoadHook`, rewrites qualifying classes and returns them;
already-loaded classes go through `RetransformClasses`. Which class gets which callback is decided
in the Java layer by the `MappingTask` implementations under `gg.zeck.mapping` — the native side
only executes.

Badlion 1.8.9 re-runs its own transformers after class redefinition, so the bridge retains the
successful definition containing `gg/zeck/` callbacks and re-supplies it when the same class is
retransformed.

## Building

### MinGW (no MSVC or CMake)

In Git Bash:

```bash
export ZECK_JAVA_HOME="D:/path/to/jdk8"   # must contain jni.h and jvmti.h (a JDK, not a JRE)
bash build_mingw.sh all                   # all | injector | dll | clean
```

Outputs land in `build/mingw/`. To embed the payload:

```bash
export ZECK_PRODUCT_JAR="build/libs/<payload>.jar"
bash build_mingw.sh dll
```

Caveats:

- This toolchain has **no** `MINGW_HAS_SECURE_API`, so `_snwprintf_s` and friends are missing;
  `compat/msvc_secure.h` fills the gap and compiles to nothing under `_MSC_VER`, so one source
  tree serves both compilers
- Everything links statically (`-static -static-libgcc`) so no MinGW runtime DLL is dropped into
  the target process
- `reflective_loader.c` is compiled with `-fno-stack-protector` on its own: it runs before its
  own imports are resolved
- `_wfopen_s` with `ccs=UTF-8` is an MSVC extension MinGW ignores, so log encoding may differ

### MSVC + CMake

```powershell
cmake -S native -B build/native -A x64 `
  -DZECK_JAVA_HOME="C:\Program Files\Java\jdk1.8.0_301" `
  -DZECK_PRODUCT_JAR="build\libs\<payload>.jar" `
  -DZECK_VERSION=4.21.62
cmake --build build/native --config Release
```

Artifacts are written to `build/native/dist`:

- `ZeckNative.dll` — carries the Java payload as an `RCDATA` resource
- `Zeck-v<version>.exe` — single-file GUI loader with the DLL embedded

Native component tests: `ctest --test-dir build/native -C Release --output-on-failure`

## Injecting

```powershell
Zeck-v<version>.exe            # GUI loader, pick a process
Zeck-v<version>.exe -nogui <pid>
Zeck-v<version>.exe -nogui     # live process picker
```

GUI mode prefers an external `ZeckNative.dll` beside the exe and falls back to the embedded copy.
Console mode always uses the embedded copy, extracted to
`<exe>\.zeckclient\ZeckRecovery\ZeckNative-<pid>.dll` before injection.

The injector only accepts x64 targets (`IsWow64Process2`) and rejects anything else. Once loaded,
the DLL waits for the JVM and the game's main thread on a dedicated thread — **never inside
`DllMain`**, where the loader lock would deadlock.

Logs: `.zeckclient\log\zeck-native-<pid>-<timestamp>.log`
