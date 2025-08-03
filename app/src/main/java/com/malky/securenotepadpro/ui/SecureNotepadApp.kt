package com.malky.securenotepadpro.ui

import androidx.compose.runtime.Composable
import androidx.compose.material3.Surface
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.malky.securenotepadpro.ui.screens.NotesScreen
import com.malky.securenotepadpro.ui.screens.SettingsScreen
import com.malky.securenotepadpro.ui.theme.SecureNotepadTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecureNotepadApp() {
    val navController = rememberNavController()
    SecureNotepadTheme {
        Surface {
            NavHost(navController = navController, startDestination = "notes") {
                composable("notes") { NotesScreen(navController) }
                composable("settings") { SettingsScreen(navController) }
            }
        }
    }
}
