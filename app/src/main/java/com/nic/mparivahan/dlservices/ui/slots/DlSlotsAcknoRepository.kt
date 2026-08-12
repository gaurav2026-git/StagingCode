package com.nic.mparivahan.dlservices.ui.slots

import android.app.Application
import android.util.Log
import android.widget.Toast
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.NetworkStatus.Companion.networkAvailable
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.ui.slots.model.SlotsRequest
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.util.*

class DlSlotsAcknoRepository(private var mApp: Application, var applNo: String, var dob: String) {

    val getData = MutableLiveData<JSONObject>()

    init {
        CoroutineScope(Dispatchers.Main).launch {
            getStatusService()
        }
    }

    @WorkerThread
    suspend fun getStatusService() {
        if (networkAvailable(mApp)){
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(mApp).create(DlSlotsService::class.java)
            try {
                val res = service.getAcknowDetails(SlotsRequest(applNo, dob), currentTime)
                Log.d("_update", res.toString())
                try {
                    var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(currentTime, String(Base64.getDecoder().decode(res.data))).toString()
                            } else {
                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res.data, android.util.Base64.DEFAULT))).toString()
                            }
                    Log.d("DecRes-", decryptedString)
                    val typeCasted =  Gson().fromJson(decryptedString, JSONObject::class.java)
                    getData.postValue(typeCasted)
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(
                            mApp,
                            "Unable to download Appointment Receipt.\nTry After some time",
                            Toast.LENGTH_LONG
                    ).show()
                    Log.d("DecRes-", e.localizedMessage)
                }
            } catch (e: Exception) {
            }
        }
    }

}