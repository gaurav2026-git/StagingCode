package com.nic.mparivahan.Welcome.Repository

import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Welcome.VersionService
import okhttp3.RequestBody

class VersionRepoitory constructor(private val retrofitService: VersionService)
{
    fun getVersion(requestBody: RequestBody, currentTime: String) =
            retrofitService.getVersion(NapixCons.getNapix()+"mparivahan/version/service/getVersion",requestBody, currentTime)

    fun getServiceEnabledStates(requestBody: RequestBody, currentTime: String) =
            retrofitService.getServiceEnabledStates(requestBody, currentTime)

    fun getStateMasterList(requestBody: RequestBody, currentTime: String) =
            retrofitService.getStateMasterList(requestBody, currentTime)

}



