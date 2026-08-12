package com.nic.mparivahan.dlservices.ui.dlextract

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetReasonsTransWiseRequest
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetReasonsTransWiseResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlExtraService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusResponse
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*

class DlExtractReasons(
    val app: Application,
    var transCode: String = "523",
    var agentId: String = "sakalaHR",
    var agentPwd: String = "975867c068a4e3e043058b5aaeebbeb5",
    var agentIpAddress: String = "10.248.213.244",
    var agentServiceName: String = "SarathiMobileService"
) {

    val dlResponseData = MutableLiveData<GetReasonsTransWiseResponse>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (NetworkStatus.networkAvailable(app)) {
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(app).create(DlExtraService::class.java)
            try {
                val res = service.getReasonsTransWise(getParam(), currentTime)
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
                    val typeCasted =  Gson().fromJson(decryptedString, GetReasonsTransWiseResponse::class.java)
                    dlResponseData.postValue(typeCasted)

 //                   ApiMonitorLog.SaveAPIMonitoringLogs(app,
 //                       Contstant.SARTHI_SERVICE, SarathiApiConstants.getReasonsTransWise,
 //                       SarathiApiConstants.response_code, SarathiApiConstants.response_msg)

                } catch (e: Exception) {
                    e.printStackTrace()
                    Log.d("DecRes-", e.localizedMessage)

                    ApiMonitorLog.SaveAPIMonitoringLogs(app,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getReasonsTransWise,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                e.message?.let { Log.e(LOG_TAG + "a", it) }

                ApiMonitorLog.SaveAPIMonitoringLogs(app,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getReasonsTransWise,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    fun getParam(): GetReasonsTransWiseRequest {
        return GetReasonsTransWiseRequest(
            transCode
        )
    }

}