# Repository Rules

## Architecture and coding

- Keep business logic and repository contracts in `domain/`, persistence and background implementations in `data/`, and Compose/state handling in `presentation/`. Share cross-cutting services through `core/` and Hilt.
- Use four spaces, descriptive Kotlin names, PascalCase classes/composables, lowerCamelCase functions/properties and existing Android Studio formatting. Build dependencies belong in `gradle/libs.versions.toml`; use KSP for Room/Hilt.
- Prefer lifecycle-aware collection and immutable UI state. Preserve task identity and existing behavior across recreation, deletion/undo and scheduling retries. Avoid destructive database migrations; version schema changes and verify retained data.
- Keep reminder work identified by task ID and validate current stored state before posting. Do not promise exact timing from WorkManager.

## Security and privacy

- Treat incoming task IDs as untrusted; keep task title out of public lock-screen content. Respect notification permission denial and preserve local task editing.
- Keep task contents, signing material, credentials, Play account information, generated outputs, and private reports out of commits and public logs. Use only the storage and permissions needed for the feature.
- Review dependency and backup implications of changes. See [security architecture](../security/SECURITY.md).

## Workflow and verification

Use [Sprint and Phase Rules](SPRINT-AND-PHASE-RULES.md) and [BRANCHING.md](../../BRANCHING.md). Test observed behavior with existing tools. Phase closeout requires all defined gates and actual evidence; document any gaps, owner and required retest. Never declare publication from local build success. Owner approval is required for release publication. Update impacted documents and the sprint report, and run Graphify for significant structure changes as prescribed by sprint rules.
