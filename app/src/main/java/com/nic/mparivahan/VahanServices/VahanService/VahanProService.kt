package com.nic.mparivahan.VahanServices.VahanService

import android.content.Context
import com.nic.mparivahan.AuthInterceptor
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.EncryptionInterceptor
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel.FancyRto
import okhttp3.OkHttpClient
import okhttp3.RequestBody
import okhttp3.ResponseBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Url
import java.util.concurrent.TimeUnit


interface VahanProService : ApplicationService {
    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/masterconfig/getallowedservicesbyregnno{version}")
    fun getallowedservices(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/getstates{version}")
    fun getStateMasterList(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/getdistrictlistbyStateCode{version}")
    fun getdistict(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/coa/coadraft{version}")
    fun sendChangeOfAddress(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/getfeedetails{version}")
    fun getFeesDetails(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/beforepayment{version}")
    fun getBeforPaymentUrl(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/beforepaymentV1{version}")
    fun getBeforPaymentUrl1(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/hpt/hptdraft{version}")
    fun requestHptService(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/hpt/gethptdetails{version}")
    fun gethptDetails(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/hpt/search{version}")
    fun getNewHptDetails(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/getdupreason{version}")
    fun getReson(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/duprcappl{version}")
    fun requestForduplicateRc(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/xml")
    @POST("VahanAadhaarService/aadhaar/authekyc/generateResponse")
    fun doAadhaarRequest(@Body body: RequestBody?): Call<ResponseBody>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/bookappointment/getavailabledataforbookappt{version}")
    fun getSlotAppointmentByDate(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/bookappointment/getcounterbyservicesalloted{version}")
    fun getCounterIdForSlot(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/bookappointment/savebookapptdetails{version}")
    fun saveSlotAppointmentDetails(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/afterpayment{version}")
    fun afterPayment(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/updatemobile/getMobileNo{version}")
    fun getOwnerDetails(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/noccancel/fillvmnocreasondata{version}")
    fun getNocReasonData(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/getOfficeListByStateCode{version}")
    fun getRtoNameForNoc(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/bookappointment/checkSucessfulPaymentorNot{version}")
    fun checkPaymentStatusForSlot(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/noc/savenocdraft{version}")
    fun submitRequestForNocDraft(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/finalsubmitduprc{version}")
    fun submitFinalRequest(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/masterconfig/fillvmonlineconfigurationdata{version}")
    fun checkStateCoustomization(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/bookappointment/getuserdetailsdobjdata{version}")
    fun checkSlotEligibility(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/masterconfig/fillvmonlineservicechecksdata{version}")
    fun getAadMobCheck(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/masterconfig/fillvmauthenticationdata{version}")
    fun getAadharFacelessAppCheck(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/rtoservicecheck{version}")
    // @POST
    fun getValidateregandchasino(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/getprefilledforms{version}")
    fun getFormDetails(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/masterconfig/getdatafrofinlsubmit{version}")
    fun requestForBefoPayment(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/masterconfig/getstate_cdOffcd{version}")
    fun getStateCode(
        @Path(
            "version",
            encoded = true
        ) version: String,  // Path parameter for optional version suffix
        @Body request: RequestBody, @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    //  @POST("vahan/vahancapi/common/getownerDetailsInurancePuccPermit")
    @POST("vahan/vahancapi/common/getv1ownerDetailsInurancePuccPermit{version}")
    fun getRcValues(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/checkhold{version}")
    fun checkhold(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/validateaadhaardatabyregno{version}")
    fun validateAadhaar(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    //@POST("vahan/vahancapi/esign/getEsignUrl{version}")
    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahanEsignApp/esign/getEsignUrl{version}")
    fun eSign(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/getNOCCertificate{version}")
    fun downloadNoc(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/updatemobile/getclassanddescription{version}")
    fun getclassDes(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @GET
    fun getRtoNameForFancy(@Url url: String): Call<FancyRto>

    /*
       Function to get register mobile no from vehicle data(Used in echallan) Open
    */
    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/updatemobile/fetchMobileNo{version}")
    fun getMobileNoFromVehicle(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/masterconfig/authmodeservicecheck{version}")
    fun getAadMobCheckV1(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/generatenewOtp{version}")
    fun vahanGenerateOtp(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/common/verifynewOtp{version}")
    fun vahanVerifyOtp(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/masterConfig/fillpermittmonlinestateconfiguration{version}")
    fun checkStateCoustomPermit(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>


    /*
        Used for Fitness Reschedule Appointment
     */
    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/bookappointment/getuserdetailsdobjforreschedule{version}")
    fun getApplicationDetails(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/bookappointment/getavailabledataforrescheduleappt{version}")
    fun getAppointmentSlot(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/bookappointment/insertrescheduleappointmentdata{version}")
    fun insertRescheduleAppointment(
        @Path("version", encoded = true) version: String,
        @Body request: RequestBody,
        @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    @Headers("Content-Type: application/json", "Accept: application/json")
    @POST("vahan/vahancapi/masterconfig/talukaservicecheck{version}")
    fun getTalukaForAp(
        @Path(
            "version",
            encoded = true
        ) version: String,  // Path parameter for optional version suffix
        @Body request: RequestBody, @Header("timestamp") timestamp: String
    ): Call<SecurityModle>

    companion object {
        var languageService: VahanProService? = null
        fun getInstance(context: Context): VahanProService {

            var logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)

            var okHttpClient =
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    OkHttpClient.Builder()
                        .addInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(40, TimeUnit.SECONDS)
                        .readTimeout(40, TimeUnit.SECONDS)
                        .writeTimeout(40, TimeUnit.SECONDS).addInterceptor(logging)
                        .certificatePinner(Contstant.getInsOfSSL())
                        .build()

                } else {
                    OkHttpClient.Builder()
                        .addInterceptor(EncryptionInterceptor(context))
                        .addInterceptor(AuthInterceptor(context))
                        .connectTimeout(40, TimeUnit.SECONDS)
                        .readTimeout(40, TimeUnit.SECONDS)
                        .writeTimeout(40, TimeUnit.SECONDS).addInterceptor(logging)
                        .certificatePinner(Contstant.getInsOfSSL())
                        .build()
                }

            if (languageService == null) {
                val retrofit =
                    Retrofit.Builder().baseUrl(NapixCons.getNapixVahanSelftest())
                        .addConverterFactory(GsonConverterFactory.create()).client(okHttpClient)
                        .build()
                languageService = retrofit.create(VahanProService::class.java)
            }
            return languageService!!
        }


    }


}

