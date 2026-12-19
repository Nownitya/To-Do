# System Architecture

## Context and boundaries

To-Do is a single-module, offline-first Android application (`com.nowni.to_do`). Users interact with Compose UI. Android provides notification delivery, background scheduling and optional system backup. The privacy policy opens through an external browser. There is no app backend or remote API.

```mermaid
flowchart LR
    User --> UI[Compose / Navigation 3]
    UI --> VM[TaskViewModel / ThemeViewModel]
    VM --> Domain[Domain use cases and repository interface]
    Domain --> Repo[TaskRepositoryImpl]
    Repo --> DB[(Room task database)]
    VM --> Scheduler[ReminderScheduler]
    Scheduler --> WM[WorkManager]
    WM --> Worker[ReminderWorker]
    Worker --> Domain
    Worker --> Notify[Android notification]
    Notify --> UI
    VM --> Prefs[(DataStore settings)]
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

Task writes occur in Room, then reminder changes are requested through WorkManager. These operations are separate and can fail independently; preserve task data and verify recovery before changing this boundary. Unique work is keyed by task ID. The worker rereads the task, skips missing/cleared or excessively late reminders and checks notification permission. Notification taps supply a task ID to the launcher and list navigation. Theme preferences use a separate DataStore flow.

## Decisions and limitations

See [ADRs](adr/README.md), [DATA-MODEL.md](DATA-MODEL.md), [SRD.md](SRD.md), [TRD.md](TRD.md), [SSD.md](SSD.md) and [TSD.md](TSD.md). Database schema export and measured large-screen behavior remain open; current `NavDisplay` uses a single back stack rather than a verified two-pane layout.
