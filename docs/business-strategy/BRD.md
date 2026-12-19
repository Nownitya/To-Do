# Business Requirements Document

## Objectives and stakeholders

To-Do is an Android learning and productivity project that helps individuals organize daily tasks and reminders with locally stored data. The maintainer owns product decisions, compatibility, release approvals and ongoing support. Users need a reliable, approachable task workflow and clear privacy behavior.

## Business requirements

| ID | Requirement | Success measure |
|---|---|---|
| BR-01 | Retain task information across normal app restarts and supported upgrades | Persistence and migration regression evidence |
| BR-02 | Provide useful reminders without exposing task titles in public lock-screen content | Reminder and redaction verification |
| BR-03 | Make core task flows accessible and usable on supported Android devices | Recorded TalkBack, font, keyboard and device checks |
| BR-04 | Distribute a reproducible, approved release | Signed candidate, release gates and distribution verification |
| BR-05 | Maintain a manageable codebase and transparent documentation | Phase acceptance and regression results |

## Constraints and economics

The project currently has one Android app, local persistence and no backend service. Paid services, revenue targets, market sizing, unit economics and adoption KPIs have no approved baseline. Advertising is conditional backlog and requires a separate product, privacy and release review. Adoption and engagement measures may be proposed if the maintainer decides to collect them and approves the privacy implications.

## Acceptance

[PRD.md](../product-scope/PRD.md) translates these objectives into functional requirements. [MRD.md](MRD.md) records market hypotheses and [ROADMAP.md](../product-scope/ROADMAP.md) defines delivery gates. Release decisions belong to the project owner.
