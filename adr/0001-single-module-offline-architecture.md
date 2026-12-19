# ADR 0001 — Single-module offline-first architecture

**Status:** Adopted (recorded retrospectively, December 19, 2026)

## Context

The application manages a single task domain on Android, needs reactive offline persistence and should remain understandable for one maintainer.

## Decision

Keep a single `app` module with presentation, domain, data and core packages. Use Room through a repository interface, DataStore for theme preferences, Hilt for dependency binding, and Compose/Navigation 3 for UI. Alternatives for future evaluation include feature/implementation modules and a remote account-backed store.

## Consequences

The app has fewer deployment and synchronization dependencies. Package boundaries require review discipline because Gradle does not enforce layer isolation. Future schema changes require explicit migration verification. Remote sync or splitting modules needs a new decision and product justification.

## Evidence

Current source packages and Gradle catalog; [ARCHITECTURE.md](../ARCHITECTURE.md), [DATA-MODEL.md](../DATA-MODEL.md).
