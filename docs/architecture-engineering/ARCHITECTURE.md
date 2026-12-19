# System Architecture

## Context and boundaries

To-Do is a single-module, offline-first Android application (`com.nowni.to_do`). Users interact with Compose UI. Android provides notification delivery, background scheduling and optional system backup. The privacy policy opens through an external browser. There is no app backend or remote API.

```mermaid
flowchart LR
    User --> UI[Compose / NavDisplay]
    UI --> VM[TaskViewModel]
    UI --> ThemeVM[ThemeViewModel]
    VM --> Cases[Domain task use cases]
    Cases --> Contract[TaskRepository interface]
    Contract --> Repo[TaskRepositoryImpl]
    Repo --> DB[(Room task database)]
    VM --> Scheduler[ReminderScheduler]
    Scheduler --> WM[WorkManager]
    WM --> Worker[ReminderWorker]
    Worker --> Contract
    Worker --> Notify[Android notification]
    Notify --> Activity[MainActivity]
    Activity --> UI
    ThemeVM --> ThemePreferences[ThemePreferences]
    ThemePreferences --> Prefs[(DataStore settings)]
```

## Components and responsibilities

| Layer | Responsibilities |
|---|---|
| Presentation | Compose screens, navigation keys, task state/events and ViewModels |
| Domain | Models, use cases, repository contract and sort definitions |
| Data | Room DAO/entity/mappers, repository implementation, preferences and reminder scheduler/worker |
| Core | Hilt modules, notification construction, permission UI and shared theme/utilities |

Hilt binds implementations and provides shared dependencies. Domain code depends on its own contracts; the ViewModel currently consumes the reminder interface in the data package. The worker resolves current task state through the repository. The repository maps persistence objects to domain tasks and exposes reactive reads.

## Data and failure flows

Task writes and reminder scheduling are separate operations that can fail independently. The application requests WorkManager changes after Room writes; it does not await WorkManager operation completion or provide transactional recovery. See [TSD.md](TSD.md) for the worker, scheduling, search and notification navigation algorithms. See [SSD.md](SSD.md) for lifecycle and state ownership.

## Decisions and limitations

See [ADRs](adr/README.md), [DATA-MODEL.md](DATA-MODEL.md), [SRD.md](SRD.md), [TRD.md](TRD.md), [SSD.md](SSD.md) and [TSD.md](TSD.md). Database schema export and measured large-screen behavior remain open; current `NavDisplay` uses a single back stack rather than a verified two-pane layout.
