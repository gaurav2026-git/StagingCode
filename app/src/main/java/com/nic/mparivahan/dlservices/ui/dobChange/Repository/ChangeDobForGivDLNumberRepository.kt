package com.nic.mparivahan.dlservices.ui.dobChange.Repository

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetForGivenDLNumberResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.ui.dobChange.Service.DobChangesService
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Base64


class ChangeDobForGivDLNumberRepository(
        val app: Application,
        var dlno: String?,
        var dob: String?,
        var rtoCodeDLTr: String?,
        var willtoDonateOrgans: String?,
        var dlHolderAltMobMum: String?,
        var mobileNumber: String?,
        var applcatgDLserReq: String?,
        var applDateOfBirth: String?,
        var codobDlReasonName: String?,
        var codobDlReasonCode: String?,

        var eKYCId: String?,
        var eKYCOpted: String?,
        var eKYCGender: String?,
        var eKYCPhoto: String?,

        var agentId: String = "sakalaHR",
        var agentPwd: String = "975867c068a4e3e043058b5aaeebbeb5",
        var agentIpAddress: String = "10.248.213.244",
        var agentServiceName: String = "SarathiMobileService"
) {

    lateinit var decryptedString: String
    val dlResponseData = MutableLiveData<GetAckDetForGivenDLNumberResponse>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(app)) {

            val currentTime = System.currentTimeMillis().toString()

            val service = ApiInstance.getInstance(app).create(DobChangesService::class.java)
            try {
                val res = service.changeDobForGivenDLNumber(getParam(), currentTime)

                try {
                    decryptedString =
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
                    Log.d("DuplicateDlResp", decryptedString)
                    val typeCasted = Gson().fromJson(
                            decryptedString,
                            GetAckDetForGivenDLNumberResponse::class.java
                    )
                    dlResponseData.postValue(typeCasted)

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                            app,
                            Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                            SarathiApiConstants.response_code, SarathiApiConstants.response_msg
                    )

                } catch (e: Exception) {
                    e.printStackTrace()
                    Log.d("DuplicateDlRespErr", decryptedString)

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                            app,
                            Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                            Contstant.SessionTimeOut,
                            Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                Log.d("DuplicateDlRespErr", e.localizedMessage)
                e.message?.let { Log.e(LOG_TAG + "a", it) }

                ApiMonitorLog.SaveAPIMonitoringLogs(
                        app,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    fun getParam(): ChangeDobRequest {

        val selectService = ChangeOfDobSelectedServiceList()
        selectService.jsonMember513 = "CHANGE OF DATE OF BIRTH IN DL"

        val requestData = ChangeDobRequest()
        requestData.dlno = dlno
        requestData.dob = dob
        requestData.rtoCodeDLTr = rtoCodeDLTr
        requestData.willtoDonateOrgans = willtoDonateOrgans
        requestData.selectedDLSerList = selectService
        requestData.applcatgDLserReq = applcatgDLserReq
        requestData.applDateOfBirth = applDateOfBirth
        requestData.codobDlReasonName = codobDlReasonName
        requestData.codobDlReasonCode = codobDlReasonCode
//        requestData.dupDlReasonCode = dupDlReasonCode?.toInt()
//        requestData.dupDlReasonName = dupDlReasonName

        requestData.dlHolderAltMobMum = dlHolderAltMobMum
        requestData.mobileNumber = mobileNumber

        requestData.agentId = agentId
        requestData.agentPwd = agentPwd
        requestData.agentServiceName = agentServiceName
        requestData.agentIpAddress = agentIpAddress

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

//        if(Contstant.Nexgendebug){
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