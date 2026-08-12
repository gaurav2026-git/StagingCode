package com.nic.mparivahan.Checkpost.CheckPostRepository

import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import okhttp3.RequestBody

class CheckPostRepository constructor(private val retrofitService: CheckPostService)
{
    fun getCheckPostDetail(requestBody: RequestBody,currentTime: String) = retrofitService.getDetailsCheckPost(requestBody,currentTime)
    fun getCheckPostDetailVehicle(requestBody: RequestBody, currentTime: String)= retrofitService.getDetailsCheckPostVehicle(requestBody,currentTime)
}