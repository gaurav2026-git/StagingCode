package com.nic.mparivahan.RC.Repository

import com.nic.mparivahan.RC.RcInterface.RcImpoundService
import okhttp3.RequestBody

class RcImpoundRepository constructor(private val retrofitService: RcImpoundService)
{
    fun getRcImpound(requestBody: RequestBody, currentTime: String)  = retrofitService.checkImpoundRc(requestBody, currentTime)
    fun getDlImpound(requestBody: RequestBody, currentTime: String) = retrofitService.checkImpoundDl(requestBody, currentTime)
}