package com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyService

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons.Companion.getNapixVahan
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel.AvailableFancyModel
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel.Data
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


interface AvailableFancyService {
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("apis/fancy/fancyapi/available-fancy-numbers")
    fun searchAvailbaleFancy(@Body request: RequestBody, @Header("timestamp")timestamp: String): Call<SecurityModle>

    companion object
    {
        var availbleFancy: AvailableFancyService? = null
        fun getInstanceForEchallan(context: Context): AvailableFancyService {

            var okHttpClient =

                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                {
                    OkHttpClient.Builder()
                       .addNetworkInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                        .build()

                }
                else
                {
                    OkHttpClient.Builder()
                        .addNetworkInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                        .build()

                }


            if (availbleFancy == null) {
                val retrofit = Retrofit.Builder().baseUrl(getNapixVahan())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient)
                    .build()

                availbleFancy = retrofit.create(AvailableFancyService::class.java)
            }

            return availbleFancy!!
        }

    }}