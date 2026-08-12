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
import com.nic.mparivahan.VahanServices.Model.DoorStepReq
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


class VahanDoorStep(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams)
{
    override fun doWork(): Result
    {
        try
        {
            var gson:Gson = Gson()
            var updateLogs:DoorStepReq = gson.fromJson(inputData.getString("DoorStep"),DoorStepReq::class.java)
            doorInit(updateLogs)
        }
        catch (e:Exception)
        {
            Log.e("eRRO", e.printStackTrace().toString())

        }
        return Result.success()
    }

    fun doorInit(doorstep:DoorStepReq)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        var userSession = UserSessionManager(context)
        var logs = VahanServiceConnection.getInstancesVahanLog(context)
        val requestBody: RequestBody = RequestBody.create("application/json".toMediaTypeOrNull(), UtilityUserAccout.getStepDoor(userSession.getMobileNo()).toString())
        var request = logs.usertype(requestBody,currentTime)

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
                    Log.e("saveVahanLog", decryptedString)
                  //  val gson = Gson()
                   /* val mVahanCaptureRes: VahanCaptureRes =
                        gson.fromJson(decryptedString.toString(), VahanCaptureRes::class.java)
*/
                    doorValidate(doorstep)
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

    fun doorValidate(doorstep:DoorStepReq)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        var logs = VahanServiceConnection.getInstancesVahanLog(context)
        var gson = Gson()
        val requestBody: RequestBody = RequestBody.create("application/json".toMediaTypeOrNull(), gson.toJson(doorstep).toString())
        var request = logs.vttransappl(requestBody,currentTime)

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
                    Log.e("saveVahanLog", decryptedString)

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
        fun doorStep(context: Context,doorStepReq: DoorStepReq)
        {
            var gson:Gson = Gson()
            var docUpdateLogs =  gson.toJson(doorStepReq)
            val myData: Data = Data.Builder().put("DoorStep",docUpdateLogs).build()

            val uploadDataConstraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequest.Builder(VahanDoorStep::class.java)
                    .setInputData(myData)
                    .setConstraints(uploadDataConstraints)
                    .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }

}

