package com.nic.mparivahan.Echallan.EchallanNew.echallanLog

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
import com.google.gson.Gson
import com.nic.mparivahan.Echallan.EchallanNew.Model.SaveEchallanLogModel
import com.nic.mparivahan.Echallan.EchallanNew.Networking.SearchChallanService
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.dlservices.utilities.Utility
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64

class SaveLog(var context: Context, workerParams: WorkerParameters) :
        Worker(context, workerParams) {
    override fun doWork(): Result {
        try {

            val challanDateTime: String = inputData.getString("challanDateTime")!!
            val deptCd: Int = inputData.getInt("deptCd", 0)
            val vehicleNo: String = inputData.getString("vehicleNo")!!
            val paymentDate: String = inputData.getString("paymentDate")!!
            val rtocode: Int = inputData.getInt("rtocode", 0)
            val stateCd: String = inputData.getString("stateCd")!!
            val transId: String = inputData.getString("transId")!!
            val challanNo: String = inputData.getString("challanNo")!!
            val challanStatus: String = inputData.getString("challanStatus")!!
            val docType: String = inputData.getString("docType")!!
            val receiptNo: String = inputData.getString("receiptNo")!!
            val challanAmt: Double = inputData.getDouble("challanAmt", 0.0)
            callSaveEchallanLog(challanDateTime, deptCd, vehicleNo, paymentDate, rtocode, stateCd, transId, challanNo, challanStatus, docType, receiptNo, challanAmt)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return Result.success()
    }

    fun callSaveEchallanLog(
            challanDateTime: String,
            dept_cd: Int,
            vehicleNo: String,
            paymentDate: String,
            rtoCd: Int,
            stateCd: String,
            transId: String,
            challanNo: String,
            challanStatus: String,
            docType: String,
            receiptNo: String,
            challanAmt: Double
    ) {
        val userSession = UserSessionManager(context)
        val echallanLogs = SearchChallanService.getInstancesEchallanLog(context)
        val jsonObject = JSONObject()
        try {
            val insideObject = JSONObject()
            insideObject.put("echlogChallanDate", challanDateTime)
            insideObject.put("echlogChallanStatus", challanStatus)
            insideObject.put("echlogCtzId", userSession.getID().toLong())
            insideObject.put("echlogDeptCd", dept_cd)
            insideObject.put("echlogDocNumber", vehicleNo)
            insideObject.put("echlogDocType", docType)
            insideObject.put("echlogMobileNo", userSession.getMobileNo())
            if (Utility.isNotNullEmpty(paymentDate))
            {
                insideObject.put("echlogPaymentDate", paymentDate)
            }
            insideObject.put("echlogReceiptNo", receiptNo)
            insideObject.put("echlogRtoCd", rtoCd)
            insideObject.put("echlogStateCd", stateCd)
            insideObject.put("echlogTransId", transId)
            insideObject.put("echlogchallannumber", challanNo)
            insideObject.put("challanAmt", challanAmt)
            insideObject.put("echlogStatus", true)

            jsonObject.put("Echallan", insideObject)
        }catch (e: Exception){
            e.printStackTrace()
        }

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())
        val request = echallanLogs.saveEchallanLog(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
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
                    // Log.d("Disposed", decryptedString)
                    val gson = Gson()
                    val saveLog: SaveEchallanLogModel =
                            gson.fromJson(
                                    decryptedString.toString(),
                                    SaveEchallanLogModel::class.java
                            )

                    //    Log.e("Log Result", saveLog.statusCode.toString())
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                Log.e("Login eRRO", t.message.toString())
            }

        })

    }


    companion object {

        @SuppressLint("RestrictedApi")
        fun saveEchallanLog(
                context: Context,
                challanDateTime: String,
                dept_cd: Int,
                vehicleNo: String,
                paymentDate: String,
                rtoCd: Int,
                stateCd: String,
                transId: String,
                challanNo: String,
                challanStatus: String,
                docType: String,
                receiptNo: String,
                challanAmt: Double
        ) {
            //  Log.v("Amount", challanAmt.toString())
            //put("paymentDate", getCurrenTime())
            val myData: Data = Data.Builder()
                    .put("challanDateTime", challanDateTime)
                    .put("deptCd", dept_cd)
                    .put("vehicleNo", vehicleNo)
                    .put("paymentDate", paymentDate)
                    .put("rtocode", rtoCd)
                    .put("stateCd", stateCd)
                    .put("transId", transId)
                    .put("challanNo", challanNo)
                    .put("challanStatus", challanStatus)
                    .put("docType", docType)
                    .put("receiptNo", receiptNo)
                    .put("challanAmt", challanAmt)
                    .build()


            val uploadDataConstraints =
                    Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()
            val oneTimeWorkRequest = OneTimeWorkRequest.Builder(SaveLog::class.java)
                    .setInputData(myData)
                    .setConstraints(uploadDataConstraints)
                    .build()
            WorkManager.getInstance(context).enqueue(oneTimeWorkRequest)
        }
    }
}