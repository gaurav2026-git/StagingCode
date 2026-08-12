package com.nic.mparivahan.FetchChallanLog.FetchChallanAssets

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.FetchChallanLog.PojoChallan.FetchChallanResponse
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.dlservices.data.network.UnsafeOkHttpClient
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

interface FetchChallaInterface {

    @Headers("Content-Type: application/json")
    @POST("service/getEchallanLogDetails")

    fun fetchChallanInter(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json")
    @POST("service/manageEchallanLogStatus")
    fun dltChallanTransaction(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var mFetchChallaInterface: FetchChallaInterface? = null
        fun getInstance(context: Context): FetchChallaInterface {

            var okHttpClient = OkHttpClient.Builder()
                .addNetworkInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                .build()


            if (mFetchChallaInterface == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexgenAudit())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mFetchChallaInterface = retrofit.create(FetchChallaInterface::class.java)
            }
            return mFetchChallaInterface!!
        }
    }
}

