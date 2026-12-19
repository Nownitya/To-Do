# Performance Benchmark Report

**Status:** Baseline evidence register and measurement plan. Reviewed December 19, 2026. No new profiler measurements were captured for this documentation change.

## Existing observations

| Candidate / environment | Recorded measurement or observation | Interpretation |
|---|---|---|
| Earlier Play v2 candidate, API 37 emulator | First background reminder ran 62 seconds late and was skipped | Scheduling latency can exceed the original delivery window; a single observation is not a latency distribution |
| Local API 37 emulator | 16,384-byte page size; functional results in [milestone verification](MILESTONE-VERIFICATION.md) | Compatibility environment, not a speed benchmark |
| Current search implementation | 300 ms configured debounce | Code-defined delay, not measured search response time |
| Current reminder worker | 15-minute grace period | Code-defined late-delivery limit, not an observed SLA |

The detailed source evidence remains in ignored `private-docs/`. Previous results were recorded December 13, 2026. No measured startup time, scrolling jank, memory footprint, task query throughput or representative reminder delivery distribution is available.

## Benchmark plan — TODO-0401-03

| Scenario | Proposed procedure | Measurement |
|---|---|---|
| Cold/warm startup | Run repeated launches on a release-equivalent build with consistent device state | Time to initial display and fully usable list; report median and tail |
| Task list/search | Seed synthetic datasets of 100, 1,000 and 10,000 tasks; repeat visible search/default ordering and scroll, exercise alternative sort queries separately | Query/UI response time, frame timing, memory usage |
| Editor and large screen | Repeat add/edit with keyboard, large font and resized supported windows | Clipping or unreachable actions, interaction/frame timing |
| Reminder delivery | Schedule synthetic tasks in foreground/background under documented power conditions | Actual minus requested delivery time, skipped/duplicate count, navigation result |
| Regression comparison | Run identical scenarios on baseline and changed commit, same build variant/device | Before/after measurements with sample count and limitations |

Use Android Studio profiler, system tracing or a suitable benchmark harness. Identify device/API, candidate revision, build variant, dataset, power/thermal settings, repetitions, measurement tool and units. Avoid using real private tasks in fixtures. Do not treat configured timing or functional pass counts as measured performance. Agree thresholds after collecting a reproducible baseline, then report observed results and unresolved issues under the owning story.

See [test strategy](../testing/TEST-STRATEGY.md), [technical requirements](../architecture-engineering/TRD.md) and [milestone verification](MILESTONE-VERIFICATION.md).
