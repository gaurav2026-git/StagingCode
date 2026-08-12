package com.nic.mparivahan.Account.Repository

import android.provider.SyncStateContract
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Language.LanguageService
import com.nic.mparivahan.NexGenCons.NapixCons
import okhttp3.RequestBody

class SignInRepository constructor(private val retrofitService: SignService) {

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

    // fun getUserDetails(requestBody: RequestBody, currentTime : String) = retrofitService.getUserDetails(NapixCons.getNexGenCitizen()+"apis/validCtzUser",requestBody,currentTime)
    fun getUserDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getUserDetails(NapixCons.getmPariCitizen(), requestBody, currentTime)

    fun getResendOtp(requestBody: RequestBody, currentTime: String) = retrofitService.getResendOtp(
        NapixCons.getNexGenAlert() + APIController.getInstance().ReSendSMSAlerts(),
        requestBody,
        currentTime
    )

    fun getVirtualDocDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getVirtualDocDetails(
            NapixCons.getNexGenVirtual() + "service/getVirtualDocss",
            requestBody,
            currentTime
        )

    fun getUserLoginDetails(requestBody: RequestBody, currentTime: String) =
        retrofitService.getUserLogin(
            NapixCons.getNexGenCitizen() + APIController.getInstance().UserLogin(),
            requestBody,
            currentTime
        )

    fun getUserLogout(requestBody: RequestBody, currentTime: String) =
        retrofitService.getUserLogout(
            NapixCons.getNexGenCitizen() + "service/userLogout",
            requestBody,
            currentTime
        )

    fun getNotification(requestBody: RequestBody, currentTime: String) =
        retrofitService.getNotes(
            NapixCons.getNexGenMaster() + "service/getPopupMessage",
            requestBody,
            currentTime
        )


}
