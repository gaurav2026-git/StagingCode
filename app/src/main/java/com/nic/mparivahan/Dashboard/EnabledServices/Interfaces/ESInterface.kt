package com.nic.mparivahan.Dashboard.EnabledServices.Interfaces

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
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit


interface ESInterface {

    @Headers("Content-Type: application/json","Accept: application/json")
/*
    @POST("master/apis/getEnabledService/v1.0")
        fun getEnableService(@Body request: RequestBody): Call<EnableServiceResponse>
*/
    @POST("service/getEnabledService")
    fun getEnableService(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {
        var mESInterface: ESInterface? = null

        fun getInstance(context: Context): ESInterface {


            var okHttpClient =

                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(60, TimeUnit.SECONDS)
                                .readTimeout(60, TimeUnit.SECONDS)
                                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                                .certificatePinner(Contstant.getInsOfSSL())
                                .build()

                    }
            else
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(30, TimeUnit.SECONDS)
                                .readTimeout(15, TimeUnit.SECONDS)
                                .writeTimeout(15, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                            .certificatePinner(Contstant.getInsOfSSL())

                            .build()


                    }



            if (mESInterface == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexGenMaster())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mESInterface = retrofit.create(ESInterface::class.java)
            }

            return mESInterface!!

            /* if (mESInterface == null) {
                 val retrofit = Retrofit.Builder().baseUrl("http://164.100.78.54/")
                         .addConverterFactory(GsonConverterFactory.create()).client(RcService.okHttpClient)
                         .build()
                 mESInterface = retrofit.create(ESInterface::class.java)
             }
             return mESInterface!!*/
        }
    }
}

