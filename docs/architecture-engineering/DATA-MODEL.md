# Data Model and Persistence

## Entity relationship

Room database `todo_database`, schema version 1, contains one application entity, the `tasks` table. There are no foreign keys between application entities. WorkManager stores its own scheduling records; the application associates work with tasks by ID.

| Field | Kotlin type | Meaning |
|---|---|---|
| id | Long | Auto-generated primary key; 0 indicates a new entity |
| title | String | Required nonblank title enforced by add use case and editor; update use case delegates directly |
| description | String | Optional text represented by an empty string when absent |
| priority | String | LOW, MEDIUM or HIGH; mapped to `TaskPriority` |
| isCompleted | Boolean | Task completion state |
| dueDate | LocalDate? | Optional calendar date serialized as text |
| reminderDateTime | LocalDateTime? | Optional local reminder timestamp serialized as text |

`TaskEntity` and mapper extension functions in `TaskMappers.kt` bridge Room and the domain `Task` model. The domain `isImportant` property has no persisted column or mapper assignment and defaults to false on reads. It is not a separate implemented feature. `TaskDao` offers reactive queries with bound title/description search and sort-specific SQL, plus single-task read, insert (`REPLACE` conflict policy), update and delete. Date converters use ISO-compatible Java time strings; reminder timestamps have no time-zone offset stored.

## Preferences and ownership

DataStore `settings` stores `theme_mode` as a string enum (`SYSTEM`, `LIGHT`, `DARK`), falling back to `SYSTEM` only when the key is absent. An unknown stored enum string is not handled explicitly. See [software structure](SSD.md) for transient state and reminder ownership.

## Schema evolution and backup

Room schema export is enabled and the version-1 baseline is stored at `app/schemas/com.nowni.to_do.data.local.database.AppDatabase/1.json`. Keep this baseline under version control. Before changing the schema, add an explicit migration and verify that existing tasks survive an upgrade (TODO-0401-01). No destructive fallback is configured in `DatabaseModule`.

System backup rules include the database domain and DataStore directory; see [security architecture](../security/SECURITY.md). Upgrade-retention verification remains open for the Play candidate.
