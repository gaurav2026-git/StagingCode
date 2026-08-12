package com.nic.mparivahan.Echallan.Echallan.Networking

import android.content.Context
import com.google.gson.JsonObject
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Echallan.Echallan.Model.PaymentEtransPgi
import com.nic.mparivahan.Echallan.Networking.SearchChallanService
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface StagingEchallanService {

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("payment-etrans-pgi")
    fun paymentEtransPgi(@Body requestBody: RequestBody, @Header("Authorization") auth: String): Call<PaymentEtransPgi>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("verify-challan-etrans-pgi-payment-details")
    fun verifyEtransPgiPayment(@Body requestBody: RequestBody, @Header("Authorization") auth: String): Call<PaymentEtransPgi>



    companion object {

        var serviceEchallan: StagingEchallanService? = null

        fun getInstanceForEchallan(context: Context): StagingEchallanService {


            var okHttpClient =

                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                {
                    OkHttpClient.Builder()
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                        .build()

                }
                else
                {
                    OkHttpClient.Builder()
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                        .build()

                }


            if (serviceEchallan == null) {
                //NapixCons.getEchallanUrl()
                //https://staging.parivahan.gov.in/echallan/mparivahan-api/
                val retrofit = Retrofit.Builder().baseUrl("https://staging.parivahan.gov.in/echallan/mparivahan-api/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient)
                    .build()

                serviceEchallan = retrofit.create(StagingEchallanService::class.java)
            }

            return serviceEchallan!!
        }
    }
}