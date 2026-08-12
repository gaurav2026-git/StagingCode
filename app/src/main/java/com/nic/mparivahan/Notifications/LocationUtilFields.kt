package com.nic.mparivahan.Notifications

import android.util.Log
import org.json.JSONObject

class LocationUtilFields {

    companion object {

        fun getLocationStatus(soscCtzId: Int, soscParam: String): JSONObject {
            val loc = JSONObject()
            loc.put("soscCtzId", soscCtzId.toInt())
            loc.put("soscParam", soscParam)

            return loc
        }
    }

}