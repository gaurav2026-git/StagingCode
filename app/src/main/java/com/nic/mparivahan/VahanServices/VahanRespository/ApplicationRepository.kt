package com.nic.mparivahan.VahanServices.VahanRespository

import com.nic.mparivahan.APIController
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import okhttp3.RequestBody

class ApplicationRepository constructor(private val retrofitService: ApplicationService) {

/*    fun getDisposeAppDetails(regsNo: String, chassisNo: String, applNo: String) =
        retrofitService.getDetailsDisposeApp(regsNo, chassisNo, applNo)*/

    fun getDisposeAppDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getDetailsDisposeApp(requestBody, currentTime)

/*    fun verifyOtp(regsNo: String, applNo: String, otp: String) =
        retrofitService.verifyOtp(regsNo, applNo, otp)*/

    fun verifyOtp(requestBody: RequestBody, currentTime: String) =
        retrofitService.verifyOtp(requestBody, currentTime)

/*    fun disposeApplication(requestBody: RequestBody) =
        retrofitService.disposeApplication(requestBody)*/

    fun disposeApplication(requestBody: RequestBody, currentTime: String) =
        retrofitService.disposeApplication(requestBody, currentTime)

    fun getSendOtpRes(requestBody: RequestBody,timeStamp:String) = retrofitService.getSendOtpRes(NapixCons.getNexGenAlert()+APIController.getInstance().SendSmsAlert(),requestBody,timeStamp)
    fun verifyOtpDetails(requestBody: RequestBody,timeStamp:String) = retrofitService.verifyOtpDetails(NapixCons.getNexGenAlert()+APIController.getInstance().VerifySMSOtp(),requestBody,timeStamp)
    fun getResendOtp(requestBody: RequestBody,timeStamp:String) = retrofitService.getResendOtp(NapixCons.getNexGenAlert()+APIController.getInstance().ReSendSMSAlerts(),requestBody,timeStamp)


    fun getPendingDetailsByRegNo(requestBody: RequestBody, currentTime: String) =
        retrofitService.getDetailsByRegNo(requestBody, currentTime)

    fun getPendingDetailsByTransNo(requestBody: RequestBody, currentTime: String) =
        retrofitService.getDetailsByTransNo(requestBody, currentTime)

    fun getPendingTaxBreak(requestBody: RequestBody, currentTime: String) = retrofitService.getPendingTransTaxBreak(requestBody, currentTime)

    fun verifyPendingTransaction(requestBody: RequestBody, currentTime: String) = retrofitService.verifyPendingPayment(requestBody, currentTime)
    //New Api to Verify Bank Data
    fun verifyPendingTransactionNew(requestBody: RequestBody, currentTime: String) = retrofitService.verifyPendingPaymentNew(requestBody, currentTime)
}