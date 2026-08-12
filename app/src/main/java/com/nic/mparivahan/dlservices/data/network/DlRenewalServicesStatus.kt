package com.nic.mparivahan.dlservices.data.network

import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.dlservices.data.model.DlPhotoStatusFinalReqeust
import com.nic.mparivahan.dlservices.data.model.DlRenewalInsertDocUpload
import com.nic.mparivahan.dlservices.data.model.DlRenewalUploadDocFlow
import com.nic.mparivahan.dlservices.data.model.UploadPhotoSignReqeust
import com.nic.mparivahan.dlservices.data.model.temp.UploadDocListResponse
import com.nic.mparivahan.dlservices.ui.dms.GetCustomRequest
import com.nic.mparivahan.dlservices.ui.dms.GetDocProofRequest
import com.nic.mparivahan.dlservices.ui.dms.GetDocRequest
import com.nic.mparivahan.dlservices.ui.dms.GetDocRequestStaging
import com.nic.mparivahan.dlservices.ui.dms.uploadmodel.DocUploadRequest
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST

interface DlRenewalServicesStatus {

    //these api use in docuements api for dl renewal


//    @POST("/application/api/uploadMicro/validateAppl/v1")
//    @Headers("Accept:application/json", "Content-Type:application/json")
//    suspend fun getDlStatusDoc(@Body params: DlStatusDoc): DlStatusDocResponse

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathiWS/rsServices/ServicesOnDL/getAckDetForGivenDLNumber")
    fun getDlUploadDoc(@Body request: RequestBody): Call<UploadDocListResponse>

    // Staging Production Changes
    @POST("sarathi/dmsRules/ruleservices/documents")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDlUploadDoc(
        @Body params: GetDocRequestStaging,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/dmsRules/ruleservices/documents")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDlUploadDoc(
        @Body params: GetDocRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle


    @POST("sarathi/dmsRules/ruleservices/getProofList")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDlListOfDoc(
        @Body params: GetDocProofRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/dmsRules/insertDoc/getCustomDocList")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDlCustomUploadDoc(
        @Body params: GetCustomRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/dmsRules/insertDoc/getInsertedDocs")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDlInsertedUploadDoc(
        @Body params: DlRenewalInsertDocUpload,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/dmsRules/insertDoc/manageDocs")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun uploadDlDocuments(
        @Body params: DocUploadRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/applDetails/uploadMicro/updateUploadFlow")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun uploadDlDocFlow(
        @Body params: DlRenewalUploadDocFlow,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    // these 3 use in photo and signature api for dl renewal

    @POST("sarathi/sarathiservice/rsServices/uploadingPhotoAndSignature/getImage")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDlUploadPhotoSign(
        @Body params: DlPhotoStatusFinalReqeust,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/sarathiservice/rsServices/uploadingPhotoAndSignature/getDetails")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDlStatusPhotoSign(
        @Body params: DlPhotoStatusFinalReqeust,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/sarathiWS/uploadingPhotoAndSignature/saveBiomtrics")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun uploadDlPhotoSign(
        @Body params: UploadPhotoSignReqeust,
        @Header("timestamp") timestamp: String
    ): SecurityModle

}