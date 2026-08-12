package com.nic.mparivahan.PushNotification

import android.content.Context
import android.util.Log
import androidx.work.*
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.PushNotification.BannerModel.BannerModel
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Welcome.VersionService
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import kotlin.Exception


class BannerServices(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams)
{
    override fun doWork(): Result
    {
        try
        {
            startDownload(context)
        }
        catch (e:Exception)
        {

        }
        return Result.success()
    }

    fun startDownload(context: Context)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                UtilityUserAccout.getRequestForGetState().toString()
        )

        val callStateMaster = VersionService.getInstance(context)
        val response = callStateMaster.getBannerList(NapixCons.getBannerUrl()+"getBanner/v1.0 ",requestBody,currentTime)
        response.enqueue(object : Callback<SecurityModle>
        {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>)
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
                    Log.e("Banner--> ",decryptedString)
                    val gson = Gson()
                    val mStateMaster: BannerModel = gson.fromJson(decryptedString, BannerModel::class.java)
                    if(mStateMaster.statusCode.equals("MSTR001"))
                    {
                        var stateMast = PaggingSession(context)
                        stateMast.setBanner(decryptedString)
                    }
                }
                catch (e:NullPointerException)
                {

                }
                catch (ERROR: Exception)
                {
                    ERROR.printStackTrace()
                }
            }
            override fun onFailure(call: Call<SecurityModle>, t: Throwable)
            {

            }
        })
    }


    companion object
    {
        fun getBannerService(context: Context)
        {
            val uploadDataConstraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequestBuilder<BannerServices>()
                    .setConstraints(uploadDataConstraints)
                    .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }

}