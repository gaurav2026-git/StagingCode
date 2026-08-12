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
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlOtherService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusResponse
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*


class DlVillageOrTownRepository(
    val app: Application,
    var stCode: String,
    var distCode: String,
    var subDistCode: String,
    var villageOrTown: String,
    var agentId: String = "DelhTrans",
    var agentPwd: String = "d9fe1613399b0883e4ecf3f710e18317",
    var agentIpAddress: String = "164.100.161.142",
    var agentServiceName: String = "sarathiservice"
) {

    val dlResponseData = MutableLiveData<VillageOrTownResponse>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(app)) {
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(app).create(DlOtherService::class.java)
            try {
                val res = service.getVillageOrTown(getParam(), currentTime)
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
                        Gson().fromJson(decryptedString, VillageOrTownResponse::class.java)
                    dlResponseData.postValue(typeCasted)

 //                   ApiMonitorLog.SaveAPIMonitoringLogs(app,
 //                       Contstant.SARTHI_SERVICE, SarathiApiConstants.villageOrTownMast,
 //                       SarathiApiConstants.response_code, SarathiApiConstants.response_msg)
                } catch (e: Exception) {
                    e.printStackTrace()
                    Log.d("DecRes-", e.localizedMessage)
                    ApiMonitorLog.SaveAPIMonitoringLogs(app,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.villageOrTownMast,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                e.message?.let { Log.e(LOG_TAG + "a", it) }
                ApiMonitorLog.SaveAPIMonitoringLogs(app,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.villageOrTownMast,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    fun getParam(): DlVillageOrTown {
        return DlVillageOrTown(
            agentId,
            agentPwd,
            agentIpAddress,
            agentServiceName,
            stCode,
            distCode,
            subDistCode,
            villageOrTown
        )
    }

}