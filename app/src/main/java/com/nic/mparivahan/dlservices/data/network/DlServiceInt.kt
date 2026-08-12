package com.nic.mparivahan.dlservices.data.network

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.Model.DLResWithODob
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface DlServiceInt {

    @Headers("Content-Type: application/json","Accept: application/json")
    //  @POST("mparivahan/nrapi-stg/service/getDLLicence")
    @POST
    fun getDlDetails_new(@Url url: String,
                         @Body request: RequestBody,
                         @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


/*    @Headers("Content-Type: application/json")
    @POST("alerts/apis/sendSMSAlerts/v1.0")
    fun getSendOtpRes(@Body request: RequestBody): Call<SendOtpResult>*/

    @Headers("Content-Type: application/json","Accept: application/json")
    //@POST("mparivahan/alertsapi-stg/service/sendSMSAlerts")
    @POST
    fun getSendOtpRes(@Url url: String,
                      @Body request: RequestBody,
                      @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


/*    @Headers("Content-Type: application/json")
    @POST("alerts/apis/reSendSMSAlerts/v1.0")
    fun getResendOtp(@Body request: RequestBody): Call<ResendOtp>*/



    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getResendOtp(@Url url: String,
                     @Body request: RequestBody,
                     @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun verifyOtpDetails(@Url url:String,
                         @Body request: RequestBody,
                         @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getDLdetForGivenDLNumber")
    fun getEligibleServices(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getDLLastEndRTODetForGivenDLNumber")
    fun getLastEndorsedRTO(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    // @POST("mparivahan/masterapi-stg/service/getStateMaster")
    @POST
    fun getCurrentState(@Url url:String,
                        @Body request: RequestBody,
                        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    /*@POST("sarathi/sarathiWS/getSeRtosList/allRto")*/
    @POST("sarathi/sarathiWS/getSeRtosList/rtos")
    fun getCurrentRTO(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("sarathi/sarathiWS/getSeStatesList/getS4customstDet")
    fun getCustomState(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var mDlServiceInt: DlServiceInt? = null
        fun getDlInstance(context: Context): DlServiceInt {

            var okHttpClient = OkHttpClient.Builder()
                    .addNetworkInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS)
                    .addInterceptor(Contstant.Logs())
                 //   .certificatePinner(Contstant.getInsOfSSL())
                    .build()

            if (mDlServiceInt == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                        .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                        .build()
                mDlServiceInt = retrofit.create(DlServiceInt::class.java)
            }
            return mDlServiceInt!!
        }
    }

}

