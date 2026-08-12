package com.nic.mparivahan.DLServicesAuth.CheckEligibility

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.Forms.FormOnePojo
import com.nic.mparivahan.DLServicesAuth.Model.ServiceCheckPojo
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

interface FromEligCheck {

    //    @Headers("Content-Type: application/xml")
    @POST("sarathiWS/ServicesOnDL/checkFORM1ReqFOrDLServReq")
    fun FormOneInter(@Body body: RequestBody?): Call<FormOnePojo>

    //@Headers("Content-Type: application/xml")
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/checkFORM1ReqFOrDLServReq")
    fun FormOneInter(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>
    /*
        @POST("sarathiWS/rsServices/ServicesOnDL/checkSelctedTransAllowdForST")
        fun ServiceCheck(@Body body: RequestBody?): Call<ServiceCheckPojo>
    */
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/checkSelctedTransAllowdForST")
    fun ServiceCheck(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var mFromEligCheck: FromEligCheck? = null

        fun getInstanceFormOne(context: Context): FromEligCheck {

            if (mFromEligCheck == null) {

                /*

                                var okHttpClient = OkHttpClient.Builder()
                                    .connectTimeout(2, TimeUnit.MINUTES)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                                    .build()

                                val retrofit = Retrofit.Builder().baseUrl("http://164.100.69.249:8080/")
                                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                                    .build()

                */
                val okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                mFromEligCheck = retrofit.create(FromEligCheck::class.java)
            }
            return mFromEligCheck!!
        }

        fun instServiceCheck(context: Context): FromEligCheck {

            if (mFromEligCheck == null) {

                /*                var okHttpClient = OkHttpClient.Builder()
                                    .connectTimeout(2, TimeUnit.MINUTES)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                                    .build()*/

                var okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()


                mFromEligCheck = retrofit.create(FromEligCheck::class.java)
            }
            return mFromEligCheck!!
        }
    }

}