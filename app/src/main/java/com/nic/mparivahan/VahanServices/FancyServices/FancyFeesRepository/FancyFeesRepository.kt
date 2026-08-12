package com.nic.mparivahan.VahanServices.FancyServices.FancyFeesRepository

import okhttp3.RequestBody

class FancyFeesRepository constructor(private val retrofitService: FancyFeesServices)
{
    fun validateDownloadReceipt(requestBody: RequestBody, currentTime: String) = retrofitService.validateDownloadReceipt(requestBody, currentTime)
}
