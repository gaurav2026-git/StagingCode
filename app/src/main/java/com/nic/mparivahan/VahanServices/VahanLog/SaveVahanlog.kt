package com.nic.mparivahan.VahanServices.VahanLog

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.work.*
import com.google.gson.Gson
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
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


class SaveVahanlog(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams)
{
    override fun doWork(): Result
    {
        try
        {
            var gson:Gson = Gson()
            var rc_details:NrvDetails = gson.fromJson(inputData.getString("RC"),NrvDetails::class.java)
            var isEKYC:Boolean = inputData.getBoolean("isEKYC",false)
            var App_no:String = inputData.getString("App_no").toString()
            var PurCode:String = inputData.getString("PurCode").toString()
            var rtocode:String = inputData.getString("rtocode").toString()


            if(isEKYC==true)
            {
                VahanLogs(rc_details,"Y",App_no,PurCode,rtocode)
            }
            else
            {
                VahanLogs(rc_details,"N",App_no,PurCode,rtocode)
            }

        }
        catch (e:Exception)
        {
            Log.e("eRRO", e.printStackTrace().toString())

        }
        return Result.success()
    }

    fun VahanLogs(rc_details:NrvDetails,isEKYC:String,app_no:String,pur_code:String,rtocode:String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        var userSession = UserSessionManager(context)
        var logs = VahanServiceConnection.getInstancesVahanLog(context)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.save_LogsRequestParam(userSession.getID(),userSession.getMobileNo(),rc_details,isEKYC,app_no,pur_code,rtocode).toString())
        var request = logs.saveVahanLog(NapixCons.getNexgenAudit()+"service/saveVahanLogDetails",requestBody, currentTime)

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
                    val gson = Gson()
                    val mVahanCaptureRes: VahanCaptureRes =
                        gson.fromJson(decryptedString.toString(), VahanCaptureRes::class.java)

/*
                    if(response?.isSuccessful == true)
                    {
                        Log.e("Log Result", response?.body()?.statusCode.toString())
                    }
*/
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
        fun SaveVahanLogService(context: Context, rcdetails: NrvDetails, isEKYC:Boolean,app_no:String,pur_code:String,rtocode:String)
        {
            var gson:Gson = Gson()
            var rcdetails =  gson.toJson(rcdetails)
            Log.e("json->",rcdetails)
            val myData: Data = Data.Builder()
                    . put("RC",rcdetails)
                    . put("isEKYC",isEKYC)
                    . put("App_no",app_no)
                    . put("PurCode",pur_code)
                    . put("rtocode",rtocode)
                    .build()


            val uploadDataConstraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequest.Builder(SaveVahanlog::class.java)
                    .setInputData(myData)
                    .setConstraints(uploadDataConstraints)
                    .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }

}

