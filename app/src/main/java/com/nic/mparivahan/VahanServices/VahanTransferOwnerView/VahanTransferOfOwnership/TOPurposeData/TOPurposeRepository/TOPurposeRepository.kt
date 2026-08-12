package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeRepository

import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeService.TOPurposeService
import okhttp3.RequestBody


class TOPurposeRepository constructor(private val retrofitService: TOPurposeService)
{
    fun getTOPuroposeData(requestBody: RequestBody, currentTime: String) = retrofitService.getTOPuroposeData(requestBody, currentTime)
}