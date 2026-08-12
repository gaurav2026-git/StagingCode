package com.nic.mparivahan.Sarathi.AddCov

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

interface AddCovInterface {

/*
    @POST("sarathiWS/rsServices/addClassOfVehicle/dataRequest")
    fun dataRequest(@Body request: RequestBody): Call<DataRequestPojo>

    @POST("sarathiWS/rsServices/addClassOfVehicle/dataSubmit")
    fun dataSubmitRequest(@Body request: RequestBody): Call<CovDataSubmit>
*/

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/addClassOfVehicle/dataRequest")
    fun dataRequest(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/addClassOfVehicle/dataSubmit")
    fun dataSubmitRequest(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var mAddCovInterface: AddCovInterface? = null

        fun getInstance(context: Context): AddCovInterface {

            if (mAddCovInterface == null) {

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

                val okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixSarth())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                mAddCovInterface = retrofit.create(AddCovInterface::class.java)
            }
            return mAddCovInterface!!
        }
    }

}