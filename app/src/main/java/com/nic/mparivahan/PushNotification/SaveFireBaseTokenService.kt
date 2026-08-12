package com.nic.mparivahan.PushNotification

import android.content.Context
import android.os.Build
import android.provider.Settings
import android.util.Log
import androidx.work.*
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Session.ApiCallingTimer
import com.nic.mparivahan.Session.FcmTokenSession
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*


class SaveFireBaseTokenService(var context: Context, workerParams: WorkerParameters) :
    Worker(context, workerParams) {
    override fun doWork(): Result {
        try {
            var userSession = FcmTokenSession(context)
            if (!userSession.getDeviceToken().equals("0", true))
            {

            }

        } catch (e: Exception) {
            Log.e("eRRO", e.printStackTrace().toString())

        }
        return Result.success()
    }


    companion object
    {
//        fun deviceService(context: Context) {
//            val uploadDataConstraints =
//                Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
//            val oneTimeWorkRequest = OneTimeWorkRequestBuilder<SaveFireBaseTokenService>()
//                .setConstraints(uploadDataConstraints)
//                .build()
//            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
//        }

    }

}