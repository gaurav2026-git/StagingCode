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
import com.nic.mparivahan.dlservices.data.model.temp.UploadDocListResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlRenewalServicesStatus
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.ui.dms.GetDocRequest
import com.nic.mparivahan.dlservices.ui.dms.GetDocRequestStaging
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.ArrayList
import java.util.Base64

// Staging Production Changes
//class DlRenewDocsRepositoryStaging(
//    private var mApp: Application,
//    private var applicationNumber: String,
//    private var stateCd: String,
//    private var serviceCode: String,
//    private var apdApplicant: String
//
//) {
//    lateinit var currentTime: String
//    val responseData = MutableLiveData<UploadDocListResponse>()
//
//    init {
//        CoroutineScope(Dispatchers.IO).launch {
//            getDocStatusService()
//        }
//    }
//
//    @WorkerThread
//    suspend fun getDocStatusService() {
//        currentTime = System.currentTimeMillis().toString()
//        if (networkAvailable(mApp)) {
//            val service = ApiInstance.getInstance(mApp).create(DlRenewalServicesStatus::class.java)
//            try {
//                val res = service.getDlUploadDoc(
//                    GetDocRequestStaging(
//                        serviceCode,
//                        applicationNumber,
//                        stateCd,
//                        "A",
//                        "mobSARATHI",
//                        "657d1c758e2e95af0014e16f5109f933"
//                    ), currentTime
//                )
//                //  Log.e("Result1--> get", res.toString())
//                try {
//                    var decryptedString: String = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
//                        SecurityNexGen.decryptWithAES(
//                            currentTime,
//                            String(Base64.getDecoder().decode(res.data))
//                        ).toString()
//                    } else {
//                        SecurityNexGen.decryptWithAES(
//                            currentTime,
//                            String(
//                                android.util.Base64.decode(
//                                    res.data,
//                                    android.util.Base64.DEFAULT
//                                )
//                            )
//                        ).toString()
//                    }
//                    Log.d("upload_doc/documents", decryptedString)
//                    val typeCasted = Gson().fromJson(decryptedString, UploadDocListResponse::class.java)
//                    responseData.postValue(typeCasted)
//
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.documents,
//                        Contstant.SessionTimeOut,
//                        Contstant.SessionTimeOutMessage
//                    )
//                }
//            } catch (e: Exception) {
//                ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
//                    Contstant.SARTHI_SERVICE, SarathiApiConstants.documents,
//                    Contstant.SessionTimeOut,
//                    Contstant.SessionTimeOutMessage
//                )
//            }
//        }
//    }
//}

// Document Upload Changes
class DlRenewDocsRepository(
    private var mApp: Application,
    private var applicationNumber: String,
    private var stateCd: String,
    private var serviceCode: String,
    private var apdApplicant: String
) {
    lateinit var currentTime: String
    val responseData = MutableLiveData<UploadDocListResponse>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            getDocStatusService()
        }
    }

    @WorkerThread
    suspend fun getDocStatusService() {
        currentTime = System.currentTimeMillis().toString()
        if (networkAvailable(mApp)) {
            val service = ApiInstance.getInstance(mApp).create(DlRenewalServicesStatus::class.java)
            try {
                val res = service.getDlUploadDoc(
                    getParams(
                        serviceCode,
                        applicationNumber,
                        stateCd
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

                    val typeCasted =
                        Gson().fromJson(decryptedString, UploadDocListResponse::class.java)
                    responseData.postValue(typeCasted)
                    Log.d("upload_doc/documents", decryptedString)
                } catch (e: Exception) {
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.documents,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    mApp,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.documents,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    private fun getParams(
        serviceCode: String,
        applNo: String,
        stateCd: String
    ): GetDocRequest {
        val list = ArrayList<Int>()
        list.add(Integer.valueOf(serviceCode))

        val req = GetDocRequest(list, applNo, stateCd, "A", "mobSARATHI","657d1c758e2e95af0014e16f5109f933")
        Log.d("upload_doc_document", req.toString())
        return req
    }
}
