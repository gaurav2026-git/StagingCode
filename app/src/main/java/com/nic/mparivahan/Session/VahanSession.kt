package com.nic.mparivahan.Session

import android.content.Context
import android.content.SharedPreferences

class VahanSession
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
        val PREF_NAME: String = "Vahan_Pagging"
        val name: String = "Service_Name"
        val code: String = "Service_Code"
        val txnNo: String = "txnNo"
        val isAppoinment: Boolean = false

    }

    fun savePage(name_service: String,code_service:String) {
        editor.putString(name, name_service)
        editor.putString(code, code_service)

        editor.commit()
    }

    fun saveAadhaarTraNo(tran_no: String?) {
        editor.putString(txnNo, tran_no)
        editor.commit()
    }

    fun getAadharTran():String
    {
        return pref.getString(txnNo," ")?.toString()!!
    }


    fun getPaging():String
    {
        return pref.getString(name,"")?.toString()!!
    }





    fun getCode():String
    {
        return pref.getString(code,"")?.toString()!!
    }
    fun saveAppoinment(appoinment: Boolean)
    {
        editor.putBoolean("isAppontment", appoinment)
        editor.commit()
    }

    fun getAppoinmentStatus():Boolean
    {
        return pref.getBoolean("isAppontment",false)
    }



    fun logoutUser() {

        // Clearing all user data from Shared Preferences
        editor.clear()
        editor.commit()

    }
}