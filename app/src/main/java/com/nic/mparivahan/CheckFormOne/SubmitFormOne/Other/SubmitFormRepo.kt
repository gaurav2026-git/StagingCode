package com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other

import okhttp3.RequestBody


class SubmitFormRepo constructor(private val retrofitService: SubmitInterface) {

    /*fun repoFun(requestBody: RequestBody) = retrofitService.SubmitFunction(requestBody)*/

    fun repoFun(requestBody: RequestBody, currentTime: String) = retrofitService.SubmitFunction(requestBody, currentTime)

}