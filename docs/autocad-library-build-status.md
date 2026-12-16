# AutoCAD Library build status

Checked and committed on 2026-12-15 to branch `library/import-autocad-2021-system-variables`.

## Verified AutoCAD 2021 source indexes

| Dataset | Verified records / count | Source and qualification |
|---|---:|---|
| System-variable names | 847 | `default.svf`; captured profile snapshot, names only |
| CLI command names | 722 | `acad.CUIX` / `MenuGroup.cui`; deduplicated command-name index |
| PGP alias mappings | 400 retained rows | `acad.pgp`; 399 unique alias names because DDUCS has two targets |
| External command definitions | 9 | Separate PGP section; not ordinary aliases |
| Multiline style definitions | 1 | `acad.mln`; STANDARD |

Files:
- `app/src/main/assets/catalogue/system-variables-2021.json`
- `app/src/main/assets/catalogue/cli-commands-2021.json`
- `app/src/main/assets/catalogue/command-aliases-2021.json`
- `app/src/main/assets/catalogue/external-commands-2021.json`
- `app/src/main/assets/catalogue/multiline-styles-2021.json`

### Data-quality qualifications

- The 847 SVF records are names from one captured profile. They are not yet a full dictionary with Autodesk descriptions, defaults, valid values, or read/write flags. Captured values must not be presented as universal defaults.
- The PGP JSON has been programmatically recounted: 400 rows, 399 distinct alias names, and 9 external command definitions. CP's identical duplicate source mapping is retained once; both DDUCS targets are preserved. See `docs/autocad-2021-pgp-alias-count-audit.md`.
- The original `acad.pgp` is not present in the current working runtime for a fresh byte-level re-parse; this is an internal JSON/count audit, not a new source extraction.

## CUIX structural audit (source-level, not yet full Library records)

The corrected deduplicated count is **4,251 unique entries**:

| Category | Unique entries |
|---|---:|
| Menu macro definitions | 2,164 |
| CLI command names | 722 |
| Ribbon button definitions | 783 |
| Toolbar button bindings | 374 |
| Keyboard accelerator bindings | 42 |
| Pop-up menu definitions | 166 |
| **Total** | **4,251** |

The 1,542 unique macro-body strings are attached to macro definitions, not counted as separate command records. Ribbon and Toolbar controls are UI placements linked to macros, not automatically separate native commands. Earlier 4,299 total was corrected after structural deduplication. Details: `docs/autocad-2021-cuix-deduplication-audit.md` and `app/src/main/assets/catalogue/autocad-2021-cuix-audit.json`.

## Autodesk release and API research

Committed:
- `docs/autocad-official-release-change-index.md` — verified starter list of selected new/updated/obsolete command and system-variable changes; explicitly **not exhaustive**.
- `app/src/main/assets/catalogue/api-member-census-2021-2027.json` — official Autodesk Developer Help landing-page map for each release 2021–2027, API family taxonomy, deduplication rules, and separate fields for total/new/changed/removed counts.
- `docs/autocad-release-api-compatibility.md`
- `docs/version-coverage.md`
- `app/src/main/assets/catalogue/autocad-library-research-manifest.json`
- `app/src/main/assets/catalogue/library.schema.json`

Autodesk Developer Help landing pages have been located for all seven releases 2021–2027. The census file deliberately leaves total API member counts null until the full reference indexes are enumerated and canonical members deduplicated. In particular, Managed .NET What's New topic links, ObjectARX What's New topic links, and ActiveX changed-class rows are **delta evidence**, not total API member counts.

The new/obsolete command and system-variable index also remains a starter extraction. It must not be represented as the full set of release changes until every Autodesk row and applicable update heading has been parsed.

### New verified AutoCAD 2027 API delta import

Added `app/src/main/assets/catalogue/api-changes-2027.json` from Autodesk's 2027 Developer Help:
- Managed .NET: 9 new What's New topic rows, plus the documented .NET 10.0 migration target, one removed field (`Context.IsPostScriptOut`), and the changed `Autodesk.AutoCAD.Customization.Version` enum.
- ObjectARX: all 50 What's New topic rows captured as delta records (including overload topic rows), plus migration-guide records for moved, deprecated, and removed APIs. Autodesk explicitly says 2027 is binary-breaking and earlier applications must be recompiled.
- ActiveX: 4 class-version changes captured (25 → 26). These are class version changes, not a count of changed properties/methods/events.

