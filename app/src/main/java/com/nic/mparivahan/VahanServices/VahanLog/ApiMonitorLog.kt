package com.nic.mparivahan.VahanServices.VahanLog

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.work.*
import com.google.gson.Gson
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.VahanCaptureRes
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import kotlin.Exception


class ApiMonitorLog(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams)
{
    override fun doWork(): Result
    {
        try
        {
            var apiProvider:String = inputData.getString("servapilogApiProvider").toString()
            var apiName:String = inputData.getString("servapilogApiName").toString()
            var apiStatusCode:String = inputData.getString("servapilogCode").toString()
            var apiReason:String = inputData.getString("servapilogReason").toString()
            var osType:String = inputData.getString("servapilogDeviceOsType").toString()

            if(Contstant.Nexgendebug)
            {

            }
            else
            {
              //  VahanLogs(apiProvider,apiName,apiStatusCode,apiReason,osType)
            }
        }
        catch (e:Exception)
        {
            Log.e("eRRO", e.printStackTrace().toString())
        }
        return Result.success()
    }

    fun VahanLogs(apiProvider:String,apiName:String,apiStatusCode:String,apiReason:String,osType:String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
       // var userSession = UserSessionManager(context)
        var logs = VahanServiceConnection.getInstancesVahanLog(context)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), UtilityUserAccout.monotringRequest(apiProvider,apiName,apiStatusCode,apiReason,osType).toString())
        var request = logs.monotringLog(NapixCons.getNexgenMonitor()+"apis/saveServiceLogDetails/v1.0",requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle>
        {
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
            {
                try
                {
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }

                    Log.e("Monitor", decryptedString)

                }
                catch (ERROR: Exception)
                {
                    ERROR.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                Log.e("Login eRRO", t?.message.toString())
            }
        })
    }


    companion object
    {
        @SuppressLint("RestrictedApi")
        fun SaveAPIMonitoringLogs(context: Context,apiProvider:String,apiName:String,apiCode:String,apiReason:String)
        {
            val myData: Data = Data.Builder()
                    . put("servapilogApiProvider",apiProvider)
                    . put("servapilogApiName",apiName)
                    . put("servapilogCode",apiCode)
                    . put("servapilogReason",apiReason)
                    . put("servapilogDeviceOsType","Android")
                    .build()

            val uploadDataConstraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequest.Builder(ApiMonitorLog::class.java)
                    .setInputData(myData)
                    .setConstraints(uploadDataConstraints)
                    .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }

}

