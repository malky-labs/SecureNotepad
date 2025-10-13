import java.util.Properties
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

val props = Properties().apply {
    val f = rootProject.file("local.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    // alias(libs.plugins.google.services)
    alias(libs.plugins.firebase.crashlytics)
    kotlin("kapt")
}

val hasGs = file("$projectDir/google-services.json").exists() ||
        file("$projectDir/src/debug/google-services.json").exists() ||
        file("$projectDir/src/release/google-services.json").exists()
if (hasGs) {
    apply(plugin = "com.google.gms.google-services")
}

android {
    namespace = "com.malky.securenotepadpro"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.malky.securenotepadpro"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        val geminiKey = props.getProperty("GEMINI_API_KEY", "")
        buildConfigField("String", "GEMINI_API_KEY", "\"$geminiKey\"")
        buildConfigField("String", "ADMOB_BANNER", "\"${props.getProperty("ADMOB_BANNER", "")}\"")
        buildConfigField("String", "ADMOB_INTER", "\"${props.getProperty("ADMOB_INTER", "")}\"")
        buildConfigField("String", "ADMOB_REWARDED", "\"${props.getProperty("ADMOB_REWARDED", "")}\"")
    }

    signingConfigs {
        create("release") {
            val keystoreProperties = Properties()
            val keystoreFile = rootProject.file("keystore.properties")
            if (keystoreFile.exists()) {
                keystoreProperties.load(keystoreFile.inputStream())
                storeFile = file(keystoreProperties["storeFile"] as String)
                storePassword = keystoreProperties["storePassword"] as String
                keyAlias = keystoreProperties["keyAlias"] as String
                keyPassword = keystoreProperties["keyPassword"] as String
            }
        }
    }

    buildTypes {
        debug {
            isMinifyEnabled = false
            buildConfigField("String", "ADMOB_BANNER", "\"ca-app-pub-3940256099942544/6300978111\"")
            buildConfigField("String", "ADMOB_INTER", "\"ca-app-pub-3940256099942544/1033173712\"")
            buildConfigField("String", "ADMOB_REWARDED", "\"ca-app-pub-3940256099942544/5224354917\"")
        }
        release {
            isMinifyEnabled = true
            signingConfig = signingConfigs.getByName("release")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

configurations.all {
    exclude(group = "com.google.android.gms", module = "play-services-measurement-api")
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.navigation.compose)

    // Firebase
    implementation(platform("com.google.firebase:firebase-bom:33.1.2"))
    implementation("com.google.firebase:firebase-auth-ktx")
    implementation("com.google.firebase:firebase-analytics-ktx")
    implementation("com.google.firebase:firebase-crashlytics-ktx")
    implementation("com.google.firebase:firebase-firestore-ktx")

    // AdMob
    implementation("com.google.android.gms:play-services-ads:24.7.0")
    // implementation(libs.google.play.services.ads)
    // implementation("com.google.android.gms:play-services-auth:21.0.0")

    // Gemini API - Google's Generative AI SDK for Android
    implementation("com.google.ai.client.generativeai:generativeai:0.6.0")
    // implementation("com.google.ai.client.generativeai:generativeai-client:0.6.0")

    // OCR
    implementation("com.google.mlkit:text-recognition:16.0.0")

    // PDF export & reader
    // PDF viewer - using maintained fork of AndroidPdfViewer
    implementation("com.github.mhiew:android-pdf-viewer:3.2.0-beta.3")
    // PDF generation - using PdfBox-Android
    implementation("com.tom-roush:pdfbox-android:2.0.27.0")
    // implementation("com.github.TomRoush:PdfBox-Android:2.0.27.0")

    // Room
    implementation("androidx.room:room-runtime:2.7.2")
    implementation("androidx.room:room-ktx:2.7.2")
    kapt("androidx.room:room-compiler:2.7.2")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
