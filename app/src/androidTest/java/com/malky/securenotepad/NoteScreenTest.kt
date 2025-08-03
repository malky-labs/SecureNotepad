package com.malky.securenotepad

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import com.malky.securenotepad.ui.NoteScreen

class NoteScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun enterTextAndSaveCallsCallback() {
        var saved = ""
        composeRule.setContent {
            NoteScreen(onSave = { saved = it })
        }

        composeRule.onNodeWithTag("noteInput").performTextInput("hello")
        composeRule.onNodeWithTag("saveButton").performClick()

        assertEquals("hello", saved)
    }
}
