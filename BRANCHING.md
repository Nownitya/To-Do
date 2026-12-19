# Branching and Release Workflow

## Branches and review

The existing repository uses `develop`, `master`, and feature branches. Create a focused branch from the agreed target baseline. Sprint phase branches follow `codex/TODO-NNPP-<slug>` and PR titles use `TODO-NNPP — <Phase Name>`. Keep the phase-scoped story IDs in task and verification records; retain legacy IDs for historical mapping only. Standalone documentation work may use descriptive commit subjects with applicable story ID.

Prefer focused PRs with actual check results, affected acceptance criteria and screenshots for visible changes. Resolve review findings and repeat checks against changed candidates. Follow [contribution guidance](CONTRIBUTING.md) and [sprint rules](docs/governance/SPRINT-AND-PHASE-RULES.md). CI currently targets pushes and PRs as configured in `.github/workflows/android.yml`; verify the intended target before merge.

## Version and release

Existing tags are `v0.6`, `v0.7` and `v0.8`. Choose future version names and monotonically increasing Android version codes with the owner. For prereleases, semantic suffixes such as `-alpha1`, `-beta1` and `-rc1` can distinguish candidates; do not imply existing tags follow that format.

Record the verified commit, included phase IDs, artifact identity and checks, owner decision, rollback target and post-publish smoke evidence. Obtain owner authorization before publication or release-tag changes. Tag the approved release commit, keep published tags fixed, and verify that the Play-delivered build corresponds to the candidate. Publication is tracked separately from phase closeout.
