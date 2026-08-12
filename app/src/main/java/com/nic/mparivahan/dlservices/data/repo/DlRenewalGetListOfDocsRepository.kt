package com.nic.mparivahan.dlservices.data.repo

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.data.model.temp.UploadDocListResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlRenewalServicesStatus
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusResponse
import com.nic.mparivahan.dlservices.ui.dms.GetDocProofRequest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*

class DlRenewalGetListOfDocsRepository(private var mApp: Application, private val stateCd: String?, private val id: String?) {

    val responseData = MutableLiveData<UploadDocListResponse>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            getDocStatusService()
        }
    }

    @WorkerThread
    suspend fun getDocStatusService() {
        val currentTime = System.currentTimeMillis().toString()
        val service = ApiInstance.getInstance(mApp).create(DlRenewalServicesStatus::class.java)
            try {
                if (stateCd?.isNotEmpty() == true && id?.isNotEmpty() == true){
                    val res = service.getDlListOfDoc(GetDocProofRequest(id, stateCd), currentTime)
                    try {
                        var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(currentTime, String(Base64.getDecoder().decode(res.data))).toString()
                            } else {
                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res.data, android.util.Base64.DEFAULT))).toString()
                            }
                        Log.d("DecRes-", decryptedString)
                        val typeCasted =  Gson().fromJson(decryptedString, UploadDocListResponse::class.java)
                        responseData.postValue(typeCasted)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        Log.d("DecRes-", e.localizedMessage)
                    }
                }

            } catch (e: Exception) { }
    }

}