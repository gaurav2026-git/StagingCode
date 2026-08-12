package com.nic.mparivahan.FetchVahanLog.FetchVahanLog

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.FetchVahanLog.Pojo.DltVhnTransaction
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

interface VahanInterface {

/*    @Headers("Content-Type: application/json")
    @POST("audit/apis/fetchVahanLogDetails/v1.0")
    fun fetchVahanLogDetails(@Body request: RequestBody): Call<VahanPojo>*/

    @Headers("Content-Type: application/json")
    @POST("service/fetchVahanLogDetails")
    fun fetchVahanLogDetails(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json")
    @POST("service/manageVahanLogStatus")
    fun dltVahanTransaction(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var mDupChangeAddInterface: VahanInterface? = null


        fun getInstance(context: Context): VahanInterface {

            var okHttpClient = OkHttpClient.Builder()
                .addInterceptor(EncryptionInterceptor(context))
                .addInterceptor(AuthInterceptor(context))
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                .build()

            if (mDupChangeAddInterface == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexgenAudit())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mDupChangeAddInterface = retrofit.create(VahanInterface::class.java)
            }
            return mDupChangeAddInterface!!
        }

    }
}

