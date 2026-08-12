package com.nic.mparivahan.Sarathithreeservices.repository

import com.nic.mparivahan.APIController
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Sarathithreeservices.network.GetApplStatusService
import okhttp3.RequestBody

class GetApplInfoRepo constructor(private val getAppInfoService: GetApplStatusService) {

    fun getApplInfoCall(requestBody: RequestBody, currentTime: String) =
        getAppInfoService.getAppInfoCall(requestBody, currentTime)

    fun getApplInfoOTPCall(requestBody: RequestBody, currentTime: String) =
        getAppInfoService.getAppInfoOTPCall(NapixCons.getNexGenAlert()+APIController.getInstance().SendSmsAlert(),requestBody, currentTime)

    fun getApplInfoResendOTP(requestBody: RequestBody, currentTime: String) =
        getAppInfoService.getAppInfoResendOTP(NapixCons.getNexGenAlert()+APIController.getInstance().ReSendSMSAlerts(),requestBody, currentTime)

    fun getApplInfoVerifyOTP(requestBody: RequestBody, currentTime: String) =
        getAppInfoService.getAppInfoVerifyOTP(NapixCons.getNexGenAlert()+APIController.getInstance().VerifySMSOtp(),requestBody, currentTime)

    fun getApplStatus(requestBody: RequestBody, currentTime: String) =
        getAppInfoService.getAppStatus(requestBody, currentTime)

    fun getSlotPdf(requestBody: RequestBody, currentTime: String) =
        getAppInfoService.getSlotPdf(requestBody, currentTime)
}