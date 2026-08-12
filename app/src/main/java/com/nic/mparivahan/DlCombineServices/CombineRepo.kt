package com.nic.mparivahan.DlCombineServices

import okhttp3.RequestBody


class CombineRepo constructor(private val retrofitService: CombineServiceInterface) {

    fun multiServiceRepo(requestBody: RequestBody, timeStamp : String) =
        retrofitService.getAckDetForGivenDLNumber(requestBody, timeStamp)

}
