package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationRepo

import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationService.TOBuyerApplicationService
import okhttp3.RequestBody

class TOBuyerApplicationRepo constructor(private val retrofitService: TOBuyerApplicationService) {
    fun getAppDetails(requestBody: RequestBody, currentTime: String) = retrofitService.getApplicantDetail(requestBody, currentTime)
    fun getSelledetailsByRcChassis(requestBody: RequestBody, currentTime: String) = retrofitService.getSelledetailsByRcChassis(requestBody, currentTime)
}