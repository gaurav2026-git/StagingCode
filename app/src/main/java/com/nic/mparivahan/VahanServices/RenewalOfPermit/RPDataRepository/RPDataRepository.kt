package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataRepository

import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataServices.RPDataService
import okhttp3.RequestBody

class RPDataRepository constructor(private val retrofitService: RPDataService) {

    fun getRpData(requestBody: RequestBody, currentTime: String) =
        retrofitService.sendReqDupList(requestBody, currentTime)
}