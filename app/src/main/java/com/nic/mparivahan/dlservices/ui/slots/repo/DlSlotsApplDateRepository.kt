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
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.ui.slots.DlSlotsService
import com.nic.mparivahan.dlservices.ui.slots.model.SlotsRequest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.util.*

class DlSlotsApplDateRepository(
    private var mApp: Application,
    var applNo: String,
    var dob: String
) {

    val getData = MutableLiveData<JSONObject>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            getDocStatusService()
        }
    }

    @WorkerThread
    suspend fun getDocStatusService() {
        if (networkAvailable(mApp)) {
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(mApp).create(DlSlotsService::class.java)
            try {
                val res = service.getApplDtDetSlots(SlotsRequest(dob, applNo), currentTime)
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
                    Log.d("CheckSlot-", decryptedString)
                    val jsonObj = JSONObject(decryptedString)
                    getData.postValue(jsonObj)

 //                   ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
 //                       Contstant.SARTHI_SERVICE, SarathiApiConstants.getSlotDet,
 //                       SarathiApiConstants.response_code, SarathiApiConstants.response_msg)

                } catch (e: Exception) {
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getSlotDet,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getSlotDet,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

}