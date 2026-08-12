package com.nic.mparivahan.VahanServices.DMS.DInterface

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.DMS.DmsModle.DmsUploadRes
import com.nic.mparivahan.VahanServices.DMS.DmsModle.VahanDmsModleResponse
import com.nic.mparivahan.VahanServices.DRcModle.DMSViewDocModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.ResponseBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit


interface DMSService
    {
        //vahancapi-dms-client
        @Headers("Content-Type: application/json","Accept: application/json")
        @POST("vahan/dms/config")
        fun dmsConfig(@Body request: RequestBody,@Header("timestamp") timestamp: String
        ): Call<SecurityModle>

        @Headers("Content-Type: application/json","Accept: application/json")
        @POST("vahan/dms/upload")
        fun uploadDMS(@Body request: RequestBody,@Header("timestamp") timestamp: String
        ): Call<SecurityModle>

        @Headers("Content-Type: application/json","Accept: application/json")
        @POST("vahan/dms/view")
        fun viewUplDoc(@Body request: RequestBody,@Header("timestamp") timestamp: String
        ): Call<SecurityModle>


        @Headers("Content-Type: application/json","Accept: application/json")
        @POST("vahan/dms/update")
        fun UpdateDoc(@Body request: RequestBody,@Header("timestamp") timestamp: String
        ): Call<SecurityModle>

        /*@Headers("Content-Type: application/json","Accept: application/json")
        @POST("vahancapi-dms-client/dms/config/v1.0")
        fun dmsConfig(@Body request: RequestBody,@Header("timestamp") timestamp: String
        ): Call<SecurityModle>

        @Headers("Content-Type: application/json","Accept: application/json")
        @POST("vahancapi-dms-client/dms/upload/v1.0")
        fun uploadDMS(@Body request: RequestBody,@Header("timestamp") timestamp: String
        ): Call<SecurityModle>

        @Headers("Content-Type: application/json","Accept: application/json")
        @POST("vahancapi-dms-client/dms/view/v1.0")
        fun viewUplDoc(@Body request: RequestBody,@Header("timestamp") timestamp: String
        ): Call<SecurityModle>


        @Headers("Content-Type: application/json","Accept: application/json")
        @POST("vahancapi-dms-client/dms/update/v1.0")
        fun UpdateDoc(@Body request: RequestBody,@Header("timestamp") timestamp: String
        ): Call<SecurityModle>*/


        companion object
        {
            var languageService: DMSService? = null
            fun getInstance(context: Context) : DMSService
            {

                var okHttpClient =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                        {
                            OkHttpClient.Builder()
                                    .addNetworkInterceptor(EncryptionInterceptor(context))
                                    .addInterceptor(AuthInterceptor(context))
                                    .connectTimeout(60, TimeUnit.SECONDS)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                                    .build()

                        }
                else
                        {
                            OkHttpClient.Builder()
                                    .addNetworkInterceptor(EncryptionInterceptor(context))
                                    .addInterceptor(AuthInterceptor(context))
                                    .connectTimeout(60, TimeUnit.SECONDS)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                                    .build()

                        }


                if (languageService == null)
                {
                    //NapixCons.getNapixVahan()
                    val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                            .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                            .build()
                    languageService = retrofit.create(DMSService::class.java)
                }
                return languageService!!
            }
        }
    }

