# Add Dependency Workflow

Use this workflow when adding a dependency.

1. Check whether the dependency already exists in `gradle/libs.versions.toml`.
2. Add or update the version in `[versions]`.
3. Add the library alias in `[libraries]` or plugin alias in `[plugins]`.
4. Use the alias from the module `build.gradle.kts`.
5. Prefer `implementation` unless the dependency type must be exposed to consumers.
6. For processors, use `ksp`.
7. Run `./gradlew assembleDebug`.

Do not hardcode versions directly inside module build files.
