package com.nic.mparivahan.Sos

import android.util.Log
import org.json.JSONObject

class SosUtilis
{

    companion object
    {

        fun getParamForRelation(): JSONObject {
            val json = JSONObject()
            json.put("status", "1")
            return json
        }


        fun getReqParContatlist(citizenId: Long): JSONObject {
            val json = JSONObject()
            json.put("soscCtzId", citizenId)
            return json
        }


        fun getRequestParDeletContact(citizenId: String): JSONObject {
            val json = JSONObject()
            json.put("soscRecordId", citizenId.toLong())

            val json1 = JSONObject()
            json1.put("mparSosContact",json)

            return json1
        }



        fun getReqParForSaveContact(citizenId: Long,mobile:String,name:String,sosrelation:String): JSONObject
        {
            val json = JSONObject()
            json.put("soscCtzId", citizenId)
            json.put("soscMobile", mobile)
            json.put("soscName", name)
            json.put("soscRelation", sosrelation)

            val json1 = JSONObject()
            json1.put("mparSosContact",json)

           //    Log.e("Request Param-",json1.toString())
            return json1
        }


        fun gerRequestUpdate(record_id: Long,citizenId: Long,mobile:String,name:String,sosrelation:String): JSONObject
        {
            val json = JSONObject()
            json.put("soscRecordId", record_id)
            json.put("soscCtzId", citizenId)
            json.put("soscMobile", mobile)
            json.put("soscName", name)
            json.put("soscRelation", sosrelation)
            json.put("soscStatus", "1")

            val json1 = JSONObject()
            json1.put("mparSosContact",json)

          //  Log.e("Request Param-",json1.toString())
            return json1
        }


    }
}