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

class RenewalCOAGenRepo(
        val app: Application,
        var dlno: String,
        var dob: String,
        var rtoCodeDLTr: String,
        var dlHolderAltMobMum: String,
        var willtoDonateOrgans: String,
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
        var applcatgDLserReq: String,
        var eKYCId: String,
        var eKYCGender: String,
        var eKYCOpted: String,
        var eKYCapplicantPhoto: String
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

//                val requestBody: RequestBody = RequestBody.create(
//                        "application/json".toMediaTypeOrNull(), getParam()
//                )
                val res = service.getAckDetForGivenDLNumberRenewal(getParam(), currentTime)
                Log.d("_update", res.toString())
                try {
                    var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(currentTime, String(Base64.getDecoder().decode(res.data))).toString()
                            } else {
                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res.data, android.util.Base64.DEFAULT))).toString()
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

    fun getParam(): RenewalCOAGenReq {
        val selectService = RenewalCOAGeReqList()

        selectService.jsonMember514 = "RENEWAL OF DL"


        var requestData = RenewalCOAGenReq()

        requestData.dlno = dlno
        requestData.dob = dob
        requestData.rtoCodeDLTr = rtoCodeDLTr
        requestData.dlHolderAltMobMum = dlHolderAltMobMum
        requestData.willtoDonateOrgans = willtoDonateOrgans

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

        requestData.agentId = agentId
        requestData.agentIpAddress = agentIpAddress
        requestData.agentPwd = agentPwd
        requestData.agentServiceName = agentServiceName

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

//        if(Contstant.Nexgendebug){
//            requestData.agentPwd = agentPwd
//            requestData.agentIpAddress = agentIpAddress
//            requestData.agentId = agentId
//            requestData.agentIpAddress = agentIpAddress
//
//            if(eKYCOpted != "N"){
//                requestData.eKYCId = eKYCId
//                requestData.eKYCGender = eKYCGender
//                requestData.eKYCOpted = eKYCOpted
//                requestData.eKYCapplicantPhoto = eKYCapplicantPhoto
//            }else{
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