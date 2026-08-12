package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVRepository

import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVServices.AOVSaveToDraftService
import okhttp3.RequestBody

class AOVSaveToDraftRepository constructor(private val retrofitService: AOVSaveToDraftService) {

    fun saveToDraft(requestBody: RequestBody,currentTime:String) = retrofitService.savetoDraftAOV(requestBody,currentTime)

}
