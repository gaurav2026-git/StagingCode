package com.nic.mparivahan.Echallan.EchallanNew.Repository

import com.nic.mparivahan.Echallan.EchallanNew.Networking.StagingEchallanService
import okhttp3.RequestBody

class StagingEchallanRepo constructor(private val retrofitService: StagingEchallanService)  {

    fun stagingEtransPgi(requestBody: RequestBody, auth: String) = retrofitService.paymentEtransPgi(requestBody, auth)

    fun verifyEtransPgi(requestBody: RequestBody, auth: String) = retrofitService.verifyEtransPgiPayment(requestBody, auth)
}