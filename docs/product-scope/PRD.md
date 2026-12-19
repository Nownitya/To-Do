# Product Requirements Document

## Vision, users and scope

Help Android users capture, organize and complete personal tasks without requiring an account or backend. A user can create a task quickly, find it later, track completion and request a best-effort reminder. The target is a single-device experience with Android-supported backup. Account sync, widgets, statistics and explicit import/export are future ideas, subject to approval.

See [PERSONAS.md](PERSONAS.md) for hypothesized user contexts and validation scenarios.

## Functional requirements and acceptance

| ID | Requirement | Acceptance |
|---|---|---|
| PR-01 | Create, edit and delete tasks | Valid task changes persist and appear in the list; editor rejects blank title, limits title/description to 100/500 characters and cancel leaves stored data intact |
| PR-02 | Complete tasks and undo deletion | Completion can toggle; the undo snackbar restores the most recently deleted task while held in the ViewModel |
| PR-03 | Organize and retrieve | Search matches title or description; default list ordering and priority/due-date fields work. Alternative selectable sorting is not an exposed current feature |
| PR-04 | Configure reminders | A future reminder schedules work, edits replace it and deletion cancels it; stale/missing work should not generate misleading notifications; failures should be recoverable without creating duplicate tasks |
| PR-05 | Open reminders | A notification targets the task and highlights it when available in the home list; the public representation omits the title. Filtered/other destinations require verification |
| PR-06 | Preserve drafts | Add/edit fields survive supported Activity recreation and are isolated by task identity |
| PR-07 | Personalize appearance | System, light and dark selections persist; Settings shows version and privacy link |
| PR-08 | Support accessible interaction | Core controls have meaningful semantics and remain reachable with TalkBack, large text and keyboard |
| PR-09 | Preserve local data | Restart and supported upgrade retain tasks; backup behavior matches disclosed scope |

## Non-functional and release acceptance

Support API 26+, offline core flows, Material 3 UI, and best-effort background work. Treat notification denial as a recoverable condition. Use the device and automated checks in [TEST-STRATEGY.md](../testing/TEST-STRATEGY.md). Product requirements express intended behavior; [FEATURES.md](FEATURES.md) and [IMPLEMENTATION-STATUS.md](../execution/IMPLEMENTATION-STATUS.md) distinguish verified outcomes from outstanding work.
