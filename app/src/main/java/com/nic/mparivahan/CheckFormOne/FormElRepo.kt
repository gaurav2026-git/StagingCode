package com.nic.mparivahan.DLServicesAuth.CheckEligibility

import okhttp3.RequestBody

class FormElRepo constructor(private val retrofitService: FromEligCheck) {

    //fun formOneFun(requestBody: RequestBody) = retrofitService.FormOneInter(requestBody)
    //fun serviceCheckPojo(requestBody: RequestBody) = retrofitService.ServiceCheck(requestBody)
    fun formOneFun(requestBody: RequestBody, currentTime: String) = retrofitService.FormOneInter(requestBody, currentTime)

    fun serviceCheckPojo(request: RequestBody, currentTime: String) =
        retrofitService.ServiceCheck(request, currentTime)

}