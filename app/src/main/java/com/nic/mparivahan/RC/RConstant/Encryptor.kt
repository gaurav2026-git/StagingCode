package com.nic.mparivahan.RC.RConstant

import java.nio.ByteBuffer
import java.nio.charset.StandardCharsets
import java.security.NoSuchAlgorithmException
import javax.crypto.Cipher
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.KeyGenerator;
import java.util.Base64;
import java.util.logging.Logger


class Encryptor
{

    private val ENCRYPT_ALGO = "AES/GCM/NoPadding"

    private val TAG_LENGTH_BIT = 128
    private val IV_LENGTH_BYTE = 12
    private val SALT_LENGTH_BYTE = 16
    private val UTF_8 = StandardCharsets.UTF_8


    fun encrypt(pText: ByteArray?, key: String): String? {
        val salt: ByteArray? = CryptoUtils.getRandomNonce(SALT_LENGTH_BYTE)
        val iv: ByteArray? = CryptoUtils.getRandomNonce(IV_LENGTH_BYTE)
        try {
            val aesKey: SecretKey? = CryptoUtils.getAESKey(key.toCharArray(), salt)
            val cipher = Cipher.getInstance(ENCRYPT_ALGO)
            cipher.init(Cipher.ENCRYPT_MODE, aesKey, GCMParameterSpec(TAG_LENGTH_BIT, iv))
            val cipherText = cipher.doFinal(pText)

            val buffer = ByteBuffer.allocate((iv?.size?.plus(salt!!.size) ?: 0) + cipherText.size)
            buffer.put(iv)
            buffer.put(salt)
            buffer.put(cipherText)
            val cipherTextWithIvSalt: ByteArray =
                buffer.array()
            return Base64.getEncoder().encodeToString(cipherTextWithIvSalt)
        } catch (s: Exception) {
        }
        return ""
    }

    fun decrypt(cText: String, key: String): String? {
        try {
            val decode: ByteArray = Base64.getDecoder().decode(cText.toByteArray(UTF_8))
            val bb: ByteBuffer = ByteBuffer.wrap(decode)
            val iv = ByteArray(IV_LENGTH_BYTE)
            bb.get(iv)
            val salt = ByteArray(SALT_LENGTH_BYTE)
            bb.get(salt)
            val cipherText = ByteArray(bb.remaining())
            bb.get(cipherText)
            val aesKey: SecretKey? = CryptoUtils.getAESKey(key.toCharArray(), salt)
            val cipher = Cipher.getInstance(ENCRYPT_ALGO)
            cipher.init(Cipher.DECRYPT_MODE, aesKey, GCMParameterSpec(TAG_LENGTH_BIT, iv))
            val plainText = cipher.doFinal(cipherText)
            return String(plainText, UTF_8)
        } catch (s: Exception) {
        }
        return ""
    }

    fun generateKey(): String? {
        val keyGenerator: KeyGenerator
        var key: SecretKey? = null
        try {
            keyGenerator = KeyGenerator.getInstance("AES")
            keyGenerator.init(256)
            key = keyGenerator.generateKey()
            val data = key.encoded
            return Base64.getEncoder().encodeToString(data)
            //			return key;
        } catch (e: NoSuchAlgorithmException) {
            // TODO Auto-generated catch block
        }
        return ""
    }


}