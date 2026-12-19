# Feature Register

Feature IDs are stable documentation identifiers. Status describes current source and recorded verification. Implemented means code exists; verified means relevant evidence is recorded for a past candidate, with current release gates listed separately.

| ID | Feature | Status | Requirement / evidence |
|---|---|---|---|
| F-01 | Task creation and editing | Implemented | PR-01; persistence tests and editor draft regression; title limited to 100 and description to 500 characters in UI |
| F-02 | Delete and undo | Verified | PR-02; `TaskPrivacyAndDraftTest` |
| F-03 | Completion toggle | Implemented | PR-02; `ToggleTaskUseCase` |
| F-04 | Search and sorting | Search/default ordering exposed; alternative sorts internal only | PR-03; `TaskDao`, `TaskRepositoryImpl`, `ExpandableSearchAppBar` |
| F-05 | Priorities and due dates | Implemented | PR-03; repository field persistence tests |
| F-06 | Scheduled reminders | Implemented; Play delivery and failure/retry recovery open | PR-04; worker and scheduler tests; see [technical design](../architecture-engineering/TSD.md) |
| F-07 | Notification navigation and highlighting | Verified on earlier device; v3 retest open | PR-05; Sprint 01 report |
| F-08 | Public notification redaction | Verified | PR-05; notification test and device check |
| F-09 | Draft restoration | Verified | PR-06; Activity recreation regression |
| F-10 | System/light/dark themes | Implemented | PR-07; `ThemePreferences` |
| F-11 | Settings privacy link and version | Implemented; prior link check recorded | PR-07; Play verification |
| F-12 | Accessibility and adaptive usability | Earlier core flows verified; latest emulator TalkBack failed; larger-screen measurement open | PR-08; [verification evidence](../reports/MILESTONE-VERIFICATION.md) |
| F-13 | Local data backup/restore | System backup configured; Play upgrade retention open | PR-09; backup rules and Sprint 02 |
| F-14 | Schema export and migration coverage | Planned | TODO-0401-01 |
| F-15 | Statistics, widgets, explicit export/import and sync | Exploratory | Roadmap conditional backlog |

See [PRD](PRD.md), [test strategy](../testing/TEST-STRATEGY.md) and [implementation status](../execution/IMPLEMENTATION-STATUS.md) for acceptance and verification. New feature IDs are appended; retire features by recording the reason and status.
