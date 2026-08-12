package com.nic.mparivahan.ProfileDetails.ProfileService

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.work.*
import com.google.gson.Gson
import com.nic.mparivahan.ProfileDetails.ProfileInterface.UserBloodDetails
import com.nic.mparivahan.ProfileDetails.StateUpdate.StateUpdateResponse
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import kotlin.Exception


class SaveCitizenProfileService(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {
    override fun doWork(): Result
    {
        try
        {
            var doc_id: String = inputData.getString("RC").toString()
            rcLoader(context,doc_id)
        }
        catch (e: Exception)
        {
            Log.e("eRRO", e.printStackTrace().toString())

        }
        return Result.success()
    }

    fun rcLoader(context:Context,doc_id: String)
    {

        var currentTime: String  = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create("application/json".toMediaTypeOrNull(), doc_id)
        var rcService = UserBloodDetails.getInstance(context)
        val response = rcService.updatestateInterface(requestBody,currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                    call: Call<SecurityModle>?,
                    response: Response<SecurityModle>?
            ) {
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
                    val StateUpdateResponse: StateUpdateResponse = gson.fromJson(decryptedString.toString(), StateUpdateResponse::class.java)
                    if (StateUpdateResponse.statusCode.equals("CTZN001",true))
                    {
                        try
                        {
                            var mSessionmanger = UserSessionManager(context)
                            mSessionmanger.createUserSession(
                                    StateUpdateResponse.mparCitizenUser.ctzRecordId.toString(),
                                    StateUpdateResponse.mparCitizenUser.ctzMobile,
                                    StateUpdateResponse.mparCitizenUser.ctzDispName,
                                    StateUpdateResponse.mparCitizenUser.ctzEmail,
                                    mSessionmanger.getMpin().toString(),
                                    StateUpdateResponse.mparCitizenUser.ctzStateCd, true,StateUpdateResponse.mparCitizenUser.ctzMpinStatus)
                        }
                        catch (e:Exception)
                        {

                        }

                    }
                    else
                    {

                        // pDialog.dismiss()
                       // pop_up_msg(mContext, it.statusDesc)
                    }
                }
                catch (e: Exception)
                {
                e.printStackTrace()
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                Log.e("Error -- >001", t?.message.toString())
            }
        })
    }

    companion object
    {
        @SuppressLint("RestrictedApi")
        fun doSaveCitizenDetails(context: Context, doc_id:String)
        {
            val myData: Data = Data.Builder(). put("RC",doc_id).build()
            val uploadDataConstraints = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequest.Builder(SaveCitizenProfileService::class.java)
                    .setInputData(myData)
                    .setConstraints(uploadDataConstraints)
                    .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }

}


