# Software Structure Design

## Module decomposition

The application uses one Gradle `app` module. Package responsibilities and runtime dependencies are documented below; boundaries are logical and reviewed rather than enforced by separate modules.

| Subsystem | Source package | Public boundary / owner |
|---|---|---|
| Application | `com.nowni.to_do` | `ToDoApplication`, `MainActivity`, application theme/root navigation |
| Navigation | `presentation.navigation` | `AppNavGraph`, typed `NavKey` destinations |
| Task UI | `presentation.task` | `TaskViewModel`, `TaskState`, `TaskEvent`, `TaskUiEvent`, screens/components |
| Theme UI | `presentation.theme` | `ThemeViewModel` and theme selection |
| Domain | `domain.model`, `domain.usecase`, `domain.repository`, `domain.sort` | Task, `TaskUseCases`, `TaskRepository`, `SortField` |
| Persistence | `data.local`, `data.repository` | `AppDatabase`, `TaskDao`, `TaskEntity`, mappers, `TaskRepositoryImpl` |
| Reminder subsystem | `data.reminder` | `ReminderScheduler`, implementation, `ReminderWorker` |
| Preferences | `data.preferences` | `ThemePreferences` backed by DataStore |
| Shared infrastructure | `core.di`, `core.notification`, `core.permission`, `core.ui`, `core.utils` | Hilt bindings, permission UI, notification builder, theme and utilities |

## Concurrency and lifecycle

| Execution path | Current behavior | Invariant / limitation |
|---|---|---|
| UI state | `MutableStateFlow` and lifecycle-aware collection | Observe immutable state; avoid blocking UI work |
| Search | ViewModel cancels the previous search job, waits 300 ms and restarts observation | Latest query should reach the DAO; old observation is cancelled |
| Task mutations | Coroutines launched in `viewModelScope`; Room suspend APIs perform persistence | Separate launches and scheduler calls are not an atomic transaction; retry/recovery must preserve task identity |
| Notification worker | `CoroutineWorker`; current task lookup uses `Dispatchers.IO` | Work has its own lifecycle and rereads persistent data; validate stale work |
| Theme | DataStore Flow exposed with `stateIn` and `WhileSubscribed(5000)` | State follows preferences; write through ViewModel |
| Editor | Draft fields use `rememberSaveable(taskId)` | Preserve unsaved state during recreation; isolate by task identity |

## State ownership and error handling

Room owns persisted tasks, DataStore owns theme preferences, the editor owns draft state, and the task ViewModel owns current list/search/error state plus the most recently deleted task for undo. WorkManager owns queued work; the application scheduler associates jobs by task ID. ViewModel mutations emit feedback/navigation events or update errors. The worker returns success for intentionally skipped work, retries permission denial within its limit, and fails invalid input or notification posting failure.

Detailed algorithms and payloads are in [TSD.md](TSD.md). The logical architecture and data contracts are in [ARCHITECTURE.md](ARCHITECTURE.md) and [DATA-MODEL.md](DATA-MODEL.md). Concurrency changes require targeted state, partial-failure and lifecycle regression evidence.
