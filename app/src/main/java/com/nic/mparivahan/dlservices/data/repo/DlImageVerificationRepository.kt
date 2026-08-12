/*
package com.nic.mparivahan.dlservices.data.repo

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.nic.mparivahan.dlservices.data.model.DlImageVerification
import com.nic.mparivahan.dlservices.data.model.ImageVerificationResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlOtherService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.lib.AES
import com.nic.mparivahan.dlservices.utilities.LOG_TAG
import com.nic.mparivahan.dlservices.utilities.decriptedBodyForAI
import com.nic.mparivahan.dlservices.utilities.getPayload
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class DlImageVerificationRepository(val app: Application, var dlNumber: String, var oldImage: String,
                                     var newImage: String, var dOsVersion: String = "ANDROID") {

    val mData = MutableLiveData<ImageVerificationResponse>()

    init {
         CoroutineScope(Dispatchers.IO).launch {
             callWebService()
         }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(app)) {
            val service = ApiInstance.getApiInstance().create(DlOtherService::class.java)
            try {
                val serviceData = service.getImageVerification("https://staging.parivahan.gov.in/dlservices/apis/services/checkImage/",getParam())

                val randomServerKey = decriptedBodyForAI(serviceData.param.toString())
                val responseData = serviceData.responseBody?.let { AES.decrypt(it, randomServerKey) }
                //Log.e(LOG_TAG + "a", responseData)
                val result = getPayload(ImageVerificationResponse::class.java, responseData)
                mData.postValue(result)
            } catch (e: Exception) {
                e.message?.let { Log.e(LOG_TAG + "a", it) }
            }
        }
    }

    fun getParam(): DlImageVerification {
        val request = DlImageVerification(dlNumber, dOsVersion, oldImage, newImage)
        return request
    }

}*/
