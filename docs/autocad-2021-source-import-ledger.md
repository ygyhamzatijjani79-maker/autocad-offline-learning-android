# AutoCAD 2021 source import ledger

Checked: 2026-12-16
Target branch: `library/import-autocad-2021-system-variables`

This ledger records the actual source files inspected in the current turn and exactly which data has been committed as searchable catalogue assets. It separates captured profile values from Autodesk factory defaults and separates UI records from executable commands.

## Files received and inspected

The user supplied:
- `autocard learning app_024233.zip` — 274,050 bytes. Its three entries are `acad.CUIX` (271,608 bytes), `acad.mln` (197 bytes), and `acad.pgp` (15,406 bytes).
- `default.svf` — separate file, 15,595 bytes and 847 non-empty records.

SHA-256 fingerprints:
| Source | SHA-256 |
|---|---|
| Uploaded ZIP | `902e232b41b3c0ee32f0f4f4ab7a008d50b6dd6a73cc7757ee5228289feee201` |
| acad.CUIX | `ac1a236fdc9104aa804aae7c1ab2f6f7992615e05cc2e0a62d336f5cf00fe7bc` |
| acad.pgp | `efd9d839577313f2c770a0455d22930b5a4318c99f563b8d44d461a3fa7aad9d` |
| acad.mln | `2b35ce2ced06e0d242e55ce1ae4c7f0bb58b514056075aac738f2921ce0e25f3` |
| default.svf | `f942b8cd2185d77189cb071d4453f0661aa4a71cb8a4dca897e8c105b8ca4ab3` |

## 1. acad.CUIX — complete XML scan

The CUIX is a ZIP package containing 17 XML parts. All 17 parts were opened and scanned:
- **49,348 XML element occurrences**
- **112 distinct element types**
- The complete per-element-type counts are in `app/src/main/assets/catalogue/cuix-element-type-census-2021.json`.
- The selected 34-family normalized inventory remains in `autocad-2021-cuix-expanded-inventory.json`: 11,142 raw occurrences and 7,397 normalized unique typed records.
- The separate structural catalogue contains 4,251 unique entries across menu macros, CLI names, Ribbon buttons, Toolbar bindings, keyboard accelerators and pop-up menus.

The 49,348 XML count includes nested metadata, references, UI placements and other nodes. It must not be described as 49,348 commands. Ribbon buttons, toolbar buttons and menus are UI controls/placements; they are not automatically independent native commands.

Autodesk describes CUIx as an XML-based customization package edited with the Customize User Interface (CUI) Editor. The CUIx system can hold ribbon tabs/panels, Quick Access toolbar items, workspaces, macros/tooltips, double-click actions, keyboard shortcuts and temporary overrides:
- https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-Customization/files/GUID-B7E59965-0B56-4974-BB20-1D61BB96747A.htm
- https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-LT-Customization/files/GUID-2285BF2B-C190-48F5-983A-A783140D813C.htm
- https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-Core/files/GUID-7F8F4B26-EFAF-4033-B7B7-CA39FC4E104A.htm

## 2. default.svf — complete profile snapshot

All **847 lines / 847 unique variable names** were read. In addition to the existing name index and reference catalogue, captured values and source line numbers have now been imported into five TSV assets:

- `system-variable-profile-2021-part-01.tsv` — source lines 1–170
- `system-variable-profile-2021-part-02.tsv` — source lines 171–340
- `system-variable-profile-2021-part-03.tsv` — source lines 341–510
- `system-variable-profile-2021-part-04.tsv` — source lines 511–680
- `system-variable-profile-2021-part-05.tsv` — source lines 681–847

Each row records variable name, captured value, classification and source line. Nine Windows user-profile paths were replaced with `<USER_PROFILE>` before committing to avoid publishing the account's local filesystem path. Values remain labelled `captured_profile_value`, not factory defaults. Do not copy these snapshot values into another user's AutoCAD profile as universal recommendations.

