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


## Expanded AutoCAD 2027 new/updated reference extraction

The following rows were transcribed from Autodesk's consolidated 2027 reference pages on 2026-12-15. Release/update headings and AutoCAD vs AutoCAD LT applicability are retained. This section expands the starter list; it does not make the 2021–2027 index exhaustive.

### New commands and system variables — 2027

| Release heading | Item | Type | AutoCAD | AutoCAD LT | Autodesk-documented purpose |
|---|---|---|---:|---:|---|
| 2027 | CHECKOUT | Command | Yes | No | Checks out and modifies selected geometry in the Trace workspace. |
| 2027 | GEOMETRYCLEANUPCLOSE | Command | Yes | Yes | Closes the Geometry Cleanup palette. |
| 2027 | GEOMETRYCLEANUPOPEN | Command | Yes | Yes | Opens Geometry Cleanup to review potential gap, overshoot, undershoot, and angular errors. |
| 2027 | GEOMETRYERRORREVIEWCLOSE | Command | Yes | Yes | Closes the Geometry Cleanup review window. |
| 2027 | PUSHTOFORMACLOSE | Command | Yes | Yes | Closes the Push to Forma Data Management palette. |
| 2027 | PUSHTOFORMAOPEN | Command | Yes | Yes | Opens Push to Forma Data Management to upload selected layouts as PDFs. |
| 2027 | CHECKOUTDISPLAYMODE | System variable | Yes | Yes | Controls visibility of checked-out objects in Trace and the drawing. |
| 2027 | CHECKOUTFADECTL | System variable | Yes | Yes | Controls fading when TRACEMODE is inactive. |
| 2027 | GEOMETRYCLEANUPSTATE | System variable | Yes | Yes | Reports whether Geometry Cleanup is open or closed. |
| 2027 | GEOMETRYCLEANUPZOOMPAN | System variable | Yes | Yes | Controls automatic zooming to highlighted instances from the Geometry Cleanup tree. |
| 2027 | LAYOUTSPATIALFILTERS | System variable | Yes | Yes | Controls skipping regeneration of entities outside all viewports when switching layout tabs. |
| 2027 | PUSHTOFORMASTATE | System variable | Yes | Yes | Reports whether the Push to Forma Data Management palette is open or closed. |
| 2027.1 | CHECKOUTSUPPORT | System variable | Yes | No | Reports whether CHECKOUT and the Check Out feature are available. |
| 2027.1.1 | CHECKOUT | Command availability update | Yes | Yes | CHECKOUT becomes available in AutoCAD LT. |
| 2027.1.1 | CHECKOUTSUPPORT | System variable availability update | Yes | Yes | CHECKOUTSUPPORT becomes available in AutoCAD LT. |

### Updated commands and system variables — 2027

