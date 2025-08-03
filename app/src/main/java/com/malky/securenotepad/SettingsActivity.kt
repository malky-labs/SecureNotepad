package com.malky.securenotepad

import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import java.util.Locale

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("settings", MODE_PRIVATE)
        setContent {
            SettingsScreen(prefs)
        }
    }
}

@Composable
fun SettingsScreen(prefs: SharedPreferences) {
    val context = LocalContext.current
    var dark by remember { mutableStateOf(prefs.getBoolean("dark_mode", false)) }
    Column(modifier = Modifier.padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = stringResource(id = R.string.dark_mode), modifier = Modifier.weight(1f))
            Switch(checked = dark, onCheckedChange = {
                dark = it
                prefs.edit().putBoolean("dark_mode", it).apply()
                AppCompatDelegate.setDefaultNightMode(
                    if (it) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
                )
            })
        }
        Text(text = stringResource(id = R.string.language), modifier = Modifier.padding(top = 16.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = {
                setLocale(context, prefs, "en")
            }, modifier = Modifier.weight(1f)) {
                Text("English")
            }
            Button(onClick = {
                setLocale(context, prefs, "ar")
            }, modifier = Modifier.weight(1f)) {
                Text("العربية")
            }
        }
    }
}

private fun setLocale(context: android.content.Context, prefs: SharedPreferences, lang: String) {
    prefs.edit().putString("language", lang).apply()
    val locale = Locale(lang)
    Locale.setDefault(locale)
    val config = context.resources.configuration
    config.setLocale(locale)
    context.resources.updateConfiguration(config, context.resources.displayMetrics)
}
