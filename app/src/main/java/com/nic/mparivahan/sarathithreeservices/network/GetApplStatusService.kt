package com.nic.mparivahan.Sarathithreeservices.network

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
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface GetApplStatusService {


    @Headers("Accept:application/json", "Content-Type:application/json")
    //@Headers("Content-Type: application/json")
    @POST("sarathi/applDetails/uploadMicro/getApplicationInfo")
    fun getAppInfoCall(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Accept:application/json", "Content-Type:application/json")
   // @POST("mparivahan/alertsapi-stg/service/sendSMSAlerts")
    @POST
    fun getAppInfoOTPCall(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST
    fun getAppInfoResendOTP(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST
    fun getAppInfoVerifyOTP(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/applicationStatus/applStatus")
    fun getAppStatus(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/slots/rsServices/SlotAckmntServ/dltprovnlreceipt")
    fun getSlotPdf(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var mGetApplStatusService: GetApplStatusService? = null

        fun getlInstance(context: Context): GetApplStatusService {

            var okHttpClient = OkHttpClient.Builder()
                .addNetworkInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                .build()

            if (mGetApplStatusService == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mGetApplStatusService = retrofit.create(GetApplStatusService::class.java)
            }
            return mGetApplStatusService!!
        }
    }
}