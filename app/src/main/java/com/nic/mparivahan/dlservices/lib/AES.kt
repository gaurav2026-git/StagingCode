package com.nic.mparivahan.dlservices.lib

import org.apache.commons.codec.binary.Base64
import java.lang.Exception
import javax.crypto.Cipher
import javax.crypto.spec.SecretKeySpec

object AES {
    private const val cipherTransformation = "AES/ECB/PKCS5Padding"
    private const val aesEncryptionAlgorithm = "AES"

    fun encrypt(input: String, key: String): String {
        var crypted: ByteArray? = null
        try {
            val skey = SecretKeySpec(key.toByteArray(), aesEncryptionAlgorithm)
            val cipher = Cipher.getInstance(cipherTransformation)
            cipher.init(Cipher.ENCRYPT_MODE, skey)
            crypted = cipher.doFinal(input.toByteArray())
        } catch (e: Exception) {
            println(e.toString())
        }
        return String(Base64.encodeBase64(crypted))
    }

    fun decrypt(input: String, key: String): String {
        var output: ByteArray? = null
        try {
            val skey = SecretKeySpec(key.toByteArray(), aesEncryptionAlgorithm)
            val cipher = Cipher.getInstance(cipherTransformation)
            cipher.init(Cipher.DECRYPT_MODE, skey)
            output = cipher.doFinal(Base64.decodeBase64(input.toByteArray()))
        } catch (e: Exception) {
            println(e.toString())
        }
        return String(output!!)
    }
}