package com.nic.mparivahan.VahanServices.DuplicateFitness

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit


interface DuplicateFitnessService {

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/dupfitness/saveduplicatefitnessdraft")
    fun sendReqForDFC(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/rcservice/rcsurrenderdraft")
    fun sendReqForRCS(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/rcservice/rccanceldraft")
    fun sendReqForRCC(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/permit/duppermitdraft")
    fun sendReqForDP(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/permit/getPermitDocumentList")
    fun sendReqDupList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/rcservice/rcreleasedraft")
    fun sendReqForRCR(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/permit/temppermitdetails")
    fun temPermit(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/permit/calculatevalidupto")
    fun calculateValidupto(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/permit/searchgoodstype")
    fun searchgoodstype(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/permit/savetempdraftappl")
    fun sendReqTemPermit(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/fees/getPermitFeeDetails")
    fun getPermitFees(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/permit/specialpermitdetails")
    fun specialPermitDetails(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/permit/spl-calculatevalidupto")
    fun calculateValidUptoSpPermit(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/permit/savespldraftappl")
    fun saveDraftApplSpPermit(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {
        var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
        var languageService: DuplicateFitnessService? = null
        fun getInstance(context: Context): DuplicateFitnessService {

            if (languageService == null) {


                val okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                        OkHttpClient.Builder()
                            .addNetworkInterceptor(EncryptionInterceptor(context))
                            .addInterceptor(AuthInterceptor(context))
                            .connectTimeout(60, TimeUnit.SECONDS)
                            .readTimeout(60, TimeUnit.SECONDS)
                            .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                            .build()

                    } else {
                        OkHttpClient.Builder()
                            .addNetworkInterceptor(EncryptionInterceptor(context))
                            .addInterceptor(AuthInterceptor(context))
                            .connectTimeout(60, TimeUnit.SECONDS)
                            .readTimeout(60, TimeUnit.SECONDS)
                            .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                            .build()

                    }


                val retrofit =
                    Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                        .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                        .build()
                languageService = retrofit.create(DuplicateFitnessService::class.java)
            }
            return languageService!!
        }
    }
}

