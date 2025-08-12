package com.malky.securenotepad

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import androidx.compose.ui.viewinterop.AndroidView
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.gms.ads.*
import com.google.android.gms.ads.rewarded.RewardItem
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.FirebaseApp
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.analytics
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.ktx.Firebase
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.launch
import java.util.Locale
import com.malky.securenotepadpro.BuildConfig

class MainActivity : ComponentActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var googleSignInClient: GoogleSignInClient
    private lateinit var analytics: FirebaseAnalytics
    private var rewardedAd: RewardedAd? = null
    private var premiumUnlocked = false

    private val signInLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
            try {
                val account = task.getResult(ApiException::class.java)!!
                val credential = GoogleAuthProvider.getCredential(account.idToken, null)
                auth.signInWithCredential(credential).addOnCompleteListener { signInTask ->
                    if (signInTask.isSuccessful) {
                        Toast.makeText(this, R.string.sign_in, Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this, R.string.ad_blocked, Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: ApiException) {
                Log.e("MainActivity", "Sign in failed", e)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        val settings = getSharedPreferences("settings", MODE_PRIVATE)
        if (settings.getBoolean("dark_mode", false)) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        }
        settings.getString("language", null)?.let { lang ->
            val locale = Locale(lang)
            Locale.setDefault(locale)
            val config = resources.configuration
            config.setLocale(locale)
            resources.updateConfiguration(config, resources.displayMetrics)
        }
        auth = FirebaseAuth.getInstance()
        analytics = Firebase.analytics
        MobileAds.initialize(this)
        loadRewardAd()
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()
        googleSignInClient = GoogleSignIn.getClient(this, gso)
        analytics.logEvent(FirebaseAnalytics.Event.APP_OPEN, null)
        Log.d("MainActivity", "App opened")
        setContent {
            SecureNotepadApp()
        }
    }

    private fun loadRewardAd() {
        RewardedAd.load(
            this,
            BuildConfig.ADMOB_REWARDED,
            AdRequest.Builder().build(),
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    rewardedAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    rewardedAd = null
                }
            })
    }

    private fun signIn() {
        val signInIntent = googleSignInClient.signInIntent
        signInLauncher.launch(signInIntent)
    }

    @Composable
    fun SecureNotepadApp() {
        val context = LocalContext.current
        val prefs = context.getSharedPreferences("notes", MODE_PRIVATE)
        var note by remember { mutableStateOf(prefs.getString("note", "") ?: "") }

        Scaffold(
            bottomBar = { BannerAdView() }
        ) { padding ->
            Column(modifier = Modifier.padding(padding).fillMaxSize()) {
                if (auth.currentUser == null) {
                    Button(onClick = { signIn() }, modifier = Modifier.fillMaxWidth()) {
                        Text(text = stringResource(id = R.string.sign_in))
                    }
                }
                androidx.compose.material3.TextField(
                    value = note,
                    onValueChange = {
                        note = it
                        prefs.edit().putString("note", it).apply()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    Button(onClick = { shareNote(note) }, modifier = Modifier.weight(1f)) {
                        Text(stringResource(id = R.string.share_note))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = {
                        prefs.edit().remove("note").apply()
                        note = ""
                        Toast.makeText(context, R.string.note_deleted, Toast.LENGTH_SHORT).show()
                        analytics.logEvent("note_deleted", null)
                    }, modifier = Modifier.weight(1f)) {
                        Text(stringResource(id = R.string.delete_note))
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = { analyzeNote(note) }, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(id = R.string.analyze))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = {
                    startActivity(Intent(this@MainActivity, SettingsActivity::class.java))
                }, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(id = R.string.settings))
                }
            }
        }
    }

    private fun shareNote(text: String) {
        if (text.isNotBlank()) {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, text)
            }
            startActivity(Intent.createChooser(intent, getString(R.string.share_note)))
            Toast.makeText(this, R.string.note_shared, Toast.LENGTH_SHORT).show()
            analytics.logEvent("note_shared", null)
        }
    }

    private fun analyzeNote(text: String) {
        if (text.isBlank()) return
        if (!premiumUnlocked) {
            rewardedAd?.show(this) { _: RewardItem? ->
                premiumUnlocked = true
                analyzeNote(text)
            } ?: run {
                Toast.makeText(this, R.string.ad_unavailable, Toast.LENGTH_LONG).show()
            }
            return
        }
        lifecycleScope.launch {
            try {
                val model = GenerativeModel(modelName = "gemini-pro", apiKey = "AIzaSyA-M1WITZ_W6MMDTLdBhNELWutEO29Hnk8")
                val response = model.generateContent("Summarize the following note: $text")
                val summary = response.text ?: ""
                analytics.logEvent("note_analyzed", null)
                val intent = Intent(this@MainActivity, DetailActivity::class.java).apply {
                    putExtra("text", summary)
                }
                startActivity(intent)
                Toast.makeText(this@MainActivity, R.string.analysis_complete, Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, e.message, Toast.LENGTH_LONG).show()
            }
        }
    }

    @Composable
    fun BannerAdView() {
        val context = LocalContext.current
        AndroidView(factory = { ctx ->
            AdView(ctx).apply {
                setAdSize(AdSize.BANNER)
                adUnitId = BuildConfig.ADMOB_BANNER
                loadAd(AdRequest.Builder().build())
                adListener = object : AdListener() {
                    override fun onAdFailedToLoad(error: LoadAdError) {
                        Toast.makeText(context, R.string.ad_blocked, Toast.LENGTH_LONG).show()
                    }

                    override fun onAdClicked() {
                        analytics.logEvent("ad_clicked", null)
                    }
                }
            }
        })
    }
}
