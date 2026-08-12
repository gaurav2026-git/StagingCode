package com.nic.mparivahan.RC.RConstant

import android.os.Build
import androidx.annotation.RequiresApi
import java.security.NoSuchAlgorithmException
import java.security.SecureRandom
import java.security.spec.InvalidKeySpecException
import java.security.spec.KeySpec
import javax.crypto.SecretKey
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec
import javax.crypto.KeyGenerator;

class CryptoUtils
{
    companion object {


        fun getRandomNonce(numBytes: Int): ByteArray? {
            val nonce = ByteArray(numBytes)
            SecureRandom().nextBytes(nonce)
            return nonce
        }

        // AES secret key
        @RequiresApi(Build.VERSION_CODES.O)
        @Throws(NoSuchAlgorithmException::class)
        fun getAESKey(keysize: Int): SecretKey? {
            val keyGen: KeyGenerator = KeyGenerator.getInstance("AES")
            keyGen.init(keysize, SecureRandom.getInstanceStrong())
            return keyGen.generateKey()
        }

        // Password derived AES 256 bits secret key
        @Throws(
            NoSuchAlgorithmException::class,
            InvalidKeySpecException::class
        )
        fun getAESKey(password: CharArray?, salt: ByteArray?): SecretKey? {
            val factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
            val spec: KeySpec =
                PBEKeySpec(password, salt, 65536, 256)
            return SecretKeySpec(factory.generateSecret(spec).encoded, "AES")
        }

        fun hex(bytes: ByteArray): String {
            val result = StringBuilder()
            for (b in bytes) {
                result.append(String.format("%02x", b))
            }
            return result.toString()
        }


        fun hexWithBlockSize(bytes: ByteArray, blockSize: Int): String? {
            var blockSize = blockSize
            val hex = hex(bytes)

            // one hex = 2 chars
            blockSize = blockSize * 2
            val result: MutableList<String> = ArrayList()
            var index = 0
            while (index < hex.length) {
                result.add(hex.substring(index, Math.min(index + blockSize, hex.length)))
                index += blockSize
            }
            return result.toString()
        }
    }
}