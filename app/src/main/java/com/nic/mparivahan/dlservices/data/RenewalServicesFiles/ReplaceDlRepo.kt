package com.nic.mparivahan.dlservices.data.RenewalServicesFiles

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetForGivenDLNumberResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlExtraService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Base64

class ReplaceDlRepo(
        val app: Application,
        val dlNo: String,
        val dob: String,
        val lastEndorseRTOCode: String,
        val alterMob: String,
        val willingToRelocate: String,
        val dupDlReasonCode: String,
        val changeOfAddReq: String,
        val perHouseNo: String,
        val perStreet: String,
        val perLocation: String,
        val permVillageOrTown: String,
        val perDistrict: String,
        val perSubDistrict: String,
        val perState: String,
        val perPinCode: String,
        val presHouseNo: String,
        val presStreet: String,
        val presLocation: String,
        val presVillageOrTown: String,
        val presSubDistrict: String,
        val presDistrict: String,
        val presState: String,
        val presPincode: String,
        val mobileNumber: String,
        val applcatgDLserReq: String,
        val agentServiceName: String,
        val agentIpAddress: String,
        val agentPwd: String,
        val agentId: String,
        val eKYCId: String,
        val eKYCOpted: String,
        val eKYCGender: String,
        val eKYCapplicantPhoto: String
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
                                SecurityNexGen.decryptWithAES(currentTime,
                                        String(android.util.Base64.decode(res.data, android.util.Base64.DEFAULT))).toString()
                            }
                    Log.d("renewal_response", decryptedString)
                    val typeCasted = Gson().fromJson(decryptedString, GetAckDetForGivenDLNumberResponse::class.java)
                    dlResponseData.postValue(typeCasted)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } catch (e: Exception) {
                var number = "{\n" +
                        "  \"result\": {\n" +
                        "    \"status_code\": \"05\",\n" +
                        "    \"status_desc\": \"success\",\n" +
                        "    \"ReqStatus\": \"\",\n" +
                        "    \"Result\": [\n" +
                        "    ]\n" +
                        "  }\n" +
                        "}"
                val typeCasted = Gson().fromJson(number, GetAckDetForGivenDLNumberResponse::class.java)
                dlResponseData.postValue(typeCasted)
            }
        }
    }

    fun getParam(): ReplaceDlGenReq {
        val selectService = ReplaceDlGenReqList()

        selectService.jsonMember516 = "REPLACEMENT OF DL"


        var requestData = ReplaceDlGenReq()

        requestData.dlno = dlNo
        requestData.dob = dob
        requestData.rtoCodeDLTr = lastEndorseRTOCode
        requestData.dlHolderAltMobMum = alterMob
        requestData.willtoDonateOrgans = willingToRelocate
        requestData.dupDlReasonCode = dupDlReasonCode
        requestData.changeOfAddReq = changeOfAddReq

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
        requestData.agentServiceName = agentServiceName
        requestData.applcatgDLserReq = applcatgDLserReq
        requestData.selectedDLSerList = selectService

        requestData.agentPwd = agentPwd
        requestData.agentIpAddress = agentIpAddress
        requestData.agentId = agentId
        requestData.agentIpAddress = agentIpAddress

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



        Log.d("request : ", requestData.toString())

        return requestData
    }

}