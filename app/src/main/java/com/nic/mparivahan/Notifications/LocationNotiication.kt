package com.nic.mparivahan.Notifications

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.RC.RcInterface.RcService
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

interface LocationNotiication {

    @Headers("Content-Type: application/json","Accept: application/json")
    /*@POST("sos/apis/notifySosContacts/v1.0 ")*/
    @POST("service/notifySosContacts")
    fun getNotificationLocation( @Body request: RequestBody,
                                 @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var mOffenceInterface: LocationNotiication? = null
        fun getInstance(context: Context): LocationNotiication {

            var okHttpClient = OkHttpClient.Builder()
                    .addNetworkInterceptor(EncryptionInterceptor(context))

                    .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                .build()


            if (mOffenceInterface == null)
            {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexgenSOS())
                        .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                        .build()
                mOffenceInterface = retrofit.create(LocationNotiication::class.java)
            }
            return mOffenceInterface!!
        }
    }

}