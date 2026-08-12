package com.nic.mparivahan.Tax

import com.nic.mparivahan.Tax.Model.Beforepayment
import okhttp3.RequestBody


class PayTaxRepoitory constructor(private val retrofitService: PaytaxService) {


    fun getafterpayment(requestBody: RequestBody, currentTime: String) = retrofitService.getafterpayment(requestBody, currentTime)
    fun beforepayment(requestBody: RequestBody, currentTime: String) = retrofitService.beforepayment(requestBody, currentTime)
    fun getprintreciept(requestBody: RequestBody,currentTime: String) = retrofitService.getprintreciept(requestBody,currentTime)
    fun gettaxModeListener(requestBody: RequestBody,currentTime: String) = retrofitService.gettaxModeListener(requestBody,currentTime)
    fun getvahancapi(requestBody: RequestBody,currentTime: String) = retrofitService.getvahancapi(requestBody,currentTime)


}