## 3. acad.pgp — aliases and external commands

The PGP source contains:
- **401 raw alias mappings**
- **400 unique alias-to-target mappings**
- **399 distinct alias names**
- **9 external command definitions**

The two `pgp-source-extraction-2021-part-*.tsv` files preserve all 401 alias rows, source line numbers, targets and the 9 external command definitions. This keeps the repeated `CP → COPY` row and both `DDUCS` targets visible. The existing normalized alias catalogue retains 400 unique mappings; the two counts differ because the TSV also preserves the exact repeated source row.

Aliases are abbreviations typed at the AutoCAD Command prompt; they are not keyboard shortcut combinations. Autodesk documents that aliases are stored in a product-specific PGP file, while shortcut key combinations are defined in CUIx:
https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-DidYouKnow/files/GUID-D2B4BF16-B1F7-4EF2-89AF-88ACE85FAD73.htm

External commands are a separate PGP section for launching Windows commands/applications. The PGP source itself explains flag bits 1, 2, 4 and 8; Autodesk Help also describes external command definitions:
https://help.autodesk.com/cloudhelp/2020/ENU/AutoCAD-Customization/files/GUID-4CE44766-E856-47D4-93E6-D45A3EC6749B.htm

## 4. acad.mln — multiline style

The file contains one `MLSTYLE` record named `STANDARD`, with 13 group-code/value pairs. The existing catalogue file `multiline-styles-2021.json` preserves those pairs. MLSTYLE controls the number of multiline elements and their properties, background color and end caps; the current style is used for subsequently drawn multilines:
https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-Core/files/GUID-F6B59910-4160-4B3F-A91F-C0E9783BA03B.htm

## Remaining integration work

1. Add the complete per-element CUIX records (not only the 112-type census and selected 34-family inventory) to the catalogue in a form that preserves part, element path, attributes, text, child order and references.
2. Expand individual Autodesk Help explanations for the 722 CLI command names and 847 system variables. Existing source-indexed names must not be mislabeled as individually Help-verified.
3. Wire the completed catalogue into the app's category/search interface only after the data library is complete and verified.

No UI, logo, Android source, APK or `main` branch was changed by this import.


## 5. CUIX record-index import progress (updated 2026-12-16)

Three complete XML-part record indexes have now been committed under `app/src/main/assets/catalogue/cuix-record-index/`:

- `Header.json` — 16 source XML nodes across 11 element types. Preserves the CUIx file version/header, tooltip content-source references and five referenced partial CUIx filenames.
- `QuickAccessToolbarRoot.json` — 22 source XML nodes across five element types. Preserves the Quick Access Toolbar definition and its nine standard items (New, Open, Save, Save As, Open from Web/Mobile, Save to Web/Mobile, Plot, Undo and Redo) with their source IDs and revision metadata.
- `DigitizerButtonRoot.json` — 47 source XML nodes across its element types. Preserves both digitizer button groups and their ten button-item definitions with source IDs and macro references.

All three files were read back from the target branch after commit. The complete local extraction contains 17 XML-part indexes and 49,348 nodes; the remaining 14 part indexes are **not yet committed**. The three committed indexes are catalogue assets only: the current `index.html` does not yet load the new JSON assets, so this step does not claim that the Android search UI exposes them. No UI or Android source was changed.


## 6. Keyboard accelerator extraction

The `AcceleratorRoot.cui` part has now been extracted into `app/src/main/assets/catalogue/cuix-record-index/accelerator-bindings-2021.tsv`. It preserves all **42 shortcut bindings**, including modifier keys, literal/virtual key values and internal macro references. The committed TSV was read back and checked for 42 data rows. A separate explanation is in `docs/autocad-2021-cuix-keyboard-accelerators.md`.

