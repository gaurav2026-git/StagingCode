package com.nic.mparivahan.VahanServices.VahanViewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.OtpVerifyResult
import com.nic.mparivahan.Account.Model.ResendOtp
import com.nic.mparivahan.Account.Model.SendOtpResult
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.VahanServices.VahanModel.PendingTransRegNoModel
import com.nic.mparivahan.VahanServices.VahanModel.VahanApplDisposeSuccessModel
import com.nic.mparivahan.VahanServices.VahanModel.VahanApplVerifySuccessModel
import com.nic.mparivahan.VahanServices.VahanModel.VahanDisposeAppSuccessModel
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentNewResModal
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONArray
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.IOException
import java.util.Base64

class ApplViewModel constructor(private val repository: ApplicationRepository) : ViewModel() {

    val appDisposeSuccessModel = MutableLiveData<VahanApplDisposeSuccessModel>()
    val appDisposeErrorModel = MutableLiveData<String>()

    val appDisposeOtpSuccessModel = MutableLiveData<SendOtpResult>()
    val appDisposeOtpErrorModel = MutableLiveData<String>()

    val appDisposeVerifySuccessModel = MutableLiveData<VahanApplVerifySuccessModel>()
    val appDisposeVerifyErrorModel = MutableLiveData<String>()

    val disposeApplSuccessModel = MutableLiveData<VahanDisposeAppSuccessModel>()
    val disposeApplErrorModel = MutableLiveData<String>()

    val getSendOtpResponse = MutableLiveData<SendOtpResult>()
    val getSendOtpError = MutableLiveData<String>()

    var getResendOtpResponse = MutableLiveData<ResendOtp>()
    var getResendOtpError = MutableLiveData<String>()

    var otpVerifyResult = MutableLiveData<OtpVerifyResult>()
    var otpVerifyError = MutableLiveData<String>()


    /*
        Pending Transaction
     */
    var pendingDetailsRegNoSuccessModel = MutableLiveData<PendingTransRegNoModel>()
    var pendingDetailsErrorModel = MutableLiveData<String>()
    var pendingDetailsTransNoSuccessModel = MutableLiveData<PendingTransRegNoModel>()

    /*
       Get Tax Break Up
    */

    var pendingTransTaxBreakUpSuccessModel = MutableLiveData<PendingTransTaxBreakUpModel>()
    var pendingTransTaxBreakUpError = MutableLiveData<String>()

    /*
        Verify Bank Transaction
     */
    var verifyBankTransactionSuccessModel = MutableLiveData<VahanPendingTransBankModel>()
    var verifyBankTransactionSuccessModelNew = MutableLiveData<BeforePaymentNewResModal>()
    var verifyBankTransactionErrorModel = MutableLiveData<String>()

    fun getAppDetails(context: Context, regNo: String, applNo: String, chasiNo: String) {
        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.detaildisposeapp(regNo, applNo, chasiNo).toString()
        )
        val res = repository.getDisposeAppDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                var decryptedString: String = ""

                try {
                    /*
                                        ApiMonitorLog.SaveAPIMonitoringLogs(context,
                                            Contstant.VAHAN_SERVICE,"detaildisposeapplication",response?.code().toString(),response?.message().toString())
                    */

                    val res = response?.body()
                    decryptedString =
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

                    Log.d("Dispose Details", decryptedString)
                    val jsonObject = JSONObject(decryptedString)
                    if (jsonObject.has("errorDesc")) {
                        appDisposeErrorModel.postValue(jsonObject.getString("errorDesc"))
                    } else {
                        val gson = Gson()
                        val mVahanApplDisposeSuccessModel: VahanApplDisposeSuccessModel =
                            gson.fromJson(decryptedString, VahanApplDisposeSuccessModel::class.java)
                        appDisposeSuccessModel.postValue(mVahanApplDisposeSuccessModel)
                    }
                } catch (e: Exception) {
                    try {
                        var jsonObject = JSONObject(decryptedString)
                        if (jsonObject.has("errorDesc")) {
                            appDisposeErrorModel.postValue(jsonObject.getString("errorDesc"))
                        } else {
                            appDisposeErrorModel.postValue("ERROR")
                        }
                    } catch (e: Exception) {
                        appDisposeErrorModel.postValue("ERROR")
                    }
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "detaildisposeapplication",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOut
                )

