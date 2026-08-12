package com.nic.mparivahan.VahanEkyc

import okhttp3.RequestBody

class VahanEkycRespository constructor(private val retrofitService: EkYCService)
    {

        fun doAadhaarRequest(requestBody: RequestBody) = retrofitService.doAadhaarRequest(requestBody)
        fun ekycRequest(requestBody: RequestBody,currentTime:String) = retrofitService.ekycRequest(requestBody,currentTime)
        fun ekycVerifyOtp(requestBody: RequestBody,currentTime:String) = retrofitService.ekycVerifyOtp(requestBody,currentTime)
}
