package com.nic.mparivahan.dlservices.RenewalCOA

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.dlservices.data.network.UnsafeOkHttpClient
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

interface RenCOAInterface {

    /*  @Headers("Content-Type: application/json")
        @POST("sarathiWS/rsServices/ServicesOnDL/getAckDetForGivenDLNumber")*/

    @Headers("Content-Type: application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")

    fun renewalDlCOAInterface(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")

    fun repCOAInterface(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")

    fun DupChangeAdd(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var mRenCOAInterface: RenCOAInterface? = null
        var okHttpClientUnsafe = UnsafeOkHttpClient.getUnsafeOkHttpClient()

        fun getInstance(context: Context): RenCOAInterface {

            var okHttpClient = OkHttpClient.Builder()
                .addNetworkInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
              //  .certificatePinner(Contstant.getInsOfSSL())
                .addInterceptor(Contstant.Logs())
                .build()

            if (mRenCOAInterface == null) {
                //val retrofit = Retrofit.Builder().baseUrl("https://164.100.94.236:8443/")
                val retrofit =
                    Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                        .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                        .build()
                mRenCOAInterface = retrofit.create(RenCOAInterface::class.java)
            }
            return mRenCOAInterface!!
        }
    }
}

