package com.nic.mparivahan.dlservices.data.repo

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.nic.mparivahan.dlservices.data.model.DlState
import com.nic.mparivahan.dlservices.data.model.StateResponse
import com.nic.mparivahan.dlservices.data.model.savelog.SaveLogReq
import com.nic.mparivahan.dlservices.data.model.savelog.SaveLogResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlExtraService
import com.nic.mparivahan.dlservices.data.network.DlOtherService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class SaveLogRepository(val app: Application, var data: SaveLogReq) {

    val responseData = MutableLiveData<SaveLogResponse>()

    init {
         CoroutineScope(Dispatchers.IO).launch {
             callWebService()
         }
    }

    @WorkerThread
    suspend fun callWebService() {
//        if (networkAvailable(app)) {
//            val service = ApiInstance.getApiInstance().create(DlExtraService::class.java)
//            try {
//                val serviceData = service.saveLogRequest(data)
//                Log.d("get_state", serviceData.toString())
//                responseData.postValue(serviceData)
//            } catch (e: Exception) {
//                e.message?.let { Log.e(LOG_TAG + "a", it) }
//            }
//        }
    }

    /*fun getParam(): SaveLogReq {
        val request = SaveLogReq("", "", 0, "",
            0,"",0, true,"", "")
        return request
    }*/

}