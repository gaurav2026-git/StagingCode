package com.nic.mparivahan.Tax

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.getInsOfSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Tax.Adapter.TaxModle.TaxCalculateModle
import com.nic.mparivahan.Tax.Model.*
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface PaytaxService
{
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/tax/afterpayment")
    fun getafterpayment(@Body request: RequestBody, @Header("timestamp") timestamp: String): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/tax/beforepayment")
    fun beforepayment(@Body request: RequestBody, @Header("timestamp") timestamp: String): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/tax/printreciept")
    fun getprintreciept(@Body request: RequestBody, @Header("timestamp") timestamp: String): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/tax/taxModeListener")
    fun gettaxModeListener(@Body request: RequestBody, @Header("timestamp") timestamp: String): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/tax/taxPurCdDesc")
    fun getvahancapi(@Body request: RequestBody, @Header("timestamp") timestamp: String): Call<SecurityModle>


    companion object {

        var okHttpClient = OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
            .build()

        var versionService: PaytaxService? = null
        var currentTime: String = System.currentTimeMillis().toString()
        fun getInstance(context: Context): PaytaxService {

            var okHttpClient = OkHttpClient.Builder()
                .addInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
             //   .certificatePinner(getInsOfSSL())
                .addInterceptor(Contstant.Logs())
                .build()

            if (versionService == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient).build()
                versionService = retrofit.create(PaytaxService::class.java)
            }
            return versionService!!
        }

    }

}