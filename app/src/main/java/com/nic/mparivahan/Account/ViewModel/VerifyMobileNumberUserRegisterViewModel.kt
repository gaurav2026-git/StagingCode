package com.nic.mparivahan.Account.ViewModel

import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.GetCitizenDetails
import com.nic.mparivahan.Account.Model.ResendOtp
import com.nic.mparivahan.Account.Model.UserRegisterResult
import com.nic.mparivahan.Account.Model.otpRegistartionResult
import com.nic.mparivahan.Account.Repository.CreateAccountRepoistory
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.FcmTokenSession
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64


class VerifyMobileNumberUserRegisterViewModel constructor(private val repository: CreateAccountRepoistory) :
    ViewModel() {

    val otpverifyResult = MutableLiveData<otpRegistartionResult>()
    val errorMessage = MutableLiveData<String>()

    val userRegisterResult = MutableLiveData<UserRegisterResult>()
    val UserRegisterError = MutableLiveData<String>()

    val getresendotpResponse = MutableLiveData<ResendOtp>()
    val getresendotpError = MutableLiveData<String>()

    val getCitizenDetails_livedata = MutableLiveData<GetCitizenDetails>()
    val getCitizenDetails_error = MutableLiveData<String>()


    fun otpVerfication(
        otp: String, otpid: String, mobile_number: String,
        ctzDispName: String,
        ctzEmail: String,
        mpin: String,
        state: String, context: Context
    ) {

        var fcmTokenSession = FcmTokenSession(context)
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.otpVerifyRequestReg(
                otp,
                otpid,
                mobile_number,
                ctzDispName,
                ctzEmail,
                mpin,
                state,
                mId,
                fcmTokenSession.getDeviceToken()
            ).toString()
        )
        val res = repository.verifyOtpDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    // Log.e("GuruDev1-", res.toString())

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

                    // Log.e("GuruDev1-", decryptedString)
                    val gson = Gson()
                    val mOtpVerifyResult: otpRegistartionResult =
                        gson.fromJson(decryptedString.toString(), otpRegistartionResult::class.java)
                    otpverifyResult.postValue(mOtpVerifyResult)
                } catch (error: java.lang.Exception) {
                    errorMessage.postValue("error")
                    Log.d("OtpVerify_error+", error.localizedMessage)
                    Log.e("GuruDev1-Error", error.toString())

                    error.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }


    //register user -- >
    fun regiterUserResult(

        mobile_number: String,
        name: String,
        email: String,
        mpin: String,
        state: String
    ) {
//        Log.e(
//            "userRegisterRequest",
//            UtilityUserAccout.RequestForRegisterUser(mobile_number, name, email, mpin, state)
//                .toString()
//        )
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.RequestForRegisterUser(mobile_number, name, email, mpin, state)
                .toString()
        )

        val res = repository.regiterUser(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
//                    userRegisterResult.postValue(response?.body()!!)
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
                    //  Log.d("regiterUser_resp", decryptedString)
                    val gson = Gson()
                    val mUserRegisterResult: UserRegisterResult =
                        gson.fromJson(decryptedString.toString(), UserRegisterResult::class.java)
                    userRegisterResult.postValue(mUserRegisterResult)

                } catch (error: Exception) {
                    UserRegisterError.postValue("Error")
                    Log.d("regiterUser_error", error.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                UserRegisterError.postValue(t?.message)
            }
        })
    }


    // otp resend -->
    fun getOtpResend(smsId: String) {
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
                    //getresendotpResponse.postValue(response?.body()!!)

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
                    //   Log.d("OtpResend_resp", decryptedString)
                    val gson = Gson()
                    val mResendOtp: ResendOtp =
                        gson.fromJson(decryptedString.toString(), ResendOtp::class.java)
                    getresendotpResponse.postValue(mResendOtp)

                } catch (e: Exception) {
                    getresendotpError.postValue("Error")
                    Log.d("OtpResend_error", e.localizedMessage)
                    e.printStackTrace()

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getresendotpError.postValue(t?.message)
            }
        })
    }


    //get register user -- >
    fun getCitizendetails(mobile_no: String, context: Context) {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getCitizenDetailsRequestParam(mobile_no, mId).toString()
        )
        val res = repository.getUserDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
//                    getCitizenDetails_livedata.postValue(response?.body()!!)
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
                    //   Log.d("Cit_det_dec", decryptedString)
                    val gson = Gson()
                    val getCitizenDetails: GetCitizenDetails =
                        gson.fromJson(decryptedString.toString(), GetCitizenDetails::class.java)
                    getCitizenDetails_livedata.postValue(getCitizenDetails)

                } catch (ERROR: java.lang.Exception) {
                    getCitizenDetails_error.postValue("error")
                    Log.d("Cit_det_resp", ERROR.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getCitizenDetails_error.postValue(t?.toString())
            }
        })
    }


}

