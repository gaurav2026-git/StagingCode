package com.nic.mparivahan.VahanServices.VahanViewModel

import android.content.Context
import android.os.Build
import android.os.Environment
import android.util.Log
import androidx.annotation.RequiresApi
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
import com.nic.mparivahan.VahanServices.ApplicationStatusModel.AppliByRcModle
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.VahanServices.VahanModel.ApplicationStatusSuccessModel
import com.nic.mparivahan.VahanServices.VahanModel.NocDownload
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationOtpRepository
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.BufferedOutputStream
import java.io.File
import java.io.FileOutputStream
import java.util.Base64

class ApplOtpViewModel constructor(private val repository: ApplicationOtpRepository) : ViewModel() {

    val getSendOtpResponse = MutableLiveData<SendOtpResult>()
    val getSendOtpError = MutableLiveData<String>()

    var getResendOtpResponse = MutableLiveData<ResendOtp>()
    var getResendOtpError = MutableLiveData<String>()

    var otpVerifyResult = MutableLiveData<OtpVerifyResult>()
    var otpVerifyError = MutableLiveData<String>()

    var applStatusResponseSuccess = MutableLiveData<ApplicationStatusSuccessModel>()
    var applStatusError = MutableLiveData<String>()

    /*
       Application Status Using RC No
    */
    var applStatusRcResponseSuccess = MutableLiveData<AppliByRcModle>()
    var applStatusRcError = MutableLiveData<String>()

    var applResult = MutableLiveData<String>()
    var applResultError = MutableLiveData<String>()


