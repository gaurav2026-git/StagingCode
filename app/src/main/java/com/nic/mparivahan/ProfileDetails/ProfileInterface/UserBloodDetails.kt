package com.nic.mparivahan.ProfileDetails.ProfileInterface

import android.content.Context
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.ProfileDetails.JavaModek.Root
import com.nic.mparivahan.ProfileDetails.Model.*
import com.nic.mparivahan.ProfileDetails.ModleRef.profiledetails
import com.nic.mparivahan.ProfileDetails.StateUpdate.StateUpdateResponse
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit


interface UserBloodDetails {

    @Headers("Content-Type: application/json")
   // @POST("service/getBloodGroupMast")
    @POST
    fun getBloodDetails(@Url url:String,@Body request: RequestBody,
                        @Header("timestamp") timestamp: String): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/saveCitizenProfile")
    fun saveProfileDetails(@Body request: RequestBody,
                           @Header("timestamp") timestamp: String): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/updateCitizenProfile")
    fun updateCitizenProfile(@Body request: RequestBody,
                             @Header("timestamp") timestamp: String): Call<SecurityModle>


    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/getCitizenProfile")
    fun getCitizenProfile(@Body request: RequestBody,
                          @Header("timestamp") timestamp: String): Call<SecurityModle>

    @Headers("Content-Type: application/json")
    @POST("service/uploadCitizenImage")
    fun uploadProfileImg(@Body request: RequestBody,
                         @Header("timestamp") timestamp: String): Call<SecurityModle>

    @Headers("Content-Type: application/json")
    @POST("service/fetchCitizenImage")
    fun fetchProfileImg(@Body request: RequestBody,
                        @Header("timestamp") timestamp: String): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("service/updateCitizenUserDetails")
    fun updatestateInterface(@Body request: RequestBody,
                             @Header("timestamp") timestamp: String): Call<SecurityModle>

    companion object
    {
        var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
        var mUserDetailsInterface: UserBloodDetails? = null
        fun getInstance(context : Context): UserBloodDetails
        {
            var okHttpClient =
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(2, TimeUnit.MINUTES)
                                .readTimeout(60, TimeUnit.SECONDS)
                                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)

                                .build()

                    }
            else
                    {
                        OkHttpClient.Builder()
                                .addInterceptor(EncryptionInterceptor(context))
                                .addInterceptor(AuthInterceptor(context))
                                .connectTimeout(2, TimeUnit.MINUTES)
                                .readTimeout(60, TimeUnit.SECONDS)
                                .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                                .build()

                    }

            if (mUserDetailsInterface == null)
            {
                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNexGenCitizen())
                    .addConverterFactory(GsonConverterFactory.create())
                    .client(okHttpClient)
                    .build()
                mUserDetailsInterface = retrofit.create(UserBloodDetails::class.java)
            }
            return mUserDetailsInterface!!
        }
    }
}

