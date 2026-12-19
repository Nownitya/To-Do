# Project Memory and Technical Debt

## Durable project context

- Android-only, offline-first task manager; application ID `com.nowni.to_do`. One app module is currently appropriate.
- Adopted Kotlin/Compose, Room, Hilt, DataStore, WorkManager and Navigation 3; rationale is captured in [architecture decisions](../architecture-engineering/adr/README.md).
- The December 2026 remediation introduced notification privacy, saved drafts, accessibility and reminder robustness. Use [implementation status](../execution/IMPLEMENTATION-STATUS.md) for candidate and phase outcomes.
- Use [TASKS.md](TASKS.md) for phase/story identities and [IMPLEMENTATION-STATUS.md](../execution/IMPLEMENTATION-STATUS.md) for the latest evidence summary. Keep personal account information, signing details and detailed device evidence in `private-docs/`.

## Debt ledger

| Debt | Impact / next evidence | Owner story |
|---|---|---|
| Room schema export disabled | Version-1 export and upgrade-preservation test needed | TODO-0401-01 |
| Separate Room/scheduling operations | Partial failure and idempotent retry need verified behavior | Maintainer; review under reminder regression scope |
| Schedule payload contains only task ID; completion not checked | Assess generation/early delivery and completed-task reminder behavior | Maintainer; reminder regression scope |
| Play retention and delayed reminder open | Fresh Play v3 installation, background delivery and retained-task upgrade | TODO-0203-01 |
| Large-screen and list behavior unmeasured | Profile and capture before/after device evidence | TODO-0401-03 |
| Coverage metrics absent | Evaluate meaningful behavior gaps before defining thresholds | Maintainer; test strategy |
| Alternative sorting has no UI control; domain importance is not persisted | Determine product need before exposing either behavior | Maintainer; product review |

Update this ledger when a decision, debt item or verification result changes. Link the relevant story and distinguish observed findings from proposals.
