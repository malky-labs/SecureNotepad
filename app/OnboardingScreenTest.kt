package com.malky.securenotepadpro.ui.onboarding

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class OnboardingScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testOnboardingFlow() {
        var finished = false

        composeTestRule.setContent {
            OnboardingScreen(onFinish = { finished = true })
        }

        // Verify the first page is displayed
        composeTestRule.onNodeWithText("Welcome to SecureNotepad PRO!").assertIsDisplayed()

        // Click through all pages
        composeTestRule.onNodeWithText("Next").performClick()
        composeTestRule.onNodeWithText("Learn Alphabets").assertIsDisplayed()

        composeTestRule.onNodeWithText("Next").performClick()
        composeTestRule.onNodeWithText("Have Fun!").assertIsDisplayed()

        // Finish the onboarding
        composeTestRule.onNodeWithText("Finish").performClick()
        assert(finished)
    }
}
