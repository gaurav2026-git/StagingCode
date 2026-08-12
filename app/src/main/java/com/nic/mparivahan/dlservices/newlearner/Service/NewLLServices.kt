package com.nic.mparivahan.dlservices.ui.newlearner.Service

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.dlservices.newlearner.DataClass.DownloadLLResponseModal
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.*
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import java.util.concurrent.TimeUnit

interface NewLLServices {

    /*@POST("sarathiWS/rsServices/getNtCovs/covs")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getLearnerLicenceClass(
        @Body params: RequestBody
    ): Call<LearnerLicenceClassResponseModal>

    @POST("sarathiWS/rsServices/getSeDschoolsList/dschools")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getDrivingSchool(@Body params: RequestBody): Call<DrivingSchoolResponseModal>

    @POST("sarathiWS/rsServices/masters/countries")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getCountry(@Body params: RequestBody): Call<CountryResponseModal>

    @POST("sarathiWS/rsServices/newLL/qualmast")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getEducationQual(@Body params: RequestBody): Call<EducationQualResponseModal>

    @POST("sarathiWS/rsServices/bloodGroups/master")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getBloodGroup(@Body params: RequestBody): Call<BloodGroupResponseModal>

    @POST("sarathiWS/rsServices/licenceServices/newLL")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun submitNewLL(@Body params: RequestBody): Call<SubmittedLLResponseModal>*/


    /*@POST("sarathiservice/rsServices/ServiceOnPrint/getForm3Print/{applNo}/{dob}")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun checkLLDownloadAppNo(@Path("applNo") applNo: String, @Path("dob") dob: String): Call<DownloadLLResponseModal>
*/
    /*@POST("sarathiservice/rsServices/ServiceOnPrint/getForm3Print/")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun checkLLDownloadAppNo(@Body params: RequestBody): Call<DownloadLLResponseModal>*/


    //Napix Integration
    /*@POST("sarathiWS/getNtCovs/covs")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getLearnerLicenceClass(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>*/
	
	@POST("sarathi/sarathiWS/newLLCampService/camps")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getCampList(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    //Learner Licence according to class
    @POST("sarathi/sarathiWS/getNtCovsByApplCatg/covs")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun getLearnerLicenceClass(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/bloodGroups/master")
    fun getBloodGroup(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/masters/countries")
    fun getCountry(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/newLL/qualmast")
    fun getEducationQual(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/getSeDschoolsList/dschools")
    fun getDrivingSchool(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/licenceServices/newLL")
    fun submitNewLL(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    //Check applicant photo
    @POST("sarathi/sarathiservice/rsServices/uploadingPhotoAndSignature/getImage")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun checkLLUploadPhotoSign(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @POST("sarathi/sarathiservice/rsServices/ServiceOnPrint/getForm3Print")
    @Headers("Accept:application/json", "Content-Type:application/json")
    fun checkLLDownloadAppNo(
        @Body params: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    companion object {

        var service: NewLLServices? = null
        var llDownloadService: NewLLServices? = null

        fun getInstance(context: Context): NewLLServices {

            if (service == null) {

                val okHttpClient = OkHttpClient.Builder()
                    .addInterceptor(EncryptionInterceptor(context))
                    .addInterceptor(AuthInterceptor(context))
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl(NapixCons.getNapixVahan())
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                service = retrofit.create(NewLLServices::class.java)
            }
            return service!!
        }

        fun getLLDownloadInstance(context: Context): NewLLServices {

            if (llDownloadService == null) {

                val okHttpClient = OkHttpClient.Builder()
                    .connectTimeout(2, TimeUnit.MINUTES)
                    .readTimeout(60, TimeUnit.SECONDS)
                    .writeTimeout(60, TimeUnit.SECONDS).addInterceptor(Contstant.Logs())
                    .build()

                val retrofit = Retrofit.Builder().baseUrl("http://164.100.69.249:8080/")
                    .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                    .build()

                llDownloadService = retrofit.create(NewLLServices::class.java)
            }
            return llDownloadService!!
        }
    }
}