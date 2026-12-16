# AutoCAD Learning — Master Data Workspace

**Baseline:** AutoCAD 2021 (Windows desktop)  
**Branch:** `library/import-autocad-2021-system-variables`  
**Status:** Workspace structure created; research and verification remain in progress.

## Purpose
This workspace is the staging area for collecting, documenting, verifying and organizing the AutoCAD learning library before Android app integration. It is deliberately separate from the app UI and the `main` branch.

## Workspace datasets
- `command-research-queue-2021.json`: one row for each of the 722 unique CLI command names from the supplied CUIX index. Existing detail records are linked by canonical name; multiple edition-scoped detail records may exist for one name.
- `system-variable-research-queue-2021.json`: one row for each of the 847 system-variable names from `default.svf`.
- `pgp-alias-research-queue-2021.json`: imported alias records, to be linked to command records without confusing aliases with keyboard shortcuts.
- `cuix-semantic-review-plan-2021.json`: classifies the CUIX element types and distinguishes user-facing actions from structural metadata.
- `source-inventory-2021.json`: source inventory and current evidence coverage.
- `progress-board-2021.json`: task and quality-control status.

## Required documentation standard
For commands: canonical name, plain-language purpose, detailed behavior, step-by-step use, command-line prompts/options, practical example, related commands, aliases, product/edition/platform scope, release scope, Autodesk source URLs and verification status.

For system variables: purpose, effect, value type, allowed values/range, read/write behavior, how to inspect/change, practical effect, related commands, release scope and Autodesk source URLs. A value captured from the supplied profile snapshot must never be represented as a universal factory default.

For CUIX user-facing records: record type, source part/path, display label, purpose, linked macro/action, resolved command if confirmed, shortcut if confirmed, how to access/use, release scope and sources. IDs and unresolved references remain explicitly unresolved until verified.

For aliases and external commands: preserve exact mappings, duplicates/conflicts, source lines and target command references. Explain that PGP aliases are typed at the command prompt, unlike keyboard key combinations.

## Verification states
- `verified`: individual official source checked and behavior supported.
- `official-page-checked`: official page was checked, but record may need a more complete learner-facing explanation.
- `official-release-reference-summary`: supported by an official release reference, not necessarily an individual detailed page.
- `index-backed-summary`: summary based on an index/reference grouping; must be reviewed before claiming full individual verification.
- `source-indexed`: name or raw mapping imported only; not a full explanation.
- `not-verified`: unresolved or unsupported.

## Important source distinctions
- The 49,348 CUIX figure counts XML element occurrences across 17 XML parts. It is not a count of native commands.
- The CUIX includes commands, macro definitions, keyboard accelerators, menu and Ribbon/Toolbar controls, quick properties, workspaces, references and metadata.
- The 847 `default.svf` records are variable names and values captured from one profile snapshot. The values are not universal defaults.
- The PGP source contains 401 raw alias mappings, 400 unique mappings, 399 distinct alias names and 9 separate external command definitions.
- The MLN source contains one `STANDARD` MLSTYLE record with 13 group-code/value pairs.

## Workflow
1. Research each record against AutoCAD 2021 Autodesk Help first.
2. Capture exact URLs and the date checked.
3. Keep release-specific changes separate from the 2021 baseline.
4. Validate duplicates, scope and links.
5. Run completeness and schema checks.
6. Only then prepare app integration; do not modify app UI, logo or APK as part of this research phase.
