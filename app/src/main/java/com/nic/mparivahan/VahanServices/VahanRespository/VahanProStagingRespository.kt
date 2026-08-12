package com.nic.mparivahan.VahanServices.VahanRespository

import com.nic.mparivahan.VahanServices.VahanService.VahanProStagingService
import okhttp3.RequestBody

class VahanProStagingRespository constructor(private val retrofitService: VahanProStagingService) {

    fun getValidateregandchasino(requestBody: RequestBody, currentTime: String) =
        retrofitService.getValidateregandchasino(requestBody, currentTime)



}
