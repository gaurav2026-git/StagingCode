package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerSaveToDraftAAdhar.ToSaveToDraftBuyerRepo

import okhttp3.RequestBody

class ToDraftRepoBuyer constructor(private val retrofitService: TOSaveToDraftServiceBuyerAadhar) {

    fun toSaveToDraftService(requestBody: RequestBody,currentTime:String) = retrofitService.savetoDrfatTO(requestBody,currentTime)
}