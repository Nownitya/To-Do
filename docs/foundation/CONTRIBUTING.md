# Contributing to To-Do

## Getting started

Use Android Studio, JDK 21 and Android SDK 37. Follow the [build guide](../operations/BUILD-GUIDE.md) to sync, build and run the app on an API 26+ device. Read [AGENTS.md](../../AGENTS.md) and the [repository rules](../governance/RULES.md) before changing code.

## Workflow

1. Select a story in [TASKS.md](../governance/TASKS.md) or agree on a new scope with the maintainer.
2. Create a focused branch from the agreed baseline. Sprint work uses `codex/TODO-NNPP-<slug>`.
3. Make the smallest complete change, with targeted regression coverage as appropriate. Update affected documentation and exported schemas when relevant.
4. Run the relevant checks in the [test strategy](../testing/TEST-STRATEGY.md). Phase closeout requires every applicable gate in the [sprint rules](../governance/SPRINT-AND-PHASE-RULES.md).
5. Open a PR with the phase or story ID, summary, acceptance outcome, linked issue, commands/results and screenshots for UI changes. Explain outstanding verification and obtain maintainer review.

Use descriptive commits and keep generated files, signing material and `private-docs/` out of Git. Release publication requires the owner's explicit approval. See [BRANCHING.md](../governance/BRANCHING.md).
