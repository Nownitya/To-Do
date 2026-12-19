# Market Requirements Document

**Status:** Draft hypotheses for maintainer review. No user interviews, market sizing or competitive research have been recorded for this project.

## Market opportunity

To-Do addresses individual Android users who want to capture everyday tasks quickly, organize them and receive optional reminders. Core task management works without an account or backend. The project is also a practical Android development and release-learning exercise.

| Segment hypothesis | Need | Product response | Validation |
|---|---|---|---|
| Individuals with routine personal tasks | Low-effort capture and retrieval | Task list, priority and search with default ordering | Observe capture, find and complete tasks |
| Users managing deadlines | Clear due dates and optional reminders | Date controls and best-effort notifications | Observe deadline workflow and reminder behavior |
| Users preferring local storage | Useful offline experience and understandable privacy | Local database and redacted public notifications | Offline and lock-screen walkthrough |
| Users needing accessible controls | Readable, discoverable actions | Material 3, themes and accessibility semantics | TalkBack, font and keyboard walkthrough |

## Alternatives and positioning

Alternative product categories include general notes apps, calendar/reminder utilities and collaborative task managers. A proposed differentiator is simple single-user task management with local storage and optional reminders. Collaboration, cloud sync and exact-time alarm guarantees are outside current scope. Specific competitor comparisons, pricing, addressable-market estimates and adoption claims are unverified.

## Market requirements

| ID | Requirement | Success evidence |
|---|---|---|
| MR-01 | Minimize steps needed to record and retrieve tasks | Usability session completes capture and search |
| MR-02 | Support realistic deadline and status management | Users understand due dates, reminders and completion |
| MR-03 | Make privacy expectations clear | Users can identify where data is stored and what notifications reveal |
| MR-04 | Provide a maintainable Android distribution path | Signed candidate and Play-delivered release verification |

No acquisition targets, conversion funnel, revenue model or market size is approved. Validate the proposed segments through opt-in user feedback before prioritizing features or introducing analytics. Any collection of user data requires product and privacy review. See [BRD](BRD.md), [personas](../product-scope/PERSONAS.md) and [roadmap](../product-scope/ROADMAP.md).
