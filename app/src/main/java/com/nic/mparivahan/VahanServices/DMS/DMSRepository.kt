package com.nic.mparivahan.VahanServices.DMS

import com.nic.mparivahan.VahanServices.DMS.DInterface.DMSService
import okhttp3.RequestBody

class DMSRepository constructor(private val retrofitService: DMSService) {
    fun dmsConfig(requestBody: RequestBody, timeStamp: String) =
        retrofitService.dmsConfig(requestBody, timeStamp)

    fun uploadDMS(requestBody: RequestBody, timeStamp: String) =
        retrofitService.uploadDMS(requestBody, timeStamp)

    fun viewUplDoc(requestBody: RequestBody, timeStamp: String) =
        retrofitService.viewUplDoc(requestBody, timeStamp)

    fun UpdateDoc(requestBody: RequestBody, timeStamp: String) =
        retrofitService.UpdateDoc(requestBody, timeStamp)

}
