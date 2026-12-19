# Project Glossary

| Term | Canonical meaning |
|---|---|
| Task | User-entered title, description, priority, completion, optional due date and optional reminder |
| Due date | Calendar date for completing a task; independent of reminder delivery |
| Reminder | User-selected local date/time stored on a task; eligible future reminders are requested as WorkManager jobs keyed by task ID |
| Draft | Unsaved editor state associated with the identity of a new or existing task |
| Task ID | Room-generated Long identifying a persisted task |
| Public notification | Generic representation of a reminder that Android may show according to lock-screen/user privacy settings |
| Version name / code | User-visible Android version string / monotonically increasing build identifier used for distribution |
| Candidate | Specific commit and build artifact identified for verification; approval is separate |
| Phase | Independently verifiable slice, `TODO-NNPP` |
| Story | Smallest planned implementation and review unit, `TODO-NNPP-NN` |
| Sprint | Milestone owning one or more phases |
| Definition of Done (DoD) | All specified exit conditions and verification gates are satisfied |
| Play delivery | Installation through Google Play, distinct from locally installed APKs |
| `sim`, `build`, `device`, `play` | Evidence labels defined in the [sprint rules](SPRINT-AND-PHASE-RULES.md) |
