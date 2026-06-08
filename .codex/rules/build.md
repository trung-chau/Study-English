# Build Rules

- Keep dependency and plugin versions centralized in `gradle/libs.versions.toml`.
- Prefer convention plugins in `build-logic/convention` over duplicated Gradle configuration.
- New Android library modules should use a convention plugin.
- New Compose modules should use a Compose convention plugin.
- New JVM-only modules should use a Kotlin/JVM convention plugin.
- Do not hardcode dependency versions in module build files unless there is a strong reason.
- Do not commit generated build output.
- Keep `.gitignore` patterns broad enough to ignore build output from nested modules.
