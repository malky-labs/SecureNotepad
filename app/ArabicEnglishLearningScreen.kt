package com.malky.securenotepadpro.ui.learning

import android.media.MediaPlayer
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.malky.securenotepadpro.R

/**
 * Arabic-English learning screen with cartoon icons, sound, and progress tracking.
 *
 * @param onFinish Callback to navigate away when learning is completed.
 */
@Composable
fun ArabicEnglishLearningScreen(onFinish: () -> Unit) {
    val words = listOf(
        Triple("Apple", "تفاحة", R.raw.apple_sound),
        Triple("Car", "سيارة", R.raw.car_sound),
        Triple("House", "منزل", R.raw.house_sound),
        Triple("Book", "كتاب", R.raw.book_sound),
        Triple("Sun", "شمس", R.raw.sun_sound)
    )
    var currentWordIndex by remember { mutableStateOf(0) }
    val progress = (currentWordIndex + 1) / words.size.toFloat()

    val mediaPlayer = remember { mutableStateOf<MediaPlayer?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Learn Arabic-English",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LinearProgressIndicator(
            progress = progress,
            color = Color.Blue,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )
        Image(
            painter = painterResource(id = R.drawable.cartoon_icon), // Replace with actual cartoon icon resource
            contentDescription = "Cartoon Icon",
            modifier = Modifier.size(150.dp).padding(bottom = 16.dp)
        )
        BasicText(
            text = "${words[currentWordIndex].first} - ${words[currentWordIndex].second}",
            fontSize = 20.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Button(onClick = {
            mediaPlayer.value?.release()
            mediaPlayer.value = MediaPlayer.create(LocalContext.current, words[currentWordIndex].third)
            mediaPlayer.value?.start()
        }) {
            Text(text = "Play Sound")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            if (currentWordIndex < words.size - 1) {
                currentWordIndex++
            } else {
                onFinish()
            }
        }) {
            Text(text = if (currentWordIndex < words.size - 1) "Next" else "Finish")
        }
    }
}
