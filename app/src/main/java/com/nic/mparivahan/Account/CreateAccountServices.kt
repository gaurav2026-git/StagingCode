package com.nic.mparivahan.Account

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface CreateAccountServices {

    @Headers("Content-Type: application/json", "Accept: application/json")
    //  @POST("service/sendSMSAlerts")
    @POST
    fun getSendOtpRes(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST
    fun verifyOtpDetails(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST
    fun regiterUser(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST
    fun getUserDetails(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST
    fun getResendOtp(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    // @POST("mparivahan/masterapi-stg/service/getStateMaster")
    @POST
    fun getStateMasterList(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        //var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
        var languageService: CreateAccountServices? = null
        fun getInstance(context: Context): CreateAccountServices {

            var okHttpClient =
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    OkHttpClient.Builder()
                        .addInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(2, TimeUnit.MINUTES)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS)
                        .addInterceptor(Contstant.Logs())
                        .certificatePinner(Contstant.getInsOfSSL())
                        .build()
                } else {
                    OkHttpClient.Builder()
                        .addInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(2, TimeUnit.MINUTES)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS)
                        .addInterceptor(Contstant.Logs())

                        .certificatePinner(Contstant.getInsOfSSL())

                        .build()


                }

            if (languageService == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexGenAlert())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                languageService = retrofit.create(CreateAccountServices::class.java)
            }
            return languageService!!
        }
    }
}





