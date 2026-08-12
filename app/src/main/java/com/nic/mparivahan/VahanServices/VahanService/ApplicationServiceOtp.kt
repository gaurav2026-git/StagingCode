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


interface ApplicationServiceOtp {

    @Headers("Content-Type: application/json","Accept: application/json")
    //@POST("mparivahan/alertsapi/service/sendSMSAlerts")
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
    fun getResendOtp(@Url url: String, @Body request: RequestBody,
                     @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


   /* @Headers("Content-Type: application/json")
    @POST("service/getApplDetails")
    fun getApplicationDetails(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>*/

    @Headers("Content-Type: application/json","Accept: application/json")
//    @POST("vahan/knowapplservice/knowappl/fetchyourApplDetails")
   // @POST("knowappl/fetchyourApplDetails")
@POST
    fun getApplicationDetails(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getApplicationDetailsUsingRc(@Url url:String,@Body request: RequestBody,
                                     @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/bookappointment/getreprintreceiptdetails")
    fun downloadAppoinment(@Body request: RequestBody, @Header("timestamp") timestamp: String): Call<SecurityModle>


    companion object {

        var otpService: ApplicationServiceOtp? = null
        fun getInstance(context: Context): ApplicationServiceOtp {

            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(30, TimeUnit.SECONDS)
                                .readTimeout(30, TimeUnit.SECONDS)
                                .writeTimeout(30, TimeUnit.SECONDS)
                                .addInterceptor(Contstant.Logs())
                            //    .certificatePinner(Contstant.getInsOfSSL())
                                .build()

                    }
            else
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(30, TimeUnit.SECONDS)
                                .readTimeout(30, TimeUnit.SECONDS)
                                .writeTimeout(30, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                            //    .certificatePinner(Contstant.getInsOfSSL())

                                .build()
                    }




            if (otpService == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient)
                    .build()
                otpService = retrofit.create(ApplicationServiceOtp::class.java)
            }
            return otpService!!
        }
    }
}