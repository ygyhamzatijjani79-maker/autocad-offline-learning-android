# AutoCAD release and API compatibility research

Checked against Autodesk Product Help on **2026-12-15**. Product scope: base AutoCAD, Windows desktop unless the source explicitly states otherwise.

## Release coverage

Autodesk's current AutoCAD release catalog returned releases **2021–2027**. It did not list 2028. Therefore 2028 is a requested future coverage slot, not a verified release entry. Do not invent 2028 commands, APIs, SDK identifiers, or compatibility data. Recheck when Autodesk publishes the release.

## .NET and ObjectARX SDK compatibility

| AutoCAD release | .NET target documented by Autodesk | ObjectARX SDK release |
|---|---|---|
| 2021 | .NET Framework 4.8 | 24.0 |
| 2022 | .NET Framework 4.8 | 24.1 |
| 2023 | .NET Framework 4.8 | 24.2 |
| 2024 | .NET Framework 4.8 | 24.3 |
| 2025 | .NET 8.0 | 25.0 |
| 2026 | .NET 8.0 | 25.1 |
| 2027 | .NET 10.0 | 26.0 |
| 2028 | Not published/verified | Not published/verified |

Autodesk's compatibility table also indicates that newer SDKs can support selected earlier AutoCAD releases. That does **not** mean every binary is automatically compatible; test and rebuild custom applications for the target release as Autodesk advises.

## ActiveX API release identifiers

| AutoCAD release | ActiveX ProgID major/minor |
|---|---|
| 2021 | `AutoCAD.Application.24` |
| 2022 | `AutoCAD.Application.24.1` |
| 2023 | `AutoCAD.Application.24.2` |
| 2024 | `AutoCAD.Application.24.3` |
| 2025 | `AutoCAD.Application.25` |
| 2026 | `AutoCAD.Application.25.1` |
| 2027 | `AutoCAD.Application.26` |
| 2028 | Not published/verified |

These ProgIDs are identifiers, not a complete list of API changes. Store the year-specific ActiveX API History references and their detailed class/member changes as separate records.

## API families must remain separate

- **Managed .NET:** managed AutoCAD API; store namespace, class, member, signature, availability, target framework, SDK version, and migration notes.
- **ObjectARX:** native C++ API; store SDK version, class/function, compatibility and migration details.
- **ActiveX:** COM automation; store ProgID, object/class, property/method/event, and release history. Autodesk states ActiveX is Windows-only.
- **AutoLISP:** language functions, Visual LISP/ActiveX extensions, reactors, and new/changed function references. Do not mix AutoLISP functions with command aliases.

## Autodesk's cross-release change indexes

Autodesk's *About the Changes in the Latest and Recent Releases* page states that command and system-variable references cover AutoCAD 2013 through 2027. Use all three companion indexes as separate datasets:
1. New Commands and System Variables
2. Updated Commands and System Variables
3. Obsolete Commands and System Variables

For every item, retain the release heading, product applicability (AutoCAD vs AutoCAD LT), description, change explanation, and source URL. A command that is listed as obsolete must remain searchable as a historical record with an explicit unavailable/replaced status, not be silently deleted.

## Source URLs

- Application compatibility / .NET SDK table: https://help.autodesk.com/view/OARX/2027/ENU/?guid=GUID-D54B0935-1638-4F97-8B37-1EC3635A1E71
- ObjectARX compatibility: https://help.autodesk.com/view/OARX/2027/ENU/?guid=GUID-C21B8F00-C7DE-4E44-8006-D5DC99199F31
- ActiveX API history index: https://help.autodesk.com/view/OARX/2027/ENU/?guid=GUID-F3522375-9407-48B7-BE25-E24BC07C5F23
- AutoLISP related developer references: https://help.autodesk.com/view/OARX/2027/ENU/?guid=GUID-7884190F-4603-4E9F-8FB3-0D683BD7C4C9
- New commands/system variables: https://help.autodesk.com/cloudhelp/2027/ENU/AutoCAD-Core/files/GUID-B93A458E-1A7F-4090-A8CF-87A31C24E404.htm
- Updated commands/system variables: https://help.autodesk.com/view/ACD/2027/ENU/?guid=GUID-4FEBA606-95E0-4DC4-A116-257ED86DCD58
- Obsolete commands/system variables: https://help.autodesk.com/view/ACD/2027/ENU/?guid=GUID-5647ACE3-412E-48A6-8C1B-6B0EE09F5E3F
- Cross-release change index (2013–2027): https://help.autodesk.com/view/OARX/2027/ENU/?guid=GUID-1B228E5E-AD48-4CE9-B844-9D2406C60AC6

## Import and deduplication rules

1. A logical API member has one canonical identity; versions are represented as availability/change history on that record.
2. Keep API family in the identity so a .NET method and an ActiveX method with similar names do not collide.
3. Keep product/platform/edition scope explicit (base AutoCAD, LT, specialized toolsets; Windows/macOS/web).
4. Store additions, updates, deprecations, replacements, and removals as events linked to the canonical record.
5. Keep source-specific records and citations; do not infer availability from a later version's documentation alone.
6. 2028 remains a pending slot until an Autodesk source exists.


