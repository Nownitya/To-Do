# Implementation Status

## Baseline

Reviewed December 19, 2026 against development source and retained December 13 device evidence. Android version name 0.8, version code 3; package `com.nowni.to_do`. Room version-1 schema export was enabled locally. The local unit, lint and build gates were rerun; device checks have not been rerun for this change.

## Evidence register

| Surface | Recorded result | Outstanding |
|---|---|---|
| Source | Single-module Kotlin/Compose task app; Room version-1 schema baseline generated locally | Retained-data migration coverage before schema change; large-screen measurements |
| Local build | Dec 19: debug/release builds and lint passed | Repeat against final candidate and record lint counts |
| Automated tests | Dec 19: 6/6 unit passed; Dec 13: 13/14 instrumented passed, with one TalkBack failure | Resolve/retest TalkBack and confirm exact candidate; see [milestone verification](../reports/MILESTONE-VERIFICATION.md) |
| Hosted CI | Prior workflow passed and was merged to develop per Sprint 02 report | Confirm next candidate run |
| Device | Earlier OnePlus 6T API 30 core checks recorded; API 37 16 KB local candidate checked | Fresh v3 Play installation and background reminder delivery |
| Play | Version 2 internal testing and production-access decision recorded; v3 signed locally | Complete TODO-0203-01 in the [task ledger](../governance/TASKS.md) |

## Delivery status

Sprint 01 closed; Sprint 02 phases TODO-0201 and TODO-0202 closed; TODO-0203 open. Sprint 03 production submission has no recorded completion. Sprint 04 is in progress with a Room schema baseline and documentation preparation; migration and performance work remain open. Development and local verification precede further Play Console work. See [ROADMAP.md](../product-scope/ROADMAP.md), [TASKS.md](../governance/TASKS.md) and [milestone verification](../reports/MILESTONE-VERIFICATION.md).

## Known gaps

- Alternative sorting exists internally but has no user-facing selector.
- Separate database and work scheduling operations, unawaited WorkManager operations, lack of schedule-generation/early-delivery checks and completion-state suppression are described in the [technical design](../architecture-engineering/TSD.md).
- Room version-1 schema is exported, but retained-data migration coverage is not yet established.
- Larger-screen/list performance measurements and numerical coverage targets are absent.

See [milestone verification](../reports/MILESTONE-VERIFICATION.md) for evidence provenance and the [debt ledger](../governance/MEMORY.md) for engineering follow-ups. Detailed, potentially sensitive evidence stays in ignored `private-docs/`.
