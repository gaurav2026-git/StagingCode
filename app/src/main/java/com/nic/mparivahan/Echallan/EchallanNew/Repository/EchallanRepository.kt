package com.nic.mparivahan.Echallan.EchallanNew.Repository

import com.nic.mparivahan.APIController
import com.nic.mparivahan.Echallan.EchallanNew.Networking.SearchChallanService
import com.nic.mparivahan.NexGenCons.NapixCons
import okhttp3.RequestBody

class EchallanRepository constructor(private val retrofitService: SearchChallanService) {

    fun searchAllChallan(requestBody: RequestBody, currentTime: String) =
        retrofitService.searchAllChallan(requestBody, currentTime)

    fun getChallanList(requestBody: RequestBody, currentTime: String) =
        retrofitService.getChallanList(requestBody, currentTime)

    //fun searchPendingChallan(requestBody: RequestBody, currentTime: String) = retrofitService.searchChallanData(requestBody, currentTime)
    //fun demoVerifyPayment(requestBody: RequestBody, currentTime: String) = retrofitService.demoVerifyChallanPayment(requestBody, currentTime)
    fun getVirtualCourt(requestBody: RequestBody, currentTime: String) =
        retrofitService.getVirtualChallanDetails(requestBody, currentTime)

    fun verifyPayment(requestBody: RequestBody, currentTime: String) =
        retrofitService.verifyChallanPayment(requestBody, currentTime)

    fun etransPgi(requestBody: RequestBody, currentTime: String) =
        retrofitService.paymentEtransPgi(requestBody, currentTime)

    fun verifyEtransPgi(requestBody: RequestBody, currentTime: String) =
        retrofitService.verifyEtransPgiPayment(requestBody, currentTime)

    fun challanPdf(requestBody: RequestBody, currentTime: String) =
        retrofitService.getChallanPdf(requestBody, currentTime)


    fun getSendOtpRes(requestBody: RequestBody, currentTime: String) =
        retrofitService.getSendOtpRes(
            NapixCons.getNexGenAlert() + APIController.getInstance().SendSmsAlert(),
            requestBody,
            currentTime
        )

    /*    fun getResendOtp(requestBody: RequestBody) = dlServiceInt.getResendOtp(requestBody)*/
    fun getResendOtp(requestBody: RequestBody, currentTime: String) =
        retrofitService.getResendOtp(
            NapixCons.getNexGenAlert() + APIController.getInstance().ReSendSMSAlerts(),
            requestBody,
            currentTime
        )

    fun verifyOtpDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.verifyOtpDetails(
            NapixCons.getNexGenAlert() + APIController.getInstance().VerifySMSOtp(),
            requestBody,
            currentTime
        )

    fun initPayment(requestBody: RequestBody, currentTime: String) =
        retrofitService.newInitPayment(requestBody, currentTime)

    fun newVerifyPayment(requestBody: RequestBody, currentTime: String) =
        retrofitService.newVerifyPayment(requestBody, currentTime)

    fun afterPayment(requestBody: RequestBody, currentTime: String) =
        retrofitService.newAfterPayment(requestBody, currentTime)

}