These are release-delta imports, not total API member counts. The full 2027 ActiveX alphabetical reference index and ObjectARX/Managed .NET full reference indexes still need enumeration and deduplication; the same full-reference census remains outstanding for 2021–2026.

Added `app/src/main/assets/catalogue/api-changes-2026.json`:
- Managed .NET: 10 new What's New topic rows.
- ObjectARX: 15 new What's New topic rows.
- ActiveX: AcadApplication version 25.0 → 25.1; ProgID side-by-side installation caveat retained.
- Update note: AutoCAD 2026.1.2 introduces .NET 10.0 compatibility considerations, while Autodesk's base-release compatibility table still lists AutoCAD 2026 as .NET 8.0. These are stored as separate base-release vs update-level facts.

Added `app/src/main/assets/catalogue/api-changes-2025.json`:
- Managed .NET: 30 new What's New topic rows captured.
- ActiveX: 4 class-version changes captured (24 → 25).
- ObjectARX: the expected 2025 What's New GUID returned Autodesk Page Not Found during this extraction. This is marked unresolved, **not** interpreted as zero new APIs.

## Not changed

- App UI, logo, and Android source code were not changed.
- The old embedded catalogue has not been removed or replaced yet.
- No APK was built.
- The main branch was not changed.
- Research remains isolated on this branch until the complete Library datasets are verified.


### Expanded 2027 release-change extraction (2026-12-15)

Expanded `docs/autocad-official-release-change-index.md` with itemized Autodesk 2027 reference rows:
- New in 2027: 6 command records and 6 system-variable records.
- 2027.1: CHECKOUTSUPPORT system variable.
- 2027.1.1: CHECKOUT and CHECKOUTSUPPORT applicability updates for AutoCAD LT.
- Updated in 2027.1: 10 command change records.
- Updated in 2027: 7 command change records and 1 system-variable change record.
- Repeated command names are retained as separate release-change events, not added to unique command totals.
- AutoCAD vs AutoCAD LT applicability is preserved per Autodesk's tables.

This is a verified 2027-focused expansion only. The consolidated change index remains incomplete for earlier releases and still requires full item-by-item extraction of all new, updated, obsolete, and update-level entries. No total API census or full Library completion is claimed.


### Structured AutoCAD 2027 change dataset

Added `app/src/main/assets/catalogue/release-changes-2027.json` and validated it by parsing the committed JSON:
- 15 new/availability-change events (including update-level events).
- 18 updated-command/system-variable events.
- 33 total documented change events in this dataset.
- Applicability flags distinguish AutoCAD from AutoCAD LT.
- Repeated command names remain separate release/update events by design.

GitHub read-back validation succeeded. Branch comparison against `main`: 41 commits ahead, 0 behind. The dataset is limited to the extracted 2027 release/update rows; it does not represent the full 2021–2027 catalogue.


### Structured AutoCAD 2026 updated-change dataset

Added `app/src/main/assets/catalogue/release-updated-changes-2026.json`:
- 14 updated-command events across AutoCAD 2026, 2026.1, and 2026.1.1.
- 5 updated-system-variable events for AutoCAD 2026.
- 19 total change records, with release heading and AutoCAD/AutoCAD LT applicability retained.
- These records cover updated items only; they do not imply that the 2026 new/obsolete lists are complete.


### Verified AutoCAD 2021 baseline release-change dataset

Added `app/src/main/assets/catalogue/release-changes-2021.json` from Autodesk's 2021 New, Updated, and Obsolete reference pages:
- 26 introduction events: 11 commands and 15 system variables, including the 2021.1 BLOCKSYNCFOLDER addition.
- 12 updated events: 10 command events and 2 BLOCKNAVIGATE update events (2021 and 2021.1 headings are preserved separately).
- 0 obsolete events; Autodesk explicitly states that no commands or system variables were designated obsolete in 2021.
- 38 documented events total. These are baseline release-change events, not the full count of all 2021 commands or variables.
- AutoCAD vs AutoCAD LT applicability is preserved per Autodesk's tables.

The dataset is a verified first piece of the 2021 baseline, not a claim that the full command, variable, UI, or API reference Library is complete. Sources are embedded in the JSON dataset.


## AutoCAD 2021 detailed-reference enrichment (2026-12-15)

