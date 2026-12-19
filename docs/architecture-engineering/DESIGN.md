# Interaction and UI Design Specification

## Design goals

Use Material 3 and the existing Compose theme to make task capture, retrieval and completion easy. Support system/light/dark appearance, readable text, relevant status feedback and accessible alternatives to gestures. The current app has a single navigation back stack and a task list, editor and Settings.

## Screen and interaction requirements

| Screen | Current elements | Acceptance |
|---|---|---|
| Task list | Search, default ordering, task rows, completion checkbox, add and Settings actions | Search maintains relevant results; default incomplete-first/newest-ID order, empty/error states and add action are understandable |
| Task row | Title, description, priority, dates, completion and swipe deletion | Visible completion state, meaningful edit/delete alternatives and undo snackbar |
| Add/edit | Title (100 characters), description (500 characters), priority, due date, reminder switch and date/time controls | Validation prevents blank title; save/cancel behave predictably; drafts survive recreation |
| Settings | Theme picker, version and privacy link | Selection persists and headings/actions are announced |
| Notification | Generic public text, private title, task navigation | Public text omits task title; tapping reveals intended task when present in the home list |

Use the existing [screenshots](../../screenshots/) as visual references. Check text scaling, touch and keyboard reachability, content descriptions and headings with TalkBack. Large-screen/two-pane behavior and list performance are open measurement work under TODO-0401-03; treat changes as proposals until verified.

See [PRD.md](../product-scope/PRD.md) and [test strategy](../testing/TEST-STRATEGY.md) for acceptance.
