package com.nic.mparivahan.Account.ViewModel

import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.GetCitizenDetails
import com.nic.mparivahan.Account.Model.SendOtpResult
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.Account.Repository.CreateAccountRepoistory
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class CreateAccountViewModel constructor(private val repository: CreateAccountRepoistory) :
    ViewModel() {

    val getSendOtpResponse = MutableLiveData<SendOtpResult>()
    val errorMessage = MutableLiveData<String>()

    val getCitizenDetails_livedata = MutableLiveData<GetCitizenDetails>()
    val getCitizenDetails_error = MutableLiveData<String>()

    val StateMaster = MutableLiveData<StateMaster>()
    val StateMaster_Error = MutableLiveData<String>()

    val getCitizenDetailsReg_livedata = MutableLiveData<GetCitizenDetails>()
    val getCitizenDetailsReg_error = MutableLiveData<String>()


    fun getSendOtpResult(mobile_no: String,id:Int) {
        //  Log.e("SendOtp", UtilityUserAccout.getRequestParamSendOtp(mobile_no).toString())

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getRequestParamSendOtp(mobile_no,id).toString())
        val res = repository.getSendOtpRes(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try
                {
//                    getSendOtpResponse.postValue(response?.body()!!)
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                        {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))).toString()
                        }
                        else
                        {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    // Log.e("DecRes-", decryptedString)
                    val gson = Gson()
                    val sendOtpResult: SendOtpResult =
                        gson.fromJson(decryptedString.toString(), SendOtpResult::class.java)
                    getSendOtpResponse.postValue(sendOtpResult)
                } catch (ERROR: Exception) {
                    errorMessage.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }


    fun getCitizendetails(mobile_no: String,context: Context) {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getCitizenDetailsRequestParam(mobile_no,mId).toString()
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
                    //  Log.d("Cit_det_dec", decryptedString)
                    val gson = Gson()
                    val getCitizenDetails: GetCitizenDetails =
                        gson.fromJson(decryptedString.toString(), GetCitizenDetails::class.java)
                    getCitizenDetails_livedata.postValue(getCitizenDetails)

                } catch (ERROR: Exception) {
                    getCitizenDetails_error.postValue("error")
                    // Log.d("Cit_det_resp", ERROR.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getCitizenDetails_error.postValue(t?.toString())
            }
        })
    }


    //getStateMasterList
    fun getStateMaster() {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getRequestForGetState().toString()
        )

        val res = repository.getStateMasterList(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                        {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    val gson = Gson()
                    val mStateMaster: StateMaster =
                        gson.fromJson(
                            decryptedString.toString(),
                            com.nic.mparivahan.Account.Model.StateMaster::class.java)
                    StateMaster.postValue(mStateMaster)
                }
                catch (ERROR: Exception)
                {
                    StateMaster_Error.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                StateMaster_Error.postValue(t?.toString())
            }
        })
    }



    fun getStateMasterForSignUp() {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getReqForSignUp().toString())
        val res = repository.getStateMasterList(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try
                {
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O)
                        {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    // Log.d("state-", decryptedString)
                    val gson = Gson()
                    val mStateMaster: StateMaster =
                        gson.fromJson(
                            decryptedString.toString(),
                            com.nic.mparivahan.Account.Model.StateMaster::class.java
                        )

                    StateMaster.postValue(mStateMaster)

                } catch (ERROR: Exception) {
                    //    Log.d("state_error", ERROR.localizedMessage)
                    StateMaster_Error.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                StateMaster_Error.postValue(t?.toString())
            }
        })
    }







    //get the details citizen details--
    fun getCitizendetailsReg(mobile_no: String,context: Context)
    {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getCitizenDetailsRequestParam(mobile_no,mId).toString()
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
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    // Log.d("Cit_det_dec", decryptedString)
                    val gson = Gson()
                    val getCitizenDetails: GetCitizenDetails =
                        gson.fromJson(decryptedString.toString(), GetCitizenDetails::class.java)
                    getCitizenDetailsReg_livedata.postValue(getCitizenDetails)

                } catch (ERROR: Exception) {
                    getCitizenDetailsReg_error.postValue("error")
                    //   Log.d("Cit_det_resp", ERROR.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getCitizenDetailsReg_error.postValue(t?.toString())
            }
        })
    }
}