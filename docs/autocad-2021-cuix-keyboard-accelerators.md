# AutoCAD 2021 CUIX keyboard accelerator extraction

## Scope and provenance

This reference is extracted from the user-supplied AutoCAD 2021 Windows `acad.CUIX`, specifically `AcceleratorRoot.cui`. The source part contains 42 `MenuAccelerator` entries, each with a key combination and a macro reference. The complete extracted rows are stored in:

`app/src/main/assets/catalogue/cuix-record-index/accelerator-bindings-2021.tsv`

The TSV retains the source UID, modifier keys, literal character or virtual key, virtual-key flag, and linked macro reference. It is a source-derived binding list, not a claim that every linked macro has already been individually explained or tested.

## How to read the fields

- `modifier`: modifier key or combination such as CTRL, ALT, SHIFT, or SHIFT+CTRL.
- `character`: a literal character key (for example C or S).
- `virtual_key`: a named virtual key such as F2, F8, F11 or HOME.
- `is_virtual`: whether the source marks the key as a virtual key.
- `macro_reference`: the CUIx identifier of the action linked to that shortcut. An identifier beginning with `ID_` or `MM_` is an internal reference; it is not itself a user-facing command name.

## Source-derived examples

| Key combination in source | Linked reference |
|---|---|
| CTRL+A | ID_SelAll |
| CTRL+C | ID_Copyclip |
| CTRL+N | ID_New |
| CTRL+O | ID_Open |
| CTRL+P | ID_Print |
| CTRL+S | ID_Save |
| CTRL+V | ID_Pasteclip |
| CTRL+X | ID_Cutclip |
| CTRL+Y | ID_Redo |
| CTRL+Z | ID_U |
| CTRL+0 | ID_CleanScreen |
| CTRL+9 | ID_CmdLine |
| ALT+F8 | ID_VBARun |
| ALT+F11 | ID_VBAIDE |
| SHIFT+F1 through SHIFT+F5 | Sub-object selection references |

The list also contains additional shortcuts with internal macro references (for example CTRL+K, CTRL+R, CTRL+H and several SHIFT+CTRL combinations). Those are preserved in the TSV rather than guessed into friendly descriptions.

## How to customize or inspect shortcuts in AutoCAD

1. Enter `CUI` at the Command prompt to open the Customize User Interface editor.
2. In the Customizations In tree, expand the Keyboard Shortcuts area and inspect the shortcut-key entries.
3. Select an entry to inspect its key combination and linked command/macro.
4. To change a shortcut, use the editor's properties and save the customization file; avoid changing the original profile without keeping a backup.
5. Test the shortcut in a safe drawing and confirm that it triggers the intended action.

Autodesk's 2021 documentation explains that keyboard shortcuts and temporary override keys are managed through CUIx customization, while command aliases are a separate PGP mechanism. The CUI command opens the customization dialog for workspaces, ribbon panels, toolbars, menus and keyboard shortcuts.

## Official Autodesk references

- [About User Interface Customization — AutoCAD 2021](https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-LT-Customization/files/GUID-2285BF2B-C190-48F5-983A-A783140D813C.htm)
- [CUI (Command) — AutoCAD 2021](https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-Core/files/GUID-7F8F4B26-EFAF-4033-B7B7-CA39FC4E104A.htm)
- [Command Aliases, Shortcut Keys, and AutoCorrect — AutoCAD 2021](https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-DidYouKnow/files/GUID-D2B4BF16-B1F7-4EF2-89AF-88ACE85FAD73.htm)

## Verification boundary

The 42 source bindings have been extracted and the committed TSV has been read back from the target branch. The individual internal macro references have not all been expanded into human-readable workflows yet. Some referenced functions may depend on installed components or release-specific features; confirm their behavior in the target AutoCAD installation before teaching them as universal shortcuts.
