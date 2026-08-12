package com.nic.mparivahan.dlservices.DupChangeAdd

import okhttp3.RequestBody

class DupChangeAddRepo constructor(private val retrofitService: DupChangeAddInterface) {

    fun DupChangeAdd(requestBody: RequestBody, currentTime: String) =
        retrofitService.DupChangeAdd(requestBody, currentTime)
}