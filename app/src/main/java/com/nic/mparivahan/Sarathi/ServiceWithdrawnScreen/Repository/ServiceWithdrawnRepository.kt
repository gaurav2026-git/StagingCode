package com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository

import com.google.gson.JsonObject
import com.nic.mparivahan.APIController
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.ServiceWithdrawn
import okhttp3.RequestBody

class ServiceWithdrawnRepository constructor(private val retrofitService: ServiceWithdrawn) {

    /*fun checkApplicationDetails(requestBody: RequestBody) =
        retrofitService.getApplicationDetails(requestBody)*/

    fun getSendOtpRes(requestBody: RequestBody, currentTime: String) =
        retrofitService.getSendOtpRes(NapixCons.getNexGenAlert()+ APIController.getInstance().SendSmsAlert(),requestBody, currentTime)

    fun getResendOtp(requestBody: RequestBody, currentTime: String) =
        retrofitService.getResendOtp(NapixCons.getNexGenAlert()+APIController.getInstance().ReSendSMSAlerts(),requestBody, currentTime)

    /*    fun verifyOtpDetails(requestBody: RequestBody) = dlServiceInt.verifyOtpDetails(requestBody)*/
    fun verifyOtpDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.verifyOtpDetails(NapixCons.getNexGenAlert()+APIController.getInstance().VerifySMSOtp(),requestBody, currentTime)

    /*fun getAppliedServiceList(requestBody: RequestBody) = retrofitService.getAppliedListOfService(requestBody)

    fun checkSelectedWithDrawnService(requestBody: JsonObject) = retrofitService.validateService(requestBody)

    fun finalSubmitWithDrawn(requestBody: JsonObject) = retrofitService.submitWithDrawn(requestBody)*/

    //fun getReasonData() = retrofitService.getReason()

    //For Napix Api
    fun checkApplicationDetails(requestBody: RequestBody,  currentTime: String) =
        retrofitService.getApplicationDetails(requestBody, currentTime)

    fun getAppliedServiceList(requestBody: RequestBody, currentTime: String) = retrofitService.getAppliedListOfService(requestBody, currentTime)

    fun checkSelectedWithDrawnService(requestBody: JsonObject, currentTime: String) = retrofitService.validateService(requestBody, currentTime)

    fun finalSubmitWithDrawn(requestBody: JsonObject, currentTime: String) = retrofitService.submitWithDrawn(requestBody, currentTime)

    fun getReasonData(requestBody: JsonObject, currentTime: String) = retrofitService.getReason(requestBody, currentTime)

}