# Arogya-Nidhi

Arogya-Nidhi is a native Android healthcare scheme eligibility checker built with Kotlin, Jetpack Compose, Room-ready persistence, MVVM-style ViewModels, and an offline-first local catalog.

## What Is Included

- Splash, onboarding, home dashboard, eligibility quiz, results, document checklist, hospital finder, and profile screens.
- Bilingual English/Hindi labels in the user-facing quiz and document areas.
- Local eligibility engine with deterministic scoring.
- Offline sample schemes, documents, and hospital data.
- Room entities, DAOs, and database wiring for future persistence expansion.
- Unit tests for core eligibility decisions.
- A design reference extracted from `stitch_arogya_nidhi_healthcare_assistant.zip` in `../stitch_reference`.

## Project Structure

```text
app/src/main/java/com/arogyanidhi/
├── data/
│   ├── database/      Room entities, DAOs, database
│   └── repository/    Local catalog and app repository
├── domain/            Models and EligibilityEngine
├── presentation/
│   ├── navigation/    Compose Navigation graph
│   ├── screens/       All app screens and reusable UI pieces
│   ├── theme/         Material 3 color theme
│   └── viewmodel/     Quiz, results, and hospital ViewModels
├── ArogyaNidhiApp.kt
└── MainActivity.kt
```

## Build

Open this folder in Android Studio, let Gradle sync, then run the `app` configuration on an emulator or device.

From a machine with Gradle and Android SDK configured:

```powershell
gradle test
gradle assembleDebug
```

## Notes

The hospital screen includes an offline list and a map placeholder. To enable live Google Maps, add a Maps API key and replace the placeholder composable with `GoogleMap`.
