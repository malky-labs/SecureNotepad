package com.malky.securenotepadpro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.appcompat.app.AppCompatDelegate
import com.malky.securenotepadpro.R
import com.malky.securenotepadpro.util.LocaleHelper
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.ui.platform.LocalContext

@Composable
fun SettingsScreen(navController: NavHostController) {
    val themeOptions = listOf(
        AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM to stringResource(R.string.theme_system),
        AppCompatDelegate.MODE_NIGHT_NO to stringResource(R.string.theme_light),
        AppCompatDelegate.MODE_NIGHT_YES to stringResource(R.string.theme_dark)
    )
    val (selectedTheme, setTheme) = remember { mutableStateOf(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = stringResource(R.string.theme), style = MaterialTheme.typography.titleMedium)
        themeOptions.forEach { (mode, label) ->
            Row(modifier = Modifier.fillMaxWidth()) {
                RadioButton(selected = selectedTheme == mode, onClick = {
                    setTheme(mode)
                    AppCompatDelegate.setDefaultNightMode(mode)
                })
                Text(text = label, modifier = Modifier.padding(start = 8.dp))
            }
        }

        Text(text = stringResource(R.string.language), style = MaterialTheme.typography.titleMedium)
        val context = LocalContext.current
        Row {
            Button(onClick = {
                LocaleHelper.setLocale(context, "en")
            }) { Text("English") }
            Button(onClick = {
                LocaleHelper.setLocale(context, "ar")
            }, modifier = Modifier.padding(start = 8.dp)) { Text("العربية") }
        }
        Button(onClick = {
            FirebaseAuth.getInstance().signOut()
            navController.popBackStack()
        }, modifier = Modifier.padding(top = 16.dp)) {
            Text(stringResource(R.string.sign_out))
        }
    }
}
