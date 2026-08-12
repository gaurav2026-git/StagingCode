package com.nic.mparivahan.DLServicesAuth.CheckEligibility

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.DLServicesAuth.Forms.FormOnePojo
import com.nic.mparivahan.DLServicesAuth.Model.ServiceCheckPojo
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONArray
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class FormEligVM constructor(private val repository: FormElRepo) : ViewModel() {

    var mFormOnePojo = MutableLiveData<FormOnePojo>()
    val errorMessage = MutableLiveData<String>()

    val mServiceCheckPojo = MutableLiveData<ServiceCheckPojo>()

   /* fun formOneVM(mFormOneRequest: FormOneRequest)
    {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getParam(mFormOneRequest))
        val res = repository.formOneFun(requestBody)
        res.enqueue(object : Callback<FormOnePojo> {
            override fun onResponse(call: Call<FormOnePojo>?, response: Response<FormOnePojo>?)
            {
                try
                {
                    mFormOnePojo.postValue(response?.body())
                    Log.v("form_response", response?.body().toString())
                }
                catch (error: Exception)
                {
                }
            }

            override fun onFailure(call: Call<FormOnePojo>?, t: Throwable?) {
                Log.v("form_response4", "err")
            }
        })
    }*/

    //For Napix
    fun formOneVM(mFormOneRequest: FormOneRequest) {

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getParam(mFormOneRequest))
        val currentTime: String = System.currentTimeMillis().toString()
        val res = repository.formOneFun(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {
                try {


                    val res = response.body()
                    val decryptedString: String =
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
                    Log.d("service_check", decryptedString)
                    val gson = Gson()
                    val mService: FormOnePojo =
                        gson.fromJson(
                            decryptedString.toString(),
                            FormOnePojo::class.java
                        )

                    mFormOnePojo.postValue(mService)
                    Log.v("service_response", response?.body().toString())

                } catch (error: Exception) {
                    errorMessage.postValue("error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                Log.v("form_response4", "err")
                errorMessage.postValue("error")
            }
        })
    }

    fun serviceCheckPojo(selectedService: ArrayList<String>, state_code: String) {

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            checkRequest(selectedService, state_code)
        )
        var currentTime: String = System.currentTimeMillis().toString()
        val res = repository.serviceCheckPojo(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {


                    val res = response?.body()
                    var decryptedString: String =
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
                    Log.d("service_check", decryptedString)
                    val gson = Gson()
                    val mService: ServiceCheckPojo =
                        gson.fromJson(
                            decryptedString.toString(),
                            ServiceCheckPojo::class.java
                        )

                    mServiceCheckPojo.postValue(mService)
                    Log.v("service_response", response?.body().toString())

                } catch (error: Exception) {
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                Log.v("form_response4", "err")
            }
        })
    }

    private fun checkRequest(selectedService: ArrayList<String>, state_code: String): String {
        val json = JSONObject()
        json.put("agentId", "mobSARATHI")
        json.put("agentPwd", "657d1c758e2e95af0014e16f5109f933")
        json.put("agentIpAddress", "10.248.210.8")
        json.put("agentServiceName", "sarathiservice")
        json.put("stCode", state_code)
        val mediaArray = JSONArray()
        for (i in selectedService.indices)
        {
            mediaArray.put(selectedService[i])
        }
        json.put("reqTrans", mediaArray)
        return json.toString()
    }

    fun getParam(req: FormOneRequest): String {

        val gson = Gson()
        val strIDP = gson.toJson(req)
        Log.d("request_submit", req.toString())
        return strIDP

    }

}