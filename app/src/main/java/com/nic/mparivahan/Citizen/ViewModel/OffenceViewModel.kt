package com.nic.mparivahan.Citizen.ViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Citizen.Models.*
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.AccidentPojo
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.HospHistory
import com.nic.mparivahan.Citizen.Utility.OffenceUtilFields
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class OffenceViewModel (private val repository: OffenceSubmitRepository) : ViewModel() {

    var mSubmitOffenceReport = MutableLiveData<SubmitOffenceReport>()
    val errorMessage = MutableLiveData<String>()

    var mOffenceDetails = MutableLiveData<ComplaintList>()
    val mOffenceDetailsError = MutableLiveData<String>()

    val offences = MutableLiveData<GetOffenceList>()
    val offencesError = MutableLiveData<String>()

    val mSubmitOffenceFeedback = MutableLiveData<SaveVioFeedBack>()
    val mSaveViolationFeedBack = MutableLiveData<String>()

    val saveAccidentFeedback = MutableLiveData<SaveVioFeedBack>()
    val saveAccidentFeedbackError = MutableLiveData<String>()

    var mSubmitAccReport = MutableLiveData<SubmitOffenceReport>()
    val mSubmitAccError = MutableLiveData<String>()

    var mAccidentDetais = MutableLiveData<AccidentReportDetails>()
    val mErrormAccidentDetais = MutableLiveData<String>()

    var getAccidentFeedbacks = MutableLiveData<GetAccidentFeedbacks>()
    val errorAccidentFeedbacks = MutableLiveData<String>()

    var getTrafficFeedbacks = MutableLiveData<GetTrafficFeedback>()
    var getTrafficVoilationEvidence = MutableLiveData<GetViolationEvidenceResponse>()
    val errorTrafficFeedbacks = MutableLiveData<String>()

    var getLastViolation = MutableLiveData<GetLastViolation>()
    val errorGetLastViolation = MutableLiveData<String>()

    var getLastAccident = MutableLiveData<GetLastAccident>()
    val errorLastAccident = MutableLiveData<String>()

    var getDashboard = MutableLiveData<GetDashboardPojo>()
    val errorDashboard = MutableLiveData<String>()

    var getAccDashboard = MutableLiveData<GetDashboardPojo>()
    val errorAccDashboard = MutableLiveData<String>()

    var getStates = MutableLiveData<GetStated>()
    val errorStates = MutableLiveData<String>()

    val verifyVehicleNo = MutableLiveData<VerifyVehicleResponseModel>()
    val errorVerifyVehicleNo = MutableLiveData<String>()

    // new API changes
    var mAccDetais = MutableLiveData<HospHistory>()

    var getAccStates = MutableLiveData<AccidentPojo>()


    fun submitOffenceReport(
        userId: String,
        disticId: String,
        location: String,
        locLat: String,
        loc: String,
        locLong: String,
        offenceid: Int,
        regNo: String,
        remarks: String,
        stateCode: String,
        updatedByName: String,
        uploadedImgValue: String,
        imageFileName: String,
        uploadedVideoFilePath: String,
        videoFileName: String,
        rcVerified: Boolean,

        mid : String,
        did : String,
        tid : String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getRequestParam(
                userId,
                disticId,
                location,
                locLat,
                loc,
                locLong,
                offenceid,
                regNo,
                remarks,
                stateCode,
                updatedByName,
                uploadedImgValue,
                imageFileName,
                uploadedVideoFilePath,
                videoFileName,
                rcVerified,
                mid,  did,
                tid
            ).toString()
        )

        val response = repository.submitOffenceRequest(requestBody, currentTime)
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
                    Log.e("response", decryptedString)
                    val gson = Gson()
                    val mmSubmitOffenceReport: SubmitOffenceReport =
                        gson.fromJson(decryptedString.toString(), SubmitOffenceReport::class.java)

                    mSubmitOffenceReport.postValue(mmSubmitOffenceReport)
                } catch (error: Exception) {
                    Log.e("responsetimeout1", error.toString())
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                Log.e("responsetimeout2", t?.message.toString())

                errorMessage.postValue(t?.message)
            }
        })
    }


    fun offenceDetails(
        userId: String, startDate: String, endDate: String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getOffenceDetails(userId, startDate, endDate).toString()
        )

        val response = repository.getOffenceDetails(requestBody, currentTime)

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
                //    Log.e("submitOffenceFeedback", decryptedString)
                    val gson = Gson()
                    val mmComplaintList: ComplaintList =
                        gson.fromJson(decryptedString.toString(), ComplaintList::class.java)
                    mOffenceDetails.postValue(mmComplaintList)
                } catch (error: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mOffenceDetailsError.postValue(t?.message)
            }
        })
    }


    fun offences(stateCode: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        var jsonObject = JSONObject()
        jsonObject.put("offenceStatus",1)
        jsonObject.put("stateCd",stateCode)
        var json = JSONObject()
        json.put("mparOffence",jsonObject)

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            json.toString()
        )
        val res = repository.getChangedOffences(requestBody, currentTime)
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
                        } else {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }

                    Log.e("offences-", decryptedString)

                    val gson = Gson()
                    val mRoot: GetOffenceList =
                        gson.fromJson(decryptedString, GetOffenceList::class.java)

                    offences.postValue(mRoot)

                } catch (ERROR: java.lang.Exception) {
            //        Log.d("offences-err", ERROR.localizedMessage)
                    offencesError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                offencesError.postValue(t?.toString())
            }
        })
    }

    fun submitOffenceFeedback(
        feedbackRemarks: String, feedbackViolationId: String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.submitOffenceFeedback(feedbackRemarks, feedbackViolationId).toString()
        )

        val response = repository.submitOffenceFeedBack(requestBody, currentTime)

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
                //    Log.e("submitOffenceFeedback", decryptedString)
                    val gson = Gson()
                    val mmSaveVioFeedBack: SaveVioFeedBack =
                        gson.fromJson(decryptedString.toString(), SaveVioFeedBack::class.java)

                    mSubmitOffenceFeedback.postValue(mmSaveVioFeedBack)
                } catch (error: Exception) {
                    errorMessage.postValue("Error")
               //     Log.d("submitOffenceFeedback-", error.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mSaveViolationFeedBack.postValue(t?.message)
            }
        })
    }

    fun submitAccReport(
        userId: String,
        disticId: String,
        location: String,
        locLat: String,
        loc: String,
        locLong: String,
        regNo: String,
        remarks: String,
        stateCode: String,
        updatedByName: String,
        uploadedImgValue: String,
        imageFileName: String,
        uploadedVideoFilePath: String,
        videoFileName: String,
        rcVerified: Boolean,
        mid : String,
        did : String,
        tid : String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.submitAccReport(
                userId,
                disticId,
                location,
                locLat,
                loc,
                locLong,
                regNo,
                remarks,
                stateCode,
                updatedByName,
                uploadedImgValue,
                imageFileName,
                uploadedVideoFilePath,
                videoFileName,
                rcVerified,
                mid,
                did,
                tid
            ).toString()

        )

        val response = repository.submitAccRequest(requestBody, currentTime)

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

                 //   Log.d("submitAccReport", decryptedString)

                    val gson = Gson()
                    val mSubmitOffenceReport: SubmitOffenceReport = gson.fromJson(
                        decryptedString.toString(),
                        SubmitOffenceReport::class.java
                    )
                    mSubmitAccReport.postValue(mSubmitOffenceReport)
                } catch (erro: Exception) {
                 //   Log.d("submitAccReport-", erro.localizedMessage)
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mSubmitAccError.postValue(t?.message)
            }
        })
    }

    fun getAccidentDetails(
        userId: String, startDate: String, endDate: String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getAccidentDetails(userId, startDate, endDate).toString()
        )

        val response = repository.getAccidentDetails(requestBody, currentTime)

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

             //       Log.d("getAccidentDetails", decryptedString)

                    val gson = Gson()
                    val mRoot: AccidentReportDetails =
                        gson.fromJson(decryptedString, AccidentReportDetails::class.java)

                    mAccidentDetais.postValue(mRoot)
                } catch (error: Exception) {
           //         Log.d("getAccidentDetails-", error.localizedMessage)
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mErrormAccidentDetais.postValue(t?.message)
            }
        })
    }

    fun saveAccidentFeedback(
        feedbackRemarks: String, feedbackViolationId: String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.saveAccidentFeedback(feedbackRemarks, feedbackViolationId).toString()
        )

        val response = repository.saveAccidentFeedback(requestBody, currentTime)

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

                 //   Log.d("saveAccidentFeedback", decryptedString)

                    val gson = Gson()
                    val mSaveVioFeedBack: SaveVioFeedBack =
                        gson.fromJson(decryptedString, SaveVioFeedBack::class.java)

                    saveAccidentFeedback.postValue(mSaveVioFeedBack)
                } catch (error: Exception) {
                    errorMessage.postValue("Error")
             //       Log.d("saveAccidentFeedback", error.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                saveAccidentFeedbackError.postValue(t?.message)
            }
        })
    }


    fun getAccidentFeedbacks(feedbackAccidentId: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getAccidentFeedback(feedbackAccidentId).toString()
        )

        val response = repository.getAccidentFeedbacks(requestBody, currentTime)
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

                //    Log.d("saveAccidentFeedback", decryptedString)

                    val gson = Gson()
                    val mGetAccidentFeedbacks: GetAccidentFeedbacks =
                        gson.fromJson(decryptedString, GetAccidentFeedbacks::class.java)

                    getAccidentFeedbacks.postValue(mGetAccidentFeedbacks)
                } catch (error: Exception) {
                    errorAccidentFeedbacks.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorAccidentFeedbacks.postValue(t?.message)
            }
        })
    }

    fun getAccidentViolationEvidence(violationId: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getAccidentVoilationEvidenceRequest(violationId).toString()
        )

        val response = repository.getAccidentViolationEvidence(requestBody, currentTime)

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
                        }
                        else
                        {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    val gson = Gson()
                    val mGetViolationEvidenceResponse: GetViolationEvidenceResponse =
                        gson.fromJson(decryptedString, GetViolationEvidenceResponse::class.java)
                    getTrafficVoilationEvidence.postValue(mGetViolationEvidenceResponse)
                }
                catch (error: Exception)
                {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorTrafficFeedbacks.postValue(t?.message)
            }
        })
    }

    fun getTrafficFeedback(feedbackViolationId: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getTrafficFeedback(feedbackViolationId).toString()
        )

        val response = repository.getTrafficFeedback(requestBody, currentTime)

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
               //     Log.d("uploadProfile-", decryptedString)
                    val gson = Gson()
                    val mGetTrafficFeedback: GetTrafficFeedback =
                        gson.fromJson( decryptedString.toString(),  GetTrafficFeedback::class.java )

                    getTrafficFeedbacks.postValue(mGetTrafficFeedback)
                } catch (error: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorTrafficFeedbacks.postValue(t?.message)
            }
        })
    }

    fun getViolationEvidence(violationId: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getVoilationEvidenceRequest(violationId).toString()
        )

        val response = repository.getViolationEvidence(requestBody, currentTime)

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
            //        Log.d("VioEvid", decryptedString)
                    val gson = Gson()
                    val mGetViolationEvidenceResponse: GetViolationEvidenceResponse =
                        gson.fromJson( decryptedString.toString(),  GetViolationEvidenceResponse::class.java )

                    getTrafficVoilationEvidence.postValue(mGetViolationEvidenceResponse)
                } catch (error: Exception) {
                //    Log.d("VioEvid", error.localizedMessage)
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorTrafficFeedbacks.postValue(t?.message)
            }
        })
    }

    fun getLastVio(cit_id: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getLastViolation(cit_id).toString()
        )

        val response = repository.getLastViolation(requestBody, currentTime)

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
                 //   Log.d("LastVio", decryptedString)
                    val gson = Gson()
                    val mGetLastViolation: GetLastViolation =
                        gson.fromJson( decryptedString.toString(),  GetLastViolation::class.java )

                    getLastViolation.postValue(mGetLastViolation)
                } catch (error: Exception) {
              //      Log.d("LastVio-", error.localizedMessage)
                    error.printStackTrace()
                    errorGetLastViolation.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorGetLastViolation.postValue(t?.message)
            }
        })
    }

    fun getLastAccident(cit_id: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getLastAccident(cit_id).toString()
        )

        val response = repository.getLastAccident(requestBody, currentTime)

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

            //        Log.d("getLastAccident", decryptedString)

                    val gson = Gson()
                    val mGetLastAccident: GetLastAccident =
                        gson.fromJson(decryptedString.toString(), GetLastAccident::class.java)

                    getLastAccident.postValue(mGetLastAccident)
                } catch (error: Exception) {
               //     Log.d("getLastAccident", error.localizedMessage)
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorLastAccident.postValue(t?.message)
            }
        })
    }

    fun getDasboardRecords(cit_id: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getDasboardRecords(cit_id).toString()
        )

        val response = repository.getDashboardRecords(requestBody, currentTime)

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
               //     Log.d("DasboardRecords-", decryptedString)
                    val gson = Gson()
                    val mGetDashboardPojo: GetDashboardPojo =
                        gson.fromJson( decryptedString.toString(),  GetDashboardPojo::class.java )

                    getDashboard.postValue(mGetDashboardPojo)
                } catch (error: Exception) {
                 //   Log.d("DasboardRecords-",error.localizedMessage)
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorDashboard.postValue(t?.message)
            }
        })
    }

    fun getAccDasboardRecords(cit_id: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getAccDasboardRecords(cit_id).toString()
        )

        val response = repository.getAccDashboardRecords(requestBody, currentTime)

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

                  //  Log.d("getAccDasboardRecords", decryptedString)

                    val gson = Gson()
                    val mGetDashboardPojo: GetDashboardPojo = gson.fromJson(
                        decryptedString.toString(),
                        GetDashboardPojo::class.java
                    )

                    getAccDashboard.postValue(mGetDashboardPojo)
                } catch (error: Exception) {
                    errorAccDashboard.postValue("Error")
                //    Log.d("getAccDasboardRecords", error.localizedMessage)

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorAccDashboard.postValue(t?.message)
            }
        })
    }

    fun getStates(states: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getStates(states).toString()
        )

        val response = repository.getStates(requestBody, currentTime)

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
                    Log.d("get_states", decryptedString)
                    val gson = Gson()
                    val mStateMaster: GetStated = gson.fromJson(decryptedString, GetStated::class.java)
                    getStates.postValue(mStateMaster)
                } catch (error: Exception) {
                    errorStates.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorStates.postValue(t?.message)
            }
        })
    }

    fun verifyVehicleNo(vehicleNo: String, recordId: Long, mid : String, did : String, tid : String) {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getVehicleNo(vehicleNo, recordId, mid, did, tid).toString()
        )

        val request = repository.verifyVehicleNo(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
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
                    val gson = Gson()
                    val mVerifyVehicleResponseModel: VerifyVehicleResponseModel =
                        gson.fromJson(decryptedString.toString(), VerifyVehicleResponseModel::class.java)

                    verifyVehicleNo.postValue(mVerifyVehicleResponseModel)
                }catch (e: Exception){
                    errorVerifyVehicleNo.postValue(e.message!!)
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorVerifyVehicleNo.postValue(t.message!!)
            }

        })
    }

    // new API changes
    fun getAccDetails(
        userId: String, startDate: String, endDate: String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getAccDetails(userId, startDate, endDate).toString()
        )

        val response = repository.getAccDetails(requestBody, currentTime)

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

                    Log.d("getAccidentDetails", decryptedString)

                    val gson = Gson()
                    val mRoot: HospHistory =  gson.fromJson(decryptedString, HospHistory::class.java)

                    mAccDetais.postValue(mRoot)
                } catch (error: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mErrormAccidentDetais.postValue(t?.message)
            }
        })
    }


    fun getStatesAccident() {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getStatesAccident().toString()
        )

        val response = repository.getStates(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {
                    Log.d("get_acc_states", response?.body().toString())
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
                    Log.d("get_states", decryptedString)

                    val maxLogSize = 1000
                    for (i in 0..decryptedString.length / maxLogSize) {
                        val start = i * maxLogSize
                        var end = (i + 1) * maxLogSize
                        end = if (end > decryptedString.length) decryptedString.length else end
                        Log.v("get_states::::", decryptedString.substring(start, end))
                    }

                    val gson = Gson()
                    val mStateMaster: AccidentPojo = gson.fromJson(decryptedString, AccidentPojo::class.java)
                    getAccStates.postValue(mStateMaster)
                } catch (error: Exception) {
                    errorStates.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorStates.postValue(t?.message)
            }
        })
    }

}


