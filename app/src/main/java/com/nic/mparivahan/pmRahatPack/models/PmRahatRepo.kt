package com.nic.mparivahan.pmRahatPack.models

import com.nic.mparivahan.NexGenCons.NapixCons
import okhttp3.RequestBody

class PmRahatRepo (private val retrofitService: PmRahatInterface){

    fun nodalRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.nodalList(requestBody, currentTime)

    fun groRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.groList(requestBody, currentTime)

    fun disRepo(requestBody: RequestBody, currentTime: String) =
        retrofitService.groDisList(requestBody, currentTime)

    fun getStateMasterList(requestBody: RequestBody, currentTime: String) =
        retrofitService.getStateMasterList(requestBody, currentTime)

    fun getDistMasterList(requestBody: RequestBody, currentTime: String) =
        retrofitService.getDistMasterList(requestBody, currentTime)

    fun getStates(requestBody: RequestBody, currentTime: String) =
        retrofitService.getStates(
            NapixCons.getNexGenMaster() + "service/getStateMaster",
            requestBody,
            currentTime
        )

}