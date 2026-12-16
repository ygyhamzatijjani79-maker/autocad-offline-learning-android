# AutoCAD 2021 CUIx temporary override action mappings

## Extracted source data

The supplied `OverrideRoot.cui` contains **38 Override records**. The extracted records are stored in:

`app/src/main/assets/catalogue/cuix-record-index/temporary-override-actions-2021.tsv`

Each row preserves the source UID, name, description and both linked macro references. Duplicate names/UID-specific entries are retained because the source may define related actions for different contexts.

## What temporary override keys do

A temporary override is held down to temporarily change a drafting aid or drawing behavior. It is not the same as a persistent toggle or an ordinary command alias. Autodesk describes examples such as holding Shift to temporarily toggle Ortho mode; the prior state is restored when the key is released.

The supplied CUIx source identifies temporary override actions for:
- Orthogonal mode
- Object Snap mode and Object Snap Tracking
- Polar mode and Snap mode
- Object Snap Enforcement
- Object Snap overrides: Endpoint, Midpoint, Center, Apparent Intersection, Nearest, Quadrant, Parallel, Insertion, Intersection, Node, Perpendicular, Tangent and Extension
- Disabling snapping/tracking
- Suppressing Dynamic Input
- Dynamic UCS mode

The TSV contains internal macro references such as `MM_1615` and `MM_1650`; those IDs are retained without inventing a keyboard key assignment. This extraction alone does not reveal every actual key chord, because the associated key and key-down/key-up macro definitions may be stored in linked CUIx structures.

## How to inspect and customize in AutoCAD

1. Enter `CUI` at the Command prompt.
2. Expand **Keyboard Shortcuts** and then **Temporary Override Keys** in the Customizations In tree.
3. Select an override to inspect its Description, Key(s), Macro 1 (Key Down) and Macro 2 (Key Up) properties.
4. If creating or modifying one, verify the assigned combination and both press/release behaviors.
5. Apply changes and test in a copy of a drawing. A held override should restore the previous setting when released if its key-up behavior is configured accordingly.

The `TEMPOVERRIDES` system variable controls whether temporary override keys are enabled: 0 = Off, 1 = On (AutoCAD 2021 Help).

## Official Autodesk references

- [TEMPOVERRIDES (System Variable) — AutoCAD 2021](https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-LT/files/GUID-77C5E101-5641-4630-AB50-6D97A6FD8D24.htm)
- [About User Interface Customization — AutoCAD 2021](https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-LT-Customization/files/GUID-2285BF2B-C190-48F5-983A-A783140D813C.htm)
- [About Temporary Override Keys — Autodesk documentation](https://help.autodesk.com/cloudhelp/2023/ENU/AutoCAD-Customization/files/GUID-0DE1073F-6635-4579-8CF4-A46FF13FB29F.htm)

The explanatory details about key-down/key-up behavior above are based on Autodesk's 2023 documentation; the `TEMPOVERRIDES` definition is specifically from AutoCAD 2021.

## Verification boundary

The 38 source records were extracted and committed as a TSV. The source identifiers and descriptions are source-derived. The exact key assignment and runtime macro behavior have not yet been individually reconciled for every record, so do not present the TSV as a complete key-combination chart.
