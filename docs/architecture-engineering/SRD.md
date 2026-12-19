# Software Requirements Document

## Subsystems and contracts

| ID | Subsystem | Required behavior | Verification |
|---|---|---|---|
| SR-01 | Task repository | Reactive read/search/sort and durable create/update/delete by ID | Room integration regression |
| SR-02 | Task use cases | Domain validation and completion transitions; independent of UI and Room | Unit/integration tests |
| SR-03 | Editor | Draft isolated by task ID; preserve unsaved values on recreation; cancel omits writes | Compose recreation regression |
| SR-04 | Scheduler | Unique per-ID work, future-time scheduling, cancellation and rescheduling | WorkManager tests |
| SR-05 | Worker | Reject absent input, skip missing/cleared/overdue task, check permission, post current title privately | Worker tests and device checks |
| SR-06 | Navigation | Route list/editor/settings and highlight notification target when found | Interaction and device tests |
| SR-07 | Theme | Read/write supported theme mode using DataStore Flow | Settings and restart smoke |
| SR-08 | Backup | Include intended app database and preferences; supported upgrade retains tasks | Restore and upgrade device tests |

## State and error behavior

Task UI state exposes tasks, search, sort, loading and error. User events dispatch to use cases; navigation and snackbar are emitted as UI events. Task completion, deletion, undo and scheduling are separate transitions. A failed scheduler request after a Room write is a partial failure; desired recovery avoids duplicate tasks and work and must be verified. WorkManager missing input fails; missing task/cleared reminder or excessive delay returns success without notification, and permission denial retries within the configured limit.

Notification triggers and active search may affect visibility of the targeted task; verify foreground, background and cold launch. See [architecture](ARCHITECTURE.md), [data model](DATA-MODEL.md) and [implementation status](../execution/IMPLEMENTATION-STATUS.md) for current limitations.
