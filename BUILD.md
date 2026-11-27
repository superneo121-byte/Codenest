# Building CodeNest

Requirements: Android Studio (or command-line SDK) with JDK 17+, Android SDK 36, **NDK 28.2.13676358**, **CMake 3.22.1** (install via SDK Manager), ARM64 phone (arm64-v8a only, Android 9+).

1. Open the `CodeNest` folder in Android Studio and let Gradle sync (needs internet), or create `local.properties` with `sdk.dir=/path/to/Android/sdk`.
2. Build the APK:
   - `./gradlew assembleOnlineDebug`   -> `app/build/outputs/apk/online/debug/`
   - `./gradlew assembleOnlineRelease` -> signed with the debug key unless you set `MH_UPLOAD_STORE_FILE`, `MH_UPLOAD_STORE_PASSWORD`, `MH_UPLOAD_KEY_ALIAS`, `MH_UPLOAD_KEY_PASSWORD`.
3. Install: `adb install -r app/build/outputs/apk/online/debug/app-online-debug.apk`

The `online` flavor downloads the Linux runtime on first launch. The `offline` flavor expects the runtime `.tar.zst` bundles in `dist/runtime-bundles/` (not included).
`third_party/proot` and `third_party/libandroid-shmem` are vendored (original pinned commits) - they are required for the native build.
