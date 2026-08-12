package com.nic.mparivahan.VahanServices.VahanRespository

import com.nic.mparivahan.APIController
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import okhttp3.RequestBody

class VahanRepository constructor(private val retrofitService: VahanServiceConnection) {
    fun getSendOtpRes(requestBody: RequestBody, currentTime: String) =
        retrofitService.getSendOtpRes(NapixCons.getNexGenAlert()+APIController.getInstance().SendSmsAlert(),requestBody, currentTime)

    fun verifyOtpDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.verifyOtpDetails(NapixCons.getNexGenAlert()+APIController.getInstance().VerifySMSOtp(),requestBody, currentTime)


    fun getResendOtp(requestBody: RequestBody, currentTime: String) =
        retrofitService.getResendOtp(NapixCons.getNexGenAlert()+APIController.getInstance().ReSendSMSAlerts(),requestBody, currentTime)


    fun getRcValues(requestBody: RequestBody, currentTime: String) =
        retrofitService.getRcValues(requestBody, currentTime)



}
