# Technical Software Design

## Reminder scheduling algorithm

Source references: `ReminderSchedulerImpl`, `ReminderWorker`, `NotificationHelper`, `TaskViewModel`.

1. Calculate `Duration.between(LocalDateTime.now(), reminderTime).toMillis()`.
2. If the delay is nonpositive, return without enqueuing work.
3. Build a one-time WorkManager request with the initial delay and long `taskId` input.
4. Enqueue unique work named `task_reminder_<taskId>` with `ExistingWorkPolicy.REPLACE`. Cancel using the same name.
5. At execution, reject absent input (sentinel `-1L`); load the current task through its repository. Skip an absent task, cleared reminder or a reminder more than 15 minutes late.
6. On API 33+, check notification permission. Retry while `runAttemptCount < 3`, otherwise fail. On permitted execution, build a private notification with the current title and generic public version, then post through `NotificationManagerCompat`.

The worker has no persisted schedule-generation field, explicit early-delivery guard or completion-state check. Completing a task only changes `isCompleted`; the current toggle flow does not cancel reminder work. WorkManager provides best-effort timing. The scheduler enqueues/cancels work without awaiting the returned operation. A write can succeed before scheduling fails; repeated saves after a failure can insert a duplicate task. Exercise failure, cancellation and retry paths before modifying the boundary.

## Internal data contracts

| Boundary | Value | Semantics |
|---|---|---|
| WorkManager data | `taskId: Long` | Persistent task lookup; no task title in payload |
| Unique work name | `task_reminder_<taskId>` | Replacement and cancellation key |
| Notification intent | `NotificationsConstants.EXTRA_TASK_ID` (`"extra_task_id"`, Long) | Target task ID passed to exported launcher; validate by current state |
| Task ID sentinel | `-1L` | No pending/valid target; invalid worker input fails |
| Room dates | Nullable ISO-format text | Java `LocalDate` and `LocalDateTime` conversions |
| Preference | `settings`, key `theme_mode` | Supported `ThemeMode` enum name |

## Search and sorting

`TaskViewModel` updates the query and debounces observation by 300 ms. `TaskRepositoryImpl` selects the DAO query based on `SortField` and maps each entity to a domain task. DAO queries bind the search argument and use SQL `LIKE` with surrounding `%` against title or description. User-entered `%` and `_` retain SQL wildcard meaning in the current query. All active sort queries place incomplete tasks before completed ones. Secondary ordering is descending ID for created date/completion status, ascending due date, HIGH/MEDIUM/LOW priority, case-insensitive title or ascending reminder date. No separate full-text index or explicit tie-breaker exists for the latter sorts. The UI never sends `SortTasks`, so the active user-facing ordering is `CREATED_DATE` (descending ID within completion groups).

## Notification navigation

The immutable pending intent addresses `MainActivity` with the task ID and `SINGLE_TOP` / `CLEAR_TOP` intent flags. `onCreate` and `onNewIntent` capture the ID. The home effect looks for a matching visible task, scrolls to its index and highlights it for 2500 ms before resetting the target. Verify behavior when a task is filtered, absent or opened from another destination; the current implementation relies on the home list containing a match.

## Verification and constraints

No network protocol, external API or binary message format is implemented. The contracts above describe app-internal interfaces. Check repository mappings, date conversion, permission paths, stale reminders, task navigation and recovery using [the test strategy](../testing/TEST-STRATEGY.md). See [SSD.md](SSD.md) for runtime ownership.
