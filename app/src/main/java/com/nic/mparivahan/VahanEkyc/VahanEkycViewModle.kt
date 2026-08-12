package com.nic.mparivahan.VahanEkyc

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.Contstant.Companion.SessionTimeOut
import com.nic.mparivahan.Conts.Contstant.Companion.SessionTimeOutMessage
import com.nic.mparivahan.Conts.Contstant.Companion.VAHAN_SERVICE
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanEkyc.Wrapper.EkycModel.eKycRequest
import com.nic.mparivahan.VahanEkyc.Wrapper.EkycModel.eKycResponse
import com.nic.mparivahan.VahanEkyc.Wrapper.EkycResponse.EkycVerifyResponse
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.eAadhaar.Cryptographybean
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class VahanEkycViewModle constructor(private val repository: VahanEkycRespository) : ViewModel() {


    val ekycWrapperResponse = MutableLiveData<eKycResponse>()
    val ekycWrapperResponseError = MutableLiveData<String>()

    val ekycVerifyRes = MutableLiveData<EkycVerifyResponse>()
    val ekycVerifyResError = MutableLiveData<String>()


    val ekycWrapperResponseSarathi = MutableLiveData<eKycResponse>()
    val ekycWrapperResponseErrorSarathi = MutableLiveData<String>()

    val ekycVerifyResSarathi = MutableLiveData<EkycVerifyResponse>()
    val ekycVerifyResErrorSarathi = MutableLiveData<String>()


    // vahan aadhaar request -->
    fun otpGenerateRequest(
        context: Context,
        aadhaar_no: String,
        rc_number: String,
        rcdetails: NrvDetails,
        type: String,
        purposeCode: String
    ) {
        val purlist = ArrayList<String>()
        purlist.add(purposeCode)
        val ekyc: eKycRequest = if (!type.equals("A", true)) {
            eKycRequest(
                "",
                type,
                rcdetails.rc_chasi_no.toString(),
                "yes",
                "",
                "",
                "",
                true,
                purlist,
                rc_number,
                rcdetails.state_cd.toString(),
                "",
                "",
                Cryptographybean.encrypt(aadhaar_no).toString()
            )
        } else {
            eKycRequest(
                Cryptographybean.encrypt(aadhaar_no).toString(),
                type,
                rcdetails.rc_chasi_no.toString(),
                "yes",
                "",
                "",
                "",
                true,
                purlist,
                rc_number,
                rcdetails.state_cd.toString(),
                "",
                "",
                ""
            )
        }
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.eKycRequest(ekyc)
        )
        val res = repository.ekycRequest(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "generateOtp",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    Log.d("Ekyc Dec", decryptedString)
                    val gson = Gson()
                    val eKycResponse: eKycResponse =
                        gson.fromJson(decryptedString, eKycResponse::class.java)
                    ekycWrapperResponse.postValue(eKycResponse!!)
                } catch (ERROR: Exception) {
                    ekycWrapperResponseError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "generateOtp", SessionTimeOut,
                    SessionTimeOutMessage
                )
                ekycWrapperResponseError.postValue(t?.message)
            }
        })
    }

    //verify otp -->
    fun verifyOtpRequest(
        context: Context,
        aadhaar_no: String,
        rc_number: String,
        rcdetails: NrvDetails,
        type: String,
        purposeCode: String,
        otp: String,
        tran_no: String
    ) {
        val purlist = ArrayList<String>()
        purlist.add(purposeCode)

        val ekyc = if (!type.equals("A", true)) {
            eKycRequest(
                "",
                type,
                rcdetails.rc_chasi_no.toString(),
                "yes",
                "",
                "",
                otp,
                true,
                purlist,
                rc_number,
                rcdetails.state_cd.toString(),
                tran_no,
                "",
                Cryptographybean.encrypt(aadhaar_no).toString()
            )
        } else {
            eKycRequest(
                Cryptographybean.encrypt(aadhaar_no).toString(),
                type,
                rcdetails.rc_chasi_no.toString(),
                "yes",
                "",
                "",
                otp,
                true,
                purlist,
                rc_number,
                rcdetails.state_cd.toString(),
                tran_no,
                "",
                ""
            )
        }
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.eKycRequest(ekyc).toString()
        )
        val res = repository.ekycVerifyOtp(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "verifyOtp",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val eKycResponse: EkycVerifyResponse =
                        gson.fromJson(decryptedString, EkycVerifyResponse::class.java)
                    ekycVerifyRes.postValue(eKycResponse!!)
                } catch (ERROR: Exception) {
                    ekycVerifyResError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "verifyOtp", SessionTimeOut,
                    SessionTimeOutMessage
                )
                ekycVerifyResError.postValue(t?.message)
            }
        })
    }

    fun otpGenerateRequestv1(
        context: Context,
        aadhaar_no: String,
        rc_number: String,
        chassiNO: String,
        type: String,
        purposeCode: String,
        stateCd: String
    ) {

        val session = UserSessionManager(context)

        val purlist = ArrayList<String>()
        purlist.add(purposeCode)
        val ekyc: eKycRequest = if (!type.equals("A", true)) {
            eKycRequest(
                "",
                type,
                chassiNO,
                "yes",
                "",
                "",
                "",
                true,
                purlist,
                rc_number,
                stateCd,
                "",
                session.getID(),
                Cryptographybean.encrypt(aadhaar_no).toString()
            )
        } else {
            eKycRequest(
                Cryptographybean.encrypt(aadhaar_no).toString(),
                type,
                chassiNO,
                "yes",
                "",
                "",
                "",
                true,
                purlist,
                rc_number,
                stateCd,
                "",
                session.getID(),
                ""
            )
        }
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.eKycRequest(ekyc)
        )
        val res = repository.ekycRequest(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "generateOtp",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    Log.d("Ekyc Dec", decryptedString)
                    val gson = Gson()
                    val eKycResponse: eKycResponse =
                        gson.fromJson(decryptedString, eKycResponse::class.java)
                    ekycWrapperResponse.postValue(eKycResponse!!)
                } catch (ERROR: Exception) {
                    ekycWrapperResponseError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "generateOtp", SessionTimeOut,
                    SessionTimeOutMessage
                )
                ekycWrapperResponseError.postValue(t?.message)
            }
        })
    }


    fun verifyOtpRequestV1(
        context: Context,
        aadhaar_no: String,
        rc_number: String,
        chassiNO: String,
        type: String,
        purposeCode: String,
        otp: String,
        tran_no: String,
        stateCode: String
    ) {
        val purlist = ArrayList<String>()
        purlist.add(purposeCode)

        val ekyc = if (!type.equals("A", true)) {
            eKycRequest(
                "", type, chassiNO, "yes", "", "", otp, true, purlist,
                rc_number, stateCode, tran_no, "", Cryptographybean.encrypt(aadhaar_no).toString()
            )
        } else {
            eKycRequest(
                Cryptographybean.encrypt(aadhaar_no).toString(),
                type,
                chassiNO,
                "yes",
                "",
                "",
                otp,
                true,
                purlist,
                rc_number,
                stateCode,
                tran_no,
                "",
                ""
            )
        }
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.eKycRequest(ekyc).toString()
        )
        val res = repository.ekycVerifyOtp(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "verifyOtp",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val eKycResponse: EkycVerifyResponse =
                        gson.fromJson(decryptedString, EkycVerifyResponse::class.java)
                    ekycVerifyRes.postValue(eKycResponse)
                } catch (ERROR: Exception) {
                    ekycVerifyResError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "verifyOtp", SessionTimeOut,
                    SessionTimeOutMessage
                )
                ekycVerifyResError.postValue(t?.message)
            }
        })
    }


}
