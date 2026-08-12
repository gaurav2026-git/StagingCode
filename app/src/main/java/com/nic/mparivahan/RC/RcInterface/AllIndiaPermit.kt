package com.nic.mparivahan.RC.RcInterface

import android.content.Context
import com.nic.mparivahan.APIController
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.Dl.Model.DlDetailsResp
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.RC.Model.RcModelsDet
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



interface AllIndiaPermit
{
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("nrservices/service/v1/aitpdetails")
    fun getAllIndiaPermit(
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<ResponseBody>

    companion object {
        var mRcService: AllIndiaPermit? = null
        fun getInstance(context: Context): AllIndiaPermit
        {
            if (mRcService == null)
            {
                var okHttpClient =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                        {
                             OkHttpClient.Builder()
                                  //  .addInterceptor(EncryptionInterceptor(context))
                                    .addInterceptor(AuthInterceptor(context))
                                    .connectTimeout(2, TimeUnit.SECONDS)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                                    .build()

                        }
                else
                        {
                            OkHttpClient.Builder()
                                 //   .addInterceptor(EncryptionInterceptor(context))
                                    .addInterceptor(AuthInterceptor(context))
                                    .connectTimeout(2, TimeUnit.SECONDS)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())

                                    .build()

                        }


                val retrofit = Retrofit.Builder()
                    .baseUrl(APIController.getInstance().napixBase1)
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()
                mRcService = retrofit.create(AllIndiaPermit::class.java)
            }
            return mRcService!!
        }

    }
}