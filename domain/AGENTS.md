# Domain Agent Rules

This module is the pure business layer.

- Keep this module pure Kotlin/JVM.
- Do not import Android framework APIs.
- Do not depend on `app`, `feature`, `data`, or `core` Android modules.
- Put business models in `domain/model`.
- Put repository contracts in `domain/repository`.
- Put single-purpose business actions in `domain/usecase`.
- Use coroutines and Flow for async contracts when needed.
- Do not add DTOs, Room entities, Retrofit services, or implementation details here.
- Keep placeholders generic until the app domain is defined.
