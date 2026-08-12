package com.nic.mparivahan.DLServicesAuth.eKyc.NewService

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.eKyc.NewService.NewServPojo.ServPojo
import com.nic.mparivahan.Security.EncryptionInterceptor
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import java.util.concurrent.TimeUnit

//interface NewServiceInterface {
//
//    @POST("dladharvalidation/apis/services/multiserauth")
//    fun newServInter(@Body request: RequestBody): Call<ServPojo>
//
//    companion object {
//
//        var mNewServiceInterface: NewServiceInterface? = null
//
//        fun getInstance(context: Context): NewServiceInterface {
//
//            if (mNewServiceInterface == null) {
//
//                var okHttpClient = OkHttpClient.Builder()
//                    .connectTimeout(2, TimeUnit.MINUTES)
//                    .readTimeout(60, TimeUnit.SECONDS)
//                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
//                    .build()
//
//                val retrofit = Retrofit.Builder().baseUrl("https://staging.parivahan.gov.in/")
//                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
//                    .build()
//
//                mNewServiceInterface = retrofit.create(NewServiceInterface::class.java)
//            }
//            return mNewServiceInterface!!
//        }
//    }
//
//}