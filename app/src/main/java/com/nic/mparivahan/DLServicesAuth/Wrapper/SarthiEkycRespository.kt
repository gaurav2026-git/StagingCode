package com.nic.mparivahan.DLServicesAuth.Wrapper

import com.nic.mparivahan.VahanEkyc.EkYCService
import okhttp3.RequestBody

class SarthiEkycRespository constructor(private val retrofitService: EkYCService) {

    fun doAadhaarRequest(requestBody: RequestBody) = retrofitService.doAadhaarRequest(requestBody)

    fun ekycRequest(requestBody: RequestBody, currentTime: String) =
        retrofitService.ekycRequest(requestBody, currentTime)

    fun ekycVerifyOtp(requestBody: RequestBody, currentTime: String) =
        retrofitService.ekycVerifyOtp(requestBody, currentTime)
}
