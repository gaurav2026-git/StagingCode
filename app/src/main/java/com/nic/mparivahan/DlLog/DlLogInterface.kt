package com.nic.mparivahan.dlservices.DlLog

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DlLog.kycPackage.Pojo.ResponsePojo
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit

interface DlLogInterface {

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("service/saveSarathiLogDetails")

    fun saveSarathiLog(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("apis/sarathi/dladharvalidation/apis/services/saveaotpreq")
    fun saveOtpReqInter(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("apis/sarathi/dladharvalidation/apis/services/saveaotpres")
    fun saveOtpResInter(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("apis/sarathi/dladharvalidation/apis/services/saveekycreq")
    fun saveKycReq(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("apis/sarathi/dladharvalidation/apis/services/saveadhardtls")
    fun saveKycRes(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

/*

    @POST("dladharvalidation/apis/services/saveaotpreq")
    fun saveOtpReqInter(@Body params: RequestBody): Call<ResponsePojo>

    @POST("dladharvalidation/apis/services/saveaotpres")
    fun saveOtpResInter(@Body params: RequestBody): Call<ResponsePojo>

    @POST("dladharvalidation/apis/services/saveekycreq")
    fun saveKycReq(@Body params: RequestBody): Call<ResponsePojo>

    @POST("dladharvalidation/apis/services/saveauthekycres")
    fun saveKycRes(@Body params: RequestBody): Call<ResponsePojo>

*/

    companion object {

        var mDlLogInterface: DlLogInterface? = null

        fun getInstancesDlLog(context: Context): DlLogInterface {

            var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)

            var okHttpClient = OkHttpClient.Builder()
                .addNetworkInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                .build()

            val retrofit =
                Retrofit.Builder().baseUrl(NapixCons.getNexgenAudit())
                    .addConverterFactory(
                        GsonConverterFactory.create()
                    ).client(okHttpClient).build()
            return retrofit.create(DlLogInterface::class.java)

        }

        var ekyc: DlLogInterface? = null

        fun kyc_instance(context: Context): DlLogInterface {

            if (ekyc == null) {

                var okHttpClient = OkHttpClient.Builder()
                    .addNetworkInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                ekyc = retrofit.create(DlLogInterface::class.java)
            }
            return ekyc!!
        }
    }

}