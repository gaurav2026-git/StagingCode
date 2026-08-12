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
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlRenewalServices
import com.nic.mparivahan.dlservices.ui.coa.NewService.COASerList
import com.nic.mparivahan.dlservices.ui.coa.NewService.COAUtils
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*

class DlCOASaveRepository(
    var mApp: Application, var dlno: String,
    var dob: String,
    var rtoCodeDLTr: String,
    var applcatgDLserReq: String,
    var changeOfAddReq: String,
    var perHouseNo: String,
    var perStreet: String,
    var perLocation: String,
    var permVillageOrTown: String,
    var perSubDistrict: String,
    var perDistrict: String,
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
    var agentId: String,
    var agentIpAddress: String,
    var agentPwd: String,
    var agentServiceName: String,
    var mobileNumber: String,
    var eKYCId: String,
    var eKYCOpted: String,
    var eKYCGender: String,
    var eKYCPhoto: String

) {

    val dlResponseData = MutableLiveData<DlRenewalSaveDto>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            webServiceCall()
        }
    }


    @WorkerThread
    suspend fun webServiceCall() {

        val currentTime = System.currentTimeMillis().toString()
        val service = ApiInstance.getInstance(mApp).create(DlRenewalServices::class.java)

        try {
            val res = service.saveCOA(requestParam(), currentTime)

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
                Log.d("coa_resp", decryptedString)
                val mDlRenewalSaveDto = Gson().fromJson(
                    decryptedString,
                    DlRenewalSaveDto::class.java
                )
                dlResponseData.postValue(mDlRenewalSaveDto)

//                ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
//                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
//                    SarathiApiConstants.response_code, SarathiApiConstants.response_msg)

            } catch (e: Exception) {
                e.printStackTrace()
                Log.d("coa_resp_error", e.localizedMessage)

                ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        } catch (e: Exception) {
            e.message?.let { Log.e(LOG_TAG + "a", it) }

            ApiMonitorLog.SaveAPIMonitoringLogs(mApp,
                Contstant.SARTHI_SERVICE, SarathiApiConstants.getAckDetForGivenDLNumber,
                Contstant.SessionTimeOut,
                Contstant.SessionTimeOutMessage
            )
        }

/*
        val service = apiService.saveCOA(data.toString(), currentTime)

        service.enqueue(object : Callback<SecurityModle?> {
            override fun onResponse(call: Call<SecurityModle?>, response: Response<SecurityModle?>) {
                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        val respData = response.body()
                        respData?.let {
                            Log.e("_a3_body", it)
                            val resultObj = JSONObject(it).getJSONObject("result")
                            val respo = getPayload(DlSubmitResult::class.java, resultObj.toString())
                            dlResponseData.postValue(respo)
                        }

                    } else {
                        Log.e("onEmptyResponse", "Returned empty response")
                    }
                }
            }

            override fun onFailure(call: Call<SecurityModle?>, t: Throwable) {
                Log.e("_a3_error", t.localizedMessage)
            }
        })
*/
    }

    fun requestParam(): COAUtils {

        val selectService = COASerList()

        selectService.jsonMember515 = "Change of Address in DL"

        var requestData = COAUtils()

        requestData.dlno = dlno
        requestData.dob = dob
        requestData.rtoCodeDLTr = rtoCodeDLTr
        requestData.applcatgDLserReq = applcatgDLserReq
        requestData.changeOfAddReq = changeOfAddReq

        requestData.perHouseNo = perHouseNo
        requestData.perStreet = perStreet
        requestData.perLocation = perLocation
        requestData.permVillageOrTown = permVillageOrTown
        requestData.perSubDistrict = perSubDistrict
        requestData.perDistrict = perDistrict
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

        requestData.agentId = agentId
        requestData.agentIpAddress = agentIpAddress
        requestData.agentPwd = agentPwd
        requestData.agentServiceName = agentServiceName
        requestData.mobileNumber = mobileNumber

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


        Log.d("Coa Request", requestData.toString())
        return requestData

    }

}