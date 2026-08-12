package com.nic.mparivahan.DLServicesAuth.Repository

import android.content.Context
import com.nic.mparivahan.APIController
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import okhttp3.RequestBody

class DlServicesRepository constructor(
    private val dlServiceInt: DlServiceInt,
    val context: Context
) {
    var UserSessionManager: UserSessionManager = UserSessionManager(context)

    fun getDlDetails_new(requestBody: RequestBody, currentTime: String) =
        dlServiceInt.getDlDetails_new(
            NapixCons.getNexgenNrapi() + APIController.getInstance().GetLicenceDetails(),
            requestBody,
            currentTime
        )

    /*    fun getSendOtpRes(requestBody: RequestBody) = dlServiceInt.getSendOtpRes(requestBody)*/
    fun getSendOtpRes(requestBody: RequestBody, currentTime: String) =
        dlServiceInt.getSendOtpRes(
            NapixCons.getNexGenAlert() + APIController.getInstance().SendSmsAlert(),
            requestBody,
            currentTime
        )

    /*    fun getResendOtp(requestBody: RequestBody) = dlServiceInt.getResendOtp(requestBody)*/
    fun getResendOtp(requestBody: RequestBody, currentTime: String) =
        dlServiceInt.getResendOtp(
            NapixCons.getNexGenAlert() + APIController.getInstance().ReSendSMSAlerts(),
            requestBody,
            currentTime
        )

    /*    fun verifyOtpDetails(requestBody: RequestBody) = dlServiceInt.verifyOtpDetails(requestBody)*/
    fun verifyOtpDetails(requestBody: RequestBody, currentTime: String) =
        dlServiceInt.verifyOtpDetails(
            NapixCons.getNexGenAlert() + APIController.getInstance().VerifySMSOtp(),
            requestBody,
            currentTime
        )

    fun getDLEligibleReuest(requestBody: RequestBody, currentTime: String) =
        dlServiceInt.getEligibleServices(requestBody, currentTime)

    fun getLastEndorsedRTO(requestBody: RequestBody, currentTime: String) =
        dlServiceInt.getLastEndorsedRTO(requestBody, currentTime)

    /*
        fun getDlDetails_WithOutDOB(requestBody: RequestBody) =
            dlServiceInt.getDlDetails_WithOutDOB(requestBody)

        fun getCurrentState(requestBody: RequestBody, currentTime: String) =
            dlServiceInt.getCurrentState(NapixCons.getNexGenMaster()+"service/getStateMaster",requestBody, currentTime)
    */

    fun getCurrentState(requestBody: RequestBody, currentTime: String) =
        dlServiceInt.getCurrentState(
            NapixCons.getNapixSarth() + "sarathi/sarathiWS/getSeStatesList/stateMast",
            requestBody,
            currentTime
        )


    fun getCurrentRTO(requestBody: RequestBody, currentTime: String) =
        dlServiceInt.getCurrentRTO(requestBody, currentTime)

    fun customStateRepo(requestBody: RequestBody, currentTime: String) =
        dlServiceInt.getCustomState(requestBody, currentTime)
}