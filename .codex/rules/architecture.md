# Architecture Rules

- Keep `domain` pure Kotlin and Android-free.
- Repository interfaces belong in `domain`.
- Repository implementations belong in `data:repository`.
- Hilt bindings for data implementations belong in data modules when possible.
- Business logic belongs in use cases, not in ViewModels or composables.
- ViewModels expose immutable UI state with `StateFlow`.
- UI modules consume state and emit user events.
- Feature modules must not access local or remote data sources directly.
- Shared UI primitives and theme tokens belong in `core:ui`.
- Shared infrastructure such as logging, networking, datastore, dispatchers, and error mapping belongs under `core`.
