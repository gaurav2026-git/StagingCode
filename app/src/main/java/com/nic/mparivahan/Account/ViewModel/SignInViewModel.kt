package com.nic.mparivahan.Account.ViewModel

import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.*
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.RC.Model.CitzValidDoc
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class SignInViewModel constructor(private val repository: SignInRepository) : ViewModel() {

    val getSendOtpResponse = MutableLiveData<SendOtpResult>()
    val errorMessage = MutableLiveData<String>()
    val getSendOtpResponseforforgotMpin = MutableLiveData<SendOtpResult>()
    val adR = MutableLiveData<SendOtpResult>()

    val errorMessageforMpin = MutableLiveData<String>()
    val getCitizenDetails_livedata = MutableLiveData<GetCitizenDetails>()
    val getCitizenDetails_error = MutableLiveData<String>()
    val getCitizenDetailsForgot_livedata = MutableLiveData<GetCitizenDetails>()
    val getCitizenDetailsForgot_error = MutableLiveData<String>()
    val getCitizenDetailsForOTPlivedata = MutableLiveData<GetCitizenDetails>()
    val getCitizenDetailsForOTPerror = MutableLiveData<String>()
    val userLogoutSuccessModel = MutableLiveData<LogoutModle>()
    val userLogoutErrorModel = MutableLiveData<String>()

    val getSendOTPRes = MutableLiveData<SendOtpResult>()
    val getOTPSendResERROE = MutableLiveData<String>()

    val otpverifyResult = MutableLiveData<OtpVerifyResult>()
    val errMessResult = MutableLiveData<String>()
    val otpDocverifyResult = MutableLiveData<CitzValidDoc>()
    val errDocMessResult = MutableLiveData<String>()


    val resendotpResponse = MutableLiveData<ResendOtp>()
    val resendotpError = MutableLiveData<String>()

    val mPopUpResponse = MutableLiveData<PopUpResponse>()
    val mError = MutableLiveData<String>()

    fun getSendOtpResult(mobile_no: String) {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getRequestParamSendOtpforLogin(mobile_no).toString()
        )

        val res = repository.getSendOtpRes(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    //  Log.d("DecRes-", decryptedString)
                    val gson = Gson()
                    val sendOtpResult: SendOtpResult =
                        gson.fromJson(decryptedString.toString(), SendOtpResult::class.java)
                    getSendOtpResponse.postValue(sendOtpResult)

                } catch (e: Exception) {
                    errorMessage.postValue("Error")
                    Log.d("DecRes+", e.localizedMessage)

                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

    fun getSendOtpResultforForgotMpin(mobile_no: String, context: Context) {
        var currentTime: String = System.currentTimeMillis().toString()
        var session = UserSessionManager(context)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getCitzDetailsForgot(mobile_no, session.getID()).toString()
        )
        val res = repository.getSendOtpRes(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    val sendOtpResult: SendOtpResult =
                        gson.fromJson(decryptedString.toString(), SendOtpResult::class.java)

                    getSendOtpResponseforforgotMpin.postValue(sendOtpResult)

                } catch (e: Exception) {
                    errorMessageforMpin.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessageforMpin.postValue(t?.message)
            }
        })
    }


    fun sendFM(mobile_no: String, context: Context, event: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        var session = UserSessionManager(context)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getCitzDetailsForgotN(mobile_no, event).toString()
        )
        val res = repository.getSendOtpRes(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    val sendOtpResult: SendOtpResult =
                        gson.fromJson(decryptedString.toString(), SendOtpResult::class.java)
                    getSendOtpResponseforforgotMpin.postValue(sendOtpResult)
                } catch (e: Exception) {
                    errorMessageforMpin.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessageforMpin.postValue(t?.message)
            }
        })
    }


    //for account --
    fun ad(mobile_no: String, id: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getAdReq(mobile_no, id).toString()
        )
        val res = repository.getSendOtpRes(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    // Log.d("DecRes-", decryptedString)
                    val gson = Gson()
                    val sendOtpResult: SendOtpResult =
                        gson.fromJson(decryptedString.toString(), SendOtpResult::class.java)
                    adR.postValue(sendOtpResult)
                } catch (e: Exception) {
                    errorMessageforMpin.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessageforMpin.postValue(t?.message)
            }
        })
    }


    fun getSendOtpForChangeMpin(mobile_no: String, id: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getReqChangeMpin(mobile_no, id).toString()
        )
        val res = repository.getSendOtpRes(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                //    SendOtpResult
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
                    // Log.d("DecRes-", decryptedString)
                    val gson = Gson()
                    val sendOtpResult: SendOtpResult =
                        gson.fromJson(decryptedString.toString(), SendOtpResult::class.java)

                    getSendOtpResponseforforgotMpin.postValue(sendOtpResult)

                } catch (e: Exception) {

                    errorMessageforMpin.postValue("Error")

                }


            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessageforMpin.postValue(t?.message)
            }
        })
    }


    //validate for forgot -->
    fun getCitizendetailsforfogot(mobile_no: String, context: Context) {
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
                    val getCitizenDetails: GetCitizenDetails =
                        gson.fromJson(decryptedString.toString(), GetCitizenDetails::class.java)

                    getCitizenDetailsForgot_livedata.postValue(getCitizenDetails)

                } catch (e: Exception) {
                    getCitizenDetailsForgot_error.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getCitizenDetailsForgot_error.postValue(t?.toString())
            }
        })
    }


    fun getCitizendetailsForOtp(mobile_no: String, context: Context) {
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
                    if (response?.isSuccessful == true) {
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
                        // Log.e("DecRes-", decryptedString)
                        val gson = Gson()
                        val getCitizenDetails: GetCitizenDetails =
                            gson.fromJson(decryptedString.toString(), GetCitizenDetails::class.java)
                        getCitizenDetailsForOTPlivedata.postValue(getCitizenDetails)

                    } else {

                        val res = response?.errorBody().toString()
                        ///  Log.e("rES", res)
                    }

                } catch (e: Exception) {
                    getCitizenDetailsForOTPerror.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getCitizenDetailsForOTPerror.postValue(t?.toString())
            }
        })
    }

    //send otp for rc validate--
    fun sendOtpForRCVerify(context: Context, mobile_no: String, type: Int) {
        var session = UserSessionManager(context)
        var currentTime: String = System.currentTimeMillis().toString()
        var mobileNo = " "
        if (type == 1) {
            mobileNo = mobile_no
        } else {
            mobileNo = session.getMobileNo()
        }
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.reqParamForValidRC(mobileNo, session.getID()).toString()
        )
        val res = repository.getSendOtpRes(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    val sendOtpResult: SendOtpResult =
                        gson.fromJson(decryptedString.toString(), SendOtpResult::class.java)

                    getSendOTPRes.postValue(sendOtpResult)

                } catch (e: Exception) {

                    getOTPSendResERROE.postValue("Error")

                }


            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getOTPSendResERROE.postValue(t?.message)
            }
        })
    }


    fun getUserLogout(objectValue: JSONObject) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), objectValue.toString()
        )
        val request = repository.getUserLogout(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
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
                    val mLogoutModle: LogoutModle =
                        gson.fromJson(decryptedString.toString(), LogoutModle::class.java)

                    userLogoutSuccessModel.postValue(mLogoutModle)

                } catch (e: Exception) {
                    e.printStackTrace()
                    userLogoutErrorModel.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                userLogoutErrorModel.postValue("Error")
            }

        })
    }


    fun otpVerifValidRC(
        otp: String,
        otpid: String,
        rc: String,
        docType: String,
        dob: String,
        context: Context
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var userSessionManager = UserSessionManager(context)

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.otpVerifyRequestForDoc(
                otp,
                otpid,
                mId,
                userSessionManager.getMobileNo(),
                userSessionManager.getCitizenToken(),
                rc,
                userSessionManager.getID(),
                docType,
                dob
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
                    val mOtpVerifyResult: CitzValidDoc =
                        gson.fromJson(decryptedString.toString(), CitzValidDoc::class.java)
                    otpDocverifyResult.postValue(mOtpVerifyResult)

                } catch (ERROR: Exception) {
                    Log.e("ERROR", ERROR.printStackTrace().toString())
                    errDocMessResult.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errDocMessResult.postValue(t?.message)
            }
        })
    }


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
                    val mResendOtp: ResendOtp =
                        gson.fromJson(decryptedString.toString(), ResendOtp::class.java)
                    resendotpResponse.postValue(mResendOtp)

                } catch (error: Exception) {
                    resendotpError.postValue("ERROR")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                resendotpError.postValue(t?.message)
            }
        })
    }

    fun getInformation(isActive: Boolean) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.infoRequest(isActive).toString()
        )
        val res = repository.getNotification(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                    val mValue: PopUpResponse =
                        gson.fromJson(decryptedString, PopUpResponse::class.java)
                    mPopUpResponse.postValue(mValue)
                    Log.d("getPopupMessage_dec", decryptedString)

                } catch (error: Exception) {
                    mError.postValue("ERROR")
                    Log.d("getPopupMessage_err", "ERROR")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mError.postValue(t?.message)
                Log.d("getPopupMessage_err0", "ERROR-----")
            }
        })
    }


}
