package com.nic.mparivahan.VahanServices.DownloadReceiptPackage

import com.nic.mparivahan.VahanServices.VahanService.DownloadReceiptService

class ReceiptRespository constructor(private val retrofitService: DownloadReceiptService)
{
    fun validateDownloadReceipt(application_no: String, rc_number: String, chassi: String) = retrofitService.validateDownloadReceipt(application_no, rc_number, chassi)

}
