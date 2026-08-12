package com.nic.mparivahan.DLServicesAuth.Forms

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface FormsInterface {

/*
    @POST("sarathiservice/rsServices/ServiceOnPrint/getForm2Data/MTU4MzkyMQ==/MjEtMDMtMTk3Mw==")
    fun getForms(@Body request: RequestBody): Call<FormsPojo>
*/

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathiservice/rsServices/ServiceOnPrint/getForm2Data/{apl}/{db}")
    fun getForm2Data(@Path("apl") apl: String, @Path("db") db: String): Call<FormsPojo>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathiservice/rsServices/ServiceOnPrint/getForm1AData/{apl}/{db}")
    fun getForm1AData(@Path("apl") apl: String, @Path("db") db: String): Call<FormsPojo>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathiservice/rsServices/ServiceOnPrint/getForm1Data/{apl}/{db}")
    fun getForm1Data(@Path("apl") apl: String, @Path("db") db: String): Call<FormsPojo>

    companion object {


        var mFormsInterface: FormsInterface? = null

        fun getInstance(context: Context): FormsInterface {

            if (mFormsInterface == null) {

                var okHttpClient = OkHttpClient.Builder()
                    //.addNetworkInterceptor(EncryptionInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()


                when {
                    Contstant.Nexgendebug -> {
                        val retrofit = Retrofit.Builder().baseUrl("http://164.100.69.249:8080/")
                            .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                            .build()
                        mFormsInterface = retrofit.create(FormsInterface::class.java)

                    }
                    else -> {
                        val retrofit = Retrofit.Builder().baseUrl("https://sarathi.parivahan.gov.in/")
                            .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                            .build()
                        mFormsInterface = retrofit.create(FormsInterface::class.java)

                    }
                }
            }
            return mFormsInterface!!
        }
    }

}