package com.nic.mparivahan.dlservices.data.network

import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.data.model.StateResponse
import com.nic.mparivahan.dlservices.data.model.DlImageVerification
import com.nic.mparivahan.dlservices.data.model.DlLastRtoRequest
import retrofit2.http.*

interface DlOtherService {

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/getSeStatesList/stateMast")
    suspend fun getState(@Body params: DlState, @Header("timestamp") timestamp: String): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/getDistricts/distmast")
    suspend fun getDistricts(@Body params: DlDist, @Header("timestamp") timestamp: String): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/getSubDistricts/subDistmast")
    suspend fun getSubDistricts(@Body params: DlTaluka, @Header("timestamp") timestamp: String): SecurityModle

    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST("sarathi/sarathiWS/getVillageAndTown/villageOrTownMast")
    suspend fun getVillageOrTown(@Body params: DlVillageOrTown, @Header("timestamp") timestamp: String): SecurityModle

    //@POST("dlservices/apis/services/getRtoList/")
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST
    suspend fun getRto(@Url url:String,@Body params: DlRto): DlStatusResponse

   // @POST("http://164.100.78.54/dlservices/apis/services/checkImage/")
    @Headers("Accept:application/json", "Content-Type:application/json")
    @POST
    suspend fun getImageVerification(@Url url:String,@Body params: DlImageVerification): DlPhotoStatusResponse

   // @POST("http://164.100.78.54/dlservices/apis/services/getLastRtoDetails/")
    @POST
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getLastRto(@Url url:String,@Body params: DlLastRtoRequest): DlStatusResponse

   // @POST("http://164.100.78.54/dlservices/apis/services/stateCustom/")
    @POST
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun getCustomState(@Url url:String,@Body params: DlRto): DlStatusResponse

}