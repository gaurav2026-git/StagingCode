package com.nic.mparivahan.DlLog.kycPackage

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.work.Constraints
import androidx.work.Data
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.nic.mparivahan.DlLog.kycPackage.Pojo.ResponsePojo
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.DlLog.DlLogInterface
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64

class SaveKycRes(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    override fun doWork(): Result {

        try {

            var appUid: String = inputData.getString("appUid").toString()
            var appName: String = inputData.getString("appName").toString()
            var appDob: String = inputData.getString("appDob").toString()
            var appGender: String = inputData.getString("appGender").toString()
            var appRelation: String = inputData.getString("appRelation").toString()
            var appRelName: String = inputData.getString("appRelName").toString()
            var appHouse: String = inputData.getString("appHouse").toString()
            var appStreet: String = inputData.getString("appStreet").toString()
            var appLm: String = inputData.getString("appLm").toString()
            var appLoc: String = inputData.getString("appLoc").toString()
            var appVtc: String = inputData.getString("appVtc").toString()
            var appDist: String = inputData.getString("appDist").toString()
            var appState: String = inputData.getString("appState").toString()
            var appPc: String = inputData.getString("appPc").toString()
            var appPhoto: String = inputData.getString("appPhoto").toString()
            var appMobileNum: String = inputData.getString("appMobileNum").toString()

            saveDetailsFun(
                appUid,
                appName,
                appDob,
                appGender,
                appRelation,
                appRelName,
                appHouse,
                appStreet,
                appLm,
                appLoc,
                appVtc,
                appDist,
                appState,
                appPc,
                appPhoto,
                appMobileNum
            )

        } catch (e: Exception) {

        }
        return Result.success()

    }

    private fun saveDetailsFun(
        appUid : String,
        appName : String,
        appDob : String,
        appGender : String,
        appRelation : String,
        appRelName : String,
        appHouse : String,
        appStreet : String,
        appLm : String,
        appLoc : String,
        appVtc : String,
        appDist : String,
        appState : String,
        appPc : String,
        appPhoto : String,
        appMobileNum : String
    ) {

        var logs = DlLogInterface.kyc_instance(context)

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            saveDetailsResParameters(
                appUid,
                appName,
                appDob,
                appGender,
                appRelation,
                appRelName,
                appHouse,
                appStreet,
                appLm,
                appLoc,
                appVtc,
                appDist,
                appState,
                appPc,
                appPhoto,
                appMobileNum
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        var request = logs.saveKycReq(requestBody, currentTime)

        request.enqueue(object : Callback<SecurityModle> {

            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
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
                    Log.d("valiii", decryptedString)

                } catch (e: Exception) {
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
            }
        })
    }


    companion object {

        @SuppressLint("RestrictedApi")

        fun saveDetailsService(
            context: Context,
            appUid : String,
            appName : String,
            appDob : String,
            appGender : String,
            appRelation : String,
            appRelName : String,
            appHouse : String,
            appStreet : String,
            appLm : String,
            appLoc : String,
            appVtc : String,
            appDist : String,
            appState : String,
            appPc : String,
            appPhoto : String,
            appMobileNum : String
        ) {

            val myData: Data = Data.Builder()
                .put("appUid", appUid)
                .put("appName", appName)
                .put("appDob", appDob)
                .put("appGender", appGender)
                .put("appRelation", appRelation)
                .put("appRelName", appRelName)
                .put("appHouse", appHouse)
                .put("appStreet", appStreet)
                .put("appLm", appLm)
                .put("appLoc", appLoc)
                .put("appVtc", appVtc)
                .put("appDist", appDist)
                .put("appState", appState)
                .put("appPc", appPc)
                .put("appPhoto", appPhoto)
                .put("appMobileNum", appMobileNum)
                .build()

            val uploadDataConstraints =  Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequest.Builder(SaveKycRes::class.java)
                .setInputData(myData)
                .setConstraints(uploadDataConstraints)
                .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }


    private fun saveDetailsResParameters(

        appUid : String,
        appName : String,
        appDob : String,
        appGender : String,
        appRelation : String,
        appRelName : String,
        appHouse : String,
        appStreet : String,
        appLm : String,
        appLoc : String,
        appVtc : String,
        appDist : String,
        appState : String,
        appPc : String,
        appPhoto : String,
        appMobileNum : String

    ): JSONObject {
        val json = JSONObject()
        try {

            val obj = JSONObject()

            obj.put("appUid", appUid)
            obj.put("appName", appName)
            obj.put("appDob", appDob)
            obj.put("appGender", appGender)
            obj.put("appRelation", appRelation)
            obj.put("appRelName", appRelName)
            obj.put("appHouse", appHouse)
            obj.put("appStreet", appStreet)
            obj.put("appLm", appLm)
            obj.put("appLoc", appLoc)
            obj.put("appVtc", appVtc)
            obj.put("appDist", appDist)
            obj.put("appState", appState)
            obj.put("appPc", appPc)
            obj.put("appPhoto", appPhoto)
            obj.put("appMobileNum", appMobileNum)

            val mSaveKycRes = JSONObject()

            mSaveKycRes.put("applAadhaar", obj)
            return mSaveKycRes
        } catch (e: Exception) {
            return json
        }
    }
}