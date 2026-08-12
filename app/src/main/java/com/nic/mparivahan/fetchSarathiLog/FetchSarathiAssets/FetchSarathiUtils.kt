package com.nic.mparivahan.fetchSarathiLog.FetchSarathiAssets

import android.util.Log
import org.json.JSONObject

class FetchSarathiUtils {
    companion object {

        fun getRequestParam(
            CtzId: Int,
            sarlogStatus: Boolean
        ): JSONObject {

            val json = JSONObject()

            json.put("sarlogCtzId", CtzId)
            json.put("sarlogStatus", sarlogStatus)

            val sarathiLog = JSONObject()

            sarathiLog.put("sarathiLog", json)

            Log.d("fetchSarthiReq", sarathiLog.toString())

            return sarathiLog
        }

        fun DltSarRequestParam(
            sRecordId: Int,
            sStatus: Boolean
        ): JSONObject {

            val json = JSONObject()

            json.put("sarlogRecordId", sRecordId)
            json.put("sarlogStatus", sStatus)

            val sarathiLog = JSONObject()

            sarathiLog.put("sarathiLog", json)

            Log.d("dltSarLogReq", sarathiLog.toString())

            return sarathiLog
        }

    }

}