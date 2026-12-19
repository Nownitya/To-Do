# Task Ledger

Use phase-scoped story IDs from the [sprint rules](SPRINT-AND-PHASE-RULES.md). This ledger reflects recorded phase outcomes, not a new verification run. The maintainer assigns individual owners as work starts and retains detailed acceptance evidence privately.

| Story | Work | Acceptance / status |
|---|---|---|
| TODO-0101-01 | Source, release and devices | Baseline recorded; closed |
| TODO-0101-02 | Build/test verification | Reproducible checks captured; closed |
| TODO-0102-01 | Private notifications | Generic public content and task target verified; closed |
| TODO-0102-02 | Restore drafts | Recreation and task isolation verified; closed |
| TODO-0103-01 | Semantic labels/headings | Core TalkBack actions verified; closed |
| TODO-0103-02 | Large font and keyboard | Core controls reachable; closed |
| TODO-0104-01 | Scheduling boundary | Current task lookup and stale work handling; closed in report |
| TODO-0104-02 | Save/reschedule/cancel/retry | Phase checks recorded; closed in report; partial failure recovery requires continued verification |
| TODO-0104-03 | Reminder delivery/navigation | Earlier device checks recorded; closed |
| TODO-0201-01 | Regression coverage | Persistence, draft and worker tests; closed |
| TODO-0201-02 | Android CI | Hosted workflow passes; closed |
| TODO-0202-01 | Backup and restore | Scope and prior restore checks recorded; closed |
| TODO-0202-02 | 16 KB/dependency check | Prior compatibility checks recorded; closed |
| TODO-0202-03 | Signed AAB | Signed candidate and hash recorded; closed |
| TODO-0203-01 | Internal testing | Open — verify v3 Play install, delayed reminder and upgrade retention; coordinate TalkBack retest for candidate |
| TODO-0203-02 | Production access decision | Recorded complete |
| TODO-0301-01 | Listing verification | Planned — verify declarations, assets and selected candidate |
| TODO-0301-02 | Production submission | Planned — owner approval, review and public install |
| TODO-0401-01 | Schema export and migration | In progress — version-1 schema baseline generated; retained-data migration test required before a schema change |
| TODO-0401-02 | README/release docs | Layer 15 documentation prepared and audited; phase closeout and required verification pending |
| TODO-0401-03 | Large-screen measurement | Planned — profile and address demonstrated layout/performance issues |

Conditional advertising work has no new phase/story ID until approved. See [ROADMAP.md](../product-scope/ROADMAP.md) and [implementation status](../execution/IMPLEMENTATION-STATUS.md). Sprint tracker is maintained in governance; supporting checks belong to the relevant story instead of receiving duplicate IDs.
