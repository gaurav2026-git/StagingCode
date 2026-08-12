package com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyRepository

import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyService.AvailableFancyService
import okhttp3.RequestBody

class AvailableFancyRepository constructor(private val retrofitService: AvailableFancyService)
{

    fun availableFancyNumber(requestBody: RequestBody, currentTime: String) = retrofitService.searchAvailbaleFancy(requestBody,currentTime)
}