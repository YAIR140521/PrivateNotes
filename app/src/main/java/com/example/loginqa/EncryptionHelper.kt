package com.example.loginqa

import android.util.Base64
import javax.crypto.Cipher
import javax.crypto.spec.SecretKeySpec

object EncryptionHelper {

    private const val SECRET_KEY =
        "1234567890123456"

    fun encrypt(text: String): String {

        return try {

            val key =
                SecretKeySpec(
                    SECRET_KEY.toByteArray(),
                    "AES"
                )

            val cipher =
                Cipher.getInstance("AES")

            cipher.init(
                Cipher.ENCRYPT_MODE,
                key
            )

            val encrypted =
                cipher.doFinal(
                    text.toByteArray()
                )

            Base64.encodeToString(
                encrypted,
                Base64.DEFAULT
            )

        } catch (e: Exception) {

            text
        }
    }

    fun decrypt(text: String): String {

        return try {

            val key =
                SecretKeySpec(
                    SECRET_KEY.toByteArray(),
                    "AES"
                )

            val cipher =
                Cipher.getInstance("AES")

            cipher.init(
                Cipher.DECRYPT_MODE,
                key
            )

            val decoded =
                Base64.decode(
                    text,
                    Base64.DEFAULT
                )

            String(
                cipher.doFinal(decoded)
            )

        } catch (e: Exception) {

            text
        }
    }
}