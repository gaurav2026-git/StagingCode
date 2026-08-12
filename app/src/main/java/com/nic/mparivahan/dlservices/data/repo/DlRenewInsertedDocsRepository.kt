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
import com.nic.mparivahan.dlservices.data.model.DlRenewalInsertDocUpload
import com.nic.mparivahan.dlservices.data.model.temp.InsertedUploadDocResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlRenewalServicesStatus
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*

class DlRenewInsertedDocsRepository(
    private var mApp: Application,
    private var applicationNumber: String,
    private var stateCd: String
) {

    val responseData = MutableLiveData<InsertedUploadDocResponse>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            getDocStatusService()
        }
    }

    @WorkerThread
    suspend fun getDocStatusService() {
        if (networkAvailable(mApp)) {
            val currentTime = System.currentTimeMillis().toString()

            val service = ApiInstance.getInstance(mApp).create(DlRenewalServicesStatus::class.java)
            try {
                // Document Upload Changes
                val res = service.getDlInsertedUploadDoc(
                    DlRenewalInsertDocUpload(
                        applicationNumber,
                        stateCd,
                        "mobSARATHI","657d1c758e2e95af0014e16f5109f933"
                    ), currentTime
                )
                /*
                                val res = service.getDlInsertedUploadDoc(
                                    DlRenewalInsertDocUpload(
                                        applicationNumber,
                                        stateCd
                                    ), currentTime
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

                    val typeCasted =
                        Gson().fromJson(decryptedString, InsertedUploadDocResponse::class.java)
                    responseData.postValue(typeCasted)
                    Log.d("upload_doc/getInsertedDocs", decryptedString)
//                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getInsertedDocs,
//                        SarathiApiConstants.response_code, SarathiApiConstants.response_msg)

                } catch (e: Exception) {
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getInsertedDocs,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getInsertedDocs,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

}