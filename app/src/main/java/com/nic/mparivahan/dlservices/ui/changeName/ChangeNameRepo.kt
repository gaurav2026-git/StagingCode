package com.nic.mparivahan.dlservices.ui.changeName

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
import com.nic.mparivahan.dlservices.data.network.DlExtraService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Base64

class ChangeNameRepo(
        val app: Application,
        var applcatgDLserReq: String?, var dlHolderAltMobMum: String?,
        var dlno: String?, var dob: String?, var rtoCodeDLTr: String?,
        var willtoDonateOrgans: String?, var relationType: String?, var conDlReasonCode: Int,
        var conDlReasonName: String?, var dlHolderNaturalName: String?, var conEffdate: String,
        var applFirstName: String?, var applLastName: String?, var relFirstName: String,
        var relLastName: String, var mobileNumber: String,
        var agentId: String, var agentPwd: String, var agentIpAddress: String,
        var agentServiceName: String, var eKYCId: String, var eKYCOpted: String,
        var eKYCGender: String, var eKYCPhoto: String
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
        if (NetworkStatus.networkAvailable(app)) {

            val currentTime = System.currentTimeMillis().toString()

            val service = ApiInstance.getInstance(app).create(DlExtraService::class.java)
            try {
                val res = service.nameRequest(getParam(), currentTime)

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
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                            app,
                            Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                            Contstant.SessionTimeOut,
                            Contstant.SessionTimeOutMessage
                    )
                }
            } catch (e: Exception) {
                Log.d("changeNameRespErr", e.localizedMessage)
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

    fun getParam(): ChangeOfNameRequest {

        val selectService = ChangeNameDLSerList()
        selectService.jsonMember526 = "Change Of Name in DL"

        var requestData = ChangeOfNameRequest()
        requestData.applcatgDLserReq = applcatgDLserReq
        requestData.dlHolderAltMobMum = dlHolderAltMobMum
        requestData.dlno = dlno
        requestData.dob = dob
        requestData.rtoCodeDLTr = rtoCodeDLTr
        requestData.willtoDonateOrgans = willtoDonateOrgans
        requestData.relationType = relationType
        requestData.conDlReasonCode = conDlReasonCode
        requestData.conDlReasonName = conDlReasonName
        requestData.dlHolderNaturalName = dlHolderNaturalName
        requestData.conEffdate = conEffdate
        requestData.applFirstName = applFirstName
        requestData.applLastName = applLastName
        requestData.relFirstName = relFirstName
        requestData.relLastName = relLastName
        requestData.mobileNumber = mobileNumber
        requestData.agentId = "mobSARATHI"
        requestData.agentIpAddress = "657d1c758e2e95af0014e16f5109f933"
        requestData.agentPwd = "10.248.210.8"
        requestData.agentServiceName = "sarathiservice"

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

        requestData.selectedDLSerList = selectService

        Log.d("_adhr", requestData.toString())
        return requestData

    }

}