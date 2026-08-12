package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationService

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
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit


interface TOBuyerApplicationService {
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/to/fetchservices")
    fun getApplicantDetail(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/to/fetchserviceregnandchassis")
    fun getSelledetailsByRcChassis(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String): Call<SecurityModle>


    companion object {
        var languageService: TOBuyerApplicationService? = null
        var stagingApplicationService: TOBuyerApplicationService? = null
        fun getInstance(context: Context): TOBuyerApplicationService {
            var okHttpClient =
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                {
                    OkHttpClient.Builder()
                      .addInterceptor(EncryptionInterceptor(context))
                       .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(30, TimeUnit.SECONDS)
                        .writeTimeout(30, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                        .build()

                }
                else
                {
                    OkHttpClient.Builder()
                        .addInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(30, TimeUnit.SECONDS)
                        .writeTimeout(30, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                        .build()
                }
            if (languageService == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient)
                    .build()
                languageService = retrofit.create(TOBuyerApplicationService::class.java)
            }
            return languageService!!
        }

    }
}