                appDisposeErrorModel.postValue(t?.message)
            }
        })
    }


    fun getMobileOtp(context: Context, mobileNo: String, record_id: String) {
        try {
            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(),
                VUtility.getRequestParamSendOtpforotpVerification(mobileNo, record_id).toString()
            )

            var currentTime: String = System.currentTimeMillis().toString()
            val request = repository.getSendOtpRes(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.NextGen_SERVICE,
                        "sendSMSAlerts",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    if (response.isSuccessful && response.code() == 200) {
                        val res = response?.body()
                        var decryptedString: String =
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
                        Log.d("appDispose", decryptedString)

                        val gson = Gson()
                        val sendOtpResult: SendOtpResult =
                            gson.fromJson(decryptedString, SendOtpResult::class.java)
                        appDisposeOtpSuccessModel.postValue(sendOtpResult)
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.NextGen_SERVICE,
                        "sendSMSAlerts",
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOut
                    )
                    appDisposeOtpErrorModel.postValue("Error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun verifyOtp(context: Context, regNo: String, applNo: String, otp: String) {
        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.disposeApplication(regNo, applNo, otp).toString()
        )
        val res = repository.verifyOtp(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                var decryptedString: String = ""
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.VAHAN_SERVICE,
                        "getListOfDisposeApplication",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    decryptedString =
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
                    Log.d("Dispose Response", decryptedString)
                    val gson = Gson()
                    val mVahanApplVerifySuccessModel: VahanApplVerifySuccessModel =
                        gson.fromJson(
                            decryptedString.toString(),
                            VahanApplVerifySuccessModel::class.java
                        )

                    appDisposeVerifySuccessModel.postValue(mVahanApplVerifySuccessModel)

                } catch (e: java.lang.Exception) {
                    Log.d("getListOfDisposeApplication--", e.toString())
                    try {
                        val jsonObject = JSONObject(decryptedString)
                        if (jsonObject.has("errorDesc")) {
                            appDisposeVerifyErrorModel.postValue(jsonObject.getString("errorDesc"))
                        } else {
                            appDisposeVerifyErrorModel.postValue("ERROR")
                        }
                    } catch (e: Exception) {
                        appDisposeVerifyErrorModel.postValue("ERROR")
                    }
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                Log.d("getListOfDisposeApplication----", t.toString())
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "getListOfDisposeApplication",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOut
                )
                appDisposeVerifyErrorModel.postValue(t?.message)
            }
        })
    }


    fun disposeApp(context: Context, requestArray: JSONArray) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            requestArray.toString()
        )

        val request = repository.disposeApplication(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.VAHAN_SERVICE,
                        "disposeApplication",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString: String =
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
                    Log.d("pendingDetails", decryptedString)

                    val gson = Gson()
                    val mVahanDisposeAppSuccessModel: VahanDisposeAppSuccessModel =
                        gson.fromJson(
                            decryptedString.toString(),
                            VahanDisposeAppSuccessModel::class.java
                        )
                    disposeApplSuccessModel.postValue(mVahanDisposeAppSuccessModel)
                } catch (e: Exception) {
                    disposeApplErrorModel.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "disposeApplication",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOut
                )
                disposeApplErrorModel.postValue("Error")
            }

        })
    }

    /*
        Pending Details Api Implementation
     */

    fun getPendingDetailsByRegNo(context: Context, regNo: String, chasiNo: String) {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getPendingDetailsRegNo(regNo, chasiNo).toString()
        )
        val res = repository.getPendingDetailsByRegNo(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                var decryptedString: String? = ""
                try {

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.VAHAN_SERVICE,
                        "showDetailByReg_No",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    decryptedString =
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
                    Log.d("pendingDetails", decryptedString)

                    val gson = Gson()
                    val mPendingTransRegNoModel: PendingTransRegNoModel =
                        gson.fromJson(
                            decryptedString.toString(),
                            PendingTransRegNoModel::class.java
                        )

                    pendingDetailsTransNoSuccessModel.postValue(mPendingTransRegNoModel)

                } catch (e: java.lang.Exception) {
                    Log.d("pendingDetails-err", e.localizedMessage)
                    try {
                        var obj = JSONObject(decryptedString)
                        if (obj.has("errorDesc")) {
                            pendingDetailsErrorModel.postValue(
                                obj.getString("errorDesc").toString()
                            )

                        } else {
                            pendingDetailsErrorModel.postValue("ERROR")

                        }

                    } catch (e: Exception) {
                        pendingDetailsErrorModel.postValue("ERROR")

                    }
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {

                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "showDetailByReg_No",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOut
                )
                pendingDetailsErrorModel.postValue(t?.message)
            }
        })
    }

    fun getPendingDetailsByTransNo(context: Context, transaction_no: String) {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getPendingDetailsTransNo(transaction_no).toString()
        )

        val res = repository.getPendingDetailsByTransNo(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                var decryptedString: String? = ""
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.VAHAN_SERVICE,
                        "showDetailByTrans_No",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    if (response!!.isSuccessful) {
                        val res = response?.body()
                        decryptedString =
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

                        val gson = Gson()
                        val mPendingTransRegNoModel: PendingTransRegNoModel = gson.fromJson(
                            decryptedString.toString(),
                            PendingTransRegNoModel::class.java
                        )
                        if (!DashUtils.is_Null(mPendingTransRegNoModel[0].transactionID)) {
                            pendingDetailsTransNoSuccessModel.postValue(mPendingTransRegNoModel)

                        } else {

                            try {
                                pendingDetailsErrorModel.postValue("ERROR")

                            } catch (e: Exception) {
                                pendingDetailsErrorModel.postValue("ERROR")

                            }

                        }


                    } else {
                        appDisposeErrorModel.postValue("ERROR")

                    }

                } catch (e: Exception) {
                    Log.d("pendingDetails-err", e.localizedMessage)

                    try {
                        var obj = JSONObject(decryptedString)

                        if (obj.has("errorDesc")) {
                            pendingDetailsErrorModel.postValue(
                                obj.getString("errorDesc").toString()
                            )

                        } else {
                            pendingDetailsErrorModel.postValue("ERROR")

                        }

                    } catch (e: Exception) {
                        pendingDetailsErrorModel.postValue("ERROR")

                    }

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "showDetailByTrans_No",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOut
                )

                pendingDetailsErrorModel.postValue(t?.message)
            }
        })
    }

    /*
        Verify OTP
     */
    fun otpVerification(context: Context, otp: String, otpid: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.otpVerifyRequest(otp, otpid).toString()
        )
        val res = repository.verifyOtpDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.NextGen_SERVICE,
                        "verifySMSOtp",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString: String =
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
                    Log.d("pendingDetails", decryptedString)

                    val gson = Gson()
                    val otpRes: OtpVerifyResult =
                        gson.fromJson(decryptedString, OtpVerifyResult::class.java)

                    otpVerifyResult.postValue(otpRes)

                } catch (ERROR: Exception) {
                    otpVerifyError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {

                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.NextGen_SERVICE,
                    "verifySMSOtp",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOut
                )

                otpVerifyError.postValue(t.message)
            }
        })
    }

    /*
       Get Tax Break Up for Pending Transaction
    */

    fun getTaxBreakForPendingTrans(
        context: Context,
        purCd: String,
        transactionId: String,
        offCd: String,
        stateCd: String,
        regNo: String
    ) {
        try {
            var currentTime: String = System.currentTimeMillis().toString()

            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(),
                VUtility.taxBreakUpReq(purCd, transactionId, offCd, stateCd, regNo).toString()
            )
            val request = repository.getPendingTaxBreak(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.VAHAN_SERVICE,
                        "getTaxBreakUp",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    if (response.isSuccessful && response.code() == 200) {
                        val res = response?.body()
                        var decryptedString: String =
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

                        Log.d("Decrypt", decryptedString)
                        val jObjError = JSONObject(decryptedString)

                        if (jObjError.has("errorDesc")) {
                            pendingTransTaxBreakUpError.postValue(jObjError.getString("errorDesc"))
                        } else {
                            val gson = Gson()
                            val pendingRes: PendingTransTaxBreakUpModel =
                                gson.fromJson(
                                    decryptedString.toString(),
                                    PendingTransTaxBreakUpModel::class.java
                                )
                            pendingTransTaxBreakUpSuccessModel.postValue(pendingRes)
                        }
                    } else if (response.code() == 400) {
                        try {

                            val res = response?.body()
                            var decryptedString: String =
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


                            val jObjError = JSONObject(decryptedString)
                            if (jObjError.has("errorDesc")) {
                                pendingTransTaxBreakUpError.postValue(jObjError.getString("errorDesc"))
                            } else {
                                pendingTransTaxBreakUpError.postValue("Error")
                            }
                        } catch (e: IOException) {
                            e.printStackTrace()
                            pendingTransTaxBreakUpError.postValue("Error")

                        }
                    } else {
                        pendingTransTaxBreakUpError.postValue("Error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.VAHAN_SERVICE,
                        "getTaxBreakUp",
                        Contstant.SessionTimeOut,
                        Contstant.SessionTimeOut
                    )
                    pendingTransTaxBreakUpError.postValue("Error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
            pendingTransTaxBreakUpError.postValue("Error")

        }
    }

    /*
        Verify Pending Transaction From Bank
     */

    fun verifyPendingTransFromBank(context: Context, jsonObject: JSONObject) {

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            jsonObject.toString()
        )

        val request = repository.verifyPendingTransaction(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {

                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "checkToBank",
                    response?.code().toString(),
                    response?.message().toString()
                )

                if (response.isSuccessful && response.code() == 200) {
                    val res = response?.body()
                    var decryptedString: String =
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

                    val gson = Gson()
                    val pendingRes: VahanPendingTransBankModel =
                        gson.fromJson(
                            decryptedString.toString(),
                            VahanPendingTransBankModel::class.java
                        )

                    verifyBankTransactionSuccessModel.postValue(pendingRes)
                } else if (response.code() == 400) {
                    try {


                        val res = response?.body()
                        var decryptedString: String =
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

                        val jObjError = JSONObject(decryptedString)
                        if (jObjError.has("errorDesc")) {
                            verifyBankTransactionErrorModel.postValue(jObjError.getString("errorDesc"))
                        } else {
                            verifyBankTransactionErrorModel.postValue("Error")
                        }
                    } catch (e: IOException) {
                        e.printStackTrace()
                    }
                } else {
                    verifyBankTransactionErrorModel.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "checkToBank",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOut
                )

                verifyBankTransactionErrorModel.postValue("Error")
            }

        })
    }

    /*
    Verify Pending Transaction From Bank with new api
     */
    fun verifyPendingTransFromBankNew(context: Context, jsonObject: JSONObject) {

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            jsonObject.toString()
        )

        val request = repository.verifyPendingTransactionNew(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {

                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "checkToBank",
                    response?.code().toString(),
                    response?.message().toString()
                )

                if (response.isSuccessful && response.code() == 200) {
                    val res = response?.body()
                    var decryptedString: String =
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
                    val jsonObject = JSONObject(decryptedString)
                    Log.v("CheckToBankV1", decryptedString)
                    val jObjApi = jsonObject.getJSONObject("apiMessage")
                    if (jObjApi.getInt("statusCode") == 200) {
                        val gson = Gson()
                        val mPaymentBeforeUrlResponse: BeforePaymentNewResModal =
                            gson.fromJson(
                                decryptedString.toString(),
                                BeforePaymentNewResModal::class.java
                            )

                        verifyBankTransactionSuccessModelNew.postValue(mPaymentBeforeUrlResponse)
                    } else {
                        if (jObjApi.has("developerMessage")) {
                            verifyBankTransactionErrorModel.postValue(jObjApi.getString("developerMessage"))

                        } else {
                            verifyBankTransactionErrorModel.postValue("Error")
                        }
                    }
                } else if (response.code() == 400) {
                    try {


                        val res = response?.body()
                        var decryptedString: String =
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

                        val jObjError = JSONObject(decryptedString)
                        if (jObjError.has("errorDesc")) {
                            verifyBankTransactionErrorModel.postValue(jObjError.getString("errorDesc"))
                        } else {
                            verifyBankTransactionErrorModel.postValue("Error")
                        }
                    } catch (e: IOException) {
                        e.printStackTrace()
                    }
                } else {
                    verifyBankTransactionErrorModel.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "checkToBank",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOut
                )

                verifyBankTransactionErrorModel.postValue("Error")
            }

        })
    }
}