package com.nic.mparivahan.LLServices.editlearnerlicence.Repository

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.*
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONArray
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class EditLearnerViewModal constructor(private val repository: EditLLRepository) : ViewModel() {

    val editInfoSuccessModal = MutableLiveData<EditInfoModal>()
    val otpSuccessModal = MutableLiveData<OtpSuccessModal>()
    val validateOtpDetailsModal = MutableLiveData<DetailsSuccessModal>()
    val errorM = MutableLiveData<String>()
    val finalSubmit = MutableLiveData<FinalSubmitResponseModal>()


  /*  fun getLearnerInfo(applNo: String, dob: String) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"), getEditInfoParams(applNo, dob).toString()
        )
        val response = repository.getEditLearnerInfo(requestBody)
        response.enqueue(object : Callback<EditInfoModal> {
            override fun onResponse(
                call: Call<EditInfoModal>,
                response: Response<EditInfoModal>
            ) {
                try {
                    editInfoSuccessModal.postValue(response.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<EditInfoModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }*/


/*    fun confirmOtp(
        transCd: String,
        applNo: String,
        enteredOtp: String,
        generatedOtp: String,
        reference: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            getConfirmOtpParams(transCd, applNo, enteredOtp, generatedOtp, reference).toString()
        )
        val response = repository.validateOtp(requestBody)
        response.enqueue(object : Callback<DetailsSuccessModal> {
            override fun onResponse(
                call: Call<DetailsSuccessModal>,
                response: Response<DetailsSuccessModal>
            ) {
                try {
                    validateOtpDetailsModal.postValue(response.body())
                } catch (erro: Exception) {
                    Log.e("Error", erro.message!!)
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<DetailsSuccessModal>, t: Throwable) {
                Log.e("Error", t.message!!)
                errorM.postValue("error")
            }

        })
    }


    fun getOtpUsingMobileNo(
        transCd: String,
        mobileNo: String,
        applNo: String,
        fullName: String,
        rtoCd: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            getOtpParams(transCd, mobileNo, applNo, fullName, rtoCd).toString()
        )
        val response = repository.generateOtp(requestBody)
        response.enqueue(object : Callback<OtpSuccessModal> {
            override fun onResponse(
                call: Call<OtpSuccessModal>,
                response: Response<OtpSuccessModal>
            ) {
                try {
                    otpSuccessModal.postValue(response.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<OtpSuccessModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }*/



    fun getLearnerInfo(applNo: String, dob: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getEditInfoParams(applNo, dob).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getEditLearnerInfo(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {

                try {
                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val editInfoModal: EditInfoModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            EditInfoModal::class.java
                        )

                    Log.d("response", response?.body().toString())
                    editInfoSuccessModal.postValue(editInfoModal)
                } catch (error: Exception) {
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }



    fun getOtpUsingMobileNo(
        transCd: String,
        mobileNo: String,
        applNo: String,
        fullName: String,
        rtoCd: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            getOtpParams(transCd, mobileNo, applNo, fullName, rtoCd).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.generateOtp(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {

                try {
                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mOtpSuccessModal: OtpSuccessModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            OtpSuccessModal::class.java
                        )

                    Log.d("response", response?.body().toString())
                    otpSuccessModal.postValue(mOtpSuccessModal)
                } catch (error: Exception) {
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }



    fun confirmOtp(
        transCd: String,
        applNo: String,
        enteredOtp: String,
        generatedOtp: String,
        reference: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            getConfirmOtpParams(transCd, applNo, enteredOtp, generatedOtp, reference).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.validateOtp(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mDetailsSuccessModal: DetailsSuccessModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            DetailsSuccessModal::class.java
                        )

                    Log.d("response", response?.body().toString())
                    validateOtpDetailsModal.postValue(mDetailsSuccessModal)
                } catch (error: Exception) {
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }
        })
    }




/*
    fun finalSubmit(
        licenceFromState: String,
        licenceFromRTO: String,
        jurisdiction: String,
        fName: String,
        mName: String,
        lName: String,
        fullName: String,
        relationType: String,
        relationFName: String,
        relationMName: String,
        relationLName: String,
        aadharNo: String,
        gender: String,
        dob: String,
        placeBirth: String,
        countryBirth: String,
        eduQualCode: String,
        bloodGroup: String,
        phoneNo: String,
        mobileNo: String,
        email: String,
        altMobileNo: String,
        idMark: String,
        idMark2: String,
        applNo: String,
        preState: String,
        presDistrictCd: String,
        presSubDistrictCd: String,
        presVillageOrTown: String,
        presCityCd: String,
        presHouseNo: String,
        presStreet: String,
        presLocation: String,
        presPinCode: String,
        permState: String,
        permDistrictCd: String,
        permSubDistrictCd: String,
        permVillageOrTown: String,
        permCityCd: String,
        permHouseNo: String,
        permStreet: String,
        permLocation: String,
        permPinCode: String,
        stayPeriodYear: String,
        stayPeriodMonth: String,
        reference: String,
        referenceType: String,
        llValidUpto: String,
        refRTOCode: String,
        bioId: String,
        allClassOfVehicles: String,
        selectedString: String,
        selectedCovsList: ArrayList<SelectedCovListModal>,
        willingToDonate: String,
        allowNewAddr: String,
        applCatg: String,
        applDate: String,
        llLicenceNo: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            getFinalSubmitParams(
                licenceFromState,
                licenceFromRTO,
                jurisdiction,
                fName,
                mName,
                lName,
                fullName,
                relationType,
                relationFName,
                relationMName,
                relationLName,
                aadharNo,
                gender,
                dob,
                placeBirth,
                countryBirth,
                eduQualCode,
                bloodGroup,
                phoneNo,
                mobileNo,
                email,
                altMobileNo,
                idMark,
                idMark2,
                applNo,
                preState,
                presDistrictCd,
                presSubDistrictCd,
                presVillageOrTown,
                presCityCd,
                presHouseNo,
                presStreet,
                presLocation,
                presPinCode,
                permState,
                permDistrictCd,
                permSubDistrictCd,
                permVillageOrTown,
                permCityCd,
                permHouseNo,
                permStreet,
                permLocation,
                permPinCode,
                stayPeriodYear,
                stayPeriodMonth,
                reference,
                referenceType,
                llValidUpto,
                refRTOCode,
                bioId,
                allClassOfVehicles,
                selectedString,
                selectedCovsList,
                willingToDonate,
                allowNewAddr,
                applCatg,
                applDate,
                llLicenceNo
            ).toString()
        )
        val response = repository.confirmFinalSubmit(requestBody)
        response.enqueue(object : Callback<FinalSubmitResponseModal> {
            override fun onResponse(
                call: Call<FinalSubmitResponseModal>,
                response: Response<FinalSubmitResponseModal>
            ) {
                try {
                    finalSubmit.postValue(response.body())
                } catch (err: Exception) {
                    err.printStackTrace()
                }
            }

            override fun onFailure(call: Call<FinalSubmitResponseModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }
*/

    fun finalSubmit(
        licenceFromState: String,
        licenceFromRTO: String,
        jurisdiction: String,
        fName: String,
        mName: String,
        lName: String,
        fullName: String,
        relationType: String,
        relationFName: String,
        relationMName: String,
        relationLName: String,
        aadharNo: String,
        gender: String,
        dob: String,
        placeBirth: String,
        countryBirth: String,
        eduQualCode: String,
        bloodGroup: String,
        phoneNo: String,
        mobileNo: String,
        email: String,
        altMobileNo: String,
        idMark: String,
        idMark2: String,
        applNo: String,
        preState: String,
        presDistrictCd: String,
        presSubDistrictCd: String,
        presVillageOrTown: String,
        presCityCd: String,
        presHouseNo: String,
        presStreet: String,
        presLocation: String,
        presPinCode: String,
        permState: String,
        permDistrictCd: String,
        permSubDistrictCd: String,
        permVillageOrTown: String,
        permCityCd: String,
        permHouseNo: String,
        permStreet: String,
        permLocation: String,
        permPinCode: String,
        stayPeriodYear: String,
        stayPeriodMonth: String,
        reference: String,
        referenceType: String,
        llValidUpto: String,
        refRTOCode: String,
        bioId: String,
        allClassOfVehicles: String,
        selectedString: String,
        selectedCovsList: ArrayList<SelectedCovListModal>,
        willingToDonate: String,
        allowNewAddr: String,
        applCatg: String,
        applDate: String,
        llLicenceNo: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            getFinalSubmitParams(
                licenceFromState,
                licenceFromRTO,
                jurisdiction,
                fName,
                mName,
                lName,
                fullName,
                relationType,
                relationFName,
                relationMName,
                relationLName,
                aadharNo,
                gender,
                dob,
                placeBirth,
                countryBirth,
                eduQualCode,
                bloodGroup,
                phoneNo,
                mobileNo,
                email,
                altMobileNo,
                idMark,
                idMark2,
                applNo,
                preState,
                presDistrictCd,
                presSubDistrictCd,
                presVillageOrTown,
                presCityCd,
                presHouseNo,
                presStreet,
                presLocation,
                presPinCode,
                permState,
                permDistrictCd,
                permSubDistrictCd,
                permVillageOrTown,
                permCityCd,
                permHouseNo,
                permStreet,
                permLocation,
                permPinCode,
                stayPeriodYear,
                stayPeriodMonth,
                reference,
                referenceType,
                llValidUpto,
                refRTOCode,
                bioId,
                allClassOfVehicles,
                selectedString,
                selectedCovsList,
                willingToDonate,
                allowNewAddr,
                applCatg,
                applDate,
                llLicenceNo
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()

        val response = repository.confirmFinalSubmit(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response?.body()
                    var decryptedString =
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
                    Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mMd: FinalSubmitResponseModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            FinalSubmitResponseModal::class.java
                        )

                    Log.d("response", response?.body().toString())
                    finalSubmit.postValue(mMd)
                } catch (error: Exception) {
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }


    fun getEditInfoParams(applNo: String, dob: String): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("applicationNumber", applNo)
            obj.put("dateOfBirth", dob)
            obj.put("agentId", "mobSARATHI")
            obj.put("agentIpAddress", "10.248.210.8")
            obj.put("agentServiceName", "sarathiservice")
            obj.put("agentPwd", "657d1c758e2e95af0014e16f5109f933")

            return obj
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }

    fun getOtpParams(
        transCd: String,
        mobileNo: String,
        applNo: String,
        fullName: String,
        rtoCd: String
    ): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("transactionCode", transCd)
            obj.put("mobileNumber", mobileNo)
            obj.put("applicationNumber", applNo)
            obj.put("fullName", fullName)
            obj.put("licenceFromRTO", rtoCd)
            return obj
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }

    fun getConfirmOtpParams(
        transCd: String,
        applNo: String,
        enteredOtp: String,
        generatedOtp: String,
        reference: String
    ): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("transactionCode", transCd)
            obj.put("applicationNumber", applNo)
            obj.put("enteredOTP", enteredOtp)
            obj.put("generatedOTP", generatedOtp)
            obj.put("reference", reference)
            return obj
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }

    fun getCommonParams(): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("agentId", "mobSARATHI")
            obj.put("agentIpAddress", "10.248.210.8")
            obj.put("agentServiceName", "sarathiservice")
            obj.put("agentPwd", "657d1c758e2e95af0014e16f5109f933")

            return obj
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }

    fun getFinalSubmitParams(
        licenceFromState: String,
        licenceFromRTO: String,
        jurisdiction: String,
        fName: String,
        mName: String,
        lName: String,
        fullName: String,
        relationType: String,
        relationFName: String,
        relationMName: String,
        relationLName: String,
        aadharNo: String,
        gender: String,
        dob: String,
        placeBirth: String,
        countryBirth: String,
        eduQualCode: String,
        bloodGroup: String,
        phoneNo: String,
        mobileNo: String,
        email: String,
        altMobileNo: String,
        idMark: String,
        idMark2: String,
        applNo: String,
        preState: String,
        presDistrictCd: String,
        presSubDistrictCd: String,
        presVillageOrTown: String,
        presCityCd: String,
        presHouseNo: String,
        presStreet: String,
        presLocation: String,
        presPinCode: String,
        permState: String,
        permDistrictCd: String,
        permSubDistrictCd: String,
        permVillageOrTown: String,
        permCityCd: String,
        permHouseNo: String,
        permStreet: String,
        permLocation: String,
        permPinCode: String,
        stayPeriodYear: String,
        stayPeriodMonth: String,
        reference: String,
        referenceType: String,
        llValidUpto: String,
        refRTOCode: String,
        bioId: String,
        allClassOfVehicles: String,
        selectedString: String,
        selectedCovsList: ArrayList<SelectedCovListModal>,
        willingToDonate: String,
        allowNewAddr: String,
        applCatg: String,
        applDate: String,
        llLicenceNo: String
    ): JSONObject {
        try {
            val obj = JSONObject()
            val selectedCovArray = JSONArray(Gson().toJson(selectedCovsList))
            obj.put("licenceFromStateCode", licenceFromState)
            obj.put("licenceFromRTOCode", licenceFromRTO)
            obj.put("jurisdiction", jurisdiction)
            obj.put("fname", fName)
            obj.put("mname", mName)
            obj.put("lname", lName)
            obj.put("fullName", fullName)
            obj.put("relationType", relationType)
            obj.put("swdFname", relationFName)
            obj.put("swdMname", relationMName)
            obj.put("swdLname", relationLName)
            obj.put("aadharNumber", aadharNo)
            //obj.put("nprNumber", nprNumber)
            obj.put("gender", gender)
            obj.put("dateOfBirth", dob)
            obj.put("placeOfBirth", placeBirth)
            obj.put("countryOfBirthCode", countryBirth)
            obj.put("eduQualCode", eduQualCode)
            obj.put("bloodGroupCode", bloodGroup)
            obj.put("phoneNumber", phoneNo)
            obj.put("mobileNumber", mobileNo)
            obj.put("email", email)
            obj.put("altMobileNumber", altMobileNo)
            obj.put("idMarks1", idMark)
            obj.put("idMarks2", idMark2)
            obj.put("applicationNumber", applNo)
            obj.put("presState", preState)
            obj.put("presDistrictCode", presDistrictCd)
            obj.put("presSubDistrictCode", presSubDistrictCd)
            obj.put("presVillageOrTown", presVillageOrTown)
            obj.put("presCityCode", presCityCd)
            obj.put("presHouseNo", presHouseNo)
            obj.put("presStreet", presStreet)
            obj.put("presLocation", presLocation)
            obj.put("presPinCode", presPinCode)
            obj.put("permState", permState)
            obj.put("permDistrictCode", permDistrictCd)
            obj.put("permSubDistrictCode", permSubDistrictCd)
            obj.put("permVillageOrTown", permVillageOrTown)
            obj.put("permCityCode", permCityCd)
            obj.put("permHouseNo", permHouseNo)
            obj.put("permStreet", permStreet)
            obj.put("permLocation", permLocation)
            obj.put("permPinCode", permPinCode)
            obj.put("stayPeriodYears", stayPeriodYear)
            obj.put("stayPeriodMonths", stayPeriodMonth)
            obj.put("reference", reference)
            obj.put("applDate", applDate)
            obj.put("referenceType", referenceType)
            obj.put("llValidUpto", llValidUpto)
            obj.put("llRefRTOCode", refRTOCode)
            obj.put("bioId", bioId)
            obj.put("allClassOfVehicles", allClassOfVehicles)
            obj.put("selectedString", selectedString)
            obj.put("selectedCovsList", selectedCovArray)
            obj.put("willingToDonate", willingToDonate)
            obj.put("allowNewAddr", allowNewAddr)
            obj.put("applCatg", applCatg)
            obj.put("llLicenceNo", llLicenceNo)
            return obj
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return JSONObject()
    }


}