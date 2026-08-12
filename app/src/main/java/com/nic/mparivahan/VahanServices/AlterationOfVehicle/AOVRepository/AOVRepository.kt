package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVRepository

import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVServices.AOVServices
import okhttp3.RequestBody


class AOVRepository constructor(private val retrofitService: AOVServices) {


    fun getAOVData(requestBody: RequestBody, currentTime:String) = retrofitService.getAOVData(requestBody,currentTime)


}