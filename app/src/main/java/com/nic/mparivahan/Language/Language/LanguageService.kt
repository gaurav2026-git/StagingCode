package com.nic.mparivahan.Language


import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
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

interface LanguageService {

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("getLanguages")
    fun getLanguageDetails(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("getLanguageJson")
    fun getLanguageValRepo(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object
    {
        var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
        var languageService: LanguageService? = null
        fun getInstance(context: Context): LanguageService {

            if (languageService == null) {

                var okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS)
                    .addInterceptor(Contstant.Logs())
                  //  .certificatePinner(Contstant.getInsOfSSL())
                    .build()

                val retrofit =
                    Retrofit.Builder().baseUrl(NapixCons.getLanguageUrl())
                        .addConverterFactory(GsonConverterFactory.create())
                        .client(okHttpClient)
                        .build()
                languageService = retrofit.create(LanguageService::class.java)
            }
            return languageService!!
        }
    }
}