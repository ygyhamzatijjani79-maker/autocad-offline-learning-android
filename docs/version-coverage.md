# Multi-version coverage policy

## Releases in the initial coverage set

The first planned comparison set is **AutoCAD 2024, 2025, 2026, and 2027**. The app is a learning guide, so it will explain shared fundamentals once and attach release-specific notes to the relevant lessons.

| Release | Catalogue treatment | Verified examples of release-specific topics |
|---|---|---|
| AutoCAD 2024 | Baseline release for the first version-comparison set | 2024 updates include Activity Insights, Smart Blocks placement/replacement, Markup Import/Assist and Trace enhancements. |
| AutoCAD 2025 | Compare changes against 2024 | 2025.1 documentation describes updates to sharing Autodesk Docs drawing links, Activity Insights, multileader layer assignment, and BCONVERT behavior. |
| AutoCAD 2026 | Compare changes against 2025 | 2026 documentation highlights Connected Support Files, What's Changed in Activity Insights, Smart Blocks search/convert and detect/convert improvements, plus layer-related system variables for some object types. |
| AutoCAD 2027 | Newest release in this initial set; label cloud-connected capabilities clearly | Autodesk lists Autodesk Assistant, Forma Data Management/Checkout, Geometry Cleanup, Connected References and Connected Support Files among 2027 highlights. Availability can depend on subscription, platform, region, and cloud access. |

These are examples, not exhaustive release notes. The catalogue must not imply that a cloud-connected feature is available offline merely because the lesson itself is stored offline.

## Lesson compatibility metadata

Every command, setting, interface walkthrough, or feature lesson should carry:

- `product`: AutoCAD, AutoCAD LT, or named specialized toolset
- `platform`: Windows, macOS, web, or mobile
- `versions`: explicit release years verified for that lesson
- `availability`: built-in, subscription/entitlement-dependent, toolset-specific, platform-specific, or cloud-connected
- `change_note`: what changed, where relevant
- `source_title` and `source_url`: Autodesk reference used for verification
- `verified_on`: date the documentation was checked

## How the app should explain differences

1. Show a shared lesson for concepts that remain materially consistent.
2. Add a visible version selector or release badges when a workflow differs.
3. Show the exact changed prompt, option, ribbon location, system variable, or limitation.
4. Mark uncertain or unverified behavior as needing verification; do not guess.
5. Keep Windows desktop instructions separate from Mac, web/mobile, AutoCAD LT, and specialized toolsets.
6. Explain file/API compatibility separately from the product's marketing year.

## Important distinctions

- A command name, command alias, function key, ribbon button, system variable, and user-defined shortcut are different kinds of reference entries.
- Alias files and custom keyboard shortcuts can be changed by users; the app must label defaults separately from customizable entries.
- Product-year names are not always the same as internal release/API identifiers. For example, Autodesk documents R26.0 as AutoCAD 2027, R25.1 as 2026, R25.0 as 2025, and R24.3 as 2024.
- AutoCAD specialized toolsets (such as Architecture, Mechanical, Electrical, Map 3D, Plant 3D) need their own coverage labels; they must not be mixed into base AutoCAD instructions without warning.

## Offline boundary

All lesson text, diagrams, indexes, and demonstrations will be bundled locally. A lesson about cloud collaboration may explain its purpose and show an offline illustration, but the app will clearly state that the real cloud service requires connectivity and any required Autodesk entitlement.
