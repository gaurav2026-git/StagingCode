package com.nic.mparivahan.PushNoti

import android.util.Log
import org.json.JSONObject

class PushUtils {

    companion object {

        fun pushUtilsFun(
            pshnoId: Long
        ): JSONObject {

            val json = JSONObject()

            json.put("pshnotCtzId", pshnoId)
            json.put("pshnotStatus", 1)

            val pushNotification = JSONObject()
            pushNotification.put("pushNotification", json)

//            Log.d("pushNotification", json.toString())

            return pushNotification

        }

        fun dltpushUtilsFun(
            pshnoId: Long
        ): JSONObject {

            val json = JSONObject()

            json.put("pshnotId", pshnoId)
            json.put("pshnotStatus", 0)

            val pushNotification = JSONObject()
            pushNotification.put("pushNotification", json)

//            Log.d("pushNotification", json.toString())

            return pushNotification

        }

    }
}