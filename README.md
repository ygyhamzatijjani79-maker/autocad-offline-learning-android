# AutoCAD Offline Learning

A native Android learning reference for AutoCAD, designed to work fully offline after installation.

## Product scope
This is an educational guide and visual simulator, **not** a CAD editor or an AutoCAD replacement. The simulated workspace is for demonstrations only; lesson navigation and learning controls are interactive.

## Principles
- Android-native Kotlin and Jetpack Compose
- Bundled offline content and local search; no runtime network requirement
- Text explanations, diagrams, and vector-rendered step demonstrations; no video lessons
- Commands, aliases, function keys, interface locations, workflows, settings, examples, limitations, and troubleshooting organized by product/version
- Multi-version coverage with clear labels for common workflows, changed features, and version-specific differences

## Version coverage strategy
The catalogue is designed to cover multiple desktop AutoCAD releases, beginning with AutoCAD 2024, 2025, 2026, and 2027. Lessons will carry explicit applicability metadata rather than pretending every interface, prompt, feature, or setting is identical across releases. The app will also distinguish Windows desktop, Mac, web/mobile, and specialized toolsets where behavior differs.

See [the version coverage guide](docs/version-coverage.md) for the comparison policy and verified release highlights.

## Content accuracy
Commands and interface locations vary by AutoCAD release, platform, workspace, profile, and specialized toolset. The catalogue distinguishes built-in commands, aliases, function keys, system variables, and user-customized shortcuts. It does not assume an unverified shortcut count. Version-specific claims must be checked against Autodesk documentation and carry a source/release note.

## Technology
Kotlin, Jetpack Compose, bundled local data, and local search. No network permission is declared by the app.

## Build
Open in Android Studio and sync Gradle. Target SDK 35; minimum SDK 24 (Android 7.0).

## Roadmap
1. App shell and navigation
2. Structured offline command and tool catalogue with version metadata
3. Step-by-step vector simulation scenes
4. Settings, system variables, shortcuts, 2D/3D, and troubleshooting content
5. Bookmarks, learning progress, and local backup
6. Build verification and release APK
