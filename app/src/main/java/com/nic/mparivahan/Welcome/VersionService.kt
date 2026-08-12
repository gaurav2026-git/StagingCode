package com.nic.mparivahan.Welcome


import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.DecryptionInterceptor
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit


interface VersionService {

    // @Headers("Content-Type: application/json")
  //  @POST("mparivahan/secure-version/service/getVersion")
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getVersion(@Url url:String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getServiceEnabledStates")
    fun getServiceEnabledStates(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getStateMaster")
    fun getStateMasterList(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST
    fun getBannerList(@Url url: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var okHttpClient = OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
            .build()

        var versionService: VersionService? = null
        var currentTime: String = System.currentTimeMillis().toString()
        fun getInstance(context: Context): VersionService
        {

            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(5, TimeUnit.SECONDS)
                                .readTimeout(5, TimeUnit.SECONDS)
                                .writeTimeout(5, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                         //     .certificatePinner(Contstant.getInsOfSSL())

                                .build()

                    }
            else
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(5, TimeUnit.SECONDS)
                                .readTimeout(5, TimeUnit.SECONDS)
                                .writeTimeout(5, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                          //      .certificatePinner(Contstant.getInsOfSSL())
                                .build()

                    }

            if (versionService == null)
            {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexGenMaster())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient).build()
                versionService = retrofit.create(VersionService::class.java)
            }
            return versionService!!
        }
    }
}