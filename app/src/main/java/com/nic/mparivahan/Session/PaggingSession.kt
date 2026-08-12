package com.nic.mparivahan.Session

import android.content.Context
import android.content.SharedPreferences

class PaggingSession
{
        lateinit var pref: SharedPreferences
        lateinit var editor: SharedPreferences.Editor
        lateinit var con: Context
        var PRIVATE_MODE: Int = 0

        constructor(con: Context?)
        {
            if (con != null) {
                this.con = con
            }
            if (con != null) {
                pref = con.getSharedPreferences(PREF_NAME, PRIVATE_MODE)
            }
            editor = pref.edit()
        }

        companion object
        {
            val PREF_NAME: String = "NexGenPagging"
            val Page_Id: String = "PageId"
            val stat_Master: String = "StateMaster"
            val BloodMaster: String = "BloodMaster"
            val BannerMaster: String = "Banner"
            val Ingmp: String = "isngmp"


        }

    fun saveIngmp(ingmp: Int)
    {
        editor.putInt(Ingmp, ingmp)
        editor.commit()
    }
    fun getIngmp():Int
    {
        return pref.getInt(Ingmp, 1);
    }

    fun savePage(pagge: Int)
    {
        editor.putInt(Page_Id, pagge)
        editor.commit()
    }

    fun stateMaster(stateMaster: String)
    {
        editor.putString(stat_Master, stateMaster)
        editor.commit()
    }


    fun getStateMaster():String
    {
        return pref.getString(stat_Master, "0").toString();
    }

    fun saveBloodMaster(bloodMaster: String)
    {
        editor.putString(BloodMaster, bloodMaster)
        editor.commit()
    }


    fun getBloodMaster():String
    {
        return pref.getString(BloodMaster, "0").toString();
    }


    fun getPaging():Int
    {
        return pref.getInt(Page_Id, 0);
    }

    fun setBanner(stateMaster: String)
    {
        editor.putString(BannerMaster, stateMaster)
        editor.commit()
    }

    fun getBanner():String
    {
        return pref.getString(BannerMaster, "0").toString();
    }


    fun logoutUser() {

        // Clearing all user data from Shared Preferences
        editor.clear()
        editor.commit()

    }


}







