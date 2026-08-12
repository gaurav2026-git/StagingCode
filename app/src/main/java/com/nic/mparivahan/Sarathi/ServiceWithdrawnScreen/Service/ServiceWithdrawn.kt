package com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service

import android.content.Context
import com.google.gson.JsonObject
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.DetailsSuccessModal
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

interface ServiceWithdrawn {

    /*@POST("sarathiWS/rsServices/ServiceWithdrawn/eligibilityCheck")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getApplicationDetails(
        @Body params: RequestBody
    ): Call<CheckApplicationEligibilityModal>*/

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST
    fun getSendOtpRes(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST
    fun getResendOtp(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST
    fun verifyOtpDetails(
        @Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    /*@POST("sarathiWS/rsServices/ServiceWithdrawn/appliedListOfServices")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getAppliedListOfService(
        @Body params: RequestBody
    ): Call<AppliedServiceListModal>*/


    @POST("sarathiWS/rsServices/EditApplicationService/checkOTP")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun verifyOtp(
        @Body params: RequestBody
    ): Call<DetailsSuccessModal>

    /*@POST("sarathiWS/rsServices/ServiceWithdrawn/beforeWithdrawn")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun validateService(@Body jsonObject: JsonObject): Call<ValidateWithDrawanServiceModal>

    @POST("sarathiWS/rsServices/ServiceWithdrawn/withdrawn")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun submitWithDrawn(@Body jsonObject: JsonObject): Call<ValidateWithDrawanServiceModal>

    @GET("sarathiWS/rsServices/ServiceWithdrawn/reasonsForServiceWihdrawn")
    fun getReason(): Call<ReasonModal>*/

    //For Napix Api
    @POST("sarathi/sarathiWS/ServiceWithdrawn/eligibilityCheck")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getApplicationDetails(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @POST("sarathi/sarathiWS/ServiceWithdrawn/appliedListOfServices")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getAppliedListOfService(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @POST("sarathi/sarathiWS/ServiceWithdrawn/beforeWithdrawn")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun validateService(@Body jsonObject: JsonObject, @Header("timestamp") timestamp: String): Call<SecurityModle>

    @POST("sarathi/sarathiWS/ServiceWithdrawn/withdrawn")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun submitWithDrawn(@Body jsonObject: JsonObject, @Header("timestamp") timestamp: String): Call<SecurityModle>

    @POST("sarathi/sarathiWS/ServiceWithdrawn/reasonsForServiceWihdrawn")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getReason(@Body jsonObject: JsonObject,@Header("timestamp") timestamp: String): Call<SecurityModle>

    companion object {

        var service: ServiceWithdrawn? = null
        var otpService: ServiceWithdrawn? = null

        fun getInstance(context: Context): ServiceWithdrawn {

            if (service == null) {

                val okHttpClient = OkHttpClient.Builder()
                    //.addNetworkInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                service = retrofit.create(ServiceWithdrawn::class.java)
            }
            return service!!
        }

        fun getOtpInstance(context: Context): ServiceWithdrawn {

            val okHttpClient = OkHttpClient.Builder()
                .addNetworkInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                .build()

            if (otpService == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                otpService = retrofit.create(ServiceWithdrawn::class.java)
            }
            return otpService!!
        }
    }
}