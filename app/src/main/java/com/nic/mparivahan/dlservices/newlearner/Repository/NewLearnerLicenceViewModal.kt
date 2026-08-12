package com.nic.mparivahan.dlservices.ui.newlearner.Repository

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.newlearner.DataClass.CampResponseModal
import com.nic.mparivahan.dlservices.newlearner.DataClass.CheckPhotoSignResponseModal
import com.nic.mparivahan.dlservices.newlearner.DataClass.DownloadLLResponseModal
import com.nic.mparivahan.dlservices.newlearner.DataClass.SubmittedLLResponseModal
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONArray
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.math.BigInteger
import java.util.*

class NewLearnerLicenceViewModal constructor(private val repository: NewLLRepository) :
    ViewModel() {

    val responseModal = MutableLiveData<LearnerLicenceClassResponseModal>()
    val drivingSchoolModal = MutableLiveData<DrivingSchoolResponseModal>()
    val countryModal = MutableLiveData<CountryResponseModal>()
    val educationQualModal = MutableLiveData<EducationQualResponseModal>()
    val bloodGroupModal = MutableLiveData<BloodGroupResponseModal>()
    val submittedLLModal = MutableLiveData<SubmittedLLResponseModal>()
    val checkPhotoSignResponseModal = MutableLiveData<CheckPhotoSignResponseModal>()
    val downloadLLResponseModal = MutableLiveData<DownloadLLResponseModal>()
	val campListResponseModal = MutableLiveData<CampResponseModal>()
    val errorM = MutableLiveData<String>()

    /*fun checkLLDownloadStatus(applicationNo: String, dob: String) {
        try {
            val obj = JSONObject()
            obj.put("applno", applicationNo)
            obj.put("dob", dob)

            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(), obj.toString()
            )
            val response = repository.checkDownloadLL(requestBody)

            response.enqueue(object : Callback<DownloadLLResponseModal> {
                override fun onResponse(
                    call: Call<DownloadLLResponseModal>,
                    response: Response<DownloadLLResponseModal>
                ) {
                    try {

                        downloadLLResponseModal.postValue(response.body())

                    } catch (erro: Exception) {
                        errorM.postValue("error")
                    }
                }

                override fun onFailure(call: Call<DownloadLLResponseModal>, t: Throwable) {
                    errorM.postValue("error")
                }
            })
        }catch (e: Exception){
            e.printStackTrace()
            errorM.postValue("error")
        }

    }*/

    /*fun getLearnerLicenceClass(stateCd: String, age: Int, educationQual: Int) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"), getParam(stateCd, age, educationQual).toString()
        )
        val response = repository.getLearnerLicenceClass(requestBody)

        response.enqueue(object : Callback<LearnerLicenceClassResponseModal> {
            override fun onResponse(
                call: Call<LearnerLicenceClassResponseModal>?,
                response: Response<LearnerLicenceClassResponseModal>?
            ) {
                try {

                    responseModal.postValue(response?.body())

                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<LearnerLicenceClassResponseModal>?, t: Throwable?) {
                //  Log.d("dl_response2","response?.body().toString()")
                errorM.postValue("error")
            }
        })
    }

    fun getDrivingSchoolData(stateCd: String) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"), getDrivingSchoolParam(stateCd).toString()
        )
        val response = repository.getDrivingSchool(requestBody)
        response.enqueue(object : Callback<DrivingSchoolResponseModal>{
            override fun onResponse(
                call: Call<DrivingSchoolResponseModal>,
                response: Response<DrivingSchoolResponseModal>
            ) {
                try {
                    drivingSchoolModal.postValue(response.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<DrivingSchoolResponseModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun getCountryList() {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"), getCommonParams().toString()
        )
        val response = repository.getCountry(requestBody)
        response.enqueue(object : Callback<CountryResponseModal>{
            override fun onResponse(
                call: Call<CountryResponseModal>,
                response: Response<CountryResponseModal>
            ) {
                try {
                    countryModal.postValue(response.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<CountryResponseModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun getEducationQualification() {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"), getCommonParams().toString()
        )
        val response = repository.getEducationQualification(requestBody)
        response.enqueue(object : Callback<EducationQualResponseModal>{
            override fun onResponse(
                call: Call<EducationQualResponseModal>,
                response: Response<EducationQualResponseModal>
            ) {
                try {
                    educationQualModal.postValue(response.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<EducationQualResponseModal>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun getBloodGroup() {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"), getCommonParams().toString()
        )
        val response = repository.getBloodGroupData(requestBody)
        response.enqueue(object : Callback<BloodGroupResponseModal>{
            override fun onResponse(
                call: Call<BloodGroupResponseModal>,
                response: Response<BloodGroupResponseModal>
            ) {
                try {
                    bloodGroupModal.postValue(response.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<BloodGroupResponseModal>, t: Throwable) {
                errorM.postValue("error")
            }
        })
    }

    fun submitNewLL(stateCd: String, rtoCd: String, applicationFName: String, applicationMName: String, applicationSName: String, relationType: String,
                    relationFName: String, relationMName: String, relationLName: String, fullName: String, gender: String, dob: String, birthPlace: String, countryCd: String,
                    eduQualification: String, bloodGroup: String, landlineNo: String, emailId: String, mobileNo: String, altMobileNo: String, idMark1:String, idMark2: String,
                    preState: String, preDistrict: String, preSubDist: String, preVillageName: String, preTownName: String, preHouseNo: String, preStreet: String, prePinCode: String,
                    preYear: String, preMonth: String, perState: String, perDist: String, perSubDist: String, perVillage: String, perTown: String, perHouseNo: String, perStreet: String, perPinCd: String,
                    covList: ArrayList<String>, organsDonation: String, presVillageOrTown: String, perVillageOrTown: String, fromDSchool: String, applCatg: String, drivingSchoolDetails: JSONArray) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"), getNewLLParams(stateCd, rtoCd, applicationFName, applicationMName, applicationSName, relationType, relationFName, relationMName, relationLName, fullName, gender, dob, birthPlace, countryCd, eduQualification, bloodGroup, landlineNo, emailId, mobileNo, altMobileNo, idMark1, idMark2, preState, preDistrict, preSubDist, preVillageName, preTownName, preHouseNo, preStreet, prePinCode, preYear, preMonth, perState, perDist, perSubDist, perVillage, perTown, perHouseNo, perStreet, perPinCd, covList, organsDonation, presVillageOrTown, perVillageOrTown, fromDSchool, applCatg, drivingSchoolDetails).toString()
        )
        val response = repository.postNewLL(requestBody)
        response.enqueue(object : Callback<SubmittedLLResponseModal>{
            override fun onResponse(
                call: Call<SubmittedLLResponseModal>,
                response: Response<SubmittedLLResponseModal>
            ) {
                try {
                    submittedLLModal.postValue(response.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SubmittedLLResponseModal>, t: Throwable) {
                errorM.postValue("error")
            }
        })
    }
*/
    //Napix Api Modal

    fun getLearnerLicenceClass(stateCd: String, age: Int, educationQual: Int, applCatg: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            getParam(stateCd, age, educationQual, applCatg).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getLearnerLicenceClass(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {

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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val learnerLicenceClassModal: LearnerLicenceClassResponseModal =
                        gson.fromJson(
                            decryptedString,
                            LearnerLicenceClassResponseModal::class.java
                        )

                    Log.d("response", response.body().toString())
                    responseModal.postValue(learnerLicenceClassModal)

                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                //  Log.d("dl_response2","response?.body().toString()")
                errorM.postValue("error")
            }
        })
    }

    fun getDrivingSchoolData(stateCd: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getDrivingSchoolParam(stateCd).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getDrivingSchool(requestBody, currentTime)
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val drivingSchoolResModal: DrivingSchoolResponseModal =
                        gson.fromJson(
                            decryptedString,
                            DrivingSchoolResponseModal::class.java
                        )

                    Log.d("response", response.body().toString())
                    drivingSchoolModal.postValue(drivingSchoolResModal)

                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun getBloodGroup() {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getCommonParams().toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getBloodGroupData(requestBody, currentTime)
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val mBloodGroupResponseModal: BloodGroupResponseModal =
                        gson.fromJson(
                            decryptedString,
                            BloodGroupResponseModal::class.java
                        )

                    Log.d("response", response.body().toString())
                    bloodGroupModal.postValue(mBloodGroupResponseModal)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun getEducationQualification() {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getCommonParams().toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getEducationQualification(requestBody, currentTime)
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val educationQualResponse: EducationQualResponseModal =
                        gson.fromJson(
                            decryptedString,
                            EducationQualResponseModal::class.java
                        )

                    Log.d("response", response.body().toString())
                    educationQualModal.postValue(educationQualResponse)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun getCountryList() {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getCommonParams().toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getCountry(requestBody, currentTime)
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val countryResponseModal: CountryResponseModal =
                        gson.fromJson(
                            decryptedString,
                            CountryResponseModal::class.java
                        )

                    Log.d("response", response.body().toString())
                    countryModal.postValue(countryResponseModal)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun submitNewLL(
        stateCd: String,
        rtoCd: String,
        applicationFName: String,
        applicationMName: String,
        applicationSName: String,
        relationType: String,
        relationFName: String,
        relationMName: String,
        relationLName: String,
        fullName: String,
        gender: String,
        dob: String,
        birthPlace: String,
        countryCd: String,
        eduQualification: String,
        bloodGroup: String,
        landlineNo: String,
        emailId: String,
        mobileNo: String,
        altMobileNo: String,
        idMark1: String,
        idMark2: String,
        preState: String,
        preDistrict: String,
        preSubDist: String,
        preVillageName: String,
        preTownName: String,
        preHouseNo: String,
        preStreet: String,
        prePinCode: String,
        preYear: String,
        preMonth: String,
        perState: String,
        perDist: String,
        perSubDist: String,
        perVillage: String,
        perTown: String,
        perHouseNo: String,
        perStreet: String,
        perPinCd: String,
        covList: ArrayList<String>,
        organsDonation: String,
        presVillageOrTown: String,
        perVillageOrTown: String,
        fromDSchool: String,
        applCatg: String,
        drivingSchoolDetails: JSONArray,
        ekycId: String,
        ekycFlag: Boolean,
        aadhaarPhoto: String,
        form1Value: String,
		cmCampDesc: String,
        cmType: String,
        form1SubmittedValue: JSONArray
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            getNewLLParams(
                stateCd,
                rtoCd,
                applicationFName,
                applicationMName,
                applicationSName,
                relationType,
                relationFName,
                relationMName,
                relationLName,
                fullName,
                gender,
                dob,
                birthPlace,
                countryCd,
                eduQualification,
                bloodGroup,
                landlineNo,
                emailId,
                mobileNo,
                altMobileNo,
                idMark1,
                idMark2,
                preState,
                preDistrict,
                preSubDist,
                preVillageName,
                preTownName,
                preHouseNo,
                preStreet,
                prePinCode,
                preYear,
                preMonth,
                perState,
                perDist,
                perSubDist,
                perVillage,
                perTown,
                perHouseNo,
                perStreet,
                perPinCd,
                covList,
                organsDonation,
                presVillageOrTown,
                perVillageOrTown,
                fromDSchool,
                applCatg,
                drivingSchoolDetails,
                ekycId,
                ekycFlag,
                aadhaarPhoto,
                form1Value,
				cmCampDesc,
                cmType,
                form1SubmittedValue
            ).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.postNewLL(requestBody, currentTime)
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val submitLLRes: SubmittedLLResponseModal =
                        gson.fromJson(
                            decryptedString,
                            SubmittedLLResponseModal::class.java
                        )

                    Log.d("response", response.body().toString())
                    submittedLLModal.postValue(submitLLRes)
                } catch (error: Exception) {
                    Log.e("Exception", error.message!!)
                    Log.e("Local Msg", error.localizedMessage!!)
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")

                Log.e("Exception", t.message!!)
                Log.e("Local Msg", t.localizedMessage!!)
            }
        })
    }

    fun checkApplicantPhotoSign(applicationNo: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getPhotoSignReqParam(applicationNo).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.checkPhotoSign(requestBody, currentTime)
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
                    Log.d("submit_response", decryptedString)
                    val gson = Gson()
                    val responseModal: CheckPhotoSignResponseModal =
                        gson.fromJson(
                            decryptedString,
                            CheckPhotoSignResponseModal::class.java
                        )

                    Log.d("response", response.body().toString())
                    checkPhotoSignResponseModal.postValue(responseModal)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorM.postValue("error")
            }

        })
    }

    fun checkLLDownloadStatus(applicationNo: String, dob: String) {
        try {
            val obj = JSONObject()
            obj.put("applno", applicationNo)
            obj.put("dob", dob)
            //obj.put("enc", true)

            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(), obj.toString()
            )
            val currentTime = System.currentTimeMillis().toString()
            val response = repository.validateApplNoForDownloadLL(requestBody, currentTime)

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
                        Log.d("submit_response", decryptedString)
                        val gson = Gson()
                        val responseModal: DownloadLLResponseModal =
                            gson.fromJson(
                                decryptedString,
                                DownloadLLResponseModal::class.java
                            )

                        Log.d("response", response.body().toString())
                        downloadLLResponseModal.postValue(responseModal)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        errorM.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    errorM.postValue("error")
                }
            })
        } catch (e: Exception) {
            e.printStackTrace()
            errorM.postValue("error")
        }

    }
	
	fun getAllCampList(rtoCd: String) {
        try {
            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(), getParamsForCamp(rtoCd).toString()
            )
            val currentTime = System.currentTimeMillis().toString()
            val response = repository.getCampList(requestBody, currentTime)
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
                        Log.d("submit_response", decryptedString)
                        val gson = Gson()
                        val responseModal: CampResponseModal =
                            gson.fromJson(
                                decryptedString,
                                CampResponseModal::class.java
                            )

                        Log.d("response", response.body().toString())
                        campListResponseModal.postValue(responseModal)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        errorM.postValue("error")
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    errorM.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
            errorM.postValue("error")
        }

    }

    fun getParam(stateCd: String, age: Int, educationQual: Int, applCat: String): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("stCode", stateCd)
            obj.put("age", age)
            obj.put("eduQual", educationQual)
            obj.put("applicantCatg", applCat)
            obj.put("agentId", "mobSARATHI")
            obj.put("agentIpAddress", "10.248.210.8")
            obj.put("agentServiceName", "sarathiservice")
            obj.put("agentPwd", "657d1c758e2e95af0014e16f5109f933")
            Log.v("Req Cov", obj.toString())
            return obj
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }

    fun getDrivingSchoolParam(stateCd: String): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("stCode", stateCd)
            obj.put("agentId", "mobSARATHI")
            obj.put("agentIpAddress", "10.248.210.8")
            obj.put("agentServiceName", "sarathiservice")
            obj.put("agentPwd", "657d1c758e2e95af0014e16f5109f933")
            Log.v("Driving School", obj.toString())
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

    fun getPhotoSignReqParam(applNo: String): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("aiApplno", applNo)
            return obj
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }

    fun getNewLLParams(
        stateCd: String,
        rtoCd: String,
        applicationFName: String,
        applicationMName: String,
        applicationSName: String,
        relationType: String,
        relationFName: String,
        relationMName: String,
        relationLName: String,
        fullName: String,
        gender: String,
        dob: String,
        birthPlace: String,
        countryCd: String,
        eduQualification: String,
        bloodGroup: String,
        landlineNo: String,
        emailId: String,
        mobileNo: String,
        altMobileNo: String,
        idMark1: String,
        idMark2: String,
        preState: String,
        preDistrict: String,
        preSubDist: String,
        preVillageName: String,
        preTownName: String,
        preHouseNo: String,
        preStreet: String,
        prePinCode: String,
        preYear: String,
        preMonth: String,
        perState: String,
        perDist: String,
        perSubDist: String,
        perVillage: String,
        perTown: String,
        perHouseNo: String,
        perStreet: String,
        perPinCd: String,
        covList: ArrayList<String>,
        organsDonation: String,
        presVillageOrTown: String,
        perVillageOrTown: String,
        fromDSchool: String,
        applCatg: String,
        drivingSchoolDetails: JSONArray,
        ekycId: String,
        ekycFlag: Boolean,
        aadhaarPhoto: String,
        form1Value: String,
		cmCampDesc: String,
        cmType: String,
        form1SubmittedValue: JSONArray
    ): JSONObject {
        try {


            val random = Random()
            var number: BigInteger
            do {
                number = BigInteger(60, random) // 60 bits ≈ 18 decimal digits
            } while (number.toString().length != 18)

            val obj = JSONObject()
            val array = JSONArray(Gson().toJson(covList))
            obj.put("agentId", "mobSARATHI")
            obj.put("agentIpAddress", "10.248.210.8")
            obj.put("agentServiceName", "sarathiservice")
            obj.put("agentPwd", "657d1c758e2e95af0014e16f5109f933")
            obj.put("licenseType", "newLicence")
            obj.put("stCode", stateCd)
            obj.put("rtoCode", rtoCd)
            obj.put("applFirstName", applicationFName)
            obj.put("applMiddleName", applicationMName)
            obj.put("applLastName", applicationSName)
            obj.put("relationType", relationType)
            obj.put("relFirstName", relationFName)
            obj.put("relMiddleName", relationMName)
            obj.put("relLastName", relationLName)
            obj.put("applFullName", fullName)
            obj.put("gender", gender)
            obj.put("applDateOfBirth", dob)
            obj.put("applBirthPlace", birthPlace)
            obj.put("applBirthCountry", countryCd)
            obj.put("eduQual", eduQualification)
            obj.put("bloodGroup", bloodGroup)
            obj.put("phoneNumber", landlineNo)
            obj.put("email", emailId)
            obj.put("mobileNumber", mobileNo)
            if (ekycId == "") {
                obj.put("aadhaarMobileNumber", mobileNo)
            } else {
                obj.put("aadhaarMobileNumber", "")
            }
            obj.put("altMobileNumber", altMobileNo)
            obj.put("idMarks1", idMark1)
            obj.put("idMarks2", idMark2)
            obj.put("presState", preState)
            obj.put("presDistrict", preDistrict)
            obj.put("presSubDistrict", preSubDist)
            obj.put("presVillageName", preVillageName)
            obj.put("presTownName", preTownName)
            obj.put("presHouseNo", preHouseNo)
            obj.put("presStreet", preStreet)
            obj.put("presPincode", prePinCode)
            obj.put("presAddrDurYears", preYear)
            obj.put("presAddrDurMonths", preMonth)
            obj.put("perState", perState)
            obj.put("perDistrict", perDist)
            obj.put("perSubDistrict", perSubDist)
            obj.put("perVillageName", perVillage)
            obj.put("perTownName", perTown)
            obj.put("perHouseNo", perHouseNo)
            obj.put("perStreet", perStreet)
            obj.put("perPincode", perPinCd)
            obj.put("selectedCovsList", array)
            obj.put("organsDonation", organsDonation)
            obj.put("presVillageOrTown", presVillageOrTown)
            obj.put("permVillageOrTown", perVillageOrTown)
            obj.put("fromDschool", fromDSchool)
            obj.put("applCatg", applCatg)
            obj.put("eKycFlag", ekycFlag)
            obj.put("applAddress", "")
            obj.put("applAddress1", "")
            obj.put("applAddress2", "")
			obj.put("cmCampDesc", cmCampDesc)
            obj.put("cmType", cmType)
            obj.put("form1Enable", form1Value)
            obj.put("formOneDetails", form1SubmittedValue)
            obj.put("dsTrainedCovsDetails", drivingSchoolDetails)
            obj.put("applicantPhoto", aadhaarPhoto)
            obj.put("eKycId", number)

            val maxLogSize = 1000
            for (i in 0..obj.toString().length / maxLogSize) {
                val start = i * maxLogSize
                var end = (i + 1) * maxLogSize
                end = if (end > obj.toString().length) obj.toString().length else end
                Log.v("req_ll", obj.toString().substring(start, end))
            }

            return obj


        } catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }
	
	fun getParamsForCamp(rtoCampValue: String): JSONObject {
        try {
            val obj = JSONObject()
            obj.put("cmRtoCode", rtoCampValue)
            obj.put("agentId", "mobSARATHI")
            obj.put("agentIpAddress", "10.248.210.8")
            obj.put("agentServiceName", "sarathiservice")
            obj.put("agentPwd", "657d1c758e2e95af0014e16f5109f933")
            Log.v("Driving School", obj.toString())
            return obj
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return JSONObject()

    }



}