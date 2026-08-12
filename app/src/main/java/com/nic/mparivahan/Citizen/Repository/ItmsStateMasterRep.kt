package com.nic.mparivahan.Citizen.Repository

import com.nic.mparivahan.Citizen.Interfaces.ItmsDistictMaster
import com.nic.mparivahan.Citizen.Interfaces.OffenceInterface
import com.nic.mparivahan.NexGenCons.NapixCons
import okhttp3.RequestBody

class ItmsStateMasterRep constructor(private val retrofitService: ItmsDistictMaster) {


    fun itmsDisMaster(requestBody: RequestBody) =
        retrofitService.itmsDisMaster(NapixCons.getNapix()+"itmschallan/api/sentinel/users",requestBody)

}