package com.nic.mparivahan.VahanServices.CompoundingFee

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.UnsafeOkSSL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.CompoundingFee.CompoundModel.CompResponse
import com.nic.mparivahan.VahanServices.DuplicateFitness.DupFitnessModle.DuplicateFitessDraft
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DuplicateList
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DuplicatePermitDraft
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DuplicatePermitResponse
import com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel.RCReleaseResponse
import com.nic.mparivahan.VahanServices.DuplicateFitness.RCSurrenderModle.RcSurrenderResModel
import com.nic.mparivahan.VahanServices.DuplicateFitness.RcCancalltionModle.RCCancellationResponse
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.CalculateValidity.CalValidity
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.FeeModel.PermitFee
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.TempSubmitResponse
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.TempDetailsModel
import com.nic.mparivahan.VahanServices.Nominee.NModel.NomineeDraftResponse
import com.nic.mparivahan.VahanServices.Nominee.NModel.NomineeRelationModle
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit


interface CompoundFeeServices
{
    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/rcservice/compoundfeeothers")
    fun compoundfeeothers(@Body request: RequestBody,@Header("timestamp")timestamp: String): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/rcservice/compoundfeedl")
    fun compoundfeedl(@Body request: RequestBody,@Header("timestamp")timestamp: String): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/rcservice/nomineerelation")
    fun nomineerelation(@Body request: RequestBody,@Header("timestamp")timestamp: String): Call<SecurityModle>

    @Headers("Content-Type: application/json","Accept: application/json")
    @POST("vahan/vahancapi/rcservice/addnomineedraft")
    fun addnomineedraft(@Body request: RequestBody,@Header("timestamp")timestamp: String): Call<SecurityModle>

    companion object
    {
        var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
        var languageService: CompoundFeeServices? = null
        fun getInstance(context: Context): CompoundFeeServices {

            if (languageService == null)
            {
                var okHttpClient =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                        {
                             OkHttpClient.Builder()
                                    .addNetworkInterceptor(EncryptionInterceptor(context))
                                    .addInterceptor(AuthInterceptor(context))
                                    .connectTimeout(60, TimeUnit.SECONDS)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                                    .build()
                        }
                     else
                        {
                            OkHttpClient.Builder()
                                   .addNetworkInterceptor(EncryptionInterceptor(context))
                                    .addInterceptor(AuthInterceptor(context))
                                    .connectTimeout(60, TimeUnit.SECONDS)
                                    .readTimeout(60, TimeUnit.SECONDS)
                                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(logging)
                                    .build()
                        }
                val retrofit =
                        Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                                .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                                .build()
                languageService = retrofit.create(CompoundFeeServices::class.java)
            }
            return languageService!!
        }
    }
}

