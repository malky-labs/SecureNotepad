package com.malky.securenotepadpro.ui.settings

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class SettingsScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testThemeToggle() {
        var isDarkTheme = false

        composeTestRule.setContent {
            SettingsScreen(
                isDarkTheme = isDarkTheme,
                onThemeToggle = { isDarkTheme = it }
            )
        }

        // Verify the initial state
        composeTestRule.onNodeWithText("Dark Theme").assertIsDisplayed()
        composeTestRule.onNodeWithTag("ThemeSwitch").assertIsOff()

        // Toggle the theme
        composeTestRule.onNodeWithTag("ThemeSwitch").performClick()
        assert(isDarkTheme)

        // Toggle back
        composeTestRule.onNodeWithTag("ThemeSwitch").performClick()
        assert(!isDarkTheme)
    }
}
