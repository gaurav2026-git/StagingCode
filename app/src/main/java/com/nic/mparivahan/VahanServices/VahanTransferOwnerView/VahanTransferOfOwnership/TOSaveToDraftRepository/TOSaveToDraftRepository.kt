package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftRepository

import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import okhttp3.RequestBody

class TOSaveToDraftRepository constructor(private val retrofitService: TOSaveToDraftService) {

    fun toSaveToDraftService(requestBody: RequestBody,currentTime:String) = retrofitService.savetoDrfatTO(requestBody,currentTime)
}