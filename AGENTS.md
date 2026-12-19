# Repository Guidelines

## Project structure

To-Do is a single-module Android app (`com.nowni.to_do`) using Kotlin, Jetpack Compose and Material 3. Production source is under `app/src/main/java/com/nowni/to_do/`.

- `presentation/` — screens, ViewModels, navigation and UI state.
- `domain/` — models, use cases and repository contracts.
- `data/` — Room, repositories, DataStore and WorkManager reminders.
- `core/` — Hilt, shared UI, notifications, permissions and utilities.
- `app/src/main/res/`, `app/src/test/`, `app/src/androidTest/` — resources, JVM tests and instrumented tests.

## Build and verify

Use JDK 21, Android SDK 37 and the Gradle wrapper. Run `./gradlew` on macOS/Linux or `.\gradlew.bat` on Windows. Java target is 17; minimum device API is 26. The [build guide](docs/operations/BUILD-GUIDE.md) covers setup, commands and artifact paths; the [technical requirements](docs/architecture-engineering/TRD.md) list toolchain versions.

```sh
./gradlew :app:testDebugUnitTest :app:lintDebug :app:lintRelease
./gradlew :app:assembleDebug :app:assembleRelease :app:bundleRelease
./gradlew :app:connectedDebugAndroidTest
```

Use behavior-based test names such as `calculateDelay_returnsCorrectMillis`. Target changed behavior and preserve existing callers. Follow [test strategy](docs/testing/TEST-STRATEGY.md) for CI, emulator and manual TalkBack verification. Phase closeout requires all gates in the [sprint rules](docs/governance/SPRINT-AND-PHASE-RULES.md), including zero lint errors and applicable device evidence.

## Engineering rules

Follow [repository rules](docs/governance/RULES.md) for four-space Kotlin formatting, architecture, privacy, data integrity and verification. Important implementation constraints are documented in [architecture](docs/architecture-engineering/ARCHITECTURE.md), [data model](docs/architecture-engineering/DATA-MODEL.md) and [technical design](docs/architecture-engineering/TSD.md).

- Hilt and Room use KSP. Use Navigation 3 typed keys; current navigation is single-pane.
- Room schema export is disabled despite the configured `app/schemas/` directory. Establish the baseline and migration coverage before a schema change.
- Preserve local data through reminder scheduling failures. WorkManager runs best effort; use the current task and permission state.
- Release R8/shrinking is enabled. Verify worker creation in release builds when modifying shrink rules.
- Keep credentials, signing keys, private task data, generated outputs, and `private-docs/` out of commits.

## Workflow and documentation

Use [sprint rules](docs/governance/SPRINT-AND-PHASE-RULES.md), [task ledger](docs/governance/TASKS.md) and [branching workflow](docs/governance/BRANCHING.md). Phase IDs follow `TODO-NNPP` and story IDs `TODO-NNPP-NN`. Branches use `codex/TODO-NNPP-<slug>`. Write descriptive commits with applicable story IDs. PRs include scope, acceptance/results, issues and screenshots for UI changes. Obtain owner approval before release publication.

The [implementation status](docs/execution/IMPLEMENTATION-STATUS.md) contains current evidence and gaps. Maintain categorized specifications under `docs/`, with the [README index](README.md#documentation) as the navigation entry point. Private living reports belong under `private-docs/audits/`. Update impacted documents and record unresolved checks accurately. Run Graphify when significant source structure changes, per sprint rules.

This root `AGENTS.md` is the canonical repo-wide Codex instruction file. [Repository `.codex/` guidance](.codex/AGENTS.md) applies to that directory.
