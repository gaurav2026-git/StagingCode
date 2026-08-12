package com.nic.mparivahan.Dashboard.EnabledServices.UtilClass

import android.util.Log
import org.json.JSONArray
import org.json.JSONObject

class ESUtilFields {

    companion object {

        fun enableServiceRequest(servStateCd: String): JSONObject {

            val enableService = JSONObject()

            enableService.put("servModule", "S4")
            enableService.put("servStateCd", servStateCd)
            enableService.put("servStatus", 1)
            enableService.put("servAndroid", true)


            val enableServiceHead = JSONObject()
            enableServiceHead.put("mparEnabledService", enableService)

          //  Log.d("enableServiceRequest", enableServiceHead.toString())

            return enableServiceHead
        }

        fun enableServiceRequestVahan(servStateCd: String): JSONObject {

            val enableService = JSONObject()

            enableService.put("servModule", "V4")
            enableService.put("servStateCd", servStateCd)
            enableService.put("servStatus", 1)
            enableService.put("servAndroid", true)


            val enableServiceHead = JSONObject()
            enableServiceHead.put("mparEnabledService", enableService)

        //    Log.d("enableServiceRequest", enableServiceHead.toString())

            return enableServiceHead
        }

        fun enableServiceRequestChallan(servStateCd: String): JSONObject {

            val enableService = JSONObject()
            enableService.put("servModule", "E4")
            enableService.put("servStateCd", servStateCd)
            enableService.put("servStatus", 1)
            enableService.put("servAndroid", true)
            val enableServiceHead = JSONObject()
            enableServiceHead.put("mparEnabledService", enableService)
            return enableServiceHead
        }

        fun enableServiceRequestNotice(servStateCd: String): JSONObject {

            val enableService = JSONObject()
            enableService.put("servModule", "N4")
            enableService.put("servStateCd", servStateCd)
            enableService.put("servStatus", 1)
            enableService.put("servAndroid", true)
            val enableServiceHead = JSONObject()
            enableServiceHead.put("mparEnabledService", enableService)
            return enableServiceHead
        }



    }
}