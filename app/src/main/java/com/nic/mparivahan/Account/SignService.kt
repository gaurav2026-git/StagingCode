package com.nic.mparivahan.Account

import android.annotation.SuppressLint
import android.content.Context
import com.nic.mparivahan.APIController
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.getInsOfSSL
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.CertificatePinner
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit


interface SignService
{
    @Headers("Content-Type: application/json","Accept: application/json")
  //  @POST("service/sendSMSAlerts")
    @POST
    fun getSendOtpRes(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun verifyOtpDetails(@Url url:String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


  //  @POST("mparivahan/citizenapi-stg/service/getCitizenUserDetails")
  @Headers("Content-Type: application/json","Accept: application/json")
  @POST
    fun getUserDetails(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getResendOtp(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


  //  @POST("mparivahan/virtualapi-stg/service/getVirtualDocs")
  @Headers("Content-Type: application/json","Accept: application/json")
  @POST
    fun getVirtualDocDetails(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


  //  @POST("mparivahan/citizenapi-stg/service/saveDeviceDetails")
  @Headers("Content-Type: application/json","Accept: application/json")
  @POST
    fun saveDeviceInfo(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getUserLogin(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
   // @POST("mparivahan/citizenapi-stg/service/userLogout")
    @POST
    fun getUserLogout(@Url url:String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getNotes(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @SuppressLint("StaticFieldLeak")
    companion object {
        var languageService: SignService? = null
        fun getInstance(context: Context): SignService
        {

            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                                 OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .retryOnConnectionFailure(true)
                                .connectTimeout(2, TimeUnit.MINUTES)
                                .readTimeout(60, TimeUnit.SECONDS)
                                .writeTimeout(60, TimeUnit.SECONDS)
                                .addInterceptor(Contstant.Logs())
                                .certificatePinner(getInsOfSSL())
                                .build()
                    }
                else
                    {
                       OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .retryOnConnectionFailure(true)
                                .connectTimeout(2, TimeUnit.MINUTES)
                                .readTimeout(60, TimeUnit.SECONDS)
                                .writeTimeout(60, TimeUnit.SECONDS)
                                .addInterceptor(Contstant.Logs())
                                .certificatePinner(getInsOfSSL())
                                .build()
                    }

            if (languageService == null)
            {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexGenAlert())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient).build()
                languageService = retrofit.create(SignService::class.java)
            }
            return languageService!!
        }
    }
}

