package com.nic.mparivahan.dlservices.data.repo

import android.app.Application
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.data.model.DlStatusDoc
import com.nic.mparivahan.dlservices.data.model.DlStatusDocResponse
import com.nic.mparivahan.dlservices.data.network.DlRenewalServicesStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DlRenewDocStatusRepository(private var mApp: Application, private var request: DlStatusDoc) {

    val responseData = MutableLiveData<DlStatusDocResponse>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            getDocStatusService(request)
        }
    }

    @WorkerThread
    suspend fun getDocStatusService(request: DlStatusDoc) {
        if (networkAvailable(mApp)){
            val service = ApiInstance.getApiSarathiInstance().create(DlRenewalServicesStatus::class.java)
            try {
            //    val serviceData = service.getDlStatusDoc(request)
             //   responseData.postValue(serviceData)
            } catch (e: Exception) {
            }
        }
    }

}