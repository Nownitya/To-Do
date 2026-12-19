# Sprint and Phase Rules — ToDo

> **Document Version:** 1.0.0  
> **Status:** Active  
> **Repository:** `ToDo` (package `com.nowni.to_do`)  
> **Project Prefix:** `TODO`

---

## 1. Planning Hierarchy

| Level | Name | ID Format | Description |
|-------|------|-----------|-------------|
| **Sprint** | Milestone owner | `Sprint NN` | Owns a milestone outcome and its delivery status. Numbered sequentially (01, 02, …). |
| **Phase** | Independently closeable slice | `TODO-NNPP` | `NN` = sprint number (two digits), `PP` = phase within sprint (two digits, starts at `01` each sprint). Example: `TODO-0101` = Sprint 01, Phase 01. |
| **Story** | Atomic implementation unit | `TODO-NNPP-NN` | **Phase-scoped**: `NN` = story sequence within the phase (two digits, starts at `01`). Example: `TODO-0101-01` = Sprint 01, Phase 01, Story 01. Legacy global IDs (`TODO-0001`–`TODO-0022`) are **aliases** mapped in the story ledger (see §5). |
| **Task/Checklist** | Supporting work | Checklist items under a story | Steps verified together; no separate ID unless they can pass, be blocked, or require evidence independently. |

**Phase numbering** restarts at `01` for each sprint. Story numbering restarts at `01` for each phase. If a sprint would exceed `99` phases, split scope into a follow-on sprint.

**Branch/PR naming:** `codex/TODO-NNPP-<slug>` (e.g., `codex/TODO-0101-baseline`). PR title: `TODO-NNPP — <Phase Name>`.

Maintain the public [roadmap](../product-scope/ROADMAP.md) and [task ledger](TASKS.md) using these IDs. Keep execution details and sensitive evidence in the private living report. See [Branching and Release Workflow](BRANCHING.md).

---

## 2. Sprint Lifecycle

### 2.1 Sequence by Evidence
- Start next phase only when prior phase's **exit condition** passes.
- Independent preparation may run early, but unresolved gates stay visible.
- Record deferred work, owner, and affected exit gate.
- A calendar date does **not** close a sprint or phase.

### 2.2 Definition of Done (DoD) — Non-Negotiable
A phase closes only when **100%** of its exit condition passes.  
A sprint closes only when **all** its phases meet their DoD.

**Mandatory verification gates per phase:**
| Gate | Command | Required |
|------|---------|----------|
| Unit tests | `./gradlew testDebugUnitTest` | ✅ |
| Debug build | `./gradlew assembleDebug` | ✅ |
| Release build | `./gradlew assembleRelease` | ✅ |
| Lint (debug) | `./gradlew lintDebug` | ✅ (0 errors) |
| Lint (release) | `./gradlew lintRelease` | ✅ (0 errors) |
| Device verification | Physical/emulator test per phase exit | ✅ |

*Additional gates may be defined per phase (e.g., TalkBack, permission flows, reminder delivery).*

---

## 3. Sprint Reports

**One living report per sprint** at `private-docs/audits/sprint-NN-report.md`.

### Report Structure
1. **Header** — Sprint name, status, current phase, references
2. **Phase Progress Table** — Phase, stories, status, observable exit
3. **Evidence Carried Forward** — Surface, last verified result, outstanding
4. **Per-Phase Sections** (chronological):
   - Phase exit condition
   - Story outcomes with acceptance criteria mapping
   - Build checks (commands, outputs, SHA-256)
   - Device checks (device, API, date, application ID)
   - Open checks with owner and evidence needed
   - **Exit declaration** — "Phase closed" or "Deferred to Sprint NN"
5. **Closeout** — Candidate commit, story results summary, deferred work, sprint DoD verdict

**Update cadence:** Start as progress report; finalize at closeout. Keep the canonical link in the sprint tracker (this document).

