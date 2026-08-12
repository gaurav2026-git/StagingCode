package com.nic.mparivahan.Welcome


import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Welcome.Model.NapixTokenModel
import okhttp3.OkHttpClient
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit


interface NapixService
{
    //@Headers("Content-Type: application/json")
    @FormUrlEncoded
    @POST("nic/parivahan/oauth2/token")
    fun getToken(@Field("grant_type") grant_type: String, @Field("scope")scope: String,@Field("client_id")client_id: String,@Field("client_secret")client_secret: String): Call<NapixTokenModel>


    @FormUrlEncoded
    @POST("nic/parivahan/oauth2/token")
    fun getChallNapix(@Field("grant_type") grant_type: String, @Field("scope")scope: String,@Field("client_id")client_id: String,@Field("client_secret")client_secret: String): Call<NapixTokenModel>

    // new API changes
    @FormUrlEncoded
    @POST("nic/parivahan/oauth2/token")
    fun getSarathiToken(
        @Field("grant_type") grant_type: String,
        @Field("scope") scope: String,
        @Field("client_id") client_id: String,
        @Field("client_secret") client_secret: String
    ): Call<NapixTokenModel>



    companion object
    {
        var versionService: NapixService? = null
        fun getInstance() : NapixService
        {
            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                        OkHttpClient.Builder()
                                .connectTimeout(30, TimeUnit.SECONDS)
                                .readTimeout(30, TimeUnit.SECONDS)
                                .writeTimeout(30, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                                //.addInterceptor(BasicAuthInterceptor(NapixCons.getNapixUser(), NapixCons.getNapixPass()))
                             .certificatePinner(Contstant.getInsOfSSL())

                                                       .build()
                    }
                    else
                    {
                        OkHttpClient.Builder()
                                .connectTimeout(30, TimeUnit.SECONDS)
                                .readTimeout(30, TimeUnit.SECONDS)
                                .writeTimeout(30, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                                .certificatePinner(Contstant.getInsOfSSL())

                                .build()


                    }

            if (versionService == null)
            {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixTokens())
                        .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                        .build()
                versionService = retrofit.create(NapixService::class.java)
            }
            return versionService!!
        }
    }
}