package com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterServices

import okhttp3.RequestBody


class AllotmentLetterRepository (private val retrofitService: AllotmentLetterRetrofitServices)
{
    fun allotmentLetter(requestBody: RequestBody, currentTime: String) = retrofitService.allotmentLetter(requestBody,currentTime)
}