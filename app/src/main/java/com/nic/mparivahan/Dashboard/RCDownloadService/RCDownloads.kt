package com.nic.mparivahan.Dashboard.RCDownloadService

import android.annotation.SuppressLint
import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.work.*
import com.google.gson.Gson
import com.nic.mparivahan.APIController
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.RC.Model.RcModelsDet
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.RcUtils.RcUtilFields
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import kotlin.Exception


class RCDownloads(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {
    override fun doWork(): Result {
        try {
            var doc_id: String = inputData.getString("RC").toString()
            rcLoader(doc_id)

        } catch (e: Exception) {
            Log.e("eRRO", e.printStackTrace().toString())

        }
        return Result.success()
    }

    fun rcLoader(doc_id: String)
    {
        var userSession = UserSessionManager(context)
        var databasehelper = DatabaseHelper(context)
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)


        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                RcUtilFields.getReqUpdateRC(userSession.getID(), doc_id,mId,userSession.getMobileNo(),userSession.getCitizenToken()).toString()
        )
        var rcService = RcService.getInstance(context)
        var currentTime: String = System.currentTimeMillis().toString()
        val response = rcService.UpdateVirtualRC(NapixCons.getNexgenNrapi()+ APIController.getInstance().VirtualRC(),requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                    call: Call<SecurityModle>?,
                    response: Response<SecurityModle>?
            ) {

                try {
                    val res = response?.body()
                    var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

                                com.nic.mparivahan.SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            } else {
                                com.nic.mparivahan.SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                            }
                 //   Log.d("getRcDetails", doc_id +"--> "+ decryptedString)
                    val gson = Gson()
                    val rcModle: RcModelsDet =
                            gson.fromJson(decryptedString.toString(), RcModelsDet::class.java)

                    if (rcModle?.statusCode.equals("NP001", true))
                    {
                        if (databasehelper.updateRCDetails(rcModle.nrvDetails.rc_regn_no?.trim(), rcModle?.nrvDetails) > 0)
                        {
                        }

                    } else {

                    }
                } catch (e: Exception) {
                }
//						rcModle = response?.body()

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                Log.e("Error -- >001", t?.message.toString())
            }
        })
    }

    companion object
    {
        @SuppressLint("RestrictedApi")
        fun doDownloadRC(context: Context, doc_id:String)
        {
            val myData: Data = Data.Builder()
                    . put("RC",doc_id)
                    .build()


            val uploadDataConstraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequest.Builder(RCDownloads::class.java)
                    .setInputData(myData)
                    .setConstraints(uploadDataConstraints)
                    .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }

}


