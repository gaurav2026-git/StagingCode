package com.nic.mparivahan.DlLog

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit

interface DlLogUpdateInterface {

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/updateSarathiLogDetails")
    fun updateSarathiLog(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var mDlLogInterface: DlLogUpdateInterface? = null

        fun getInstancesDlLog(context: Context): DlLogUpdateInterface {

            var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)

            var okHttpClient = OkHttpClient.Builder()
                .addNetworkInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                .build()

            val retrofit =
                Retrofit.Builder().baseUrl(NapixCons.getNexgenAudit())
                    .addConverterFactory(
                        GsonConverterFactory.create()
                    ).client(okHttpClient).build()
            return retrofit.create(DlLogUpdateInterface::class.java)

        }

    }

}