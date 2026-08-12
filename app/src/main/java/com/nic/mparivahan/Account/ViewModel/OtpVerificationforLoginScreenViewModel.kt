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
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.RC.Model.GetVirtualDocDetails
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class OtpVerificationforLoginScreenViewModel constructor(private val repository: SignInRepository) :
    ViewModel() {

    val otpverifyResult = MutableLiveData<OtpVerifyResult>()
    val errorMessage = MutableLiveData<String>()
    val getUserDetails = MutableLiveData<GetCitizenDetails>()
    val citizenError = MutableLiveData<String>()

    val getresendotpResponse = MutableLiveData<ResendOtp>()
    val getresendotpError = MutableLiveData<String>()

    val getVirtualDocResult = MutableLiveData<GetVirtualDocDetails>()
    val getVirtualDocResultError = MutableLiveData<String>()

    val userLoginSuccessModel = MutableLiveData<UserLoginModel>()
    val userLoginErrorModel = MutableLiveData<String>()

    val userDocIsAvailability = MutableLiveData<Boolean>()



    /*
        val userLogoutSuccessModel = MutableLiveData<LogoutModle>()
        val userLogoutErrorModel = MutableLiveData<String>()
    */


    fun otpVerfication(otp: String, otpid: String) {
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
                    // Log.d("OtpVerify_resp", decryptedString)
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

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }




    fun getOtpResend(smsId: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getResendOtpRequest(smsId).toString()
        )
        val res = repository.getResendOtp(requestBody,  currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {
                try {
//                    getresendotpResponse.postValue(response?.body()!!)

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
                    //    Log.d("getOtpResend", decryptedString)
                    val gson = Gson()
                    val mResendOtp: ResendOtp =
                        gson.fromJson(decryptedString.toString(), ResendOtp::class.java)
                    getresendotpResponse.postValue(mResendOtp)

                } catch (error: Exception) {
                    getresendotpError.postValue("ERROR")
                    Log.d("getOtpResend", error.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getresendotpError.postValue(t?.message)
            }
        })
    }


    //FOR Getting the virtual doc details-->
    fun getVirtualRcDetails(citizenId: String,con:Context)
    {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var userSession = UserSessionManager(con)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getCitizenId(citizenId,mId,userSession.getMobileNo(),userSession.getCitizenToken()).toString()
        )
        val res = repository.getVirtualDocDetails(requestBody, currentTime)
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
                        }
                        else
                        {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    //    Log.d("VirtualRcDetails", decryptedString)
                    val gson = Gson()
                    val mGetVirtualDocDetails: GetVirtualDocDetails =
                        gson.fromJson(decryptedString.toString(), GetVirtualDocDetails::class.java)

                    getVirtualDocResult.postValue(mGetVirtualDocDetails)

                } catch (ERROR: Exception) {
                    Log.d("VirtualRcDetails-", ERROR.localizedMessage)
                    getVirtualDocResultError.postValue("error-->")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                //      Log.e("eRRO", t?.message.toString())
                getVirtualDocResultError.postValue(t?.toString())
            }
        })
    }
    /*
        Api After Login
     */
    fun getUserLogin(con: Context,mpin:String)
    {
        val mId = Settings.Secure.getString(con.contentResolver, Settings.Secure.ANDROID_ID)
        var currentTime: String = System.currentTimeMillis().toString()
        var userSession = UserSessionManager(con)
        var requestBody: RequestBody
        if(!mpin.isNullOrBlank())
        {
            requestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(), UtilityUserAccout.userLogin(userSession.getID(),userSession.getMobileNo(),mId,mpin,con).toString())

        }
        else
        {
            requestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(), UtilityUserAccout.userLogin(userSession.getID(),userSession.getMobileNo(),mId,userSession.getMpin(),con).toString())
        }

        val request = repository.getUserLoginDetails(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try
                {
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
                    val gson = Gson()
                    val mUserLoginModel: UserLoginModel =
                        gson.fromJson(decryptedString.toString(), UserLoginModel::class.java)
                    userLoginSuccessModel.postValue(mUserLoginModel)

                    mUserLoginModel.token?.let { userSession.saveCitizenToken(it) }

                } catch (ERROR: Exception) {
                    Log.d("VirtualRcDetails-", ERROR.localizedMessage)
                    userLoginErrorModel.postValue("error-->")
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                userLoginErrorModel.postValue("Error")
            }

        })
    }
    fun doValVirtualDoc(context: Context):Boolean
    {
        var status:Boolean = false
        GlobalScope.launch {

            status = dovalDoc(context)
        }
        return  status
    }

    suspend fun dovalDoc(context:Context):Boolean
    {
        val db = DatabaseHelper(context)
        if(db.getRCCount()>0)
        {
            return true
        }
        else
        {
            return   false
        }

        return false

    }

}
