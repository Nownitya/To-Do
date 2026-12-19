# Data Model and Persistence

## Entity relationship

Room database `todo_database`, schema version 1, contains one application entity, the `tasks` table. There are no foreign keys between application entities. WorkManager stores its own scheduling records; the application associates work with tasks by ID.

| Field | Kotlin type | Meaning |
|---|---|---|
| id | Long | Auto-generated primary key; 0 indicates a new entity |
| title | String | Required nonblank title (use-case validation) |
| description | String | Optional text represented by an empty string when absent |
| priority | String | LOW, MEDIUM or HIGH; mapped to `TaskPriority` |
| isCompleted | Boolean | Task completion state |
| dueDate | LocalDate? | Optional calendar date serialized as text |
| reminderDateTime | LocalDateTime? | Optional local reminder timestamp serialized as text |

`TaskEntity` and `TaskMappers` bridge Room and the domain `Task` model. `TaskDao` offers reactive queries with bound title/description search and sort-specific SQL, plus single-task read, insert, update and delete. Date converters use ISO-compatible Java time strings.

## Preferences and ownership

DataStore `settings` stores `theme_mode` as a string enum (`SYSTEM`, `LIGHT`, `DARK`). Room owns durable task state. Editor drafts use saved Compose state, and the recently deleted task is held for undo in the ViewModel. Reminder work holds the task ID; the worker reads the current persisted task.

## Schema evolution and backup

The Gradle schema directory is configured at `app/schemas/`, but `AppDatabase` has `exportSchema = false` and no schema files are tracked. Enable export and commit the version-1 baseline before changing the schema; add and verify explicit migrations against existing data (TODO-0401-01). No destructive fallback is configured in `DatabaseModule`.

System backup rules include the database domain and DataStore directory; see [security architecture](docs/security/SECURITY.md). Upgrade-retention verification remains open for the Play candidate.
