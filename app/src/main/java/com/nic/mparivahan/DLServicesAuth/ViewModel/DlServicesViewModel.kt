package com.nic.mparivahan.DLServicesAuth.ViewModel


import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.OtpVerifyResult
import com.nic.mparivahan.Account.Model.ResendOtp
import com.nic.mparivahan.Account.Model.SendOtpResult
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DLServicesAuth.Model.CustomState.CustomState
import com.nic.mparivahan.DLServicesAuth.Model.DLResWithODob
import com.nic.mparivahan.DLServicesAuth.Model.Eligible.DLEligibleMasterData
import com.nic.mparivahan.DLServicesAuth.Model.GetCurrentRTO.CurrentRTO
import com.nic.mparivahan.DLServicesAuth.Model.RTO.DlLastRtoDetailsDto
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.SarathiApiConstants
import com.nic.mparivahan.Dl.DlUtils.DlUtilFields
import com.nic.mparivahan.Dl.Model.DLServiceResponseModleV1
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.dlservices.sarathiStateApi.SarathiStatePojo
import com.nic.mparivahan.dlservices.utilities.DlServicesUtilFields
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64


class DlServicesViewModel constructor(private val repository: DlServicesRepository) : ViewModel() {

    val errorMessage = MutableLiveData<String>()
    val getSendOtpResponse = MutableLiveData<SendOtpResult>()

    val getresendotpResponse = MutableLiveData<ResendOtp>()
    val getresendotpError = MutableLiveData<String>()

    val otpverifyResult = MutableLiveData<OtpVerifyResult>()
    val dlservice = MutableLiveData<DLEligibleMasterData.DlservicesValidationdto>()

    val dlRto = MutableLiveData<DlLastRtoDetailsDto>()
    val dlRtoerror = MutableLiveData<String>()

    val dlService_Livedata = MutableLiveData<DLServiceResponseModleV1>()
    val dlService_LivedataError = MutableLiveData<String>()

    val dlserviceError = MutableLiveData<String>()

    val dlSerWithODob = MutableLiveData<DLResWithODob>()
    val dlService_WithOutdataError = MutableLiveData<String>()

    /*    val mCurrentStateSarathi = MutableLiveData<CurrentStateSarathi>()
        val mErrorCurrentStateSarathi = MutableLiveData<String>()*/

    val mCurrentStateSarathi = MutableLiveData<SarathiStatePojo>()
    val mErrorCurrentStateSarathi = MutableLiveData<String>()

    val mCurrentRTO = MutableLiveData<CurrentRTO>()
    val mErrorCurrentRTO = MutableLiveData<String>()

    val mmState = MutableLiveData<CustomState>()
    val mmStateError = MutableLiveData<String>()

