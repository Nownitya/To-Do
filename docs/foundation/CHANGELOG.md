# Changelog

Notable changes are grouped by release. Version names and codes are separate; a new Android build can retain the same display version. Entries come from the README, Git history and recorded verification.

## Unreleased

- Documentation baseline: contributor guidance, product and engineering specifications, governance, testing and release verification references.
- Organize project documentation into categories and add market requirements, personas, software structure, technical design and benchmark planning.
- Audit documentation against source and retained verification reports; reconcile test counts and clarify currently exposed behavior.

## 0.8 · Version code 3 candidate

- Allow delayed background reminders within a 15-minute grace period.
- Scope Android system backup and device transfer to the database domain and DataStore directory.
- Add regression coverage for delayed worker execution.

These are changes introduced in the version code 3 candidate (`498ccf6`). See [implementation status](../execution/IMPLEMENTATION-STATUS.md) for distribution evidence.

## 0.8 · Version code 2 internal testing

- Redact task titles in public notification views and retain task navigation.
- Preserve editor drafts during Activity recreation and improve accessibility.
- Introduce task-ID-based reminder work and a current-task lookup in the worker.
- Add the Settings privacy policy link.
- Add regression tests and Android build, lint and instrumented CI.

These changes were recorded in the post-`v0.8` remediation and version code 2 internal-testing work. Distribution status remains in the implementation status document.

## 0.8

- Notification deep links, task auto-scroll and task highlighting.

## 0.7

- Settings, system/light/dark theme selection and persistent preferences.

## 0.6

- Hilt dependency injection.

## 0.5

- Room-based search and sorting improvements.

## 0.4

- WorkManager integration.

## 0.3

- Due dates and task reminders.

## 0.2

- Clean Architecture refactor.

## 0.1

- Basic task creation, reading, updating and deletion.
