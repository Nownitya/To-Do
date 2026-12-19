# Test Strategy

## Test layers

| Layer | Location / tool | Focus |
|---|---|---|
| Unit | `app/src/test/`, JUnit 4, coroutine and WorkManager test dependencies | Pure rules, timing calculations and failure/retry logic where feasible |
| Integration | `app/src/androidTest/`, AndroidJUnitRunner, Room, WorkManager harness | Task persistence, scheduling and worker behavior |
| UI | Compose UI JUnit4, Espresso | Draft recreation, delete/undo, permission and navigation behavior |
| Manual/device | Physical device and emulator | TalkBack, large text, IME, lock screen, foreground/background/cold launch, upgrade and 16 KB compatibility |

Existing primary regressions are `ReminderAndRepositoryInstrumentedTest`, `TaskPrivacyAndDraftTest`, `ReminderSchedulerTest` and `ReminderWorkerTest`. `TalkBackWalkthrough` requires manual setup and is excluded from the hosted emulator run. Some unit tests are basic or placeholders; do not infer full behavior coverage from counts.

## Verification commands

Run from the repository root using `./gradlew` (or `.\gradlew.bat` on Windows).

```sh
./gradlew :app:testDebugUnitTest :app:lintDebug :app:lintRelease
./gradlew :app:assembleDebug :app:assembleRelease :app:bundleRelease
./gradlew :app:connectedDebugAndroidTest
```

CI runs those build/lint/unit gates and instrumented regression on API 35, excluding `com.nowni.to_do.TalkBackWalkthrough`. Reports are under `app/build/reports/`. Required phase gates are defined in [sprint rules](../governance/SPRINT-AND-PHASE-RULES.md).

## Coverage and acceptance

No numerical coverage threshold or coverage tool is currently configured. Prioritize changed behavior and acceptance scenarios in the [PRD](../product-scope/PRD.md), with explicit failure paths for data retention and reminder scheduling. Lint must report zero errors at phase close. Record candidate commit/version, date, device/API/variant, expected and observed results, report paths and outstanding checks. Obtain Play-delivered evidence for distribution-specific acceptance. See [milestone verification](../reports/MILESTONE-VERIFICATION.md).
