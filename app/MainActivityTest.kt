package com.malky.securenotepadpro

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.malky.securenotepadpro.ui.onboarding.OnboardingScreen
import com.malky.securenotepadpro.ui.settings.SettingsScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testOnboardingFlowIntegration() {
        composeTestRule.setContent {
            OnboardingScreen(onFinish = { /* Simulate navigation */ })
        }

        // Verify onboarding screen is displayed
        composeTestRule.onNodeWithText("Welcome to SecureNotepad PRO!").assertExists()

        // Simulate user interaction
        composeTestRule.onNodeWithText("Next").performClick()
        composeTestRule.onNodeWithText("Learn Alphabets").assertExists()

        composeTestRule.onNodeWithText("Finish").performClick()
        // Add assertions for navigation if applicable
    }

    @Test
    fun testSettingsScreenThemeToggle() {
        var isDarkTheme = false

        composeTestRule.setContent {
            SettingsScreen(
                isDarkTheme = isDarkTheme,
                onThemeToggle = { isDarkTheme = it }
            )
        }

        // Verify initial state
        composeTestRule.onNodeWithText("Dark Theme").assertExists()
        composeTestRule.onNodeWithTag("ThemeSwitch").assertIsOff()

        // Toggle theme
        composeTestRule.onNodeWithTag("ThemeSwitch").performClick()
        assert(isDarkTheme)

        // Toggle back
        composeTestRule.onNodeWithTag("ThemeSwitch").performClick()
        assert(!isDarkTheme)
    }
}
