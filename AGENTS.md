# Agent Instructions

This project is an Android base source. The current priority is building a clean, reusable foundation, not completing product-specific business logic.

## Required Reading

Before making architecture, Gradle, module, or dependency changes, read these files:

- `docs/plan/android-base-source.md`
- `docs/plan/module-structure.md`
- `docs/plan/build-environments.md`
- `.codex/rules/android.md`
- `.codex/rules/architecture.md`
- `.codex/rules/build.md`
- `.codex/rules/git.md`

Use the workflows in `.codex/skills/` when creating modules, adding dependencies, or adding Hilt bindings.

## Core Rules

- Keep `domain` pure Kotlin and free of Android framework dependencies.
- Preserve one-way dependency direction and avoid shortcuts that make feature/data/domain tightly coupled.
- Use Jetpack Compose for new UI. Do not add XML layouts for new screens.
- Add dependencies through `gradle/libs.versions.toml`.
- Prefer convention plugins over duplicated Gradle configuration.
- Use KSP instead of KAPT.
- Do not add product-specific business logic unless explicitly requested.
- Keep placeholders minimal, generic, and easy to replace.
- Verify build-impacting changes with `./gradlew assembleDebug`.

## Project Intent

The base source should support MVVM, Clean Architecture, multi-module Gradle, Hilt, Compose, Room, DataStore, networking, logging, and scalable feature modules. Detailed API contracts, real screens, release signing, and product workflows are intentionally deferred until the app domain is defined.
