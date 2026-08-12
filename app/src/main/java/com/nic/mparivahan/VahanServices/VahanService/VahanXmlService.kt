package com.nic.mparivahan.VahanServices.VahanService

import com.nic.mparivahan.VahanServices.VahanModel.*
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface VahanXmlService
    {
        @GET("vahancapi-common/api/perparedocument/{state_code}/{appl_no}/{rc_no}/{purpose_code}")
        fun getDmsUrl(@Path("state_code") state_code:String,@Path("appl_no") appl_no:String,@Path("rc_no") rc_no:String,@Path("purpose_code") purpose_code:String): Call<DmsUrlModle>

        companion object
        {
            var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
            var okHttpClient = OkHttpClient.Builder()
                    .connectTimeout(15, TimeUnit.SECONDS)
                    .readTimeout(15, TimeUnit.SECONDS)
                    .writeTimeout(15, TimeUnit.SECONDS).addInterceptor(logging)
                    .build()

            var languageService: VahanXmlService? = null
            fun getInstance() : VahanXmlService
            {
                if (languageService == null)
                {
                    val retrofit = Retrofit.Builder().baseUrl("").addConverterFactory(GsonConverterFactory.create())
                            .client(okHttpClient)
                            .build()
                    languageService = retrofit.create(VahanXmlService::class.java)
                }
                return languageService!!
            }
        }
    }

