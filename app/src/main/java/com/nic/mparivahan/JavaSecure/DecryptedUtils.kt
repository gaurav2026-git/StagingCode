package com.nic.mparivahan.JavaSecure

import android.util.Log
import com.nic.mparivahan.Security.SecurityNexGen
import java.util.*

class DecryptedUtils
{
    companion object
    {

        fun getDecResult(currentTime:String,data:String):String
        {
            var decryptedString: String =
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    SecurityNexGen.decryptWithAES(
                        currentTime,
                        String(Base64.getDecoder().decode(data))
                    ).toString()
                } else {
                    SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(data, android.util.Base64.DEFAULT))).toString()
                }

           // Log.e("Log --> ",decryptedString)
            return decryptedString
        }
    }
}