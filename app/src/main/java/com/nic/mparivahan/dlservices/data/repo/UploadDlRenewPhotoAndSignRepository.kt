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
import com.nic.mparivahan.dlservices.data.model.DlPhotoStatusResponse
import com.nic.mparivahan.dlservices.data.model.UploadDlRenewalPhotoSignReqeust
import com.nic.mparivahan.dlservices.data.model.UploadPhotoSignReqeust
import com.nic.mparivahan.dlservices.data.model.temp.PhotoDto
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlRenewalServicesStatus
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.lib.AES
import com.nic.mparivahan.dlservices.utilities.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*

class UploadDlRenewPhotoAndSignRepository(
    val mApp: Application, val mApplNo: String, val mApplDob: String, val stateCode: String,
    val photoImg: String, val signImg: String, val status: Int
) {

    val dlResponseData = MutableLiveData<com.nic.mparivahan.dlservices.data.model.temp.PhotoDto>()
    private val randomNo = getRandomIntegerBetweenRange(9999.0, 99999.0)

    init {
        CoroutineScope(Dispatchers.IO).launch {
            callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(mApp)) {
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(mApp).create(DlRenewalServicesStatus::class.java)
            try {
                //encryption
                val res = service.uploadDlPhotoSign(
                    UploadPhotoSignReqeust(
                        mApplNo,
                        mApplDob,
                        stateCode,
                        photoImg,
                        signImg
                    ), currentTime
                )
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
                    val typeCasted = Gson().fromJson(decryptedString, PhotoDto::class.java)
                    dlResponseData.postValue(typeCasted)

//                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getDetails,
//                        SarathiApiConstants.response_code, SarathiApiConstants.saveBiomtrics)

                } catch (e: Exception) {
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.saveBiomtrics,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }

            } catch (cause: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.saveBiomtrics,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    // decryption handle here
    private fun extractResponseDecryp(serviceData: DlPhotoStatusResponse): String {
        val randomServerKey = decriptedBody(serviceData.param.toString(), makeApiDataEnc())
        val finalData = serviceData.responseBody?.let { AES.decrypt(it, randomServerKey) }
        return finalData.toString()
    }

    // used in encryption and decryption both.
    fun makeApiDataEnc(): String {
        val randomKey = generateRandomKey(randomNo)
        return randomKey
    }

    // ecryption handle here
    fun getRequestParamEcryp(): UploadDlRenewalPhotoSignReqeust {
        val jsonObj = UploadPhotoSignReqeust(mApplNo, mApplDob, stateCode, photoImg, signImg)

        Log.e("DEC_Request -- >", jsonObj.toString())

        val encBody = encriptedBody(jsonObj.toString(), makeApiDataEnc())
        val encRandomNo = encriptedRandomNum(randomNo)
        val request = UploadDlRenewalPhotoSignReqeust(encBody ?: "", encRandomNo ?: "")
        return request
    }

}