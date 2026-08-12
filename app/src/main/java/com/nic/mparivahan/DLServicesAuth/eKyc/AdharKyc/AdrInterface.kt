package com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc

import android.content.Context
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.DLServicesAuth.AuthInterceptorSar
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.OtpAdharRes
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.TokenGeneration
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.UserFullDetails
import com.nic.mparivahan.NexGenCons.NapixCons
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.HeaderMap
import retrofit2.http.Headers
import retrofit2.http.POST
import java.util.concurrent.TimeUnit
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager


interface AdrInterface {

    @Headers("Accept:application/xml", "Content-Type:application/xml")
    @POST("SarathiAadhaarService/aadhaar/authekyc/generateResponse")
    fun doSarAadhaarRequest(@Body body: RequestBody?): Call<ResponseBody>

    // new api changes
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("ekycauthentication/public/tokenGeneration")
    fun tokenGeneration(@Body request: RequestBody): Call<TokenGeneration>

    // new api changes
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/ekyc-authentication-api/public/aadharOtpGenerationV2")
    fun newSarAadhaarRequest(
        @HeaderMap header: Map<String, String>,
        @Body body: RequestBody?
    ): Call<OtpAdharRes>

     // new api changes
    @Headers("Accept:application/json", "Content-Type:application/json")
    /*@POST("sarathi/ekyc-authentication-api/public/aadharOtpGeneration")*/
    @POST("sarathi/ekyc-authentication-api/public/aadharOtpGenerationV2")
    fun aadhaarResponse(
        @HeaderMap header: Map<String, String>,
        @Body body: RequestBody?
    ): Call<UserFullDetails>

    @Headers("Accept:application/json", "Content-Type:application/json")
    /*@POST("sapi/ekyc-authentication-api/public/aadharOtpGeneration")*/
    @POST("sapi/ekyc-authentication-api/public/aadharOtpGenerationV2")
    fun newSarAadhaarRequestStaging(
        @HeaderMap header: Map<String, String>,
        @Body body: RequestBody?
    ): Call<OtpAdharRes>

    // new api changes
    @Headers("Accept:application/json", "Content-Type:application/json")
    /*@POST("sapi/ekyc-authentication-api/public/aadharOtpGeneration")*/
    @POST("sapi/ekyc-authentication-api/public/aadharOtpGenerationV2")
    fun aadhaarResponseStaging(
        @HeaderMap header: Map<String, String>,
        @Body body: RequestBody?
    ): Call<UserFullDetails>


    companion object {

        var languageService: AdrInterface? = null

        fun getSarInstance(context: Context): AdrInterface {

            if (languageService == null) {


                when {
                    Contstant.Nexgendebug -> {

                        val okHttps = OkHttpClient.Builder()
                            .connectTimeout(1, TimeUnit.MINUTES)
                            .readTimeout(30, TimeUnit.SECONDS)
                            .writeTimeout(15, TimeUnit.SECONDS)
                            .sslSocketFactory(
                                UnsafeOkSSL.getUnsafeOkHttpClient()["sslSocketFactory"] as SSLSocketFactory,
                                UnsafeOkSSL.getUnsafeOkHttpClient()["trustAllCerts"] as X509TrustManager
                            ).hostnameVerifier(HostnameVerifier { hostname, session -> true })
                            .addInterceptor(Contstant.Logs())
                            .build()

                        val retrofit = Retrofit.Builder().baseUrl("http://164.100.69.249:8080")
                            .addConverterFactory(GsonConverterFactory.create()).client(okHttps)
                            .build()
                        languageService = retrofit.create(AdrInterface::class.java)
                    }

                    else -> {

                        val okHttp = OkHttpClient.Builder()
                            .connectTimeout(1, TimeUnit.MINUTES)
                            .readTimeout(30, TimeUnit.SECONDS)
                            .writeTimeout(15, TimeUnit.SECONDS)
                            .addInterceptor(AuthInterceptorSar())
                            .addInterceptor(Contstant.Logs())
                            .build()

                        val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapix())
                            .addConverterFactory(GsonConverterFactory.create()).client(okHttp)
                            .build()
                        languageService = retrofit.create(AdrInterface::class.java)


                    }
                }
            }
            return languageService!!
        }

    }

}