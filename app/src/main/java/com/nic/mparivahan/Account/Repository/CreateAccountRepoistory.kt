package com.nic.mparivahan.Account.Repository

import com.nic.mparivahan.APIController
import com.nic.mparivahan.Account.CreateAccountServices
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.NexGenCons.NapixCons.Companion.getmPariCitizen
import com.nic.mparivahan.NexGenCons.NapixCons.Companion.validCtzUserSignUp
import okhttp3.RequestBody


class CreateAccountRepoistory constructor(private val retrofitService: CreateAccountServices) {

    fun getSendOtpRes(requestBody: RequestBody, currentTime: String) =
        retrofitService.getSendOtpRes(
            NapixCons.getNexGenAlert() + APIController.getInstance().SendSmsAlert(),
            requestBody,
            currentTime
        )

    fun verifyOtpDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.verifyOtpDetails(
            NapixCons.getNexGenAlert() + APIController.getInstance().VerifySMSOtp(),
            requestBody,
            currentTime
        )

    fun regiterUser(requestBody: RequestBody, currentTime: String) = retrofitService.regiterUser(
        NapixCons.getNexGenCitizen() + "service/registerCitizenUser",
        requestBody,
        currentTime
    )

    // fun getUserDetails(requestBody: RequestBody, currentTime : String) = retrofitService.getUserDetails(NapixCons.getNexGenCitizen()+"service/validCtzUser",requestBody, currentTime)

    fun getUserDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getUserDetails(validCtzUserSignUp(), requestBody, currentTime)


    fun getResendOtp(requestBody: RequestBody, currentTime: String) =
        retrofitService.getResendOtp(
            NapixCons.getNexGenAlert() + APIController.getInstance().ReSendSMSAlerts(),
            requestBody,
            currentTime
        )

    fun getStateMasterList(requestBody: RequestBody, currentTime: String) =
        retrofitService.getStateMasterList(
            NapixCons.getNexGenMaster() + "service/getStateMaster",
            requestBody,
            currentTime
        )
}

