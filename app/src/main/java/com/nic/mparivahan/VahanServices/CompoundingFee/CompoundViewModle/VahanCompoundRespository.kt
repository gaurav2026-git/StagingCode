package com.nic.mparivahan.VahanServices.CompoundingFee.CompoundViewModle

import com.nic.mparivahan.VahanServices.CompoundingFee.CompoundFeeServices
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicateFitnessService
import com.nic.mparivahan.VahanServices.HPA.Network.HServices
import okhttp3.RequestBody

class VahanCompoundRespository constructor(private val retrofitService: CompoundFeeServices)
{

    fun compoundfeeothers(requestBody: RequestBody,currentTime: String) = retrofitService.compoundfeeothers(requestBody,currentTime)
    fun compoundfeedl(requestBody: RequestBody,currentTime: String) = retrofitService.compoundfeedl(requestBody,currentTime)

}
