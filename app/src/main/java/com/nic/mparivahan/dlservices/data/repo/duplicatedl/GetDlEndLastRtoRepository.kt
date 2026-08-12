package com.nic.mparivahan.dlservices.data.repo.duplicatedl

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetLastRtoDuplicateDlResponse
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetLastRtoDuplicateRequest
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlExtraService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class GetDlEndLastRtoRepository(val app: Application, var dlno: String, var dob: String, var agentId: String = "sakalaHR", var agentPwd: String = "975867c068a4e3e043058b5aaeebbeb5",
                                var agentIpAddress: String = "10.248.213.244", var agentServiceName: String = "SarathiMobileService") {

    val dlResponseData = MutableLiveData<GetLastRtoDuplicateDlResponse>()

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
                //val serviceData = service.getDLLastEndRTODetForGivenDLNumber(getParam())
                //Log.e(LOG_TAG + "avani", serviceData.toString())
                //dlResponseData.postValue(serviceData)
            } catch (e: Exception) {
                e.message?.let { Log.e(LOG_TAG + "a", it) }
            }
        }
    }

    fun getParam(): GetLastRtoDuplicateRequest {
        return GetLastRtoDuplicateRequest(
            dlno,
            dob,
            agentId,
            agentPwd,
            agentIpAddress,
            agentServiceName
        )
    }

}