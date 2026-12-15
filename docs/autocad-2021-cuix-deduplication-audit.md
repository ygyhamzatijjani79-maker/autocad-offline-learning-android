# AutoCAD 2021 CUIX Deduplication Audit

## Source examined
- Uploaded archive: `autocard learning app.zip`
- CUIX source: `acad.CUIX`
- Scope: the seven CUIX groups previously reported in the import table. The separate `acad.pgp` aliases and `acad.mln` style file are not included in this count.

## Raw source counts and exact deduplication
| Source object | Raw count | Unique retained | Deduplication rule |
|---|---:|---:|---|
| Menu macro definitions | 2,199 | 2,164 | Merge only records with the same case-insensitive name, exact trimmed command macro, and case-insensitive CLI command. Keep all source UIDs as provenance. |
| Non-empty command macro strings | 2,142 | 1,542 distinct strings | Exact string match after trimming outer whitespace. These are macro bodies, not separate command names. Store on the macro record; do not add a second duplicate command entry. |
| Non-empty CLI command names | 1,114 | 722 | Trim and uppercase for identity. Keep links to all macros that use the command. |
| Ribbon command buttons | 986 | 783 | Merge exact matching button definitions after excluding source UID; retain all source UIDs and placements. |
| Toolbar buttons | 483 | 402 | Exclude 81 separator markers; remaining button definitions are unique by their non-UID definition. |
| Keyboard accelerator definitions | 42 | 42 | All 42 key-combination/action bindings are distinct. There are 36 distinct key-combination strings because some modifier-only combinations are assigned to different actions. |
| Pop-up menus | 186 | 186 | All 186 menu UIDs are distinct. Preserve nested menu items and macro references inside each menu. |

## Unique Library entry count
**4,299 unique entries** across the selected object types:
- 2,164 deduplicated macro definitions
- 722 unique CLI command-name records
- 783 deduplicated Ribbon button definitions
- 402 non-separator Toolbar button definitions
- 42 keyboard accelerator bindings
- 186 pop-up menu definitions

The 1,542 distinct macro-body strings are retained as macro data, not counted again as standalone entries. The 986 Ribbon button occurrences and 483 Toolbar entries are not treated as 1,469 additional commands: they are UI controls linked to macro definitions. The 81 toolbar separators are layout markers, not tools.

## Cross-reference validation
- All 1,717 distinct macro IDs referenced in the CUIX UI files resolve to a macro definition in `MenuGroup.cui`.
- 482 macro definitions are not referenced by the scanned MacroRef links; they are retained as source definitions rather than silently discarded.
- Repeated display names are not automatically merged. For example, multiple items named “Save” or “Close” can invoke different commands and remain distinct.

## Important limits
This audit is a source inventory and deduplication result, not a claim that the 4,299 records have already been integrated into the Android app. The current app still embeds its old catalogue inside `index.html`; a real replacement must wire a new offline data source into the app and then remove the old data path only after the new source is verified. No app UI, existing catalogue, or main branch was changed by this audit.
