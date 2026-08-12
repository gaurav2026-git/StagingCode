package com.nic.mparivahan.Session

import android.content.Context
import android.content.SharedPreferences

class ApiCallingTimer
{
        lateinit var pref: SharedPreferences
        lateinit var editor: SharedPreferences.Editor
        lateinit var con: Context
        var PRIVATE_MODE: Int = 0

        constructor(con: Context?)
        {
            if (con != null)
            {
                this.con = con
            }
            if (con != null)
            {
                pref = con.getSharedPreferences(PREF_NAME, PRIVATE_MODE)
            }
            editor = pref.edit()
        }

        companion object
        {
            val PREF_NAME: String = "NexGenTimer"
            val TimerDate: String = "TimerDate"
            val deviceDate: String = "DeviceDate"
            val imageTimer: String = "ImagerTimer"
            val langTimer: String = "LanguageTimer"


        }

    fun saveLangTimer(time: String)
    {
        editor.putString(langTimer, time)
        editor.commit()
    }

    fun getLangTimer():String
    {
        return pref.getString(langTimer, "0").toString();
    }



    fun saveTimer(time: String)
    {
        editor.putString(TimerDate, time)
        editor.commit()
    }

    fun getTimer():String
    {
        return pref.getString(TimerDate, "0").toString();
    }


    fun saveDeviceTimer(time: String) {
        editor.putString(deviceDate, time)
        editor.commit()
    }

    fun getDeviceTimer():String
    {
        return pref.getString(deviceDate, "0").toString();
    }



    fun saveImagerTimer(time: String)
    {
        editor.putString(imageTimer, time)
        editor.commit()
    }

    fun getImageTimer():String
    {
        return pref.getString(imageTimer, "0").toString();
    }


    fun logoutUser()
    {
        // Clearing all user data from Shared Preferences
        editor.clear()
        editor.commit()

    }


}







