package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftService

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel.RPSaveToDraftResponse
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


interface RPSaveToDraftService  {

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/permit/renpermitdraftappl")
    fun savetoDrfatRP(
        @Body request: RequestBody,@Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object
    {
        var languageService: RPSaveToDraftService? = null
        fun getInstance(context: Context): RPSaveToDraftService
        {
            val logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
            val okHttpClient =
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                {
                    OkHttpClient.Builder()
                         .addInterceptor(EncryptionInterceptor(context))
                         .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(40, TimeUnit.SECONDS)
                        .writeTimeout(40, TimeUnit.SECONDS).addInterceptor(logging)
                        .build()

                }
                else
                {
                    OkHttpClient.Builder()
                          .addInterceptor(EncryptionInterceptor(context))
                          .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(40, TimeUnit.SECONDS)
                        .writeTimeout(40, TimeUnit.SECONDS).addInterceptor(logging)
                        .build()
                }


            if (languageService == null) {
                val retrofit =
                    Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                        .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                        .build()
                languageService = retrofit.create(RPSaveToDraftService::class.java)
            }
            return languageService!!
        }


    }


}




