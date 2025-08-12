# SecureNotepad PRO

SecureNotepad PRO is a Jetpack Compose based notes application featuring local encryption, biometric lock, OCR and PDF export. This project includes AdMob integration and is configured for both debug and release builds.

## Setup
1. Install Android Studio Iguana or newer.
2. Copy `keystore.properties.example` to `keystore.properties` and fill with your keystore information.
3. Place your `local.properties` with the `sdk.dir` path and optional `GEMINI_API_KEY`.
4. To build:
   ```bash
   ./gradlew clean assembleDebug
   ./gradlew assembleRelease
   ```

Debug builds use AdMob test IDs automatically. Release builds use the real unit IDs provided in `build.gradle.kts`.

## AdMob
Ad unit IDs are injected via `BuildConfig` so debug builds show test ads and release builds use production IDs. See `app/build.gradle.kts` for details and `NotesScreen.kt` for a banner example.

## License
MIT
