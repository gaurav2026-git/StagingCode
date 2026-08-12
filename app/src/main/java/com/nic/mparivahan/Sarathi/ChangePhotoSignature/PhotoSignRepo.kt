package com.nic.mparivahan.Sarathi.ChangePhotoSignature

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetForGivenDLNumberResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlExtraService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Base64

class PhotoSignRepo (
    val app: Application,
    var dlno: String?,
    var dob: String?,
    var rtoCodeDLTr: String?,
    var dupDlReasonCode: String?,
    var dupDlReasonName: String?,

    var agentId: String = "mobSARATHI",
    var agentPwd: String = "657d1c758e2e95af0014e16f5109f933",
    var agentIpAddress: String = "10.248.210.8",
    var agentServiceName: String = "sarathiservice"
) {

    lateinit var decryptedString: String
    val dlResponseData = MutableLiveData<GetAckDetForGivenDLNumberResponse>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(app)) {

            val currentTime = System.currentTimeMillis().toString()

            val service = ApiInstance.getInstance(app).create(DlExtraService::class.java)
            try {
                val res = service.getPhotoSign(getParam(), currentTime)

                try {
                    decryptedString =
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
                    Log.d("DuplicateDlResp", decryptedString)
                    val typeCasted = Gson().fromJson(
                        decryptedString,
                        GetAckDetForGivenDLNumberResponse::class.java
                    )
                    dlResponseData.postValue(typeCasted)

                } catch (e: Exception) {
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        app,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    app,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    fun getParam(): PhotoSignRequest {

        val selectService = PhotoSignSerList()
        selectService.jsonMember528 = "CHANGE OF PHOTO AND SIGNATURE IN DL"

        var requestData = PhotoSignRequest()
        requestData.dlno = dlno
        requestData.dob = dob
        requestData.rtoCodeDLTr = rtoCodeDLTr
        requestData.selectedDLSerList = selectService
        requestData.cobDlReasonCode = dupDlReasonCode
        requestData.cobDlReasonName = dupDlReasonName
        requestData.agentId = agentId
        requestData.agentPwd = agentPwd
        requestData.agentServiceName = agentServiceName
        requestData.agentIpAddress = agentIpAddress


        Log.e(LOG_TAG + "par", requestData.toString())
        return requestData

    }

}