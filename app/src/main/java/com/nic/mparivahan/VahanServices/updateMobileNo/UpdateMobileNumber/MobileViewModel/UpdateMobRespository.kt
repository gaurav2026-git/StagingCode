package com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel

import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.VahanServices.VahanService.UpdateMobileNoService
import com.nic.mparivahan.VahanServices.VahanService.UpdateMobileUpdated
import okhttp3.RequestBody

class UpdateMobRespository constructor(private val retrofit: UpdateMobileUpdated) {


    fun getMobileRelatDetails(requestBody: RequestBody, currentTime: String) =
        retrofit.getMobileRelatDetails(NapixCons.vahanVersion(), requestBody, currentTime)

    fun validateAadhar(requestBody: RequestBody, currentTime: String) =
        retrofit.validateAadharDetails(NapixCons.vahanVersion(), requestBody, currentTime)

    fun updateMobile(requestBody: RequestBody, currentTime: String) =
        retrofit.submitUpdateNo(NapixCons.vahanVersion(), requestBody, currentTime)

}