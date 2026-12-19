# Milestone Verification — To-Do 0.8

## Candidate and release decision

| Field | Recorded value |
|---|---|
| Package | `com.nowni.to_do` |
| Version | 0.8, code 3 |
| Source reference | `498ccf6` — v3 reminder and backup fixes; retained test reports lack an embedded commit ID |
| Included phases | TODO-0201 and TODO-0202 closed; TODO-0203 in progress |
| Artifact | Signed v3 AAB recorded locally December 13, 2026; exact SHA-256 and signing evidence retained in private sprint report |
| Release decision | Pending complete Play-delivered evidence and owner approval |
| Rollback | Owner to identify previously verified version and recovery/release strategy before publication |

## Verification gates from recorded evidence

| Gate | Result | Remaining evidence |
|---|---|---|
| Unit tests | 6/6 passed in retained Dec 13 JUnit XML | Repeat on any changed candidate |
| Debug and release lint | 0 errors, 35 warnings each | Repeat on any changed candidate |
| Debug/release build and AAB | Built and locally signed | Confirm exact candidate at upload |
| API 37 16 KB emulator | 13/14 instrumented passed, 1 failure in `TalkBackWalkthrough.captureAnnouncements` | Resolve/retest TalkBack and Play-delivered smoke |
| Privacy and notification | Prior redaction/link checks recorded | v3 background delivery verification |
| Play upgrade | Package upgrade observed for earlier candidate | Demonstrate retained task data across supported Play update |
| Production access | Decision recorded complete | Confirm listing/declarations and owner submission approval |

## Evidence reconciliation (December 19, 2026)

The earlier private narrative reported 33 unit tests. The current tracked source has six JVM test methods and the retained XML files under `app/build/test-results/testDebugUnitTest/` contain three scheduler, two worker and one example test, all passed. Use six as the available verified count. Debug and release lint XML under `app/build/reports/` each contain 35 warnings and zero errors. Connected-test XML under `app/build/outputs/androidTest-results/connected/` records 14 tests, 13 passed and one TalkBack failure. The retained connected output groups the notification privacy test under `ReminderPrivacyTest`, while current source places it in `TaskPrivacyAndDraftTest`. These outputs establish historical results, not fresh verification of the exact source revision or signed AAB.

Record date, candidate hash, device/OS, variant, expected and observed outcome, evidence and owner in the private living report. After publication, verify Play availability, install and smoke results and confirm artifact correspondence. No production publication or post-publication smoke completion is recorded. See [sprint reports](SPRINT-CLOSEOUT-REPORT.md) and [implementation status](../execution/IMPLEMENTATION-STATUS.md).
