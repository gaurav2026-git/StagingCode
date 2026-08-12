package com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitRepository

import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitService.RenewalOfNPAPermitService
import okhttp3.RequestBody

class RenewalOfNPAPermitRepository constructor(private val retrofitService: RenewalOfNPAPermitService) {

    fun getNPAPermitDetail(requestBody: RequestBody,currentTime: String) = retrofitService.getNPAPermitResponse(requestBody,currentTime)

}