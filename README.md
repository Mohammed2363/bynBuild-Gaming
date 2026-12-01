# GokuX Android Gaming Tools

A beginner-friendly Android starter project built with Kotlin and Jetpack Compose.

## Features
- Dark crimson gaming dashboard
- Create and delete sensitivity profiles
- Basic practice-session setup screen
- No special permissions, game modification, injection, or background services

> Profile data currently lives in in-memory UI state and resets when the app process is recreated. Persistent local storage can be added next.

## Requirements
- Android Studio with JDK 17
- Android SDK Platform 35
- Gradle 8.9 (wrapper configuration included)
- Internet connection for the first Gradle dependency sync

## Open and build
1. Extract the ZIP.
2. Open Android Studio.
3. Choose **Open** and select the `GokuX` folder.
4. Allow Gradle to sync.
5. If prompted, install Android SDK Platform 35 and use JDK 17.
6. Connect an Android device with USB debugging enabled, or create an emulator.
7. Press **Run** to install the debug build.

## Build an APK
In Android Studio select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
The debug APK is normally created at:
`app/build/outputs/apk/debug/app-debug.apk`

Alternatively, from a terminal in the project folder:
- Windows: `gradlew.bat assembleDebug`
- macOS/Linux: `./gradlew assembleDebug`

## Project structure
- `app/src/main/AndroidManifest.xml` — app manifest
- `app/src/main/java/com/gokux/gamingtools/MainActivity.kt` — Compose UI and starter features
- `app/build.gradle.kts` — app dependencies and Android settings
- `build.gradle.kts` — project plugins
- `settings.gradle.kts` — repositories and modules

## Compatibility
- Minimum SDK: 26 (Android 8.0)
- Compile/target SDK: 35
- Java/Kotlin bytecode target: 17

## Notes
This is a source project, not a prebuilt APK. The practice screen is a manual session tracker; it does not yet run a live countdown. Sensitivity values are user-entered examples, not guaranteed optimal game settings.
