# Repository Guidelines

## Project Structure & Module Organization

To-Do is a single-module Android app built with Kotlin, Jetpack Compose, and Material 3. Production code lives in `app/src/main/java/com/nowni/to_do/`.

- `presentation/` contains screens, ViewModels, navigation, and theme state.
- `domain/` contains task models, repository interfaces, and use cases.
- `data/` implements Room persistence, repositories, DataStore preferences, and WorkManager reminders.
- `core/` contains shared UI, Hilt dependency injection, notifications, permissions, and utilities.
- Android resources are in `app/src/main/res/`, unit tests in `app/src/test/`, instrumented tests in `app/src/androidTest/`, and README images in `screenshots/`.

## Build, Test, and Development Commands

Use Android Studio with JDK 21 and Android SDK 37 installed. The minimum supported device API is 26. Run these commands from the repository root using `./gradlew` on macOS/Linux or `.\gradlew.bat` on Windows.

- `:app:assembleDebug` builds the debug APK.
- `:app:installDebug` installs the app on a connected device or emulator.
- `:app:testDebugUnitTest` runs local JVM tests.
- `:app:connectedDebugAndroidTest` runs instrumented tests on a device.
- `:app:lintDebug :app:lintRelease` runs Android lint for both variants.
- `:app:assembleRelease :app:bundleRelease` builds the optimized release APK and app bundle.

**Required verification gates per phase (from Sprint Rules):**
- Unit tests: `./gradlew testDebugUnitTest`
- Debug build: `./gradlew assembleDebug`
- Release build: `./gradlew assembleRelease`
- Lint (debug): `./gradlew lintDebug` (0 errors required)
- Lint (release): `./gradlew lintRelease` (0 errors required)
- Device verification: Physical/emulator test per phase exit

## Key Versions & Tooling

| Component | Version |
|-----------|---------|
| AGP | 9.1.1 |
| Kotlin | 2.3.20 |
| KSP | 2.3.6 |
| Compile/Target SDK | 37 |
| Min SDK | 26 |
| Gradle Wrapper | 9.4.0 |
| JVM Target | 17 |

Dependencies declared in `gradle/libs.versions.toml`. Compose BOM: `2026.03.00`.

## Architecture & Key Patterns

- **Clean Architecture**: Presentation uses domain use cases and repository contracts. Data provides Room, DataStore and WorkManager implementations; domain code remains independent of these implementations.
- **DI**: Hilt (modules in `core/di/`)
- **Database**: Room with KSP; schema export directory configured at `app/schemas/`, but `AppDatabase` currently disables export. Baseline and migration coverage are tracked in TODO-0401-01.
- **Preferences**: DataStore Preferences (theme mode)
- **Background**: WorkManager with CoroutineWorker for reminders
- **Navigation**: Navigation 3 with a single back stack; adaptive navigation dependency is available. Large-screen behavior is pending measurement.
- **Serialization**: Kotlinx Serialization for Navigation 3 type-safe args
- **ProGuard/R8**: Enabled for release (`isMinifyEnabled = true`, `isShrinkResources = true`)

## Testing Guidelines

Use JUnit 4 for JVM tests and AndroidJUnitRunner with Compose UI, Espresso, and WorkManager testing utilities for device tests. Name tests after behavior, for example `calculateDelay_returnsCorrectMillis`. Cover task persistence, reminders, permission handling, and UI regressions as applicable. No numerical coverage threshold is configured. CI runs builds, lint, unit tests, and API 35 instrumented regressions. Verify TalkBack manually when relevant.

**Test structure:**
- Unit: `app/src/test/` (ReminderWorkerTest, ReminderSchedulerTest)
- Instrumented: `app/src/androidTest/` (TalkBackWalkthrough, ReminderAndRepositoryInstrumentedTest, TaskPrivacyAndDraftTest)

See [Test Strategy](docs/testing/TEST-STRATEGY.md) for the CI/device split, coverage expectations and evidence requirements.

## Commit & Pull Request Guidelines

Write concise, descriptive commit subjects, following examples such as `Refactor task queries to Room-based search and sorting`. Include the issue or phase ID when applicable. PRs should describe changes, link related issues, summarize verification, and include screenshots for UI changes. Follow the sprint naming and closeout rules in `docs/governance/SPRINT-AND-PHASE-RULES.md` when available. Keep local configuration, private documentation, signing keys, and generated build outputs out of commits.

**Branch/PR naming:** `codex/TODO-NNPP-<slug>` (e.g., `codex/TODO-0101-baseline`). PR title: `TODO-NNPP — <Phase Name>`.

## Sprint & Phase Workflow (from SPRINT-AND-PHASE-RULES.md)

- **Phase IDs**: `TODO-NNPP` (e.g., `TODO-0101`, `TODO-0201`)
- **Story IDs**: `TODO-NNPP-NN` — phase-scoped, two-digit sequence within phase
- **Definition of Done**: 100% of phase exit condition passes; all required gates pass
- **Closeout**: Update living report in `private-docs/audits/sprint-NN-report.md`, run `graphify` to sync knowledge graph

## Common Gotchas

- **KSP not KAPT**: Room and Hilt use KSP (`ksp(libs.androidx.room.compiler)`, `ksp(libs.hilt.compiler)`)
- **Navigation 3**: Uses `androidx.navigation3:*` artifacts, not legacy `navigation-compose`
- **Adaptive UI**: Declares `material3-adaptive-navigation3`; the current `NavDisplay` is single-pane. Verify any future two-pane behavior on devices.
- **Notification permission**: Handled via `RequestNotificationPermission` composable (API 33+)
- **Room schema**: Export directory configured at `app/schemas/`; enable export and commit a baseline before a schema change.
- **ProGuard rules**: Active rules cover Room entities/DAOs/databases and Kotlinx Serialization. Explicit WorkManager keep rules are commented out; verify release worker creation before modifying shrink rules.

## Coding Style & Repository Rules

Use four-space indentation, PascalCase for classes and composables, lowerCamelCase for functions/properties, and existing Kotlin formatting. Follow [Repository Rules](docs/governance/RULES.md) for architecture, security, data preservation and verification. Treat the [task ledger](docs/governance/TASKS.md), [roadmap](docs/product-scope/ROADMAP.md) and [implementation status](docs/execution/IMPLEMENTATION-STATUS.md) as the planning and evidence entry points. Do not expose private reports, user task content or credentials. Release publication requires explicit owner approval.

## Files to Know

Maintain the categorized documentation under `docs/` and update links in the root [documentation index](README.md#documentation) when moving or adding files. Keep the root README, AGENTS and LICENSE available as repository entry points.

- `app/build.gradle.kts` — module config, build features, dependencies
- `gradle/libs.versions.toml` — all dependency versions
- `docs/governance/SPRINT-AND-PHASE-RULES.md` — sprint/phase process, DoD, verification gates
- `app/proguard-rules.pro` — release shrink rules
- `private-docs/audits/` — sprint reports (git-ignored)
- [Product requirements](docs/product-scope/PRD.md), [Architecture](docs/architecture-engineering/ARCHITECTURE.md), [Data model](docs/architecture-engineering/DATA-MODEL.md), [ADRs](docs/architecture-engineering/adr/README.md), [Build guide](docs/operations/BUILD-GUIDE.md), [Memory](docs/governance/MEMORY.md), [Glossary](docs/governance/GLOSSARY.md) — canonical Layer 15 references
