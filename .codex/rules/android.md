# Android Rules

- Target the latest confirmed Android SDK from official Android Developers documentation.
- Use Jetpack Compose for new UI.
- Do not add XML layouts for new screens.
- Prefer Flow and StateFlow over LiveData for new code.
- Use Kotlin Coroutines for asynchronous work.
- Use Hilt for dependency injection.
- Use KSP instead of KAPT.
- Keep placeholders generic in this base source. Do not invent product-specific behavior.
- Verify build-impacting changes with `./gradlew assembleDebug`.
