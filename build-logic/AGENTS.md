# Build Logic Agent Rules

Build logic owns Gradle convention plugins and shared build configuration.

- Prefer convention plugins over duplicated module Gradle configuration.
- Keep plugin names clear and scoped to project needs.
- Put reusable Android library configuration in Android convention plugins.
- Put reusable Compose setup in Compose convention plugins.
- Put JVM-only setup in Kotlin/JVM convention plugins.
- Do not hardcode dependency versions in module build files when `gradle/libs.versions.toml` can be used.
- Keep convention plugins small and composable.
- Verify build logic changes with `./gradlew projects` and `./gradlew assembleDebug`.
