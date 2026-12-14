# AutoCAD Offline Learning

A native Android learning reference for AutoCAD, designed to work offline after installation.

## What this app is
An educational reference and visual simulator, **not** an AutoCAD clone or CAD editor. It does not create, open, edit, or save DWG drawings. The practice workspace is an interactive learning simulator: it can draw basic sample geometry, move/copy practice objects, erase, zoom and pan. It is not a production CAD engine and does not create, open, edit, or save DWG/DXF files.

## Included in this development milestone
- Kotlin + Jetpack Compose Android application
- Redesigned premium AutoCAD-inspired dashboard: branded header, release selector, CAD/architecture hero banner, search field, eight category tiles, featured lesson panel and five-tab navigation
- Version selector for AutoCAD 2024, 2025, 2026 and 2027, plus an all-versions view
- Shared command lessons and release-tagged feature lessons
- Search and category filters
- Lesson details: purpose, steps, interface location, when not to use, limitations, common notes and troubleshooting
- Landscape practice workspace with a vector drawing canvas, basic LINE/CIRCLE/RECTANG/PLINE drawing, MOVE/COPY/ERASE practice, command-line input, pinch zoom, two-finger pan, zoom in/out/extents, ribbon tabs, status toggles and a properties palette
- 331 bundled offline catalogue entries in `app/src/main/assets/catalogue/lessons.json`, with shared command references, version-specific features and other learning topics
- Search across command names, aliases, descriptions, steps and troubleshooting text
- Categories for drawing, modification, layers, annotation, settings, blocks, files, inquiry, selection, layouts, 3D, keyboard shortcuts, customization, 2D constraints, interface utilities and release updates
- Hardware Back handling for returning from lesson and secondary screens
- No INTERNET permission in the Android manifest
- GitHub Actions workflow to build and publish a debug APK artifact

## Accuracy and scope
The current bundled catalogue contains 331 offline entries. It is a growing learning library, not an exhaustive inventory of every AutoCAD command, system variable, alias, menu, ribbon control, Express Tool, specialized toolset or platform. Quick-reference entries are not all full step-by-step tutorials. AutoCAD aliases and shortcuts can be customized, and the catalogue does not claim to contain 5,000 built-in shortcuts. Version-specific features may require a particular product, update, entitlement, platform or connected service; this learning guide itself remains offline. See [content policy](docs/content-policy.md) and [version coverage](docs/version-coverage.md). Release-specific behaviour must be verified against the exact product, platform and update.

## Build
Open the project in Android Studio, use JDK 17 and Gradle 8.9, then run:

```bash
gradle :app:assembleDebug
```

Minimum Android version: Android 7.0 (API 24). Target SDK: 35.

## CI artifact
A GitHub Actions workflow builds `app-debug.apk` on pushes to `main` and pull requests. Download it from the successful workflow run's Artifacts section.

## Roadmap
1. Continue expanding and independently verifying command, system-variable, settings, shortcut and tool coverage.
2. Add more guided vector scenes for drawing, selection, layers, dimensions, layouts, plotting and 3D workflows.
3. Add 2D/3D workflows and platform/toolset-specific branches.
4. Add bookmarks, local learning progress and local backup/export.
5. Run device testing and publish a signed release APK.
