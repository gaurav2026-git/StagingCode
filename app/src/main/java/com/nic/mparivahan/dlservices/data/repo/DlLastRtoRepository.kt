/*
package com.nic.mparivahan.dlservices.data.repo

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.nic.mparivahan.dlservices.data.model.DlLastRto
import com.nic.mparivahan.dlservices.data.model.DlLastRtoRequest
import com.nic.mparivahan.dlservices.data.model.DlLastRtoResponse
import com.nic.mparivahan.dlservices.data.model.DlStatusResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlOtherService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.lib.AES
import com.nic.mparivahan.dlservices.utilities.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DlLastRtoRepository(private var mApp: Application, private var dlNumber: String, private var dob: String) {

    val mObjData = MutableLiveData<DlLastRtoResponse>()
    private val randomNo = getRandomIntegerBetweenRange(9999.0, 99999.0)

    init {
        CoroutineScope(Dispatchers.IO).launch {
                callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(mApp)){
            val service = ApiInstance.getApiInstance().create(DlOtherService::class.java)
            try {
                //encryption
                val serviceData = service.getLastRto("https://staging.parivahan.gov.in/dlservices/apis/services/getLastRtoDetails/",
                    getRequestParam())
                //decryption
                val responseData = extractResponseDecryp(serviceData)
                Log.e("response-lastrto", responseData.toString())
                //final result
                val result = getPayload(DlLastRtoResponse::class.java, responseData)
                mObjData.postValue(result)

            } catch (cause: Throwable) { }
        }
    }

    // decryption handle here
    private fun extractResponseDecryp(serviceData: DlStatusResponse): String?
    {

        val randomServerKey = decriptedBody(serviceData.param.toString(), makeApiDataEnc())
        return serviceData.responseBody?.let { AES.decrypt(it, randomServerKey) }
    }

    private fun makeApiDataEnc(): String{
        return generateRandomKey(randomNo)
    }

    fun getRequestParam(): DlLastRtoRequest {
        val obj = DlLastRto(dlNumber, dob)
        val encBody = encriptedBody(obj.toString(), makeApiDataEnc())
        val encRandomNo = encriptedRandomNum(randomNo)
        return DlLastRtoRequest(encBody?:"", encRandomNo?:"")
    }

}*/
