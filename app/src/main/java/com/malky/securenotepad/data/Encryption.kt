package com.malky.securenotepad.data

interface Encryption {
    fun encrypt(text: String): String
    fun decrypt(text: String): String
}
