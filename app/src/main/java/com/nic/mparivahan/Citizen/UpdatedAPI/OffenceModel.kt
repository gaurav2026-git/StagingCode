package com.nic.mparivahan.Citizen.UpdatedAPI

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.EvidenceProofResponse
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.Hospital
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.TMS
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.UpdateApiResponse
import com.nic.mparivahan.Citizen.Utility.OffenceUtilFields
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64


class OffenceModel (private val repository: OffenceRepo) : ViewModel() {

    val errorMessage = MutableLiveData<String>()

    var mUpdateApiResponse = MutableLiveData<UpdateApiResponse>()
    val mSubmitAccError = MutableLiveData<String>()

    var mHospital = MutableLiveData<Hospital>()
    var mProof = MutableLiveData<EvidenceProofResponse>()
    var mStatus = MutableLiveData<UpdateApiResponse>()
    var mDetails = MutableLiveData<TMS>()
    val mError = MutableLiveData<String>()


    fun submitAccReport(

        district_id: String,
        citizen_id: String,
        state_code: String,
        vehicle_regn_no: String,
        citizen_name: String,
        photo: String,
        longitude: String,
        date_time: String,
        remarks: String,
        location_address: String,
        latitude: String,
        district_name: String,

        ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.submitUpdatedAccReport(
                district_id,
                citizen_id,
                state_code,
                vehicle_regn_no,
                citizen_name,
                photo,
                longitude,
                date_time,
                remarks,
                location_address,
                latitude,
                district_name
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

                    Log.d("submitAccReport----->", decryptedString)

                    val gson = Gson()
                    val mSubmitOffenceReport: UpdateApiResponse = gson.fromJson(
                        decryptedString.toString(),
                        UpdateApiResponse::class.java
                    )
                    mUpdateApiResponse.postValue(mSubmitOffenceReport)
                } catch (erro: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mSubmitAccError.postValue(t?.message)
            }
        })
    }

    fun getHospitalList(
        latitude: String,
        longitude: String
        ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.hospitalList(
                latitude,
                longitude
            ).toString()

        )

        val response = repository.getHospitalRequest(requestBody, currentTime)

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

                    Log.d("HospitalList----->", decryptedString)

                    val gson = Gson()
                    val hospital: Hospital = gson.fromJson(
                        decryptedString.toString(),
                        Hospital::class.java
                    )
                    mHospital.postValue(hospital)
                } catch (e: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mSubmitAccError.postValue(t?.message)
            }
        })
    }

    // new API changes
    fun getAccProof(
        transaction: String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getEvidence(
                transaction
            ).toString()
        )

        val response = repository.getAccEvidence(requestBody, currentTime)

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

                    Log.d("response----->", decryptedString)

                    val gson = Gson()
                    val proof: EvidenceProofResponse = gson.fromJson(
                        decryptedString,
                        EvidenceProofResponse::class.java
                    )
                    mProof.postValue(proof)
                } catch (e: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mError.postValue(t?.message)
            }
        })
    }

    // new API changes
    fun getStatusInfo(
        transactionId: String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getEvidence(
                transactionId
            ).toString()
        )

        val response = repository.getStatusRepo(requestBody, currentTime)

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

                    Log.d("response----->", decryptedString)

                    val gson = Gson()
                    val status: UpdateApiResponse = gson.fromJson(
                        decryptedString,
                        UpdateApiResponse::class.java
                    )
                    mStatus.postValue(status)
                } catch (e: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mError.postValue(t?.message)
            }
        })
    }

    // new API changes
    fun getDetails(
        transactionId: String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getEvidence(
                transactionId
            ).toString()
        )

        val response = repository.getDetails(requestBody, currentTime)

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

                    Log.d("response----->", decryptedString)

                    val gson = Gson()
                    val details : TMS = gson.fromJson(
                        decryptedString,
                        TMS::class.java
                    )
                    mDetails.postValue(details)
                } catch (e: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mError.postValue(t?.message)
            }
        })
    }


}