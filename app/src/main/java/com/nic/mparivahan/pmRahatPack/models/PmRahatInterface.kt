package com.nic.mparivahan.pmRahatPack.models

import android.content.Context
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Url
import java.util.concurrent.TimeUnit

interface PmRahatInterface {

    // https://staging.parivahan.nic.in/
    // @POST("master-stg/apis/getNodalList/v1.0")
    // @POST("master-stg/apis/getGroList/v1.0")
    // @POST("master-stg/apis/getDistrictList/v1.0")

    @Headers("Accept:application/json", "Content-Type:application/json")

    @POST("service/getNodalList")
    fun nodalList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("service/getGroList")
    fun groList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("service/getDistrictList")
    fun groDisList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getStateMaster")
    fun getStateMasterList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getDistMasterList")
    fun getDistMasterList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getStates(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var security: PmRahatInterface? = null

        fun getInstance(context: Context): PmRahatInterface {

            if (security == null) {

                var okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(AuthInterceptor(context))
                    .addInterceptor(EncryptionInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()


                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexGenMaster())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                security = retrofit.create(PmRahatInterface::class.java)
            }
            return security!!
        }
    }
}
