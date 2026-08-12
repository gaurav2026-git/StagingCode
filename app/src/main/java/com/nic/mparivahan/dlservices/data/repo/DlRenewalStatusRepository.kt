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
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.lib.AES
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusResponse
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusService
import com.nic.mparivahan.dlservices.utilities.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*

class DlRenewalStatusRepository(val app: Application, val request: DlStatusRequest) {

    val dlResponseData = MutableLiveData<DlApplStatusDto>()
    val randomNo = getRandomIntegerBetweenRange(9999.0, 99999.0)

    init {
        CoroutineScope(Dispatchers.IO).launch {
            callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(app)) {
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(app).create(DlApplStatusService::class.java)
            try {
                val res = service.getDlStatus(request, currentTime)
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

                    val typeCasted = Gson().fromJson(decryptedString, DlApplStatusDto::class.java)
                    dlResponseData.postValue(typeCasted)

//                    ApiMonitorLog.SaveAPIMonitoringLogs(app,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.applStatus,
//                        SarathiApiConstants.response_code, SarathiApiConstants.response_msg)

                } catch (e: Exception) {
                    e.printStackTrace()
                    ApiMonitorLog.SaveAPIMonitoringLogs(app,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.applStatus,
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOutMessage
                    )
                }

            } catch (cause: Throwable) {
                val response = DlApplStatusDto("" + 500, "Server Exception")
                dlResponseData.postValue(response)
                ApiMonitorLog.SaveAPIMonitoringLogs(app,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.applStatus,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        }
    }

    private fun extraction(serviceData: DlStatusResponse): String? {
        val randomServerKey = decriptedBody(serviceData.param.toString(), makeApiDataEnc())
        val responseData = serviceData.responseBody?.let { AES.decrypt(it, randomServerKey) }
        return responseData
    }

    fun makeApiDataEnc(): String {
        val randomKey = generateRandomKey(randomNo)
        return randomKey
    }

    fun getRequestParam(): DlStatusFinalReqeust {
        val encBody = encriptedBody(request.toString(), makeApiDataEnc())
        val encRandomNo = encriptedRandomNum(randomNo)
        val request = DlStatusFinalReqeust(encBody ?: "", encRandomNo ?: "")
        return request
    }

    /* private fun getData() {
         var data = "{\"dlApplStatusDto\":{\"status_code\":\"00\",\"status_desc\":\"Success\",\"ApplStatus_Details\":[{\"rtoName\":\"PUBLIC VEHICLES DEPARTMENT\",\"reqObjlst\":[[\"1\",\"CHANGE OF ADDRESS IN DL\",\"-\",\"WB01 20010118499  \"]],\"rtoCd\":\"WB01 \",\"gender\":\"Male\",\"dob\":\"10/07/1976\",\"applName\":\"OPI  KAMAT\",\"applno\":\"1628721\",\"swdName\":\"K  KAMAT\",\"applFlowStatusList\":[{\"trName\":\"CHANGE OF ADDRESS IN DL\",\"trCd\":515,\"acDesc\":\"APPLICATION SUBMISSION\",\"acCd\":203,\"status\":\"Completed\",\"flowSlno\":2},{\"trName\":\"CHANGE OF ADDRESS IN DL\",\"trCd\":515,\"acDesc\":\"UPLOAD DOCUMENTS\",\"acCd\":123,\"status\":\"Completed\",\"flowSlno\":3},{\"trName\":\"CHANGE OF ADDRESS IN DL\",\"trCd\":515,\"acDesc\":\"FEE PAYMENT\",\"acCd\":134,\"status\":\"Completed\",\"flowSlno\":1}],\"applpendStatus\":\"Application Pending at Applicant Side\",\"isApsubStgsInorder\":\"Y\"}]},\"responseMsg\":{\"message\":\"success\",\"developerMessage\":\"Success\",\"statusCode\":200}}"
         val result = getPayload(DlStatusDycptResponse::class.java, data)
         dlResponseData.postValue(result)
     }*/

}