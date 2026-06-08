# Add Hilt Binding Workflow

Use this workflow when adding a Hilt binding.

1. Put the interface in `domain` when it represents business or repository contracts.
2. Put the implementation in the appropriate data or core module.
3. Put the Hilt module close to the implementation module when possible.
4. Use `@Binds` for interface-to-implementation bindings.
5. Use `@Provides` only when object construction cannot be handled by constructor injection.
6. Add `alias(libs.plugins.hilt)` and `alias(libs.plugins.ksp)` to the module if needed.
7. Add `implementation(libs.hilt.android)` and `ksp(libs.hilt.compiler)`.
8. Run `./gradlew assembleDebug` to confirm Hilt aggregation.
