package com.nic.mparivahan.dlservices.data.network

import com.nic.mparivahan.Sarathi.ChangePhotoSignature.PhotoSignRequest
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.dlservices.data.RenewalServicesFiles.DuplicateDlGenReq
import com.nic.mparivahan.dlservices.data.RenewalServicesFiles.RenewalCOAGenReq
import com.nic.mparivahan.dlservices.data.RenewalServicesFiles.ReplaceDlGenReq
import com.nic.mparivahan.dlservices.data.RenewalServicesFilesCoa.DuplicateDlCoaReq
import com.nic.mparivahan.dlservices.data.RenewalServicesFilesCoa.RenewalCOAReq
import com.nic.mparivahan.dlservices.data.RenewalServicesFilesCoa.ReplaceDlCoaReq
import com.nic.mparivahan.dlservices.data.model.duplicatedl.DuplicateDlRequest
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetReasonsTransWiseRequest
import com.nic.mparivahan.dlservices.data.model.duplicatedl.ReplacementDlRequest
import com.nic.mparivahan.dlservices.data.model.idp.GetNatVisaIssbleForNatCodeRequest
import com.nic.mparivahan.dlservices.data.model.idp.GetNatVisaIssbleForNatCodeResponse
import com.nic.mparivahan.dlservices.data.model.idp.IdpRequestGetNations
import com.nic.mparivahan.dlservices.data.model.mobupdate.DlGetMobileRequest
import com.nic.mparivahan.dlservices.data.model.mobupdate.DlUpdateMobileRequest
import com.nic.mparivahan.dlservices.data.model.savelog.SaveLogReq
import com.nic.mparivahan.dlservices.data.model.savelog.SaveLogResponse
import com.nic.mparivahan.dlservices.data.repo.hillpackage.HillRequest
import com.nic.mparivahan.dlservices.ui.changeName.ChangeOfNameRequest
import com.nic.mparivahan.dlservices.ui.dlextract.DlExRequest
import com.nic.mparivahan.dlservices.ui.dlextract.NonSarathi.DlExRequestGen
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST

interface DlExtraService {

    // for duplicate dl
    /*@POST("/sarathiWS/rsServices/ServicesOnDL/getDLLastEndRTODetForGivenDLNumber")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDLLastEndRTODetForGivenDLNumber(@Body params: GetLastRtoDuplicateRequest): GetLastRtoDuplicateDlResponse
*/
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getReasonsTransWise")
    suspend fun getReasonsTransWise(
            @Body params: GetReasonsTransWiseRequest,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDetForGivenDLNumber(
            @Body params: DuplicateDlRequest,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDetForGivenDLNumberReplacment(
            @Body params: ReplacementDlRequest,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDlExtract(
            @Body params: DlExRequest,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDlExtractGen(
            @Body params: DlExRequestGen,
            @Header("timestamp") timestamp: String
    ): SecurityModle


    /**
     * Below Api for IDP
     */

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getNationsToApplyFor")
    suspend fun getNationsToApplyFor(
            @Body params: IdpRequestGetNations,
            @Header("timestamp") timestamp: String
    ): SecurityModle


    //#danger1
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("/sarathiWS/rsServices/ServicesOnDL/getNatVisaIssbleForNatCode")
    suspend fun getNatVisaIssbleForNatCode(@Body params: GetNatVisaIssbleForNatCodeRequest): GetNatVisaIssbleForNatCodeResponse

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getIdpCovGrades")
    suspend fun getIdpCovGrades(
            @Body params: IdpRequestGetNations,
            @Header("timestamp") timestamp: String
    ): SecurityModle


    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDetForGivenDLNumberIdp(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    /**
     * Update mobile request
     */
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServiceOnMobNoUpd/getMobileNumUpd")
    suspend fun getMobileDetails(
            @Body params: DlGetMobileRequest,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServiceOnMobNoUpd/updateMobileNumber")
    suspend fun getUpdateMobile(
            @Body params: DlUpdateMobileRequest,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    /**
     * save and update log request
     */
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("audit/apis/saveSarathiLogDetails/v1.0")
    suspend fun saveLogRequest(@Body params: SaveLogReq): SaveLogResponse

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("")
    suspend fun updateLogRequest(@Body params: SaveLogReq): SaveLogResponse

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun hillRequest(
            @Body params: HillRequest,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun nameRequest(
            @Body params: ChangeOfNameRequest,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDetForGivenDLNumberRenewal(
            @Body params: RenewalCOAReq,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDetForGivenDLNumberRenewal(
            @Body params: RenewalCOAGenReq,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDetForGivenDLNumberRenewal(
            @Body params: DuplicateDlGenReq,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDetForGivenDLNumberRenewal(
            @Body params: DuplicateDlCoaReq,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDetForGivenDLNumberRenewal(
            @Body params: ReplaceDlGenReq,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDetForGivenDLNumberRenewal(
            @Body params: ReplaceDlCoaReq,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getAckDetForGivenDLNumberRenewal(
            @Body request: RequestBody,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    suspend fun getPhotoSign(
        @Body params: PhotoSignRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

}