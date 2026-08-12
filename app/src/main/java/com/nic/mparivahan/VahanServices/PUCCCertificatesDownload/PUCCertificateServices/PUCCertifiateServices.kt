package com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCertificateServices

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.PUCCCertificatesDownload.PUCCCertificateModel.PUCCCertificateModel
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
import java.util.concurrent.TimeUnit


interface PUCCertifiateServices {
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("pucc/puccNexgen/download")
    fun validateDownloadReceipt(@Body request: RequestBody, @Header("timestamp") timestamp: String): Call<SecurityModle>

    companion object {
        var languageService: PUCCertifiateServices? = null
        fun getInstance(context: Context): PUCCertifiateServices {

            var okHttpClient =
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                {
                    OkHttpClient.Builder()
                        .addInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .addInterceptor(Contstant.Logs())
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS)
                        .build()

                }
                else
                {
                    OkHttpClient.Builder()
                         .addInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(60, TimeUnit.SECONDS)
                        .addInterceptor(Contstant.Logs())
                        .readTimeout(60, TimeUnit.SECONDS)
                        .writeTimeout(60, TimeUnit.SECONDS)

                        .build()

                }


            if (languageService == null)
            {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                    .addConverterFactory(GsonConverterFactory.create())
                    .addConverterFactory(ScalarsConverterFactory.create())
                    .client(okHttpClient)
                    .build()
                languageService = retrofit.create(PUCCertifiateServices::class.java)
            }
            return languageService!!
        }

    }
}