Added three baseline reference datasets:
- `command-reference-details-2021.json`: 23 commands with individually checked Autodesk 2021 pages, including summaries and command usage/prompts where available. This is a verified subset, not the complete 722-command inventory.
- `system-variable-reference-details-2021.json`: 21 variables with official descriptions, initial values, and saved-in locations from linked Autodesk 2021 pages. This is a verified subset, not the complete 847-variable inventory. Types, valid values, read-only status, and ranges remain pending where not stated by the cited pages. Newly verified security/startup variables include STARTMODE, TRUSTEDPATHS, and SECURELOAD.
- `api-reference-index-2021.json`: maps the official 2021 developer documentation families (AutoLISP, DCL, ActiveX/VBA, Managed .NET, ObjectARX, DXF, and JavaScript) and the compatibility identifiers. It does not claim full API member enumeration or totals.

The AutoCAD 2021 Developer Help landing page confirms separate reference sections for AutoLISP/DCL, ActiveX/VBA, Managed .NET, ObjectARX, JavaScript, and DXF. The full API member indexes still need to be enumerated and canonicalized before exact totals can be reported.

## Source availability limitation

The current branch contains the structural CUIX audit and normalized alias/system-variable/CLI name indexes, but the original `acad.CUIX`, `acad.pgp`, and `default.svf` source binaries/text are not present as independently readable files in the current repository working set. Detailed CUIX macro/control records must be generated from the original CUIX package, not reconstructed from aggregate counts. Profile-specific SVF values must not be presented as universal defaults.


### Additional 2021 command and shortcut enrichment

- `command-reference-details-2021.json` now contains 23 individually verified command records, including EXTEND, OFFSET, 3DMOVE, 3DORBIT, EXTRUDE, and LOFT. It remains a partial detail set against the 722-name command index.
- `shortcut-reference-2021.json` contains 5 common shortcut examples checked against Autodesk's 2021 Help. The CUIX audit counts 42 unique accelerator bindings; the 5 examples are not represented as the full accelerator inventory.
- No shortcut binding has been inferred from command aliases. PGP aliases and CUIx keyboard shortcuts remain distinct categories.


## Consolidated AutoCAD 2021 inventory count (2026-12-15)

Added `app/src/main/assets/catalogue/library-inventory-2021.json` with a deduplicated typed-inventory calculation:

- CUIX structural entries: **4,251** (this already includes the 722 CLI command names).
- Additional 2021 typed records outside that CUIX total: **1,257** (847 system-variable names + 400 unique PGP alias mappings + 9 external command definitions + 1 multiline style).
- Combined inventory count: **5,508** distinct typed entries (superseded historical six-family total; do not use as the current expanded total).
- Individually materialized records currently available for loading/search: **1,979** (722 commands + 847 system-variable names + 400 aliases + 9 external commands + 1 style).
- CUIX macro/control/menu/accelerator records not yet individually materialized: **3,529**. They remain aggregate counts only; no fabricated macro names, button definitions, menu structures or shortcut bindings have been generated.

This **5,508 is an inventory count, not a count of fully documented lessons or working app UI controls**. The command index and system-variable index remain partly name-only; the CUIX detailed records and full API member census remain incomplete. The 2022–2027 release-change and API datasets remain partial/delta evidence and are not added to this 2021 baseline count.


## Recomputed AutoCAD 2021 CUIX typed-entry inventory (2026-12-15)

The supplied `acad.CUIX` was re-parsed across 34 selected typed XML element families. The reproducible normalization removes source `UID` attributes and `ModifiedRev` child elements, preserves all other attributes, text, child order and references, and deduplicates exact normalized subtrees within each element type.

- Selected typed families: **34**
- Raw occurrences across those families: **11,142**
- Unique normalized typed records: **7,397**
- Additional 2021 baseline records outside CUIX: 847 system-variable names + 400 unique PGP alias mappings + 9 external command definitions + 1 multiline style = **1,257**
- Combined 2021 typed inventory under this scope: **8,654**

This supersedes the earlier manually assembled 7,399 CUIX / 8,656 combined count. It also supersedes any attempt to add the old six-family 4,251 count to the new count: that historical count used different category-specific identity rules and is not additive.

The count is **not** a count of unique native commands or independently executable tools. It includes typed definitions, menu items, UI placements/references, object-property metadata and workspace records. Nested elements such as `CLICommand` are counted in their own family as well as being present inside parent XML records. The prior 722 CLI command-name index remains distinct from 723 unique normalized `CLICommand` XML definitions.

The audit excludes layout-only Ribbon rows/separators/panel breaks and generic child nodes such as Name, Description and ModifiedRev. These are not treated as independent tools.

