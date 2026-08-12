package com.nic.mparivahan.dlservices.ui.dlextract.NonSarathi

import android.app.Application
import android.util.Log
import androidx.annotation.Keep
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetEx
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlExtraService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Base64

class GetAckNumberGen(
        val app: Application,
        var dlno: String?,
        var dob: String?,
        var rtoCodeDLTr: String?,
        var dupDlReasonCode: String?,
        var dupDlReasonName: String?,
        var willtoDonateOrgans: String?,
        var dlHolderAltMobMum: String?,
        var presHouseNo: String,
        var presStreet: String,
        var presLocation: String,
        var presVillageOrTown: String,
        var presSubDistrict: String,
        var presDistrict: String,
        var presState: String,
        var presPincode: String,
        var perHouseNo: String,
        var perStreet: String,
        var perLocation: String,
        var permVillageOrTown: String,
        var perSubDistrict: String,
        var perDistrict: String,
        var perState: String,
        var perPinCode: String,
        var mobileNumber: String,

        var eKYCId: String,
        var eKYCOpted: String,
        var eKYCGender: String,
        var eKYCPhoto: String

) {

    val dlResponseData = MutableLiveData<GetAckDetEx>()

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
                val res = service.getAckDlExtractGen(getParam(), currentTime)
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
                    Log.d("DlExtractResp", decryptedString)
                    val typeCasted = Gson().fromJson(decryptedString, GetAckDetEx::class.java)
                    dlResponseData.postValue(typeCasted)

                    //                  ApiMonitorLog.SaveAPIMonitoringLogs(app,
                    //                      Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                    //                      SarathiApiConstants.response_code, SarathiApiConstants.response_msg)

                } catch (e: Exception) {
                    e.printStackTrace()
                    Log.d("DlExtractErr", e.localizedMessage)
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

    fun getParam(): DlExRequestGen {
        val selectService = SelectedDLList()

        selectService.jsonMember523 = "DL Extract"

        var requestData = DlExRequestGen()
        requestData.dlno = dlno
        requestData.dob = dob
        requestData.rtoCodeDLTr = rtoCodeDLTr
        requestData.willtoDonateOrgans = willtoDonateOrgans
        requestData.selectedDLSerList = selectService
        requestData.dupDlReasonCode = dupDlReasonCode?.toInt()
        requestData.dupDlReasonName = dupDlReasonName

        requestData.dlHolderAltMobMum = dlHolderAltMobMum
        requestData.presHouseNo = presHouseNo
        requestData.presStreet = presStreet
        requestData.presLocation = presLocation
        requestData.presVillageOrTown = presVillageOrTown
        requestData.presSubDistrict = presSubDistrict
        requestData.presDistrict = presDistrict
        requestData.presState = presState
        requestData.presPincode = presPincode
        requestData.perHouseNo = perHouseNo
        requestData.perStreet = perStreet
        requestData.perLocation = perLocation
        requestData.permVillageOrTown = permVillageOrTown
        requestData.perSubDistrict = perSubDistrict
        requestData.perDistrict = perDistrict
        requestData.perState = perState
        requestData.perPinCode = perPinCode
        requestData.mobileNumber = mobileNumber

        requestData.agentId = "sakalaHR"
        requestData.agentPwd = "975867c068a4e3e043058b5aaeebbeb5"
        requestData.agentIpAddress = "10.248.213.244"
        requestData.agentServiceName = "SarathiMobileService"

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

        Log.d("extract_req", requestData.toString())
        return requestData
    }
}