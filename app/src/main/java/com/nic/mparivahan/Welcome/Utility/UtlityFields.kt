package com.nic.mparivahan.Welcome.Utility

import android.util.Log
import com.nic.mparivahan.Welcome.Model.Version
import com.nic.mparivahan.Welcome.Model.VersionX
import org.json.JSONObject

class UtlityFields
{
    companion object
    {
        fun getRequestParam(): JSONObject
        {
            val json = JSONObject()
            json.put("versionOs", "Android")
            val versionObj = JSONObject()
            versionObj.put("version", json)

            Log.d("version", versionObj.toString())
            return  versionObj;

        }

        fun getResponse(response: String): Version
        {
            var version: Version?=null
            var statusCode:String
            var statusDesc:String
            var versionNo:Int
            var versionOs:String
            var versionDesc:String
            var versionUpdatedBy:String
            var versionMandate:Boolean

            val json = JSONObject(response.toString())
            if(json.isNull("statusCode")||json.isNull("version"))
            {
                 statusCode ="400";
                version =  Version(statusCode, "", null)

                return version!!;

            }
            else
            {
                val versionObj = json.getJSONObject("version")
                statusCode = json.getString("statusCode")
                statusDesc = json.getString("statusDesc")
                versionNo = versionObj.getInt("versionNo")
                versionOs = versionObj.getString("versionOs")
                versionDesc = versionObj.getString("versionDesc")
                versionUpdatedBy = versionObj.getString("versionUpdatedBy")
                versionMandate = versionObj.getBoolean("versionMandate")
                val versionx = VersionX(versionDesc,versionMandate,versionNo,versionOs,versionUpdatedBy)
                version = Version(statusCode, statusDesc, versionx)
                return  version;


            }
        }


    }
}