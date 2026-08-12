package com.nic.mparivahan.Sarathithreeservices.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.google.gson.JsonDeserializationContext
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Sarathithreeservices.model.AppInfoOTPVerifyResponse
import com.nic.mparivahan.Sarathithreeservices.model.GetAppInfoOTPResponse
import com.nic.mparivahan.Sarathithreeservices.model.GetAppInfoResendResponse
import com.nic.mparivahan.Sarathithreeservices.model.GetApplInfoResponse
import com.nic.mparivahan.Sarathithreeservices.model.app_status.GetAppStatusMain
import com.nic.mparivahan.Sarathithreeservices.model.slot_pdf.SlotPdfDownloadResponse
import com.nic.mparivahan.Sarathithreeservices.repository.GetApplInfoRepo
import com.nic.mparivahan.Sarathithreeservices.repository.GetAppliStatusRequest
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*


class ApplicationStatusVM constructor(private val repository: GetApplInfoRepo) : ViewModel() {

    val errorMessage = MutableLiveData<String>()
    var getAppInfo: MediatorLiveData<GetApplInfoResponse> = MediatorLiveData()
    var getAppInfoOTPCall: MediatorLiveData<GetAppInfoOTPResponse> = MediatorLiveData()
    var getAppInfoResendOTP: MediatorLiveData<GetAppInfoResendResponse> = MediatorLiveData()
    var getAppInfoVerifyOTP: MediatorLiveData<AppInfoOTPVerifyResponse> = MediatorLiveData()
    var getAppStatusData: MediatorLiveData<GetAppStatusMain> = MediatorLiveData()
    var getSlotPDF: MediatorLiveData<SlotPdfDownloadResponse> = MediatorLiveData()


    fun getAppInfoData(context: Context, appNo: String, dob: String) {

        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            GetAppliStatusRequest.getRequestParam(appNo, dob).toString()
        )
        val response = repository.getApplInfoCall(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    /*ApiMonitorLog.SaveAPIMonitoringLogs(context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getApplicationInfo,
                        response!!.code().toString(),response.message().toString())
*/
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
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mmGetApplInfoResponse: GetApplInfoResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            GetApplInfoResponse::class.java
                        )
                    getAppInfo.postValue(mmGetApplInfoResponse)

                } catch (e: Exception) {
                    e.printStackTrace()
                    errorMessage.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getApplicationInfo,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        })
    }

    fun getCallOTP(context: Context,smsCtID: String, mobile_no: String) {

        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            GetAppliStatusRequest.getOtpRequest(mobile_no, smsCtID).toString()
        )
        val response = repository.getApplInfoOTPCall(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                   /* ApiMonitorLog.SaveAPIMonitoringLogs(context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.sendSMSAlerts,
                        response!!.code().toString(),response.message().toString())*/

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
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mGetAppInfoOTPResponse: GetAppInfoOTPResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            GetAppInfoOTPResponse::class.java
                        )

                    getAppInfoOTPCall.postValue(mGetAppInfoOTPResponse)
                } catch (e: Exception) {
                    e.printStackTrace()
                    errorMessage.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.sendSMSAlerts,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        })
    }

    fun getResendOTP(context: Context,smsID: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            GetAppliStatusRequest.getResendOtpRequest(smsID).toString()
        )
        val response = repository.getApplInfoResendOTP(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    /*ApiMonitorLog.SaveAPIMonitoringLogs(context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.reSendSMSAlerts,
                        response!!.code().toString(),response.message().toString())*/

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
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mGetAppInfoResendResponse: GetAppInfoResendResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            GetAppInfoResendResponse::class.java
                        )
                    getAppInfoResendOTP.postValue(mGetAppInfoResendResponse)
                } catch (e: Exception) {
                    e.printStackTrace()
                    errorMessage.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.reSendSMSAlerts,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        })
    }

    fun getVerifyOTP(context: Context,smsID: String, otp: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            GetAppliStatusRequest.otpVerifyRequest(smsID, otp).toString()
        )
        val response = repository.getApplInfoVerifyOTP(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    /*ApiMonitorLog.SaveAPIMonitoringLogs(context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.verifySMSOtp,
                        response!!.code().toString(),response.message().toString())*/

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
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mAppInfoOTPVerifyResponse: AppInfoOTPVerifyResponse =
                        gson.fromJson(decryptedString.toString(),
                            AppInfoOTPVerifyResponse::class.java
                        )

                    getAppInfoVerifyOTP.postValue(mAppInfoOTPVerifyResponse)
                } catch (e: Exception) {
                    e.printStackTrace()
                    errorMessage.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.verifySMSOtp,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        })
    }

    fun getAppStatusData(context: Context, appNo: String, dob: String) {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            GetAppliStatusRequest.getAppStatusReq(appNo, dob).toString()
        )
        val response = repository.getApplStatus(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    /*ApiMonitorLog.SaveAPIMonitoringLogs(context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.applStatus,
                        response!!.code().toString(),response.message().toString())*/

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
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mGetAppStatusMain: GetAppStatusMain =
                        gson.fromJson(decryptedString.toString(),
                            GetAppStatusMain::class.java
                        )
                    getAppStatusData.postValue(mGetAppStatusMain)

                } catch (e: Exception) {
                    e.printStackTrace()
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.applStatus,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        })
    }

    fun getSlotPdfDownload(context: Context, appNo: String, dob: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            GetAppliStatusRequest.getSlotPdfDownloadRequest(appNo, dob).toString()
        )
        val response = repository.getSlotPdf(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    /*ApiMonitorLog.SaveAPIMonitoringLogs(context,
                        Contstant.SARTHI_SERVICE, SarathiApiConstants.dltprovnlreceipt,
                        response!!.code().toString(),response.message().toString())*/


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
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mSlotPdfDownloadResponse: SlotPdfDownloadResponse =
                        gson.fromJson(decryptedString.toString(),
                            SlotPdfDownloadResponse::class.java
                        )

                    getSlotPDF.postValue(mSlotPdfDownloadResponse)

                } catch (e: Exception) {
                    e.printStackTrace()
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.dltprovnlreceipt,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        })
    }

/*fun getAppStatusData(appNo: String, dob:String, random_key: String, random_key2: Int) {
    val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            GetAppliStatusRequest.getAppStatusReqParam(appNo,dob,random_key,random_key2).toString())
    val response = repository.getApplStatus(requestBody)
    response.enqueue(object : Callback<GetAppStatusMain> {
        override fun onResponse(call: Call<GetAppStatusMain>?, response: Response<GetAppStatusMain>?) {
            try {
                if (response != null) {

                    Log.e("encry_response", response.body().toString())

                    val random_server_key: String = GetAppliStatusRequest.Decript_body(response.body()?.param.toString(), random_key)
                    val response_string: String = AES.decrypt(response.body()?.responseBody.toString(), random_server_key)

                    val gson = Gson()
                    val app_status: GetAppStatusMain = gson.fromJson(response_string,
                            GetAppStatusMain::class.java)

                    Log.e("decryt_response", response_string)
                    getAppStatusData.postValue(app_status)

                }

            }
            catch (e:Exception)
            {
                e.printStackTrace()
                errorMessage.postValue("Error")

            }
        }
        override fun onFailure(call: Call<GetAppStatusMain>?, t: Throwable?) {
            errorMessage.postValue(t?.message)
        }
    })
}*/
}