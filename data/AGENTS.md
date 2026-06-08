# Data Agent Rules

Data modules implement persistence, networking, and repository implementations.

- Repository implementations belong in `data:repository`.
- Repository interfaces must stay in `domain`.
- Hilt bindings for data implementations should live near the implementation, usually under `data:repository`.
- DTOs and API service definitions belong in `data:remote`.
- Room entities, DAOs, and database setup belong in `data:local`.
- Data modules may depend on `domain` and relevant `core` modules.
- Data modules must not depend on `feature` or `app`.
- Do not add product-specific API contracts until explicitly requested.
- Keep placeholder entities and services minimal and replaceable.
