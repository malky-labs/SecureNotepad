
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.malky.securenotepad.data.InMemoryNoteRepository
import com.malky.securenotepad.domain.SaveNoteUseCaseImpl
import com.malky.securenotepad.presentation.NotesViewModel
import com.malky.securenotepad.presentation.NotesViewModelFactory
import com.malky.securenotepad.ui.theme.SecureNotepadTheme

class MainActivity : ComponentActivity() {
    private val viewModel: NotesViewModel by viewModels {
        NotesViewModelFactory(SaveNoteUseCaseImpl(InMemoryNoteRepository()))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SecureNotepadTheme {
                SecureNotepadApp(viewModel)
            }
        }
    }
}

@Composable
fun SecureNotepadApp(viewModel: NotesViewModel) {
    Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            OutlinedTextField(
                value = viewModel.noteText,
                onValueChange = viewModel::onNoteChanged,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Note") }
            )
            Button(
                onClick = { viewModel.saveNote() },
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text("Save")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    SecureNotepadTheme {
        val viewModel = NotesViewModel(
            saveNoteUseCase = SaveNoteUseCaseImpl(InMemoryNoteRepository())
        )
        SecureNotepadApp(viewModel)
    }
}
