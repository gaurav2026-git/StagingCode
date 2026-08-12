package com.nic.mparivahan.Echallan.EchallanNew.echallanLog

import android.annotation.SuppressLint
import android.content.Context
import androidx.work.Constraints
import androidx.work.Data
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.google.gson.Gson
import com.nic.mparivahan.Echallan.EchallanNew.Model.UpdateLogModel
import com.nic.mparivahan.Echallan.EchallanNew.Networking.SearchChallanService
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64

class UpdateLog(var context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {
    override fun doWork(): Result {
        try {
            val paymentDate: String = inputData.getString("paymentDate")!!
            val transId: String = inputData.getString("transId")!!
            val challanNo: String = inputData.getString("challanNo")!!
            val challanStatus: String = inputData.getString("challanStatus")!!
            val receiptNo: String = inputData.getString("receiptNo")!!
            val amount : Double = inputData.getDouble("challanAmt", 0.0)
            callUpdateLog(paymentDate, transId, challanNo, challanStatus, receiptNo, amount)
        }catch (e: Exception){
            e.printStackTrace()
        }

        return Result.success()
    }

    private fun callUpdateLog(
        paymentDate: String,
        transId: String,
        challanNo: String,
        challanStatus: String,
        receiptNo: String,
        amount : Double
    ) {
        val userSession = UserSessionManager(context)
        val echallanLogs = SearchChallanService.getInstancesEchallanLog(context)
        val jsonObject = JSONObject()
        try {
            val insideObject = JSONObject()
            insideObject.put("echlogChallanStatus", challanStatus)
            insideObject.put("echlogCtzId", userSession.getID().toLong())
            insideObject.put("echlogMobileNo", userSession.getMobileNo())
            insideObject.put("echlogPaymentDate", paymentDate)
            insideObject.put("echlogReceiptNo", receiptNo)
            insideObject.put("echlogTransId", transId)
            insideObject.put("echlogchallannumber", challanNo)
            insideObject.put("challanAmt", amount)
            jsonObject.put("Echallan", insideObject)
        }catch (e: Exception){
            e.printStackTrace()
        }

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())
        val request = echallanLogs.updateEchallanLog(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle>{
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {

                    val res = response.body()
                    val decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res?.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
             //       Log.d("Disposed", decryptedString)
                    val gson = Gson()
                    val updateLog: UpdateLogModel =
                        gson.fromJson(
                            decryptedString.toString(),
                            UpdateLogModel::class.java
                        )

                //    Log.e("Log Result", updateLog.statusCode.toString())
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
               // Log.e("Login eRRO", t.message.toString())
            }

        })
    }

    companion object {
        @SuppressLint("RestrictedApi")
        fun updateLog (
            context: Context,
            challanStatus: String,
            challanPaymentDate: String,
            challanReceiptNo: String,
            challanTransId: String,
            challanNo: String,
            challanAmt: Double
        ){
            val myData: Data = Data.Builder()
                .put("paymentDate", challanPaymentDate)
                .put("transId", challanTransId)
                .put("challanNo", challanNo)
                .put("challanStatus", challanStatus)
                .put("receiptNo", challanReceiptNo)
                .put("challanAmt", challanAmt)
                .build()


            val uploadDataConstraints =
                Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequest.Builder(UpdateLog::class.java)
                .setInputData(myData)
                .setConstraints(uploadDataConstraints)
                .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }
    }
}