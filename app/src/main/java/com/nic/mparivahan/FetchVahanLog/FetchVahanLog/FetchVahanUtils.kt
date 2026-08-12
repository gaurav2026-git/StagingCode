package com.nic.mparivahan.FetchVahanLog.FetchVahanLog

import android.util.Log
import org.json.JSONObject

class FetchVahanUtils {

    companion object {

        fun getRequestParam(
                vahlogCtzId: Int,
                vahlogStatus: Boolean
        ): JSONObject {
            val json = JSONObject()
            json.put("vahlogCtzId", vahlogCtzId.toInt())
            json.put("vahlogStatus", vahlogStatus)
            val vahanLog = JSONObject()
            vahanLog.put("vahanLog", json)
            return vahanLog
        }

        fun getDltRequestParam(
                vahlogCtzId: Int,
                vahlogStatus: Boolean
        ): JSONObject {

            val json = JSONObject()
            json.put("vahlogRecordId", vahlogCtzId.toInt())
            json.put("vahlogStatus", vahlogStatus)
            val vahanLog = JSONObject()
            vahanLog.put("vahanLog", json)
            return vahanLog
        }


        fun getLangListValUtils(langCode : String): JSONObject {
            val json = JSONObject()

            json.put("langVersion", "1.0")
            json.put("langCode", langCode)
            val version = JSONObject()
            version.put("mParLanguage", json)
            return version
        }




        fun getLangListUtils(): JSONObject {
            val json = JSONObject()
            json.put("versionOs", "Android")
            val version = JSONObject()
            version.put("version", json)
            return version
        }

        fun getLangListRequest(): JSONObject
        {
            val json = JSONObject()
            json.put("langActive", true)
            val version = JSONObject()
            version.put("mParLanguage", json)
            return version
        }
    }
}