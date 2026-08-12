package com.nic.mparivahan.VahanServices.TransferOfPermit.Repository

import com.nic.mparivahan.VahanServices.TransferOfPermit.Service.PermitTransferService
import okhttp3.RequestBody

class PermitTransferRepo(private val retrofitService: PermitTransferService) {

    fun surrenderPurList(requestBody: RequestBody, currentTime: String) =
        retrofitService.surrenderPurposeList(requestBody, currentTime)

    fun permitDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.permitDetails(requestBody, currentTime)

    fun permitDraft(requestBody: RequestBody, currentTime: String) =
        retrofitService.permitDraft(requestBody, currentTime)
}