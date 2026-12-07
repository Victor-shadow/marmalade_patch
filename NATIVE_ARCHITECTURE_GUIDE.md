# Native architecture and source inventory guide

This document records what is present in this workspace and gives a reproducible starting point for an **original, independently authored** Android JNI module. It is not a reconstruction of Shadow Fight 2, its Marmalade runtime, its combat implementation, or its PvP/network behavior.

## 1. Findings from this workspace

The source-tree search found:

- 1,531 Java files under `app/src`.
- 71 Java native-method declarations matched by a signature-oriented search, and one `System.loadLibrary(...)` call.
- No `AndroidManifest.xml`, `CMakeLists.txt`, `app/src/main/cpp`, `app/src/main/jniLibs`, or checked-in `.so` file.
- The loader calls `System.loadLibrary(gameLibraryName())` from `com/ideaworks3d/marmalade/LoaderActivity.java`; the required library is not present in the workspace.
- The app Gradle file uses `UNKNOWN` for the namespace and application ID, `null` for compile/target SDK values, and `0` for the minimum SDK. These values must be resolved before the app can be built.
- The root build uses Android Gradle Plugin `8.10.1`; the Gradle wrapper is pinned to `9.9.3`. Neither setting identifies the original NDK version, CMake version, or C++ flags.

The 1,531-file count comes from enumerating the Java paths. This guide does **not** claim that every one of those files has been read line-by-line or that each file's complete behavior has been reverse-engineered. Many paths are vendored framework/SDK code, and class names alone are not sufficient evidence for a complete behavioral description.

## 2. Java source groups (high-level)

These are package-level descriptions, not an exhaustive method-by-method account of every Java file:

| Source area | High-level role visible from the package/source layout |
| --- | --- |
| `com/ideaworks3d/marmalade/` | Marmalade Android loader and Java-facing platform/plugin bridge classes. Several files declare native methods. |
| `com/nikka/sf2/`, `com/nikka/sf2re/`, `com/nikka/shadowfight/` | App-specific Android integration classes and adapters. A package name does not reveal the behavior of the absent native engine. |
| `defpackage/` | Decompiler output for classes without a recovered package name; includes plugin-style adapters. |
| `android/support/` | Bundled Android support/compatibility library code. |
| `com/google/` | Bundled Google/Play Services APIs and support code. |
| `com/appsflyer/` and other third-party namespaces | Bundled vendor SDK code and adapters. |
| `R.java`, `Manifest.java`, and similar generated-looking sources | Resource/manifest identifiers or library metadata; the Android manifest itself is absent from this workspace. |

The native declarations are spread across the Marmalade loader, plugin adapters, and vendor integration classes. Their Java declarations indicate call boundaries only: they do not prove native implementation details, initialization ordering, thread ownership, error semantics, or a method's game-specific effects. Exact per-declaration JNI symbol/state mapping for a decompiled commercial game is intentionally not supplied here.

At the class-file level, the search located native declarations in these Java files:

- `com/appsflyer/extension/s3eAppsFlyerInstallReceiver/s3eAppsFlyerInstallReceiver.java`
- `com/ideaworks3d/marmalade/LoaderAPI.java`, `LoaderActivity.java`, `LoaderKeyboard.java`, `LoaderLocation.java`, `LoaderSMSReceiver.java`, `LoaderThread.java`, `LoaderView.java`, `SoundPlayer.java`, and `SoundRecord.java`
- `com/ideaworks3d/marmalade/s3eAndroidGooglePlayBilling/s3eAndroidGooglePlayBilling.java`
- `com/ideaworks3d/marmalade/s3eApkExpansionFile/s3eApkExpansionFile.java`
- `com/nikka/sf2/s3eShowSettings.java` and `com/nikka/sf2re/Sf2DisplayPacing.java`
- `defpackage/InputDeviceExtension.java`, `s3eAppsFlyer.java`, `s3eDialog.java`, `s3eFacebook.java`, `s3eGCMClient.java`, `s3eGPGS.java`, and `s3eTapjoy.java`

This is a locator index, not confirmation that each declaration has a corresponding source implementation in this repository. Only the loader's dynamic load call was found; the requested native implementation is absent.

