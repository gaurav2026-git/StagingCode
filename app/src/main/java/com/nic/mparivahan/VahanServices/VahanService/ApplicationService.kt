package com.nic.mparivahan.VahanServices.VahanService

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
import retrofit2.http.*
import java.util.concurrent.TimeUnit


interface ApplicationService
{

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/dispose/detaildisposeapplication")
    fun getDetailsDisposeApp(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>



    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/dispose/getListOfDisposeApplication")
    fun verifyOtp(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/dispose/disposeApplication")
    fun disposeApplication(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
   // @POST("mparivahan/alertsapi/service/sendSMSAlerts")
    @POST
    fun getSendOtpRes(@Url url: String, @Body request: RequestBody,
                      @Header("timestamp") timestamp: String
    ): Call<SecurityModle>



    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun verifyOtpDetails(@Url url: String, @Body request: RequestBody,
                         @Header("timestamp") timestamp: String
    ): Call<SecurityModle>



    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getResendOtp(
            @Url url: String,@Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/common/showDetailByReg_No")
    fun getDetailsByRegNo(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/common/showDetailByTrans_No")
    fun getDetailsByTransNo(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    /*
       Check Tax Break For Pending Transaction
    */
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/common/getTaxBreakUp")
    fun getPendingTransTaxBreak(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String): Call<SecurityModle>

    /*
        Verify From Bank
     */
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/common/checkToBank")
    fun verifyPendingPayment(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String): Call<SecurityModle>

    /*
        Verify From Bank New
     */
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/common/checkToBankV1")
    fun verifyPendingPaymentNew(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String): Call<SecurityModle>


    companion object {
        var languageService: ApplicationService? = null
        var stagingApplicationService: ApplicationService? = null

        fun getInstance(context: Context): ApplicationService {

            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(60, TimeUnit.SECONDS)
                                .readTimeout(30, TimeUnit.SECONDS)
                                .writeTimeout(30, TimeUnit.SECONDS)
                                .addInterceptor(Contstant.Logs())
                               .certificatePinner(Contstant.getInsOfSSL())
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
                                .certificatePinner(Contstant.getInsOfSSL())
                                .build()
                    }
            if (languageService == null)
            {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                        .addConverterFactory(GsonConverterFactory.create())
                        .addConverterFactory(ScalarsConverterFactory.create())
                        .client(okHttpClient)
                        .build()
                languageService = retrofit.create(ApplicationService::class.java)
            }
            return languageService!!
        }

    }
}