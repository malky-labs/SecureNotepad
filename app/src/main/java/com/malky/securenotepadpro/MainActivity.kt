package com.malky.securenotepadpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.gms.ads.MobileAds
import com.google.firebase.auth.FirebaseAuth
import com.malky.securenotepadpro.ui.SecureNotepadApp

class MainActivity : ComponentActivity() {
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        if (auth.currentUser == null) {
            auth.signInAnonymously()
        }
        MobileAds.initialize(this)
        setContent {
            SecureNotepadApp()
        }
    }
}
