package com.nic.mparivahan.dlservices.utilities

import android.util.Log
import com.nic.mparivahan.dlservices.lib.AES

import org.json.JSONObject

class DlServicesUtilFields {
    companion object {
        fun getRequestParam(dl: String, dob: String): JSONObject {
            val json = JSONObject()
            json.put("dlno", dl)
            json.put("dob", dob)
            val dlObj = JSONObject()
            dlObj.put("dlRequest", json)
            return dlObj
        }

        fun sendOtp(mobile_number: String, smsId: String): JSONObject {
            val json = JSONObject()
            json.put("smsCtzId", smsId.toLong())
            json.put("smsEvent", "DL_VRF")
            json.put("smsMobile", mobile_number)

            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)

            Log.d("sendOtp", versionObj.toString())

            return versionObj;
        }

        fun getResendOtpRequest(smsId: String): JSONObject {
            val json = JSONObject()
            json.put("smsId", smsId)
            val versionObj = JSONObject()
            versionObj.put("smsAlert", json)

            Log.d("resend_otp",versionObj.toString())

            return versionObj;
        }

        //for otp verfy request -->
        fun otpVerifyRequest(otp: String, otpid: String): JSONObject {
            val json = JSONObject()
            json.put("otpSmsId", otpid.toInt())
            json.put("otpVal", otp)

            val versionObj = JSONObject()
            versionObj.put("smsOtp", json)

            Log.d("verify_otp",versionObj.toString())

            return versionObj;
        }

        fun getLastEndorsedRTORequest(dlnumber: String, dob: String): JSONObject {

            val json = JSONObject()
            json.put("dlno", dlnumber)
            json.put("dob", dob)

            Log.d("getLastRTO_", json.toString())

            return json
        }

        fun getCustomStateReq(stCode: String): JSONObject {

            val json = JSONObject()
            json.put("stCode", stCode)

            Log.d("customState", json.toString())

            return json
        }

        //for otp verfy request -->
        fun dlEligibleRequest(
                dlNumber: String,
                dob: String,
                rtoCode: String,
                random_key: String
        ): JSONObject {


            val json = JSONObject()
            json.put("dlno", dlNumber)
            json.put("dob", dob)
            json.put("rtoCodeDLTr", rtoCode)
            json.put("applcatgDLserReq", "G")

/*
            val mRequestBody: String = json.toString()
            val enc_jsonBody = JSONObject()
            enc_jsonBody.put("requestBody", encripted_body(mRequestBody, random_key))
            enc_jsonBody.put("param", encripted_random_num(random_key1))

            Log.e("random_key", random_key.toString())
            Log.d("enc_checkEligiblity", enc_jsonBody.toString())
*/
            Log.d("checkEligiblity", json.toString())
            return json;
        }


        fun getRandomIntegerBetweenRange(min: Double, max: Double): Int {
            val x = (Math.random() * (max - min + 1)).toInt() + min
            return x.toInt()
        }

        fun generate_random_key(random_number: Int): String? {
            val key = "dlari$#@\$G#2033@"
            return key.substring(0, key.length - 5) + Integer.toString(random_number)
        }

        fun encripted_random_num(random_number: Int): String? {
            val key = "dlari$#@\$G#2033@"
            return AES.encrypt(Integer.toString(random_number), key)
        }


        fun encripted_body(request: String?, key: String?): String? {
            return request?.let { key?.let { it1 -> AES.encrypt(it, it1) } }
        }


        fun Decript_body(request: String, key: String): String {
            //Log.e("Response_body", AES.decrypt(request, "dlari$#@${'$'}G#2033@"))
            val server_side_random_number: String = AES.decrypt(request, "dlari$#@${'$'}G#2033@")
            return server_side_random_number + key.substring(5)
        }

        fun getCurrentState(): JSONObject {
            val json_state = JSONObject()

            json_state.put("isActive", 1)
            json_state.put("s4Enabled", 1)

            val mparState = JSONObject()
            mparState.put("mparState", json_state)

            Log.d("state_request", mparState.toString())

            return  mparState;
        }

        fun getCurrentRTO(selectState : String): JSONObject {
            val json_rto = JSONObject()

            json_rto.put("stCode", selectState)

            Log.d("state_request", json_rto.toString())

            return  json_rto;
        }

        fun getCurrentStateNew(): JSONObject {
            val json_state = JSONObject()


            json_state.put("agentId", "DelhTrans")
            json_state.put("agentPwd", "d9fe1613399b0883e4ecf3f710e18317")
            json_state.put("agentIpAddress", "164.100.161.142")
            json_state.put("agentServiceName", "sarathiservice")


            Log.d("state_request", json_state.toString())

            return  json_state;
        }


    }
}