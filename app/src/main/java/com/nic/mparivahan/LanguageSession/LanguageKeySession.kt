package com.nic.mparivahan.Session

import android.content.Context
import android.content.SharedPreferences

class LanguageKeySession(con: Context?) {

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var prefsEditor: SharedPreferences.Editor
    lateinit var context: Context
    init
    {
        if (con != null) {
            this.context = con
        }
        if (con != null) {
            sharedPreferences = con.getSharedPreferences("language_key", Context.MODE_PRIVATE)
        }

    }

    fun setPrefsData(prefsKey: String?, prefValue: String?)
    {
        prefsEditor = sharedPreferences.edit()
        prefsEditor.putString(prefsKey, prefValue)
        prefsEditor.apply()
    }

    fun setLangCode( prefValue: String?)
    {
        prefsEditor = sharedPreferences.edit()
        prefsEditor.putString("LangCode", prefValue)
        prefsEditor.apply()
    }

    fun getlangCode(): String?
    {
        return sharedPreferences.getString("LangCode", "english")
    }

    fun setTempLangCode( prefValue: String?)
    {
        prefsEditor = sharedPreferences.edit()
        prefsEditor.putString("TempLangCode", prefValue)
        prefsEditor.apply()
    }

    fun getTemplangCode(): String?
    {
        return sharedPreferences.getString("TempLangCode", "english")
    }

    fun getPrefsData(prefsKey: String?, defaultValue: String?): String?
    {
        return sharedPreferences.getString(prefsKey, defaultValue)
    }

    fun clearData() {
        sharedPreferences.edit()?.clear()?.apply()
    }
}