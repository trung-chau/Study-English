# Android Base Source Plan

## Goal

Build a modern Android base source targeting Android 17 / SDK 37. The codebase should be scalable, maintainable, and testable, with strict Separation of Concerns through MVVM, Clean Architecture, and a multi-module structure.

This repository is a foundation project. Avoid adding business-specific features until the product domain is defined.

## Architecture

Use MVVM + Clean Architecture.

The intended dependency direction is:

```text
feature -> domain
data -> domain
app -> feature
app -> data implementations for DI/runtime wiring
```

In practice, the `app` module may depend on implementation modules for application startup, DI aggregation, and root navigation, but business logic must remain outside `app`.

The `domain` layer is the center of the architecture and must stay independent from Android framework APIs and other application layers.

## Core Tech Stack

- UI: Jetpack Compose only.
- Architecture: MVVM + Clean Architecture.
- Async: Kotlin Coroutines.
- Reactive streams: Flow and StateFlow.
- Dependency injection: Dagger Hilt.
- Annotation processing: KSP.
- Network: Retrofit or Ktor Client with OkHttp Logging Interceptor where appropriate.
- Local database: Room with KSP and coroutine / Flow support.
- Local storage: Jetpack DataStore, Preferences or Proto.
- Image loading: Coil optimized for Compose.
- Navigation: type-safe Navigation Compose using Kotlin Serialization for screen arguments.

## Deferred Details

These should remain placeholders until explicitly requested:

- Real API endpoints and DTO contracts.
- Real DAO/entity model beyond generic base placeholders.
- Product-specific repositories and use cases.
- Release signing certificate configuration.
- Real screen UX and product workflows.
- Secrets values and production environment credentials.
