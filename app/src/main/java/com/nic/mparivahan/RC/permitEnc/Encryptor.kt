package com.nic.mparivahan.RC.permitEnc

import android.util.Log
import com.nic.mparivahan.APIController
import java.nio.ByteBuffer
import java.nio.charset.StandardCharsets
import java.security.NoSuchAlgorithmException
import java.util.Base64
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec


class Encryptor
{

    companion object {


        private val ENCRYPT_ALGO = "AES/GCM/NoPadding"
        private val TAG_LENGTH_BIT = 128
        private val IV_LENGTH_BYTE = 12
        private val SALT_LENGTH_BYTE = 16
        private val UTF_8 = StandardCharsets.UTF_8

        fun encrypt(pText: ByteArray?): String? {
            val salt: ByteArray = CryptoUtils.getRandomNonce(SALT_LENGTH_BYTE)!!
            val iv: ByteArray = CryptoUtils.getRandomNonce(IV_LENGTH_BYTE)!!
            try {
                val aesKey: SecretKey = CryptoUtils.getAESKey(APIController.getInstance().PermitKey().toCharArray(), salt)!!
                val cipher = Cipher.getInstance(ENCRYPT_ALGO)
                Log.e("EncKey",aesKey.toString())

                cipher.init(Cipher.ENCRYPT_MODE, aesKey, GCMParameterSpec(TAG_LENGTH_BIT, iv))
                val cipherText = cipher.doFinal(pText)
                val cipherTextWithIvSalt: ByteArray =
                    ByteBuffer.allocate(iv.size + salt.size + cipherText.size).put(iv)
                        .put(salt).put(cipherText).array()
                return Base64.getEncoder().encodeToString(cipherTextWithIvSalt)
            } catch (s: Exception) {
            }
            return ""
        }


        fun decrypt(cText: String?): String? {
            try {
                val decode: ByteArray = Base64.getDecoder().decode(cText!!.toByteArray(UTF_8))
                val bb: ByteBuffer = ByteBuffer.wrap(decode)
                val iv = ByteArray(IV_LENGTH_BYTE)
                bb.get(iv)
                val salt = ByteArray(SALT_LENGTH_BYTE)
                bb.get(salt)
                val cipherText = ByteArray(bb.remaining())
                bb.get(cipherText)
                val aesKey: SecretKey = CryptoUtils.getAESKey(
                    APIController.getInstance().PermitKey().toCharArray(),
                    salt
                )!!
                Log.e("DecKey",aesKey.toString())
                val cipher = Cipher.getInstance(ENCRYPT_ALGO)
                cipher.init(Cipher.DECRYPT_MODE, aesKey, GCMParameterSpec(TAG_LENGTH_BIT, iv))
                val plainText = cipher.doFinal(cipherText)
                Log.e("PlainTex",plainText.toString())

                Log.e("PlainTex",String(plainText, UTF_8))

                return String(plainText, UTF_8)
            } catch (s: Exception)
            {
                s.printStackTrace()
            }
            return ""
        }


        fun decrypt1(cText: String): String? {
            try {
                val decode: ByteArray =
                    Base64.getDecoder().decode(cText.toByteArray(Charsets.UTF_8))
                val bb: ByteBuffer = ByteBuffer.wrap(decode)

                // Adjust these constants based on your actual lengths
                val IV_LENGTH_BYTE = 12
                val SALT_LENGTH_BYTE = 16
                val TAG_LENGTH_BIT = 128
                val ENCRYPT_ALGO = "AES/GCM/NoPadding"

                // Extract the IV
                val iv = ByteArray(IV_LENGTH_BYTE)
                bb.get(iv)

                // Extract the salt
                val salt = ByteArray(SALT_LENGTH_BYTE)
                bb.get(salt)

                // Extract the ciphertext
                val cipherText = ByteArray(bb.remaining())
                bb.get(cipherText)

                // Generate the AES key using your method (assuming it returns a SecretKey)
                val aesKey: SecretKey = CryptoUtils.getAESKey(
                    APIController.getInstance().PermitKey().toCharArray(),
                    salt
                ) ?: throw IllegalArgumentException("Failed to generate AES key")

                // Initialize the cipher for decryption
                val cipher = Cipher.getInstance(ENCRYPT_ALGO)
                cipher.init(Cipher.DECRYPT_MODE, aesKey, GCMParameterSpec(TAG_LENGTH_BIT, iv))

                // Perform the decryption
                val plainText = cipher.doFinal(cipherText)

                // Log and return the plaintext
                val plainTextStr = String(plainText, Charsets.UTF_8)
                println("PlainText: $plainTextStr")
                return plainTextStr
            } catch (e: Exception) {
                e.printStackTrace()
            }
            return null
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

        fun decrypt2(cText: String, base64Key: String): String? {
            try {
                // Decode the provided Base64 key
                val decodedKey = Base64.getDecoder().decode(base64Key)
                val aesKey = SecretKeySpec(decodedKey, 0, decodedKey.size, "AES")

                // Base64 decode the encrypted text
                val decode: ByteArray = Base64.getDecoder().decode(cText.toByteArray(Charsets.UTF_8))
                val bb: ByteBuffer = ByteBuffer.wrap(decode)

                // Define constants (adjust if necessary)
                val IV_LENGTH_BYTE = 12  // Adjust based on your encryption setup
                val SALT_LENGTH_BYTE = 16 // Adjust based on your encryption setup
                val TAG_LENGTH_BIT = 128
                val ENCRYPT_ALGO = "AES/GCM/NoPadding"

                // Extract the IV
                val iv = ByteArray(IV_LENGTH_BYTE)
                bb.get(iv)

                // Extract the salt
                val salt = ByteArray(SALT_LENGTH_BYTE)
                bb.get(salt)

                // Extract the ciphertext
                val cipherText = ByteArray(bb.remaining())
                bb.get(cipherText)

                // Debugging: Log extracted values
                println("IV (Base64): ${Base64.getEncoder().encodeToString(iv)}")
                println("Salt (Base64): ${Base64.getEncoder().encodeToString(salt)}")
                println("Ciphertext (Base64): ${Base64.getEncoder().encodeToString(cipherText)}")

                // Initialize the cipher for decryption
                val cipher = Cipher.getInstance(ENCRYPT_ALGO)
                cipher.init(Cipher.DECRYPT_MODE, aesKey, GCMParameterSpec(TAG_LENGTH_BIT, iv))

                // Perform the decryption
                val plainText = cipher.doFinal(cipherText)

                // Convert to string and return
                val plainTextStr = String(plainText, Charsets.UTF_8)
                println("PlainText: $plainTextStr")
                return plainTextStr
            } catch (e: Exception) {
                // Log the exception
                e.printStackTrace()
            }
            return null
        }


    }
}