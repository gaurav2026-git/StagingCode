package com.nic.mparivahan.VahanServices.VahanRespository

import com.nic.mparivahan.APIController
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.VahanServices.VahanService.ApplicationServiceOtp
import okhttp3.RequestBody

class ApplicationOtpRepository constructor(private val retrofitService: ApplicationServiceOtp) {

    fun getSendOtpRes(requestBody: RequestBody,timeStamp:String) = retrofitService.getSendOtpRes(NapixCons.getNexGenAlert()+ APIController.getInstance().SendSmsAlert(),requestBody,timeStamp)
    fun verifyOtpDetails(requestBody: RequestBody,timeStamp:String) = retrofitService.verifyOtpDetails(NapixCons.getNexGenAlert()+APIController.getInstance().VerifySMSOtp(),requestBody,timeStamp)
    fun getResendOtp(requestBody: RequestBody,timeStamp:String) = retrofitService.getResendOtp(NapixCons.getNexGenAlert()+APIController.getInstance().ReSendSMSAlerts(),requestBody,timeStamp)
    fun getApplStatus(requestBody: RequestBody, currentTime: String) = retrofitService.getApplicationDetails(NapixCons.getNapixVahanApplStatus()+"knowappl/fetchyourApplDetails",requestBody, currentTime)
    fun getApplStatusUsingRc(requestBody: RequestBody,currentTime: String) = retrofitService.getApplicationDetailsUsingRc(NapixCons.getNapixVahanApplStatus()+"knowappl/fetchyourRegnDetails", requestBody, currentTime)
    fun downloadAppoinment(requestBody: RequestBody,currentTime: String) = retrofitService.downloadAppoinment(requestBody, currentTime)


}