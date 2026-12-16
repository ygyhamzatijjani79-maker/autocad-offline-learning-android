# AutoCAD 2021 CUIx workspace profiles

## Extracted workspace definitions

The supplied `WorkspaceRoot.cui` defines three workspaces. The extracted top-level settings are stored in:

`app/src/main/assets/catalogue/cuix-record-index/workspace-profiles-2021.tsv`

| Workspace | Source UID | Default in this CUIx |
|---|---|---|
| Drafting & Annotation | WS_Anno2DDraft | Yes |
| 3D Modeling | WS_3DModeling | No |
| 3D Basics | WS_SM_0001 | No |

The TSV also preserves the source settings for model/paper start state, scroll bars, screen menus, status bar, navigation bar, menu bar and layout/model tabs. The exact literal values are retained, including `ignore`; they are not normalized into assumed on/off behavior.

## What a workspace does

A workspace is a saved arrangement of the AutoCAD user interface for a particular task. Autodesk's 2021 Help explains that workspaces control which sets of interface elements are displayed and can show/hide ribbon tabs, the Quick Access toolbar, pull-down menus and toolbars, as well as control palette display properties.

For architectural drafting, a 2D drafting workspace and a 3D modeling workspace can keep different tools and palettes readily available. The supplied CUIx explicitly names Drafting & Annotation, 3D Modeling and 3D Basics; the detailed per-workspace palette/ribbon placements remain in the source XML record index.

## How to switch or save a workspace

1. Use the Workspace Switching control on the status bar to choose a workspace.
2. To save the current arrangement as a workspace, use `WSSAVE` and enter a workspace name.
3. To inspect or edit the saved workspace definition, enter `CUI`, expand **Workspaces**, and select the workspace.
4. Check the workspace is made current after editing; changes to a non-current workspace may not be visible until it is activated.

## Official Autodesk reference

[About Workspace Customization — AutoCAD 2021](https://help.autodesk.com/cloudhelp/2021/ENU/AutoCAD-Customization/files/GUID-E9708BEF-4C19-49DE-A792-9188A140C27E.htm)

## Verification boundary

The three workspace names and their top-level properties were extracted from the supplied `WorkspaceRoot.cui`. This TSV is a concise profile view; it does not replace the complete workspace XML, which contains additional palette and interface-placement data. The Android UI has not yet been wired to load this TSV.
