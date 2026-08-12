package com.nic.mparivahan.dlservices.ui.slots

import com.nic.mparivahan.NewDlScreen.NewApi.NewDlApplicantRequest
import com.nic.mparivahan.NewDlScreen.NewApi.NewDlFetchRequest
import com.nic.mparivahan.NewDlScreen.NewApi.SaveSlotRequest
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.dlservices.ui.slots.model.SlotsDetRequest
import com.nic.mparivahan.dlservices.ui.slots.model.SlotsInstRequest
import com.nic.mparivahan.dlservices.ui.slots.model.SlotsRequest
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST

interface DlSlotsService {

//    @POST("mparivahan/wrapperapi-stg/sarathi/slots/rsServices/ApplcntDetails/getApplDtDet")
    @POST("sarathi/slots/rsServices/ApplcntDetails/getApplDtDet")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getApplDtDetSlots(
        @Body params: SlotsRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/slots/rsServices/FetchDTSlotDetails/getSlotDet")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getSlotDet(
        @Body params: SlotsDetRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/slots/rsServices/SaveDTSlotDetServ/insSltDet")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun insSlotDet(
        @Body params: SlotsInstRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/slots/rsServices/SlotAckmntServ/dltprovnlreceipt")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getAcknowDetails(
        @Body params: SlotsRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/slots/rsServices/FetchSlotDet/getSltDet")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getLlSlotDet(
            @Body params: SlotsDetRequest,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/slots/rsServices/SaveSlotDetServ/insSltDet")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun insLlSlotDet(
            @Body params: SlotsInstRequest,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @POST("sarathi/slots/rsServices/ApplcntDetails/getApplDet")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getLlDetSlots(
            @Body params: SlotsRequest,
            @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/slots/api/DLApplcntDetails/getApplDet")
    suspend fun getNewDlApplicant(
        @Body params: NewDlApplicantRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/slots/api/FetchDLSlotDet/getSltDet")
    suspend fun getFetchDLSlot(
        @Body params: NewDlFetchRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/slots/api/SaveDLSlotDet/insSltDet")
    suspend fun insDlSlotDet(
        @Body params: SaveSlotRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle

}