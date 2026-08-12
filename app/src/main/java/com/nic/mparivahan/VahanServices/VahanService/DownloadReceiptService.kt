package com.nic.mparivahan.VahanServices.VahanService

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface DownloadReceiptService
{
    @Headers("Content-Type: application/json","Accept: application/json")
    @GET("reprintreciept/{param}/{param1}/{param2}")
    fun validateDownloadReceipt(@Path("param",encoded = true) param:String,@Path("param1",encoded = true) param1:String,@Path("param2",encoded = true) param2:String): Call<ResponseBody>

    companion object {
        var languageService: DownloadReceiptService? = null
        fun getInstance(context: Context): DownloadReceiptService {

            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                        OkHttpClient.Builder()
                                //.addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(60, TimeUnit.SECONDS)
                                .readTimeout(60, TimeUnit.SECONDS)
                                .writeTimeout(60, TimeUnit.SECONDS)
                                .addInterceptor(Contstant.Logs())
                            //    .certificatePinner(Contstant.getInsOfSSL())
                                .build()

                    }
            else
                    {
                        OkHttpClient.Builder()
                               // .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(60, TimeUnit.SECONDS)
                                .readTimeout(60, TimeUnit.SECONDS)
                                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                              //  .certificatePinner(Contstant.getInsOfSSL())
                                .build()

                    }


            if (languageService == null)
            {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixReceiptForm())
                        .addConverterFactory(GsonConverterFactory.create())
                        .addConverterFactory(ScalarsConverterFactory.create())
                        .client(okHttpClient)
                        .build()
                languageService = retrofit.create(DownloadReceiptService::class.java)
            }
            return languageService!!
        }

    }
}