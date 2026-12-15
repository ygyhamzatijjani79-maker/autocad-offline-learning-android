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
- `command-reference-details-2021.json`: 13 commands with individually checked Autodesk 2021 pages, including summaries and command usage/prompts where available. This is a verified subset, not the complete 722-command inventory.
- `system-variable-reference-details-2021.json`: 15 variables with official descriptions, initial values, and saved-in locations from linked Autodesk 2021 pages. This is a verified subset, not the complete 847-variable inventory. Types, valid values, read-only status, and ranges remain pending where not stated by the cited pages.
- `api-reference-index-2021.json`: maps the official 2021 developer documentation families (AutoLISP, DCL, ActiveX/VBA, Managed .NET, ObjectARX, DXF, and JavaScript) and the compatibility identifiers. It does not claim full API member enumeration or totals.

The AutoCAD 2021 Developer Help landing page confirms separate reference sections for AutoLISP/DCL, ActiveX/VBA, Managed .NET, ObjectARX, JavaScript, and DXF. The full API member indexes still need to be enumerated and canonicalized before exact totals can be reported.

## Source availability limitation

The current branch contains the structural CUIX audit and normalized alias/system-variable/CLI name indexes, but the original `acad.CUIX`, `acad.pgp`, and `default.svf` source binaries/text are not present as independently readable files in the current repository working set. Detailed CUIX macro/control records must be generated from the original CUIX package, not reconstructed from aggregate counts. Profile-specific SVF values must not be presented as universal defaults.


### Additional 2021 command and shortcut enrichment

- `command-reference-details-2021.json` now contains 14 individually verified command records, including LAYER. It remains a partial detail set against the 722-name command index.
- `shortcut-reference-2021.json` contains 5 common shortcut examples checked against Autodesk's 2021 Help. The CUIX audit counts 42 unique accelerator bindings; the 5 examples are not represented as the full accelerator inventory.
- No shortcut binding has been inferred from command aliases. PGP aliases and CUIx keyboard shortcuts remain distinct categories.


## Consolidated AutoCAD 2021 inventory count (2026-12-15)

Added `app/src/main/assets/catalogue/library-inventory-2021.json` with a deduplicated typed-inventory calculation:

- CUIX structural entries: **4,251** (this already includes the 722 CLI command names).
- Additional 2021 typed records outside that CUIX total: **1,257** (847 system-variable names + 400 unique PGP alias mappings + 9 external command definitions + 1 multiline style).
- Combined inventory count: **5,508** distinct typed entries.
- Individually materialized records currently available for loading/search: **1,979** (722 commands + 847 system-variable names + 400 aliases + 9 external commands + 1 style).
- CUIX macro/control/menu/accelerator records not yet individually materialized: **3,529**. They remain aggregate counts only; no fabricated macro names, button definitions, menu structures or shortcut bindings have been generated.

This **5,508 is an inventory count, not a count of fully documented lessons or working app UI controls**. The command index and system-variable index remain partly name-only; the CUIX detailed records and full API member census remain incomplete. The 2022–2027 release-change and API datasets remain partial/delta evidence and are not added to this 2021 baseline count.


## Expanded AutoCAD 2021 CUIX inventory (2026-12-15)

The user-supplied `acad.CUIX` was reopened and parsed as a ZIP package. It contains 19 CUI/XML data parts plus package metadata/relationship files. The expanded audit now includes additional typed families omitted from the earlier six-family 4,251 count.

- Earlier six-family structural baseline: **4,251** (macro definitions, CLI command names, Ribbon command buttons, Toolbar button bindings, keyboard accelerators, pop-up menu definitions).
- Additional unique typed XML records: **3,148**, deduplicated within each element family after removing source UID attributes and ModifiedRev/Revision nodes while preserving element type, names, aliases, attributes, text, child order and references.
- Expanded CUIX typed-entry inventory: **7,399**.
- Additional non-CUIX records from the 2021 baseline: 847 system-variable names, 400 unique PGP alias mappings, 9 external command definitions and 1 multiline style.
- Combined 2021 typed inventory count under these rules: **8,656**.

The additional 3,148 records include Ribbon toggle/button/split/control/gallery/dropdown definitions, Ribbon tabs/panels/selectors, Toolbar controls/flyouts/toolbars, pop-up menu items, Screen and Tablet menus/items, double-click actions, mouse/digitizer items, override items, image menus/items, Quick Access Toolbar items, Quick Properties and Rollover object/property metadata, and workspace/configuration records.

**Counting qualification:** 7,399 and 8,656 are typed-entry inventory counts, not counts of distinct native AutoCAD commands or independently executable tools. Menu items and UI placements, references, object-property metadata and workspace configuration are included as their own typed records. Deduplication is within each XML element family; semantically similar records in different families are not collapsed because they have different roles. Do not add the 722 CLI command names again: they are already inside the 4,251 baseline. Raw occurrence totals are not presented as a grand total because source lists overlap and represent different layers.

Detailed machine-readable audit: `app/src/main/assets/catalogue/autocad-2021-cuix-expanded-inventory.json`.

This completes the expanded structural count of the supplied CUIX, but does **not** complete the full descriptive Library: command/system-variable explanations, API member census, full 2022–2027 release history, and application integration remain separate unfinished work. No app UI or `main` branch was changed.
