package com.nic.mparivahan.dlservices.ReplacementCOA

import okhttp3.RequestBody

class RepCOARepo constructor(private val retrofitService: RepCOAInterface) {

    fun repCOARepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.repCOAInterface(requestBody, currentTime)
}