package com.nic.mparivahan.Conts

import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.util.Log
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Dashboard.EnabledServices.CF300
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException


class AppSigChecker
{
    companion object
    {

        fun validSiggnature(
            applicationContext: Context
        ): Boolean {
            try {
                 CF300(applicationContext)
                val packageInfo = applicationContext.packageManager
                    .getPackageInfo(applicationContext.packageName, PackageManager.GET_SIGNATURES)
                for (signature in packageInfo.signatures!!)
                {
                    val currentSignature: String = getS(signature.toByteArray()).toString()
                    if (APIController.getInstance().sigToken == currentSignature)
                    {
                       // Log.e("CurrentSign --> ",currentSignature)
                        return true
                    }
                    else
                    {
                        (applicationContext as Activity).finish()
                    }
                }
            }
            catch (e: Exception)
            {
                e.printStackTrace()
            }
            return false
        }


        fun getS(sig: ByteArray?): String?
        {
            var digest: MessageDigest? = null
            try
            {
                digest = MessageDigest.getInstance("SHA256")
            }
            catch (e: NoSuchAlgorithmException)
            {
                e.printStackTrace()
            }
            digest!!.update(sig)
            val hashtext = digest.digest()
            return bytesToHex(hashtext)
        }

        fun bytesToHex(bytes: ByteArray): String? {
            val hexArray = charArrayOf(
                '0',
                '1',
                '2',
                '3',
                '4',
                '5',
                '6',
                '7',
                '8',
                '9',
                'A',
                'B',
                'C',
                'D',
                'E',
                'F'
            )
            val hexChars = CharArray(bytes.size * 2)
            var v: Int
            for (j in bytes.indices) {
                v = bytes[j].toInt() and 0xFF
                hexChars[j * 2] = hexArray[v ushr 4]
                hexChars[j * 2 + 1] = hexArray[v and 0x0F]
            }
         return String(hexChars)
        }


    }

}