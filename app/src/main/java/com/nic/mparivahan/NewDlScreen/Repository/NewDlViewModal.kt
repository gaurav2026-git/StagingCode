package com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.OtpVerifyResult
import com.nic.mparivahan.Account.Model.ResendOtp
import com.nic.mparivahan.Account.Model.SendOtpResult
import com.nic.mparivahan.NewDlScreen.Modal.CheckLLExitModal
import com.nic.mparivahan.NewDlScreen.Modal.DrivingClassRequestModal
import com.nic.mparivahan.NewDlScreen.Modal.DrivingSchoolModal
import com.nic.mparivahan.NewDlScreen.Modal.SubmitDlResponseModal
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Modal.CheckApplicationEligibilityModal
import com.nic.mparivahan.dlservices.utilities.DlServicesUtilFields
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONArray
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import kotlin.collections.ArrayList

class NewDlViewModal constructor(private val repository: NewDlRepository) : ViewModel() {

    val checkLLEligibility = MutableLiveData<CheckLLExitModal>()
    val dSchoolModal = MutableLiveData<DrivingSchoolModal>()
    val errorM = MutableLiveData<String>()
    val submitDlResponse = MutableLiveData<SubmitDlResponseModal>()

    /*fun checkLLExitOrNot(enteredLlNo: String, dob: String) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"), getEditInfoParams(enteredLlNo, dob).toString()
        )
        val response = repository.checkLLExit(requestBody)
        response.enqueue(object : Callback<CheckLLExitModal> {
            override fun onResponse(
                call: Call<CheckLLExitModal>,
                response: Response<CheckLLExitModal>
            ) {
                try {
                    checkLLEligibility.postValue(response.body())
                } catch (err: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<CheckLLExitModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun getAllDSchoolList(stateName: String) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"), getDSchoolParams(stateName).toString()
        )

        val request = repository.getDrivingSchoolList(requestBody)
        request.enqueue(object : Callback<DrivingSchoolModal> {
            override fun onResponse(
                call: Call<DrivingSchoolModal>,
                response: Response<DrivingSchoolModal>
            ) {
                try {
                    dSchoolModal.postValue(response.body())
                } catch (e: Exception) {
                    e.printStackTrace()
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<DrivingSchoolModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }*/

    /*fun submitDlRequest(
        llNo: String,
        dob: String,
        llFromRTO1: String,
        llFromState1: String,
        aadharFlag: String,
        ekycId: String,
        userId: String,
        fName: String,
        mName: String,
        lName: String,
        relationType: String,
        relationFName: String,
        relationMName: String,
        relationLName: String,
        aadharNo: String,
        fullName: String,
        gender: String,
        dateOfBirth: String,
        nprNo: String,
        placeOfBirth: String,
        countryOfBirth: String,
        eduQual: String,
        bloodGroup: String,
        email: String,
        mobileNo: String,
        altMobileNo: String,
        idMark1: String,
        idMark2: String,
        llToDlState: String,
        llToDlRto: String,
        presState: String,
        presDist: String,
        presSubDist: String,
        presPincode: String,
        presHNo: String,
        presVillTown: String,
        presStreet: String,
        presCity: String,
        presLoc: String,
        presSameAsPerm: String,
        permState: String,
        permDist: String,
        permSubDistr: String,
        permPincode: String,
        permHNo: String,
        permVillOrTown: String,
        permStreet: String,
        permCity: String,
        permLoc: String,
        permStayMonth: String,
        permStayYear: String,
        age: String,
        onlyEditAdd: Boolean,
        editAddLL: Boolean,
        selectedCov: String,
        dSchoolList: ArrayList<DrivingClassRequestModal>
    ) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            getSubmitParams(
                llNo,
                dob,
                llFromRTO1,
                llFromState1,
                aadharFlag,
                ekycId,
                userId,
                fName,
                mName,
                lName,
                relationType,
                relationFName,
                relationMName,
                relationLName,
                aadharNo,
                fullName,
                gender,
                dateOfBirth,
                nprNo,
                placeOfBirth,
                countryOfBirth,
                eduQual,
                bloodGroup,
                email,
                mobileNo,
                altMobileNo,
                idMark1,
                idMark2,
                llToDlState,
                llToDlRto,
                presState,
                presDist,
                presSubDist,
                presPincode,
                presHNo,
                presVillTown,
                presStreet,
                presCity,
                presLoc,
                presSameAsPerm,
                permState,
                permDist,
                permSubDistr,
                permPincode,
                permHNo,
                permVillOrTown,
                permStreet,
                permCity,
                permLoc,
                permStayMonth,
                permStayYear,
                age,
                onlyEditAdd,
                editAddLL,
                selectedCov,
                dSchoolList
            ).toString()
        )

        val request = repository.submitRequest(requestBody)
        request.enqueue(object : Callback<SubmitDlResponseModal>{
            override fun onResponse(
                call: Call<SubmitDlResponseModal>,
                response: Response<SubmitDlResponseModal>
            ) {
                try {
                    submitDlResponse.postValue(response.body())
                }catch (e: java.lang.Exception){
                    e.printStackTrace()
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SubmitDlResponseModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }*/

