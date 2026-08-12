package com.nic.mparivahan.Account.Model

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.NewUserIdRequest
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.UpdateApiResponse
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.SecurityApi.GenerateResponse
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64

class SecurityViewModal (private val repository: SecurityRepo) : ViewModel() {

    var mGenerateResponse = MutableLiveData<GenerateResponse>()
    var mUpdateApiResponse = MutableLiveData<UpdateApiResponse>()
    val errorM = MutableLiveData<String>()

    fun generateApi() {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getSecurity()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.generateRequest(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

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
                    Log.d("security_response = ", decryptedString)
                    val gson = Gson()
                    val mm: GenerateResponse =
                        gson.fromJson(
                            decryptedString,
                            GenerateResponse::class.java
                        )

                    Log.d("security_response_body", response?.body().toString())
                    mGenerateResponse.postValue(mm)
                } catch (error: Exception) {
                    errorM.postValue("error")
                    Log.d("security_error", error.localizedMessage)
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable) {
                errorM.postValue("error")
                Log.d("security_response_body_error", t.localizedMessage.toString())

            }
        })
    }

    fun generateUserIdApi(mRequest: NewUserIdRequest) {

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getParam(mRequest))


        val currentTime = System.currentTimeMillis().toString()
        val response = repository.userIdRepo(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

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
                    Log.d("user_id_response = ", decryptedString)
                    val gson = Gson()
                    val mVal: UpdateApiResponse =
                        gson.fromJson(
                            decryptedString,
                            UpdateApiResponse::class.java
                        )

                    Log.d("security_response_body1", response?.body().toString())
                    mUpdateApiResponse.postValue(mVal)
                } catch (error: Exception) {
                    errorM.postValue("error")
                    Log.d("security_response_body2", error.localizedMessage)
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable) {
                errorM.postValue("error")
                Log.d("security_response_body3", t.localizedMessage.toString())

            }
        })
    }

    private fun getSecurity(): String {
        var gson = Gson()
        var strIDP =  gson.toJson("")
        Log.d("security_GenerateRequest", strIDP.toString())
        return strIDP
    }

    fun getParam(req: NewUserIdRequest): String {
        val gson = Gson()
        val strIDP = gson.toJson(req)

        Log.d("user_id_req", strIDP)

        return strIDP
    }
}