    fun getCurrentState(context: Context) {
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.getCurrentStateNew().toString()
        )
        val res = repository.getCurrentState(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

//                    ApiMonitorLog.SaveAPIMonitoringLogs(context,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.stateMast,
//                        response!!.code().toString(),response.message().toString())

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
                    Log.d("mCurrentStateSarathi", decryptedString)
                    val gson = Gson()
                    val mmCurrentStateSarathi: SarathiStatePojo =
                        gson.fromJson(
                            decryptedString.toString(),
                            SarathiStatePojo::class.java
                        )
                    mCurrentStateSarathi.postValue(mmCurrentStateSarathi)

                } catch (e: Exception) {
                    mErrorCurrentStateSarathi.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mErrorCurrentStateSarathi.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.stateMast,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        })
    }

    fun getCurrentRTO(context: Context, rto: String) {
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.getCurrentRTO(rto).toString()
        )
        val res = repository.getCurrentRTO(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
//                    ApiMonitorLog.SaveAPIMonitoringLogs(context,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.rtos,
//                        response!!.code().toString(),response.message().toString())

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
                    //       Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mmCurrentRTO: CurrentRTO =
                        gson.fromJson(
                            decryptedString.toString(),
                            CurrentRTO::class.java
                        )

                    mCurrentRTO.postValue(mmCurrentRTO)

                } catch (e: Exception) {
                    mErrorCurrentRTO.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mErrorCurrentRTO.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.rtos,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        })
    }

    fun getDlDetailsServiceV1(context: Context, dl: String?, dob: String) {

        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(context)
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlUtilFields.getRequestParamV1(dl, dob, context, mId, UserSessionManager.getMobileNo())
                .toString()
        )
        val response = repository.getDlDetails_new(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

//                    ApiMonitorLog.SaveAPIMonitoringLogs(context,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.getDLLicence,
//                        response!!.code().toString(),response.message().toString())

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
                    val maxLogSize = 1000
                    for (i in 0..decryptedString.length / maxLogSize) {
                        val start = i * maxLogSize
                        var end = (i + 1) * maxLogSize
                        end = if (end > decryptedString.length) decryptedString.length else end
                        Log.v("TAG_ADD", decryptedString.substring(start, end))
                    }
                    val gson = Gson()
                    val mDLServiceResponseModleV1: DLServiceResponseModleV1 =
                        gson.fromJson(
                            decryptedString.toString(),
                            DLServiceResponseModleV1::class.java
                        )

                    dlService_Livedata.postValue(mDLServiceResponseModleV1)
                } catch (erro: Exception) {
                    erro.printStackTrace()
                    dlService_LivedataError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                dlService_LivedataError.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getDLLicence,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }
        })
    }

    fun getSendOtpResult(context: Context, mobile_no: String, smsId: String) {

        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.sendOtp(mobile_no, smsId).toString()
        )

        val res = repository.getSendOtpRes(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

//                    ApiMonitorLog.SaveAPIMonitoringLogs(context,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.sendSMSAlerts,
//                        response!!.code().toString(),response.message().toString())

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
                    //   Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mRequest: SendOtpResult =
                        gson.fromJson(
                            decryptedString.toString(),
                            SendOtpResult::class.java
                        )
                    getSendOtpResponse.postValue(mRequest)
                } catch (ERROR: java.lang.Exception) {
                    errorMessage.postValue("error")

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

    fun getOtpResend(context: Context, smsId: String) {
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.getResendOtpRequest(smsId).toString()
        )
        val res = repository.getResendOtp(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {

                    //                   ApiMonitorLog.SaveAPIMonitoringLogs(context,
                    //                       Contstant.SARTHI_SERVICE, SarathiApiConstants.reSendSMSAlerts,
                    //                       response!!.code().toString(),response.message().toString())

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
                    //      Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mRequest: ResendOtp =
                        gson.fromJson(
                            decryptedString.toString(),
                            ResendOtp::class.java
                        )
                    getresendotpResponse.postValue(mRequest)
                } catch (ERROR: java.lang.Exception) {
                    errorMessage.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.reSendSMSAlerts,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
                getresendotpError.postValue(t?.message)
            }
        })
    }

    fun otpVerfication(context: Context, otp: String, otpid: String) {
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.otpVerifyRequest(otp, otpid).toString()
        )
        val res = repository.verifyOtpDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
