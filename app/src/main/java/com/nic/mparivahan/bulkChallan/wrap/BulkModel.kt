package com.nic.mparivahan.bulkChallan.wrap

import android.annotation.SuppressLint
import android.content.Context
import android.provider.Settings
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.bulkChallan.models.AfterPaymentRequest
import com.nic.mparivahan.bulkChallan.models.AfterPaymentResponse
import com.nic.mparivahan.bulkChallan.models.IniApiResponse
import com.nic.mparivahan.bulkChallan.models.MobSearchPojo
import com.nic.mparivahan.bulkChallan.models.OtpSendMob
import com.nic.mparivahan.bulkChallan.models.VerifyPaymentRequest
import com.nic.mparivahan.bulkChallan.models.VerifyPaymentResponse
import com.nic.mparivahan.bulkChallan.updatedModel.VehicleValidity
import com.nic.mparivahan.bullChallan.models.IniPaymentReq
import com.nic.mparivahan.bullChallan.models.detailsPojo
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64

class BulkModel(private val repository: bulkrepo) : ViewModel() {

    val mIniApiResponse = MutableLiveData<IniApiResponse>()
    val mError = MutableLiveData<String>()

    val mAfterPaymentResponse = MutableLiveData<AfterPaymentResponse>()
    val error = MutableLiveData<String>()

    val mVerifyPaymentResponse = MutableLiveData<VerifyPaymentResponse>()
    val mVerify = MutableLiveData<String>()

    val mmbullkchallan = MutableLiveData<detailsPojo>()

    val mMobSearchPojo = MutableLiveData<MobSearchPojo>()
    val mOtpSendMob = MutableLiveData<OtpSendMob>()
    val mOtpVerify = MutableLiveData<OtpSendMob>()
    val otperror = MutableLiveData<String>()
    val otpverify = MutableLiveData<String>()

    val mVehicleValidity = MutableLiveData<VehicleValidity>()

