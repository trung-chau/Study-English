# Module Structure Plan

## Target Structure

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

## Responsibilities

- `app`: application startup, Hilt app entry point, root navigation, and top-level runtime wiring.
- `build-logic`: Gradle convention plugins for shared module configuration.
- `core:common`: extensions, coroutine dispatchers, error handling, and constants.
- `core:datastore`: local preferences with Jetpack DataStore.
- `core:network`: Retrofit or Ktor configuration, interceptors, and token management.
- `core:logging`: debug and release logging management.
- `core:ui`: design system, theme, colors, typography, base UI utilities, and shared Compose modifiers.
- `data:local`: Room database setup, entities, and DAOs.
- `data:remote`: API services and DTOs.
- `data:repository`: repository implementations and Hilt bindings for data implementations.
- `domain:model`: pure business models.
- `domain:repository`: repository interfaces.
- `domain:usecase`: single-purpose business use cases.
- `feature:*`: presentation modules containing Compose UI and ViewModels.

## Dependency Rules

- `domain` must not depend on Android modules, data modules, feature modules, or `app`.
- `data:*` may depend on `domain` and relevant `core:*` modules.
- `feature:*` may depend on `domain` and `core:ui`.
- `feature:*` must not depend directly on `data:local`, `data:remote`, or implementation repositories.
- `app` may depend on feature modules and runtime implementation modules needed for DI aggregation.