## Update-level .NET runtime changes (important distinction)

The compatibility table above describes the base release SDK/runtime pairing. Autodesk's later update notes add update-specific runtime information:

- AutoCAD 2025.1.4 introduces .NET 10.0-related compatibility considerations. The base AutoCAD 2025 SDK/runtime row remains 25.0 / .NET 8.0 in the compatibility table; do not erase that base-release fact.
- AutoCAD 2026.1.2 also introduces .NET 10.0-related compatibility considerations. The base AutoCAD 2026 row remains 25.1 / .NET 8.0 in the compatibility table.
- Autodesk warns that corresponding updates must be applied to installed specialized toolsets and that object enablers may also need updates for affected vertical products.

This is why the Library must store both product release and update level (for example 2025.1.4 vs 2025 base) rather than one runtime label per marketing year.

Sources:
- AutoCAD 2025.1.4 update notes: https://help.autodesk.com/view/ACD/2025/ENU/index.html?guid=AUTOCAD_2025_UPDATES
- AutoCAD 2026.1.2 update notes: https://help.autodesk.com/view/ACD/2026/ENU/?guid=AUTOCAD_2026_UPDATES

## Confirmed AutoCAD 2027 developer API changes

### Managed .NET
Autodesk's 2027 What's New page lists new API members including:
- Autodesk.AutoCAD.Customization: ClassNames.kDraftAssist field.
- Autodesk.AutoCAD.DatabaseServices: Database.Equals and Database.GetHashCode.
- Autodesk.AutoCAD.Ribbon: EnableRevcloudLayerProperty and EnableViewportLayerProperty classes, properties and events.

The 2027 .NET Migration Guide states:
- AutoCAD 2027 breaks binary compatibility with AutoCAD 2025 and 2026; applications built for 2026 or earlier must be recompiled for 2027.
- Managed .NET applications must target .NET 10.0 for AutoCAD 2027.
- The guide identifies Context.IsPostScriptOut as a removed API member with no replacement.

Sources:
- Managed .NET What's New: https://help.autodesk.com/view/OARX/2027/ENU/?guid=OARX-ManagedRefGuide-What_s_New
- Managed .NET Migration Guide: https://help.autodesk.com/view/OARX/2027/ENU/?guid=OARX-ManagedRefGuide-_NET_Migration_Guide

### ObjectARX
Autodesk's 2027 ObjectARX What's New page lists additions across AcDb, AcGe, AcRx, global functions, MFC extension classes, and other groups. Examples include AcDbDate::fromTime, AcDbExtents::isValid/reset, AcDbLayout::hasThumbnail, and new geometry/vector helpers.

The 2027 ObjectARX Migration Guide states that 2027 is a binary-breaking release and applications built for 2026 or earlier must be recompiled. It also documents moved classes and deprecated members, including AcDbDwgFiler::readItem(ACHAR**) with the AcString overload shown as the replacement.

Sources:
- ObjectARX What's New: https://help.autodesk.com/view/OARX/2027/ENU/?guid=OARX-RefGuide-What_s_New
- ObjectARX Migration Guide: https://help.autodesk.com/view/OARX/2027/ENU/?guid=OARX-RefGuide-ObjectARX_Migration_Guide

### AutoLISP
Autodesk's What's New or Changed with AutoLISP reference records:
- 2021: Unicode-related updates to functions including ascii, chr, load, open, read-char, read-line, strlen, substr, multiple vl-file and vl-string functions, plus write-char/write-line. It also documents the AutoLISP Extension for Visual Studio Code and DCL support on Mac OS.
- 2022: no new or changed functions.
- 2023: no new or changed functions; AutoLISP became available on AutoCAD web for subscribers.
- 2024: no new or changed functions; AutoCAD LT for Windows gained AutoLISP and DCL with documented limitations.
- 2025: acet-load-expresstools was added for AutoCAD for Windows.
- 2026 and 2027: no new or changed AutoLISP functions are listed.

Source:
- AutoLISP What's New or Changed: https://help.autodesk.com/view/OARX/2027/ENU/?guid=GUID-037BF4D4-755E-4A5C-8136-80E85CCEDF3E

### ActiveX
Autodesk maintains release-specific ActiveX API history pages from AutoCAD 2021 through 2027. Store each release page as a separate versioned change source; do not infer that a ProgID increment alone describes all class/member changes.

Source index:
- https://help.autodesk.com/cloudhelp/2027/ENU/AutoCAD-ActiveX/files/GUID-F3522375-9407-48B7-BE25-E24BC07C5F23.htm

## Developer documentation structure to collect per release

For each of 2021–2027, collect the release-specific:
- Managed .NET What's New, Changed, Compatibility and Migration Guide.
- ObjectARX What's New, Changed, Compatibility and Migration Guide.
- ActiveX What's New and Changed history.
- AutoLISP What's New and Changed plus compatibility notes.
- DXF Reference and release-specific file-format notes where relevant.

Do not mark an API family complete merely because its compatibility/runtime table has been recorded. The member-level change lists still need extraction and deduplication.
