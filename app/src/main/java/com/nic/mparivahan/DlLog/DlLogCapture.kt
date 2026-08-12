package com.nic.mparivahan.dlservices.DlLog

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.work.*
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class DlLogCapture(var context: Context, workerParams: WorkerParameters) :
    Worker(context, workerParams) {

    override fun doWork(): Result {

        try {

            var sarlogAadhar4: String = inputData.getString("sarlogAadhar4").toString()
            var sarlogApplCat: String = inputData.getString("sarlogApplCat").toString()
            var sarlogApplDate: String = inputData.getString("sarlogApplDate").toString()
            var sarlogApplNo: Long = inputData.getLong("sarlogApplNo", 0)
            var sarlogCtzId: Int = inputData.getInt("sarlogCtzId", 0)
            var sarlogDlDob: String = inputData.getString("sarlogDlDob").toString()
            var sarlogDlNumber: String = inputData.getString("sarlogDlNumber").toString()
            var sarlog_eKYC: String = inputData.getString("sarlog_eKYC").toString()
            var sarlog_eSign: String = inputData.getString("sarlog_eSign").toString()
            var sarlogGender: String = inputData.getString("sarlogGender").toString()
            var sarlogMobileNo: String = inputData.getString("sarlogMobileNo").toString()
            var sarlogOrgDonor: Boolean = inputData.getBoolean("sarlogOrgDonor", false)
            var sarlogPurCd: String = inputData.getString("sarlogPurCd").toString()
            var sarlogRtoCd: String = inputData.getString("sarlogRtoCd").toString()
            var sarlogStateCd: String = inputData.getString("sarlogStateCd").toString()

            DlLogs(
                sarlogAadhar4,
                sarlogApplCat,
                sarlogApplDate,
                sarlogApplNo,
                sarlogCtzId,
                sarlogDlDob,
                sarlogDlNumber,
                sarlog_eKYC,
                sarlog_eSign,
                sarlogGender,
                sarlogMobileNo,
                sarlogOrgDonor,
                sarlogPurCd,
                sarlogRtoCd,
                sarlogStateCd
            )
        } catch (e: Exception) {
            //  Log.e("eRRO", e.printStackTrace().toString())

        }
        return Result.success()

    }

    fun DlLogs(
        sarlogAadhar4: String,
        sarlogApplCat: String,
        sarlogApplDate: String,
        sarlogApplNo: Long,
        sarlogCtzId: Int,
        sarlogDlDob: String,
        sarlogDlNumber: String,
        sarlog_eKYC: String,
        sarlog_eSign: String,
        sarlogGender: String,
        sarlogMobileNo: String,
        sarlogOrgDonor: Boolean,
        sarlogPurCd: String,
        sarlogRtoCd: String,
        sarlogStateCd: String
    ) {
        val currentTime = System.currentTimeMillis().toString()
        var logs = DlLogInterface.getInstancesDlLog(context)

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.saveSarathiRec(
                sarlogAadhar4,
                sarlogApplCat,
                sarlogApplDate,
                sarlogApplNo,
                sarlogCtzId,
                sarlogDlDob,
                sarlogDlNumber,
                sarlog_eKYC,
                sarlog_eSign,
                sarlogGender,
                sarlogMobileNo,
                sarlogOrgDonor,
                sarlogPurCd,
                sarlogRtoCd,
                sarlogStateCd
            ).toString()
        )

        var request = logs.saveSarathiLog(requestBody, currentTime)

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
        fun DlLogService(
            context: Context,
            sarlogAadhar4: String,
            sarlogApplCat: String,
            sarlogApplDate: String,
            sarlogApplNo: Long,
            sarlogCtzId: Int,
            sarlogDlDob: String,
            sarlogDlNumber: String,
            sarlog_eKYC: String,
            sarlog_eSign: String,
            sarlogGender: String,
            sarlogMobileNo: String,
            sarlogOrgDonor: Boolean,
            sarlogPurCd: String,
            sarlogRtoCd: String,
            sarlogStateCd: String
        ) {

            val myData: Data = Data.Builder()
                .put("sarlogAadhar4", sarlogAadhar4)
                .put("sarlogApplCat", sarlogApplCat)
                .put("sarlogApplDate", sarlogApplDate)
                .put("sarlogApplNo", sarlogApplNo)
                .put("sarlogCtzId", sarlogCtzId)
                .put("sarlogDlDob", sarlogDlDob)
                .put("sarlogDlNumber", sarlogDlNumber)
                .put("sarlog_eKYC", sarlog_eKYC)
                .put("sarlog_eSign", sarlog_eSign)
                .put("sarlogGender", sarlogGender)
                .put("sarlogMobileNo", sarlogMobileNo)
                .put("sarlogOrgDonor", sarlogOrgDonor)
                .put("sarlogPurCd", sarlogPurCd)
                .put("sarlogRtoCd", sarlogRtoCd)
                .put("sarlogStateCd", sarlogStateCd)

                .build()

            val uploadDataConstraints =
                Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequest.Builder(DlLogCapture::class.java)
                .setInputData(myData)
                .setConstraints(uploadDataConstraints)
                .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }

    }

}