---

## 4. Closeout Checklist (Per Phase)

- [ ] Exit condition and each story's acceptance criteria recorded in the living report
- [ ] Required checks run; candidate, results, evidence recorded
- [ ] Unresolved checks documented with owner + evidence needed to resume
- [ ] Approved scope changes or deferrals documented
- [ ] Project review gates applied (see §2.2)
- [ ] Phase marked **Closed** in sprint tracker table
- [ ] Graphify knowledge graph synced (if code structure changed significantly)

**Sprint closeout** additionally requires:
- [ ] All phases closed
- [ ] Sprint DoD met
- [ ] Owner authorization for publication recorded (if Play release involved)

---

## 5. IDs and Ownership

| Project | Prefix | Sprint Example | Phase Example | Story Example |
|---------|--------|----------------|---------------|---------------|
| ToDo | `TODO` | Sprint 01 | `TODO-0101` | `TODO-0101-01` |

- **Phase IDs**: `TODO-NNPP` (e.g., `TODO-0101`, `TODO-0201`)
- **Story IDs**: `TODO-NNPP-NN` — **phase-scoped**, two-digit sequence within phase (e.g., `TODO-0101-01`, `TODO-0101-02`, `TODO-0201-01`)
- **Legacy global story IDs** (`TODO-0001`–`TODO-0022`) are **preserved as aliases** for traceability. Mapping is maintained in the Story Ledger (below).
- **Supporting work** that can independently pass/fail/block gets its own task ID; otherwise use checklists.

### Story Ledger (Legacy → Phase-Scoped Mapping)

| Legacy ID | Phase-Scoped ID | Phase | Title |
|-----------|-----------------|-------|-------|
| `TODO-0001` | `TODO-0101-01` | `TODO-0101` | Source, release, and devices |
| `TODO-0002` | `TODO-0101-02` | `TODO-0101` | Build and test verification |
| `TODO-0003` | `TODO-0102-01` | `TODO-0102` | Private reminder notifications |
| `TODO-0004` | `TODO-0102-02` | `TODO-0102` | Draft restoration from saved state |
| `TODO-0005` | `TODO-0103-01` | `TODO-0103` | Semantic labels & headings |
| `TODO-0006` | `TODO-0103-02` | `TODO-0103` | Large font + keyboard walkthrough |
| `TODO-0007` | `TODO-0104-01` | `TODO-0104` | Testable scheduling boundary |
| `TODO-0008` | `TODO-0104-02` | `TODO-0104` | Save/reschedule/cancel/retry behavior |
| `TODO-0009` | `TODO-0104-03` | `TODO-0104` | Delivery & navigation verification |
| `TODO-0010` | `TODO-0201-01` | `TODO-0201` | Regression test coverage |
| `TODO-0011` | `TODO-0201-02` | `TODO-0201` | GitHub Actions CI workflow |
| `TODO-0012` | `TODO-0202-01` | `TODO-0202` | Backup & restore review |
| `TODO-0013` | `TODO-0202-02` | `TODO-0202` | 16 KB device / dependency check |
| `TODO-0014` | `TODO-0202-03` | `TODO-0202` | Signed AAB generation |
| `TODO-0015` | `TODO-0203-01` | `TODO-0203` | Play Internal Testing upload |
| `TODO-0016` | `TODO-0203-02` | `TODO-0203` | Production access decision |
| `TODO-0017` | `TODO-0301-01` | `TODO-0301` | Play Console listing verification |
| `TODO-0018` | `TODO-0301-02` | `TODO-0301` | Production submission & rollout |
| `TODO-0019` | `TODO-0401-01` | `TODO-0401` | Room schema export & migration |
| `TODO-0020` | `TODO-0401-02` | `TODO-0401` | README & release docs refresh |
| `TODO-0021` | `TODO-0401-03` | `TODO-0401` | Large-screen measurement & fixes |
| `TODO-0022` | (conditional) | — | Ad monetization reassessment |

