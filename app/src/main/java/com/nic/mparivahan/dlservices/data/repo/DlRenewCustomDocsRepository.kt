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
import com.nic.mparivahan.dlservices.ui.dms.GetCustomRequest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*

//class DlRenewCustomDocsRepository(
//    var mApp: Application,
//    var applicationNumber: String,
//    var stateCd: String,
//    var serviceCode: String
//) {
//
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
//        if (networkAvailable(mApp)) {
//            val currentTime = System.currentTimeMillis().toString()
//
//            val service = ApiInstance.getInstance(mApp).create(DlRenewalServicesStatus::class.java)
//            try {
//                val res =
//                    service.getDlCustomUploadDoc(getParams(applicationNumber, stateCd), currentTime)
//                //    Log.d("mob_update", res.toString())
//                try {
//                    var decryptedString: String =
//                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
//                            SecurityNexGen.decryptWithAES(
//                                currentTime,
//                                String(Base64.getDecoder().decode(res.data))
//                            ).toString()
//                        } else {
//                            SecurityNexGen.decryptWithAES(
//                                currentTime,
//                                String(
//                                    android.util.Base64.decode(
//                                        res.data,
//                                        android.util.Base64.DEFAULT
//                                    )
//                                )
//                            ).toString()
//                        }
//
//                    val typeCasted =
//                        Gson().fromJson(decryptedString, UploadDocListResponse::class.java)
//                    responseData.postValue(typeCasted)
//
////                    ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
////                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getCustomDocList,
////                        SarathiApiConstants.response_code, SarathiApiConstants.response_msg)
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    ApiMonitorLog.SaveAPIMonitoringLogs(
//                        mApp,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getCustomDocList,
//                        Contstant.SessionTimeOut,
//                        Contstant.SessionTimeOutMessage
//                    )
//                }
//
//            } catch (e: Exception) {
//                ApiMonitorLog.SaveAPIMonitoringLogs(
//                    mApp,
//                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getCustomDocList,
//                    Contstant.SessionTimeOut,
//                    Contstant.SessionTimeOutMessage
//                )
//            }
//        }
//    }
//
//    private fun getParams(applicationNumber: String, stateCd: String): GetCustomRequest {
//        val list = ArrayList<Int>()
//        list.add(Integer.valueOf(serviceCode))
//
//        val req = GetCustomRequest(applicationNumber, stateCd, list)
//        Log.d("custom_doc_req", req.toString())
//        return req
//    }
//
//}

// Document Upload Changes

class DlRenewCustomDocsRepository(
    var mApp: Application,
    var applicationNumber: String,
    var stateCd: String,
    var serviceCode: String
) {

    val responseData = MutableLiveData<UploadDocListResponse>()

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
                val res =  service.getDlCustomUploadDoc(getParams(applicationNumber, stateCd), currentTime)
                //    Log.d("mob_update", res.toString())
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
                    Log.d("upload_doc/getCustomDocList", decryptedString)
                } catch (e: Exception) {
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getCustomDocList,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }

            } catch (e: Exception) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    mApp,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getCustomDocList,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    private fun getParams(applicationNumber: String, stateCd: String): GetCustomRequest {
        val list = ArrayList<Int>()
        list.add(Integer.valueOf(serviceCode))

        val req = GetCustomRequest(applicationNumber, stateCd, list, "mobSARATHI", "657d1c758e2e95af0014e16f5109f933")
        //val req = GetCustomRequest(applicationNumber, stateCd, list)
        Log.d("custom_doc_req", req.toString())
        return req
    }

}