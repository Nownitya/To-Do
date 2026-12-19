# ADR 0003 — Private notifications and scoped backup

**Status:** Adopted (recorded retrospectively, December 19, 2026)

## Context

Task text is personal. Users should receive useful reminders without exposing the title in public lock-screen text, and Android-supported restore should have an explicit scope.

## Decision

Use private notification visibility and a generic public notification. Use immutable pending intents to route by task ID. Include the app database domain and DataStore directory in Android backup and device-transfer rules. Alternatives include disabling backup or using explicit app-managed export; either requires separate product and privacy review.

## Consequences

Platform/user lock-screen and backup settings affect observed behavior. Verify redaction on a PIN-secured device and retain data through supported upgrades. Align privacy policy and store declarations with shipping configuration.

## Evidence

`NotificationHelper`, `backup_rules.xml`, `data_extraction_rules.xml`; [security architecture](../docs/security/SECURITY.md).
