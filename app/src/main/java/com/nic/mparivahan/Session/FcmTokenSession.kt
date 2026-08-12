package com.nic.mparivahan.Session

import android.content.Context
import android.content.Context.MODE_PRIVATE
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys

class FcmTokenSession {
    lateinit var pref: SharedPreferences
    lateinit var editor: SharedPreferences.Editor
    lateinit var con: Context


    constructor(con: Context?)
    {
        if (con != null)
        {
            this.con = con
        }
        if (con != null)
        {
           // val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)
           pref = con.getSharedPreferences(PREF_NAME,MODE_PRIVATE )

/*
            pref = EncryptedSharedPreferences.create(
                    PREF_NAME,
                    masterKeyAlias,
                    con,
                    EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                    EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )
*/

        }
        editor = pref.edit()
    }

    companion object
    {
        val PREF_NAME: String = "NexGenFcm"
        val FireBaseToken: String = "FireBaseToken"

    }

    fun saveDeviceToken(device: String)
    {
        editor.putString(FireBaseToken, device)
        editor.commit()
    }

    fun getDeviceToken():String
    {
        return pref.getString(FireBaseToken, "0").toString();
    }





}







