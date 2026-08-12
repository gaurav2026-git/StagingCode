package com.nic.mparivahan.dlservices.ui.dobChange.Service

import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.dlservices.ui.dobChange.Repository.ChangeDobRequest
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST

interface DobChangesService {

    @POST("sarathi/sarathiWS/ServicesOnDL/getAckDetForGivenDLNumber")
    @Headers("Accept:application/json", "Content-Type:application/json")
    suspend fun changeDobForGivenDLNumber(
        @Body params: ChangeDobRequest,
        @Header("timestamp") timestamp: String
    ): SecurityModle
}