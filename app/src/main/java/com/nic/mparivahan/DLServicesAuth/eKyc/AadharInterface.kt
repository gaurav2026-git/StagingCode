package com.nic.mparivahan.DLServicesAuth.eKyc

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Pojo.ServiceSubmitResponse
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.eKyc.Pojo.CheckByState
import com.nic.mparivahan.DLServicesAuth.eKyc.Pojo.SubmitAdharApi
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


interface AadharInterface {

    /*
        @POST("dladharvalidation/apis/services/checkadharauth")
        fun adharInter(@Body request: RequestBody): Call<CheckByState>

        @POST("dladharvalidation/apis/services/ekyc-validate")
        fun adharFinalApi(@Body request: RequestBody): Call<SubmitAdharApi>

    */

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("apis/sarathi/dladharvalidation/apis/services/checkadharauth")
    fun adharInter(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("apis/sarathi/dladharvalidation/apis/services/ekyc-validate")
    fun adharFinalApi(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    // MultiService
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("apis/sarathi/dladharvalidation/apis/services/multiserauth")
    fun newServInter(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var mAadharInterface: AadharInterface? = null

        fun getInstance(context: Context): AadharInterface {

            if (mAadharInterface == null) {

                var okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

/*                val retrofit = Retrofit.Builder().baseUrl("https://staging.parivahan.gov.in/")
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()*/
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                mAadharInterface = retrofit.create(AadharInterface::class.java)
            }
            return mAadharInterface!!
        }
    }

}