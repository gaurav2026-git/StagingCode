package com.nic.mparivahan.dlservices.data.RenewalServicesFiles

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetForGivenDLNumberResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlExtraService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Base64

class DuplicateDlGenRepo(
        val app: Application,
        var dlNo: String,
        var dob: String,
        var lastEndorseRTOCode: String,
        var dlHolderAltMobMum: String,
        var willingToRelocate: String,
        var dupDlReasonCode: String,
        var dupDlReasonName: String,
        var perHouseNo: String,
        var perStreet: String,
        var perLocation: String,
        var permVillageOrTown: String,
        var perDistrict: String,
        var perSubDistrict: String,
        var perState: String,
        var perPinCode: String,
        var presHouseNo: String,
        var presStreet: String,
        var presLocation: String,
        var presVillageOrTown: String,
        var presSubDistrict: String,
        var presDistrict: String,
        var presState: String,
        var presPincode: String,
        var mobileNumber: String,
        var agentServiceName: String,
        var agentIpAddress: String,
        var agentPwd: String,
        var agentId: String,
        var eKYCId: String,
        var eKYCOpted: String,
        var eKYCGender: String,
        var eKYCapplicantPhoto: String,
        var applcatgDLserReq: String
) {

    val dlResponseData = MutableLiveData<GetAckDetForGivenDLNumberResponse>()

    init {
        CoroutineScope(Dispatchers.Main).launch {
            callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (NetworkStatus.networkAvailable(app)) {
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(app).create(DlExtraService::class.java)
            try {

                val res = service.getAckDetForGivenDLNumberRenewal(getParam(), currentTime)
                Log.d("_update", res.toString())
                try {
                    var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(currentTime, String(Base64.getDecoder().decode(res.data))).toString()
                            } else {
                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res.data, android.util.Base64.DEFAULT))).toString()
                            }
                    Log.d("Duplicate_dl_resp", decryptedString)
                    val typeCasted = Gson().fromJson(decryptedString, GetAckDetForGivenDLNumberResponse::class.java)
                    dlResponseData.postValue(typeCasted)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } catch (e: Exception) {
            }
        }
    }

    fun getParam(): DuplicateDlGenReq {
        val selectService = DuplicateDlGenRepoList()

        selectService.jsonMember513 = "ISSUE OF DUPLICATE DL"


        var requestData = DuplicateDlGenReq()

        requestData.dlno = dlNo
        requestData.dob = dob
        requestData.rtoCodeDLTr = lastEndorseRTOCode
        requestData.dlHolderAltMobMum = dlHolderAltMobMum
        requestData.willtoDonateOrgans = willingToRelocate
        requestData.applcatgDLserReq = MultiServiceConstants.G

        requestData.dupDlReasonName = dupDlReasonName
        requestData.dupDlReasonCode = dupDlReasonCode

        requestData.perHouseNo = perHouseNo
        requestData.perStreet = perStreet
        requestData.perLocation = perLocation
        requestData.permVillageOrTown = permVillageOrTown
        requestData.perDistrict = perDistrict
        requestData.perSubDistrict = perSubDistrict
        requestData.perState = perState
        requestData.perPinCode = perPinCode
        requestData.presHouseNo = presHouseNo
        requestData.presStreet = presStreet
        requestData.presLocation = presLocation
        requestData.presVillageOrTown = presVillageOrTown
        requestData.presSubDistrict = presSubDistrict
        requestData.presDistrict = presDistrict
        requestData.presState = presState
        requestData.presPincode = presPincode
        requestData.mobileNumber = mobileNumber

        requestData.agentPwd = agentPwd
        requestData.agentIpAddress = agentIpAddress
        requestData.agentId = agentId
        requestData.agentServiceName = agentServiceName

        requestData.selectedDLSerList = selectService

        if (eKYCOpted != "N") {
            requestData.eKYCId = eKYCId
            requestData.eKYCGender = eKYCGender
            requestData.eKYCOpted = eKYCOpted
            requestData.eKYCapplicantPhoto = eKYCapplicantPhoto
        } else {
            requestData.eKYCId = "NA"
            requestData.eKYCGender = "NA"
            requestData.eKYCOpted = "N"
            requestData.eKYCapplicantPhoto = "NA"
        }

//        if (Contstant.Nexgendebug) {
//            requestData.agentPwd = agentPwd
//            requestData.agentIpAddress = agentIpAddress
//            requestData.agentId = agentId
//            requestData.agentIpAddress = agentIpAddress
//
//            if (eKYCOpted != "N") {
//                requestData.eKYCId = eKYCId
//                requestData.eKYCGender = eKYCGender
//                requestData.eKYCOpted = eKYCOpted
//                requestData.eKYCapplicantPhoto = eKYCapplicantPhoto
//            } else {
//                requestData.eKYCId = "NA"
//                requestData.eKYCGender = "NA"
//                requestData.eKYCOpted = "N"
//                requestData.eKYCapplicantPhoto = "NA"
//            }
//        }


        Log.d("request : ", requestData.toString())

        return requestData
    }

}