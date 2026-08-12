package com.nic.mparivahan.Sarathithreeservices.repository

import android.util.Log
import com.nic.mparivahan.dlservices.lib.AES
import org.json.JSONObject

class GetAppliStatusRequest {

    companion object {
        fun getRequestParam(app_no: String, dob: String): JSONObject {
            val json = JSONObject()
            json.put("applicationNumber", app_no)
            json.put("dateOfBirth", dob)
            json.put("agentServiceName", "sarathiservice")
            json.put("agentId", "mobSARATHI")
            json.put("agentPwd", "657d1c758e2e95af0014e16f5109f933")
            json.put("agentIpAddress", "")

            return json
        }

        fun getAppStatusReq(app_no: String, dob: String): JSONObject {
            val json = JSONObject()
            json.put("applNumber", app_no)
            json.put("applDob", dob)
            /*val dlObj = JSONObject()
            dlObj.put("dlRequest", json)*/
            return json
        }

        fun getOtpRequest(mobile_number: String, smsId: String): JSONObject {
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

            Log.d("resend_otp", versionObj.toString())

            return versionObj;
        }

        fun otpVerifyRequest(sms_id: String, otp: String): JSONObject {
            val json = JSONObject()
            json.put("otpSmsId", sms_id.toInt())
            json.put("otpVal", otp)

            val versionObj = JSONObject()
            versionObj.put("smsOtp", json)

            Log.d("verify_otp", versionObj.toString())

            return versionObj;
        }

        fun getSlotPdfDownloadRequest(appNo: String, dob: String): JSONObject {
            val json = JSONObject()
            json.put("applNo", appNo)
            json.put("dob", dob)

//            val versionObj = JSONObject()
//            versionObj.put("sarathiReq", json)

            Log.d("Slot_Pdf", json.toString())

            return json;
        }

        fun getAppStatusReqParam(app_no: String, dob: String, random_key: String, random_key2: Int): JSONObject {

            val json = JSONObject()
            json.put("applNumber", app_no)
            json.put("dob", dob)

            val mRequestBody: String = json.toString()

            Log.d("check_requestBody ", mRequestBody)

            val enc_jsonBody = JSONObject()
            enc_jsonBody.put("requestBody", encrypted_body(mRequestBody, random_key))
            enc_jsonBody.put("param", encrypted_random_num(random_key2))

            Log.e("random_key", random_key)
            Log.e("random_key2", random_key2.toString())
            Log.d("enc_body", enc_jsonBody.toString())

            return enc_jsonBody;
        }

        fun getRandomIntegerBetweenRange(min: Double, max: Double): Int {
            val x = (Math.random() * (max - min + 1)).toInt() + min
            return x.toInt()
        }


        fun encrypted_body(request: String?, key: String?): String? {
            return request?.let { key?.let { it1 -> AES.encrypt(it, it1) } }
        }

        fun encrypted_random_num(random_number: Int): String {
            val key = "dlari$#@\$G#2033@"
            return AES.encrypt(Integer.toString(random_number), key)
        }

        fun Decript_body(request: String, key: String): String {
            //Log.e("Response_body", AES.decrypt(request, "dlari$#@${'$'}G#2033@"))
            val server_side_random_number: String = AES.decrypt(request, "dlari$#@${'$'}G#2033@")
            return server_side_random_number + key.substring(5)
        }

    }
}