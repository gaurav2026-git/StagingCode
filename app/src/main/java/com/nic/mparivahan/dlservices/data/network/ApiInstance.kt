package com.nic.mparivahan.dlservices.data.network

import android.content.Context
import com.nic.mparivahan.APIController
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory
import java.util.concurrent.TimeUnit


class ApiInstance {

    companion object {

        var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)

        var okHttpClient = OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
            .build()

        var okHttpClientUnsafe = UnsafeOkHttpClient.getUnsafeOkHttpClient()

        fun getApiSarathiInstance(): Retrofit{
            return Retrofit.Builder()
                .baseUrl(APIController.getInstance().sarthiDMSUrl())
                .addConverterFactory(ScalarsConverterFactory.create())
                .addConverterFactory(GsonConverterFactory.create()).client(okHttpClientUnsafe)
                .build();
        }

        fun getInstance(context: Context): Retrofit {

            var okHttpClient = OkHttpClient.Builder()
                .addInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                .build()

            return Retrofit.Builder()
                .baseUrl(NapixCons.getNapixSarth())
                .addConverterFactory(GsonConverterFactory.create())
                .client(okHttpClient)
                .build()
        }


    }
}