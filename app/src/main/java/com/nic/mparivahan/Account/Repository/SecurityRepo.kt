package com.nic.mparivahan.Account.Repository

import com.nic.mparivahan.Account.GenerateSecurity
import okhttp3.RequestBody

class SecurityRepo (private val retrofitService: GenerateSecurity){

    fun generateRequest(requestBody: RequestBody, currentTime: String) =
        retrofitService.generate(requestBody, currentTime)

    fun userIdRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.generateUserId(requestBody, currentTime)
}