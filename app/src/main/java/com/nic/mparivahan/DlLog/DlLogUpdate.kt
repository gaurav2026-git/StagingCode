package com.nic.mparivahan.DlLog

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.work.*
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.DlLog.DlCaptureResponse
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class DlLogUpdate(var context: Context, workerParams: WorkerParameters) :
    Worker(context, workerParams) {

    override fun doWork(): Result {

        try {
            var sarlogApplDate: String = inputData.getString("sarlogApplDate").toString()
            var sarlogApplNo: Long = inputData.getLong("sarlogApplNo", 0)
            var sarlogCtzId: Int = inputData.getInt("sarlogCtzId", 0)
            var sarlogDlDob: String = inputData.getString("sarlogDlDob").toString()
            var sarlogDlNumber: String = inputData.getString("sarlogDlNumber").toString()
//            var sarlogFeeDate: String = inputData.getString("sarlogFeeDate").toString()
            var sarlogRtoCd: String = inputData.getString("sarlogRtoCd").toString()

            DlLogs(
                sarlogApplDate,
                sarlogApplNo,
                sarlogCtzId,
                sarlogDlDob,
                sarlogDlNumber,
//                sarlogFeeDate,
                sarlogRtoCd
            )
        } catch (e: Exception) {
            Log.e("error", e.printStackTrace().toString())
        }
        return Result.success()
    }

    fun DlLogs(
        sarlogApplDate: String,
        sarlogApplNo: Long,
        sarlogCtzId: Int,
        sarlogDlDob: String,
        sarlogDlNumber: String,
//        sarlogFeeDate: String,
        sarlogRtoCd: String,
    ) {
        val currentTime = System.currentTimeMillis().toString()
        var logs = DlLogUpdateInterface.getInstancesDlLog(context)

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.updateSarathiLog(
                sarlogApplDate,
                sarlogApplNo,
                sarlogCtzId,
                sarlogDlDob,
                sarlogDlNumber,
//                sarlogFeeDate,
                sarlogRtoCd,
            ).toString()
        )

        var request = logs.updateSarathiLog(requestBody, currentTime)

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
                    //Log.d("DlUpdateResp", decryptedString)
                } catch (ERROR: Exception) {
                    ERROR.printStackTrace()

                }
            }
            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                Log.e("DlUpdateErr", t?.message.toString())
            }
        })
    }


    companion object {

        @SuppressLint("RestrictedApi")

        fun DlLogUpdateService(
            context: Context,
            sarlogApplDate: String,
            sarlogApplNo: Long,
            sarlogCtzId: Int,
            sarlogDlDob: String,
            sarlogDlNumber: String,
//            sarlogFeeDate: String,
            sarlogRtoCd: String,
        ) {
            val myData: Data = Data.Builder()
                .put("sarlogApplDate", sarlogApplDate)
                .put("sarlogApplNo", sarlogApplNo)
                .put("sarlogCtzId", sarlogCtzId)
                .put("sarlogDlDob", sarlogDlDob)
                .put("sarlogDlNumber", sarlogDlNumber)
//                .put("sarlogFeeDate", sarlogFeeDate)
                .put("sarlogRtoCd", sarlogRtoCd)
                .build()

            val uploadDataConstraints =
                Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequest.Builder(DlLogUpdate::class.java)
                .setInputData(myData)
                .setConstraints(uploadDataConstraints)
                .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }
    }
}