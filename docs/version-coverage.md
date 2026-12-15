# Multi-version coverage policy

## Requested release coverage

The intended coverage is **AutoCAD 2021–2028**, with AutoCAD 2021 as the baseline/default data set because the user supplied the most extensive local source package for that release.

| Release | Status as checked 2026-12-15 | Library treatment |
|---|---|---|
| 2021 | Official release and local source package inspected | Baseline: import verified SVF, CUIX, PGP and MLN data, then enrich from Autodesk documentation. |
| 2022 | Official Autodesk Help release documentation available | Collect its own release-specific new/updated/obsolete command and system-variable events and API history. |
| 2023 | Official Autodesk Help release documentation available | Collect its own release-specific new/updated/obsolete command and system-variable events and API history. |
| 2024 | Official Autodesk Help release documentation available | Collect its own release-specific new/updated/obsolete command and system-variable events and API history. |
| 2025 | Official Autodesk Help release documentation available | Collect release-specific changes; distinguish base 2025 (.NET 8.0) from 2025.1.4 update (.NET 10.0 compatibility considerations). |
| 2026 | Official Autodesk Help release documentation available | Include 2026.1, 2026.1.1, and 2026.1.2 as distinct update events. In particular, 2026.1.2 introduces .NET 10.0 compatibility considerations even though the base 2026 compatibility row is .NET 8.0. |
| 2027 | Official Autodesk Help release documentation available | Include 2027, 2027.1, and 2027.1.1 as distinct update events, including the later CHECKOUT availability change for AutoCAD LT. |
| 2028 | Not listed in Autodesk's available AutoCAD release catalog as checked 2026-12-15 | Pending only. Do not invent 2028 features, commands, API versions, or compatibility. Add after official Autodesk publication. |

## Baseline and version history

AutoCAD 2021 is the default baseline, not a claim that every feature remains unchanged in later releases. Each logical item should have one canonical identity and a version history:

- introducedIn
- lastVerifiedIn
- availableIn
- updatedIn
- deprecatedIn
- removedIn
- replacedBy
- productScope
- platformScope
- editionScope
- sourceReferences

If an item exists in 2021 and changes in 2024, keep one canonical record with a 2021 description and a 2024 change event. If it is removed in 2025, the record remains searchable and must say it is unavailable in 2025 and later verified versions.

## Source and category separation

Keep these data types separate:
- Commands
- Tools / UI controls
- Command aliases from PGP
- Keyboard shortcuts and temporary override keys
- System variables
- Settings and styles
- Menu macros
- AutoLISP functions
- ActiveX API
- Managed .NET API
- ObjectARX API
- DXF reference and group codes
- Release notes and change events

A Ribbon button or Toolbar button is a UI placement/control linked to an underlying command or macro; it must not be misrepresented as a second native command. Keep its placement metadata separately.

## Per-version comparison behavior

When a learner selects a release, the record should show only the behavior and UI path verified for that release. If a command, option, variable, API member, or workflow did not exist in that release, show an explicit “Not available in AutoCAD [year]” state. Do not display later-release instructions as if they applied to the selected older version.

## Source quality

Prefer Autodesk Product Help, developer references, release notes, and SDK/API compatibility tables. Preserve source title, URL, release/update heading, product applicability, platform, and verification date. Third-party sources may supplement but must not override official Autodesk behavior without a clear conflict note.

## Offline and app integration sequence

1. Complete research and normalization of the Library dataset.
2. Run duplicate and cross-reference audits.
3. Validate version coverage and source citations.
4. Only after the Library is complete, wire the app's buttons, search scopes, filters, and version selector to this one dataset.
5. Verify the app's search behavior and version-specific unavailable states.
6. Remove the old embedded catalogue only after the new Library is verified end-to-end.