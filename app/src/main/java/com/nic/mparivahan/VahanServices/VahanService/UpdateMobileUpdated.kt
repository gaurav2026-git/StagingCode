package com.nic.mparivahan.VahanServices.VahanService

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileUpdateModel.UpdateModelVehDetails
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.AadharrValidateForMobileRes
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel.UpdateRegisterResponse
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


interface UpdateMobileUpdated {

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/updatemobile/verifyvehicledetails{version}")
    fun getMobileRelatDetails(@Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/updatemobile/verifyaadhardetails{version}")
    fun validateAadharDetails(@Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/updatemobile/todraftupdatemobile{version}")
    fun submitUpdateNo(@Path("version", encoded = true) version: String,
                       @Body request: RequestBody,
                       @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {
        var updateMobileNoService: UpdateMobileUpdated? = null
        fun getInstance(context: Context): UpdateMobileUpdated {

            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                         OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(60, TimeUnit.SECONDS)
                                .readTimeout(60, TimeUnit.SECONDS)
                                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                           //    .certificatePinner(Contstant.getInsOfSSL())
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
                                .build()

                    }



            if (updateMobileNoService == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahanSelftest())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient)
                    .build()
                updateMobileNoService = retrofit.create(UpdateMobileUpdated::class.java)
            }
            return updateMobileNoService!!
        }
    }

}