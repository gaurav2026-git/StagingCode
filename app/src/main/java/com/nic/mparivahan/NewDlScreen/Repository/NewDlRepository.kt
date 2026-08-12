package com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository

import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.NewDLService
import okhttp3.RequestBody

class NewDlRepository constructor(private val retrofitService: NewDLService) {

    /*fun checkLLExit(requestBody: RequestBody) =
        retrofitService.checkLLExitOrNot(requestBody)

    fun getDrivingSchoolList(requestBody: RequestBody) = retrofitService.getDrivingSchoolList(requestBody)

    fun submitRequest(requestBody: RequestBody) = retrofitService.submitDlRequest(requestBody)*/

    //For Napix Api

    fun checkLLExit(requestBody: RequestBody, currentTime: String) =
        retrofitService.checkLLExitOrNot(requestBody, currentTime)

    fun getDrivingSchoolList(requestBody: RequestBody, currentTime: String) = retrofitService.getDrivingSchoolList(requestBody, currentTime)

    fun submitRequest(requestBody: RequestBody, currentTime: String) = retrofitService.submitDlRequest(requestBody, currentTime)

}