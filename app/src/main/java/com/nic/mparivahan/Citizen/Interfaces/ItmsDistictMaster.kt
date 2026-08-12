package com.nic.mparivahan.Citizen.Interfaces

import android.content.Context
import com.nic.mparivahan.AuthCitizenIntersepter
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface ItmsDistictMaster
{

    @Headers("Content-Type: application/json")
    @POST
    fun itmsDisMaster(
        @Url url: String,
        @Body request: RequestBody
    ): Call<ResponseBody>

    companion object {

        var okHttpClient = OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build()

        var mOffenceInterface: ItmsDistictMaster? = null

        fun getInstance(context: Context): ItmsDistictMaster {
            if (mOffenceInterface == null)
            {
                var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                        OkHttpClient.Builder()
                            .addInterceptor(AuthCitizenIntersepter(context))
                            .connectTimeout(2, TimeUnit.MINUTES)
                            .readTimeout(60, TimeUnit.SECONDS)
                            .writeTimeout(60, TimeUnit.SECONDS)
                           // .certificatePinner(Contstant.getInsOfSSL())
                            . addInterceptor(Contstant.Logs())
                            .build()

                    }
                    else
                    {
                        OkHttpClient.Builder()
                            .addInterceptor(AuthCitizenIntersepter(context))
                            .connectTimeout(2, TimeUnit.MINUTES)
                            .readTimeout(60, TimeUnit.SECONDS)
                            .writeTimeout(60, TimeUnit.SECONDS)
                          // .certificatePinner(Contstant.getInsOfSSL())
                            .addInterceptor(Contstant.Logs())
                            .build()
                    }
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapix())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                mOffenceInterface = retrofit.create(ItmsDistictMaster::class.java)
            }
            return mOffenceInterface!!
        }
    }

}

