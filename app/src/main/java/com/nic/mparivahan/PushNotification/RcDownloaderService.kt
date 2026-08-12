package com.nic.mparivahan.PushNotification

import android.content.Context
import androidx.work.*
import com.nic.mparivahan.Conts.SecNapix
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Welcome.Model.NapixTokenModel
import com.nic.mparivahan.Welcome.NapixService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import kotlin.Exception


class RcDownloaderService(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams)
{
    override fun doWork(): Result
    {
        try
        {
            startDownload(context)
        }
        catch (e:Exception)
        {
           // Log.e("eRRO", e.printStackTrace().toString())

        }
        return Result.success()
    }

    fun startDownload(context: Context)
    {
        val napix = NapixService.getInstance()
        val response = napix.getToken("client_credentials","napix",
            SecNapix.decryptWithAES(NapixCons.getNapixUser()).get("KEY").toString(),
            SecNapix.decryptWithAES(NapixCons.getNapixPass()).get("KEY").toString())
        response.enqueue(object : Callback<NapixTokenModel>
        {
            override fun onResponse(call: Call<NapixTokenModel>, response: Response<NapixTokenModel>)
            {
                try
                {
                    var userSessionManager =  UserSessionManager(context)
                    userSessionManager.saveToken(response?.body()!!.access_token)
                }
                catch (e:Exception)
                {

                }


            }

            override fun onFailure(call: Call<NapixTokenModel>, t: Throwable)
            {

            }
        })
    }


    companion object
    {
        fun doDownloadRC(context: Context)
        {
            val uploadDataConstraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequestBuilder<RcDownloaderService>()
                    .setConstraints(uploadDataConstraints)
                    .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }

}