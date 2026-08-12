package com.nic.mparivahan.VahanServices.VahanService

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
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
import retrofit2.http.Path
import java.util.concurrent.TimeUnit


interface UpdateMobileNoService {


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/updatemobile/updatemobiledeails{version}")
    fun getUserDetails(@Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/updatemobile/vaidateaadhar{version}")
    fun validateAadharDetails(@Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>



    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/updatemobile/savedatafromwithmobile{version}")
    fun submitUpdateNo(@Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var updateMobileNoService: UpdateMobileNoService? = null
        fun getInstance(context: Context): UpdateMobileNoService {

            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                         OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(60, TimeUnit.SECONDS)
                                .readTimeout(60, TimeUnit.SECONDS)
                                .writeTimeout(60, TimeUnit.SECONDS)
                                .addInterceptor(Contstant.Logs())
                            //   .certificatePinner(Contstant.getInsOfSSL())
                               .build()

                    }
            else
                    {
                         OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(60, TimeUnit.SECONDS)
                                .readTimeout(60, TimeUnit.SECONDS)
                                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                             //   .certificatePinner(Contstant.getInsOfSSL())
                                .build()

                    }



            if (updateMobileNoService == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahanSelftest())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient)
                    .build()
                updateMobileNoService = retrofit.create(UpdateMobileNoService::class.java)
            }
            return updateMobileNoService!!
        }
    }

}