# Implementation Status

## Baseline

Reviewed December 19, 2026 against development source and retained December 13 verification evidence. Android version name 0.8, version code 3; package `com.nowni.to_do`. Application source is unchanged since `498ccf6` in the documentation commits. This is a documentation review; build, lint and device tests have not been rerun.

## Evidence register

| Surface | Recorded result | Outstanding |
|---|---|---|
| Source | Single-module Kotlin/Compose task app; v3 fixes in commit `498ccf6` | Room schema export, migration coverage, large-screen measurements |
| Local build | Dec 13: debug/release build passed; lint 0 errors and 35 warnings each | Repeat against next candidate |
| Automated tests | Dec 13 retained XML: 6/6 unit passed; 13/14 instrumented passed, with one TalkBack failure | Resolve/retest TalkBack and confirm exact candidate; see [milestone verification](../reports/MILESTONE-VERIFICATION.md) |
| Hosted CI | Prior workflow passed and was merged to develop per Sprint 02 report | Confirm next candidate run |
| Device | Earlier OnePlus 6T API 30 core checks recorded; API 37 16 KB local candidate checked | Fresh v3 Play installation and background reminder delivery |
| Play | Version 2 internal testing and production-access decision recorded; v3 signed locally | Complete TODO-0203-01 in the [task ledger](../governance/TASKS.md) |

## Delivery status

Sprint 01 closed; Sprint 02 phases TODO-0201 and TODO-0202 closed; TODO-0203 open. Sprint 03 production submission has no recorded completion. Sprint 04 documentation preparation is in progress; migration and performance work remain open. See [ROADMAP.md](../product-scope/ROADMAP.md), [TASKS.md](../governance/TASKS.md) and [milestone verification](../reports/MILESTONE-VERIFICATION.md).

## Known gaps

- Alternative sorting exists internally but has no user-facing selector.
- Separate database and work scheduling operations, unawaited WorkManager operations, lack of schedule-generation/early-delivery checks and completion-state suppression are described in the [technical design](../architecture-engineering/TSD.md).
- Schema export is disabled, and no migration baseline is tracked.
- Larger-screen/list performance measurements and numerical coverage targets are absent.

See [milestone verification](../reports/MILESTONE-VERIFICATION.md) for evidence provenance and the [debt ledger](../governance/MEMORY.md) for engineering follow-ups. Detailed, potentially sensitive evidence stays in ignored `private-docs/`.
