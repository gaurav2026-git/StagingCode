package com.nic.mparivahan.NewDlScreen.NewApi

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
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.util.Base64

class SaveSlotRepo(
    private var mApp: Application,
    var applNo: String,
    var dob: String,
    var rtocd: String,
    var campcd: String,
    var campid: String,
    var trackcd: String,
    var slotDate: String,
    var bookslotstr: String,
    var subOfcCd: String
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

                var ip = getMobileIp()
                val request = SaveSlotRequest(
                    applNo,
                    dob,
                    "mobSARATHI",
                    "657d1c758e2e95af0014e16f5109f933",
                    "sarathiservice",
                    //"10.160.21.69",
                    rtocd,
                    campcd,
                    campid,
                    trackcd,
                    slotDate,
                    ip,
                    //"10.160.21.21",
                    bookslotstr,
                    subOfcCd
                )

                Log.d("API_REQUEST", "Request Params: $request")

                val res = service.insDlSlotDet(request, currentTime)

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

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.insSltDet,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    mApp,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.insSltDet,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    fun getMobileIp(): String? {
        try {
            val interfaces = java.net.NetworkInterface.getNetworkInterfaces()
            for (intf in interfaces) {
                if (intf.name.startsWith("rmnet") ||
                    intf.name.startsWith("ccmni") ||
                    intf.name.startsWith("wwan")) {

                    for (addr in intf.inetAddresses) {
                        if (!addr.isLoopbackAddress && addr is java.net.Inet4Address) {
                            return addr.hostAddress
                        }
                    }
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }


}