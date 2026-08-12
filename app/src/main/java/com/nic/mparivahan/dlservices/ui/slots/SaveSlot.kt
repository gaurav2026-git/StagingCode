package com.nic.mparivahan.dlservices.ui.slots

import android.util.Log
import com.nic.mparivahan.dlservices.lib.AES
import org.apache.commons.codec.binary.Base64
import javax.crypto.Cipher
import javax.crypto.spec.SecretKeySpec

object SaveSlot {

    fun getRandomIntegerBetweenRange(min: Double, max: Double): Int {
        val x = (Math.random() * (max - min + 1)).toInt() + min
        return x.toInt()
    }

    fun generate_random_key(random_number: Int): String {
        val key = "dlari$#@\$G#2033@"
        return key.substring(0, key.length - 5) + Integer.toString(random_number)
    }

    fun encripted_body(request: String, key: String): String? {
        return encrypt(request, key)
    }

    fun encripted_random_num(random_number: Int): String {
        val key = "dlari$#@\$G#2033@"
        return encrypt(Integer.toString(random_number), key)
    }

    fun encrypt(input: String, key: String): String {
        var crypted: ByteArray? = null
        try {
            val skey = SecretKeySpec(
                key.toByteArray(), "AES"
            )
            val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
            cipher.init(Cipher.ENCRYPT_MODE, skey)
            crypted = cipher.doFinal(input.toByteArray())
        } catch (e: java.lang.Exception) {
            println(e.toString())
        }
        return String(Base64.encodeBase64(crypted))
    }

    fun Decript_body(request: String, key: String): String {
        Log.d("Response_body", AES.decrypt(request, "dlari$#@\$G#2033@"))
        val server_side_random_number: String = AES.decrypt(request, "dlari$#@\$G#2033@")
        return server_side_random_number + key.substring(5)
    }



}