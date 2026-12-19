# Build and Development Guide

## Prerequisites

Install Android Studio compatible with AGP 9.1.1, JDK 21 for Gradle, Android SDK platform 37 and platform tools. CI currently installs `platforms;android-37.0` and `build-tools;36.0.0`. Use an emulator or physical device on API 26+; CI uses API 35. Let Android Studio create `local.properties` with `sdk.dir`. It is ignored by Git.

## Commands

From the root, use the wrapper (`./gradlew` on Unix, `.\gradlew.bat` on Windows).

```sh
./gradlew --version
./gradlew :app:assembleDebug
./gradlew :app:installDebug
./gradlew :app:testDebugUnitTest :app:lintDebug :app:lintRelease
./gradlew :app:connectedDebugAndroidTest
./gradlew :app:assembleRelease :app:bundleRelease
```

The debug APK is in `app/build/outputs/apk/debug/`; release APKs and AABs are under `app/build/outputs/apk/release/` and `app/build/outputs/bundle/release/`. The release configuration has no signing configuration; the default release outputs are unsigned. Android Studio can run the `app` configuration directly.

The [Android CI workflow](../../.github/workflows/android.yml) runs these build, lint and test checks on pushes to `master`, `develop` and `codex/TODO-*`, on PRs to `master` or `develop`, or by manual dispatch. It runs connected regression tests on an API 35 emulator, excluding the manual TalkBack walkthrough. Its verification artifact includes HTML and raw XML reports; its build artifact contains unsigned outputs. CI does not sign, deploy or publish the app.

| Evidence | Location |
|---|---|
| Lint HTML/XML | `app/build/reports/lint-results-*.html` / `lint-results-*.xml` |
| JVM test HTML / JUnit XML | `app/build/reports/tests/testDebugUnitTest/` / `app/build/test-results/testDebugUnitTest/` |
| Connected test HTML / XML | `app/build/reports/androidTests/connected/` / `app/build/outputs/androidTest-results/connected/` |

## Troubleshooting and release

- If SDK or JDK resolution fails, check SDK Manager, `local.properties` and the daemon toolchain configuration in `gradle/gradle-daemon-jvm.properties`. Java source/target is 17 while the Gradle daemon uses 21.
- If connected tests cannot find a target, check `adb devices`, start an emulator or authorize USB debugging. For hosted-equivalent regression, pass `-Pandroid.testInstrumentationRunnerArguments.notClass=com.nowni.to_do.TalkBackWalkthrough`.
- Review failing test/lint reports before retrying. Check the exact Gradle wrapper and catalog versions before changing dependencies.
- Release signing uses owner-controlled material outside Git. The normal release build is not evidence of a signed or published candidate. Follow [milestone verification](../reports/MILESTONE-VERIFICATION.md) and get owner approval before distribution.
