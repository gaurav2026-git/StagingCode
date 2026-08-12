package com.nic.mparivahan.bulkChallan.wrap

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.bulkChallan.models.AfterPaymentRequest
import com.nic.mparivahan.bulkChallan.models.AfterPaymentResponse
import com.nic.mparivahan.bulkChallan.models.IniApiResponse
import com.nic.mparivahan.bulkChallan.models.MobSearchPojo
import com.nic.mparivahan.bulkChallan.models.OtpSendMob
import com.nic.mparivahan.bulkChallan.models.VerifyPaymentRequest
import com.nic.mparivahan.bulkChallan.models.VerifyPaymentResponse
import com.nic.mparivahan.bullChallan.models.IniPaymentReq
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

interface bulkinterface {

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("ngec/ngecapi/ngmpMultipleChallanAfterPayment")
    fun paymentAfter(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("ngec/ngecapi/verifyNgmpPayment")
    fun paymentVerify(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("ngec/ngecapi/initiateNgmpMultipleChallanPayment")
    fun paymentBefore(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("ngec/ngecapi/get-fleet-challan-details")
    fun getfeetList(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json",  "Content-Type:application/json")
    @POST("vahan/vahancapi/common/getvehiclevalidityDetails")
    fun updatedMobDetails(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json",  "Content-Type:application/json")
    @POST("vahan/vahancapi/common/getvehiclevalidity")
    fun mobDetails(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Accept:application/json",  "Content-Type:application/json")
    @POST("vahan/vahancapi/common/mobileOtp")
    fun mobOtp(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json",  "Content-Type:application/json")
    @POST("vahan/vahancapi/common/verifyOtp")
    fun mobOtpVerify(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {

        var mbulkInterface: bulkinterface? = null

        fun mInterface(context: Context): bulkinterface {

            val okHttpClient =

                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    OkHttpClient.Builder()
                        .addNetworkInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                        .build()

                } else {
                    OkHttpClient.Builder()
                        .addNetworkInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                        .build()
                }

            if (mbulkInterface == null) {
                val retrofit = Retrofit.Builder()
                    .baseUrl(NapixCons.getNapixVahan())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient)
                    .build()

                mbulkInterface = retrofit.create(bulkinterface::class.java)
            }

            return mbulkInterface!!
        }
    }
}