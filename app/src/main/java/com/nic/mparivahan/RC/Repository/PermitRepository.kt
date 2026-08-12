package com.nic.mparivahan.RC.Repository

import com.nic.mparivahan.RC.RcInterface.AllIndiaPermit
import okhttp3.RequestBody

class PermitRepository constructor(private val retrofitService: AllIndiaPermit) {

    fun getAllIndiaPermit(requestBody: RequestBody, currentTime: String) =
        retrofitService.getAllIndiaPermit(requestBody, currentTime)

}