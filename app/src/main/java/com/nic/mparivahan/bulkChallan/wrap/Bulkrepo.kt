package com.nic.mparivahan.bulkChallan.wrap

import okhttp3.RequestBody

class bulkrepo(private val retrofitService: bulkinterface) {

    fun paymentBeforeRepo(request: RequestBody, currentTime: String) =
        retrofitService.paymentBefore(request, currentTime)

    fun paymentAfterRepo(request: RequestBody, currentTime: String) =
        retrofitService.paymentAfter(request, currentTime)

    fun paymentVerifyRepo(request: RequestBody, currentTime: String) =
        retrofitService.paymentVerify(request, currentTime)

    fun mobSearchRepo(request: RequestBody, currentTime: String) =
        retrofitService.mobDetails(request, currentTime)

    fun mobSendOtp(request: RequestBody, currentTime: String) =
        retrofitService.mobOtp(request, currentTime)

    fun mobVerifyOtp(request: RequestBody, currentTime: String) =
        retrofitService.mobOtpVerify(request, currentTime)

    fun getfeetList(requestBody: RequestBody, currentTime: String) =
        retrofitService.getfeetList(requestBody, currentTime)

    fun updatedmobSearchRepo(request: RequestBody, currentTime: String) =
        retrofitService.updatedMobDetails(request, currentTime)
}