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
import com.nic.mparivahan.dlservices.data.model.DlRenewalUploadDocFlow
import com.nic.mparivahan.dlservices.data.model.UploadDocFlowResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlRenewalServicesStatus
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Base64

class DlRenewalUploadDocFlowRepository(
    private var mApp: Application,
    var applNo: String,
    var transCode: String,
    var stateCode: String,
    var rtoCode: String,
    var acCode: Int = 123,
    var acStatus: String = "C",
    var flowSlno: String = "2",
    var agentId: String = "mobSARATHI",
    var agentPwd: String = "657d1c758e2e95af0014e16f5109f933"
) {

    val responseData = MutableLiveData<UploadDocFlowResponse>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            getDocStatusService()
        }
    }

    @WorkerThread
    suspend fun getDocStatusService() {
        if (networkAvailable(mApp)) {
            val service = ApiInstance.getInstance(mApp).create(DlRenewalServicesStatus::class.java)
            try {
                val currentTime = System.currentTimeMillis().toString()

                val requestPayload = DlRenewalUploadDocFlow(
                    applNo,
                    transCode,
                    stateCode,
                    rtoCode,
                    acCode,
                    acStatus,
                    flowSlno,
                    agentId,
                    agentPwd
                )
                Log.d("Request->", "Request Body: $requestPayload")

                val res = service.uploadDlDocFlow(requestPayload, currentTime)

                /*
                                val res = service.uploadDlDocFlow(
                                    DlRenewalUploadDocFlow(applNo, transCode, stateCode, rtoCode, acCode, acStatus, flowSlno),
                                    currentTime
                                )
                */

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
                    Log.e("Result--> flo", decryptedString)
                    val typeCasted =
                        Gson().fromJson(decryptedString, UploadDocFlowResponse::class.java)
                    responseData.postValue(typeCasted)

//                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.updateUploadFlow,
//                        SarathiApiConstants.response_code, SarathiApiConstants.response_msg)

                } catch (e: Exception) {
                    Log.e("Result--> flo_e", e.localizedMessage)
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.updateUploadFlow,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                Log.e("Result--> flo_exce", e.localizedMessage)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    mApp,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.updateUploadFlow,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

}