    //To get application status otp using mParivahan
    fun getSendOtpResult(context: Context, mobile_no: String, record_id: String) {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getRequestParamSendOtpforotpVerification(mobile_no, record_id).toString()
        )
        val res = repository.getSendOtpRes(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.NextGen_SERVICE,
                        "sendSMSAlerts",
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
                    // Log.d("app", decryptedString)
                    val gson = Gson()
                    val sendOtpResultRes: SendOtpResult =
                        gson.fromJson(
                            decryptedString.toString(),
                            SendOtpResult::class.java
                        )

                    getSendOtpResponse.postValue(sendOtpResultRes)
                } catch (e: Exception) {
                    e.printStackTrace()
                    getSendOtpError.postValue("error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.NextGen_SERVICE,
                    "sendSMSAlerts",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

                getSendOtpError.postValue(t?.message)
            }
        })
    }

    fun getOtpResend(context: Context, smsId: String) {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getResendOtpRequest(smsId).toString()
        )
        val res = repository.getResendOtp(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.NextGen_SERVICE,
                        "reSendSMSAlerts",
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
                    //      Log.d("app", decryptedString)
                    val gson = Gson()
                    val ResendOtp: ResendOtp =
                        gson.fromJson(
                            decryptedString,
                            ResendOtp::class.java
                        )

                    getResendOtpResponse.postValue(ResendOtp)
                } catch (error: java.lang.Exception) {
                    getResendOtpError.postValue("ERROR")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {

                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.NextGen_SERVICE,
                    "reSendSMSAlerts",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

                getResendOtpError.postValue(t?.message)
            }
        })
    }

    fun otpVerification(context: Context, otp: String, otpid: String) {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.otpVerifyRequest(otp, otpid).toString()
        )
        val res = repository.verifyOtpDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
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
                    //   Log.d("app", decryptedString)
                    val gson = Gson()
                    val OtpVerifyResult: OtpVerifyResult =
                        gson.fromJson(
                            decryptedString,
                            OtpVerifyResult::class.java
                        )

                    otpVerifyResult.postValue(OtpVerifyResult)

                } catch (ERROR: java.lang.Exception) {
                    otpVerifyError.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {

                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.NextGen_SERVICE,
                    "verifySMSOtp",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )

                otpVerifyError.postValue(t?.message)
            }
        })
    }

    //To get application status details
    fun getApplicationStatus(context: Context, applNo: String, appStateCd: String) {

        var currentTime: String = System.currentTimeMillis().toString()
        val jsonObject = JSONObject()
        try {
            jsonObject.put("applNumber", applNo)
            jsonObject.put("stateCode", appStateCd)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        Log.d("Application Status Req", jsonObject.toString())

        val requestBody: RequestBody =
            RequestBody.create(
                "application/json".toMediaTypeOrNull(), jsonObject.toString()
            )
        val request = repository.getApplStatus(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.VAHAN_SERVICE,
                        "fetchyourApplDetails",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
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
                    Log.d("Application Status", decryptedString)
                    val gson = Gson()
                    val mApplicationStatusSuccessModel: ApplicationStatusSuccessModel =
                        gson.fromJson(
                            decryptedString.toString(),
                            ApplicationStatusSuccessModel::class.java
                        )

                    applStatusResponseSuccess.postValue(mApplicationStatusSuccessModel)

                } catch (e: Exception) {
                    e.printStackTrace()
                    applStatusError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "fetchyourApplDetails",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
                applStatusError.postValue("error")
            }
        })

    }

    fun getApplicationStatusUsingRc(context: Context, rcNo: String, chassisNo: String) {
        val jsonObject = JSONObject()
        try {
            jsonObject.put("regNo", rcNo)
            jsonObject.put("chasiNo", chassisNo)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString()
        )
        val request = repository.getApplStatusUsingRc(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {

                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.VAHAN_SERVICE,
                        "fetchyourRegnDetails",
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
                    //   Log.d("app", decryptedString)
                    val gson = Gson()
                    val mApplicationStatusSuccessModel: AppliByRcModle =
                        gson.fromJson(
                            decryptedString.toString(),
                            AppliByRcModle::class.java
                        )

                    applStatusRcResponseSuccess.postValue(mApplicationStatusSuccessModel)
                } catch (e: Exception) {
                    e.printStackTrace()
                    applStatusRcError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "fetchyourRegnDetails",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )


                applStatusRcError.postValue("error")
            }

        })

    }

    fun downloadAppoinment(context: Context, application_no: String) {
        var request = JSONObject()
        request.put("applNo", application_no)

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            request.toString()
        )
        val res = repository.downloadAppoinment(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            @RequiresApi(Build.VERSION_CODES.O)
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        Contstant.VAHAN_SERVICE,
                        "getreprintreceiptdetails",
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

                    val gson = Gson()
                    val nodownload: NocDownload =
                        gson.fromJson(
                            decryptedString.toString(),
                            NocDownload::class.java
                        )

                    if (nodownload.apiMessage?.statusCode == 200 && !DashUtils.is_Null(nodownload.data)) {

                        val data1: ByteArray = Base64.getDecoder().decode(nodownload.data)
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            var application = application_no + "_" + System.currentTimeMillis()
                            if (writeResponseBodyToDisk(data1, application)) {
                                applResult.postValue(application.toString())
                            }
                        } else {
                            TODO("VERSION.SDK_INT < O")
                        }
                    } else {
                        applResultError.postValue(nodownload.apiMessage?.developerMessage.toString())
                    }
                } catch (e: Exception) {
                    applResult.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.VAHAN_SERVICE,
                    "getreprintreceiptdetails",
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
                applResultError.postValue("Error")
            }
        })
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun writeResponseBodyToDisk(body: ByteArray, rc_no: String): Boolean {
        try {
            var fileName = rc_no + ".pdf"
            val futureStudioIconFile: File = File(
                Environment
                    .getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                    .toString() + "/" + fileName
            )
            if (futureStudioIconFile.exists()) {
                futureStudioIconFile.delete()
            }
            writeToFile(body, futureStudioIconFile)
        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }
        return true
    }

    private fun writeToFile(toString: ByteArray, futureStudioIconFile: File) {
        var bos: BufferedOutputStream? = null
        try {
            val fos = FileOutputStream(futureStudioIconFile)
            bos = BufferedOutputStream(fos)
            bos.write(toString)
        } finally {
            if (bos != null) {
                try {
                    bos.flush()
                    bos.close()
                } catch (e: java.lang.Exception) {
                }
            }
        }
    }


}