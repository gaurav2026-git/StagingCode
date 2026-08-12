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
import com.nic.mparivahan.dlservices.data.model.DlRenewalSaveDto
import com.nic.mparivahan.dlservices.data.model.DlRenewalSerList
import com.nic.mparivahan.dlservices.data.model.DlRequestForSaveRequest
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlRenewalServices
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Base64

class DlRenewalDetailsSaveRepository(

        var mApp: Application,
        var dlNumber: String,
        var dob: String,
        var rtoCode: String,
        var selectedDLSerList: Map<String?, String?>?,
        var applcatgDLserReq: String,
        var mobileNumber: String,
        var eKYCId: String, var eKYCOpted: String,
        var eKYCGender: String, var eKYCPhoto: String
) {

    val dlResponseData = MutableLiveData<DlRenewalSaveDto>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(mApp)) {
            val currentTime = System.currentTimeMillis().toString()

            val service = ApiInstance.getInstance(mApp).create(DlRenewalServices::class.java)

            try {
                val res = service.saveDlRenewalDetails(getRequestParam(), currentTime)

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
                    Log.d("renewal_response", decryptedString)
                    val typeCasted = Gson().fromJson(
                            decryptedString,
                            DlRenewalSaveDto::class.java
                    )
                    dlResponseData.postValue(typeCasted)

//                    ApiMonitorLog.SaveAPIMonitoringLogs(
//                        mApp,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
//                        SarathiApiConstants.response_code, SarathiApiConstants.response_msg
//                    )

                } catch (e: Exception) {
                    e.printStackTrace()
                    Log.d("DecRes-", e.localizedMessage)
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                            mApp,
                            Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                            Contstant.SessionTimeOut,
                            Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                e.message?.let { Log.e(LOG_TAG + "a", it) }
                ApiMonitorLog.SaveAPIMonitoringLogs(
                        mApp,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    fun getRequestParam(): DlRequestForSaveRequest {

        val selectService = DlRenewalSerList()
        selectService.jsonMember514 = "Renewal of DL"

        var requestData = DlRequestForSaveRequest()
        requestData.rtoCodeDLTr = rtoCode
        requestData.dlno = dlNumber
        requestData.dob = dob
        requestData.applcatgDLserReq = applcatgDLserReq
        requestData.mobileNumber = mobileNumber
        requestData.mDlRenewalSerList = selectService

        requestData.agentId = "DelhTrans"
        requestData.agentPwd = "d9fe1613399b0883e4ecf3f710e18317"
        requestData.agentServiceName = "sarathiservice"
        requestData.agentIpAddress = "0.0.0.0"

        if (eKYCOpted != "N") {
            requestData.eKYCId = eKYCId
            requestData.eKYCGender = eKYCGender
            requestData.eKYCOpted = eKYCOpted
            requestData.eKYCapplicantPhoto = eKYCPhoto
        } else {
            requestData.eKYCId = "NA"
            requestData.eKYCGender = "NA"
            requestData.eKYCOpted = "N"
            requestData.eKYCapplicantPhoto = "NA"
        }


//        if (Contstant.Nexgendebug) {
//            requestData.agentId = "DelhTrans"
//            requestData.agentPwd = "d9fe1613399b0883e4ecf3f710e18317"
//            requestData.agentServiceName = "sarathiservice"
//            requestData.agentIpAddress = "0.0.0.0"
//
//            if (eKYCOpted != "N") {
//                requestData.eKYCId = eKYCId
//                requestData.eKYCGender = eKYCGender
//                requestData.eKYCOpted = eKYCOpted
//                requestData.eKYCapplicantPhoto = eKYCPhoto
//            } else {
//                requestData.eKYCId = "NA"
//                requestData.eKYCGender = "NA"
//                requestData.eKYCOpted = "N"
//                requestData.eKYCapplicantPhoto = "NA"
//            }
//        }

        Log.e(LOG_TAG + "par", requestData.toString())
        return requestData

    }
}
