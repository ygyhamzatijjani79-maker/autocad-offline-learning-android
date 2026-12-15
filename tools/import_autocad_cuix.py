#!/usr/bin/env python3
"""Extract typed AutoCAD CUIX records into a reproducible JSON inventory.

Usage:
  python tools/import_autocad_cuix.py acad.CUIX autocad-2021-cuix-records.json

Identity rule:
  - Parse every .cui XML part in the CUIX ZIP.
  - For each selected element family, remove UID attributes and ModifiedRev
    child elements recursively.
  - Preserve element tags, other attributes, text, child order and references.
  - Deduplicate exact normalized subtrees within the same element family.
  - Retain source UIDs and source part names as provenance on each record.

This is a typed-record inventory, not a count of distinct native commands.
Nested elements may be counted in their own family as well as in parent records.
"""
from __future__ import annotations
import collections
import hashlib
import json
import sys
import zipfile
import xml.etree.ElementTree as ET
from pathlib import Path

FAMILIES = {
    "MenuAccelerator", "ButtonItem", "DoubleClickAction", "ImageMenu",
    "ImageMenuItem", "MenuMacro", "CLICommand", "OverrideItem", "PopMenu",
    "PopMenuItem", "QuickAccessToolbarStandardItem", "QuickObjectType",
    "QuickObjectPropertyCategory", "QuickObjectProperty", "RibbonPanelSource",
    "RibbonSplitButton", "RibbonCommandButton", "RibbonGalleryControl",
    "RibbonControl", "RibbonToggleButton", "RibbonButton",
    "RibbonDataBoundDropDown", "RibbonTabSource", "RibbonTabSelector",
    "ScreenMenu", "ScreenMenuItem", "TabletMenu", "TabletMenuItem",
    "Toolbar", "ToolbarFlyout", "ToolbarButton", "ToolbarControl",
    "WorkspaceConfig", "Workspace",
}

def local_name(tag: str) -> str:
    return tag.rsplit("}", 1)[-1]

def normalized_tree(element):
    tag = local_name(element.tag)
    if tag == "ModifiedRev":
        return None
    attrs = {key: value for key, value in sorted(element.attrib.items())
             if key != "UID"}
    text = (element.text or "").strip()
    children = []
    for child in list(element):
        normalized = normalized_tree(child)
        if normalized is not None:
            children.append(normalized)
    return [tag, attrs, text, children]

def source_uids(element):
    return sorted({node.attrib["UID"] for node in element.iter()
                   if "UID" in node.attrib})

def main():
    if len(sys.argv) != 3:
        raise SystemExit(__doc__)
    source = Path(sys.argv[1])
    destination = Path(sys.argv[2])
    if not zipfile.is_zipfile(source):
        raise SystemExit(f"Not a ZIP/CUIX package: {source}")

    grouped = collections.defaultdict(dict)
    raw_counts = collections.Counter()
    source_counts = collections.defaultdict(collections.Counter)

    with zipfile.ZipFile(source) as package:
        parts = [name for name in package.namelist()
                 if name.lower().endswith(".cui")]
        for part in parts:
            root = ET.fromstring(package.read(part))
            for element in root.iter():
                family = local_name(element.tag)
                if family not in FAMILIES:
                    continue
                raw_counts[family] += 1
                source_counts[family][part] += 1
                tree = normalized_tree(element)
                encoded = json.dumps(tree, ensure_ascii=False,
                                     separators=(",", ":"))
                digest = hashlib.sha256(encoded.encode("utf-8")).hexdigest()
                record = grouped[family].setdefault(digest, {
                    "recordId": f"{family.lower()}_{digest[:16]}",
                    "type": family,
                    "normalizedData": tree,
                    "sourceParts": [],
                    "sourceUids": [],
                    "occurrences": 0,
                })
                record["occurrences"] += 1
                if part not in record["sourceParts"]:
                    record["sourceParts"].append(part)
                record["sourceUids"] = sorted(
                    set(record["sourceUids"]) | set(source_uids(element))
                )

    families = {}
    for family in sorted(FAMILIES):
        records = list(grouped[family].values())
        records.sort(key=lambda item: item["recordId"])
        families[family] = {
            "rawOccurrences": raw_counts[family],
            "uniqueNormalizedRecords": len(records),
            "sourceParts": dict(sorted(source_counts[family].items())),
            "records": records,
        }

    output = {
        "schemaVersion": 1,
        "source": {"file": source.name, "product": "AutoCAD", "version": "2021"},
        "identityRule": (
            "Exact normalized XML subtree per element type; UID attributes and "
            "ModifiedRev children removed; all other attributes, text, child "
            "order and references preserved."
        ),
        "qualification": (
            "Typed records include definitions, placements, menu items, "
            "references, property metadata and workspace records. They are not "
            "a count of unique native commands. Nested elements can appear in "
            "their own family and inside parent records."
        ),
        "sourceParts": len(parts),
        "familyCount": len(families),
        "rawOccurrences": sum(raw_counts.values()),
        "uniqueTypedRecords": sum(
            family["uniqueNormalizedRecords"] for family in families.values()
        ),
        "families": families,
    }
    destination.write_text(
        json.dumps(output, ensure_ascii=False, indent=2) + "\n",
        encoding="utf-8"
    )
    print(json.dumps({
        "output": str(destination),
        "sourceParts": len(parts),
        "familyCount": len(families),
        "rawOccurrences": output["rawOccurrences"],
        "uniqueTypedRecords": output["uniqueTypedRecords"],
    }, indent=2))

if __name__ == "__main__":
    main()
