package com.malky.securenotepad.data.remote

interface NoteRemoteDataSource {
    fun save(id: String, encryptedContent: String)
    fun get(id: String): String?
}
