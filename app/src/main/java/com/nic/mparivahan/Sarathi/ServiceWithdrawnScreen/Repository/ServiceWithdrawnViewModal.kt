package com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import com.nic.mparivahan.Account.Model.OtpVerifyResult
import com.nic.mparivahan.Account.Model.ResendOtp
import com.nic.mparivahan.Account.Model.SendOtpResult
import com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal.AppliedServiceListModal
import com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal.CheckApplicationEligibilityModal
import com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal.ReasonModal
import com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal.ValidateWithDrawanServiceModal
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.utilities.DlServicesUtilFields
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class ServiceWithdrawnViewModal constructor(private val repository: ServiceWithdrawnRepository) : ViewModel() {

    val checkEligibility = MutableLiveData<CheckApplicationEligibilityModal>()
    val getSendOtpResponse = MutableLiveData<SendOtpResult>()
    val getresendotpResponse = MutableLiveData<ResendOtp>()
    val getresendotpError = MutableLiveData<String>()

    val otpverifyResult = MutableLiveData<OtpVerifyResult>()
    val appliedServiceList = MutableLiveData<AppliedServiceListModal>()
    val validateServiceResponse = MutableLiveData<ValidateWithDrawanServiceModal>()
    val submitWithDrawnResponse = MutableLiveData<ValidateWithDrawanServiceModal>()
    val reasonList = MutableLiveData<ReasonModal>()
    val errorM= MutableLiveData<String>()

    /*fun getApplicationDetails(applNo: String, dob: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getEditInfoParams(applNo, dob).toString()
        )
        val response = repository.checkApplicationDetails(requestBody)
        response.enqueue(object : Callback<CheckApplicationEligibilityModal>{
            override fun onResponse(
                call: Call<CheckApplicationEligibilityModal>,
                response: Response<CheckApplicationEligibilityModal>
            ) {
                try {
                    checkEligibility.postValue(response.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<CheckApplicationEligibilityModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }*/

    fun getSendOtpResult(mobile_no: String, smsId: String) {

        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.sendOtp(mobile_no, smsId).toString()
        )

        val res = repository.getSendOtpRes(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    val res = response?.body()
                    val decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    //   Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mRequest: SendOtpResult =
                        gson.fromJson(
                            decryptedString.toString(),
                            SendOtpResult::class.java
                        )
                    getSendOtpResponse.postValue(mRequest)
                } catch (ERROR: java.lang.Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue(t?.message)
            }
        })
    }

    fun getOtpResend(smsId: String) {
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.getResendOtpRequest(smsId).toString()
        )
        val res = repository.getResendOtp(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

                    val res = response?.body()
                    val decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    //      Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mRequest: ResendOtp =
                        gson.fromJson(
                            decryptedString.toString(),
                            ResendOtp::class.java
                        )
                    getresendotpResponse.postValue(mRequest)
                } catch (ERROR: java.lang.Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getresendotpError.postValue(t?.message)
            }
        })
    }

    fun otpVerification(otp: String, otpid: String) {
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.otpVerifyRequest(otp, otpid).toString()
        )
        val res = repository.verifyOtpDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    val res = response?.body()
                    val decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    //    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mOtpVerifyResult: OtpVerifyResult =
                        gson.fromJson(
                            decryptedString.toString(),
                            OtpVerifyResult::class.java
                        )

                    otpverifyResult.postValue(mOtpVerifyResult)
                } catch (error: Error) {
                    errorM.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue(t?.message)
            }
        })
    }

    /*fun getAppliedListOfService(applNo: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getAppliedServiceParams(applNo).toString()
        )
        val response = repository.getAppliedServiceList(requestBody)
        response.enqueue(object : Callback<AppliedServiceListModal> {
            override fun onResponse(
                call: Call<AppliedServiceListModal>,
                response: Response<AppliedServiceListModal>
            ) {
                try {
                    appliedServiceList.postValue(response.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<AppliedServiceListModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun getReasonList(){
        val request = repository.getReasonData()
        request.enqueue(object : Callback<ReasonModal>{
            override fun onResponse(call: Call<ReasonModal>, response: Response<ReasonModal>) {
                try {
                    reasonList.postValue(response.body())
                }catch (err: Exception){
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<ReasonModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun validateSelectedWithdrawn(validateService: String, applNo: String, selectedList: JsonElement){
        val jsonObject = JsonObject()
        jsonObject.addProperty("applicationNumber", applNo)
        jsonObject.addProperty("agentId", "mparivahanDL")
        jsonObject.addProperty("agentIpAddress", "10.26.61.108")
        jsonObject.addProperty("agentServiceName", "sarathiservice")
        jsonObject.addProperty("agentPwd", "1A010F7286F6562342A022AD23B21EE9")
        jsonObject.addProperty("validateService", validateService)
        jsonObject.add("selectedListOfServices", selectedList)

        val request = repository.checkSelectedWithDrawnService(jsonObject)
        request.enqueue(object : Callback<ValidateWithDrawanServiceModal>{
            override fun onResponse(
                call: Call<ValidateWithDrawanServiceModal>,
                response: Response<ValidateWithDrawanServiceModal>
            ) {
                try {
                    validateServiceResponse.postValue(response.body())
                }catch (err: Exception){
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<ValidateWithDrawanServiceModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun submitWithDrawn(validateService: String, applNo: String, selectedList: JsonElement){
        val jsonObject = JsonObject()
        jsonObject.addProperty("applicationNumber", applNo)
        jsonObject.addProperty("agentId", "mparivahanDL")
        jsonObject.addProperty("agentIpAddress", "10.26.61.108")
        jsonObject.addProperty("agentServiceName", "sarathiservice")
        jsonObject.addProperty("agentPwd", "1A010F7286F6562342A022AD23B21EE9")
        jsonObject.add("selectedListOfServices", selectedList)
        jsonObject.addProperty("validateService", validateService)

        val request = repository.finalSubmitWithDrawn(jsonObject)
        request.enqueue(object : Callback<ValidateWithDrawanServiceModal>{
            override fun onResponse(
                call: Call<ValidateWithDrawanServiceModal>,
                response: Response<ValidateWithDrawanServiceModal>
            ) {
                try {
                    submitWithDrawnResponse.postValue(response.body())
                }catch (err: Exception){
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<ValidateWithDrawanServiceModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }*/
    fun getEditInfoParams(applNo: String, dob: String): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("applicationNumber", applNo)
            obj.put("dateOfBirth", dob)
            obj.put("agentId", "mparivahanDL")
            obj.put("agentIpAddress", "10.26.61.108")
            obj.put("agentServiceName", "sarathiservice")
            obj.put("agentPwd", "1A010F7286F6562342A022AD23B21EE9")

            return obj
        }catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }

    fun getAppliedServiceParams(applNo: String): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("applicationNumber", applNo)
            obj.put("agentId", "mparivahanDL")
            obj.put("agentIpAddress", "10.26.61.108")
            obj.put("agentServiceName", "sarathiservice")
            obj.put("agentPwd", "1A010F7286F6562342A022AD23B21EE9")
            return obj
        }catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }

    //For Napix Api

    fun getApplicationDetails(applNo: String, dob: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getEditInfoParams(applNo, dob).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.checkApplicationDetails(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle>{
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response.body()
                    val decryptedString =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res?.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val checkApplicationEligibilityResponse: CheckApplicationEligibilityModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            CheckApplicationEligibilityModal::class.java
                        )

                    //Log.d("response", response?.body().toString())
                    checkEligibility.postValue(checkApplicationEligibilityResponse)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun getAppliedListOfService(applNo: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getAppliedServiceParams(applNo).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getAppliedServiceList(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response.body()
                    val decryptedString =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res?.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val appliedServiceListResponse: AppliedServiceListModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            AppliedServiceListModal::class.java
                        )

                    //Log.d("response", response?.body().toString())
                    appliedServiceList.postValue(appliedServiceListResponse)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun getReasonList(){
        val currentTime = System.currentTimeMillis().toString()
        val request = repository.getReasonData(JsonObject(), currentTime)
        request.enqueue(object : Callback<SecurityModle>{
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {
                try {
                    val res = response.body()
                    val decryptedString =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res?.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val reasonListResponse: ReasonModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            ReasonModal::class.java
                        )

                    //Log.d("response", response?.body().toString())
                    reasonList.postValue(reasonListResponse)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun validateSelectedWithdrawn(validateService: String, applNo: String, selectedList: JsonElement){
        val jsonObject = JsonObject()
        jsonObject.addProperty("applicationNumber", applNo)
        jsonObject.addProperty("agentId", "mparivahanDL")
        jsonObject.addProperty("agentIpAddress", "10.26.61.108")
        jsonObject.addProperty("agentServiceName", "sarathiservice")
        jsonObject.addProperty("agentPwd", "1A010F7286F6562342A022AD23B21EE9")
        jsonObject.addProperty("validateService", validateService)
        jsonObject.add("selectedListOfServices", selectedList)
        val currentTime = System.currentTimeMillis().toString()
        val request = repository.checkSelectedWithDrawnService(jsonObject, currentTime)
        request.enqueue(object : Callback<SecurityModle>{
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response.body()
                    val decryptedString =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res?.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val validateServiceRes: ValidateWithDrawanServiceModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            ValidateWithDrawanServiceModal::class.java
                        )

                    //Log.d("response", response?.body().toString())
                    validateServiceResponse.postValue(validateServiceRes)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun submitWithDrawn(validateService: String, applNo: String, selectedList: JsonElement){
        val jsonObject = JsonObject()
        jsonObject.addProperty("applicationNumber", applNo)
        jsonObject.addProperty("agentId", "mparivahanDL")
        jsonObject.addProperty("agentIpAddress", "10.26.61.108")
        jsonObject.addProperty("agentServiceName", "sarathiservice")
        jsonObject.addProperty("agentPwd", "1A010F7286F6562342A022AD23B21EE9")
        jsonObject.add("selectedListOfServices", selectedList)
        jsonObject.addProperty("validateService", validateService)
        val currentTime = System.currentTimeMillis().toString()
        val request = repository.finalSubmitWithDrawn(jsonObject, currentTime)
        request.enqueue(object : Callback<SecurityModle>{
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response.body()
                    val decryptedString =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res?.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val validateServiceRes: ValidateWithDrawanServiceModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            ValidateWithDrawanServiceModal::class.java
                        )

                    //Log.d("response", response?.body().toString())
                    submitWithDrawnResponse.postValue(validateServiceRes)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }


}