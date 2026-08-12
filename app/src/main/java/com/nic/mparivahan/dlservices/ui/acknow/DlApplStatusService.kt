package com.nic.mparivahan.dlservices.ui.acknow

import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.dlservices.data.model.*
import retrofit2.http.*

interface DlApplStatusService {

    @POST("sarathi/sarathiWS/applicationStatus/applStatus")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDlStatus(@Body params: DlStatusRequest, @Header("timestamp") timestamp: String): SecurityModle

    //these api use in docuements api for dl renewal
    @POST("/application/api/uploadMicro/validateAppl/v1")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getDlStatusDoc(@Body params: DlStatusDoc): DlStatusDocResponse

//    @POST("mparivahan/wrapperapi-stg/sarathi/applDetails/uploadMicro/getApplicationInfo")
//    @Headers("Accept:application/json", "Content-Type:application/json")
//    suspend fun getApplicationStatus(@Body params: DlApplStatusRequest, @Header("timestamp") timestamp: String): SecurityModle

    @POST("sarathi/applDetails/uploadMicro/getApplicationInfo")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getApplicationStatus(@Body params: DlApplStatusRequest, @Header("timestamp") timestamp: String): SecurityModle

}