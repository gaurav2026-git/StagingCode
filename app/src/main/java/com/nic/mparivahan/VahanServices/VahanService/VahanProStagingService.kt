package com.nic.mparivahan.VahanServices.VahanService

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface VahanProStagingService {

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/common/validateregandchasino")
    fun getValidateregandchasino(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>




    companion object {
        var languageService: VahanProStagingService? = null

        fun getInstance(context: Context): VahanProStagingService {

            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(1, TimeUnit.MINUTES)
                                .readTimeout(45, TimeUnit.SECONDS)
                                .writeTimeout(45, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                           //     .certificatePinner(Contstant.getInsOfSSL())
                                .build()

                    }
            else
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(1, TimeUnit.MINUTES)
                                .readTimeout(45, TimeUnit.SECONDS)
                                .writeTimeout(45, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                              //  .certificatePinner(Contstant.getInsOfSSL())
                                .build()

                    }

                        if (languageService == null) {
                val retrofit =
                    Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                        .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                        .build()
                languageService = retrofit.create(VahanProStagingService::class.java)
            }
            return languageService!!
        }


    }




}

