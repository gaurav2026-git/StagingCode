package com.nic.mparivahan.Sarathi.AddCov

import okhttp3.RequestBody

class AddCovRepo constructor(private val retrofitService: AddCovInterface) {

    fun requestCov(requestBody: RequestBody, currentTime: String) =
        retrofitService.dataRequest(requestBody, currentTime)

    fun requestCovSubmit(requestBody: RequestBody, currentTime: String) =
        retrofitService.dataSubmitRequest(requestBody, currentTime)

/*
    fun requestCov(requestBody: RequestBody) =
        retrofitService.dataRequest(requestBody)

    fun requestCovSubmit(requestBody: RequestBody) =
        retrofitService.dataSubmitRequest(requestBody)
*/

}
