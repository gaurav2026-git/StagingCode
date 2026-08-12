package com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCService

import android.content.Context
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.VahanServices.DuplicateFitnessCertificateDownload.DFCModel.DFCModel
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit
interface DFCServices
{
    @Headers("Content-Type: application/json","Accept: application/json")
@GET("vahancapi-common/printDupFitCertificate")
fun validateDownloadReceipt(@Query("applNo")applNo:String): Call<DFCModel>

companion object {
    var languageService: DFCServices? = null
    fun getInstance(context: Context): DFCServices {

        var okHttpClient =
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
            {
                OkHttpClient.Builder()
                 //   .addInterceptor(EncryptionInterceptor(context))
                   // .addInterceptor(AuthInterceptor(context))
                    .addInterceptor(Contstant.Logs())
                    .connectTimeout(60, TimeUnit.SECONDS)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS)
                    .build()

            }
            else
            {
                OkHttpClient.Builder()
                 //   .addInterceptor(EncryptionInterceptor(context))
                   // .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(60, TimeUnit.SECONDS)
                    .addInterceptor(Contstant.Logs())
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS)
                    .build()

            }


        if (languageService == null)
        {
            val retrofit = Retrofit.Builder().baseUrl("https://staging.parivahan.gov.in/")
                .addConverterFactory(GsonConverterFactory.create())
                .addConverterFactory(ScalarsConverterFactory.create())
                .client(okHttpClient)
                .build()
            languageService = retrofit.create(DFCServices::class.java)
        }
        return languageService!!
    }

}
}