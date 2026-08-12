package com.nic.mparivahan.DlCombineServices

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

interface CombineServiceInterface {

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")

    fun getAckDetForGivenDLNumber(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var mCombineServiceInterface: CombineServiceInterface? = null

        fun getInstance(context: Context): CombineServiceInterface {

            var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)

            var okHttpClient = OkHttpClient.Builder()
                .addNetworkInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                .build()

            val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(
                        GsonConverterFactory.create()
                    ).client(okHttpClient).build()
            return retrofit.create(CombineServiceInterface::class.java)

        }
    }
}