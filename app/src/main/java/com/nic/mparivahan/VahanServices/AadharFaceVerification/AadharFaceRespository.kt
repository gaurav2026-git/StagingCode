package com.nic.mparivahan.VahanServices.AadharFaceVerification

import okhttp3.RequestBody

class AadharFaceRespository constructor(private val retrofitService: AadharFaceApiInterface) {

    fun generateAadharResponse(requestBody: RequestBody) = retrofitService.doGetResponse(requestBody)

    fun generateAadharResponse(requestBody: RequestBody, currentTime: String) =
        retrofitService.doGetResponse(requestBody, currentTime)
}