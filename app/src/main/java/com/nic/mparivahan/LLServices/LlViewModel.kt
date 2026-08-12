package com.nic.mparivahan.LLServices

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.ClServices.Pojo.ServiceSubmitResponse
import com.nic.mparivahan.ClServices.Utils.ServiceUtils
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.LLServices.SubmitServiceAssets.ChangeAddressLlReq
import com.nic.mparivahan.LLServices.SubmitServiceAssets.ChangeOfNameReq
import com.nic.mparivahan.LLServices.SubmitServiceAssets.DuplicateLlRequest
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.SecurityApi.GenerateRequest
import com.nic.mparivahan.SecurityApi.GenerateResponse
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class LlViewModel constructor(private val repository: LlRepo) : ViewModel() {

    var mGetllData = MutableLiveData<FetchLlDetails>()
    var mSubmitLlServiceAPI = MutableLiveData<SubmitLlServiceAPI>()


    val errorM = MutableLiveData<String>()


    fun getLlDetails(context: Context,
                     learningLicence : String, dateOfBirth : String, agentId : String,
                     agentPwd : String, agentIpAddress : String, agentServiceName : String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), ServiceUtils.getLlDetails(
                learningLicence,
                dateOfBirth,
                agentId,
                agentPwd,
                agentIpAddress,
                agentServiceName
            ).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getLlDetails(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

//                    ApiMonitorLog.SaveAPIMonitoringLogs(
//                        context,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.llServicesValiditycheck,
//                        response!!.code().toString(), response.message().toString()
//                    )


                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("response = ", decryptedString)
                    val gson = Gson()
                    val fetchLlDetails: FetchLlDetails =
                        gson.fromJson(
                            decryptedString,
                            FetchLlDetails::class.java
                        )

                    Log.d("response_ll", response?.body().toString())
                    mGetllData.postValue(fetchLlDetails)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
//                ApiMonitorLog.SaveAPIMonitoringLogs(context,
//                    Contstant.SARTHI_SERVICE, SarathiApiConstants.llServicesValiditycheck,
//                    Contstant.SessionTimeOut,
//                    Contstant.SessionTimeOutMessage
//                )

            }
        })
    }

    fun submitDupLlService(context: Context, mDuplicateLlRequest: DuplicateLlRequest) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getParam(mDuplicateLlRequest)
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.submitRequest(requestBody, currentTime)


        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

//                    ApiMonitorLog.SaveAPIMonitoringLogs(
//                        context,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.applGenerationOfLLServices,
//                        response!!.code().toString(), response.message().toString()
//                    )

                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("response = ", decryptedString)
                    val gson = Gson()
                    val submitLlServiceAPI: SubmitLlServiceAPI =
                        gson.fromJson(
                            decryptedString,
                            SubmitLlServiceAPI::class.java
                        )

                    Log.d("response", response?.body().toString())
                    mSubmitLlServiceAPI.postValue(submitLlServiceAPI)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
