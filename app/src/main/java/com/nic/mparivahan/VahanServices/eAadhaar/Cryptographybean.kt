package com.nic.mparivahan.VahanServices.eAadhaar

import java.security.SecureRandom
import java.security.spec.AlgorithmParameterSpec
import java.util.Base64
import javax.crypto.Cipher
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec


class Cryptographybean
{
    companion object
    {
        private val SECRET_KEY = "ZECSirpdrJ6BT5xgGHtLXEq+RN7YSh/V0DSnzbkCrnA="
        private val SALT = "ssshhhhhhhhhhh!!!!"
/*
        fun encrypt(strToEncrypt: String): String?
        {
            try {
                val iv = byteArrayOf(
                    0, 0, 0, 0, 0, 0, 0, 0,
                    0, 0, 0, 0, 0, 0, 0, 0
                )
                val ivspec = IvParameterSpec(iv)
                val factory = SecretKeyFactory.getInstance(
                    "PBKDF2WithHmacSHA256"
                )
                val spec: KeySpec = PBEKeySpec(
                    SECRET_KEY.toCharArray(), SALT.toByteArray(),
                    65536, 256)

                val tmp = factory.generateSecret(spec)
                val secretKey = SecretKeySpec(
                    tmp.encoded, "AES"
                )
                val cipher = Cipher.getInstance(
                    "AES/CBC/PKCS5Padding")
                cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivspec)
                return Base64.getEncoder().encodeToString(
                    cipher.doFinal(strToEncrypt.toByteArray(StandardCharsets.UTF_8)))
            } catch (e: Exception)
            {
                println(
                    "Error while encrypting: "
                            + e.toString()
                )
            }
            return null
        }
*/


/*
        fun encrypt(data: String): String? {
            var result: String? = ""
            if (!data.isEmpty()) {
                val encryptionKeyBase64 = "ZECSirpdrJ6BT5xgGHtLXEq+RN7YSh/V0DSnzbkCrnA="
                try {
                    val keyBytes = Base64.getDecoder().decode(encryptionKeyBase64)
                    val key: SecretKey = SecretKeySpec(keyBytes, "AES")
                    val cipher = Cipher.getInstance("AES/GCM/NoPadding")
                    cipher.init(Cipher.ENCRYPT_MODE, key)
                    val encryptedData = cipher.doFinal(data.toByteArray(StandardCharsets.UTF_8))
                    result = Base64.getEncoder().encodeToString(encryptedData)
                } catch (e: java.lang.Exception) {
                    println("Encryption failed: " + e.message)
                }
            }
            return result
        }
*/





        fun encrypt(str: String): String {
            val dataToEncrypt = str
            val data = str.toByteArray()

            // Key (should be 32 bytes)
            val encryptionKeyBase64 = SECRET_KEY
            val key = Base64.getDecoder().decode(SECRET_KEY)

            // Encrypt the data
            val encryptedData: ByteArray = encryptNewData(data, key)

            // Print encrypted data (base64 encoded for easy display)
            //  System.err.println(encryptedDataBase64);
            return Base64.getEncoder().encodeToString(encryptedData)
        }


        fun encryptNewData(data: ByteArray?, key: ByteArray?): ByteArray {
            // Generate a random IV (Initialization Vector) of 12 bytes
            val random = SecureRandom()
            val iv = ByteArray(12)
            random.nextBytes(iv)

            // Create AES-GCM cipher instance
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")

            // Initialize GCM parameters
            val gcmParameterSpec = GCMParameterSpec(128, iv)

            // Create secret key object from provided key bytes
            val secretKey: SecretKey = SecretKeySpec(key, "AES")

            // Initialize cipher for encryption with provided key and IV
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, gcmParameterSpec)

            // Perform encryption
            val encryptedData = cipher.doFinal(data)

            // Concatenate IV and encrypted data
            val encryptedDataWithIV = ByteArray(iv.size + encryptedData.size)
            System.arraycopy(iv, 0, encryptedDataWithIV, 0, iv.size)
            System.arraycopy(encryptedData, 0, encryptedDataWithIV, iv.size, encryptedData.size)
            return encryptedDataWithIV
        }


    }



}