## 3. Clean-room JNI module layout

For a new app that you own, keep the Java bridge narrow and group C++ by authored subsystem rather than creating a C++ file for every Java file. Ordinary Java code does not need a native counterpart; only an explicitly designed native boundary does.

```text
app/
└── src/main/
    ├── AndroidManifest.xml
    ├── java/org/example/nativeapp/bridge/NativeDiagnostics.java
    └── cpp/
        ├── CMakeLists.txt
        ├── include/diagnostics/abi_info.h
        ├── jni/NativeDiagnostics_jni.cpp
        └── src/abi_info.cpp
```

When Gradle builds the project, the produced library is packaged in the APK under `lib/arm64-v8a/`. `app/src/main/jniLibs/arm64-v8a/` is for prebuilt libraries; do not put generated build outputs there.

### Responsibilities in this example layout

- `NativeDiagnostics.java`: the app-owned Java façade; loads the library and declares only the diagnostics call used by this example.
- `NativeDiagnostics_jni.cpp`: owns JNI conversion and the exported JNI entry point. Keep Android/JNI types at this edge rather than spreading them through engine code.
- `abi_info.h` and `abi_info.cpp`: a small ordinary C++ subsystem, independent of JNI, that reports the architecture selected by the compiler.
- `CMakeLists.txt`: compiles the two C++ translation units into one shared library and requests C++20.
- Additional independently authored subsystems can use `include/<area>/` and `src/<area>.cpp`; add JNI entry points only for deliberate Java-to-native APIs.

This tree is a generic example, not a proposed 1:1 replacement map for the decompiled game's Java classes.

## 4. Minimal example source for an app you own

`app/src/main/java/org/example/nativeapp/bridge/NativeDiagnostics.java`:

```java
package org.example.nativeapp.bridge;

public final class NativeDiagnostics {
    static {
        System.loadLibrary("native_diagnostics");
    }

    private NativeDiagnostics() {
    }

    public static native String compiledArchitecture();
}
```

`app/src/main/cpp/include/diagnostics/abi_info.h`:

```cpp
#pragma once

namespace diagnostics {
const char* compiled_architecture() noexcept;
}
```

`app/src/main/cpp/src/abi_info.cpp`:

```cpp
#include "diagnostics/abi_info.h"

namespace diagnostics {

const char* compiled_architecture() noexcept {
#if defined(__aarch64__)
    return "arm64-v8a (AArch64)";
#elif defined(__arm__)
    return "armeabi-v7a (ARM32)";
#elif defined(__x86_64__)
    return "x86_64";
#elif defined(__i386__)
    return "x86";
#else
    return "unknown";
#endif
}

}
```

`app/src/main/cpp/jni/NativeDiagnostics_jni.cpp`:

```cpp
#include <jni.h>

#include "diagnostics/abi_info.h"

extern "C" JNIEXPORT jstring JNICALL
Java_org_example_nativeapp_bridge_NativeDiagnostics_compiledArchitecture(
        JNIEnv* env,
        jclass) {
    return env->NewStringUTF(diagnostics::compiled_architecture());
}
```

The JNI name above is derived only from the example package, class, and method. For an owned app, the JNI entry point must match the exact Java declaration. Overloaded methods require the JNI long-name form, or the project can register owned methods explicitly with `RegisterNatives` from `JNI_OnLoad`.

`app/src/main/cpp/CMakeLists.txt`:

```cmake
cmake_minimum_required(VERSION 3.22.1)
project(native_diagnostics LANGUAGES CXX)

add_library(native_diagnostics SHARED
    jni/NativeDiagnostics_jni.cpp
    src/abi_info.cpp
)

target_include_directories(native_diagnostics PRIVATE include)
target_compile_features(native_diagnostics PRIVATE cxx_std_20)
target_compile_options(native_diagnostics PRIVATE -Wall -Wextra)
```

The example's entry point and CMake target form a complete tiny JNI feature. It reports compile-time architecture only; it is not a game engine.

## 5. Android Gradle integration checklist

