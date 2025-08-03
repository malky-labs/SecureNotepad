package com.malky.securenotepad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.malky.securenotepad.ui.theme.SecureNotepadTheme
import dagger.hilt.android.AndroidEntryPoint
import androidx.hilt.navigation.compose.hiltViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SecureNotepadTheme {
                SecureNotepadApp()
            }
        }
    }
}

@Composable
fun SecureNotepadApp(viewModel: MainViewModel = hiltViewModel()) {
    Scaffold(modifier = Modifier.fillMaxSize()) { _ ->
        // Main content will be added here
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    SecureNotepadTheme {
        SecureNotepadApp()
    }
}
