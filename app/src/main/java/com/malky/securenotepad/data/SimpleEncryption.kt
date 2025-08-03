package com.malky.securenotepad.data

import android.util.Base64

class SimpleEncryption : Encryption {
    override fun encrypt(text: String): String {
        return Base64.encodeToString(text.toByteArray(), Base64.DEFAULT)
    }

    override fun decrypt(text: String): String {
        return String(Base64.decode(text, Base64.DEFAULT))
    }
}
