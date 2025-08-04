# Copilot Instructions for SecureNotepad

This document provides guidance for AI coding agents working on the SecureNotepad project. It outlines the architecture, workflows, conventions, and integration points to ensure productive contributions.

---

## Project Overview

SecureNotepad is an Android application built using Kotlin and Jetpack Compose. It focuses on secure note-taking with features like PDF export, OCR, and Firebase integration. The project uses Kotlin DSL for Gradle configuration (`build.gradle.kts` and `settings.gradle.kts`).

### Key Components
1. **UI Layer**: Built with Jetpack Compose, located in the `app` module. Follow Compose patterns for state management and UI updates.
2. **Data Layer**: Uses Room for local database storage. Entities and DAOs are defined in the `app` module.
3. **Integration Layer**:
   - **Firebase**: Authentication, Firestore, Crashlytics, and Analytics.
   - **PDF Handling**: PdfBox-Android for PDF generation and AndroidPdfViewer for viewing.
   - **OCR**: Google ML Kit for text recognition.

---

## Developer Workflows

### Building the Project
- Use Android Studio to build and run the project.
- Ensure `local.properties` contains required API keys (e.g., `GEMINI_API_KEY`).

### Testing
- Unit tests: Run with `./gradlew test`.
- Instrumentation tests: Run with `./gradlew connectedAndroidTest`.

### Debugging
- Use Android Studio's debugger for runtime issues.
- Check Firebase Crashlytics for crash reports.

---

## Project-Specific Conventions

1. **Dependency Management**:
   - Dependencies are defined in `build.gradle.kts` and versioned in `gradle/libs.versions.toml`.
   - Use `libs` aliases for dependencies where possible.

2. **Gradle Configuration**:
   - Add new repositories in `settings.gradle.kts`.
   - Use `buildConfigField` for sensitive keys (e.g., `GEMINI_API_KEY`).

3. **Jetpack Compose**:
   - Follow Compose best practices for state management.
   - Use `@Composable` functions for UI components.

4. **Room Database**:
   - Define entities and DAOs in the `app` module.
   - Use `kapt` for Room annotations.

---

## Integration Points

1. **Firebase**:
   - Configured via `google-services.json`.
   - Uses Firebase BOM for version alignment.

2. **PDF Handling**:
   - PdfBox-Android for PDF generation.
   - AndroidPdfViewer for PDF viewing.

3. **OCR**:
   - Google ML Kit is used for text recognition.

4. **Generative AI**:
   - Gemini API (`com.google.ai.client.generativeai`) for AI-powered features.

---

## Key Files and Directories

- `app/build.gradle.kts`: Main Gradle configuration for the app module.
- `gradle/libs.versions.toml`: Centralized dependency version management.
- `app/src/main/java`: Contains all source code, including UI, data, and integration layers.
- `local.properties`: Stores sensitive keys (not committed to version control).

---

## Examples

### Adding a Dependency
To add a new dependency:
1. Add the version in `gradle/libs.versions.toml`:
   ```toml
   [versions]
   new-library = "1.2.3"
   ```
2. Add the dependency in `build.gradle.kts`:
   ```kotlin
   implementation(libs.new.library)
   ```

### Creating a Jetpack Compose Screen
Follow the pattern in `AlphabetLearningScreen.kt`:
```kotlin
@Composable
fun ExampleScreen() {
    // Compose UI logic here
}
```

---

## Notes for AI Agents
- Avoid duplicating existing code; use comments like `// ...existing code...` to represent unchanged regions.
- Ensure compatibility with the project's `compileSdk` and `targetSdk` versions.
- Always validate changes against the project's build and test workflows.

---

Please review this document and suggest updates if any critical information is missing.