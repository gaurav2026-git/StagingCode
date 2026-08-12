package com.nic.mparivahan.VahanServices.HPA.Network

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface HServices {


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/common/getstates")
    fun getStateMasterList(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/common/getdistrictlistbyStateCode")
    fun getdistict(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/hpa/hpadraft")
    fun RequestForHpa(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/hpt/gethpttype")
    fun getHtpType(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String): Call<SecurityModle>

    companion object {
        var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)

        var languageService: HServices? = null

        fun getInstance(context: Context): HServices {

            if (languageService == null) {


                var okHttpClient =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                        {
                             OkHttpClient.Builder()
                                    .addNetworkInterceptor(EncryptionInterceptor(context))
                                    .addInterceptor(AuthInterceptor(context))
                                    .connectTimeout(60, TimeUnit.SECONDS)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                                    .build()

                        }
                     else
                        {
                            OkHttpClient.Builder()
                                    .addNetworkInterceptor(EncryptionInterceptor(context))
                                    .addInterceptor(AuthInterceptor(context))
                                    .connectTimeout(60, TimeUnit.SECONDS)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                                    .build()

                        }


                val retrofit =
                        Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                                .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                                .build()
                languageService = retrofit.create(HServices::class.java)
            }
            return languageService!!
        }
    }
}