Machine-readable family counts and normalization rules: `app/src/main/assets/catalogue/autocad-2021-cuix-expanded-inventory.json`.

This completes the reproducible typed-entry count for the selected CUIX families. It does **not** complete the full descriptive Library, API member census, 2022–2027 release history or app integration. No UI, HTML, buttons, Home, History, About or `main` branch was changed.


## Reproducible CUIX extraction utility

Added `tools/import_autocad_cuix.py`. It reads the supplied CUIX ZIP, parses all `.cui` XML parts, emits the selected typed record families, preserves source UIDs/part provenance, and applies the same per-family normalized-subtree deduplication rule documented in the expanded inventory JSON.

Usage:
```bash
python tools/import_autocad_cuix.py acad.CUIX autocad-2021-cuix-records.json
```

The importer is a source-extraction utility only; it has not yet been wired into the Android app or the new JavaScript Library runtime.


## Additional AutoCAD 2021 command-reference verification (2026-12-15)

Added two individually checked Windows desktop command records to `command-reference-details-2021.json`:
- `CHAMFER`: 2D distance/angle methods, trim behavior, Multiple option, and separate 3D solid/surface workflow (not available in AutoCAD LT).
- `JOIN`: supported source-object types, exclusions, and source-object-dependent joining rules.

Both records link directly to Autodesk's 2021 command reference pages. The detailed command subset is now **22 / 722 indexed command names**; it remains partial. The manifest was updated to the same count and the command JSON was written back successfully. No app UI, logo, Android source, `main` branch, or APK was changed.


### AutoCAD LT 2021 command-line array detail

Added `-ARRAY` as a separate command record in `command-reference-details-2021.json`, scoped specifically to **AutoCAD LT / Windows desktop**. The verified 2021 Help page documents the legacy nonassociative 2D rectangular and polar workflows, spacing and angle prompts, SNAPANG behavior, MaxArray limit, and the fact that path arrays and 3D levels require `ARRAY`. The verified detailed-command subset is now **23 / 722 indexed names**. This does not imply that `-ARRAY` and `ARRAY` are interchangeable, nor that the full inventory is complete.


### Additional AutoCAD 2021 3D command-reference enrichment (2026-12-15)

Added two individually verified Windows desktop command records to `command-reference-details-2021.json`:
- `REVOLVE`: solid/surface generation around an axis; supported profile types; axis definition; positive/negative angle direction; and restrictions on block-contained or self-intersecting geometry.
- `SWEEP`: solid/surface generation along a path; supported profile/path types; Mode, Alignment, Base Point, Scale, Twist and Bank options; and the interaction with `DELOBJ` for associative surfaces.

Both records are based on Autodesk AutoCAD 2021 command-reference pages and the 2021 modeling overview. The individually verified command-detail subset is now **25 records** against the 722-name CLI command index. It remains partial. No app UI, logo, Android source, `main` branch, or APK was changed.


### Additional AutoCAD 2021 surface-command reference enrichment (2026-12-15)

Added two more individually verified Windows desktop command records:
- `SURFNETWORK`: U/V direction networks, curve and edge-subobject selection, associativity, and Bulge Magnitude behavior.
- `SURFOFFSET`: offset distance and direction, Both Sides, Solid, Connect, and Expression options.

Both records use Autodesk AutoCAD 2021 command-reference pages. The individually verified command-detail subset is now **27 / 722 indexed command names**. This remains a partial reference subset; pages found only in later releases were not imported as 2021 documentation. No UI, logo, Android source, `main` branch, or APK was changed.


### Additional AutoCAD 2021 surface and conversion command details (2026-12-15)

Added three individually verified Windows desktop command records:
- `PLANESURF`: planar surface creation from a rectangular work-plane region or supported closed profile objects; SURFU/SURFV display controls.
- `CONVTOSURFACE`: eligible source-object types, smooth/faceted mesh conversion, SMOOTHMESHCONVERT, and DELOBJ behavior.
- `CONVTONURBS`: conversion of 3D solids and procedural surfaces to NURBS surfaces, including the documented prerequisite for mesh objects.

The pages are from Autodesk AutoCAD 2021 Help. The verified detail subset is now **30 / 722** command names; it remains partial. Later-release-only pages and Mac-only documentation were not treated as Windows 2021 sources.


### Additional AutoCAD 2021 point-cloud command detail (2026-12-15)

Added one individually verified Windows desktop command record to `command-reference-details-2021.json`:
- `POINTCLOUDCROPSTATE`: select a point cloud, save its current crop state under a name, restore a named state, delete one or more named states (comma-separated), delete all saved states with `*`, or list saved states with `?`.