| Release heading | Item | Type | AutoCAD | AutoCAD LT | How Autodesk says it changed |
|---|---|---|---:|---:|---|
| 2027.1 | ARRAYEDIT | Command | Yes | Yes | In-place associative-array editing no longer switches visual style from 2D Wireframe to Wireframe (Fast). |
| 2027.1 | ASSISTANTOPEN | Command | Yes | Yes | Assistant functionality enhanced; personalized recommendations added. |
| 2027.1 | ATTDEF | Command | Yes | Yes | Ctrl+A in the Default text box selects all text. |
| 2027.1 | ATTEDIT | Command | Yes | Yes | Ctrl+A in a Value text box selects all text. |
| 2027.1 | CHECKOUT | Command | Yes | No | General usability enhancements. |
| 2027.1 | EATTEDIT | Command | Yes | Yes | Ctrl+A in a Value text box selects all text. |
| 2027.1 | EXTERNALREFERENCES | Command | Yes | Yes | Paths of missing DREF references can be updated; DREF support is Civil 3D only. |
| 2027.1 | OPTIONS | Command | Yes | Yes | Trusted paths are searched recursively for Connected Support files. |
| 2027.1 | SAVEAS | Command | Yes | Yes | Performs a full save rather than an incremental save. |
| 2027.1 | SHEETSET | Command | Yes | Yes | Multiple sheets can be selected and common properties edited. |
| 2027 | BAUTHORPALETTE | Command | Yes | Yes | Authoring palettes can load from an Autodesk project for a project-aware drawing. |
| 2027 | CUI | Command | Yes | Yes | Partial customization (CUIX) files can load from an Autodesk project. |
| 2027 | CUSTOMIZE | Command | Yes | Yes | Adds a Current Project placeholder palette for palettes loaded through Connected Support Files. |
| 2027 | EXPORT | Command | Yes | Yes | No longer exports EPS/PS; Autodesk recommends configuring a PC3 and using PLOT. |
| 2027 | EXTERNALREFERENCES | Command | Yes | Yes | Adds support for connected external reference drawings and updating missing reference paths. |
| 2027 | OPTIONS | Command | Yes | Yes | Tool Palette, Authoring Palette, and Customization Files paths become project-aware. |
| 2027 | TOOLPALETTES | Command | Yes | Yes | Tool palettes can load from an Autodesk project for a project-aware drawing. |
| 2027 | FASTSHADEDMODE | System variable | Yes | No | Realistic visual style is supported in Fast Shaded mode. |

The two tables intentionally preserve repeated command names when Autodesk documents a separate release/update event. They are change records, not additional unique command definitions.

### Source pages for this extraction

- New commands/system variables: https://help.autodesk.com/cloudhelp/2027/ENU/AutoCAD-Core/files/GUID-B93A458E-1A7F-4090-A8CF-87A31C24E404.htm
- Updated commands/system variables: https://help.autodesk.com/view/ACD/2027/ENU/?guid=GUID-4FEBA606-95E0-4DC4-A116-257ED86DCD58


## Verified AutoCAD 2021 baseline release events

The following records were transcribed from Autodesk's AutoCAD 2021 New, Updated, and Obsolete reference pages. The structured dataset is `app/src/main/assets/catalogue/release-changes-2021.json`.

### New commands and system variables — 2021

| Release heading | Item | Type | AutoCAD | AutoCAD LT | Autodesk-documented purpose |
|---|---|---|---:|---:|---|
| 2021 | BREAKATPOINT | Command | Yes | Yes | Breaks a selected object into two objects at a specified point. |
| 2021 | DWGHISTORY | Command | Yes | Yes | Opens Drawing History for supported cloud-stored drawings. |
| 2021 | DWGHISTORYCLOSE | Command | Yes | Yes | Closes the Drawing History palette. |
| 2021 | -INSERTCONTENT | Command | Yes | Yes | Command-line insertion of a drawing or block. |
| 2021 | MAKELISPAPP | Command | Yes | No | Compiles AutoLISP source files into a VLX application. |
| 2021 | -PAGESETUP | Command | Yes | Yes | Command-line PAGESETUP variant for scripts and customization. |
| 2021 | REVCLOUDPROPERTIES | Command | Yes | Yes | Controls approximate revision-cloud arc chord length. |
| 2021 | XCOMPARE | Command | Yes | Yes | Compares an attached external reference with its latest referenced drawing state. |
| 2021 | XCOMPARECLOSE | Command | Yes | Yes | Closes Xref Compare and ends comparison. |
| 2021 | XCOMPARERCNEXT | Command | Yes | Yes | Moves to the next Xref Compare change set. |
| 2021 | XCOMPARERCPREV | Command | Yes | Yes | Moves to the previous Xref Compare change set. |
| 2021.1 | BLOCKSYNCFOLDER | System variable | Yes | Yes | Sets the storage path for recent and favorite blocks. |
| 2021 | BLOCKSRECENTFOLDER | System variable | Yes | Yes | Sets the storage path for recently inserted or created blocks. |
| 2021 | COMPARESHOWCONTEXT | System variable | Yes | Yes | Controls visibility of objects not used in an external-reference comparison. |
| 2021 | DWGHISTORYSTATE | System variable | Yes | Yes | Reports whether Drawing History is open or closed. |
| 2021 | LISPSYS | System variable | Yes | No | Controls the default AutoLISP development environment launched by VLISP. |
| 2021 | REVCLOUDAPPROXARCLEN | System variable | Yes | Yes | Stores the approximate arc length for revision clouds. |
| 2021 | REVCLOUDARCVARIANCE | System variable | Yes | Yes | Controls varying or uniform revision-cloud arc lengths. |
| 2021 | RTREGENAUTO | System variable | Yes | Yes | Controls automatic regeneration during real-time pan and zoom. |
| 2021 | TEXTGAPSELECTION | System variable | Yes | Yes | Controls selection of text objects in gaps between characters. |
| 2021 | TRIMEDGES | System variable | Yes | Yes | Controls trimming/extending to hatches in Quick mode. |
| 2021 | TRIMEXTENDMODE | System variable | Yes | Yes | Controls whether TRIM and EXTEND use streamlined inputs by default. |
| 2021 | XCOMPAREBAKPATH | System variable | Yes | Yes | Specifies the external-reference comparison backup path. |
| 2021 | XCOMPAREBAKSIZE | System variable | Yes | Yes | Sets the external-reference comparison backup-folder size. |
| 2021 | XCOMPARECOLORMODE | System variable | Yes | Yes | Switches the visual effect used during external-reference comparison. |
| 2021 | XCOMPAREENABLE | System variable | Yes | Yes | Enables external-reference comparison. |

