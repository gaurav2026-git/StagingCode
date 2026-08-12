package com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry

import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import okhttp3.RequestBody

class VahanDupFitnessRespository constructor(private val retrofitService: DuplicateFitnessService) {

    fun sendReqForDFC(requestBody: RequestBody, currentTime: String) =
        retrofitService.sendReqForDFC(requestBody, currentTime)

    fun sendReqForRCS(requestBody: RequestBody, currentTime: String) =
        retrofitService.sendReqForRCS(requestBody, currentTime)

    fun sendReqForRCC(requestBody: RequestBody, currentTime: String) =
        retrofitService.sendReqForRCC(requestBody, currentTime)

    fun sendReqForDP(requestBody: RequestBody, currentTime: String) =
        retrofitService.sendReqForDP(requestBody, currentTime)

    fun sendReqDupList(requestBody: RequestBody, currentTime: String) =
        retrofitService.sendReqDupList(requestBody, currentTime)

    fun sendReqForRCR(requestBody: RequestBody, currentTime: String) =
        retrofitService.sendReqForRCR(requestBody, currentTime)

    fun temPermit(requestBody: RequestBody, currentTime: String) =
        retrofitService.temPermit(requestBody, currentTime)

    fun calculateValidupto(requestBody: RequestBody, currentTime: String) =
        retrofitService.calculateValidupto(requestBody, currentTime)

    fun searchgoodstype(requestBody: RequestBody, currentTime: String) =
        retrofitService.searchgoodstype(requestBody, currentTime)

    fun sendReqTemPermit(requestBody: RequestBody, currentTime: String) =
        retrofitService.sendReqTemPermit(requestBody, currentTime)

    fun getPermitFees(requestBody: RequestBody, currentTime: String) =
        retrofitService.getPermitFees(requestBody, currentTime)


    fun getSpPermitDetail(requestBody: RequestBody, currentTime: String) =
        retrofitService.specialPermitDetails(requestBody, currentTime)

    fun validateDateSpPermit(requestBody: RequestBody, currentTime: String) =
        retrofitService.calculateValidUptoSpPermit(requestBody, currentTime)

    fun saveReqSaveSpPermit(requestBody: RequestBody, currentTime: String) =
        retrofitService.saveDraftApplSpPermit(requestBody, currentTime)

}
