package com.malky.securenotepadpro.util

import com.google.ai.client.generativeai.GenerativeModel
import com.malky.securenotepadpro.BuildConfig

object GeminiHelper {
    suspend fun summarize(text: String): String {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank()) return ""
        val model = GenerativeModel(modelName = "gemini-pro", apiKey = apiKey)
        val response = model.generateContent(text)
        return response.text ?: ""
    }
}
