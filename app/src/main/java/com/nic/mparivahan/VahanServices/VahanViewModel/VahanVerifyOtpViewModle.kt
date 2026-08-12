package com.nic.mparivahan.VahanServices.VahanViewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.GetCitizenDetails
import com.nic.mparivahan.Account.Model.OtpVerifyResult
import com.nic.mparivahan.Account.Model.ResendOtp
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.Contstant.Companion.NextGen_SERVICE
import com.nic.mparivahan.Conts.Contstant.Companion.SessionTimeOut
import com.nic.mparivahan.Conts.Contstant.Companion.SessionTimeOutMessage
import com.nic.mparivahan.Conts.Contstant.Companion.VAHAN_SERVICE
import com.nic.mparivahan.RC.Model.GetVirtualDocDetails
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class VahanVerifyOtpViewModle constructor(private val repository: VahanRepository) : ViewModel() {
    val otpverifyResult = MutableLiveData<OtpVerifyResult>()
    val errorMessage = MutableLiveData<String>()
    val getUserDetails = MutableLiveData<GetCitizenDetails>()
    val citizenError = MutableLiveData<String>()

    val getresendotpResponse = MutableLiveData<ResendOtp>()
    val getresendotpError = MutableLiveData<String>()

    val getVirtualDocResult = MutableLiveData<GetVirtualDocDetails>()
    val getVirtualDocResultError = MutableLiveData<String>()


    fun otpVerfication(context:Context,otp: String, otpid: String) {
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
                    ApiMonitorLog.SaveAPIMonitoringLogs(context,NextGen_SERVICE,"verifySMSOtp",response?.code().toString(),response?.message().toString())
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
                  //  Log.e("CitizenDetail", decryptedString)
                    val gson = Gson()
                    val mOtpVerifyResult: OtpVerifyResult =
                        gson.fromJson(decryptedString.toString(), OtpVerifyResult::class.java)

                    otpverifyResult.postValue(mOtpVerifyResult)

                } catch (ERROR: Exception) {
                    errorMessage.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(context,NextGen_SERVICE,"verifySMSOtp",SessionTimeOut,
                    SessionTimeOutMessage)

                errorMessage.postValue(t?.message)
            }
        })
    }




    fun getOtpResend(context:Context,smsId: String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getResendOtpRequest(smsId).toString()
        )
        val res = repository.getResendOtp(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(context,NextGen_SERVICE,"reSendSMSAlerts",response?.code().toString(),response?.message().toString())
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
                //    Log.e("CitizenDetail", decryptedString)
                    val gson = Gson()
                    val mResendOtp: ResendOtp =
                        gson.fromJson(decryptedString.toString(), ResendOtp::class.java)
                    getresendotpResponse.postValue(mResendOtp)

                } catch (error: Exception) {
                    getresendotpError.postValue("ERROR")


                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getresendotpError.postValue(t?.message)
            }
        })
    }




}
