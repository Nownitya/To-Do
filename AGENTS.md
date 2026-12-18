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

## Coding Style & Naming Conventions

Use four-space indentation and Kotlin idioms. Use PascalCase for classes and composables, lowerCamelCase for functions and properties, and descriptive names such as `TaskViewModel` and `AddTaskUseCase`. Keep business rules in the domain layer, state in ViewModels, and persistence behind repository interfaces. Declare dependency versions in `gradle/libs.versions.toml`. Use Android Studio formatting and Android Lint.

## Testing Guidelines

Use JUnit 4 for JVM tests and AndroidJUnitRunner with Compose UI, Espresso, and WorkManager testing utilities for device tests. Name tests after behavior, for example `calculateDelay_returnsCorrectMillis`. Cover task persistence, reminders, permission handling, and UI regressions as applicable. No numerical coverage threshold is configured. CI runs builds, lint, unit tests, and API 35 instrumented regressions. Verify TalkBack manually when relevant.

## Commit & Pull Request Guidelines

Write concise, descriptive commit subjects, following examples such as `Refactor task queries to Room-based search and sorting`. Include the issue or phase ID when applicable. PRs should describe changes, link related issues, summarize verification, and include screenshots for UI changes. Follow the sprint naming and closeout rules in `docs/governance/SPRINT-AND-PHASE-RULES.md` when available. Keep local configuration, private documentation, signing keys, and generated build outputs out of commits.
