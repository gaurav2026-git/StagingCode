package com.nic.mparivahan.Account

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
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

interface GenerateSecurity {

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("citizen-stg/apis/generate")
    fun generate(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("citizen-stg/apis/generateByUserId")
    fun generateUserId(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var security: GenerateSecurity? = null

        fun getInstance(context: Context): GenerateSecurity {

            if (security == null) {


                // Security API

                var okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(AuthInterceptor(context))
                    .addInterceptor(EncryptionInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()


                val retrofit = Retrofit.Builder().baseUrl("https://staging.parivahan.nic.in/")
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()



                security = retrofit.create(GenerateSecurity::class.java)
            }
            return security!!
        }
    }
}