package com.nic.mparivahan.FetchChallanLog.FetchChallanAssets

import android.util.Log
import org.json.JSONObject

class FetchChallanUtils {
    companion object {

        fun cllnReq(
                CtzId: Long,
                echlogStatus: Boolean
        ): JSONObject {

            val json = JSONObject()

            json.put("echlogCtzId", CtzId)
            json.put("echlogStatus", echlogStatus)

            val echallan = JSONObject()

            echallan.put("Echallan", json)

           // Log.d("Echallan", echallan.toString())

            return echallan
        }



        fun DltRequestParam(
            recordID: Long,
            logStatus: Boolean
        ): JSONObject {

            val json = JSONObject()

            json.put("echlogRecordId", recordID)
            json.put("echlogStatus", logStatus)

            val echallan = JSONObject()

            echallan.put("Echallan", json)

          //  Log.d("dltReq", echallan.toString())

            return echallan
        }



    }
}