# AutoCAD official release-change index (working extraction)

Checked 2026-12-15. This is a verified starter extraction, **not yet the full item-by-item import**. Autodesk's consolidated New, Updated, and Obsolete reference pages cover changes since AutoCAD 2013 through 2027. Each record must keep its exact release/update heading, AutoCAD vs AutoCAD LT applicability, description, and source URL.

## Confirmed new commands and system variables

| Release heading | Item | Type | Autodesk-documented purpose |
|---|---|---|---|
| 2021 | BREAKATPOINT | Command | Breaks a selected object into two objects at a specified point. |
| 2021 | DWGHISTORY | Command | Opens Drawing History for a drawing stored with a supported cloud provider. |
| 2021 | MAKELISPAPP | Command | Compiles AutoLISP source files into a VLX application. |
| 2021 | XCOMPARE | Command | Compares an attached xref with the latest referenced drawing and highlights differences. |
| 2021 | LISPSYS | System variable | Controls the default AutoLISP development environment. |
| 2021.1 | BLOCKSYNCFOLDER | System variable | Sets the path for recent and favorite blocks. |
| 2022 | COUNT | Command | Counts and highlights instances of a selected object. |
| 2022 | COUNTTABLE | Command | Inserts a table containing block names and their counts. |
| 2022 | TRACE | Command | Opens and manages traces created in AutoCAD web/mobile workflows. |
| 2022 | PURGEAECDATA | Command | Removes invisible AEC data at the command prompt. |
| 2022 | BLOCKCREATEMODE | System variable | Controls selected-object behavior after BLOCK/-BLOCK. |
| 2022.1 | DISPSILHBLOCKS | System variable | Controls 3D solid silhouettes in blocks in 2D Wireframe. |
| 2023 | ARCTEXT | Command | Places text along an arc. |
| 2023 | COMMANDMACROS | Command | Opens the Command Macros palette. |
| 2023 | MARKUPASSIST / -MARKUPASSIST | Command | Analyzes imported markups and helps place callouts/revision clouds. |
| 2023 | MARKUPIMPORT / -MARKUPIMPORT | Command | Imports a marked-up drawing/image/PDF as a trace. |
| 2023.1 | PERFANALYZER | Command | Opens Performance Analyzer to diagnose slow or unresponsive operations. |
| 2024 | BREPLACE / -BREPLACE | Command | Replaces a selected block reference, with a command-line form. |
| 2024 | COPYFROMTRACE | Command | Copies objects from a trace into the drawing. |
| 2024.1 | ASSISTANTOPEN / ASSISTANTCLOSE | Command | Opens/closes Autodesk Assistant. |
| 2024.1 | ASSISTANTSTATE | System variable | Indicates whether Autodesk Assistant is open, closed, or hidden. |
| 2025 | ACTIVITYINSIGHTSOPEN / ACTIVITYINSIGHTSCLOSE | Command | Opens/closes Activity Insights. |
| 2025 | BCONVERT / -BCONVERT | Command | Converts selected geometry and identical instances into blocks. |
| 2025 | DETECT | Command | Displays the Detect palette and starts object detection. |
| 2025.1 | MLEADERLAYER | System variable | Specifies the default layer for new multileaders. |
| 2025.1 | BCONVERTINCLUDEEXISTINGBLOCKS | System variable | Controls whether existing block instances are selected by BCONVERT by default. |
| 2026 | BDETECT | Command | Displays Detect palette and manages objects eligible for conversion. |
| 2026 | BSEARCH / -BSEARCH | Command | Converts selected entities and identical instances into blocks. |
| 2026 | IMAGEASYNCWAIT | Command | Waits for raster images loading in the background to finish. |
| 2026 | IMAGEASYNC | System variable | Controls asynchronous image loading while opening a drawing. |
| 2026.1 | REVCLOUDLAYER | System variable | Specifies the default layer for new revision clouds. |
| 2026.1 | TABLELAYER | System variable | Specifies the default layer for new tables. |
| 2026.1 | VIEWPORTLAYER | System variable | Specifies the default layer for new viewports. |
| 2026.1.1 | SSMOPENMODE | System variable | Specifies how Sheet Set Manager opens cloud DST files. |
| 2027 | GEOMETRYCLEANUPOPEN / GEOMETRYCLEANUPCLOSE | Command | Opens/closes Geometry Cleanup for common geometry errors. |
| 2027 | CHECKOUT | Command | Checks out and modifies selected geometry in the Trace workspace. |
| 2027 | PUSHTOFORMAOPEN / PUSHTOFORMACLOSE | Command | Opens/closes the Push to Forma Data Management palette. |
| 2027 | CHECKOUTDISPLAYMODE | System variable | Controls visibility of checked-out objects in Trace and the drawing. |
| 2027.1 | CHECKOUTSUPPORT | System variable | Indicates whether CHECKOUT and the Check Out feature are available. |
| 2027.1.1 | CHECKOUT | Command availability update | CHECKOUT becomes available in AutoCAD LT as well as AutoCAD.
| 2027 | LAYOUTSPATIALFILTERS | System variable | Controls skipping regeneration of entities outside all viewports when switching layout tabs. |

