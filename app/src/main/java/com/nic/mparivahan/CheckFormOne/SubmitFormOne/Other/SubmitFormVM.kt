package com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Pojo.SubmitResponse
import com.nic.mparivahan.DLServicesAuth.Model.ServiceCheckPojo
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class SubmitFormVM constructor(private val repository: SubmitFormRepo) : ViewModel() {

    var mSubmitResponse = MutableLiveData<SubmitResponse>()
    val errorMessage = MutableLiveData<String>()

    /*fun formViewModel(mSubmitRequest: SubmitRequest) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getParam(mSubmitRequest))

        val response = repository.repoFun(requestBody)

        response.enqueue(object : Callback<SubmitResponse> {
            override fun onResponse(
                call: Call<SubmitResponse>?,
                response: Response<SubmitResponse>?
            ) {
                try {
                    mSubmitResponse.postValue(response?.body())
                } catch (error: Exception) {
                    errorMessage.postValue("error")
                }
            }

            override fun onFailure(call: Call<SubmitResponse>?, t: Throwable?) {
                errorMessage.postValue("error")
            }
        })
    }*/

    //For Napix
    fun formViewModel(mSubmitRequest: SubmitRequest) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getParam(mSubmitRequest))
        val currentTime: String = System.currentTimeMillis().toString()
        val response = repository.repoFun(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {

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
                    val mService: SubmitResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            SubmitResponse::class.java
                        )

                    mSubmitResponse.postValue(mService)
                    Log.v("service_response", response.body().toString())

                } catch (error: Exception) {
                    errorMessage.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorMessage.postValue("error")
            }
        })
    }


    fun getParam(req : SubmitRequest): String {

        val gson = Gson()
        val strIDP =  gson.toJson(req)
        Log.d("request_submit", req.toString())
        return strIDP
    }
}