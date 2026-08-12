package com.nic.mparivahan.Citizen.UpdatedAPI

import android.content.Context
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
import java.util.concurrent.TimeUnit

interface OffenceUpdatedInterface {

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("iradapi/addmpvdata")
    fun submitUpdatedAccidentReport(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("iradapi/nearbyhospitallist")
    fun getHospitalList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    // new API changes
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("iradapi/mpvnviewdetails")
    fun getAccEvidence(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    // new API changes
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("iradapi/statusapi_new")
    fun getStatus(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("iradapi/gettmsstatus")
    fun getTmsDetails(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var okHttpClient = OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build()

        var mOffenceInterface: OffenceUpdatedInterface? = null

        fun getInstance(context: Context): OffenceUpdatedInterface {
            if (mOffenceInterface == null) {
                var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                        OkHttpClient.Builder()
                            .addNetworkInterceptor(EncryptionInterceptor(context))
                            .addInterceptor(AuthInterceptor(context))
                            .connectTimeout(2, TimeUnit.MINUTES)
                            .readTimeout(60, TimeUnit.SECONDS)
                            .writeTimeout(60, TimeUnit.SECONDS)
                            .certificatePinner(Contstant.getInsOfSSL())
                            .addInterceptor(Contstant.Logs())
                            .build()

                    } else {
                        OkHttpClient.Builder()
                            .addNetworkInterceptor(EncryptionInterceptor(context))
                            .addInterceptor(AuthInterceptor(context))
                            .connectTimeout(2, TimeUnit.MINUTES)
                            .readTimeout(60, TimeUnit.SECONDS)
                            .writeTimeout(60, TimeUnit.SECONDS)
                            .certificatePinner(Contstant.getInsOfSSL())
                            .addInterceptor(Contstant.Logs())
                            .build()
                    }
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                mOffenceInterface = retrofit.create(OffenceUpdatedInterface::class.java)
            }
            return mOffenceInterface!!
        }
    }

}