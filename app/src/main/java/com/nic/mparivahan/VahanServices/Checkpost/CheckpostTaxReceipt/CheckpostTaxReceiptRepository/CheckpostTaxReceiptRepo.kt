package com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptRepository

import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptServices.CheckpostTaxReceiptServices
import okhttp3.RequestBody

class CheckpostTaxReceiptRepo constructor(private val retrofitService: CheckpostTaxReceiptServices)
{
    fun availableReceipt(requestBody: RequestBody, currentTime: String) = retrofitService.searchavailableReceipt(requestBody,currentTime)
}