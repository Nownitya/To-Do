# Sprint NN · <Sprint Name>

> **Status:** In Progress | Complete | Blocked  
> **Current Phase:** `TODO-NNPP` — <Phase Name>  
> **References:** [Roadmap](../../docs/product-scope/ROADMAP.md) · [Task ledger](../../docs/governance/TASKS.md) · [This template](../../docs/governance/SPRINT-REPORT-TEMPLATE.md)

Add sprint-specific private evidence paths as applicable. This template's public links also resolve when copied into `private-docs/audits/`.

---

## Phase Progress

| Phase | Stories (Phase-Scoped) | Status | Observable Exit |
|-------|------------------------|--------|-----------------|
| `TODO-NN01` · <Name> | `TODO-NN01-01`–`TODO-NN01-NN` | Planned / In Progress / Complete | <One-sentence observable outcome> |
| `TODO-NN02` · <Name> | `TODO-NN02-01`–`TODO-NN02-NN` | Planned | <...> |

> **Note**: Legacy global IDs (`TODO-0001`–`TODO-0022`) are mapped in the [Story Ledger](../../docs/governance/SPRINT-AND-PHASE-RULES.md#story-ledger-legacy--phase-scoped-mapping).

---

## Evidence Carried Forward

| Surface | Last Verified Result | Outstanding |
|---------|----------------------|-------------|
| Local build and tests | <Command + pass/fail + counts> | <What remains> |
| Android emulator | <API, variant, test result> | <...> |
| Hosted CI | <Workflow name + run link or "not configured"> | <...> |
| Physical device | <Device, API, app ID, date, key results> | <...> |

## Candidate and Review Evidence

| Phase/gate | Candidate | Check and environment | Expected / observed result | Evidence | Finding, owner and re-review |
| --- | --- | --- | --- | --- | --- |
| `TODO-NNPP` | <commit / artifact> | <check, device or environment> | <expected / observed> | <report or link> | <owner and status> |

Record council decisions at planning, before and after task work and integrated phase closeout. Record each seat (product, interaction, architecture, QA and release governance), GREEN/HOLD decision and rationale against the candidate. Re-review changed candidates and record missing evidence.

---

## TODO-NN01 · <Phase Name>

**Phase Exit** · <Observable condition that closes this phase>

### `TODO-NNPP-NN` · <Story Title>  (Legacy: `TODO-NNNN`)

- **Work** · <What was implemented>
- **Acceptance** · <Criteria from plan>
- **Evidence** · <sim/build/device/play> — <command/output/device/log>

---

### Build Checks

- `./gradlew testDebugUnitTest` — <pass/fail, N tests>
- `./gradlew assembleDebug` — <pass/fail, APK path>
- `./gradlew assembleRelease` — <pass/fail, APK path, SHA-256>
- `./gradlew bundleRelease` — <pass/fail, AAB path, SHA-256, when applicable>
- `./gradlew lintDebug` — <pass/fail, errors/warnings>
- `./gradlew lintRelease` — <pass/fail, errors/warnings>

### Device Checks

- **<Device> (API <NN>) — <Date IST>** — <App ID> — <Variant>
  - <Test description> — <Result>
  - <Screenshots/logs path>

### Open Checks

| Check | Owner | Evidence Needed |
|-------|-------|-----------------|
| <Description> | <Name> | <Specific artifact or observation> |

### Exit Declaration

> **Phase `TODO-NN01` is Closed** — all stories meet acceptance, gates pass, evidence recorded.  
> *or*  
> **Phase `TODO-NN01` Deferred to Sprint N(N+1)** — <reason>, owner <name>, needs <evidence>.

---

## Closeout (Sprint Level)

**Sprint DoD** · All phases closed, gates pass, owner authorization for publication (if applicable).

**Candidate Commit** · `<git sha>`  
**Release AAB SHA-256** · `<hash>` (version code `<N>`, signed/unsigned)  
**QA APK SHA-256** · `<hash>` (suffix `<.qa>`, version code `<N>`)

**Deferred to Sprint N(N+1)**:
- `TODO-NNPP-NN` — <reason>, owner <name>

**Sprint NN is Closed / Remains Open.**

## Release Record (when applicable)

| Version/tag | Verified commit | Included phases | Build and verification | Owner decision | Rollback target | Published smoke results |
| --- | --- | --- | --- | --- | --- | --- |
| <version> | <commit> | <phase IDs> | <evidence> | <pending/approved> | <candidate or recovery plan> | <result or pending> |

Record publication separately from sprint closeout. Retain account-specific links, signing information and confidential evidence in the ignored living report.

---

*Template version 1.1.0 — copy to `private-docs/audits/sprint-NN-report.md` at sprint start*
