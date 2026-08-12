package com.nic.mparivahan.Sarathi.AddCov

import android.content.Context
import android.os.Build
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Sarathi.AddCov.PojoClass.CovDataSubmit
import com.nic.mparivahan.Sarathi.AddCov.PojoClass.DataRequestPojo
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import okhttp3.RequestBody
import org.json.JSONArray
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import kotlin.collections.ArrayList
import okhttp3.MediaType.Companion.toMediaTypeOrNull


class AddCovModel constructor(private val repository: AddCovRepo) : ViewModel() {

    var dataRequestM = MutableLiveData<DataRequestPojo>()
    var submitReq = MutableLiveData<CovDataSubmit>()
    var error = MutableLiveData<String>()

    var errorRequest = MutableLiveData<String>()
    var dataRequest = ""

    fun dataRequest(context : Context, applNumber: String, applDob: String, stCode: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            dataRequestFun(
                applNumber,
                applDob,
                stCode
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.requestCov(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

                    val res = response?.body()
                    dataRequest =
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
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
                    Log.d("response", dataRequest)
                    val gson = Gson()
                    val mDataRequestPojo: DataRequestPojo =
                        gson.fromJson(
                            dataRequest,
                            DataRequestPojo::class.java
                        )
                    dataRequestM.postValue(mDataRequestPojo)
                } catch (e: Exception) {
                    Log.d("grv", dataRequest)
                    errorRequest.postValue(dataRequest)
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                error.postValue("error")

                ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    Contstant.SARTHI_SERVICE, "dataRequest",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

            }
        })
    }

   /* fun dataRequest(context : Context, applNumber: String, applDob: String, stCode: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            dataRequestFun(
                applNumber,
                applDob,
                stCode
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.requestCov(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

//                    ApiMonitorLog.SaveAPIMonitoringLogs(context,
//                        Contstant.SARTHI_SERVICE, "dataRequest",
//                        response!!.code().toString(),response.message().toString())


                    val res = response?.body()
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
                    Log.d("response", decryptedString)
                    val gson = Gson()
                    val mDataRequestPojo: DataRequestPojo =
                        gson.fromJson(
                            decryptedString,
                            DataRequestPojo::class.java
                        )
                    dataRequestM.postValue(mDataRequestPojo)
                } catch (e: Exception) {
                    error.postValue("error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                error.postValue("error")

                ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    Contstant.SARTHI_SERVICE, "dataRequest",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

            }
        })
    }
*/
    fun dataRequestSubmit(
        context : Context,
        applNumber: String,
        applDob: String,
        stCode: String,
        selectedServiceClass: ArrayList<String>
    ) {

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            dataRequestSubmitFun(
                applNumber,
                applDob,
                stCode,
                selectedServiceClass
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.requestCovSubmit(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
//                    ApiMonitorLog.SaveAPIMonitoringLogs(context,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.dataSubmit,
//                        response!!.code().toString(),response.message().toString())


                    val res = response?.body()
                    var decryptedString =
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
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
                    Log.d("response", decryptedString)
                    val gson = Gson()
                    val mCovDataSubmit: CovDataSubmit =
                        gson.fromJson(
                            decryptedString,
                            CovDataSubmit::class.java
                        )
                    submitReq.postValue(mCovDataSubmit)
                } catch (e: Exception) {
                    error.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                error.postValue("error")

                ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.dataSubmit,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

            }
        })
    }

/*
    fun dataRequest(applNumber: String, applDob: String, stCode: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            dataRequestFun(
                applNumber,
                applDob,
                stCode
            ).toString()
        )

        val response = repository.requestCov(requestBody)

        response.enqueue(object : Callback<DataRequestPojo> {
            override fun onResponse(
                call: Call<DataRequestPojo>?,
                response: Response<DataRequestPojo>?
            ) {
                try {

                    dataRequestM.postValue(response?.body())
                } catch (erro: Exception) {
                    error.postValue("error")
                }
            }

            override fun onFailure(call: Call<DataRequestPojo>?, t: Throwable?) {
                error.postValue("error")
            }
        })
    }


    fun dataRequestSubmit(
        applNumber: String,
        applDob: String,
        stCode: String,
        selectedServiceClass: ArrayList<String>
    ) {

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            dataRequestSubmitFun(
                applNumber,
                applDob,
                stCode,
                selectedServiceClass
            ).toString()
        )

        val response = repository.requestCovSubmit(requestBody)

        response.enqueue(object : Callback<CovDataSubmit> {
            override fun onResponse(
                call: Call<CovDataSubmit>?,
                response: Response<CovDataSubmit>?
            ) {
                try {
                    submitReq.postValue(response?.body())
                } catch (e: Exception) {
                    error.postValue("error")
                }
            }

            override fun onFailure(call: Call<CovDataSubmit>?, t: Throwable?) {
                error.postValue("error")
            }
        })
    }
*/

    fun dataRequestFun(
        applNumber: String,
        applDob: String,
        stCode: String
    ): JSONObject {

        val obj = JSONObject()

        /*obj.put("agentId", "UmangOD")
        obj.put("agentPwd", "2335647e653c970102713f68f6aad970")
        obj.put("agentIpAddress", "164.100.161.142")
        obj.put("agentServiceName", "SarathiMobileService")*/
        obj.put("applNumber", applNumber)
        obj.put("applDob", applDob)
        obj.put("stCode", stCode)

        return obj
    }

    fun dataRequestSubmitFun(
        applNumber: String,
        applDob: String,
        stCode: String,
        selectedServiceClass: ArrayList<String>
    ): JSONObject {

        val obj = JSONObject()

        /*obj.put("agentId", "UmangOD")
        obj.put("agentPwd", "2335647e653c970102713f68f6aad970")
        obj.put("agentIpAddress", "164.100.161.142")
        obj.put("agentServiceName", "SarathiMobileService")*/
        obj.put("applNumber", applNumber)
        obj.put("applDob", applDob)
        obj.put("stCode", stCode)

        val mediaArray = JSONArray()

        for (i in selectedServiceClass.indices) {
            mediaArray.put(selectedServiceClass[i])
        }

        obj.put("selectedCovsList", mediaArray)

        Log.d("submit_data", obj.toString())
        return obj
    }
}