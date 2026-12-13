# AutoCAD Offline Learning

A native Android learning reference for AutoCAD, designed to work offline after installation.

## What this app is
An educational reference and visual simulator, **not** an AutoCAD clone or CAD editor. It does not create, open, edit, or save DWG drawings. The demonstration workspace is view-only. The learning controls and local catalogue are interactive.

## Included in this development milestone
- Kotlin + Jetpack Compose Android application
- Dark AutoCAD-inspired dashboard and navigation
- Version selector for AutoCAD 2024, 2025, 2026 and 2027, plus an all-versions view
- Shared command lessons and release-tagged feature lessons
- Search and category filters
- Lesson details: purpose, steps, interface location, when not to use, limitations, common notes and troubleshooting
- Vector-rendered visual workspace with selectable ribbon tabs, simulated command prompts, status toggles and a properties-palette preview
- 140 bundled lesson entries in `app/src/main/assets/catalogue/lessons.json`, loaded locally at runtime
- Search across command names, aliases, descriptions, steps and troubleshooting text
- Categories for drawing, modification, layers, annotation, settings, blocks, files, inquiry, selection, layouts, 3D, keyboard shortcuts and release updates
- Dashboard lesson count updates with the selected version filter
- No INTERNET permission in the Android manifest
- GitHub Actions workflow to build and publish a debug APK artifact

## Accuracy and scope
The current content milestone contains 140 lessons, including common drafting/modification workflows, layer management, dimensions, selection, layouts, plotting, PDF/file handling, 3D modelling, 27 Windows keyboard/function-key references, 17 system-variable references and selected release highlights. It is not yet an exhaustive reference for every command, system variable, menu, ribbon control, specialized toolset or platform. See [content policy](docs/content-policy.md) and [version coverage](docs/version-coverage.md). Release-specific behaviour must be verified against the exact product, platform and update.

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
