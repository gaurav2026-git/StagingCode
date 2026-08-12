package com.nic.mparivahan.FetchVahanLog.Staging

import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.FetchVahanLog.Pojo.DltVhnTransaction
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.dlservices.data.network.UnsafeOkHttpClient
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit

interface VahanInterfaceStaging {

    @Headers("Content-Type: application/json")
    @POST("manageVahanLogStatus/v1.0")
    fun dltVahanTransactionStag(@Body request: RequestBody): Call<DltVhnTransaction>

    @Headers("Content-Type: application/json")
    @POST("manageSarathiLogStatus/v1.0")
    fun dltSarthiTransactionStag(@Body request: RequestBody): Call<DltVhnTransaction>

    @Headers("Content-Type: application/json")
    @POST("manageEchallanLogStatus/v1.0")
    fun dltChallanTransactionStag(@Body request: RequestBody): Call<DltVhnTransaction>

    companion object {

        var mDupChangeAddInterface: VahanInterfaceStaging? = null

        var okHttpClient = OkHttpClient.Builder()
            .connectTimeout(2, TimeUnit.MINUTES)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
            .build()


        fun getInstanceStaging(): VahanInterfaceStaging {

            if (mDupChangeAddInterface == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexgenAudit())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mDupChangeAddInterface = retrofit.create(VahanInterfaceStaging::class.java)
            }
            return mDupChangeAddInterface!!
        }
    }
}