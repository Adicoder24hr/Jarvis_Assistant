# Jarvis (Android voice assistant)

## Stack
Kotlin, Jetpack Compose(no XML layouts), material 3, coroutines/Flow, MVVM with
a single StateFlow<UiState> per screen, Single Gradle module, package by feature.

## Commands
- Build: .\gradlew.bat assembleDebug
- Unit tests: .\gradlew.bat test

## Rules
- Composables are stateless: State down, events up.
- No Android framework type in domain code; hide them behind interfaces.
- Never put API keys in the app. Never commit secrets.
- Add or update a unit test for any ViewModel logic change.
- Prefer small diffs. Do not add dependencies without asking.