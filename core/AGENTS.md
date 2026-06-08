# Core Agent Rules

Core modules provide shared infrastructure and reusable UI foundations.

- Do not put product-specific business logic in `core`.
- `core:common` is for shared utilities, dispatchers, result types, constants, and error helpers.
- `core:datastore` is for DataStore setup and generic preference/proto storage helpers.
- `core:network` is for HTTP clients, Retrofit or Ktor setup, interceptors, and token infrastructure.
- `core:logging` is for debug/release logging abstractions and implementations.
- `core:ui` is for design system, theme, typography, colors, reusable Compose primitives, and UI helpers.
- Keep dependencies narrow. Shared modules should not become dumping grounds.
- Prefer interfaces for reusable infrastructure that may vary by environment.