The following are settings to apply to an original app after selecting its real package and Android SDK requirements. The values in this section are recommendations, **not values recovered from the current project**.

1. Install Android SDK Platform Tools, the SDK platform/build tools required by the app, Android NDK `27.2.12479018`, and CMake `3.22.1` using Android Studio SDK Manager or `sdkmanager`.
2. Select a valid unique namespace/application ID and valid `minSdk`, `compileSdk`, and `targetSdk`. Do not keep `UNKNOWN`, `null`, or `0`.
3. In the app module's `android` block, set `ndkVersion` to the NDK version actually installed, restrict `defaultConfig.ndk.abiFilters` to `arm64-v8a` if 64-bit ARM is the only supported ABI, and configure `externalNativeBuild.cmake` to use `src/main/cpp/CMakeLists.txt` and CMake `3.22.1`.
4. Ensure the manifest declares an application and launchable activity for a runnable app. This repository currently has no `AndroidManifest.xml`.
5. Keep C++ at the JNI boundary ABI-safe: use JNI types only in JNI files and fixed-width integer types (`std::int32_t`, `std::int64_t`) or `size_t` for ordinary C++ APIs where appropriate. Never pass a native pointer through a 32-bit integer.
6. Define lifecycle ownership before adding native state. Initialize explicitly, reject or safely handle calls before initialization/after shutdown, and release owned resources from a deterministic shutdown path. Do not retain an `Activity` as a global JNI reference unless there is a specific, audited lifetime requirement.
7. Respect thread ownership. Android UI operations stay on the UI thread; C++ worker threads must attach to the VM before using JNI and detach when finished. Check for pending Java exceptions after JNI operations that can throw, and release local/global references according to their lifetime.

An example Gradle integration shape (merge into a valid app module; do not paste over the project's existing configuration blindly):

```groovy
android {
    ndkVersion "27.2.12479018"

    defaultConfig {
        ndk {
            abiFilters "arm64-v8a"
        }
    }

    externalNativeBuild {
        cmake {
            path file("src/main/cpp/CMakeLists.txt")
            version "3.22.1"
        }
    }
}
```

Gradle's Android toolchain supplies the NDK compiler and Android platform headers for the selected ABI. Do not add host compiler flags such as `-march=native`; they can produce binaries that do not run on the target device.

## 6. Build, run, and verify an owned app

After the manifest, package identifiers, SDK levels, SDK components, and Gradle integration are valid:

1. Build the debug APK: `./gradlew :app:assembleDebug`.
2. Confirm the APK contains the expected native library at `lib/arm64-v8a/libnative_diagnostics.so` (for example, inspect the APK with Android Studio's APK Analyzer or `unzip -l`).
3. Inspect the library with the NDK's `llvm-readelf -h` and verify the ELF machine is AArch64; use `llvm-nm -D` to inspect exported JNI entry points for an owned library.
4. Connect an arm64 Android device with USB debugging enabled and install the APK: `adb install -r app/build/outputs/apk/debug/app-debug.apk`.
5. Launch the app through its declared launcher activity, call the example diagnostics method from app code, and inspect logs with `adb logcat`.
6. If Android reports `UnsatisfiedLinkError`, verify the library name (without `lib` prefix or `.so` suffix), package/class/method spelling, overload encoding, ABI packaging, and that the method is actually declared `native`.

The steps above cannot succeed on the current checkout as-is: its manifest and native build files are missing, and its Android Gradle values are unset. They describe the sequence after those prerequisites are supplied for an original app.

## 7. What is needed for an exact, authorized integration audit

The workspace does not contain the original native source, library, Android manifest, NDK version, or original build flags. Java declarations by themselves cannot establish the native implementation or its state/lifecycle contract. This guide therefore does not invent C++ files, claim a 1:1 Java-to-C++ mapping, or provide a drop-in replacement for the decompiled Shadow Fight 2/Marmalade runtime.

For software you own or are authorized to rebuild, provide its complete source and build metadata (including exact Java/Smali declarations, manifest, native headers/sources or an SDK license, NDK/CMake versions, and required ABIs). An original JNI integration can then be designed against those documented interfaces without guessing at unavailable proprietary behavior.