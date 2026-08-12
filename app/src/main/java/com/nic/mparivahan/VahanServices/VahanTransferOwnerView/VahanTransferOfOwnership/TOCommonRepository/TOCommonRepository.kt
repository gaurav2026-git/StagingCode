package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonRepository

import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonService.TOCommonService
import okhttp3.RequestBody

class TOCommonRepository constructor(private val retrofitService: TOCommonService) {
    fun getTOCommonData(requestBody: RequestBody, currentTime: String) = retrofitService.getTOCommonServices(requestBody, currentTime)

}