package com.nic.mparivahan.PushNoti

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.PushNoti.Pojo.NotificationResponse
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.dlservices.data.network.UnsafeOkHttpClient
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

interface NotInterface {

/*    @Headers("Content-Type: application/json")
    @POST("alerts/apis/getPushNotification/v1.0")
    fun notInterfaceFun(@Body request: RequestBody): Call<NotificationResponse> */

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getPushNotification")
    fun notInterfaceFun(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/deletePushNotificationStatus")
    fun notDelInterface(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var mNotInterface: NotInterface? = null

        fun getInstance(context: Context): NotInterface {

            var okHttpClient = OkHttpClient.Builder()
                .addNetworkInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .addInterceptor(Contstant.Logs())
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .build()

            if (mNotInterface == null) {

                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexGenAlert())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mNotInterface = retrofit.create(NotInterface::class.java)
            }

            return mNotInterface!!
        }
    }
}
