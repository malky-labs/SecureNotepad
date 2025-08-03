
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.malky.securenotepad.ui.theme.SecureNotepadTheme

/**
 * Entry point for the SecureNotepad application.
 *
 * This activity hosts the app's top-level composable content and applies the
 * [SecureNotepadTheme]. Its lifecycle is driven by [ComponentActivity].
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SecureNotepadTheme {
                // Launch the root composable of the app.
                SecureNotepadApp()
            }
        }
    }
}

/**
 * Root composable defining the base layout for the application.
 *
 * It currently displays an empty scaffold and serves as a placeholder for the main
 * content screen.
 */
@Composable
fun SecureNotepadApp() {
    Scaffold(modifier = Modifier.fillMaxSize()) { _ ->
        // Scaffold provides a structure for top bars, FABs and other slots.
        // Main content will be added here in future iterations.
    }
}

/**
 * Preview of [SecureNotepadApp] used in Android Studio design tools.
 */
@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    SecureNotepadTheme {
        SecureNotepadApp()
    }
}
