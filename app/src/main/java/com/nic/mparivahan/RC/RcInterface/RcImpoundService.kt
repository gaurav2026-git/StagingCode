package com.nic.mparivahan.RC.RcInterface

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.Echallan.Networking.SearchChallanService
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.RC.Model.ImpoundDlSuccessModel
import com.nic.mparivahan.RC.Model.ImpoundRcSuccessModel
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit


interface RcImpoundService {

    /*@Headers("Content-Type: application/json")
    @POST("check-impound-status-rc")
    fun checkImpoundRc(@Body request: RequestBody): Call<ImpoundRcSuccessModel>*/

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("check-impound-status-rc")
    fun checkImpoundRc(@Body request: RequestBody, @Header("timestamp") timestamp: String): Call<SecurityModle>

    /*@Headers("Content-Type: application/json")
    @POST("check-impound-status-dl")
    fun checkImpoundDl(@Body request: RequestBody, @Header("timestamp") timestamp: String): Call<ImpoundDlSuccessModel>
*/

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("check-impound-status-dl")
    fun checkImpoundDl(@Body request: RequestBody, @Header("timestamp") timestamp: String): Call<SecurityModle>


    companion object {

        var serviceImpound: RcImpoundService? = null
        fun getInstanceForImpound(context: Context): RcImpoundService {


            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(60, TimeUnit.SECONDS)
                                .readTimeout(60, TimeUnit.SECONDS)
                                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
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

            if (serviceImpound == null) {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getEchallanUrl())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient)
                    .build()

                serviceImpound = retrofit.create(RcImpoundService::class.java)
            }

            return serviceImpound!!
        }

       /* var okHttpClient = OkHttpClient.Builder()
            .connectTimeout(1, TimeUnit.MINUTES)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS).addInterceptor(Contstant.Logs()).addInterceptor(OAuthInterceptor("Bearer", "M2mr4MR0i5cL0LFljgrRPsdfKJLLNRGlLlksdfKM8o0JDutQ4ZwBVEl3C6wUYK6moxgDd1hRGs6N1dDYDmZ"))
            .build()

        var mRcService: RcImpoundService? = null
        fun getInstance(): RcImpoundService
        {
            if (mRcService == null) {
                val retrofit = Retrofit.Builder().baseUrl("https://staging.parivahan.gov.in/")
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mRcService = retrofit.create(RcImpoundService::class.java)
            }
            return mRcService!!
        }*/
    }

    /*class OAuthInterceptor(private val tokenType: String, private val accessToken: String) : Interceptor {
        override fun intercept(chain: Interceptor.Chain): okhttp3.Response {
            var request = chain.request()
            request = request.newBuilder().header("Authorization", "$tokenType $accessToken").build()

            return chain.proceed(request)
        }
    }*/
}