## Confirmed obsolete, deprecated, or replaced entries

| Release heading | Item | Type | Documented status |
|---|---|---|---|
| 2021 | None | — | Autodesk lists no commands/system variables designated obsolete in this release. |
| 2022 | None | — | Autodesk lists no commands/system variables designated obsolete in this release. |
| 2023 | 3DTECHPREVIEW | System variable | Replaced by FASTSHADEDMODE. |
| 2024 | GEOLOCATEME | Command | Removed. |
| 2024 | PCINWIZARD | Command | Removed; PCP/PC2 plot-setting import is no longer supported. |
| 2025 | DWGHISTORY / DWGHISTORYCLOSE | Commands | Replaced by ACTIVITYINSIGHTSOPEN / ACTIVITYINSIGHTSCLOSE. |
| 2025 | DWGHISTORYSTATE | System variable | Replaced by ACTIVITYINSIGHTSSTATE. |
| 2025 | TRUSTEDDOMAINS | System variable | Removed. |
| 2026 | BCONVERT / -BCONVERT | Commands | Replaced by BSEARCH / -BSEARCH. |
| 2026 | DETECT | Command | Replaced by BDETECT. |
| 2021 Update 1 (listed in later obsolete reference) | ENABLEDSTLOCK | System variable | Deprecated; no longer used starting with AutoCAD 2021 Update 1. |
| 2026 | SSMDETECTMODE | System variable | Deprecated; no longer used starting with AutoCAD 2026.1.1. |
| 2027 | PSOUT | Command | Removed. |
| 2027 | SHAREDVIEWS / SHAREDVIEWSCLOSE / SHAREVIEW / -SHAREVIEW | Commands | Removed. |
| 2027 | OPENFROMWEBMOBILE / SAVETOWEBMOBILE | Commands | Removed; Autodesk directs users to Forma Data Management for online storage/sharing. |
| 2027 | PUSHTODOCSOPEN / PUSHTODOCSCLOSE | Commands | Replaced by PUSHTOFORMAOPEN / PUSHTOFORMACLOSE. |
| 2027 | PUSHTODOCSSTATE | System variable | Replaced by PUSHTOFORMASTATE. |

## How to interpret the index

- A release heading such as 2026.1 or 2027.1.1 is an update-level event, not simply the base-year release.
- A new command is not necessarily a new Ribbon button; those belong to separate Library categories and can link to the same canonical command.
- An obsolete item stays in the Library as a historical record with an explicit status and replacement relation.
- Product applicability matters: some commands are AutoCAD-only while others also apply to AutoCAD LT.
- The examples above are not exhaustive. The full official pages must be parsed and all rows imported before this dataset can be marked complete.

## Official Autodesk sources

- New commands/system variables: https://help.autodesk.com/cloudhelp/2027/ENU/AutoCAD-Core/files/GUID-B93A458E-1A7F-4090-A8CF-87A31C24E404.htm
- Updated commands/system variables: https://help.autodesk.com/view/ACD/2027/ENU/?guid=GUID-4FEBA606-95E0-4DC4-A116-257ED86DCD58
- Obsolete commands/system variables: https://help.autodesk.com/cloudhelp/2027/ENU/AutoCAD-Core/files/GUID-5647ACE3-412E-48A6-8C1B-6B0EE09F5E3F.htm
- About changes from AutoCAD 2013 through 2027: https://help.autodesk.com/view/OARX/2027/ENU/?guid=GUID-1B228E5E-AD48-4CE9-B844-9D2406C60AC6
