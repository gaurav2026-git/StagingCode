package com.nic.mparivahan.Profile

import com.nic.mparivahan.Account.Model.ResendOtp
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface ProfileService
{

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("alerts/apis/reSendSMSAlerts/v1.0")
    fun getResendOtp(@Body request: RequestBody): Call<ResendOtp>

    companion object
    {
        var profileService: ProfileService? = null
        fun getInstance() : ProfileService
        {
            if (profileService == null)
            {
                val retrofit = Retrofit.Builder().baseUrl("http://164.100.78.54/")
                        .addConverterFactory(GsonConverterFactory.create())
                        .build()
                profileService = retrofit.create(ProfileService::class.java)
            }
            return profileService!!
        }
    }
}

