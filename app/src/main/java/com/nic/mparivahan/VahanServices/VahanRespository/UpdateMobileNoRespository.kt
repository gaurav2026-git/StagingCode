package com.nic.mparivahan.VahanServices.VahanRespository

import com.nic.mparivahan.NexGenCons.NapixCons.Companion.vahanVersion
import com.nic.mparivahan.VahanServices.VahanService.UpdateMobileNoService
import okhttp3.RequestBody

class UpdateMobileNoRespository constructor(private val retrofit: UpdateMobileNoService) {


    fun getUserDetails(requestBody: RequestBody, currentTime: String) =
        retrofit.getUserDetails(vahanVersion(),requestBody, currentTime)


    fun validateAadhar(requestBody: RequestBody, currentTime: String) =
        retrofit.validateAadharDetails(vahanVersion(),requestBody, currentTime)

    fun updateMobile(requestBody: RequestBody, currentTime: String) =
        retrofit.submitUpdateNo(vahanVersion(),requestBody, currentTime)

}