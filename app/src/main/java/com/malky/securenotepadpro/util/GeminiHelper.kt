package com.malky.securenotepadpro.util

// Legacy compatibility stub. No credentials or networking exist in this class.
@Deprecated("Outbound note summarization is disabled")
object GeminiHelper {
    @Suppress("UNUSED_PARAMETER")
    suspend fun summarize(text: String): String =
        throw UnsupportedOperationException("Outbound note summarization is disabled")
}
