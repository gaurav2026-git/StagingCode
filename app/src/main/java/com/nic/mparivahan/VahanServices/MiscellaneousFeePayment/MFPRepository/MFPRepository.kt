package com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPRepository

import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPService.MFPService
import okhttp3.RequestBody

class MFPRepository constructor(private val retrofitService: MFPService) {

    fun saveToDraft(requestBody: RequestBody,currentTime: String) = retrofitService.savetoDraftMFP(requestBody,currentTime)

}