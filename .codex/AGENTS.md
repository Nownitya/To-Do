# Codex directory guidance

The repository-wide instructions remain in [AGENTS.md](../AGENTS.md). This file is scoped to work in `.codex/`; keep project-wide guidance in the root file and reference it instead of duplicating rules here.

Codex normally discovers instructions along the path from repository root to working directory. A repository `.codex/AGENTS.md` is a nested instruction file. The global instruction file is `~/.codex/AGENTS.md` (or the corresponding file under `CODEX_HOME`). Use the [official AGENTS.md guide](https://learn.chatgpt.com/docs/agent-configuration/agents-md) for discovery and configuration details.

Keep local Codex logs, session state and credentials out of Git.
