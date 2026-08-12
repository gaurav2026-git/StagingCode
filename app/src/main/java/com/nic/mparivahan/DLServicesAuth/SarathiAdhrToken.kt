package com.nic.mparivahan.DLServicesAuth

import android.content.Context
import android.util.Log
import com.nimbusds.jose.EncryptionMethod
import com.nimbusds.jose.JOSEException
import com.nimbusds.jose.JWEAlgorithm
import com.nimbusds.jose.JWEHeader
import com.nimbusds.jose.JWEObject
import com.nimbusds.jose.Payload
import com.nimbusds.jose.crypto.RSAEncrypter
import com.nimbusds.jwt.JWTClaimsSet
import java.io.BufferedInputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.ObjectInputStream
import java.math.BigInteger
import java.security.KeyFactory
import java.security.SecureRandom
import java.security.interfaces.RSAPublicKey
import java.security.spec.RSAPublicKeySpec
import java.util.Base64
import java.util.Date
import java.util.UUID
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

class SarathiAdhrToken {

        companion object {

            private var publicKey: RSAPublicKey? = null
            private val tokenValidity = "720" // in seconds
            private val serviceId = "sarEtrans25Ms"

            private fun readKeyFromFile(keyFilePath: String) {
                var objectInputStream: ObjectInputStream? = null
                try {
                    Log.d("readKeyFromFile", keyFilePath)
                    val inputStream = FileInputStream(keyFilePath)
                    objectInputStream = ObjectInputStream(BufferedInputStream(inputStream))

                    val modulus = objectInputStream.readObject() as BigInteger
                    val exponent = objectInputStream.readObject() as BigInteger

                    val keyFactory = KeyFactory.getInstance("RSA")
                    publicKey =  keyFactory.generatePublic(RSAPublicKeySpec(modulus, exponent)) as RSAPublicKey

                } catch (e: Exception) {
                    Log.e("readKeyFromFile", "Error: ${e.message}", e)
                } finally {
                    try {
                        objectInputStream?.close()
                    } catch (e: Exception) {
                        Log.e("readKeyFromFile", "Stream close error: ${e.message}")
                    }
                }
            }

            private fun encrypt(keyFilePath: String, claimsMap: HashMap<String, Any>, subject: String?): String {
                readKeyFromFile(keyFilePath)

                val now = Date()
                val exp = Date(now.time + tokenValidity.toLong() * 1000)
                val jti = UUID.randomUUID().toString()

                val jwtClaims = JWTClaimsSet.Builder()
                    .issuer(serviceId)
                    .subject(subject)
                    .expirationTime(exp)
                    .notBeforeTime(now)
                    .issueTime(now)
                    .jwtID(jti)
                    .build()

                claimsMap.putAll(jwtClaims.toJSONObject())

                val header = JWEHeader(JWEAlgorithm.RSA_OAEP_512, EncryptionMethod.A256GCM)
                val jwe = JWEObject(header, Payload(claimsMap))

                try {
                    val encrypter = RSAEncrypter(publicKey)
                    jwe.encrypt(encrypter)
                } catch (e: JOSEException) {
                    throw RuntimeException("Encryption failed", e)
                }

                return jwe.serialize()
            }

            fun generateToken(context: Context): String? {
                return try {
                    val fileName = "public.key"
                    val outFile = File(context.filesDir, fileName)

                    // Copy from assets to internal storage if not already present
                    if (!outFile.exists()) {
                        context.assets.open("keys/mparivahan/public.key").use { input ->
                            FileOutputStream(outFile).use { output ->
                                val buffer = ByteArray(1024)
                                var length: Int
                                while (input.read(buffer).also { length = it } > 0) {
                                    output.write(buffer, 0, length)
                                }
                            }
                        }
                    }

                    val claimsMap = HashMap<String, Any>()
                    claimsMap["USER"] = "mParivahan"

                    encrypt(outFile.absolutePath, claimsMap, null)
                } catch (e: Exception) {
                    e.printStackTrace()
                    null
                }
            }


            @Throws(Exception::class)
            fun encryptAadhaar(aadhaarNumber: String): String {
                val keyBytes = Base64.getDecoder().decode("mUI66/XQZ0KfpKwbfh3/LYcFTM1nnHl8kV0+PkD40fw=")
                val key = SecretKeySpec(keyBytes, "AES")

                val iv = ByteArray(16)
                SecureRandom().nextBytes(iv)

                val cipher = Cipher.getInstance("AES/GCM/NoPadding")
                val gcmSpec = GCMParameterSpec(128, iv)
                cipher.init(Cipher.ENCRYPT_MODE, key, gcmSpec)

                val plaintext = aadhaarNumber.toByteArray(Charsets.UTF_8)
                val cipherText = cipher.doFinal(plaintext)

                val encryptedData = ByteArray(iv.size + cipherText.size)
                System.arraycopy(iv, 0, encryptedData, 0, iv.size)
                System.arraycopy(cipherText, 0, encryptedData, iv.size, cipherText.size)

                return Base64.getEncoder().encodeToString(encryptedData)
            }
        }
}