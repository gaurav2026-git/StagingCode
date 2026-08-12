package com.nic.mparivahan.VahanServices.VahanViewModel

import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.nic.mparivahan.Account.Model.GetCitizenDetails
import com.nic.mparivahan.Account.Model.SendOtpResult
import com.nic.mparivahan.Conts.Contstant.Companion.NextGen_SERVICE
import com.nic.mparivahan.Conts.Contstant.Companion.SessionTimeOut
import com.nic.mparivahan.Conts.Contstant.Companion.SessionTimeOutMessage
import com.nic.mparivahan.Conts.Contstant.Companion.VAHAN_SERVICE
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.VahanServices.VahanModel.OwnerDetailPuccPermit
import com.nic.mparivahan.VahanServices.VahanModel.VahanOwnerDetails
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class VahanViewM constructor(private val repository: VahanRepository) : ViewModel() {

    val getSendOtpResponse = MutableLiveData<SendOtpResult>()
    val errorMessage = MutableLiveData<String>()

    val getCitizenDetails_livedata = MutableLiveData<GetCitizenDetails>()
    val getCitizenDetails_error = MutableLiveData<String>()

    //Need to Comment on Production --
    var rclist = MutableLiveData<OwnerDetailPuccPermit>()
    var rcListError = MutableLiveData<String>()




    //Need to UnComment on Live --
    //  var rclist = MutableLiveData<RcModelsDet>()
    //  var rcListError = MutableLiveData<String>()

    fun getSendOtpResult(context:Context,mobile_no: String, record_id: String)
    {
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
                try
                {
                    ApiMonitorLog.SaveAPIMonitoringLogs(context,NextGen_SERVICE,"sendSMSAlerts",response?.code().toString(),response?.message().toString())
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
                    val sendOtpResult: SendOtpResult =
                        gson.fromJson(decryptedString.toString(), SendOtpResult::class.java)
                    getSendOtpResponse.postValue(sendOtpResult)

                } catch (e: Exception) {
                    Log.d("SendOtp-", e.localizedMessage)
                    errorMessage.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {

                ApiMonitorLog.SaveAPIMonitoringLogs(context,NextGen_SERVICE,"sendSMSAlerts",SessionTimeOut,
                    SessionTimeOutMessage)
                errorMessage.postValue(t?.message)
            }
        })
    }

    //get rc details
    // need to comment on Live -->

    fun getRcDetails(context: Context,rc: String, state_code: String, pcode: String,chassi_no: String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(context)
        val requestBody: RequestBody = RequestBody.create("application/json".toMediaTypeOrNull(), VUtility.getRcRes(rc,state_code,UserSessionManager.getID(),mId,UserSessionManager.getMobileNo(),UserSessionManager.getCitizenToken(),chassi_no,pcode).toString())
        val response = repository.getRcValues(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?)
            {
                try
                {
                    ApiMonitorLog.SaveAPIMonitoringLogs(context,VAHAN_SERVICE,"ownerinformationforinsurancepuccpermit",response?.code().toString(),response?.message().toString())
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
                    if(response?.code()==200)
                    {
                        var jsonObject = JSONObject(decryptedString)
                        if(jsonObject.has("errorDesc"))
                        {
                            rcListError.postValue(jsonObject.getString("errorDesc").toString())
                        }
                        else
                        {
                            var resultJson = jsonObject.getJSONObject("data")
                            val gson = GsonBuilder().create()
                            val res1: OwnerDetailPuccPermit = gson.fromJson(resultJson.toString(), OwnerDetailPuccPermit::class.java)
                            rclist.postValue(res1)
                        }

                    }
                    else if(response?.code()==400)
                    {
                        var jsonObject = JSONObject(decryptedString)
                        if(jsonObject.has("errorDesc"))
                        {
                            rcListError.postValue(jsonObject.getString("errorDesc").toString())
                        }
                        else
                        {

                            rcListError.postValue("error")
                        }
                    }
                    else
                    {
                        val gson = GsonBuilder().create()
                        val res1: OwnerDetailPuccPermit = gson.fromJson(decryptedString, OwnerDetailPuccPermit::class.java)
                        rclist.postValue(res1)
                    }
                }
                catch (e: Exception)
                {
                    e.printStackTrace()
                    rcListError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(context,VAHAN_SERVICE,"ownerinformationforinsurancepuccpermit",SessionTimeOut,"Connection time out")
                rcListError.postValue(t?.message)
            }
        })
    }


/*    fun getRcDetails(rc: String, state_code: String, pcode: String) {
        val response = repository.getRcValues(rc, state_code, pcode)
        response.enqueue(object : Callback<VahanOwnerDetails> {
            override fun onResponse(
                call: Call<VahanOwnerDetails>?,
                response: Response<VahanOwnerDetails>?
            ) {
                try {
                    rclist.postValue(response?.body()!!)

                } catch (e: Exception) {
                    errorMessage.postValue("error")

                }

            }

            override fun onFailure(call: Call<VahanOwnerDetails>?, t: Throwable?) {
                errorMessage.postValue(t?.message)

            }
        })
    }*/

// for --- >


//Need to UnComment on Live
//        fun getRcDetails(mString : String)
//        {
//            val requestBody: RequestBody = RequestBody.create(
            //"application/json".toMediaTypeOrNull(), VUtility.getRequestParamForRc(mString).toString())
//            val response = repository.getRcValues(requestBody)
//
//            response.enqueue(object : Callback<RcModelsDet>{
//                override fun onResponse(call: Call<RcModelsDet>?, response: Response<RcModelsDet>?) {
//                    try {
//                        rclist.postValue(response?.body()!!)
//
//                    }
//                    catch (e:Exception)
//                    {
//                        errorMessage.postValue("error")
//
//                    }
//
//                }
//
//                override fun onFailure(call: Call<RcModelsDet>?, t: Throwable?) {
//                    errorMessage.postValue(t?.message)
//
//                }
//            })
//        }


}
