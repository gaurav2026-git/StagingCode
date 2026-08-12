package com.nic.mparivahan.Echallan.EchallanNew.Repository

import android.annotation.SuppressLint
import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.OtpVerifyResult
import com.nic.mparivahan.Account.Model.ResendOtp
import com.nic.mparivahan.Account.Model.SendOtpResult
import com.nic.mparivahan.Echallan.EchallanNew.Model.AfterPaymentResponseModal
import com.nic.mparivahan.Echallan.EchallanNew.Model.ChallanListModal
import com.nic.mparivahan.Echallan.EchallanNew.Model.ChallanPdfDataModal
import com.nic.mparivahan.Echallan.EchallanNew.Model.InitiatePaymentResponseModal
import com.nic.mparivahan.Echallan.EchallanNew.Model.PaymentEtransPgi
import com.nic.mparivahan.Echallan.EchallanNew.Model.SearchChallanModel
import com.nic.mparivahan.Echallan.EchallanNew.Model.VerifyPaymentModel
import com.nic.mparivahan.Echallan.EchallanNew.Model.VirtualChallanDetailsModel
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.dlservices.utilities.DlServicesUtilFields
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class EchallanViewModel constructor(private val repository: EchallanRepository) : ViewModel() {

    val allChallanSuccessModel = MutableLiveData<SearchChallanModel>()
    val allChallanErrorModel = MutableLiveData<String>()

    val demoVerifyPaymentSuccessModel = MutableLiveData<VerifyPaymentModel>()
    val demoVerifyPaymentErrorModel = MutableLiveData<String>()

    val virtualCourtSuccessModel = MutableLiveData<VirtualChallanDetailsModel>()
    val virtualCourtErrorModel = MutableLiveData<String>()

    val etransPgiModal = MutableLiveData<PaymentEtransPgi>()

    val challanPdfData = MutableLiveData<ChallanPdfDataModal>()

    val allChallanListSuccessModal = MutableLiveData<ChallanListModal>()
    val allChallanListErrorModal = MutableLiveData<String>()

    val errorMessage = MutableLiveData<String>()
    val getSendOtpResponse = MutableLiveData<SendOtpResult>()

    val getresendotpResponse = MutableLiveData<ResendOtp>()
    val getresendotpError = MutableLiveData<String>()

    val otpverifyResult = MutableLiveData<OtpVerifyResult>()
    val error = MutableLiveData<String>()

    val initiatePaymentResponseModal = MutableLiveData<InitiatePaymentResponseModal>()
    val newVerifyPaymentResponseModal = MutableLiveData<InitiatePaymentResponseModal>()

    val afterPaymentResponseModal = MutableLiveData<AfterPaymentResponseModal>()
    /*
        Get All Challan Data
     */

    @SuppressLint("HardwareIds")
    fun getChallanDetails(context: Context, inputValue: String, otp: String, otpid: String, stateCd: String, vehicleRcNo: String, purCd: String, chassisNoValue: String) {
        try {
            val jsonObject = JSONObject()
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            val UserSessionManager = UserSessionManager(context)
            jsonObject.put("entityType", "MCHLN")
            jsonObject.put("entityValue", inputValue)
            jsonObject.put("did", mId)
            jsonObject.put("mid", UserSessionManager.getMobileNo())
            jsonObject.put("tid", UserSessionManager.getCitizenToken())
            jsonObject.put("recordId", UserSessionManager.getID().toLong())
            jsonObject.put("regnNo", vehicleRcNo)
            jsonObject.put("purCd", purCd)
            jsonObject.put("chasiNo", chassisNoValue)
//            if (Utility.isNotNullEmpty(otpid)) {
//                jsonObject.put("otpSmsId", otpid.toInt())
//                jsonObject.put("otpVal", otp)
//            }
            jsonObject.put("stateCode", stateCd)
            Log.d("Challan Details Req", jsonObject.toString())
            val currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody =
                RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())

            val request = repository.searchAllChallan(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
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
                       Log.e("app", decryptedString)
                        val gson = Gson()
                        val allChallanModel: SearchChallanModel =
                            gson.fromJson(
                                decryptedString.toString(),
                                SearchChallanModel::class.java
                            )

                        allChallanSuccessModel.postValue(allChallanModel)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        allChallanErrorModel.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    allChallanErrorModel.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /*
        Get Challan List using new api challan list
     */
    @SuppressLint("HardwareIds")
    fun getChallanListForAll(context: Context, inputType: String, inputValue: String, offset: Int, engineNoValue: String, chassisNoValue: String) {
        try {
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            val UserSessionManager = UserSessionManager(context)
            val jsonObject = JSONObject()
            //jsonObject.put("entity_type", inputType)
            jsonObject.put("entityType", inputType)
            //jsonObject.put("entity_value", inputValue)
            jsonObject.put("entityValue", inputValue)
            jsonObject.put("offset", offset)
            if (inputType.equals("MRC", true)){
                jsonObject.put("engine5No", engineNoValue)
                jsonObject.put("chassis5No", chassisNoValue)
            }
//            if (status > 0){
//                jsonObject.put("status", status)
//            }
            jsonObject.put("did", mId)
            jsonObject.put("mid", UserSessionManager.getMobileNo())
            jsonObject.put("tid", UserSessionManager.getCitizenToken())
            jsonObject.put("recordId", UserSessionManager.getID().toLong())
            val currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody =
                RequestBody.create(
                    "application/json".toMediaTypeOrNull(), jsonObject.toString())

            val request = repository.getChallanList(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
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
                        Log.d("Disposed", decryptedString)
                        val gson = Gson()
                        val allChallanListModal: ChallanListModal =
                            gson.fromJson(
                                decryptedString.toString(),
                                ChallanListModal::class.java
                            )

                        allChallanListSuccessModal.postValue(allChallanListModal)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        allChallanListErrorModal.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    allChallanListErrorModal.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    /*
        Get Virtual Court Data
     */

    @SuppressLint("HardwareIds")
    fun getEchallanVirtualData(context: Context, challanNo: String) {
        try {
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            val UserSessionManager = UserSessionManager(context)
            val jsonObject = JSONObject()
            jsonObject.put("challan_no", challanNo)
            jsonObject.put("did", mId)
            jsonObject.put("mid", UserSessionManager.getMobileNo())
            jsonObject.put("tid", UserSessionManager.getCitizenToken())
            jsonObject.put("recordId", UserSessionManager.getID().toLong())
            val currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody =
                RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())

            val request = repository.getVirtualCourt(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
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
                        Log.d("Disposed", decryptedString)
                        val gson = Gson()
                        val allChallanModel: VirtualChallanDetailsModel =
                            gson.fromJson(
                                decryptedString.toString(),
                                VirtualChallanDetailsModel::class.java
                            )

                        virtualCourtSuccessModel.postValue(allChallanModel)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        virtualCourtErrorModel.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    virtualCourtErrorModel.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

/*
        Verify Payment On Production
     */

    @SuppressLint("HardwareIds")
    fun verifyPayment(context: Context, challanNo: String, stateCd: String, vehicleNo: String, challanAmt: String, challanStatus: String) {
        try {
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            val UserSessionManager = UserSessionManager(context)
            val jsonObject = JSONObject()
            jsonObject.put("status", challanStatus)
            jsonObject.put("challan_number", challanNo)
            jsonObject.put("state_code", stateCd)
            jsonObject.put("vehicle_number", vehicleNo)
            jsonObject.put("challan_amt", challanAmt)
            jsonObject.put("did", mId)
            jsonObject.put("mid", UserSessionManager.getMobileNo())
            jsonObject.put("tid", UserSessionManager.getCitizenToken())
            jsonObject.put("recordId", UserSessionManager.getID().toLong())
            val currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody =
                RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())

            val request = repository.verifyPayment(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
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
                        Log.d("Disposed", decryptedString)
                        val gson = Gson()
                        val allChallanModel: VerifyPaymentModel =
                            gson.fromJson(
                                decryptedString.toString(),
                                VerifyPaymentModel::class.java
                            )

                        demoVerifyPaymentSuccessModel.postValue(allChallanModel)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        demoVerifyPaymentErrorModel.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    demoVerifyPaymentErrorModel.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /*
        Etrans Pgi
     */

    @SuppressLint("HardwareIds")
    fun getEtransPgiData(context: Context, challanNo: String, mobileNo: String) {
        try {
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            val UserSessionManager = UserSessionManager(context)
            val jsonObject = JSONObject()
            jsonObject.put("challan_no", challanNo)
            jsonObject.put("mobile_no", mobileNo)
            jsonObject.put("did", mId)
            jsonObject.put("mid", UserSessionManager.getMobileNo())
            jsonObject.put("tid", UserSessionManager.getCitizenToken())
            jsonObject.put("recordId", UserSessionManager.getID().toLong())
            val requestBody: RequestBody =
                RequestBody.create(
                    "application/json".toMediaTypeOrNull(), jsonObject.toString())
            val currentTime: String = System.currentTimeMillis().toString()

            val request = repository.etransPgi(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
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
                        Log.d("Disposed", decryptedString)
                        val gson = Gson()
                        val eTransPgiModal: PaymentEtransPgi =
                            gson.fromJson(
                                decryptedString.toString(),
                                PaymentEtransPgi::class.java
                            )
                        etransPgiModal.postValue(eTransPgiModal)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        error.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    error.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /*
        Get Challan Pdf Data
     */
    @SuppressLint("HardwareIds")
    fun getChallanPdfData(context: Context, challanNo: String, otp: String, otpid: String, stateCd: String, vehicleRcNo: String, purCd: String, chassisNoValue: String) {
        try {
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            val UserSessionManager = UserSessionManager(context)
            val jsonObject = JSONObject()
            jsonObject.put("challanNo", challanNo)
            jsonObject.put("did", mId)
            jsonObject.put("mid", UserSessionManager.getMobileNo())
            jsonObject.put("tid", UserSessionManager.getCitizenToken())
            jsonObject.put("recordId", UserSessionManager.getID().toLong())
            jsonObject.put("regnNo", vehicleRcNo)
            jsonObject.put("purCd", purCd)

//            if (Utility.isNotNullEmpty(otpid)) {
//                jsonObject.put("otpSmsId", otpid.toInt())
//                jsonObject.put("otpVal", otp)
//            }
            jsonObject.put("stateCode", stateCd)
            jsonObject.put("chasiNo", chassisNoValue)
            Log.d("Challan Pdf Req", jsonObject.toString())
            val requestBody: RequestBody =
                RequestBody.create(
                    "application/json".toMediaTypeOrNull(), jsonObject.toString())
            val currentTime: String = System.currentTimeMillis().toString()

            val request = repository.challanPdf(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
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
                        Log.d("Disposed", decryptedString)
                        val gson = Gson()
                        val challanPdf: ChallanPdfDataModal =
                            gson.fromJson(
                                decryptedString.toString(),
                                ChallanPdfDataModal::class.java
                            )
                        challanPdfData.postValue(challanPdf)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        error.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    error.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    @SuppressLint("HardwareIds")
    fun verifyEtransPayment(context: Context, challanNo: String, vehicleNo: String, challanAmt: String, status: String, stateCd: String) {
        try {
            //"Bearer M2mr4MR0i5cL0LFljgrRPsdfKJLLNRGlLlksdfKM8o0JDutQ4ZwBVEl3C6wUYK6moxgDd1hRGs6N1dDYDmZ"
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            val UserSessionManager = UserSessionManager(context)
            val jsonObject = JSONObject()
            jsonObject.put("vehicle_number", vehicleNo)
            jsonObject.put("challan_number", challanNo)
            jsonObject.put("challan_amt", challanAmt)
            jsonObject.put("status", status)
            jsonObject.put("state_code", stateCd)
            jsonObject.put("did", mId)
            jsonObject.put("mid", UserSessionManager.getMobileNo())
            jsonObject.put("tid", UserSessionManager.getCitizenToken())
            jsonObject.put("recordId", UserSessionManager.getID().toLong())
            val currentTime: String = System.currentTimeMillis().toString()

            val requestBody: RequestBody =
                RequestBody.create(
                    "application/json".toMediaTypeOrNull(), jsonObject.toString())
            val request = repository.verifyEtransPgi(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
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
                        Log.d("Disposed", decryptedString)
                        val gson = Gson()
                        val eTransPgiModal: PaymentEtransPgi =
                            gson.fromJson(
                                decryptedString.toString(),
                                PaymentEtransPgi::class.java
                            )
                        etransPgiModal.postValue(eTransPgiModal)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        error.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    error.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getSendOtpResult(context : Context, mobile_no: String, smsId: String) {

        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            sendOtpForEchallan(mobile_no, smsId).toString()
        )

        val res = repository.getSendOtpRes(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {
                try {

                    val res = response.body()
                    val decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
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

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorMessage.postValue(t.message)
            }
        })
    }

    fun getOtpResend(context : Context, smsId: String) {
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.getResendOtpRequest(smsId).toString()
        )
        val res = repository.getResendOtp(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {

                try {
                    val res = response.body()
                    val decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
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

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                getresendotpError.postValue(t.message)
            }
        })
    }

    fun otpVerfication(context : Context, otp: String, otpid: String) {
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlServicesUtilFields.otpVerifyRequest(otp, otpid).toString()
        )
        val res = repository.verifyOtpDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {
                try {
                    val res = response.body()
                    val decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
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

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorMessage.postValue(t.message)
            }
        })
    }

    fun sendOtpForEchallan(mobile_number: String, smsId: String): JSONObject {
        val json = JSONObject()
        json.put("smsCtzId", smsId.toLong())
        json.put("smsEvent", "CTZ_ECH")
        json.put("smsMobile", mobile_number)

        val versionObj = JSONObject()
        versionObj.put("smsAlert", json)

        Log.d("sendOtp", versionObj.toString())

        return versionObj;
    }

    @SuppressLint("HardwareIds")
    fun initPayment(context: Context, challanNo: String, mobileNo: String, contested: String) {
        try {
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            val UserSessionManager = UserSessionManager(context)
            val jsonObject = JSONObject()
            jsonObject.put("challanNo", challanNo)
            jsonObject.put("mobileNo", mobileNo)
            jsonObject.put("contested", contested)
            jsonObject.put("did", mId)
            jsonObject.put("mid", UserSessionManager.getMobileNo())
            jsonObject.put("tid", UserSessionManager.getCitizenToken())
            jsonObject.put("recordId", UserSessionManager.getID().toLong())
            val requestBody: RequestBody =
                RequestBody.create(
                    "application/json".toMediaTypeOrNull(), jsonObject.toString())
            val currentTime: String = System.currentTimeMillis().toString()

            val request = repository.initPayment(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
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
                        Log.d("Init Payment", decryptedString)
                        val gson = Gson()
                        val initPaymentModal: InitiatePaymentResponseModal =
                            gson.fromJson(
                                decryptedString.toString(),
                                InitiatePaymentResponseModal::class.java
                            )
                        initiatePaymentResponseModal.postValue(initPaymentModal)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        error.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    error.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /*
    Verify Payment based on new echallan verify API dated on 08-05
     */
    @SuppressLint("HardwareIds")
    fun newVerifyPayment(context: Context, challanNo: String, stateCd: String, vehicleNo: String, challanAmt: String, offCd: String, deptType: Int) {
        try {
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            val UserSessionManager = UserSessionManager(context)
            val jsonObject = JSONObject()
            jsonObject.put("challanNo", challanNo)
            jsonObject.put("stateCd", stateCd)
            jsonObject.put("regnNo", vehicleNo)
            jsonObject.put("challanAmount", challanAmt)
            jsonObject.put("offCode", offCd)
            jsonObject.put("deptType", deptType)
            jsonObject.put("dp_Cd", "")
            jsonObject.put("did", mId)
            jsonObject.put("mid", UserSessionManager.getMobileNo())
            jsonObject.put("tid", UserSessionManager.getCitizenToken())
            jsonObject.put("recordId", UserSessionManager.getID().toLong())
            val currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody =
                RequestBody.create(
                    "application/json".toMediaTypeOrNull(), jsonObject.toString())

            val request = repository.newVerifyPayment(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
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
                        Log.d("Verify Payment", decryptedString)
                        val gson = Gson()
                        val verifyPaymentModal: InitiatePaymentResponseModal =
                            gson.fromJson(
                                decryptedString.toString(),
                                InitiatePaymentResponseModal::class.java
                            )

                        newVerifyPaymentResponseModal.postValue(verifyPaymentModal)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        demoVerifyPaymentErrorModel.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    demoVerifyPaymentErrorModel.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    /*
    After Payment based on new echallan verify API dated on 08-05
     */
    @SuppressLint("HardwareIds")
    fun newAfterPayment(context: Context, stateCd: String, deptType: Int, paymentType: String, encData: String) {
        try {
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            val UserSessionManager = UserSessionManager(context)
            val jsonObject = JSONObject()
            jsonObject.put("stateCd", stateCd)
            jsonObject.put("deptType", deptType)
            jsonObject.put("pgiType", paymentType)
            jsonObject.put("encData", encData)
            jsonObject.put("did", mId)
            jsonObject.put("mid", UserSessionManager.getMobileNo())
            jsonObject.put("tid", UserSessionManager.getCitizenToken())
            jsonObject.put("recordId", UserSessionManager.getID().toLong())
            val currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody =
                RequestBody.create(
                    "application/json".toMediaTypeOrNull(), jsonObject.toString())

            val request = repository.afterPayment(requestBody, currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {

                        val res = response.body()
                        val decryptedString: String =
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
                        Log.d("After Payment", decryptedString)
                        val gson = Gson()
                        val afterPaymentModal: AfterPaymentResponseModal =
                            gson.fromJson(
                                decryptedString.toString(),
                                AfterPaymentResponseModal::class.java
                            )

                        afterPaymentResponseModal.postValue(afterPaymentModal)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        error.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    error.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }





}