# AutoCAD Offline Learning

A native Android learning reference for AutoCAD, designed to work offline after installation.

## What this app is
An educational reference and visual simulator, **not** an AutoCAD clone or CAD editor. It does not create, open, edit, or save DWG drawings. The demonstration workspace is view-only. The learning controls and local catalogue are interactive.

## Included in this development milestone
- Kotlin + Jetpack Compose Android application
- Redesigned premium AutoCAD-inspired dashboard: branded header, release selector, CAD/architecture hero banner, search field, eight category tiles, featured lesson panel and five-tab navigation
- Version selector for AutoCAD 2024, 2025, 2026 and 2027, plus an all-versions view
- Shared command lessons and release-tagged feature lessons
- Search and category filters
- Lesson details: purpose, steps, interface location, when not to use, limitations, common notes and troubleshooting
- Vector-rendered visual workspace with selectable ribbon tabs, simulated command prompts, status toggles and a properties-palette preview
- 262 bundled offline catalogue entries in `app/src/main/assets/catalogue/lessons.json`, including 97 additional Autodesk 2027 command-reference entries added in this milestone
- Search across command names, aliases, descriptions, steps and troubleshooting text
- Categories for drawing, modification, layers, annotation, settings, blocks, files, inquiry, selection, layouts, 3D, keyboard shortcuts, customization, 2D constraints, interface utilities and release updates
- Hardware Back handling for returning from lesson and secondary screens
- Dashboard lesson count updates with the selected version filter
- No INTERNET permission in the Android manifest
- GitHub Actions workflow to build and publish a debug APK artifact

## Accuracy and scope
The current content milestone contains 237 offline entries: guided lessons, 122 additional command quick references, Windows keyboard/function-key references, system-variable references and selected release highlights. The quick-reference records are not all full tutorials. This is not yet an exhaustive reference for every AutoCAD command, system variable, alias, menu, ribbon control, Express Tool, specialized toolset or platform. Command aliases and shortcuts can be customized; do not interpret the inventory as a claim of 5,000 built-in shortcuts. See [content policy](docs/content-policy.md) and [version coverage](docs/version-coverage.md). Release-specific behaviour must be verified against the exact product, platform and update.

## Build
Open the project in Android Studio, use JDK 17 and Gradle 8.9, then run:

```bash
gradle :app:assembleDebug
```

Minimum Android version: Android 7.0 (API 24). Target SDK: 35.

## CI artifact
A GitHub Actions workflow builds `app-debug.apk` on pushes to `main` and pull requests. Download it from the successful workflow run's Artifacts section.

## Roadmap
1. Continue expanding and independently verifying command, system-variable, settings and tool coverage.
2. Add more guided vector scenes for drawing, selection, layers, dimensions, layouts, plotting and 3D workflows.
3. Add 2D/3D workflows and platform/toolset-specific branches.
4. Add bookmarks, local learning progress and local backup/export.
5. Run device testing and publish a signed release APK.
