package com.malky.securenotepadpro.ui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Settings screen with a theme toggler.
 *
 * @param isDarkTheme Current theme state.
 * @param onThemeToggle Callback to toggle the theme.
 */
@Composable
fun SettingsScreen(isDarkTheme: Boolean, onThemeToggle: (Boolean) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Settings", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "Dark Theme")
            Spacer(modifier = Modifier.width(8.dp))
            Switch(checked = isDarkTheme, onCheckedChange = onThemeToggle)
        }
    }
}