//                ApiMonitorLog.SaveAPIMonitoringLogs(context,
//                    Contstant.SARTHI_SERVICE, SarathiApiConstants.applGenerationOfLLServices,
//                    Contstant.SessionTimeOut,
//                    Contstant.SessionTimeOutMessage
//                )

            }
        })
    }

    fun submitChangeNameService(context: Context, mChangeOfNameReq: ChangeOfNameReq) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getNameParam(mChangeOfNameReq)
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.submitRequest(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

//                    ApiMonitorLog.SaveAPIMonitoringLogs(
//                        context,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.applGenerationOfLLServices,
//                        response!!.code().toString(), response.message().toString()
//                    )

                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("response = ", decryptedString)
                    val gson = Gson()
                    val submitLlServiceAPI: SubmitLlServiceAPI =
                        gson.fromJson(
                            decryptedString,
                            SubmitLlServiceAPI::class.java
                        )

                    Log.d("response", response?.body().toString())
                    mSubmitLlServiceAPI.postValue(submitLlServiceAPI)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
//                ApiMonitorLog.SaveAPIMonitoringLogs(context,
//                    Contstant.SARTHI_SERVICE, SarathiApiConstants.applGenerationOfLLServices,
//                    Contstant.SessionTimeOut,
//                    Contstant.SessionTimeOutMessage
//                )

            }
        })
    }

    fun changeAddressService(context: Context, mChangeAddressLlReq: ChangeAddressLlReq) {

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getAddressParam(mChangeAddressLlReq)
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.submitRequest(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

//                    ApiMonitorLog.SaveAPIMonitoringLogs(
//                        context,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.applGenerationOfLLServices,
//                        response!!.code().toString(), response.message().toString()
//                    )

                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("response = ", decryptedString)
                    val gson = Gson()
                    val submitLlServiceAPI: SubmitLlServiceAPI =
                        gson.fromJson(
                            decryptedString,
                            SubmitLlServiceAPI::class.java
                        )

                    Log.d("response", response?.body().toString())
                    mSubmitLlServiceAPI.postValue(submitLlServiceAPI)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
//                ApiMonitorLog.SaveAPIMonitoringLogs(context,
//                    Contstant.SARTHI_SERVICE, SarathiApiConstants.applGenerationOfLLServices,
//                    Contstant.SessionTimeOut,
//                    Contstant.SessionTimeOutMessage
//                )

            }
        })
    }

    /*

        fun getLlDetails(learningLicence : String, dateOfBirth : String, agentId : String,
                         agentPwd : String, agentIpAddress : String, agentServiceName : String) {
            val requestBody: RequestBody = RequestBody.create(
                MediaType.parse("application/json"), ServiceUtils.getLlDetails(
                    learningLicence,
                    dateOfBirth,
                    agentId,
                    agentPwd,
                    agentIpAddress,
                    agentServiceName
                ).toString()
            )
            val response = repository.getLlDetails(requestBody)

            response.enqueue(object : Callback<FetchLlDetails> {
                override fun onResponse(
                    call: Call<FetchLlDetails>?,
                    response: Response<FetchLlDetails>?
                ) {
                    try {
                        mGetllData.postValue(response?.body())
                    } catch (error: Exception) {
                        errorM.postValue("error")
                    }
                }

                override fun onFailure(call: Call<FetchLlDetails>?, t: Throwable?) {
                    errorM.postValue("error")
                }
            })
        }

        fun submitDupLlService(mDuplicateLlRequest: DuplicateLlRequest) {
            val requestBody: RequestBody = RequestBody.create(
                MediaType.parse("application/json"), getParam(mDuplicateLlRequest))

            val response = repository.dupLlRepo(requestBody)

            response.enqueue(object : Callback<SubmitLlServiceAPI> {
                override fun onResponse(
                    call: Call<SubmitLlServiceAPI>?,
                    response: Response<SubmitLlServiceAPI>?
                ) {
                    try {
                        mSubmitLlServiceAPI.postValue(response?.body())
                    } catch (error: Exception) {
                        errorM.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SubmitLlServiceAPI>?, t: Throwable?) {
                    errorM.postValue("error")
                }
            })
        }


        fun submitChangeNameService(mChangeOfNameReq: ChangeOfNameReq) {
            val requestBody: RequestBody = RequestBody.create(
                MediaType.parse("application/json"), getNameParam(mChangeOfNameReq))

            val response = repository.changeNameRepo(requestBody)

            response.enqueue(object : Callback<SubmitLlServiceAPI> {
                override fun onResponse(
                    call: Call<SubmitLlServiceAPI>?,
                    response: Response<SubmitLlServiceAPI>?
                ) {
                    try {
                        mSubmitLlServiceAPI.postValue(response?.body())
                    } catch (error: Exception) {
                        errorM.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SubmitLlServiceAPI>?, t: Throwable?) {
                    errorM.postValue("error")
                }
            })
        }


        fun changeAddressService(mChangeAddressLlReq: ChangeAddressLlReq) {
            val requestBody: RequestBody = RequestBody.create(
                MediaType.parse("application/json"), getAddressParam(mChangeAddressLlReq))

            val response = repository.changeNameRepo(requestBody)

            response.enqueue(object : Callback<SubmitLlServiceAPI> {
                override fun onResponse(
                    call: Call<SubmitLlServiceAPI>?,
                    response: Response<SubmitLlServiceAPI>?
                ) {
                    try {
                        mSubmitLlServiceAPI.postValue(response?.body())
                    } catch (error: Exception) {
                        errorM.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SubmitLlServiceAPI>?, t: Throwable?) {
                    errorM.postValue("error")
                }
            })
        }

    */
    private fun getAddressParam(mChangeAddressLlReq: ChangeAddressLlReq): String {
        var gson = Gson()
        var strIDP =  gson.toJson(mChangeAddressLlReq)
        Log.d("request_address_ll", mChangeAddressLlReq.toString())
        return strIDP
    }

    fun getParam(req : DuplicateLlRequest): String {

        var gson = Gson()
        var strIDP =  gson.toJson(req)
        Log.d("request_dup_ll", req.toString())
        return strIDP
    }

    fun getNameParam(req : ChangeOfNameReq): String {

        var gson = Gson()
        var strIDP =  gson.toJson(req)
        Log.d("request_name_ll", req.toString())
        return strIDP

    }

    // Security API
    private fun getSecurity(): String {
        var gson = Gson()
        var strIDP =  gson.toJson("")
        Log.d("security_GenerateRequest", strIDP.toString())
        return strIDP
    }
}