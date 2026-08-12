package com.nic.mparivahan.VahanServices.AadharFaceVerification

import LogHelper
import android.annotation.SuppressLint
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import okhttp3.ResponseBody
import org.json.JSONException
import org.json.XML
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AadharFaceViewModal constructor(private val repository: AadharFaceRespository) : ViewModel() {

    val faceSuccessResponse = MutableLiveData<AadharFaceSuccessResponseModal>()
    val faceErrorResponse = MutableLiveData<String>()

    @SuppressLint("NewApi")
    fun doAadhaarRequest(
        aadhaar_no: String,
        pidDataValue: String,
        pidDataType: String,
        hmac: String,
        sKey:
        String,
        sKeyCiNumber: String,
        respErrorCode: String,
        respErrorInfo: String,
        respFcount: String,
        respFType: String,
        respiCount: String,
        respiType: String,
        respPCount: String,
        respPType: String,
        respNmPoints: String,
        respQScore: String,
        deviceInfo: String,
        deviceInfoRdsId: String,
        deviceInfoRdsVer: String,
        deviceInfoDpId: String,
        deviceInfoDc: String,
        deviceInfoMi: String,
        deviceInfoMc: String,
        txnId: String,
        txnStatus: String,
        responseCode: String
    ) {


        val xml: String = "<doAadhaarRequest>\n" +
                "    <aadhaar_no>" + aadhaar_no + "</aadhaar_no>\n" +
                "    <pidDataValue>" + pidDataValue + "</pidDataValue>\n" +
                "    <pidDataType>" + pidDataType + "</pidDataType>\n" +
                "    <hmac>" + hmac + "</hmac>\n" +
                "    <sKey>" + sKey + "</sKey>\n" +
                "    <sKeyCiNumber>" + sKeyCiNumber + "</sKeyCiNumber>\n" +
                "    <respErrorCode>" + respErrorCode + "</respErrorCode>\n" +
                "    <respErrorInfo>" + respErrorInfo + "</respErrorInfo>\n" +
                "    <respFcount>" + respFcount + "</respFcount>\n" +
                "    <respFType>" + respFType + "</respFType>\n" +
                "    <respiCount>" + respiCount + "</respiCount>\n" +
                "    <respiType>" + respiType + "</respiType>\n" +
                "    <respPCount>" + respPCount + "</respPCount>\n" +
                "    <respPType>" + respPType + "</respPType>\n" +
                "    <respNmPoints>" + respNmPoints + "</respNmPoints>\n" +
                "    <respQScore>" + respQScore + "</respQScore>\n" +
                "    <deviceInfo>" + deviceInfo + "</deviceInfo>\n" +
                "    <deviceInfoRdsId>" + deviceInfoRdsId + "</deviceInfoRdsId>\n" +
                "    <deviceInfoRdsVer>" + deviceInfoRdsVer + "</deviceInfoRdsVer>\n" +
                "    <deviceInfoDpId>" + deviceInfoDpId + "</deviceInfoDpId>\n" +
                "    <deviceInfoDc>" + deviceInfoDc + "</deviceInfoDc>\n" +
                "    <deviceInfoMi>" + deviceInfoMi + "</deviceInfoMi>\n" +
                "    <deviceInfoMc>" + deviceInfoMc + "</deviceInfoMc>\n" +
                "    <txnId>" + txnId + "</txnId>\n" +
                "    <txnStatus>" + txnStatus + "</txnStatus>\n" +
                "    <responseCode>" + responseCode + "</responseCode>\n" +
                "    <isAuth>" + false + "</isAuth>\n" +
                "    <isDemo>" + false + "</isDemo>\n" +
                "    <isEkyc>" + false + "</isEkyc>\n" +
                "    <isFaceAuth>" + true + "</isFaceAuth>\n" +
                "    <isOTP>" + true + "</isOTP>\n" +
                "    <portal_cd>" + "NGP" + "</portal_cd>\n" +
                "</doAadhaarRequest>"

        Log.e("request_value", xml.toString())
        LogHelper.appendLogForXML("api_logs.txt", "Request", xml.toString())

        val requestBody: RequestBody = RequestBody.create("text/xml".toMediaTypeOrNull(), xml)
        val res = repository.generateAadharResponse(requestBody)
        res.enqueue(object : Callback<ResponseBody> {

            @SuppressLint("NewApi")
            override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>?) {
                try {
                    if (response != null && response.isSuccessful) {
                        val result1 = response.body()?.string() ?: ""
                        LogHelper.appendLogForXML("api_logs.txt", "onResponse", result1)
                        // ...parse your XML like before

                        //val result = sb.toString()
                        Log.e("API_RESULT", result1)

                        if (result1.isBlank()) {
                            Log.d("E", result1)
                            faceErrorResponse.postValue("Service unavailable, please try after sometime." + result1)
                            return
                        }

                        // Try XML to JSON
                        val jsonObj = try {
                            XML.toJSONObject(result1)
                        } catch (e: JSONException) {
                            Log.e("JSON_ERROR", "Invalid XML/JSON: ${e.message}", e)
                            faceErrorResponse.postValue("Service unavailable, please try after sometime")
                            return
                        }

                        Log.d("API_JSON", jsonObj.toString())

                        val gson = Gson()
                        val aadhaarResponse = try {
                            gson.fromJson(
                                jsonObj.toString(),
                                AadharFaceSuccessResponseModal::class.java
                            )
                        } catch (e: Exception) {
                            Log.e("GSON_ERROR", "Parsing error: ${e.message}", e)
                            faceErrorResponse.postValue("Server error: ${e.message}")
                            return
                        }

                        faceSuccessResponse.postValue(aadhaarResponse)
                    } else {
                        val errorMsg = "Server error: ${response?.code()} - ${response?.message()}"
                        Log.e("Else error", errorMsg)
                        LogHelper.appendLogForXML("api_logs.txt", "onResponse", errorMsg)
                        faceErrorResponse.postValue(errorMsg)
                    }
                } catch (e: Exception) {
                    Log.e("Catch", e.toString())
                    faceErrorResponse.postValue("Service unavailable, please try after sometime")
                    LogHelper.appendLogForXML("api_logs.txt", "onResponse Exception", e.toString())
                    e.printStackTrace()
                }
            }

            @SuppressLint("NewApi")
            override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                val errorMsg = "Failure: ${t.localizedMessage ?: "Unknown error"}"
                LogHelper.appendLogForXML("api_logs.txt", "onFailure", errorMsg)
                Log.e("API_FAILURE", errorMsg, t)
                faceErrorResponse.postValue(errorMsg)
            }

        })
    }

   /* @SuppressLint("NewApi")
    fun doAadhaarRequest(
        aadhaar_no: String,
        pidDataValue: String,
        pidDataType: String,
        hmac: String,
        sKey:
        String,
        sKeyCiNumber: String,
        respErrorCode: String,
        respErrorInfo: String,
        respFcount: String,
        respFType: String,
        respiCount: String,
        respiType: String,
        respPCount: String,
        respPType: String,
        respNmPoints: String,
        respQScore: String,
        deviceInfo: String,
        deviceInfoRdsId: String,
        deviceInfoRdsVer: String,
        deviceInfoDpId: String,
        deviceInfoDc: String,
        deviceInfoMi: String,
        deviceInfoMc: String,
        txnId: String,
        txnStatus: String,
        responseCode: String
    ) {


        val xml: String =
            //"<doAadhaarRequest>\n" +
            "    <aadhaar_no>" + aadhaar_no + "</aadhaar_no>\n" +
                    "    <pidDataValue>" + pidDataValue + "</pidDataValue>\n" +
                    "    <pidDataType>" + pidDataType + "</pidDataType>\n" +
                    "    <hmac>" + hmac + "</hmac>\n" +
                    "    <sKey>" + sKey + "</sKey>\n" +
                    "    <sKeyCiNumber>" + sKeyCiNumber + "</sKeyCiNumber>\n" +
                    "    <respErrorCode>" + respErrorCode + "</respErrorCode>\n" +
                    "    <respErrorInfo>" + respErrorInfo + "</respErrorInfo>\n" +
                    "    <respFcount>" + respFcount + "</respFcount>\n" +
                    "    <respFType>" + respFType + "</respFType>\n" +
                    "    <respiCount>" + respiCount + "</respiCount>\n" +
                    "    <respiType>" + respiType + "</respiType>\n" +
                    "    <respPCount>" + respPCount + "</respPCount>\n" +
                    "    <respPType>" + respPType + "</respPType>\n" +
                    "    <respNmPoints>" + respNmPoints + "</respNmPoints>\n" +
                    "    <respQScore>" + respQScore + "</respQScore>\n" +
                    "    <deviceInfo>" + deviceInfo + "</deviceInfo>\n" +
                    "    <deviceInfoRdsId>" + deviceInfoRdsId + "</deviceInfoRdsId>\n" +
                    "    <deviceInfoRdsVer>" + deviceInfoRdsVer + "</deviceInfoRdsVer>\n" +
                    "    <deviceInfoDpId>" + deviceInfoDpId + "</deviceInfoDpId>\n" +
                    "    <deviceInfoDc>" + deviceInfoDc + "</deviceInfoDc>\n" +
                    "    <deviceInfoMi>" + deviceInfoMi + "</deviceInfoMi>\n" +
                    "    <deviceInfoMc>" + deviceInfoMc + "</deviceInfoMc>\n" +
                    "    <txnId>" + txnId + "</txnId>\n" +
                    "    <txnStatus>" + txnStatus + "</txnStatus>\n" +
                    "    <responseCode>" + responseCode + "</responseCode>\n" +
                    "    <isAuth>" + false + "</isAuth>\n" +
                    "    <isDemo>" + false + "</isDemo>\n" +
                    "    <isEkyc>" + false + "</isEkyc>\n" +
                    "    <isFaceAuth>" + true + "</isFaceAuth>\n" +
                    "    <isOTP>" + true + "</isOTP>\n" +
                    "    <portal_cd>" + "NGP" + "</portal_cd>"
        //+"</doAadhaarRequest>"

        Log.e("request_value", xml.toString())
        LogHelper.appendLogForXML("api_logs.txt", "Request", xml.toString())

        var currentTime: String = System.currentTimeMillis().toString()
        *//*
                val requestBody: RequestBody = RequestBody.create(
                    "application/json".toMediaTypeOrNull(),xml
                )
        *//*

        val requestBody: RequestBody = RequestBody.create("text/xml".toMediaTypeOrNull(), xml)

        val res = repository.generateAadharResponse(requestBody, currentTime)


        res.enqueue(object : Callback<SecurityModle> {

            @SuppressLint("NewApi")
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>?) {
                try {
                    if (response != null && response.isSuccessful) {

                        val res = response?.body()
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)

                        Log.e("API_RESULT", decryptedString)

                        val gson = Gson()

                        val eKycResponse: AadharFaceSuccessResponseModal =
                            gson.fromJson(decryptedString, AadharFaceSuccessResponseModal::class.java)
                        faceSuccessResponse.postValue(eKycResponse!!)

                        *//*
                                                val result1 = response.body()?.string() ?: ""
                                                LogHelper.appendLogForXML("api_logs.txt", "onResponse", result1)

                                                //val result = sb.toString()
                                                Log.e("API_RESULT", result1)

                                                if (result1.isBlank()) {
                                                    Log.d("E", result1)
                                                    faceErrorResponse.postValue("Service unavailable, please try after sometime." + result1)
                                                    return
                                                }

                                                // Try XML to JSON
                                                val jsonObj = try {
                                                    XML.toJSONObject(result1)
                                                } catch (e: JSONException) {
                                                    Log.e("JSON_ERROR", "Invalid XML/JSON: ${e.message}", e)
                                                    faceErrorResponse.postValue("Service unavailable, please try after sometime")
                                                    return
                                                }

                                                Log.d("API_JSON", jsonObj.toString())
                        *//*

//                        val gson = Gson()
//                        val aadhaarResponse = try {
//                            gson.fromJson(
//                                jsonObj.toString(),
//                                AadharFaceSuccessResponseModal::class.java
//                            )
//                        } catch (e: Exception) {
//                            Log.e("GSON_ERROR", "Parsing error: ${e.message}", e)
//                            faceErrorResponse.postValue("Server error: ${e.message}")
//                            return
//                        }

//                        faceSuccessResponse.postValue(aadhaarResponse)
                    } else {
                        val errorMsg = "Server error: ${response?.code()} - ${response?.message()}"
                        Log.e("Else error", errorMsg)
                        LogHelper.appendLogForXML("api_logs.txt", "onResponse", errorMsg)
                        faceErrorResponse.postValue(errorMsg)
                    }
                } catch (e: Exception) {
                    Log.e("Catch", e.toString())
                    faceErrorResponse.postValue("Service unavailable, please try after sometime")
                    LogHelper.appendLogForXML("api_logs.txt", "onResponse Exception", e.toString())
                    e.printStackTrace()
                }
            }

            @SuppressLint("NewApi")
            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                val errorMsg = "Failure: ${t.localizedMessage ?: "Unknown error"}"
                LogHelper.appendLogForXML("api_logs.txt", "onFailure", errorMsg)
                Log.e("API_FAILURE", errorMsg, t)
                faceErrorResponse.postValue(errorMsg)
            }

        })
    }*/
}