package com.nic.mparivahan.RC.RcInterface

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.Dl.Model.DlDetailsResp
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.RC.Model.RcModelsDet
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit


interface RcService
{
    @Headers("Content-Type: application/json","Accept: application/json")
   // @POST("service/viewdocInfo")
   // @POST("service/searchRC")

    @POST
    fun getRcValues(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun validateRc(@Url url:String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun UpdateVirtualRC(@Url url: String,
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
  @POST
    fun createVirtualDoc(@Url url:String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
   @POST
    fun getUserDetails(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun sharedDoc(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getSharedDoc(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun deletSharedDoc(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

   @Headers("Content-Type: application/json","Accept: application/json")
   @POST
    fun getVirtualDocDetails(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
   // @POST("mparivahan/virtualapi-stg/service/deactivateVirtualDocs")
    @POST
    fun deletMyDoc(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
  //  @POST("mparivahan/virtualapi-stg/service/updateVirtualDocs")
    @POST
    fun updateVirtualDoc(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>




    companion object {
        var mRcService: RcService? = null
        fun getInstance(context: Context): RcService
        {
            if (mRcService == null)
            {
                var okHttpClient =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                        {
                             OkHttpClient.Builder()
                                    .addInterceptor(EncryptionInterceptor(context))
                                    .addInterceptor(AuthInterceptor(context))
                                    .connectTimeout(2, TimeUnit.SECONDS)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                                 .certificatePinner(Contstant.getInsOfSSL())

                                    .build()

                        }
                else
                        {
                            OkHttpClient.Builder()
                                    .addInterceptor(EncryptionInterceptor(context))
                                    .addInterceptor(AuthInterceptor(context))
                                    .connectTimeout(2, TimeUnit.SECONDS)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                                    .certificatePinner(Contstant.getInsOfSSL())
                                    .build()

                        }


                val retrofit = Retrofit.Builder()
                    .baseUrl(NapixCons.getNexgenNrapi())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mRcService = retrofit.create(RcService::class.java)
            }
            return mRcService!!
        }

    }
}