package com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Pojo.SubmitResponse
import com.nic.mparivahan.Conts.Contstant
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

interface SubmitInterface {

    //@Headers("Content-Type: application/xml")
    /*@POST("sarathiWS/rsServices/formOneServices/submitFormOne")
    fun SubmitFunction(@Body body: RequestBody?): Call<SubmitResponse>*/

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("sarathi/sarathiWS/formOneServices/submitFormOne")
    fun SubmitFunction(@Body body: RequestBody, @Header("timestamp") timestamp: String): Call<SecurityModle>


    companion object {

        var mSubmitInterface: SubmitInterface? = null

        fun submitFormInstance(context: Context): SubmitInterface {

            if (mSubmitInterface == null) {

                /*var okHttpClient = OkHttpClient.Builder()
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()*/

                val okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()
//NapixCons.getNapixSarth()
                //http://164.100.69.249:8080/
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()


                mSubmitInterface = retrofit.create(SubmitInterface::class.java)
            }
            return mSubmitInterface!!
        }
    }

}