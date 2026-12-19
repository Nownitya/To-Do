# User Personas

These archetypes are product hypotheses derived from existing To-Do features. They have not been validated through interviews or usage studies. They describe contexts and goals without assuming demographic characteristics.

## P-01 — Everyday organizer

- **Context:** Captures errands, chores and short personal tasks during the day.
- **Goal:** Record a task quickly, locate it later and mark it complete.
- **Pain points:** Repeated entry, slow search, unclear completion state, accidental deletion.
- **Scenario:** Create a task, search for it, complete it and recover an accidental deletion.
- **Acceptance:** Task persists, search finds it, completion is clear and undo restores it. Covers PR-01–PR-03.

## P-02 — Deadline-oriented planner

- **Context:** Tracks tasks with due dates and optional reminders, sometimes while the phone is locked or the app is backgrounded.
- **Goal:** Know what is due and receive a useful reminder.
- **Pain points:** Confusing date/reminder controls, delayed or obsolete notifications, sensitive titles visible publicly.
- **Scenario:** Set a due date and future reminder, edit or cancel it, then open the intended task from a valid notification.
- **Acceptance:** Distinct due date and reminder fields, appropriate best-effort behavior and private public notification content. Covers PR-03–PR-05.

## P-03 — Offline and privacy-aware user

- **Context:** Uses Android with intermittent connectivity or prefers to keep personal lists on the device.
- **Goal:** Use essential task flows offline and understand backup and privacy behavior.
- **Pain points:** Unexpected network/account requirements, lost data and unclear notification exposure.
- **Scenario:** Edit tasks offline, restart the app and review the Settings privacy link.
- **Acceptance:** Core editing and retrieval remain usable; data persists and system backup scope is disclosed. Covers PR-06, PR-07 and PR-09.

## P-04 — Accessibility-focused user

- **Context:** Uses TalkBack, large text or a keyboard independently or in combination.
- **Goal:** Navigate, edit, complete and delete tasks without relying on a swipe-only workflow.
- **Pain points:** Unlabelled controls, clipped fields and inaccessible save or delete actions.
- **Scenario:** Walk the list, editor and Settings with accessibility settings enabled.
- **Acceptance:** Meaningful labels/states, discoverable core actions and reachable controls. Covers PR-08.

Validate archetypes with consenting users using the [PRD](PRD.md) scenarios and [design specification](../architecture-engineering/DESIGN.md). Record feedback and changes to assumptions before altering product scope.
