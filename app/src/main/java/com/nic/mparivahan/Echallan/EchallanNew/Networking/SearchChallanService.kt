package com.nic.mparivahan.Echallan.EchallanNew.Networking

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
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
import retrofit2.http.Url
import java.util.concurrent.TimeUnit


interface SearchChallanService {

    //@Headers("Content-Type: application/json")
    /*@Headers("Content-Type: application/x-www-form-urlencoded")
    @FormUrlEncoded
    @POST("get-challan-details")
    fun searchChallan(
        @Field("entity_type") entityType: String,
        @Field("entity_value") entityValue: String,
        @Field("offset") offset: Int,
        @Field("status") status: Int
    ): Call<SearchChallanModel>*/

    /*@Headers("Content-Type: application/json","Accept: application/json")
    @POST("get-challans-detail")
    fun searchChallanData(
        @Body requestBody: RequestBody, @Header("timestamp") timestamp: String
    ): Call<SecurityModle>*/

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("get-challans-detail")
    fun searchAllChallan(
        @Body requestBody: RequestBody, @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("get-challans-list")
    fun getChallanList(
        @Body requestBody: RequestBody, @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    /*@Headers("Content-Type: application/json","Accept: application/json")
    @POST("save-challan-payment-details")
    fun saveChallanPayment(@Body reqBody: JsonObject): Call<SavePaymentModel>*/

    /*@Headers("Content-Type: application/json")
    @POST("verify-challan-payment-details")
    fun verifyChallanPayment(@Body reqBody: JsonObject): Call<VerifyPaymentModel>
*/

    /*@Headers("Content-Type: application/json","Accept: application/json")
    @POST("demoverify-challan-payment-details")
    fun demoVerifyChallanPayment(
        @Body reqBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>*/

    /*
        Verify Payment On Production
     */

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("verify-challan-payment-details")
    fun verifyChallanPayment(
        @Body reqBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    /*@Headers("Content-Type: application/json","Accept: application/json")
    @POST("update-challan-payment-status")
    fun updateChallanPaymentStatus(@Body reqBody: JsonObject): Call<UpdateChallanPaymentModel>*/

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("get-vcourt-challan-details")
    fun getVirtualChallanDetails(
        @Body reqBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    /* @Headers("Content-Type: application/json")
     @POST("audit/apis/saveEchallanLogDetails/v1.0")
     fun saveEchallanLog(@Body request: RequestBody): Call<SaveEchallanLogModel>*/

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("saveEchallanLogDetails")
    fun saveEchallanLog(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("updateEchallanLogDetails")
    fun updateEchallanLog(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("payment-etrans-pgi")
    fun paymentEtransPgi(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("verify-challan-etrans-pgi-payment-details")
    fun verifyEtransPgiPayment(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("get-challan-pdf")
    fun getChallanPdf(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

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

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("initiateNgmpPayment")
    fun newInitPayment(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("verifyNgmpPayment")
    fun newVerifyPayment(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("afterNgmpPayment")
    fun newAfterPayment(
        @Body requestBody: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var serviceEchallan: SearchChallanService? = null

        fun getInstancesEchallanLog(context: Context): SearchChallanService {
            val okHttpClient = OkHttpClient.Builder()
                .addNetworkInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(60, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                .build()

            val retrofit =
                Retrofit.Builder().baseUrl(NapixCons.getEchallanLogUrl())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient).build()
            return retrofit.create(SearchChallanService::class.java)

        }

        fun getInstanceForEchallan(context: Context): SearchChallanService {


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


            if (serviceEchallan == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getEchallanNewUrl())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient)
                    .build()

                serviceEchallan = retrofit.create(SearchChallanService::class.java)
            }

            return serviceEchallan!!
        }
    }
}