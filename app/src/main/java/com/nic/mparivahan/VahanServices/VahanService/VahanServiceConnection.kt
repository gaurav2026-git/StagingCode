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
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface VahanServiceConnection {


    @Headers("Content-Type: application/json","Accept: application/json")
   // @POST("mparivahan/alertsapi-stg/service/sendSMSAlerts")
    @POST
     fun getSendOtpRes(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")

    @POST
    fun verifyOtpDetails(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getResendOtp(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>



    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/common/getv1ownerDetailsInurancePuccPermit")
    fun getRcValues(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    // need to be add the service on Napix -->
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun saveVahanLog(@Url url:String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun updateVahanLogs(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun monotringLog(@Url url:String,
                     @Body request: RequestBody,
                     @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    // Get url for door step -->
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/common/usertype")
    fun usertype(@Body request: RequestBody,
                 @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/common/vttransappl")
    fun vttransappl(@Body request: RequestBody,
                 @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {
        var languageService: VahanServiceConnection? = null
        fun getInstance(context: Context): VahanServiceConnection {


            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                         OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(20, TimeUnit.SECONDS)
                                .readTimeout(20, TimeUnit.SECONDS)
                                .writeTimeout(20, TimeUnit.SECONDS)
                                .addInterceptor(Contstant.Logs())
                               .certificatePinner(Contstant.getInsOfSSL())
                                .build()

                    }
            else
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(20, TimeUnit.SECONDS)
                                .readTimeout(20, TimeUnit.SECONDS)
                                .writeTimeout(20, TimeUnit.SECONDS)
                                .addInterceptor(Contstant.Logs())
                               .certificatePinner(Contstant.getInsOfSSL())
                               .build()

                    }



            if (languageService == null) {
                /*val retrofit = Retrofit.Builder().baseUrl("http://164.100.78.54/")*/
                val retrofit = Retrofit.Builder()
                    .baseUrl(NapixCons.getNapixVahan())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                languageService = retrofit.create(VahanServiceConnection::class.java)
            }
            return languageService!!
        }


        fun getInstancesVahanLog(context: Context): VahanServiceConnection {
            var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
            var okHttpClient = OkHttpClient.Builder()
                .addNetworkInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(30, TimeUnit.MINUTES)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS).addInterceptor(logging)
                .build()

            val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient).build()
            return retrofit.create(VahanServiceConnection::class.java)

        }
    }
}

