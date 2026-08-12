package com.nic.mparivahan.dlservices.data.repo

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.data.model.DlRenewalCustomDocUpload
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.NetworkStatus
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusRequest
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusResponse
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusService
import com.nic.mparivahan.dlservices.ui.slots.calendar.SlotDetailsItemResponse
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONArray
import java.util.*

class DlRenewalSlotsRepository(private var mApp: Application, private var applNo: String, private var dob: String) {

    val getData = MutableLiveData<DlApplStatusResponse>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            getDocStatusService()
        }
    }

    @WorkerThread
    suspend fun getDocStatusService() {
        if (NetworkStatus.networkAvailable(mApp)){
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(mApp).create(DlApplStatusService::class.java)
            try {
                val res = service.getApplicationStatus(DlApplStatusRequest(applNo, dob), currentTime)
                Log.d("_update", res.toString())
                try {
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(currentTime, String(Base64.getDecoder().decode(res.data))).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res.data, android.util.Base64.DEFAULT))).toString()
                        }
                    Log.d("DecRes-", decryptedString)
                    val typeCasted =  Gson().fromJson(decryptedString, DlApplStatusResponse::class.java)
                    getData.postValue(typeCasted)
                } catch (e: Exception) {
                    e.printStackTrace()
                    Log.d("DecRes-", e.localizedMessage)
                }
            } catch (e: Exception) {
            }
        }
    }

}