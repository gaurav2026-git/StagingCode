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

class SaveOtpRes(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    override fun doWork(): Result {

        try {

            var avAadharno: String = inputData.getString("avAadharno").toString()
            var avRtoCode: String = inputData.getString("avRtoCode").toString()
            var avTxn: String = inputData.getString("avTxn").toString()
            var avExt1: String = inputData.getString("avExt1").toString()
            var avAccd: Int = inputData.getInt("avAccd", 0)


            SaveOtpResFun(
                avAadharno,
                avRtoCode,
                avTxn,
                avExt1,
                avAccd
            )
        } catch (e: Exception) {

        }
        return Result.success()

    }

    fun SaveOtpResFun(
        avAadharno: String,
        avRtoCode: String,
        avTxn: String,
        avExt1: String,
        avAccd: Int
    ) {

        var logs = DlLogInterface.kyc_instance(context)

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            saveOtpResParameters(
                avAadharno,
                avRtoCode,
                avTxn,
                avExt1,
                avAccd
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        var request = logs.saveOtpResInter(requestBody, currentTime)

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

        fun saveOtpResService(
            context: Context,
            avAadharno : String,
            avRtoCode : String,
            avTxn : String,
            avExt1 : String,
            avAccd : Int
        ) {

            val myData: Data = Data.Builder()
                .put("avAadharno", avAadharno)
                .put("avRtoCode", avRtoCode)
                .put("avTxn", avTxn)
                .put("avExt1", avExt1)
                .put("avAccd", avAccd)
                .build()

            val uploadDataConstraints =  Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequest.Builder(SaveOtpRes::class.java)
                .setInputData(myData)
                .setConstraints(uploadDataConstraints)
                .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }


    private fun saveOtpResParameters(

        avAadharno: String,
        avRtoCode: String,
        avTxn: String,
        avExt1: String,
        avAccd: Int

    ): JSONObject {
        val json = JSONObject()
        try {

            val obj = JSONObject()

            obj.put("avAadharno", avAadharno)
            obj.put("avRtoCode", avRtoCode)
            obj.put("avTxn", avTxn)
            obj.put("avExt1", avExt1)
            obj.put("avAccd", avAccd)

            val mSaveOtpReq = JSONObject()

            mSaveOtpReq.put("mSaveOtpRes", obj)
            return mSaveOtpReq
        } catch (e: Exception) {
            return json
        }
    }
}