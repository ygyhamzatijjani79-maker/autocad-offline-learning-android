# AutoCAD 2021 CUIX double-click action mappings

## Extracted source data

The user-supplied `DoubleClickRoot.cui` contains **52 DoubleClickAction records**. The extracted table is stored at:

`app/src/main/assets/catalogue/cuix-record-index/double-click-actions-2021.tsv`

Each row preserves the CUIx UID, DXF/entity type, display name and linked internal macro reference.

## What the mapping means

When a supported drawing object is double-clicked, AutoCAD can route that interaction to a command or action associated with the object's entity type. In this source file, many objects point to the Quick Properties action (`ID_QUICKPROPERTIES`), while others use specialized references.

Examples from this exact CUIX source:

| Object/entity type | Display name | Source action reference |
|---|---|---|
| LINE | Line | ID_QUICKPROPERTIES |
| CIRCLE | Circle | ID_QUICKPROPERTIES |
| HATCH | Hatch | ID_QUICKPROPERTIES |
| TEXT | Text | ID_Ddedit |
| MTEXT | Mtext | ID_Mtedit |
| LWPOLYLINE | Lwpolyline | ID_Pedit |
| POLYLINE | Polyline | ID_Pedit |
| MLINE | Mline | ID_Mledit |
| BLOCKREF | Block | ID_Block_DoubleClick |
| DYNBLOCKREF | Dynamic Block | ID_DynBlock_DoubleClick |
| XREF | Xref | ID_RefEdit |
| IMAGE | Image | ID_Imageadju |
| DIMENSION | Dimension | ID_TEDIT |

These are the source's internal macro identifiers. The TSV does not pretend that every identifier has already been independently mapped to a friendly command name.

## How to enable and troubleshoot double-click editing

Autodesk's AutoCAD 2021 CUI Editor FAQ states that both `PICKFIRST` and `DBLCLKEDIT` must be set to `1` for double-click editing to work.

1. At the Command prompt, enter `PICKFIRST`, press Enter, and set it to `1`.
2. Enter `DBLCLKEDIT`, press Enter, and set it to `1`.
3. Test by double-clicking an editable object in a practice drawing.
4. If the action is still not the expected one, inspect the object's entry in the CUI Editor and verify which double-click action is assigned.

Do not assume every object opens the same editor: the supplied CUIx routes different entity types to different action references.

## Official Autodesk references

- [FAQ: Customize User Interface (CUI) Editor — AutoCAD 2021](https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-LT-Customization/files/GUID-36B71D99-8AE8-42F2-99C4-3F931820719B.htm)
- [About User Interface Customization — AutoCAD 2021](https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-LT-Customization/files/GUID-2285BF2B-C190-48F5-983A-A783140D813C.htm)

## Verification boundary

The 52 mappings were extracted from the source XML and committed as a TSV. The file was read back from GitHub after commit. The action references are source identifiers; their internal macro implementations and release-specific runtime behavior still need individual inspection/testing.
