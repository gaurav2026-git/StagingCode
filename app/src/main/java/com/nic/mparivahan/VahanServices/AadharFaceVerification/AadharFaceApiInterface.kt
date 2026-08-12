package com.nic.mparivahan.VahanServices.AadharFaceVerification

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.ResponseBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit

interface AadharFaceApiInterface {

    @Headers("Content-Type: application/xml")
    @POST("VahanAadhaarService/aadhaar/authekyc/generateResponse")
    fun doGetResponse(@Body body: RequestBody?): Call<ResponseBody>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("wrapperapi/ekyc/faceauth")
    fun doGetResponse(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var languageService: AadharFaceApiInterface? = null

/*
        fun getInstance(context: Context): AadharFaceApiInterface {
            val okHttpClient = OkHttpClient.Builder()
                .addInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(1, TimeUnit.MINUTES)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(15, TimeUnit.SECONDS)
                .addInterceptor(HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY))
                .build()

            if (languageService == null) {
                val retrofit = Retrofit.Builder().baseUrl("https://delhigw.napix.gov.in/nic/parivahan/nextgenmparivahan/")
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                languageService = retrofit.create(AadharFaceApiInterface::class.java)
            }
            return languageService!!
        }
*/

        fun getInstance(context: Context): AadharFaceApiInterface {
            val okHttpClient = OkHttpClient.Builder()
                .connectTimeout(1, TimeUnit.MINUTES)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(15, TimeUnit.SECONDS)
                .addInterceptor(HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY))
                .build()

            if (languageService == null) {
                val retrofit = Retrofit.Builder().baseUrl("https://staging.parivahan.nic.in/")
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                languageService = retrofit.create(AadharFaceApiInterface::class.java)
            }
            return languageService!!
        }
    }
}