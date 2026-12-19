# Project Memory and Technical Debt

## Durable project context

- Android-only, offline-first task manager; application ID `com.nowni.to_do`. One app module is currently appropriate.
- Adopted Kotlin/Compose, Room, Hilt, DataStore, WorkManager and Navigation 3; rationale is captured in [architecture decisions](../architecture-engineering/adr/README.md).
- The December 2026 remediation addressed notification privacy, saved drafts, accessibility and reminder robustness. Sprint 01 closed; Sprint 02 has outstanding Play evidence.
- Version code 3 is locally signed in recorded evidence. Production publication is not recorded as complete.
- Use [TASKS.md](TASKS.md) for phase/story identities and [IMPLEMENTATION-STATUS.md](../execution/IMPLEMENTATION-STATUS.md) for the latest evidence summary. Keep personal account information, signing details and detailed device evidence in `private-docs/`.

## Debt ledger

| Debt | Impact / next evidence | Owner story |
|---|---|---|
| Room schema export disabled | Version-1 export and upgrade-preservation test needed | TODO-0401-01 |
| Separate Room/scheduling operations | Partial failure and idempotent retry need verified behavior | Maintainer; review under reminder regression scope |
| Schedule payload contains only task ID | Assess generation/early delivery behavior for superseded work | Maintainer; reminder regression scope |
| Play retention and delayed reminder open | Fresh Play v3 installation, background delivery and retained-task upgrade | TODO-0203-01 |
| Large-screen and list behavior unmeasured | Profile and capture before/after device evidence | TODO-0401-03 |
| Coverage metrics absent | Evaluate meaningful behavior gaps before defining thresholds | Maintainer; test strategy |

Update this ledger when a decision, debt item or verification result changes. Link the relevant story and distinguish observed findings from proposals.
