package com.nic.mparivahan.dlservices.data.repo.idp

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.nic.mparivahan.dlservices.data.model.idp.GetNatVisaIssbleForNatCodeRequest
import com.nic.mparivahan.dlservices.data.model.idp.GetNatVisaIssbleForNatCodeResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlExtraService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class GetNatVisaIssbleForNatCodeRepository(val app: Application, var natCd: String, var agentId: String = "sakalaHR", var agentPwd: String = "975867c068a4e3e043058b5aaeebbeb5",
                                           var agentIpAddress: String = "10.248.213.244", var agentServiceName: String = "SarathiMobileService") {

    val dlResponseData = MutableLiveData<GetNatVisaIssbleForNatCodeResponse>()

    init {
         CoroutineScope(Dispatchers.IO).launch {
             callWebService()
         }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(app)) {
            val service = ApiInstance.getApiSarathiInstance().create(DlExtraService::class.java)
            try {
                val serviceData = service.getNatVisaIssbleForNatCode(getParam())
                Log.e("nat-visa-code", serviceData.toString())
                dlResponseData.postValue(serviceData)
            } catch (e: Exception) {
                e.message?.let { Log.e(LOG_TAG + "a", it) }
            }
        }
    }

    fun getParam(): GetNatVisaIssbleForNatCodeRequest {
        return GetNatVisaIssbleForNatCodeRequest(
            natCd,
            agentId,
            agentPwd,
            agentIpAddress,
            agentServiceName
        )
    }

}