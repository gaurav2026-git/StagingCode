package com.nic.mparivahan.Sos.NetworkServices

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



interface SOSService {

    @Headers("Content-Type: application/json","Accept: application/json")
  @POST
    fun getRelationMaster(@Url url:String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getSosContact")
    fun getContactList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/saveSosContact")
    fun saveEmgContact(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/updateSosContact")
    fun updatesos(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/deleteSosContact")
    fun deletContact(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var mRcService: SOSService? = null
        fun getInstance(context: Context): SOSService
        {

            var okHttpClient = OkHttpClient.Builder()
                .addInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .addInterceptor(Contstant.Logs())
               .certificatePinner(Contstant.getInsOfSSL())
               .build()

            if (mRcService == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexgenSOS())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mRcService = retrofit.create(SOSService::class.java)
            }
            return mRcService!!
        }
    }
}