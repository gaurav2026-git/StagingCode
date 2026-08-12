package com.nic.mparivahan.VahanServices.HPA.Repo

import com.nic.mparivahan.VahanServices.HPA.Network.HServices
import okhttp3.RequestBody

class HpaRespository constructor(private val retrofitService: HServices) {

    fun getStateMasterList(requestBody: RequestBody, currentTime: String) =
        retrofitService.getStateMasterList(requestBody, currentTime)

    fun getdistict(requestBody: RequestBody, currentTime: String) =
        retrofitService.getdistict(requestBody, currentTime)

/*
    fun getFeesDetails(rc_number: String, state_code: String, pur_code: String) =
        retrofitService.getFeesDetails(rc_number, state_code, pur_code)
*/

/*
    fun getBeforPaymentUrl(requestBody: RequestBody) =
        retrofitService.getBeforPaymentUrl(requestBody)
*/

    /*    fun RequestForHpa(requestBody: RequestBody) = retrofitService.RequestForHpa(requestBody)*/
    fun RequestForHpa(requestBody: RequestBody, currentTime: String) =
        retrofitService.RequestForHpa(requestBody, currentTime)

    fun getHtpType(requestBody: RequestBody, currentTime: String) = retrofitService.getHtpType(requestBody, currentTime)
}
