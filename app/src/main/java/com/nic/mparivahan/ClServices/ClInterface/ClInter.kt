package com.nic.mparivahan.ClServices.ClInterface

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
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit

interface ClInter {

/*
    @POST("sarathiservice/rsServices/conductorLicense/getCLData/{cl}/{db}")
    fun getCLData(@Path("cl") cl: String, @Path("db") db: String): Call<GetClPojo>

    @POST("sarathiservice/rsServices/conductorLicense/getCLOnServices")
    fun submitService(@Body request: RequestBody): Call<ServiceSubmitResponse>

    @POST("sarathiWS/rsServices/ServicesOnDL/getHZHillDrivingSchoolsForST")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getHZHill(@Body params: RequestBody): Call<HillTrResponse>


    @POST("sarathiWS/rsServices/CancelLLAppMobile/cancelLLAppMob")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun applCancel(@Body params: RequestBody): Call<CancelAppPojo>

    @POST("slots/rsServices/LLAppmntDetForMbl/getLLdetails")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getDLDetailsForCancelAppl(@Body params: RequestBody): Call<DLDetailsForCancelApplPojo>

    @POST("sarathiservice/rsServices/newclservice/newCL")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun newClInterface(@Body params: RequestBody): Call<NewClPojo>
*/



    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/rsServices/imgVerifaction/imgVerify")
    fun verifyImage(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getHZHillDrivingSchools")
    fun getHZHill(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiservice/rsServices/conductorLicense/getCLOnServices")
    fun submitService(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiservice/rsServices/newclservice/newCL")
    fun newClInterface(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/CancelLLAppMobile/cancelLLAppMob")
    fun applCancel(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/slots/rsServices/LLAppmntDetForMbl/getLLdetails")
    fun getDLDetailsForCancelAppl(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiservice/rsServices/conductorLicense/getCLData")
    fun getCLData(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var mClInter: ClInter? = null

        fun getInstance(context: Context): ClInter {

            if (mClInter == null) {

                var okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

/*
                var okHttpClient = OkHttpClient.Builder()
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl("http://164.100.69.249:8080/")
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
*/


                mClInter = retrofit.create(ClInter::class.java)
            }
            return mClInter!!
        }
    }

}