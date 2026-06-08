# Build Environments Plan

Use Gradle build types together with Secrets Gradle Plugin for API keys and base URLs.

## Debug

- Developer build.
- `minifyEnabled = false`.
- Enable debug logging through `core:logging`.
- Use sandbox or development API endpoints.

## Staging

- QA and tester build.
- Enable R8 / ProGuard with `minifyEnabled = true`.
- Use staging API endpoints.
- Prefer `applicationIdSuffix = ".staging"` so staging and production can be installed side by side.

## Release

- Production build for Google Play.
- Enable full optimization.
- Disable debug logging.
- Use production API endpoints.
- Configure production signing certificates only when keystore details are available.

## Secrets

Do not commit real secrets. Keep API keys, base URLs, and signing data outside source control.
