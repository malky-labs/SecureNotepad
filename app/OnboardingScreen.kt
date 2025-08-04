package com.malky.securenotepadpro.ui.onboarding

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Onboarding screen for new users.
 *
 * @param onFinish Callback to navigate away from onboarding when completed.
 */
@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    val pages = listOf(
        "Welcome to SecureNotepad PRO!",
        "Securely store your notes.",
        "Export notes as PDFs.",
        "Use OCR to extract text from images.",
        "Get started now!"
    )
    var currentPage by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        BasicText(
            text = pages[currentPage],
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            if (currentPage < pages.size - 1) {
                currentPage++
            } else {
                onFinish()
            }
        }) {
            Text(text = if (currentPage < pages.size - 1) "Next" else "Finish")
        }
    }
}
