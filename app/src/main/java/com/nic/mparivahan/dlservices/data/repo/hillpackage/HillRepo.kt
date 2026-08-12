package com.nic.mparivahan.dlservices.data.repo.hillpackage

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlExtraService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Base64

class HillRepo(
        val app: Application,
        var dlno: String?,
        var dob: String?,
        var rtoCodeDLTr: String?,
        var applcatgDLserReq: String?,
        var dlHolderAltMobMum: String?,
        var willtoDonateOrgans: String?,
        var mobileNumber: String?,
        var declaringcheck: String?,
        var hillcertificate: String?,
        var hillissueDate: String?,
        var hillvalidFrom: String?,
        var hillvalidTo: String?,
        var hilldrivingschool: String?,
        var hillissby: String?,
        var agentId: String?,
        var agentIpAddress: String?,
        var agentPwd: String?,
        var agentServiceName: String?,
        var eKYCId: String,
        var eKYCOpted: String,
        var eKYCGender: String,
        var eKYCPhoto: String
) {

    lateinit var decryptedString: String
    val dlResponseData = MutableLiveData<HillResponse>()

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
                val res = service.hillRequest(getParam(), currentTime)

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
                    Log.d("hillResponse", decryptedString)
                    val typeCasted = Gson().fromJson(
                            decryptedString,
                            HillResponse::class.java
                    )
                    dlResponseData.postValue(typeCasted)

//                    ApiMonitorLog.SaveAPIMonitoringLogs(app,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
//                        SarathiApiConstants.response_code, SarathiApiConstants.response_msg)

                } catch (e: Exception) {
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(app,
                            Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                            Contstant.SessionTimeOut,
                            Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                e.message?.let { Log.e(LOG_TAG + "a", it) }
                ApiMonitorLog.SaveAPIMonitoringLogs(app,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    fun getParam(): HillRequest {

        val selectService = HillSelectedList()
        selectService.jsonMember513 = "ENDORSEMENT TO DRIVE IN HILL REGION"

        var requestData = HillRequest()
        requestData.dlno = dlno
        requestData.dob = dob
        requestData.rtoCodeDLTr = rtoCodeDLTr
        requestData.applcatgDLserReq = applcatgDLserReq
        requestData.dlHolderAltMobMum = dlHolderAltMobMum
        requestData.willtoDonateOrgans = willtoDonateOrgans
        requestData.mobileNumber = mobileNumber
        requestData.declaringcheck = declaringcheck
        requestData.hillcertificate = hillcertificate
        requestData.hillissueDate = hillissueDate
        requestData.hillvalidFrom = hillvalidFrom
        requestData.hillvalidTo = hillvalidTo
        requestData.hilldrivingschool = hilldrivingschool
        requestData.hillissby = hillissby
        requestData.agentId = agentId
        requestData.agentIpAddress = agentIpAddress
        requestData.agentPwd = agentPwd
        requestData.agentServiceName = agentServiceName

        requestData.selectedDLSerList = selectService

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

        Log.e(LOG_TAG + "par", requestData.toString())
        return requestData

    }

}