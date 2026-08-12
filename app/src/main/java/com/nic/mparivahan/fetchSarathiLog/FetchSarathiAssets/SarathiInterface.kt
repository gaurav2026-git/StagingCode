package com.nic.mparivahan.fetchSarathiLog.FetchSarathiAssets

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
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

interface SarathiInterface {

/*    @Headers("Content-Type: application/json")
    @POST("audit/apis/fetchSarathiLogDetails/v1.0")
    fun fetchSarathiinterface(@Body request: RequestBody): Call<FetchSarathiPojo>*/

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("service/fetchSarathiLogDetails")
    fun fetchSarathiinterface(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("service/manageSarathiLogStatus")
    fun dltSarathiTransaction(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var mSarathiInterface: SarathiInterface? = null


        fun getInstance(context: Context): SarathiInterface {

            var okHttpClient = OkHttpClient.Builder()
                .addNetworkInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                .build()

            if (mSarathiInterface == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexgenAudit())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mSarathiInterface = retrofit.create(SarathiInterface::class.java)
            }
            return mSarathiInterface!!
        }
    }
}