The record is based on Autodesk's AutoCAD 2021 command page: https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-Core/files/GUID-E8460430-A6AA-4969-A8B5-056B243EF0D7.htm. The individually verified detail subset is now **31 / 722** command names. This is a small, verified increment—not completion of the requested command reference. The manifest count was synchronized. No UI, logo, Android source, `main` branch, or APK was changed.


### AutoCAD 2021 command-reference verification update (2026-12-15)

Added the `STRETCH` command as an individually verified Windows desktop AutoCAD 2021 record. The Autodesk 2021 page documents crossing-window/polygon selection, endpoint and vertex behavior, move-versus-stretch selection semantics, unsupported object types, and displacement prompts. The command-detail dataset now contains **32 / 722** individually verified records. The manifest's duplicated coverage counters have been synchronized to 32. This remains a partial reference subset; no command detail has been fabricated from later-release-only pages. No UI, logo, Android source, `main` branch, or APK was changed.


### Bulk AutoCAD 2021 command-reference import (2026-12-15)

Imported 13 additional command records together in one batch, each linked to its individual Autodesk AutoCAD 2021 command page: ATTEDIT, DIMDIAMETER, DIMLINEAR, SUBTRACT, INSERT, SLICE, AREA, OVERKILL, AUDIT, INTERSECT, CYLINDER, EXPORT, and UNION. Each record includes a concise purpose, supported workflow/options where documented, Windows desktop scope, release verification, and source URL.

The detailed command-reference dataset now contains **45 / 722** individually verified command records. Manifest counters and imported-file metadata were synchronized. This is still a verified subset, not the requested 300-command target or a complete command reference. No app UI, logo, Android source, main branch, or APK was changed.


### Bulk AutoCAD 2021 command-reference batch (2026-12-16)

Imported **50 new command entries in one batch**: ALIGN, 3DALIGN, BEDIT, ARRAYPATH, ARRAYPOLAR, ARRAYRECT, ATTDEF, ATTSYNC, BLOCK, BLOCKSPALETTE, BCLOSE, BSAVE, BATTMAN, BACTION, BACTIONBAR, BACTIONTOOL, BCPARAMETER, BPARAMETER, BVSTATE, BVHIDE, BVSHOW, COPY, COPYBASE, COPYCLIP, PASTECLIP, PASTEBLOCK, PASTEORIG, DIMANGULAR, DIMARC, DIMBASELINE, DIMCONTINUE, DIMRADIUS, DIMALIGNED, DIMORDINATE, DIMCENTER, DIST, ID, LIST, MATCHPROP, MIRROR, MOVE, ROTATE, SCALE, FILLET, BOUNDARY, MTEXT, TEXT, TABLE, ZOOM, PROPERTIES. All 50 names were checked against the supplied AutoCAD 2021 Windows CUIX CLI command-name index and were not duplicates of the previous reference records.

Verification is deliberately tiered: 3 records (ALIGN, 3DALIGN, BEDIT) have individually checked Autodesk AutoCAD 2021 command pages; the other 47 are clearly marked as index-backed catalogue summaries linked to relevant official 2021 Help topic pages. They are useful concise reference entries, but are **not** counted as individually verified full command pages. The dataset now has 95 entries total: 34 individually verified pages and 47 index-backed summaries.

Manifest metadata was updated separately so the 47 summary records are not misrepresented as individually verified official command pages. The app UI, logo, Android source, main branch, and APK remain unchanged.


### Second bulk AutoCAD 2021 command-reference batch (2026-12-16)

Imported **50 additional command entries in one batch**: ARC, RECTANG, PLINE, POLYGON, ELLIPSE, SPLINE, DONUT, POINT, DIVIDE, MEASUREGEOM, BREAK, LENGTHEN, EXPLODE, PEDIT, SPLINEDIT, GROUP, UNGROUP, PURGE, RECOVER, WBLOCK, XREF, XATTACH, XCLIP, PDFATTACH, PDFCLIP, IMAGEATTACH, IMAGECLIP, DRAWORDER, HATCHEDIT, GRADIENT, LAYERSTATE, LAYISO, LAYOFF, LAYON, LAYFRZ, LAYTHW, LAYLCK, LAYULK, MLEADER, QLEADER, DIMSTYLE, DIMEDIT, DIMSPACE, DIMBREAK, DIMTEDIT, UNITS, LIMITS, OSNAP, DSETTINGS, SETVAR. All 50 names were checked against the supplied AutoCAD 2021 Windows CUIX CLI command-name index and confirmed absent from the previous detail dataset before import.

