# AutoCAD 2021 source deduplication audit

## Sources inspected
- Uploaded archive: `autocard learning app.zip`
- CUIX: `acad.CUIX`
- PGP: `acad.pgp`
- MLN: `acad.mln`
- Separate uploaded SVF: `default.svf`

All four files are AutoCAD 2021 source material supplied by the user. The audit is an inventory of these exact files, not a claim that the full extracted records have already been imported into the Android app.

## CUIX counts

| Source object | Raw occurrences | Unique retained | Identity rule |
|---|---:|---:|---|
| Menu macro definitions | 2,199 | 2,164 | Case-insensitive macro name + exact normalized command body + case-insensitive CLI command. Keep every source UID and other metadata. |
| Non-empty command macro strings | 2,142 | 1,542 distinct strings | Exact command body after trimming outer whitespace. These are stored on macro records, not counted as separate command entries. |
| Non-empty CLI command names | 1,114 | 722 | Trimmed uppercase command name. Keep links to all macro definitions that use the name. |
| Ribbon command buttons | 986 | 783 | Exact button attributes excluding source UID; retain source UIDs and placements. |
| Toolbar buttons | 483 | 374 | 81 separators excluded; remaining occurrences deduplicated by case-insensitive display name + linked MenuMacroID. |
| Keyboard accelerator definitions | 42 | 42 | Distinct key-combination/action bindings. There are 36 distinct key-combination strings. |
| Pop-up menus | 186 | 166 | Deduplicate normalized menu name, aliases, and ordered item definitions (separator/name reference/macro reference/DIESEL flag); exclude source UIDs. |

### Corrected CUIX unique-entry total

**4,251 unique entries** across the selected object types:
- 2,164 menu macro definitions
- 722 CLI command-name records
- 783 Ribbon button definitions
- 374 Toolbar button bindings
- 42 keyboard accelerator bindings
- 166 pop-up menu definitions

The 1,542 unique macro-body strings are data attached to macro definitions, not separate command records. Ribbon and Toolbar controls are UI placements linked to macros; they are not automatically additional native commands.

**Correction:** an earlier preliminary total of 4,299 counted all 402 non-separator Toolbar occurrences and all 186 pop-up menu source UIDs as unique. A stricter structural deduplication found 374 unique Toolbar bindings and 166 unique pop-up menu definitions, correcting the total to 4,251.

## Cross-reference checks
- 1,717 distinct macro IDs are referenced by the scanned CUIX UI files.
- All 1,717 references resolve to a macro definition in MenuGroup.cui.
- 482 macro definitions are not referenced by the scanned MacroRef links; retain them as source definitions rather than silently deleting them.
- Repeated display names are not automatically merged when command behavior differs.

## Additional AutoCAD 2021 source files

| File | Raw entries | Unique result | Handling |
|---|---:|---:|---|
| default.svf | 847 lines | 847 variable names | Treat as a captured profile/settings snapshot, not as a universal factory-default values list. Sanitize personal paths and classify values before import. |
| acad.pgp | 401 alias mappings | 400 unique mappings across 399 alias names | One exact duplicate mapping: CP → *COPY. DDUCS has conflicting targets (*UCS and *UCSMAN); preserve and flag both. There are also 9 separate external command definitions. |
| acad.mln | 1 MLSTYLE definition | 1 style | Style name STANDARD. Store under Styles/Settings, not Commands. |

## Important boundaries
- This is source-level extraction and deduplication. It does not mean all these records have already been normalized into the final app Library dataset.
- The SVF contains values from one profile. Values such as user folders are not universal AutoCAD defaults.
- Aliases are customizable and must be labelled as the supplied AutoCAD 2021 PGP mappings, not universal aliases across all releases.
- UI control entries must preserve their linked macro IDs and UI locations so later search/category views can filter them correctly.


## Complete XML element census (2026-12-16)

The supplied `acad.CUIX` was reopened and all 17 XML parts scanned. The full package contains **49,348 XML element occurrences across 112 element types**. See `app/src/main/assets/catalogue/cuix-element-type-census-2021.json` for the exact count of every tag. This census is broader than the earlier selected 34-family inventory. It includes nested metadata, references, UI placements and other XML nodes; it is not a command count. The 7,397 normalized typed records still describe the selected 34 families only.
