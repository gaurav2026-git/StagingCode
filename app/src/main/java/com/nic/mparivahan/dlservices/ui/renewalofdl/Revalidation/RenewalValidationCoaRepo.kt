package com.nic.mparivahan.dlservices.ui.renewalofdl.Revalidation

import android.app.Application
import android.util.Log
import androidx.annotation.WorkerThread
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.data.model.duplicatedl.GetAckDetForGivenDLNumberResponse
import com.nic.mparivahan.dlservices.data.network.ApiInstance
import com.nic.mparivahan.dlservices.data.network.DlExtraService
import com.nic.mparivahan.dlservices.data.network.NetworkStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import java.util.*

class RenewalValidationCoaRepo (
    val app: Application, val reqObj: RenewalCoaValidation,
    var agentId: String = "sakalaHR",
    var agentPwd: String = "975867c068a4e3e043058b5aaeebbeb5",
    var agentIpAddress: String = "10.248.213.244",
    var agentServiceName: String = "SarathiMobileService"
) {

    val dlResponseData = MutableLiveData<GetAckDetForGivenDLNumberResponse>()

    init {
        CoroutineScope(Dispatchers.Main).launch {
            callWebService()
        }
    }

    @WorkerThread
    suspend fun callWebService() {
        if (NetworkStatus.networkAvailable(app))
        {
            val currentTime = System.currentTimeMillis().toString()
            val service = ApiInstance.getInstance(app).create(DlExtraService::class.java)
            try
            {

                val requestBody: RequestBody = RequestBody.create(
                    "application/json".toMediaTypeOrNull(), getParam().toString()
                )

                val res = service.getAckDetForGivenDLNumberRenewal(requestBody, currentTime)
                Log.d("_update", res.toString())
                try
                {
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(currentTime, String(Base64.getDecoder().decode(res.data))).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res.data, android.util.Base64.DEFAULT))).toString()
                        }
                    Log.d("renewal_response", decryptedString)
                    val typeCasted =  Gson().fromJson(decryptedString, GetAckDetForGivenDLNumberResponse::class.java)
                    dlResponseData.postValue(typeCasted)
                }
                catch (e: Exception)
                {
                    e.printStackTrace()
                    Log.d("renewal_response_err", e.localizedMessage)
                }
            } catch (e: Exception) {
                var number = "{\n" +
                        "  \"result\": {\n" +
                        "    \"status_code\": \"05\",\n" +
                        "    \"status_desc\": \"success\",\n" +
                        "    \"ReqStatus\": \"\",\n" +
                        "    \"Result\": [\n" +
                        "    ]\n" +
                        "  }\n" +
                        "}"
                val typeCasted =  Gson().fromJson(number, GetAckDetForGivenDLNumberResponse::class.java)
                dlResponseData.postValue(typeCasted)
            }
        }
    }

    fun getParam(): String {

        var gson = Gson()
        var strRenewal =  gson.toJson(reqObj)
        Log.d( "par_val", reqObj.toString())
        return strRenewal

    }

}