These 50 entries are explicitly classified as **index-backed catalogue summaries**. Their source links point to relevant official Autodesk 2021 Help topics (drawing basics, text/annotation, layer management, XREF/XCLIP, PURGE, WBLOCK); they are not counted as individually verified command pages and do not claim to reproduce every prompt or option. The dataset now contains **145 unique records: 48 individually checked Autodesk 2021 command pages and 97 index-backed summaries**, against 722 indexed command names. Manifest counters and import metadata were synchronized. No UI, logo, Android source, main branch, or APK was changed.


### Inventory clarification and PGP alias batch (2026-12-16)

The headline inventory figures are different categories and must not be conflated: **11,142** is the raw occurrence count across 34 selected CUIX XML element families; **7,397** is the deduplicated expanded CUIX typed-record count; **8,654** is the combined typed inventory after adding 1,257 non-CUIX records; **722** is the unique Windows CUIX CLI command-name count. The 8,654 typed records include UI placements, references, menu items, property metadata, and workspace records, so they are not 8,654 unique native commands or lessons. This is documented in `library-inventory-2021.json` and `autocad-2021-cuix-expanded-inventory.json`.

Imported the complete **400 PGP alias-to-target mappings** into `command-alias-reference-details-2021.json` in one bulk operation. The 400 mappings contain 399 distinct alias names because `DDUCS` has two different targets; both mappings are retained. These are command-line shortcuts mapped to command targets, not additional native commands. The detail dataset and manifest were read back after commit and both report all 400 mappings. This expands the library beyond command names without inflating the 722-command count or 8,654 structural inventory.


### Complete AutoCAD 2021 system-variable name import (2026-12-16)

Expanded `system-variable-reference-details-2021.json` from the previously documented subset to **all 847 system-variable names** in the supplied `default.svf` snapshot. The existing 21 documented records were retained. Variables listed in Autodesk's 2021 New Commands and System Variables Reference receive its published descriptions; the other entries are explicitly marked as source-indexed and include the correct general SETVAR workflow without inventing defaults, types, valid ranges, or read/write flags. The manifest now records complete name coverage while keeping detailed behavior documentation as a separate ongoing task. No app UI, logo, Android source, main branch, or APK was changed.


### Complete AutoCAD 2021 command-name index import (2026-12-16)

Expanded `command-reference-details-2021.json` to cover all **722 names** in the supplied `acad.CUIX` Windows CLI command index, retaining the existing 145 reference entries and adding 581 source-indexed records, for 726 total reference records including 4 legacy entries outside the current index in one bulk import. New records are categorized for offline search (3D modeling, annotation, layers/properties, blocks/references, drafting/measurement, view/UCS, file/plot, visualization, selection, and general commands). Individually checked Help pages and concise summaries remain separately marked; newly indexed entries are not represented as page-verified or as necessarily standalone native commands. The manifest now records complete command-index name coverage. No UI, logo, Android source, main branch, or APK was changed.


## Source files reopened and re-imported (2026-12-16)

The user re-uploaded `default.svf` and `autocard learning app_024233.zip`. The ZIP contains `acad.CUIX`, `acad.mln`, and `acad.pgp`. All four source files were opened and parsed again in this turn.

- `default.svf`: all 847 captured name/value records are now stored in five TSV catalogue assets. Nine user-profile filesystem paths were redacted. The values are from one captured profile and must not be presented as universal defaults.
- `acad.pgp`: all 401 raw alias mappings and all 9 external command definitions are stored in two TSV source-extraction assets. This preserves the repeated CP mapping and both DDUCS targets; the normalized alias catalogue contains 400 unique mappings across 399 alias names.
- `acad.mln`: one STANDARD MLSTYLE record with 13 group-code/value pairs; existing catalogue record now includes MLSTYLE usage guidance.
- `acad.CUIX`: all 17 XML parts were scanned; the package contains 49,348 XML element occurrences across 112 distinct element types. Exact tag counts and all 17 part names are in `cuix-element-type-census-2021.json`. The previously selected 34-family inventory remains 7,397 normalized unique typed records. The full 49,348 individual node payloads have not yet been imported as searchable app catalogue records; do not call the CUIX import complete until that is done.

Detailed ledger: `docs/autocad-2021-source-import-ledger.md`.
