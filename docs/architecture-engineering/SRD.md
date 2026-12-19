# Software Requirements Document

## Subsystems and contracts

| ID | Subsystem | Required behavior | Verification |
|---|---|---|---|
| SR-01 | Task repository | Reactive read/search/sort and durable create/update/delete by ID | Room integration regression |
| SR-02 | Task use cases | Add validates title and toggle changes completion; independently callable through repository contract | Unit/integration tests; current update delegates directly |
| SR-03 | Editor | Draft isolated by task ID; preserve unsaved values on recreation; cancel omits writes | Compose recreation regression |
| SR-04 | Scheduler | Unique per-ID work, future-time scheduling, cancellation and rescheduling | WorkManager tests |
| SR-05 | Worker | Reject absent input, skip missing tasks, cleared reminders and reminders more than 15 minutes late; check permission and post current title privately | Worker tests and device checks |
| SR-06 | Navigation | Route list/editor/settings and highlight notification target when found | Interaction and device tests |
| SR-07 | Theme | Read/write supported theme mode using DataStore Flow | Settings and restart smoke |
| SR-08 | Backup | Include intended app database and preferences; supported upgrade retains tasks | Restore and upgrade device tests |

## State and error behavior

Task UI state exposes tasks, search, sort, loading and error. User events dispatch to use cases; navigation and snackbar are emitted as UI events. No UI sort control sends the defined `SortTasks` event. A failed scheduler request after a Room write is a partial failure; desired recovery avoids duplicate tasks and work and must be verified. See [SSD](SSD.md) and [TSD](TSD.md) for state ownership and worker return behavior.

Notification triggers and active search may affect visibility of the targeted task; verify foreground, background and cold launch. See [architecture](ARCHITECTURE.md), [data model](DATA-MODEL.md) and [implementation status](../execution/IMPLEMENTATION-STATUS.md) for current limitations.
