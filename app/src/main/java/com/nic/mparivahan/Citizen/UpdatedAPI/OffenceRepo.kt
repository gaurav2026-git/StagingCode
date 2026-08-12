package com.nic.mparivahan.Citizen.UpdatedAPI

import okhttp3.RequestBody

class OffenceRepo (private val retrofitService: OffenceUpdatedInterface) {
    fun submitAccRequest(requestBody: RequestBody, currentTime: String) =
        retrofitService.submitUpdatedAccidentReport(requestBody, currentTime)

    fun getHospitalRequest(requestBody: RequestBody, currentTime: String) =
        retrofitService.getHospitalList(requestBody, currentTime)

    fun getAccEvidence(requestBody: RequestBody, currentTime: String) =
        retrofitService.getAccEvidence(requestBody, currentTime)

    fun getStatusRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.getStatus(requestBody, currentTime)

    fun getDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getTmsDetails(requestBody, currentTime)
}