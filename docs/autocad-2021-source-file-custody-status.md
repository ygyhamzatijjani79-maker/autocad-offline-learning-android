# AutoCAD 2021 source-file custody and import status

Checked: 2026-12-16
Branch: `library/import-autocad-2021-system-variables`

This page separates (1) original user-supplied source files, (2) extracted/indexed derivatives committed to this repository, and (3) work not yet completed. A source filename recorded in an audit is provenance evidence; it does not mean the original binary/text file is stored in Git or embedded in the Android app.

## Original source files

The earlier audit records these source materials as user-supplied:

| Original source | What it contains | Current custody status in this branch |
|---|---|---|
| `autocard learning app.zip` | Uploaded archive recorded by the earlier CUIX audit | The archive itself is not present in the repository tree. |
| `acad.CUIX` | AutoCAD 2021 Windows customization package (CUI XML parts, macros, command/UI bindings) | Original CUIX binary is not present in the repository tree. |
| `default.svf` | 847 captured system-variable names/lines from one profile snapshot | Original SVF is not present in the repository tree. |
| `acad.pgp` | Command aliases and external command definitions | Original PGP text file is not present in the repository tree. |
| `acad.mln` | Multiline style definitions | Original MLN text file is not present in the repository tree. |

A check of the connected conversation uploads and the user's Library on 2026-12-16 did not return these original AutoCAD files. This does **not** prove they were deleted: it means they are not currently available in those checked file surfaces or committed in this repository. The repository's audit identifies the archive and source names, but cannot restore original bytes.

## Derived records currently committed

| Source | Derived repository file(s) | What is actually retained |
|---|---|---|
| `acad.CUIX` | `autocad-2021-cuix-audit.json`; `autocad-2021-cuix-expanded-inventory.json`; `cli-commands-2021.json`; `command-reference-details-2021.json`; additional command/shortcut catalogues | Structural counts for 34 selected XML families (11,142 raw occurrences; 7,397 normalized unique typed records), a separate structural audit of 4,251 UI/macro/command-binding entries, 722 unique CLI command names, and 726 command reference records (including 4 legacy entries). The 7,397 file is a family/count inventory, not a byte-for-byte copy of the CUIX or a complete export of every source node. |
| `default.svf` | `system-variables-2021.json`; `system-variable-reference-details-2021.json` | 847 variable names and reference records. The source snapshot values are not treated as universal defaults; most names still need individual official behavior/default/type/range documentation. |
| `acad.pgp` | `command-aliases-2021.json`; `command-alias-reference-details-2021.json`; `external-commands-2021.json` | 400 alias mappings (399 distinct alias names, with both DDUCS targets preserved) and 9 separate external command definitions. This is extracted/indexed data, not the original PGP text file. |
| `acad.mln` | `multiline-styles-2021.json` | One MLSTYLE record named STANDARD, including its stored group-code data. This is a derived record, not the original MLN file. |

## What the totals do and do not mean

- 11,142 = raw occurrences across 34 selected CUIX element families.
- 7,397 = normalized unique typed CUIX records in the expanded family inventory.
- 4,251 = a separate structural total across macro definitions, CLI names, Ribbon buttons, Toolbar bindings, keyboard accelerators and pop-up menus. It is not additive to 7,397.
- 8,654 = 7,397 CUIX typed records plus 1,257 additional non-CUIX records.
- 726 command reference records = 722 current CUIX CLI command names covered plus 4 legacy reference entries.
- None of these totals means the complete original archive or all original CUIX XML has been preserved in the Android app.

## Remaining work

1. Recover or request the original archive and source files again if byte-for-byte preservation and re-parsing are required. Do not recreate originals from derived JSON.
2. Preserve each original source as a clearly labelled source artifact, with filename, version, platform, size and checksum, before further extraction.
3. Import the remaining CUIX families as inspectable records, preserving source part, element type, UID/reference links, hierarchy, macro body, UI location and deduplication provenance.
4. Expand descriptions and official Autodesk Help-backed workflows in large, traceable batches; mark each entry as source-indexed, index-backed or individually Help-verified.
5. Only after full datasets and app integration are checked should the library be described as complete or an APK be built.

## Safety / scope

No original source file has been deleted by this documentation change. This commit adds only this status document; it does not modify the app UI, logo, Android source, APK or `main` branch.
