package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftRepository

import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftService.RPSaveToDraftService
import okhttp3.RequestBody

class RPSaveToDraftRepository constructor(private val retrofitService: RPSaveToDraftService) {

    fun rpSaveToDraftService(requestBody: RequestBody, currentTime: String) = retrofitService.savetoDrfatRP(requestBody,currentTime)
}