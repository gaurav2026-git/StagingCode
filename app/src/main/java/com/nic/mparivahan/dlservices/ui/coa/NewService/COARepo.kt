package com.nic.mparivahan.dlservices.ui.coa.NewService

import okhttp3.RequestBody

class COARepo constructor(private val retrofitService: COAInterface) {

    fun addressRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.coaInterface(requestBody, currentTime)
}