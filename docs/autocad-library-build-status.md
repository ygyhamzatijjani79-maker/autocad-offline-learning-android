# AutoCAD Library build status

Checked and committed on 2026-12-15 to branch `library/import-autocad-2021-system-variables`.

## Imported normalized source indexes

| Dataset | Records | Source |
|---|---:|---|
| AutoCAD 2021 system-variable names | 847 | `default.svf` |
| AutoCAD 2021 CLI command names | 722 | `acad.CUIX` / `MenuGroup.cui` |
| AutoCAD 2021 external command definitions | 9 | `acad.pgp` |
| AutoCAD 2021 multiline style | 1 | `acad.mln` |

Files:
- `app/src/main/assets/catalogue/system-variables-2021.json`
- `app/src/main/assets/catalogue/cli-commands-2021.json`
- `app/src/main/assets/catalogue/external-commands-2021.json`
- `app/src/main/assets/catalogue/multiline-styles-2021.json`

## Audited, not yet imported as full records

The CUIX structural audit currently reports **4,251 unique entries** across:
- 2,164 macro definitions
- 722 CLI command names
- 783 Ribbon button definitions
- 374 Toolbar button bindings
- 42 keyboard accelerator bindings
- 166 structurally unique pop-up menus

The CLI command names are imported, but the full macro records and their references, Ribbon/Toolbar controls, keyboard accelerators, and pop-up menu structures still need to be normalized and imported. The 4,251 audit count is not a claim that all 4,251 full records are already present in the new Library.

The PGP audit reports:
- 401 raw alias mappings
- 400 unique alias mappings
- 399 unique alias names
- 9 external command definitions (already imported separately)
- CP has one repeated identical mapping.
- DDUCS has two conflicting targets; both must be preserved and flagged.

The alias mappings have been audited but are not yet imported as a normalized alias dataset.

## Official documentation research

Committed:
- `docs/autocad-release-api-compatibility.md`
- `docs/autocad-official-release-change-index.md`
- `docs/version-coverage.md`
- `app/src/main/assets/catalogue/autocad-library-research-manifest.json`
- `app/src/main/assets/catalogue/library.schema.json`

The API compatibility research confirms the base SDK/runtime table for AutoCAD 2021–2027 and separately records the .NET 10.0 update considerations for AutoCAD 2025.1.4 and 2026.1.2. AutoCAD 2027 is a binary-breaking .NET and ObjectARX release requiring recompilation of earlier applications. AutoCAD 2028 remains pending because Autodesk's available release catalog did not list it on the check date.

## Not changed

- The app UI and Android source code were not changed.
- The old embedded catalogue was not removed yet.
- No APK was built.
- The main branch was not changed.
- Work remains isolated on the research branch until the new Library data is complete and verified.
