# Multi-version coverage policy

## Baseline and release-delta model

**AutoCAD 2021 is the only full Library baseline.** The Library is not intended to rebuild a separate complete catalogue for every annual release.

- Build and enrich the complete reference Library from AutoCAD 2021.
- For AutoCAD 2022–2027, record only Autodesk-verified differences relative to the baseline or the immediately preceding release: added, modified, deprecated, removed, replaced, and update-specific availability/behavior changes.
- An unchanged 2021 record is inherited by later releases unless an official source documents a change. Do not duplicate its full content for every version.
- When a change occurs, retain one canonical record and attach the release/update event, affected product/edition/platform, behavior change, and official source.
- If an item is removed or replaced, keep its baseline record searchable and mark the version-specific status accurately.
- AutoCAD 2028 is out of scope until Autodesk officially publishes the release and authoritative documentation. Do not invent records.

## Release coverage

| Release | Library treatment |
|---|---|
| 2021 | Sole full baseline. Complete and enrich the commands, aliases, system variables, UI/tools, shortcuts, settings/styles, AutoLISP/DCL, API references, and DXF reference that are in the agreed scope. |
| 2022 | Verified change events only; inherit unchanged baseline records. |
| 2023 | Verified change events only; inherit unchanged baseline records. |
| 2024 | Verified change events only; inherit unchanged baseline records. |
| 2025 | Verified change events only; distinguish base release from updates and preserve API/runtime compatibility changes as versioned events. |
| 2026 | Verified change events only; represent 2026.1, 2026.1.1, and 2026.1.2 separately where Autodesk documents a difference. |
| 2027 | Verified change events only; represent 2027.1 and 2027.1.1 separately where Autodesk documents a difference. |
| 2028 | Not included until an official release and documentation are published. |

## Baseline record identity and version history

Each logical item should have one canonical identity. Keep its baseline description and attach release history rather than creating duplicate annual copies. Useful history fields include:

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

A command introduced in 2021 and changed in 2024 remains one canonical record with a 2024 change event. If it is removed in 2025, retain the record and show it as unavailable from the documented release onward.

## Source and category separation

Keep these data types distinct:
- Commands
- Tools / UI controls
- Command aliases from PGP
- Keyboard shortcuts and temporary override keys
- System variables
- Settings and styles
- Menu macros
- AutoLISP / DCL reference
- ActiveX / VBA API
- Managed .NET API
- ObjectARX C++ API
- DXF reference and group codes
- Release notes and change events

A Ribbon or Toolbar control is a UI placement linked to a command or macro; it must not automatically be counted as a second native command.

## Per-version comparison behavior

When a learner selects a release, resolve the 2021 baseline record plus all verified changes applicable through the selected release/update. Show only behavior and UI paths verified for that release. If an item did not yet exist or has been removed, show an explicit version-specific availability state. Do not display later-release instructions as though they applied to an earlier release.

## Source quality and completion gate

Prefer Autodesk Product Help, Developer Help, release notes, and SDK/API compatibility tables. Preserve source title, URL, release/update heading, product applicability, platform, and verification date. Third-party sources may supplement but must not override official Autodesk behavior without a clear conflict note.

The Library is complete only after the 2021 baseline is sufficiently populated and checked, all 2022–2027 release/update change events in scope have been verified and recorded, and duplicate/cross-reference/schema/source audits pass.

## App integration sequence

1. Complete research and normalization of the 2021 baseline.
2. Complete and verify the 2022–2027 change-event history.
3. Run duplicate, cross-reference, source, and schema audits.
4. Only after Library completion, connect the app's search, filters, and version selector to this one baseline-plus-deltas dataset.
5. Verify offline search and version-specific availability states.
6. Remove the old embedded catalogue only after the new Library passes end-to-end checks.
