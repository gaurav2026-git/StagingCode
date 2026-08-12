package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataServices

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


interface RPDataService {

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/permit/vehiclepermitdetails")
    fun sendReqDupList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {
        var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
        var languageService: RPDataService? = null
        fun getInstance(context: Context): RPDataService {

            if (languageService == null) {


                var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                        OkHttpClient.Builder()
                            .addNetworkInterceptor(EncryptionInterceptor(context))
                            .addInterceptor(AuthInterceptor(context))
                            .connectTimeout(60, TimeUnit.SECONDS)
                            .readTimeout(60, TimeUnit.SECONDS)
                            .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                            .build()

                    } else {
                        OkHttpClient.Builder()
                            .addNetworkInterceptor(EncryptionInterceptor(context))
                            .addInterceptor(AuthInterceptor(context))
                            .connectTimeout(60, TimeUnit.SECONDS)
                            .readTimeout(60, TimeUnit.SECONDS)
                            .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                            .build()

                    }


                val retrofit =
                    Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                        .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                        .build()
                languageService = retrofit.create(RPDataService::class.java)
            }
            return languageService!!
        }
    }
}