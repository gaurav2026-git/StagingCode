package com.nic.mparivahan.dlservices.ui.coa.NewService

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.ui.coa.NewService.UpdateServiceModel.UpdateServiceResponse
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class CAOModelView constructor(private val repository: COARepo) : ViewModel() {

    var mUpdateServiceResponse = MutableLiveData<UpdateServiceResponse>()
    val mDupChangeError = MutableLiveData<String>()

    fun COAModelView(
        dlno: String,
        dob: String,
        rtoCodeDLTr: String,
        applcatgDLserReq: String,
        changeOfAddReq: String,
        perHouseNo: String,
        perStreet: String,
        perLocation: String,
        permVillageOrTown: String,
        perDistrict: String,
        perSubDistrict: String,
        perState: String,
        perPinCode: String,
        presHouseNo: String,
        presStreet: String,
        presLocation: String,
        presVillageOrTown: String,
        presSubDistrict: String,
        presDistrict: String,
        presState: String,
        presPincode: String,
        agentId: String,
        agentPwd: String,
        agentIpAddress: String,
        agentServiceName: String
    ) {

        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            COAUtils(
                dlno,
                dob,
                rtoCodeDLTr,
                applcatgDLserReq,
                changeOfAddReq,
                perHouseNo,
                perStreet,
                perLocation,
                permVillageOrTown,
                perDistrict,
                perSubDistrict,
                perState,
                perPinCode,
                presHouseNo,
                presStreet,
                presLocation,
                presVillageOrTown,
                presSubDistrict,
                presDistrict,
                presState,
                presPincode
                /*                ,
                agentId,
                agentPwd,
                agentIpAddress,
                agentServiceName*/
            ).toString()
        )

        val response = repository.addressRepo(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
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
                  //  Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mmUpdateServiceResponse: UpdateServiceResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            UpdateServiceResponse::class.java
                        )

                    mUpdateServiceResponse.postValue(mmUpdateServiceResponse)
                } catch (error: Exception) {
                    mDupChangeError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mDupChangeError.postValue(t?.message)
            }
        })
    }


}