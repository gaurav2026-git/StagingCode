package com.nic.mparivahan.DPTNotice.Services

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
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit


interface NoticeService {

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("get-notice-details")
    fun getNoticeListUsingNoticeNo(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String,
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("get-notice-detail")
    fun getNoticeListUsingVehicleNo(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String,
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("get-vcourt-notice-details")
    fun getVirtualCourt(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String,
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("notice-payment-verify")
    fun verifyPaymentStatus(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String,
    ): Call<SecurityModle>
    companion object {

        var serviceNotice: NoticeService? = null

        fun getInstanceForNotice(context: Context): NoticeService {

            val okHttpClient =

                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    OkHttpClient.Builder()
                        .addNetworkInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())

                        .build()

                } else {
                    OkHttpClient.Builder()
                        .addNetworkInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                        .build()

                }


            if (serviceNotice == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getDPTNoticeUrl())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient)
                    .build()

                serviceNotice = retrofit.create(NoticeService::class.java)
            }

            return serviceNotice!!
        }
    }
}