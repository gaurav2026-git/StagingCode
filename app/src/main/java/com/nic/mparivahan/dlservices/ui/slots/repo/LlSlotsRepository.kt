package com.nic.mparivahan.dlservices.ui.slots.repo

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.NetworkStatus
import com.nic.mparivahan.dlservices.ui.slots.DlSlotsService
import com.nic.mparivahan.dlservices.ui.slots.model.SlotsDetRequest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.util.Base64

class LlSlotsRepository(
        private var mApp: Application,
        var rtocd: String,
        var campid: String,
        var campcd: String
) {

    val getData = MutableLiveData<JSONObject>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            getLlStatusService()
        }
    }

    @WorkerThread
    suspend fun getLlStatusService() {
        if (NetworkStatus.networkAvailable(mApp)) {
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(mApp).create(DlSlotsService::class.java)
            try {
                val res = service.getLlSlotDet(SlotsDetRequest(rtocd, campid, campcd), currentTime)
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

                    val jsonObj = JSONObject(decryptedString)
                    getData.postValue(jsonObj)

                } catch (e: Exception) {
                    e.printStackTrace()

                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                            Contstant.SARTHI_SERVICE, SarathiApiConstants.insSltDet,
                            Contstant.SessionTimeOut,
                            Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.insSltDet,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                )
            }
        }
    }

}