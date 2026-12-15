# Offline AutoCAD Catalogue

## Files and runtime contract

- `lessons.json` is the editable catalogue source.
- `release_history.json` contains curated release-change data for AutoCAD 2021–2027.
- `version_matrix.json` defines catalogue scope and required metadata.
- The Android WebView currently reads the embedded `bundledCatalogue` object in `../index.html`; it does not fetch `lessons.json` at runtime.
- Every catalogue change must therefore update both `lessons.json` and the embedded object in `index.html` in the same candidate change.
- After an update, parse both JSON objects and confirm they are identical. Do not rely on a standalone JSON update alone.

## Coverage

- Step-by-step core lesson coverage: AutoCAD 2024–2027.
- Curated release-history summaries: AutoCAD 2021–2027.
- Added release-specific command and system-variable lessons include selected changes from 2021–2027.
- The catalogue is an offline learning reference, not an exhaustive dump of every native command, Express Tool, command alias, keyboard shortcut, system variable, API, toolset, platform, or point update.

## Entry distinctions

- `kind: command` identifies a command.
- `kind: system-variable` identifies a system variable.
- `kind: keyboard-shortcut` identifies a keyboard shortcut.
- `kind: feature` identifies a release feature/workflow.
- `kind: release-summary` identifies a release-history summary.
- A command alias is a short name typed at the Command prompt; it is not the same as a keyboard shortcut.
- Express Tools are not interchangeable with native commands and may require installation/loading.
- System variables are settings/state values; some are read-only and some accept only documented values.

## Metadata

Each lesson carries `kind`, `product`, `platform`, `versions`, `availability`, `sourceTitle`, `sourceUrl`, and `verifiedOn`. Where useful it also carries `introducedVersion`, `obsoleteVersion`, `changeNote`, and multiple official `sourceUrls`.

## Offline and UI safety

- Keep all lesson content bundled locally. Learning content must not require network access.
- Preserve the existing interface, logo, colors, navigation, and local progress behavior.
- Keep edits on a candidate branch until catalogue validation and app testing are complete.
