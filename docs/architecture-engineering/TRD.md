# Technical Requirements Document

## Platform and toolchain

| Component | Value |
|---|---|
| Android application ID | `com.nowni.to_do` |
| Minimum / compile / target SDK | 26 / 37 / 37 |
| AGP / Gradle wrapper | 9.1.1 / 9.4.0 |
| Kotlin / KSP | 2.3.20 / 2.3.6 |
| Gradle daemon JDK / Java target | 21 / 17 |
| Compose BOM / Room / WorkManager | 2026.03.00 / 2.8.4 / 2.11.1 |
| Hilt / Navigation 3 runtime and UI | 2.59.2 / 1.0.1 |
| Release controls | R8 minification, resource shrinking, owner-managed signing |

Source of truth: [version catalog](../../gradle/libs.versions.toml), [module configuration](../../app/build.gradle.kts), and [build guide](../operations/BUILD-GUIDE.md).

## Engineering requirements

| ID | Requirement | Verification |
|---|---|---|
| TR-01 | Core task reads and writes work offline on supported Android devices | Repository and UI tests |
| TR-02 | Preserve persisted data through normal updates | Room migration and Play upgrade evidence; schema export currently open |
| TR-03 | Perform reminder scheduling through WorkManager, using task ID payload | Scheduler/worker tests and device delivery |
| TR-04 | Use lifecycle-aware reactive UI state and keep database work behind repository boundaries | Code review and regression tests |
| TR-05 | Support notification permission behavior on API 33+ and private lock-screen content | Instrumented and manual device checks |
| TR-06 | Verify release packaging and 16 KB compatibility on representative hardware/emulator | Release build and device evidence |

## Budgets and constraints

No numeric memory, binary size, startup, battery or frame-time budget is approved. Profile representative task lists and large-screen configurations under TODO-0401-03 before establishing thresholds. WorkManager delivery is best effort; device scheduling is outside the app's direct control. Current delay and retry constants are documented in [TSD.md](TSD.md).

Quality gates and evidence are defined in [test strategy](../testing/TEST-STRATEGY.md). The [benchmark report](../reports/BENCHMARK-REPORT.md) records available observations and planned measurements.
