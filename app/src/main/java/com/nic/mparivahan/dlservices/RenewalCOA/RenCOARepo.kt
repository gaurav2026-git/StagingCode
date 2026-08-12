package com.nic.mparivahan.dlservices.RenewalCOA

import okhttp3.RequestBody

class RenCOARepo constructor(private val retrofitService: RenCOAInterface) {

    fun repCOARepo(requestBody: RequestBody, currentTime: String) =  retrofitService.repCOAInterface(requestBody, currentTime)
    fun DupChangeAdd(requestBody: RequestBody, currentTime: String) = retrofitService.DupChangeAdd(requestBody, currentTime)
    fun RenCOA(requestBody: RequestBody, currentTime: String) =  retrofitService.renewalDlCOAInterface(requestBody, currentTime)
}