package com.nic.mparivahan.VahanServices.updateMobileNo

import android.provider.Settings.Global.getString
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanRespository.UpdateMobileNoRespository
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.IOException
import java.util.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull

class UpdateMobileViewModel constructor(private val repository: UpdateMobileNoRespository) :
    ViewModel()
{
    val getUserDetailsSuccessModel = MutableLiveData<UpdateMobileUserDetails>()
    val getUserDetailsErrorModel = MutableLiveData<String>()

    val validateAadharSuccessModel = MutableLiveData<Boolean>()
    var validateAadharErrorModel = MutableLiveData<String>()

    val updateMobileNoSuccessResponse = MutableLiveData<String>()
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
                        }
                        else
                        {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }

                    val gson = Gson()
                    val mUpdateMobileUserDetails: UpdateMobileUserDetails =
                        gson.fromJson(
                            decryptedString.toString(),
                            UpdateMobileUserDetails::class.java
                        )
                   // Log.e("Updatem",mUpdateMobileUserDetails.errorcode.toString())

                    if(!DashUtils.is_Null(mUpdateMobileUserDetails.errorcode))
                    {
                        if(DashUtils.is_Null(mUpdateMobileUserDetails.errorDesc))
                        {
                            getUserDetailsErrorModel.postValue("Unable to update the mobile no.")

                        }
                        else
                        {
                            getUserDetailsErrorModel.postValue(mUpdateMobileUserDetails.errorDesc.toString())

                        }

                    }
                    else
                    {
                        getUserDetailsSuccessModel.postValue(mUpdateMobileUserDetails)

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


    fun validateAadhar(requestObj: JSONObject) {
        var currentTime: String = System.currentTimeMillis().toString()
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

                try{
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
             //       Log.d("updatemobiledeails", decryptedString)

                    try
                    {

                        var jsonObject:JSONObject = JSONObject(decryptedString)
                        if(jsonObject.has("errorcode"))
                        {
                            if(jsonObject.getInt("errorcode")==400)
                            {
                                validateAadharErrorModel.postValue(jsonObject.getString("errorDesc"))

                            }
                            else
                            {
                                validateAadharErrorModel.postValue("Unable to update the mobile no, Please try after some time!")
                            }

                        }


                    }
                    catch (e:Exception)
                    {
                        val gson = Gson()
                        val mBoolean: Boolean =
                                gson.fromJson(
                                        decryptedString.toString(),
                                        Boolean::class.java
                                )
                        validateAadharSuccessModel.postValue(mBoolean)

                    }

                }
                catch (e : Exception)
                {
                    validateAadharErrorModel.postValue("Unable to update the mobile no, Please try after some time!")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                validateAadharErrorModel.postValue("Unable to update the mobile no, Please try after some time!")
            }

        })
    }

    fun updateMobileNo(requestObj: JSONObject) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            requestObj.toString()
        )

        val request = repository.updateMobile(requestBody,currentTime)

        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {

                try{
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
               //     Log.d("updatemobiledeails", decryptedString)
                    val decryptObj = JSONObject(decryptedString)
                    if (decryptObj.has("errorcode")){
                        if (decryptObj.getInt("errorcode") == 400){
                            updateMobileNoSuccessResponse.postValue(decryptObj.getString("errorDesc"))
                        }

                    }else {
                        updateMobileNoSuccessResponse.postValue(decryptedString.toString())
                    }
                }catch (e : Exception){
                    updateMobileNoErrorResponse.postValue("Error")
                }

/*
                if (response.code() == 200) {
                    updateMobileNoSuccessResponse.postValue(response.body()!!)
                } else if (response.code() == 400) {
                    try {
                        val jObjError = JSONObject(response.errorBody()!!.string())
                        if (jObjError.has("errorDesc")) {
                            updateMobileNoErrorResponse.postValue(jObjError.getString("errorDesc"))
                        } else {
                            updateMobileNoErrorResponse.postValue("Error")
                        }
                    } catch (e: IOException) {
                        e.printStackTrace()
                    }

                }
*/
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                updateMobileNoErrorResponse.postValue("Error")
            }

        })
    }
}