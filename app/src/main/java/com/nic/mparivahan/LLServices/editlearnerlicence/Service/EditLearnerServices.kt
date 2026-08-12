package com.nic.mparivahan.LLServices.editlearnerlicence.Service

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.DetailsSuccessModal
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.EditInfoModal
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.FinalSubmitResponseModal
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.OtpSuccessModal
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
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

interface EditLearnerServices {


    @POST("sarathi/sarathiWS/EditApplicationService/getApplicationInfo")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getEditLearnerInfo(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @POST("sarathi/sarathiWS/EditApplicationService/confirm")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getOtp(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @POST("sarathi/sarathiWS/EditApplicationService/checkOTP")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun verifyOtp(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @POST("sarathi/sarathiWS/EditApplicationService/finalConfirm")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun finalSubmit(@Body request: RequestBody,
                    @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


//    @POST("sarathiWS/rsServices/EditApplicationService/getApplicationInfo")
//    @Headers("Accept:application/json", "Content-Type:application/json")
//    fun getEditLearnerInfo(
//        @Body params: RequestBody
//    ): Call<EditInfoModal>
//
//    @POST("sarathiWS/rsServices/EditApplicationService/confirm")
//    @Headers("Accept:application/json", "Content-Type:application/json")
//    fun getOtp(
//        @Body params: RequestBody
//    ): Call<OtpSuccessModal>
//
//    @POST("sarathiWS/rsServices/EditApplicationService/checkOTP")
//    @Headers("Accept:application/json", "Content-Type:application/json")
//    fun verifyOtp(
//        @Body params: RequestBody
//    ): Call<DetailsSuccessModal>
//
//    @POST("sarathiWS/rsServices/EditApplicationService/finalConfirm")
//    @Headers("Accept:application/json", "Content-Type:application/json")
//    fun finalSubmit(@Body params: RequestBody): Call<FinalSubmitResponseModal>

    companion object {

        var service: EditLearnerServices? = null

        fun getInstance(context: Context): EditLearnerServices {

            if (service == null) {

                var okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()


//                val okHttpClient = OkHttpClient.Builder()
//                    .connectTimeout(2, TimeUnit.MINUTES)
//                    .readTimeout(60, TimeUnit.SECONDS)
//                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
//                    .build()

//                val retrofit = Retrofit.Builder().baseUrl("https://delhigw.napix.gov.in/nic/parivahan/mparivahan/wrapperapi-stg/sarathi/")
//                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
//                    .build()
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()


                service = retrofit.create(EditLearnerServices::class.java)
            }
            return service!!
        }
    }
}