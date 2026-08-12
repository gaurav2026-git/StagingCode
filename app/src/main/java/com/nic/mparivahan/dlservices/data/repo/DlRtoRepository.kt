/*
package com.nic.mparivahan.dlservices.data.repo

import android.app.Application
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.nic.mparivahan.dlservices.data.model.DlRto
import com.nic.mparivahan.dlservices.data.model.DlRtoRequest
import com.nic.mparivahan.dlservices.data.model.DlStatusResponse
import com.nic.mparivahan.dlservices.data.model.RtoResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlOtherService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.lib.AES
import com.nic.mparivahan.dlservices.utilities.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DlRtoRepository(private var mApp: Application, private var stateCd: String) {

    val mObjData = MutableLiveData<RtoResponse>()
    val randomNo = getRandomIntegerBetweenRange(9999.0, 99999.0)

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
                val serviceData = service.getRto("https://staging.parivahan.gov.in/dlservices/apis/services/getRtoList/",getRequestParam())
                //decryption
                val responseData = extractResponseDecryp(serviceData)
                //final result
                val result = getPayload(RtoResponse::class.java, responseData)
                mObjData.postValue(result)

            } catch (cause: Throwable) { }
        }
    }

    // decryption handle here
    private fun extractResponseDecryp(serviceData: DlStatusResponse): String? {
        val randomServerKey = decriptedBody(serviceData.param.toString(), makeApiDataEnc())
        val responseData = serviceData.responseBody?.let { AES.decrypt(it, randomServerKey) }
        return responseData
    }

    fun makeApiDataEnc(): String{
        val randomKey = generateRandomKey(randomNo)
        return randomKey
    }

    fun getRequestParam(): DlRto {
        val obj = DlRtoRequest(stateCd)
        val encBody = encriptedBody(obj.toString(), makeApiDataEnc())
        val encRandomNo = encriptedRandomNum(randomNo)
        return DlRto(encBody?:"", encRandomNo?:"")
    }


}*/