The source includes familiar combinations such as CTRL+A/C/N/O/P/S/V/X/Y/Z, CTRL+0, CTRL+9, ALT+F8 and ALT+F11, plus several release-specific or internal macro references. The internal IDs are deliberately preserved rather than guessed into command names. Autodesk's 2021 Help distinguishes CUIx keyboard shortcuts from PGP command aliases and documents the CUI editor as the place to manage them.

The TSV is an extracted reference asset; the current app interface has not yet been wired to load it.


## 7. Double-click action mappings

The `DoubleClickRoot.cui` part has now been extracted into `app/src/main/assets/catalogue/cuix-record-index/double-click-actions-2021.tsv`. It contains **52 entity-to-action mappings**, preserving each entity's DXF name, display label, CUIx UID and linked internal macro reference. The accompanying guide is `docs/autocad-2021-cuix-double-click-actions.md`.

The extracted data shows that many entities route to Quick Properties, while TEXT, MTEXT, polylines, MLINE, blocks, Xrefs, images and dimensions have specialized references. The source IDs are preserved as-is; internal macro references are not all independently decoded yet. Autodesk's 2021 CUI Editor FAQ also notes that both `PICKFIRST` and `DBLCLKEDIT` must be 1 for double-click editing to work.

The TSV and guide are repository assets. The Android search UI has not yet been wired to load them.


## 8. Temporary override actions

The `OverrideRoot.cui` part has now been extracted into `app/src/main/assets/catalogue/cuix-record-index/temporary-override-actions-2021.tsv`. It contains **37 Override records**, preserving UIDs, names, descriptions and paired internal macro references. The guide is `docs/autocad-2021-cuix-temporary-overrides.md`.

The source names actions for Ortho, Object Snap, Object Snap Tracking, Polar, Snap, Object Snap Enforcement and specific object-snap overrides, plus Dynamic Input and Dynamic UCS behaviors. The actual key combinations are not yet fully reconciled for every record; the TSV is not presented as a complete keyboard chart. Autodesk 2021 Help confirms that `TEMPOVERRIDES` enables/disables temporary override keys (0=Off, 1=On). The guide distinguishes the AutoCAD 2021 system-variable reference from additional later documentation used to explain key-down/key-up behavior.


## 9. Workspace profiles

The `WorkspaceRoot.cui` source has been distilled into `app/src/main/assets/catalogue/cuix-record-index/workspace-profiles-2021.tsv`. It records three named workspaces—Drafting & Annotation, 3D Modeling and 3D Basics—and preserves their top-level UI settings, including which one is marked as the default. The guide is `docs/autocad-2021-cuix-workspace-profiles.md`.

This is a concise profile table, not a complete representation of each workspace's nested palette/ribbon placement data. Autodesk 2021 Help explains workspace display control and the WSSAVE/CUI editing workflow.


## 10. CUIX all-part structural census (updated 2026-12-16)

Committed `app/src/main/assets/catalogue/cuix-record-index/cuix-part-record-census-2021.json`. This is a per-part census for all 17 XML parts, preserving the source element-occurrence count and tag counts for each part. It confirms **49,348 total XML element occurrences** across the package. The census is a structural accounting file, not the full per-element record import.

The remaining 14 full per-element JSON indexes are still pending repository upload. The local extraction has those 14 indexes, but they must not be described as committed until each file is uploaded and read back from GitHub. The three complete part indexes currently committed are `Header.json`, `QuickAccessToolbarRoot.json` and `DigitizerButtonRoot.json`; the four focused TSV extractions and their guides remain committed separately.

The census includes all parts: AcceleratorRoot, DigitizerButtonRoot, DoubleClickRoot, Header, ImageMenuRoot, MenuGroup, MouseButtonRoot, OverrideRoot, PopMenuRoot, QuickAccessToolbarRoot, QuickPropertiesRoot, RibbonRoot, RolloverTooltipRoot, ScreenMenuRoot, TabletMenuRoot, ToolbarRoot and WorkspaceRoot.
