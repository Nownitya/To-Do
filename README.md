# ToDo App

![Platform](https://img.shields.io/badge/Platform-Android-green)
![Language](https://img.shields.io/badge/Language-Kotlin-purple)
![UI](https://img.shields.io/badge/UI-Jetpack%20Compose-blue)
![Architecture](https://img.shields.io/badge/Architecture-Clean%20Architecture-orange)
![DI](https://img.shields.io/badge/DI-Hilt-red)

A modern Android ToDo application built with Jetpack Compose and Clean Architecture. The app helps
users manage tasks efficiently with reminders, notifications, search, theme customization, and
persistent local storage.
___

## About The Project

This project was built to strengthen Android development skills using modern Android technologies and best practices. It demonstrates real-world application architecture, local persistence, background task scheduling, dependency injection, and modern UI development using Jetpack Compose.
___

## Screenshots

| Empty Task List                      | Add Task                      | Task List                 |
|--------------------------------------|-------------------------------|---------------------------|
| ![](screenshots/empty_task_list.png) | ![](screenshots/add_task.png) | ![](screenshots/task.png) |

| Settings                      | Notification                               | Highlighted Task                      |
|-------------------------------|--------------------------------------------|---------------------------------------|
| ![](screenshots/settings.png) | ![](screenshots/notification.png) | ![](screenshots/highlighted_task.png) |
___
## Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/Nownitya/To-Do
   ```
2. Open the project in an Android Studio version compatible with AGP 9.1.1. Install JDK 21 and Android SDK 37 (minimum device API 26).
3. Sync the project with Gradle files.
4. Run the app on an emulator or physical device.

From the repository root, run `./gradlew :app:assembleDebug :app:testDebugUnitTest` on macOS/Linux or `.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest` on Windows. See the [build guide](docs/BUILD-GUIDE.md) for installation, release, lint and connected tests.
___

## Features

### Task Management

* Create tasks
* Edit tasks
* Delete tasks
* Mark tasks as completed
* Undo task deletion
* Search tasks

### Organization

* Priority levels (High, Medium, Low)
* Due date support
* Task completion tracking

### Reminders & Notifications

* Schedule task reminders
* WorkManager-based background scheduling
* Notification reminders
* Notification deep linking
* Automatic scroll to the relevant task
* Task highlight animation when opened from a notification

### User Experience

* Material 3 UI
* Jetpack Compose
* Light Theme
* Dark Theme
* System Theme support
* Theme persistence using DataStore
* Swipe-to-delete gesture
___
## Tech Stack

| Category             | Technology                                              |
|----------------------|---------------------------------------------------------|
| Language             | Kotlin 2.3.20                                           |
| UI                   | Jetpack Compose, Material 3                             |
| Architecture         | Clean Architecture, MVVM, Repository Pattern, Use Cases |
| Database             | Room Database                                           |
| Dependency Injection | Hilt                                                    |
| Preferences          | DataStore Preferences                                   |
| Background Tasks     | WorkManager                                             |
| Concurrency          | Kotlin Coroutines, Flow, StateFlow                      |
| Navigation           | Navigation 3                                            |
___
## Architecture

```text
presentation/
│
├── task/
├── navigation/
├── theme/
│
domain/
│
├── model/
├── repository/
├── usecase/
│
data/
│
├── local/
├── repository/
├── reminder/
└── preferences/
```
___

## Project Highlights

* Clean Architecture implementation
* Dependency Injection using Hilt
* Offline-first local storage
* Reminder scheduling with WorkManager
* Notification navigation and task highlighting
* Persistent theme preferences using DataStore
* Modern Android development using Jetpack Compose
___

## Documentation

| Area | Documents |
|---|---|
| Getting started | [Build guide](docs/BUILD-GUIDE.md), [Contributing](CONTRIBUTING.md), [Changelog](CHANGELOG.md) |
| Product | [Business requirements](BRD.md), [PRD](PRD.md), [Features](FEATURES.md), [Roadmap](ROADMAP.md), [Design](DESIGN.md) |
| Engineering | [Architecture](ARCHITECTURE.md), [Technical requirements](TRD.md), [Software requirements](SRD.md), [Data model](DATA-MODEL.md), [ADRs](adr/README.md) |
| Governance | [Agents](AGENTS.md), [Rules](docs/governance/RULES.md), [Branching](BRANCHING.md), [Sprint rules](docs/governance/SPRINT-AND-PHASE-RULES.md), [Glossary](GLOSSARY.md), [Memory](MEMORY.md) |
| Delivery and quality | [Tasks](TASKS.md), [Implementation status](IMPLEMENTATION-STATUS.md), [Test strategy](docs/testing/TEST-STRATEGY.md), [Sprint closeout](docs/reports/SPRINT-CLOSEOUT-REPORT.md), [Milestone verification](docs/reports/MILESTONE-VERIFICATION.md) |
| Security | [Reporting policy](SECURITY.md), [Security architecture](docs/security/SECURITY.md) |

## Version History

### v0.8

* Notification navigation
* Auto-scroll to reminder task
* Task highlight animation

The source now contains version code 3 candidate fixes. See [CHANGELOG.md](CHANGELOG.md) and [implementation status](IMPLEMENTATION-STATUS.md) for candidate verification and pending distribution work.

### v0.7

* Settings screen
* Theme persistence
* System/Light/Dark mode support

### v0.6

* Hilt Dependency Injection

### v0.5

* Search optimization and code improvements

### v0.4

* WorkManager integration

### v0.3

* Due dates and reminders

### v0.2

* Clean Architecture refactor

### v0.1

* Basic CRUD functionality
___

## Future Improvements

* Statistics dashboard
* Data export/import
* Explicit export/restore workflows beyond existing Android system backup
* Home screen widgets
* Multi-module architecture
* Cloud synchronization
___

## Author

**Nownitya Sharma**

Android Developer

- Kotlin
- Jetpack Compose
- Clean Architecture
- Android Development
___

## License

Distributed under the [Apache License 2.0](LICENSE).

```text
Copyright 2026 Nownitya Sharma
Licensed under the Apache License, Version 2.0
```
