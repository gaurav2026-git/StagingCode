/*
package com.nic.mparivahan.dlservices.data.repo

import android.app.Application
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlRenewalServices
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import com.nic.mparivahan.dlservices.lib.AES
import com.nic.mparivahan.dlservices.utilities.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DlRenewalEligibleRepository(private var mApp: Application, private var mApplNo: String,
                                  private var mApplDob: String, private var mApplRtoCd: String) {

    val dlResponseData = MutableLiveData<DlRenewalEligibilityResponse>()
    val randomNo = getRandomIntegerBetweenRange(9999.0, 99999.0)

    init {
        CoroutineScope(Dispatchers.IO).launch {
                callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (networkAvailable(mApp)){
            val service = ApiInstance.getApiInstance().create(DlRenewalServices::class.java)
            try {
                //encryption and request
                val serviceData = service.getDlEligibility("https://staging.parivahan.gov.in/dlservices/apis/services/getEligibleServices/",getRequestParam())
                //decryption
                val responseData = extraction(serviceData)
                //final result
                val result = getPayload(DlRenewalEligibilityResponse::class.java, responseData)
                dlResponseData.postValue(result)

            } catch (cause: Throwable) {
                val response = DlRenewalEligibilityResponse(
                        DlservicesValidationdto("500", "Please try again later.", "Please try again later.", null))
                dlResponseData.postValue(response)
            }
        }
    }

    private fun extraction(serviceData: DlRequestForEligibilityResponse): String? {
        val randomServerKey = decriptedBody(serviceData.param.toString(), makeApiDataEnc())
        val responseData = serviceData.responseBody?.let { AES.decrypt(it, randomServerKey) }
        return responseData
    }

    fun makeApiDataEnc(): String{
        val randomKey = generateRandomKey(randomNo)
        return randomKey
    }

    fun getRequestParam(): DlRequestForEligibilityRequest {
        val jsonObj = DlRequestForEligibility(mApplNo, mApplDob, mApplRtoCd)

        val encBody = encriptedBody(jsonObj.toString(), makeApiDataEnc())
        val encRandomNo = encriptedRandomNum(randomNo)
        val request = DlRequestForEligibilityRequest(encBody?:"", encRandomNo?:"")
        return request
    }


}*/
