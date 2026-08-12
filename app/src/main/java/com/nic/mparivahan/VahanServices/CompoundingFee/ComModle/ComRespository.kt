package com.nic.mparivahan.VahanServices.CompoundingFee.ComModle

import com.nic.mparivahan.VahanServices.CompoundingFee.CompoundFeeServices
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import com.nic.mparivahan.VahanServices.HPA.Network.HServices
import okhttp3.RequestBody

class ComRespository constructor(private val retrofitService: CompoundFeeServices) {

    fun compoundfeeothers(requestBody: RequestBody,currentTime: String) = retrofitService.compoundfeeothers(requestBody,currentTime)
    fun compoundfeedl(requestBody: RequestBody,currentTime: String) = retrofitService.compoundfeedl(requestBody,currentTime)
    fun nomineerelation(requestBody: RequestBody,currentTime: String) = retrofitService.nomineerelation(requestBody,currentTime)
    fun addnomineedraft(requestBody: RequestBody,currentTime: String) = retrofitService.addnomineedraft(requestBody,currentTime)

}