    fun getEditInfoParams(llNo: String, dob: String): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("learningLicence", llNo)
            obj.put("dateOfBirth", dob)
            obj.put("agentId", "UmangOD")
            obj.put("agentIpAddress", "164.100.161.142")
            obj.put("agentServiceName", "SarathiMobileService")
            obj.put("agentPwd", "2335647e653c970102713f68f6aad970")

            return obj
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }

    fun getDSchoolParams(stateName: String): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("llFromState1", stateName)
            obj.put("llToDLState", stateName)
            obj.put("dsListFlag", "true")
            obj.put("agentId", "UmangOD")
            obj.put("agentIpAddress", "164.100.161.142")
            obj.put("agentServiceName", "SarathiMobileService")
            obj.put("agentPwd", "2335647e653c970102713f68f6aad970")

            return obj
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }

    fun getSubmitParams(
        llNo: String,
        dob: String,
        llFromRTO1: String,
        llFromState1: String,
        aadharFlag: String,
        ekycId: String,
        userId: String,
        fName: String,
        mName: String,
        lName: String,
        relationType: String,
        relationFName: String,
        relationMName: String,
        relationLName: String,
        aadharNo: String,
        fullName: String,
        gender: String,
        dateOfBirth: String,
        nprNo: String,
        placeOfBirth: String,
        countryOfBirth: String,
        eduQual: String,
        bloodGroup: String,
        email: String,
        mobileNo: String,
        altMobileNo: String,
        idMark1: String,
        idMark2: String,
        llToDlState: String,
        llToDlRto: String,
        presState: String,
        presDist: String,
        presSubDist: String,
        presPincode: String,
        presHNo: String,
        presVillTown: String,
        presStreet: String,
        presCity: String,
        presLoc: String,
        presSameAsPerm: String,
        permState: String,
        permDist: String,
        permSubDistr: String,
        permPincode: String,
        permHNo: String,
        permVillOrTown: String,
        permStreet: String,
        permCity: String,
        permLoc: String,
        permStayMonth: String,
        permStayYear: String,
        age: String,
        onlyEditAdd: Boolean,
        editAddLL: Boolean,
        selectedCov: String,
        dSchoolList: ArrayList<DrivingClassRequestModal>
    ) : JSONObject {
        try {
            val obj = JSONObject()
            var selectedDSchool = JSONArray()
            if (dSchoolList.size > 0) {
                selectedDSchool = JSONArray(Gson().toJson(dSchoolList))
            }

            obj.put("agentId", "UmangDL")
            obj.put("agentIpAddress", "164.100.161.142")
            obj.put("agentServiceName", "SarathiMobileService")
            obj.put("agentPwd", "2335647e653c970102713f68f6aad970")
            obj.put("learningLicence", llNo)
            obj.put("dOB", dob)
            obj.put("llFromRTO1", llFromRTO1)
            obj.put("llFromState1", llFromState1)
            obj.put("aadharflag", aadharFlag)
            obj.put("ekycId", ekycId)
            obj.put("userId", userId)
            obj.put("fname", fName)
            obj.put("mname", mName)
            obj.put("lname", lName)
            obj.put("relationType", relationType)
            obj.put("swdfName", relationFName)
            obj.put("swdmName", relationMName)
            obj.put("swdlName", relationLName)
            obj.put("aadharNumber", aadharNo)
            obj.put("newFullName", fullName)
            obj.put("gender", gender)
            obj.put("dateOfBirth", dateOfBirth)
            obj.put("nprnumber", nprNo)
            obj.put("placeOfBirth", placeOfBirth)
            obj.put("countryOfBirth", countryOfBirth)
            obj.put("eduQual", eduQual)
            obj.put("bloodGroup", bloodGroup)
            obj.put("email", email)
            obj.put("mobileNumber", mobileNo)
            obj.put("alternatemobileNumber", altMobileNo)
            obj.put("idMarks1", idMark1)
            obj.put("idMarks2", idMark2)
            obj.put("llToDLState", llToDlState)
            obj.put("llToDLRto", llToDlRto)
            obj.put("presState", presState)
            obj.put("presDistrict", presDist)
            obj.put("presSubDistrict", presSubDist)
            obj.put("presPinCode", presPincode)
            obj.put("presHouseNo", presHNo)
            obj.put("presVillageOrTown", presVillTown)
            obj.put("presStreet", presStreet)
            obj.put("presCity", presCity)
            obj.put("presLocation", presLoc)
            obj.put("presSameAsPerm", presSameAsPerm)
            obj.put("permState", permState)
            obj.put("permDistrict", permDist)
            obj.put("permSubDistrict", permSubDistr)
            obj.put("permPinCode", permPincode)
            obj.put("permHouseNo", permHNo)
            obj.put("permVillageOrTown", permVillOrTown)
            obj.put("permStreet", permStreet)
            obj.put("permCity", permCity)
            obj.put("permLocation", permLoc)
            obj.put("presStayMonths", permStayMonth)
            obj.put("presStayYears", permStayYear)
            obj.put("age", age)
            obj.put("onlyEditAddressLL", onlyEditAdd)
            obj.put("editAddressLL", editAddLL)
            obj.put("selectedCovs", selectedCov)
            obj.put("drivingSchoolDetforInput", selectedDSchool)
            Log.e("Obj", obj.toString())
            return obj
        }catch (e: java.lang.Exception){
            e.printStackTrace()
        }

        return JSONObject()
    }

    //For Napix Api
    fun checkLLExitOrNot(enteredLlNo: String, dob: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getEditInfoParams(enteredLlNo, dob).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.checkLLExit(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response.body()
                    val decryptedString =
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
                    val checkLLResponse: CheckLLExitModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            CheckLLExitModal::class.java
                        )

                    //Log.d("response", response?.body().toString())
                    checkLLEligibility.postValue(checkLLResponse)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun getAllDSchoolList(stateName: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getDSchoolParams(stateName).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val request = repository.getDrivingSchoolList(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response.body()
                    val decryptedString =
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
                    val drivingSchoolResponse: DrivingSchoolModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            DrivingSchoolModal::class.java
                        )

                    //Log.d("response", response?.body().toString())
                    dSchoolModal.postValue(drivingSchoolResponse)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun submitDlRequest(
        llNo: String,
        dob: String,
        llFromRTO1: String,
        llFromState1: String,
        aadharFlag: String,
        ekycId: String,
        userId: String,
        fName: String,
        mName: String,
        lName: String,
        relationType: String,
        relationFName: String,
        relationMName: String,
        relationLName: String,
        aadharNo: String,
        fullName: String,
        gender: String,
        dateOfBirth: String,
        nprNo: String,
        placeOfBirth: String,
        countryOfBirth: String,
        eduQual: String,
        bloodGroup: String,
        email: String,
        mobileNo: String,
        altMobileNo: String,
        idMark1: String,
        idMark2: String,
        llToDlState: String,
        llToDlRto: String,
        presState: String,
        presDist: String,
        presSubDist: String,
        presPincode: String,
        presHNo: String,
        presVillTown: String,
        presStreet: String,
        presCity: String,
        presLoc: String,
        presSameAsPerm: String,
        permState: String,
        permDist: String,
        permSubDistr: String,
        permPincode: String,
        permHNo: String,
        permVillOrTown: String,
        permStreet: String,
        permCity: String,
        permLoc: String,
        permStayMonth: String,
        permStayYear: String,
        age: String,
        onlyEditAdd: Boolean,
        editAddLL: Boolean,
        selectedCov: String,
        dSchoolList: ArrayList<DrivingClassRequestModal>
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            getSubmitParams(
                llNo,
                dob,
                llFromRTO1,
                llFromState1,
                aadharFlag,
                ekycId,
                userId,
                fName,
                mName,
                lName,
                relationType,
                relationFName,
                relationMName,
                relationLName,
                aadharNo,
                fullName,
                gender,
                dateOfBirth,
                nprNo,
                placeOfBirth,
                countryOfBirth,
                eduQual,
                bloodGroup,
                email,
                mobileNo,
                altMobileNo,
                idMark1,
                idMark2,
                llToDlState,
                llToDlRto,
                presState,
                presDist,
                presSubDist,
                presPincode,
                presHNo,
                presVillTown,
                presStreet,
                presCity,
                presLoc,
                presSameAsPerm,
                permState,
                permDist,
                permSubDistr,
                permPincode,
                permHNo,
                permVillOrTown,
                permStreet,
                permCity,
                permLoc,
                permStayMonth,
                permStayYear,
                age,
                onlyEditAdd,
                editAddLL,
                selectedCov,
                dSchoolList
            ).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val request = repository.submitRequest(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle>{
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response.body()
                    val decryptedString =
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
                    val submitDlRes: SubmitDlResponseModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            SubmitDlResponseModal::class.java
                        )

                    //Log.d("response", response?.body().toString())
                    submitDlResponse.postValue(submitDlRes)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }
}