package com.nic.mparivahan.VahanServices.VahanMultiService

import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.VahanServices.VahanService.ApplicationServiceOtp
import okhttp3.RequestBody

class MultiServicRepository constructor(private val retrofitService: MultiService)
{
    fun getMultiSelectionAPI(requestBody: RequestBody,timeStamp:String) = retrofitService.getMultiSelectionAPI(requestBody,timeStamp)
    fun saveToDraft(requestBody: RequestBody,timeStamp:String) = retrofitService.saveToDraft(requestBody,timeStamp)
    fun multiServiceFees(requestBody: RequestBody,timeStamp:String) = retrofitService.multiServiceFees(requestBody,timeStamp)
    fun getBeforPaymentUrl(requestBody: RequestBody,timeStamp:String) = retrofitService.getBeforPaymentUrl(requestBody,timeStamp)
    fun submitFinalRequest(requestBody: RequestBody,timeStamp:String) = retrofitService.submitFinalRequest(requestBody,timeStamp)
    fun applySeller(requestBody: RequestBody,timeStamp:String) = retrofitService.applySeller(requestBody,timeStamp)
    fun applySellerAadhaar(requestBody: RequestBody,timeStamp:String) = retrofitService.applySellerAadhaar(requestBody,timeStamp)


}