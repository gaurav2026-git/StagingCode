package com.nic.mparivahan.dlservices.data.repo

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.data.model.DlPhotoStatus
import com.nic.mparivahan.dlservices.data.model.DlPhotoStatusDycryResponse
import com.nic.mparivahan.dlservices.data.model.DlPhotoStatusFinalReqeust
import com.nic.mparivahan.dlservices.data.network.DlRenewalServicesStatus
import com.nic.mparivahan.dlservices.lib.AES
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusResponse
import com.nic.mparivahan.dlservices.utilities.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*

class GetDlRenewPhotoAndSignRepository(private var mApp: Application, private var mApplNo: String) {

    private var mApplDob: String = ""
    private var mApplRtoCd: String = ""
    private var calling: Boolean = false
    val dlResponseData = MutableLiveData<DlPhotoStatusDycryResponse>()
    val randomNo = getRandomIntegerBetweenRange(9999.0, 99999.0)

    constructor(mApp: Application, mApplNo: String, mApplDob: String, mApplRtoCd: String) : this(
        mApp,
        mApplNo
    ) {
        this.mApplDob = mApplDob
        this.mApplRtoCd = mApplRtoCd

        calling = true
    }

    init {
        CoroutineScope(Dispatchers.IO).launch {
            if (calling)
                callWebService(mApplDob, mApplRtoCd)
            else
                callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService(mApplDob: String, mApplRtoCd: String) {
        if (networkAvailable(mApp)) {
            val currentTime = System.currentTimeMillis().toString()

            val service = ApiInstance.getInstance(mApp).create(DlRenewalServicesStatus::class.java)
            try {
                val res =
                    service.getDlStatusPhotoSign(getRequestParam(mApplDob, mApplRtoCd), currentTime)
                Log.e(LOG_TAG, res.toString())
                try {
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                    Log.d("DecRes-", decryptedString)
                    val typeCasted =
                        Gson().fromJson(decryptedString, DlPhotoStatusDycryResponse::class.java)
                    dlResponseData.postValue(typeCasted)

//                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getDetails,
//                        SarathiApiConstants.response_code, SarathiApiConstants.response_msg)
                } catch (e: Exception) {
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getDetails,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }

            } catch (cause: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getDetails,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(mApp)) {
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(mApp).create(DlRenewalServicesStatus::class.java)
            try {
                val res = service.getDlUploadPhotoSign(getRequestParam("", ""), currentTime)
                Log.d("_update", res.toString())
                try {
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                    Log.d("DecRes-", decryptedString)
                    val typeCasted =
                        Gson().fromJson(decryptedString, DlPhotoStatusDycryResponse::class.java)
                    dlResponseData.postValue(typeCasted)

//                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getImage,
//                        SarathiApiConstants.response_code, SarathiApiConstants.response_msg)

                } catch (e: Exception) {
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getImage,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }

            } catch (cause: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getImage,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    fun makeApiDataEnc(): String {
        val randomKey = generateRandomKey(randomNo)
        return randomKey
    }

    fun getRequestParam(mApplDob: String, mApplRtoCd: String): DlPhotoStatusFinalReqeust {
        val jsonObj: DlPhotoStatus
        if (calling)
            jsonObj = DlPhotoStatus(mApplNo, mApplDob, mApplRtoCd)
        else
            jsonObj = DlPhotoStatus(mApplNo)

        val encBody = encriptedBody(jsonObj.toString(), makeApiDataEnc())
        val encRandomNo = encriptedRandomNum(randomNo)
        val request = DlPhotoStatusFinalReqeust(encBody ?: "", encRandomNo ?: "")
        return request
    }

}