### Updated commands and system variables — 2021 / 2021.1

| Release heading | Item | Type | AutoCAD | AutoCAD LT | Change |
|---|---|---|---:|---:|---|
| 2021 | -BLOCK | Command | Yes | Yes | Adds a Mode option to control the effect on source objects. |
| 2021 | BLOCKSPALETTE | Command | Yes | Yes | Libraries tab gains previews/list view and Recent blocks can sync across devices. |
| 2021 | COMPAREEXPORT | Command | Yes | Yes | Snapshot availability is announced; snapshot no longer opens automatically. |
| 2021 | EXTEND | Command | Yes | Yes | Default changes to Quick mode, governed by TRIMEXTENDMODE. |
| 2021 | -INSERT | Command | Yes | Yes | Adds Explode and Repeat command-line options. |
| 2021 | MEASUREGEOM | Command | Yes | Yes | Quick mode measures enclosed area and perimeter in plan view. |
| 2021 | REVCLOUD | Command | Yes | Yes | Uses a single approximate chord length; Properties identifies a Revcloud object. |
| 2021 | TRIM | Command | Yes | Yes | Default changes to Quick mode; selected objects that cannot be trimmed are deleted. |
| 2021 | VLISP | Command | Yes | No | Opens Visual LISP IDE or VS Code according to preference. |
| 2021 | -WBLOCK | Command | Yes | Yes | Adds a Mode option to control block-creation effect on source objects. |
| 2021.1 | BLOCKNAVIGATE | System variable | Yes | Yes | Changes take effect without restarting AutoCAD. |
| 2021 | BLOCKNAVIGATE | System variable | Yes | Yes | Folder paths are supported in the Blocks palette Libraries tab. |

Autodesk's obsolete-reference page explicitly says no commands or system variables were designated obsolete in AutoCAD 2021. This is recorded as zero obsolete events for the 2021 release, not as a statement about other releases.

### Official 2021 source pages

- New: https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-Core/files/GUID-B93A458E-1A7F-4090-A8CF-87A31C24E404.htm
- Updated: https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-Core/files/GUID-4FEBA606-95E0-4DC4-A116-257ED86DCD58.htm
- Obsolete: https://help.autodesk.com/cloudhelp/2024/ENU/AutoCAD-Core/files/GUID-5647ACE3-412E-48A6-8C1B-6B0EE09F5E3F.htm
