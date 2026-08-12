package com.nic.mparivahan.LLServices

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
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

interface LlInterface {

/*    @POST("sarathiWS/rsServices/llServicesApi/llServicesValiditycheck")
    @Headers("Accept:application/json", "Content-Type:application/json")
    //fun getLlData(@Body params: RequestBody): Call<GetllData>
    fun getLlData(@Body params: RequestBody): Call<FetchLlDetails>

    @POST("sarathiWS/rsServices/llServicesApi/applGenerationOfLLServices")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun duplicateLlInter(@Body params: RequestBody): Call<SubmitLlServiceAPI>

    @POST("sarathiWS/rsServices/llServicesApi/applGenerationOfLLServices")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun changeNameInter(@Body params: RequestBody): Call<SubmitLlServiceAPI>
 */

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/llServicesApi/llServicesValiditycheck")
    fun getLlData(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/llServicesApi/applGenerationOfLLServices")
    fun submitLlAPI(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    // Security API
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("citizen-stg/apis/generate")
    fun generate(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var mLlInterface: LlInterface? = null

        fun getInstance(context: Context): LlInterface {

            if (mLlInterface == null) {

                var okHttpClient = OkHttpClient.Builder()
                    .addNetworkInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

/*
                // Security API
                val retrofit = Retrofit.Builder().baseUrl("https://staging.parivahan.nic.in/")
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                var okHttpClient = OkHttpClient.Builder()
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl("http://164.100.69.249:8080/")
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
*/

                mLlInterface = retrofit.create(LlInterface::class.java)
            }
            return mLlInterface!!
        }
    }

}