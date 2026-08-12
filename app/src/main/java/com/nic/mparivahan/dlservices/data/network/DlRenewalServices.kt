package com.nic.mparivahan.dlservices.data.network

import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.dlservices.data.model.DlRequestForSaveRequest
import com.nic.mparivahan.dlservices.ui.coa.NewService.COAUtils
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST

interface DlRenewalServices {


/*  @POST("/mparivahan/api/vt-my-dl-dob")
    @Headers("Accept:application/json", "Content-Type:application/json")
    @FormUrlEncoded
    fun getDl(@FieldMap params: Map<String, String>): Call<String>

    @POST("/nr/apis/getDLWithDobDetails/v1.0")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDl(@Body params: DlDetails): DlRenewalResponse

    @POST
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDlEligibility(@Url url:String,@Body params: DlRequestForEligibilityRequest): DlRequestForEligibilityResponse*/

    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun saveDlRenewalDetails(
        @Body params: DlRequestForSaveRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun saveCOA(
        @Body params: COAUtils,
        @Header("timestamp") timestamp: String
    ): SecurityModle
}