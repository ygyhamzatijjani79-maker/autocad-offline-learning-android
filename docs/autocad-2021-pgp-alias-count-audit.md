# AutoCAD 2021 PGP alias import — verified count audit

Checked 2026-12-15 against the committed `command-aliases-2021.json` data on branch `library/import-autocad-2021-system-variables`.

## Recomputed counts

| Measure | Count | Meaning |
|---|---:|---|
| Raw alias mappings in source metadata | 401 | Includes the repeated identical `CP -> *COPY` line |
| Alias mapping rows retained in JSON | 400 | Identical duplicate row removed |
| Unique alias names | 399 | `DDUCS` appears twice with two distinct targets |
| Unique alias-name/target mappings | 400 | Both DDUCS targets are preserved |
| External command definitions | 9 | Separate from ordinary aliases |

## Important exception

`DDUCS` maps to both `*UCS` and `*UCSMAN` in the imported data. This is a genuine conflicting alias mapping, not a duplicate to silently discard. The Library should expose both rows and mark the ambiguity for the learner.

## Validation result

The JSON contains exactly 400 alias rows, 399 distinct alias names, and 9 external command definitions. The metadata values in the JSON agree with the recomputed array counts. The source comments distinguish raw source-line count from retained unique mapping count.

## Scope limitation

This validates the imported JSON's internal counts and metadata consistency. It does not replace a byte-for-byte re-parse of the original local `acad.pgp` file, which is not currently present in the working runtime. The file remains a baseline import, not an independently re-extracted source artifact.