//                    ApiMonitorLog.SaveAPIMonitoringLogs(context,
//                        Contstant.SARTHI_SERVICE, SarathiApiConstants.verifySMSOtp,
//                        response!!.code().toString(),response.message().toString())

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
                    //    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mOtpVerifyResult: OtpVerifyResult =
                        gson.fromJson(
                            decryptedString.toString(),
                            OtpVerifyResult::class.java
                        )

                    otpverifyResult.postValue(mOtpVerifyResult)
                } catch (error: Error) {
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

    fun dlEligibleRequest(
        context: Context,
        dlnumber: String,
        dob: String,
        rto: String,
        random_key: String
    ) {
        val currentTime = System.currentTimeMillis().toString()

//        val randam_key2: Int = getRandomIntegerBetweenRange(9999.0, 99999.0)
//        val random_key: String = generate_random_key(randam_key2).toString().trim()
//        Log.e("random_key1", random_key.toString())
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.dlEligibleRequest(dlnumber, dob, rto, random_key)
                .toString().trim()
        )
        val res = repository.getDLEligibleReuest(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    val res = response?.body()
                    if (res.toString().isNotEmpty()) {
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
                        Log.d("dlEligibleRequest", decryptedString)
                        val gson = Gson()
                        val mRequest: DLEligibleMasterData.DlservicesValidationdto =
                            gson.fromJson(
                                decryptedString.toString(),
                                DLEligibleMasterData.DlservicesValidationdto::class.java
                            )

                        dlservice.postValue(mRequest)

                    }
                } catch (error: Error) {
                    dlserviceError.postValue("Error")

                }
            }

            override fun onFailure(
                call: Call<SecurityModle>?,
                t: Throwable?
            ) {
                dlserviceError.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getDLdetForGivenDLNumber,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }

        })
    }

    fun getLastEndorsedRTO(context: Context, dlNumber: String, dob: String) {
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
//            DlServicesUtilFields.getLastEndorsedRTORequest(dlNumber, dob, random_key, randam_key1)
            DlServicesUtilFields.getLastEndorsedRTORequest(dlNumber, dob)
                .toString()
        )
        val res = repository.getLastEndorsedRTO(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    if (response != null) {
                        try {
                            /*
                                                        val random_server_key: String = Decript_body(response?.body()?.param.toString(), random_key.toString()).toString()
                                                        val response_string: String = AES.decrypt(response?.body()?.responseBody.toString(), random_server_key)
                                                        val gson = Gson()
                                                        val student: RTOMain = gson.fromJson(response_string, RTOMain::class.java)
                            */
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
                            //          Log.d("ResponseDec", decryptedString)
                            val gson = Gson()
                            val mDlLastRtoDetailsDto: DlLastRtoDetailsDto =
                                gson.fromJson(
                                    decryptedString.toString(),
                                    DlLastRtoDetailsDto::class.java
                                )

                            dlRto.postValue(mDlLastRtoDetailsDto)

                        } catch (e: Exception) {
                            /* val res = response?.body()
                             var decryptedString: String =
                                     if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                         SecurityNexGen.decryptWithAES(
                                                 currentTime,
                                                 String(Base64.getDecoder().decode(res?.data))
                                         ).toString()
                                     } else {
                                         SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                                     }*/
                            //       Log.d("ResponseDec", decryptedString)
                            dlRtoerror.postValue("error")
                        }
                    }
                } catch (error: Error) {
                    dlRtoerror.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                dlRtoerror.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE,
                    SarathiApiConstants.getDLLastEndRTODetForGivenDLNumber,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }

        })
    }

    fun getCustomStateVM(context: Context, stateCode: String) {
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.getCustomStateReq(stateCode).toString()
        )
        val res = repository.customStateRepo(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    if (response != null) {
                        try {

                            //                           ApiMonitorLog.SaveAPIMonitoringLogs(context,
                            //                               Contstant.SARTHI_SERVICE, SarathiApiConstants.getS4customstDet,
                            //                               response!!.code().toString(),response.message().toString())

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
                            Log.d("customStateResp", decryptedString)
                            val gson = Gson()
                            val mCustomState: CustomState =
                                gson.fromJson(
                                    decryptedString.toString(),
                                    CustomState::class.java
                                )

                            mmState.postValue(mCustomState)

                        } catch (e: Exception) {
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
                            Log.d("ResponseDec", decryptedString)
                            dlRtoerror.postValue(decryptedString)
                        }
                    }
                } catch (error: Error) {
                    dlRtoerror.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                dlRtoerror.postValue(t?.message)
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    Contstant.SARTHI_SERVICE, SarathiApiConstants.getS4customstDet,
                    Contstant.SessionTimeOut,
                    Contstant.SessionTimeOutMessage
                )
            }

        })
    }
}

