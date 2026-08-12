package com.nic.mparivahan.dlservices.ReplacementCOA

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.ReplacementCOA.RepCOAModel.RepCOAPojo
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class RepCOAVM constructor(private val repository: RepCOARepo) : ViewModel() {

    var mRepCOAPojo = MutableLiveData<RepCOAPojo>()
    val mRepCOAString = MutableLiveData<String>()

    fun repAddressVM(

        dlno: String,
        dob: String,
        rtoCodeDLTr: String,
        dlHolderAltMobMum: String,
        willtoDonateOrgans: String,
        dupDlReasonCode: String,
        dupDlReasonName: String,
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
        agentServiceName: String,
        mobileNumber: String,
        eKYCId: String, eKYCOpted: String,
        eKYCGender: String, eKYCPhoto: String

    ) {

        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RepCOAUtils.RepCOARequest(
                dlno,
                dob,
                rtoCodeDLTr,
                dlHolderAltMobMum,
                willtoDonateOrgans,
                dupDlReasonCode,
                dupDlReasonName,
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
                presPincode,
                agentId,
                agentPwd,
                agentIpAddress,
                agentServiceName,
                mobileNumber,
                eKYCId, eKYCOpted,
                eKYCGender, eKYCPhoto

            ).toString()
        )
        Log.d("RepCOA", requestBody.toString())
        val response = repository.repCOARepo(requestBody, currentTime)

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
                    // Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mmRepCOAPojo: RepCOAPojo =
                        gson.fromJson(
                            decryptedString.toString(),
                            RepCOAPojo::class.java
                        )

                    mRepCOAPojo.postValue(mmRepCOAPojo)

                } catch (error: Exception) {
                    mRepCOAString.postValue("Error")
                    Log.d("Response-error", error.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mRepCOAString.postValue(t?.message)
            }
        })
    }

    fun repAddressVMGen(

        dlno: String,
        dob: String,
        rtoCodeDLTr: String,
        dlHolderAltMobMum: String,
        willtoDonateOrgans: String,
        dupDlReasonCode: String,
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
        mobileNumber: String,
        eKYCId: String, eKYCOpted: String,
        eKYCGender: String, eKYCPhoto: String

    ) {

        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            RepCOAUtils.RepCOARequestGen(
                dlno,
                dob,
                rtoCodeDLTr,
                dlHolderAltMobMum,
                willtoDonateOrgans,
                dupDlReasonCode,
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
                presPincode,
                mobileNumber,
                eKYCId, eKYCOpted,
                eKYCGender, eKYCPhoto

            ).toString()
        )
        Log.d("RepCOA", requestBody.toString())
        val response = repository.repCOARepo(requestBody, currentTime)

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
                    // Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mmRepCOAPojo: RepCOAPojo =
                        gson.fromJson(
                            decryptedString.toString(),
                            RepCOAPojo::class.java
                        )

                    mRepCOAPojo.postValue(mmRepCOAPojo)

                } catch (error: Exception) {
                    mRepCOAString.postValue("Error")
                    Log.d("Response-error", error.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mRepCOAString.postValue(t?.message)
            }
        })
    }


}