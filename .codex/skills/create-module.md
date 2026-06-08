# Create Module Workflow

Use this workflow when creating a new module.

1. Add the module to `settings.gradle.kts`.
2. Create the module directory and `build.gradle.kts`.
3. Apply the closest convention plugin instead of duplicating Gradle config.
4. Set a namespace for Android modules.
5. Add only the dependencies required by the module responsibility.
6. Keep package names under `com.okuloj.baseandroid`.
7. Add minimal placeholder code only if needed for build verification.
8. Run `./gradlew projects`.
9. Run `./gradlew assembleDebug`.

## Module Defaults

- Feature module: depends on `:core:ui` and `:domain` only when needed.
- Data repository module: depends on `:domain`, `:data:local`, `:data:remote`, and relevant `core` modules.
- Domain module: pure Kotlin/JVM only.
- Core module: no business-specific code.
