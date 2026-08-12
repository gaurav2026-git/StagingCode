package com.nic.mparivahan.DLServicesAuth.eKyc

import com.nic.mparivahan.ClServices.ClInterface.ClInter
import okhttp3.RequestBody


class AdharRepo constructor(private val retrofitService: AadharInterface) {

/*    fun adharRepoFun(requestBody: RequestBody) = retrofitService.adharInter(requestBody)
    fun adharFinalRepo(requestBody: RequestBody) = retrofitService.adharFinalApi(requestBody)*/

    fun adharRepoFun(requestBody: RequestBody, currentTime: String) =
        retrofitService.adharInter(requestBody, currentTime)

    fun adharFinalRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.adharFinalApi(requestBody, currentTime)

    fun newServRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.newServInter(requestBody, currentTime)

}