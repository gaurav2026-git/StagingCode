package com.nic.mparivahan.Account.ViewModel

import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.OtpVerifyResult
import com.nic.mparivahan.Account.Model.ResendOtp
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.FcmTokenSession
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.lang.Exception
import java.util.*


class ForgotMpinScreenViewModel constructor(private val repository: SignInRepository)  : ViewModel()
    {

        val otpverifyResult = MutableLiveData<OtpVerifyResult>()
        val errorMessage = MutableLiveData<String>()

        val getresendotpResponse = MutableLiveData<ResendOtp>()
        val getresendotpError = MutableLiveData<String>()


        fun otpVerfication(otp: String, otpid: String,mobile_number:String,context: Context,mpin:String)
        {
            var fcmTokenSession = FcmTokenSession(context)
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            var currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                UtilityUserAccout.newotpVerifyRequest(otp, otpid,mobile_number,fcmTokenSession.getDeviceToken(),mId, mpin).toString())
            val res = repository.verifyOtpDetails(requestBody, currentTime)

            res.enqueue(object : Callback<SecurityModle>
            {
                override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
                {
                    try {
                        val res = response?.body()
                        var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                            {
                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            }
                            else
                            {
                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                            }
                       // Log.d("OtpVerify_resp_", decryptedString)
                        val gson = Gson()
                        val mOtpVerifyResult: OtpVerifyResult =
                            gson.fromJson(decryptedString.toString(), OtpVerifyResult::class.java)
                        otpverifyResult.postValue(mOtpVerifyResult)

                    } catch (e: Exception) {
                        errorMessage.postValue("Error")
                        Log.d("OtpVerify_error+", e.localizedMessage)
                        e.printStackTrace()
                    }
                }

                override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
                {
                    errorMessage.postValue(t?.message)
                }
            })
        }

        fun otpVerficationUpdate(otp: String, otpid: String,context: Context)
        {
            var fcmTokenSession = FcmTokenSession(context)
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            var currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(),
                UtilityUserAccout.mPinUpdateReq(otp, otpid).toString())
            val res = repository.verifyOtpDetails(requestBody, currentTime)

            res.enqueue(object : Callback<SecurityModle>
            {
                override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
                {
                    try {
                        val res = response?.body()
                        var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                            {
                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            }
                            else
                            {
                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                            }
                        // Log.d("OtpVerify_resp_", decryptedString)
                        val gson = Gson()
                        val mOtpVerifyResult: OtpVerifyResult =
                            gson.fromJson(decryptedString.toString(), OtpVerifyResult::class.java)
                        otpverifyResult.postValue(mOtpVerifyResult)

                    } catch (e: Exception) {
                        errorMessage.postValue("Error")
                        Log.d("OtpVerify_error+", e.localizedMessage)
                        e.printStackTrace()
                    }
                }

                override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
                {
                    errorMessage.postValue(t?.message)
                }
            })
        }



        fun otpVerficationdet(otp: String, otpid: String,mobile_number:String,context: Context)
        {
            var fcmTokenSession = FcmTokenSession(context)
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            var currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(),
                UtilityUserAccout.detotpVerifyReq(otp, otpid,mobile_number,fcmTokenSession.getDeviceToken(),mId,context).toString())
            val res = repository.verifyOtpDetails(requestBody, currentTime)

            res.enqueue(object : Callback<SecurityModle>
            {
                override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
                {
                    try {
                        val res = response?.body()
                        var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                            {
                                SecurityNexGen.decryptWithAES(
                                    currentTime,
                                    String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            }
                            else
                            {
                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                            }
                        // Log.d("OtpVerify_resp_", decryptedString)
                        val gson = Gson()
                        val mOtpVerifyResult: OtpVerifyResult =
                            gson.fromJson(decryptedString.toString(), OtpVerifyResult::class.java)
                        otpverifyResult.postValue(mOtpVerifyResult)

                    } catch (e: Exception) {
                        errorMessage.postValue("Error")
                        Log.d("OtpVerify_error+", e.localizedMessage)
                        e.printStackTrace()
                    }
                }

                override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
                {
                    errorMessage.postValue(t?.message)
                }
            })
        }


        fun getOtpResend(smsId: String)
        {
            var currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                    UtilityUserAccout.getResendOtpRequest(smsId).toString())
            val res = repository.getResendOtp (requestBody, currentTime)
            res.enqueue(object : Callback<SecurityModle>
            {
                override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
                {
                    try{
                        //getresendotpResponse.postValue(response?.body()!!)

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
                    //    Log.d("OtpResend_resp", decryptedString)
                        val gson = Gson()
                        val mResendOtp: ResendOtp =
                            gson.fromJson(decryptedString.toString(), ResendOtp::class.java)
                        getresendotpResponse.postValue(mResendOtp)

                    }catch (e:Exception){
                        getresendotpError.postValue("Error")
                        Log.d("OtpResend_error", e.localizedMessage)
                        e.printStackTrace()
                    }
                }

                override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
                {
                    getresendotpError.postValue(t?.message)
                }
            })
        }
    }
