package com.nic.mparivahan.Dashboard.EnabledServices.Repository

import com.nic.mparivahan.Dashboard.EnabledServices.Interfaces.ESInterface
import okhttp3.RequestBody

class ESRepository constructor(private val mESInterface: ESInterface) {
    fun getESRepo(requestBody: RequestBody, currentTime: String) = mESInterface.getEnableService(requestBody, currentTime)
}