    fun initiatePayment(
        context: Context,
        requests: IniPaymentReq
    ) {
        try {
            val currentTime: String = System.currentTimeMillis().toString()
            val jsonString = Gson().toJson(requests)

            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(),
                jsonString
            )
            val res = repository.paymentBeforeRepo(requestBody, currentTime)

            res.enqueue(object : Callback<SecurityModle> {
                override fun onResponse(
                    call: Call<SecurityModle>,
                    response: Response<SecurityModle>
                ) {
                    try {
                        Log.d("iPayment_Code", response.code().toString())

                        /*
                                                if (response.isSuccessful) {
                                                    Log.d("iPaymentSuccess", response.body().toString())
                                                } else {
                                                    val errorBody = response.errorBody()?.string()
                                                    Log.e(
                                                        "iPayment_server_err",
                                                        "Code: ${response.code()}, Msg: $errorBody"
                                                    )
                                                    mError.postValue("Server error: ${response.code()}")
                                                }
                        */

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
                        Log.d("iPayment_", decryptedString)
                        val gson = Gson()
                        val mmIniApiResponse: IniApiResponse =
                            gson.fromJson(
                                decryptedString,
                                IniApiResponse::class.java
                            )

                        mIniApiResponse.postValue(mmIniApiResponse)
                    } catch (e: Exception) {
                        Log.e("iPayment_er", e.localizedMessage)
                        e.printStackTrace()
                        mError.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    mError.postValue("error")
                    Log.e("iPayment_err", t.localizedMessage)
                }
            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun afterPayment(
        context: Context,
        requests: AfterPaymentRequest
    ) {
        val currentTime: String = System.currentTimeMillis().toString()
        val jsonString = Gson().toJson(requests)

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            jsonString
        )
        val res = repository.paymentAfterRepo(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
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
                    Log.d("afterPayment_Response", decryptedString)
                    val gson = Gson()
                    val mm: AfterPaymentResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            AfterPaymentResponse::class.java
                        )

                    mAfterPaymentResponse.postValue(mm)
                } catch (e: Exception) {
                    val errorBody = response.errorBody()?.string()
                    Log.e("iPayment_server_err", "Code: ${response.code()}, Msg: $errorBody")
                    mError.postValue("Server error: ${response.code()}")
                }
                /*
                                    mAfterPaymentResponse.postValue(mm)

                                    Log.d("afterPayment_Response", response.toString())
                                    if (response.isSuccessful) {
                                        mAfterPaymentResponse.postValue(response.body())
                                    } else {
                                        val errorPayload = response.errorBody()?.string()
                                        Log.e(
                                            "RETROFIT_API_400",
                                            "Server Response JSON Error Context: $errorPayload"
                                        )
                                        error.postValue("error")
                                    }
                */
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                error.postValue("error")
                Log.d("afterPayment_error", t.localizedMessage)
            }
        })
    }

    fun verifyPayment(
        requests: VerifyPaymentRequest
    ) {
        val currentTime: String = System.currentTimeMillis().toString()
        val jsonString = Gson().toJson(requests)

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            jsonString
        )
        val res = repository.paymentVerifyRepo(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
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
                    Log.d("verify_Response", decryptedString)
                    val gson = Gson()
                    val mVal: VerifyPaymentResponse =
                        gson.fromJson(
                            decryptedString,
                            VerifyPaymentResponse::class.java
                        )
                    mVerifyPaymentResponse.postValue(mVal)

                } catch (e: Exception) {
                    val errorPayload = response.errorBody()?.string()
                    Log.e(
                        "RETROFIT_API_400",
                        "Server Response JSON Error Context: $errorPayload"
                    )
                    mVerify.postValue("error")
                }
                /*
                                    Log.d("verifyPayment_Response", response.toString())
                                    if (response.isSuccessful) {
                                        mVerifyPaymentResponse.postValue(response.body())
                                    } else {
                                        val errorPayload = response.errorBody()?.string()
                                        Log.e(
                                            "RETROFIT_API_400",
                                            "Server Response JSON Error Context: $errorPayload"
                                        )
                                        mVerify.postValue("error")
                                    }
                */
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                mVerify.postValue("error")
                Log.d("verifyPayment_error_", t.localizedMessage)
            }
        })
    }


    fun mobSearchModel(
        mobileNo: String
    ) {
        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), request(mobileNo).toString()
        )

        var responseApi = repository.mobSearchRepo(requestBody, currentTime)

        responseApi.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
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
                    Log.d("search_response", decryptedString)
                    val gson = Gson()
                    val mm: MobSearchPojo =
                        gson.fromJson(
                            decryptedString.toString(),
                            MobSearchPojo::class.java
                        )

                    mMobSearchPojo.postValue(mm)

                    /*
                                            if (response.isSuccessful) {
                                                Log.v("response", response?.body().toString())
                                                mMobSearchPojo.postValue(response?.body())
                                            } else {
                                                val errorPayload = response.errorBody()?.string()
                                                Log.e(
                                                    "RETROFIT_API_ERROR",
                                                    "Server Response JSON Error Context: $errorPayload"
                                                )
                                                mError.postValue("error")
                                            }
                    */
                } catch (error: Exception) {
                    mError.postValue("error")
                    Log.e("RETROFIT_API_ER", error.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable) {
                mError.postValue("error")
                Log.e("RETROFIT_API_ERT", t.localizedMessage)
            }
        })
    }

    fun mobOtpModel(
        mobileNo: String,
        userId: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), requestOtp(mobileNo, userId).toString()
        )
        val currentTime: String = System.currentTimeMillis().toString()
        var responseApi = repository.mobSendOtp(requestBody, currentTime)

        responseApi.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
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
                    Log.d("OtpSen_Response", decryptedString)
                    val gson = Gson()
                    val mm: OtpSendMob =
                        gson.fromJson(
                            decryptedString.toString(),
                            OtpSendMob::class.java
                        )

                    mOtpSendMob.postValue(mm)
                } catch (e: Exception) {
                    otperror.postValue("error")
                    Log.e("RETROFIT_API_ERT", e.localizedMessage)
                }

                /*
                            Log.d("HTTP_CODE", response.code().toString())
                                       try {
                                           Log.v("otp_response", response?.body().toString())
                                           mOtpSendMob.postValue(response?.body())
                                       } catch (error: Exception) {
                                           otperror.postValue("error")
                                           Log.e("RETROFIT_API_ER", error.localizedMessage)
                                       }
                */
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable) {
                otperror.postValue("error")
                Log.e("RETROFIT_API_ERT", t.localizedMessage)
            }
        })
    }

    fun mobVerifyOtpModel(
        mobileNo: String,
        userId: String,
        regNo: String,
        otp: String
    ) {
        try {
            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(),
                verifyOtp(mobileNo, userId, regNo, otp).toString()
            )
            val currentTime: String = System.currentTimeMillis().toString()
            var responseApi = repository.mobVerifyOtp(requestBody, currentTime)

            responseApi.enqueue(object : Callback<SecurityModle> {
                override fun onResponse(
                    call: Call<SecurityModle>?,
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
                        Log.d("Otpverify_Response", decryptedString)
                        val gson = Gson()
                        val mm: OtpSendMob =
                            gson.fromJson(
                                decryptedString.toString(),
                                OtpSendMob::class.java
                            )

                        mOtpVerify.postValue(mm)
                    } catch (e: Exception) {
                        otpverify.postValue("error")
                        Log.e("RETROFIT_API_ERT", e.localizedMessage)
                    }
                    /*
                                        try {
                                            Log.v("verify_response", response?.body().toString())
                                            mOtpVerify.postValue(response?.body())
                                        } catch (error: Exception) {
                                            otpverify.postValue("error")
                                            Log.e("RETROFIT_API_ER", error.localizedMessage)
                                        }
                    */
                }

                override fun onFailure(call: Call<SecurityModle>?, t: Throwable) {
                    otpverify.postValue("error")
                    Log.e("RETROFIT_API_ERT", t.localizedMessage)
                }
            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getChallanListForAllDemo(
        context: Context,
        inputType: String,
        inputValue: String,
        offset: Int,
        engineNoValue: String,
        chassisNoValue: String
    ) {
        try {
            val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
            val UserSessionManager = UserSessionManager(context)
            val jsonObject = JSONObject()
            jsonObject.put("entityType", inputType)
            jsonObject.put("entityValue", inputValue)
            jsonObject.put("offset", offset)
            if (inputType.equals("MRC", true)) {
                jsonObject.put("engine5No", engineNoValue)
                jsonObject.put("chassis5No", chassisNoValue)
            }
            jsonObject.put("did", mId)
            jsonObject.put("mid", UserSessionManager.getMobileNo())
            jsonObject.put("tid", UserSessionManager.getCitizenToken())
            jsonObject.put("recordId", UserSessionManager.getID().toLong())
            jsonObject.put("stateCode", "AI")

            Log.d("getChallanListForAllDemo", jsonObject.toString())
            val currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody =
                RequestBody.create(
                    "application/json".toMediaTypeOrNull(), jsonObject.toString()
                )

            val request = repository.getfeetList(requestBody, currentTime)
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
                        val mbullkchallan: detailsPojo =
                            gson.fromJson(
                                decryptedString.toString(),
                                detailsPojo::class.java
                            )

                        mmbullkchallan.postValue(mbullkchallan)
                    } catch (e: Exception) {
                        Log.d("challan_new", e.localizedMessage)
                        e.printStackTrace()
                        mError.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    mError.postValue("error")
                    Log.d("challan_new__", t.localizedMessage)
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun upDatedMobSearchModel(
        mobileNo: String,
        page: Int,
        size: Int,
        userId: String
    ) {
        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            updatedRequest(mobileNo, page, size, userId).toString()
        )

        var responseApi = repository.updatedmobSearchRepo(requestBody, currentTime)

        responseApi.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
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
                    Log.d("search_response", decryptedString)
                    val gson = Gson()
                    val mm: VehicleValidity =
                        gson.fromJson(
                            decryptedString.toString(),
                            VehicleValidity::class.java
                        )

                    mVehicleValidity.postValue(mm)

                } catch (error: Exception) {
                    mError.postValue("error")
                    Log.e("RETROFIT_API_ER", error.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable) {
                mError.postValue("error")
                Log.e("RETROFIT_API_ERT", t.localizedMessage)
            }
        })
    }

    fun request(
        mobileNo: String
    ): JSONObject {
        val obj = JSONObject()
        obj.put("mobileNo", mobileNo)
        return obj
    }

    fun requestOtp(
        mobileNo: String,
        userId: String
    ): JSONObject {
        val obj = JSONObject()
        /* obj.put("mobileNo", "9818671741")
         obj.put("userId", "12345") */
        obj.put("mobileNo", mobileNo)
        obj.put("userId", userId)
        return obj
    }

    fun verifyOtp(
        mobileNo: String,
        userId: String,
        otp: String,
        regNo: String
    ): JSONObject {
        val obj = JSONObject()
        obj.put("mobileNo", mobileNo)
        obj.put("userId", userId)
        obj.put("otp", otp)
        obj.put("regNo", regNo)

        Log.d("verifyOtp", obj.toString())
        return obj
    }

    fun updatedRequest(
        mobileNo: String,
        page: Int,
        size: Int,
        userId: String
    ): JSONObject {
        val obj = JSONObject()
        obj.put("mobileNo", mobileNo)
        obj.put("page", page)
        obj.put("size", size)
        obj.put("userId", userId)
        return obj
    }
}