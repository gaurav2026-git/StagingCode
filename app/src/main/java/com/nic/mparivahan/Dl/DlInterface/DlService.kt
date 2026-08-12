package com.nic.mparivahan.Dl.DlInterface

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.Dl.Model.DlDetailsResp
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


interface DlService {

    @Headers("Content-Type: application/json","Accept: application/json")
   // @POST("service/getDLLicence")
    @POST
    fun getDlDetails_new(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
  //  @POST("mparivahan/virtualapi-stg/service/createVirtualDocs")
    @POST
    fun createVirtualDoc(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
   // @POST("service/getDLLicence")
    @POST
    fun getDlDetailsWitoutDOB(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
   // @POST("service/getDLLicence")
    @POST
    fun getDlDetailsForRecentSearch(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
   // @POST("service/getDLLicence")
    @POST
    fun dldetailWithOutDob(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
   // @POST("mparivahan/virtualapi-stg/service/updateVirtualDocs")
    fun updateVirtualDl(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {
        var mDlService: DlService? = null
        fun getInstance(context: Context): DlService {

            if (mDlService == null) {

                var okHttpClient =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                        {
                            OkHttpClient.Builder()
                                    .addInterceptor(EncryptionInterceptor(context))
                                    .addInterceptor(AuthInterceptor(context))
                                    .connectTimeout(2, TimeUnit.MINUTES)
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
                                    .connectTimeout(2, TimeUnit.MINUTES)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                                    .certificatePinner(Contstant.getInsOfSSL())
                                    .build()

                        }

                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexgenNrapi())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mDlService = retrofit.create(DlService::class.java)
            }
            return mDlService!!
        }
    }

}

