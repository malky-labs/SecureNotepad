package com.malky.securenotepad.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag

@Composable
fun NoteScreen(onSave: (String) -> Unit) {
    var text by remember { mutableStateOf("") }
    Column {
        TextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier.testTag("noteInput")
        )
        Button(
            onClick = {
                onSave(text)
                text = ""
            },
            modifier = Modifier.testTag("saveButton")
        ) {
            Text("Save")
        }
    }
}
