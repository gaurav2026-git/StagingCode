package com.nic.mparivahan.NewDlScreen.NewApi

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.sutils.Companion.changedateformat2
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.NetworkStatus
import com.nic.mparivahan.dlservices.ui.slots.DlSlotsService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Base64
import java.util.Locale

class NewDlApplicantDetails(
    private var mApp: Application,
    var applNo: String,
    var dob: String
) {

    val getData = MutableLiveData<JSONObject>()

    init {
        CoroutineScope(Dispatchers.IO).launch {
            getDlDocStatus()
        }
    }

    @WorkerThread
    suspend fun getDlDocStatus() {
        if (NetworkStatus.networkAvailable(mApp)) {
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(mApp).create(DlSlotsService::class.java)
            try {
                val res = service.getNewDlApplicant(getParams(changeDate(dob), applNo), currentTime)
                Log.d("_update", res.toString())
                try {
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                    Log.d("CheckSlot-", decryptedString)
                    val jsonObj = JSONObject(decryptedString)
                    getData.postValue(jsonObj)

                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } catch (e: Exception) {
            }
        }
    }

    private fun getParams(
        dob: String,
        applNo: String
    ): NewDlApplicantRequest {

        val req = NewDlApplicantRequest(
            dob,
            applNo,
            "DLWSDev",
            "1234567890",
            "DLWSTest",
            "10.160.21.69"
/*
            "mobSARATHI",
            "657d1c758e2e95af0014e16f5109f933"
            "sarathiservice",
            "10.248.210.8"
*/
        )
        Log.d("new_dl_app_details", req.toString())
        return req
    }

    private fun changeDate(date: String): String {
        try {
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH)
            val sdf2 = SimpleDateFormat("dd-MM-yyyy", Locale.ENGLISH)
            return sdf2.format(sdf.parse(date)!!)
        } catch (e: ParseException) {
            e.printStackTrace()
            return changedateformat2(date)
        }
    }
}
