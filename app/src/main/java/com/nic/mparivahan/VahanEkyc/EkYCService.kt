package com.nic.mparivahan.VahanEkyc

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanEkyc.Wrapper.EkycModel.eKycResponse
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface EkYCService
    {
        @Headers("Content-Type: application/xml")
        @POST("VahanAadhaarService/aadhaar/authekyc/generateResponse")
        fun doAadhaarRequest(@Body body: RequestBody?): Call<ResponseBody>

        @Headers("Content-Type: application/json","Accept: application/json")
      //  @POST("vahan/vahancapi/common/generateOtp")
        @POST("vahan/vahancapi/common/generatenewOtp")
        fun ekycRequest(@Body request: RequestBody,@Header("timestamp") timestamp: String): Call<SecurityModle>

        @Headers("Content-Type: application/json","Accept: application/json")
        @POST("vahan/vahancapi/common/verifynewOtp")
        fun ekycVerifyOtp(@Body request: RequestBody,@Header("timestamp") timestamp: String): Call<SecurityModle>
        companion object
        {
            var languageService: EkYCService? = null
            fun getInstance(context:Context) : EkYCService
            {
                var okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(1, TimeUnit.MINUTES)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .writeTimeout(15, TimeUnit.SECONDS)
                  //  .certificatePinner(Contstant.getInsOfSSL())
                    .addInterceptor(Contstant.Logs())
                    .build()

                if (languageService == null)
                {
                    val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                            .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                            .build()
                    languageService = retrofit.create(EkYCService::class.java)
                }
                return languageService!!
            }
        }
    }

