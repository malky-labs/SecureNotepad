package com.malky.securenotepadpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.malky.securenotepadpro.ui.onboarding.OnboardingScreen
import com.malky.securenotepadpro.ui.settings.SettingsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var isDarkTheme by remember { mutableStateOf(false) }
            var currentScreen by remember { mutableStateOf("Home") }
            var showOnboarding by remember { mutableStateOf(true) }

            if (showOnboarding) {
                OnboardingScreen(onFinish = { showOnboarding = false })
            } else {
                when (currentScreen) {
                    "Home" -> HomeScreen(onNavigateToSettings = { currentScreen = "Settings" })
                    "Settings" -> SettingsScreen(
                        isDarkTheme = isDarkTheme,
                        onThemeToggle = { isDarkTheme = it }
                    )
                }
            }
        }
    }
}