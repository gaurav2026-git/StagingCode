package com.nic.mparivahan.Citizen.Interfaces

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


interface OffenceInterface {

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun submitOffenceReport(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getOffenceList(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getOffencesChanged(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun submitOffenceFeedBack(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/reportAccident")
    fun submitAccidentReport(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getReportedAccident")
    fun getAccidentList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/saveAccidentFeedback")
    fun saveAccidentFeedback(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getAccidentFeedback")
    fun getAccidentFeedback(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    //  @POST("mparivahan/trafficviolationapi-stg/service/getViolationFeedBack")

    @POST
    fun getTrafficFeedback(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getViolationEvidence(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getLastViolation(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getDashboardRecords(
        @Url url: String,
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


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getLastReportedAccident")
    fun getLastAccident(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/countByStatus")
    fun getAccDashboardRecords(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getAccidentEvidence")
    fun getAccidentViolationEvidence(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getVerifyVehicleNo(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    // new API changes
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getReportediradAccident")
    fun getAccList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var okHttpClient = OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build()

        var mOffenceInterface: OffenceInterface? = null

        fun getInstance(context: Context): OffenceInterface {
            if (mOffenceInterface == null)
            {
                var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                        OkHttpClient.Builder()
                            .addNetworkInterceptor(EncryptionInterceptor(context))
                            .addInterceptor(AuthInterceptor(context))
                            .connectTimeout(60, TimeUnit.SECONDS)
                            .readTimeout(60, TimeUnit.SECONDS)
                            .writeTimeout(60, TimeUnit.SECONDS)
                            .certificatePinner(Contstant.getInsOfSSL())
                            . addInterceptor(Contstant.Logs())
                            .build()

                    }
                    else
                    {
                        OkHttpClient.Builder()
                            .addNetworkInterceptor(EncryptionInterceptor(context))
                            .addInterceptor(AuthInterceptor(context))
                            .connectTimeout(60, TimeUnit.SECONDS)
                            .readTimeout(60, TimeUnit.SECONDS)
                            .writeTimeout(60, TimeUnit.SECONDS)
                            .certificatePinner(Contstant.getInsOfSSL())
                            .addInterceptor(Contstant.Logs())
                            .build()
                    }
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexgenReport())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                mOffenceInterface = retrofit.create(OffenceInterface::class.java)
            }
            return mOffenceInterface!!
        }
    }

}

