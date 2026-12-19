# Security Architecture

## Assets and boundaries

Task content, reminder timing and theme preferences are stored locally using Room and DataStore. There is no app backend. The source manifest declares `POST_NOTIFICATIONS`. The retained merged release manifest additionally includes `WAKE_LOCK`, `ACCESS_NETWORK_STATE`, `RECEIVE_BOOT_COMPLETED`, `FOREGROUND_SERVICE` and the app's dynamic-receiver permission from dependencies; no `INTERNET` permission is shown. Inspect the merged/packaged manifest for each candidate rather than relying solely on the source manifest. The exported launcher accepts task-ID input and Settings opens the hosted privacy page using the system URI handler. Treat the launcher input as untrusted and constrain its effect to intended navigation.

| Area | Current control | Verification / follow-up |
|---|---|---|
| Notifications | `VISIBILITY_PRIVATE`, generic public notification, immutable pending intent | Lock-screen redaction and notification target tests |
| Permission | Request on app composition and worker permission check on API 33+ | Denial and retry behavior, usable task editing |
| Storage | Android app-private Room database and DataStore | Preserve existing data and review schema migrations |
| Backup | Legacy full backup and API 31+ cloud/device-transfer rules include database domain `.` and file domain `datastore` | Verify concrete restored contents; ensure policy/declarations match; Play upgrade retention open |
| Release | R8/resource shrinking, external owner-managed signing | Inspect candidate, verify signature/hash and dependency changes |

App-layer encryption beyond Android's platform storage protections is not implemented. Backup behavior depends on OS/user settings; validate claims on representative devices. No credentials or signing files belong in source, CI logs or public documents. Retain sensitive release evidence under ignored `private-docs/`.

## Dependency hygiene and incidents

Track dependencies in the version catalog; review applicable advisories before releases or dependency changes and record dispositions. Keep CI permissions minimal. Report vulnerabilities through the [public security policy](../foundation/SECURITY.md), assess impact and verify remediation before coordinated distribution.
