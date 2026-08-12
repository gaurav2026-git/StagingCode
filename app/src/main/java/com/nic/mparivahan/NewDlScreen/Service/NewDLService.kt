package com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NewDlScreen.Modal.CheckLLExitModal
import com.nic.mparivahan.NewDlScreen.Modal.DrivingSchoolModal
import com.nic.mparivahan.NewDlScreen.Modal.SubmitDlResponseModal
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

interface NewDLService {

    /*@POST("sarathiWS/rsServices/newDLApplServices/getLLonLLDOB")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun checkLLExitOrNot(
        @Body params: RequestBody
    ): Call<CheckLLExitModal>

    @POST("sarathiWS/rsServices/saveNewDLApplicationService/saveNewDLApplDet")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun submitDlRequest(@Body params: RequestBody): Call<SubmitDlResponseModal>


    @POST("sarathiWS/rsServices/newDLApplServices/stateWiseDSchoolList")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getDrivingSchoolList(@Body params: RequestBody) : Call<DrivingSchoolModal>*/

    //For Napix Api
    @POST("sarathi/sarathiWS/newDLApplServices/getLLonLLDOB")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun checkLLExitOrNot(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @POST("sarathi/sarathiWS/saveNewDLApplicationService/saveNewDLApplDet")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun submitDlRequest(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @POST("sarathi/sarathiWS/newDLApplServices/stateWiseDSchoolList")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getDrivingSchoolList(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var service: NewDLService? = null
        var otpService: NewDLService? = null

        fun getInstance(context: Context): NewDLService {

            if (service == null) {

                val okHttpClient = OkHttpClient.Builder()
                    //.addNetworkInterceptor(EncryptionInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl("http://164.100.69.249:8080/")
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                service = retrofit.create(NewDLService::class.java)
            }
            return service!!
        }

        fun getOtpInstance(context: Context): NewDLService {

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
                otpService = retrofit.create(NewDLService::class.java)
            }
            return otpService!!
        }
    }
}