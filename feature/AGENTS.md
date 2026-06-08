# Feature Agent Rules

Feature modules own presentation code.

- Use Jetpack Compose for UI.
- Put route composables, screen composables, UI state, and ViewModels in feature modules.
- Feature modules may depend on `domain` and `core:ui`.
- Feature modules must not depend directly on `data:local`, `data:remote`, or `data:repository`.
- Consume use cases or repository contracts from `domain`.
- ViewModels should expose immutable `StateFlow` UI state.
- UI should consume state and emit user events.
- Keep screens generic in this base source unless product behavior is explicitly requested.
- Expose clear route entry points for app-level navigation.
