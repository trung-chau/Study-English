# Project Agent Instructions

## Project Goal

Build a modern Android base source targeting Android 17 / SDK 37. The codebase should be scalable, maintainable, and testable, with strict Separation of Concerns through MVVM, Clean Architecture, and a multi-module structure.

## Architecture

Use MVVM + Clean Architecture with one-way dependencies:

```text
app -> feature -> data -> domain
```

The `domain` layer is the center of the architecture and must stay independent from Android framework APIs and other application layers.

## Target Module Structure

```text
project-root/
├── app/
├── build-logic/
│   └── convention/
├── core/
│   ├── common/
│   ├── datastore/
│   ├── network/
│   ├── logging/
│   └── ui/
├── data/
│   ├── local/
│   ├── remote/
│   └── repository/
├── domain/
│   ├── model/
│   ├── repository/
│   └── usecase/
├── feature/
│   ├── auth/
│   └── home/
└── gradle/
    └── libs.versions.toml
```

### Module Responsibilities

- `app`: application startup, Hilt setup, and root navigation.
- `build-logic`: Gradle convention plugins for shared module configuration.
- `core:common`: extensions, coroutine dispatchers, error handling, and constants.
- `core:datastore`: local preferences with Jetpack DataStore.
- `core:network`: Retrofit or Ktor configuration, interceptors, and token management.
- `core:logging`: debug and release logging management.
- `core:ui`: design system, theme, colors, typography, base UI utilities, and shared Compose modifiers.
- `data:local`: Room database setup and DAOs.
- `data:remote`: API services and DTOs.
- `data:repository`: repository implementations for interfaces defined in `domain`.
- `domain:model`: pure business models.
- `domain:repository`: repository interfaces.
- `domain:usecase`: single-purpose business use cases.
- `feature:*`: presentation modules containing Compose UI and ViewModels.

## Build Environments

Use Gradle build types together with Secrets Gradle Plugin for API keys and base URLs.

### Debug

- Developer build.
- `minifyEnabled = false`.
- Enable full logging through `core:logging`.
- Use sandbox or development API endpoints.

### Staging

- QA and tester build.
- Enable R8 / ProGuard with `minifyEnabled = true`.
- Use staging API endpoints.
- Prefer `applicationIdSuffix = ".staging"` so staging and production can be installed side by side.

### Release

- Production build for Google Play.
- Enable full optimization.
- Disable logging.
- Use production API endpoints.
- Configure production signing certificates.

## Core Tech Stack

- UI: Jetpack Compose only. Do not add XML layouts for new screens.
- Architecture: MVVM + Clean Architecture.
- Async: Kotlin Coroutines.
- Reactive streams: Flow and StateFlow. Avoid LiveData for new code.
- Dependency injection: Dagger Hilt.
- Annotation processing: KSP instead of KAPT.
- Network: Retrofit or Ktor Client with OkHttp Logging Interceptor where appropriate.
- Local database: Room with KSP and coroutine / Flow support.
- Local storage: Jetpack DataStore, either Preferences or Proto.
- Image loading: Coil optimized for Compose.
- Navigation: type-safe Navigation Compose using Kotlin Serialization for screen arguments instead of string route parameters.

## Build Practices

- Keep dependency and plugin versions centralized in `gradle/libs.versions.toml`.
- Use Gradle convention plugins in `build-logic` to avoid repeated configuration across modules.
- Prefer reusable module plugins such as Android application, Android library, Compose, Hilt, KSP, feature, data, and domain conventions.
- Use KSP for Room, Hilt, and other supported processors to improve build performance.

## Implementation Guidelines

- Keep `domain` pure Kotlin and free of Android framework dependencies.
- Keep business logic in use cases, not in ViewModels or UI composables.
- ViewModels expose immutable UI state with `StateFlow`.
- UI modules should consume state and emit user events; avoid direct data-layer access from UI.
- Repository interfaces belong in `domain`; implementations belong in `data`.
- Shared UI primitives, theme tokens, and Compose utilities belong in `core:ui`.
- Shared infrastructure such as networking, storage, logging, dispatchers, and error mapping belongs under `core`.
- New dependencies should be added through the version catalog.
- Prefer small, focused modules with clear ownership and dependency direction.
