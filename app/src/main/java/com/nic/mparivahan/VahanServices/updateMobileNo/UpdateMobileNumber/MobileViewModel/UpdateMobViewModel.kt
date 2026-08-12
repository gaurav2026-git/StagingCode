package com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.MobileUpdateModel.UpdateModelVehDetails
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64

class UpdateMobViewModel constructor(private val repository: UpdateMobRespository) :
    ViewModel() {
    val getUserDetailsSuccessModel = MutableLiveData<UpdateModelVehDetails>()
    val getUserDetailsErrorModel = MutableLiveData<String>()

    val validateAadharSuccessModel = MutableLiveData<AadharrValidateForMobileRes>()
    var validateAadharErrorModel = MutableLiveData<String>()
    var numberUpdated = MutableLiveData<String>()


    val updateMobileNoSuccessResponse = MutableLiveData<UpdateRegisterResponse>()
    val updateMobileNoErrorResponse = MutableLiveData<String>()


    fun getUserDetails(
        regNo: String,
        chasiNo: String,
        engineNo: String,
        regnDate: String,
        regnUpto: String,
    ) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getdet(regNo, chasiNo, engineNo, regnDate, regnUpto).toString()
        )

        val res = repository.getMobileRelatDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val jObj = JSONObject(decryptedString)
                    val jsonObj = jObj.getJSONObject("apiMessage")
                    if (jsonObj.getInt("statusCode") == 400) {
                        getUserDetailsErrorModel.postValue(jsonObj.getString("developerMessage"))
                    } else {
                        val gson = Gson()
                        val mfpResponse: UpdateModelVehDetails =
                            gson.fromJson(decryptedString, UpdateModelVehDetails::class.java)
                        getUserDetailsSuccessModel.postValue(mfpResponse!!)
                    }
                } catch (e: Exception) {
                    getUserDetailsErrorModel.postValue("Unable to Update the mobile no.")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getUserDetailsErrorModel.postValue("Service temporarily unavailable. Please try again later.")
            }
        })
    }

    // validate Aadhar-->
    fun validateAadhar(requestObj: JSONObject) {
        Log.d("Validate Aadhar Req", requestObj.toString())
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            requestObj.toString()
        )
        val request = repository.validateAadhar(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    if (response.code() == 200) {
                        val res = response?.body()
                        val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val jObjError = JSONObject(decryptedString)
                        if (jObjError.has("apiMessage")) {
                            val jsonObject = jObjError.getJSONObject("apiMessage")
                            if (jsonObject.has("statusCode")) {
                                if (jsonObject.getInt("statusCode") == 200) {
                                    val gson = Gson()
                                    val mfpResponse: AadharrValidateForMobileRes = gson.fromJson(
                                        decryptedString,
                                        AadharrValidateForMobileRes::class.java
                                    )
                                    validateAadharSuccessModel.postValue(mfpResponse!!)
                                } else if (jsonObject.getInt("statusCode") == 201) {
                                    numberUpdated.postValue(jsonObject.getString("developerMessage"))
                                } else {
                                    validateAadharErrorModel.postValue(jsonObject.getString("developerMessage"))
                                }
                            }
                        }
                    }
                } catch (e: Exception) {
                    validateAadharErrorModel.postValue("Unable to update the mobile no, Please try after some time!")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                validateAadharErrorModel.postValue("Unable to update the mobile no, Please try after some time!")
            }
        })
    }

    fun updateMobileNo(requestObj: JSONObject) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            requestObj.toString()
        )

        val request = repository.updateMobile(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {

                try {
                    val res = response?.body()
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
                    val decryptObj = JSONObject(decryptedString)
                    if (decryptObj.has("apiMessage")) {
                        val jsonObject = decryptObj.getJSONObject("apiMessage")
                        if (jsonObject.has("statusCode")) {
                            if (jsonObject.getInt("statusCode") == 200) {
                                val gson = Gson()
                                val mfpResponse: UpdateRegisterResponse =
                                    gson.fromJson(
                                        decryptedString,
                                        UpdateRegisterResponse::class.java
                                    )
                                updateMobileNoSuccessResponse.postValue(mfpResponse)
                            } else {
                                updateMobileNoErrorResponse.postValue(jsonObject.getString("developerMessage"))
                            }
                        }
                    }
                    /*if (decryptObj.has("errorcode")) {
                        if (decryptObj.getInt("errorcode") == 400) {
                            updateMobileNoErrorResponse.postValue(decryptObj.getString("errorDesc"))
                        }
                    } else {
                        val gson = Gson()
                        val mfpResponse: UpdateRegisterResponse =
                            gson.fromJson(decryptedString, UpdateRegisterResponse::class.java)
                        updateMobileNoSuccessResponse.postValue(mfpResponse)
                    }*/
                } catch (e: Exception) {
                    updateMobileNoErrorResponse.postValue("Error")
                }
            }


            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                updateMobileNoErrorResponse.postValue("Error")
            }

        })
    }
}