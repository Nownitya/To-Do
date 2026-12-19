# Security Architecture

## Assets and boundaries

Task content, reminder timing and theme preferences are stored locally using Room and DataStore. The Android app has no service backend or network permission in the current manifest. Its exported launcher accepts task-ID input and Settings opens the hosted privacy page using the system URI handler. Treat the launcher input as untrusted and constrain its effect to intended navigation.

| Area | Current control | Verification / follow-up |
|---|---|---|
| Notifications | `VISIBILITY_PRIVATE`, generic public notification, immutable pending intent | Lock-screen redaction and notification target tests |
| Permission | Runtime `POST_NOTIFICATIONS` check on API 33+ | Denial and retry behavior, usable task editing |
| Storage | Android app-private Room database and DataStore | Preserve existing data and review schema migrations |
| Backup | Rules include database and DataStore directories for system backup and device transfer | Ensure policy/declarations match; Play upgrade retention open |
| Release | R8/resource shrinking, external owner-managed signing | Inspect candidate, verify signature/hash and dependency changes |

App-layer encryption beyond Android's platform storage protections is not implemented. Backup behavior depends on OS/user settings; validate claims on representative devices. No credentials or signing files belong in source, CI logs or public documents. Retain sensitive release evidence under ignored `private-docs/`.

## Dependency hygiene and incidents

Track dependencies in the version catalog; review applicable advisories before releases or dependency changes and record dispositions. Keep CI permissions minimal. Report vulnerabilities through the [public security policy](../foundation/SECURITY.md), assess impact and verify remediation before coordinated distribution.
