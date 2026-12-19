# ADR 0002 — WorkManager reminders

**Status:** Adopted (recorded retrospectively, December 19, 2026)

## Context

Users request future task reminders when the app may be in the background. Android can delay scheduled background work, and notification permission may be denied.

## Decision

Use one-time unique WorkManager jobs keyed by task ID through `ReminderScheduler`. The worker fetches current task data and checks permission and reminder age before posting. The current grace period is 15 minutes. An exact-alarm approach is an alternative requiring a separate timing, permission and product review.

## Consequences

Delivery is best effort. Separate persistence and scheduler writes can diverge on failure. Currently the input contains task ID only; generation-aware validation remains a potential improvement. Retain regression coverage for deleted, altered, delayed and permission-denied work.

## Evidence

`ReminderScheduler`, `ReminderWorker`, `ReminderAndRepositoryInstrumentedTest`; [implementation status](../../execution/IMPLEMENTATION-STATUS.md).