> **Rule**: Always use the **phase-scoped ID** (`TODO-NNPP-NN`) in branches, PRs, commit messages, and verification records. Legacy IDs appear only in the ledger and historical references.

---

## 6. Verification Evidence Standards

Distinguish and label evidence in reports:

| Type | Label | Example |
|------|-------|---------|
| **Simulation** | `sim` | Unit test output, WorkManager test harness |
| **Build** | `build` | `assembleDebug`, `assembleRelease`, lint HTML |
| **Device** | `device` | ADB logs, screenshots, TalkBack recordings, physical device notes |
| **Play** | `play` | Play Console screenshots, bundle SHA-256, tester feedback |

Record **device, API level, application ID, date (IST), and build variant** for every device check.

For the Layer 15 sprint/release review, record the candidate revision, expected and observed outcomes, evidence, finding, owner and re-review status. Review product, interaction, architecture, QA and release governance perspectives at planning, before/after task execution and integrated phase closeout. If council review is used, record each seat's GREEN/HOLD decision and rationale; missing required evidence or a HOLD keeps the gate open.

The public [implementation status](../execution/IMPLEMENTATION-STATUS.md), [sprint closeout summary](../reports/SPRINT-CLOSEOUT-REPORT.md) and [milestone verification](../reports/MILESTONE-VERIFICATION.md) should reflect recorded outcomes without disclosing private evidence. A locally verified build does not establish publication. Record release decision, candidate, included phases, rollback target and post-publication evidence with owner approval.

---

## 7. Deferral Protocol

If a story cannot meet its acceptance criteria in the current sprint:

1. Document in the living report under "Deferred to Sprint NN"
2. Assign owner and the evidence needed to resume
3. Update the sprint tracker's "Outstanding" column
4. Do **not** silently roll over — the next sprint's plan must explicitly include it

---

## 8. Graphify & Documentation Sync

After completing sprint stories:
- Run `graphify` (or `/graphify`) to update AST knowledge graph
- Update `private-docs/audits/` and `README.md` as needed
- Mark sync complete in closeout checklist

---

## 9. Reference: Sprint Tracker (Current)

Report links are available in local checkouts containing the Git-ignored `private-docs/` directory.

| Sprint | Phase IDs | Status | Report |
|--------|-----------|--------|--------|
| 01 · Protect task data and make reminders reliable | `TODO-0101`–`TODO-0104` | **Closed** | [sprint-01-report.md](../../private-docs/audits/sprint-01-report.md) |
| 02 · Produce and verify a signed Play candidate | `TODO-0201`–`TODO-0203` | In progress · `TODO-0201` and `TODO-0202` closed | [Sprint 02 report](../../private-docs/audits/sprint-02-report.md) |
| 03 · Publish To-Do on Google Play | `TODO-0301` | Planned | Opens at sprint start |
| 04 · Maintain the released app | `TODO-0401` | Planned | Opens at sprint start |

---

## 10. Quick Reference: Phase Exit Conditions (Sprint 01 — Closed)

| Phase | Exit Condition | Stories | Verified |
|-------|----------------|---------|----------|
| `TODO-0101` | Working tree, test baseline, active Play versions reproducible | `TODO-0001`–`TODO-0002` | ✅ |
| `TODO-0102` | Lock-screen redaction + draft recreation pass tests | `TODO-0003`–`TODO-0004` | ✅ (OnePlus 6T, API 30) |
| `TODO-0103` | Core controls reachable with TalkBack, large text, keyboard | `TODO-0005`–`TODO-0006` | ✅ (OnePlus 6T, API 30) |
| `TODO-0104` | Scheduling boundary, retry logic, delivery/navigation verified | `TODO-0007`–`TODO-0009` | ✅ (OnePlus 6T, API 30) |

---

*End of Sprint and Phase Rules — ToDo*
