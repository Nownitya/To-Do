# Test Strategy

## Test layers

| Layer | Location / tool | Focus |
|---|---|---|
| Unit | `app/src/test/`, JUnit 4, coroutine and WorkManager test dependencies | Six existing methods: example arithmetic, timing/name calculations, class reference and permission placeholder; production scheduler/worker logic is not directly exercised by these JVM tests |
| Integration | `app/src/androidTest/`, AndroidJUnitRunner, Room, WorkManager harness | Task persistence, scheduling and worker behavior |
| UI | Compose UI JUnit4, Espresso dependencies | Existing automated UI scenarios: add-task draft recreation and delete/undo; public notification payload tested directly |
| Manual/device | Physical device and emulator | TalkBack, large text, IME, lock screen, foreground/background/cold launch, upgrade and 16 KB compatibility |

Existing production-facing regressions are `ReminderAndRepositoryInstrumentedTest` (nine methods) and `TaskPrivacyAndDraftTest` (three methods, including public notification payload). `ExampleInstrumentedTest` checks package identity; `TalkBackWalkthrough` is excluded from hosted emulator runs and its latest retained local run failed. Repeat the walkthrough with appropriate accessibility setup, record the result and investigate remaining failures. Current automated checks do not establish full reminder navigation, task-edit draft isolation, scheduling failure recovery or migration coverage.

## Verification commands

Run from the repository root using `./gradlew` (or `.\gradlew.bat` on Windows).

```sh
./gradlew :app:testDebugUnitTest :app:lintDebug :app:lintRelease
./gradlew :app:assembleDebug :app:assembleRelease :app:bundleRelease
./gradlew :app:connectedDebugAndroidTest
```

CI runs those build/lint/unit gates and instrumented regression on API 35, excluding `com.nowni.to_do.TalkBackWalkthrough`. See [build guide](../operations/BUILD-GUIDE.md) for report and XML paths. Required phase gates are defined in [sprint rules](../governance/SPRINT-AND-PHASE-RULES.md).

## Coverage and acceptance

No numerical coverage threshold or coverage tool is currently configured. Prioritize changed behavior and acceptance scenarios in the [PRD](../product-scope/PRD.md), with explicit failure paths for data retention and reminder scheduling. Lint must report zero errors at phase close. Record candidate commit/version, date, device/API/variant, expected and observed results, report paths and outstanding checks. Obtain Play-delivered evidence for distribution-specific acceptance. See [milestone verification](../reports/MILESTONE-VERIFICATION.md).
