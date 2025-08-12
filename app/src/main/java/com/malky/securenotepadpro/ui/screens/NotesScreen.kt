package com.malky.securenotepadpro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.malky.securenotepadpro.R
import com.malky.securenotepadpro.data.Note
import com.malky.securenotepadpro.util.GeminiHelper
import com.malky.securenotepadpro.util.BannerAd
import com.malky.securenotepadpro.BuildConfig
import com.malky.securenotepadpro.viewmodel.NotesViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(navController: NavHostController, viewModel: NotesViewModel = viewModel()) {
    val notes by viewModel.notes.collectAsState()
    val scope = rememberCoroutineScope()
    var textState by remember { mutableStateOf(TextFieldValue("")) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.app_name)) },
                actions = {
                    IconButton(onClick = { navController.navigate("settings") }) {
                        Icon(Icons.Default.Settings, contentDescription = null)
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                if (textState.text.isNotBlank()) {
                    viewModel.addNote(textState.text)
                    textState = TextFieldValue("")
                }
            }) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = textState,
                onValueChange = { textState = it },
                label = { Text(stringResource(R.string.analyze)) },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn {
                items(notes) { note ->
                    NoteItem(note = note, onDelete = { viewModel.deleteNote(note) }, onAnalyze = {
                        scope.launch {
                            val summary = GeminiHelper.summarize(note.content)
                            // Show summary (placeholder)
                        }
                    })
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            BannerAd(adUnitId = BuildConfig.BANNER_AD_UNIT_ID)
        }
    }
}

@Composable
private fun NoteItem(note: Note, onDelete: () -> Unit, onAnalyze: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = note.content)
            Row {
                TextButton(onClick = onDelete) { Text(stringResource(id = R.string.delete_note)) }
                TextButton(onClick = onAnalyze) { Text(stringResource(id = R.string.analyze)) }
            }
        }
    }
}
