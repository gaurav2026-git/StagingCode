package com.nic.mparivahan.DLServicesAuth.eKyc

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.ClServices.Utils.ServiceUtils
import com.nic.mparivahan.DLServicesAuth.eKyc.NewService.NewServPojo.ServPojo
import com.nic.mparivahan.DLServicesAuth.eKyc.Pojo.CheckByState
import com.nic.mparivahan.DLServicesAuth.eKyc.Pojo.SubmitAdharApi
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*


class AdharViewModel constructor(private val repository: AdharRepo) : ViewModel() {

    var mCheckByState = MutableLiveData<CheckByState>()
    var mSubmitAdharApi = MutableLiveData<SubmitAdharApi>()
    var errorAdharApi = MutableLiveData<String>()
    val errorM = MutableLiveData<String>()
    var mSubmitNewAdharApi = MutableLiveData<SubmitAdharApi>()
    var mServPojo = MutableLiveData<ServPojo>()

    fun checkAdhar(
        state: String, serviceCode: Int, adharRtoCode : String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.checkAdharRequest(
                state,
                serviceCode,
                adharRtoCode
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.adharRepoFun(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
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
                    Log.d("checkByState_response", decryptedString)
                    val gson = Gson()
                    val checkByState: CheckByState =
                        gson.fromJson(
                            decryptedString,
                            CheckByState::class.java
                        )
                    mCheckByState.postValue(checkByState)
                } catch (error: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
            }
        })
    }

    fun newCheckList(
        stateCd: String, rtoCode: String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            submitService(
                stateCd,
                rtoCode
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.newServRepo(requestBody, currentTime)


        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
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
                    Log.d("multi_api_request", decryptedString)
                    val gson = Gson()
                    val submitAdharApi: ServPojo =
                        gson.fromJson(
                            decryptedString,
                            ServPojo::class.java
                        )
                    mServPojo.postValue(submitAdharApi)
                } catch (error: Exception) {
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorM.postValue("error")
            }
        })
    }

    private fun submitService(
        stateCd: String, rtoCode: String
    ): JSONObject {

        val obj = JSONObject()

        obj.put("stateCd", stateCd)
        obj.put("rtoCode", rtoCode)

        return obj
    }

    // new API changes
    fun validateAdharNew(
        aadhaarNo: String,
        careOf: String,
        code: String,
        dist: String,
        dobAdhar: String,
        gender: String,
        house: String,
        landMark: String,
        localityIfAny: String,
        name: String,
        phone: String,
        pht: String,
        pincode: String,
        state: String,
        adharStatus: String,
        street: String,
        villageTownCity: String,
        xmlUID: String,
        dlNo: String,
        dlOwnerName: String,
        dob: String,
        dlOwnerRelationFullName: String,
        serviceCd: Int,
        status: String,
        txNo: String,
        uid: String,
        stateCd: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.validateAdhar(
                aadhaarNo, careOf, code, dist, dobAdhar,
                gender, house, landMark, localityIfAny, name,
                phone, pht, pincode, state, adharStatus, street,
                villageTownCity, xmlUID, dlNo, dlOwnerName, dob,
                dlOwnerRelationFullName, serviceCd, status, txNo, uid, stateCd
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.adharFinalRepo(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    var decryptedString =  if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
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
                    Log.d("checkByState_response", decryptedString)
                    val gson = Gson()
                    val newAdharApi: SubmitAdharApi =
                        gson.fromJson(
                            decryptedString,
                            SubmitAdharApi::class.java
                        )
                    mSubmitNewAdharApi.postValue(newAdharApi)
                } catch (error: Exception) {
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorAdharApi.postValue("error")
            }
        })
    }

/*
    fun validateAdhar(
        aadhaarNo: String,
        careOf: String,
        code: String,
        dist: String,
        dobAdhar: String,
        gender: String,
        house: String,
        landMark: String,
        localityIfAny: String,
        name: String,
        phone: String,
        pht: String,
        pincode: String,
        state: String,
        adharStatus: String,
        street: String,
        villageTownCity: String,
        xmlUID: String,
        dlNo: String,
        dlOwnerName: String,
        dob: String,
        dlOwnerRelationFullName: String,
        serviceCd: Int,
        status: String,
        txNo: String,
        uid: String,
        stateCd: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ServiceUtils.validateAdhar(
                aadhaarNo, careOf, code, dist, dobAdhar,
                gender, house, landMark, localityIfAny, name,
                phone, pht, pincode, state, adharStatus, street,
                villageTownCity, xmlUID, dlNo, dlOwnerName, dob,
                dlOwnerRelationFullName, serviceCd, status, txNo, uid, stateCd
            ).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.adharFinalRepo(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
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
                    Log.d("checkByState_response", decryptedString)
                    val gson = Gson()
                    val submitAdharApi: SubmitAdharApi =
                        gson.fromJson(
                            decryptedString,
                            SubmitAdharApi::class.java
                        )
                    mSubmitAdharApi.postValue(submitAdharApi)
                } catch (error: Exception) {
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorAdharApi.postValue("error")
            }
        })
    }
*/

/*    fun checkAdhar(
        state: String, serviceCode: Int
    ) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            ServiceUtils.checkAdharRequest(
                state,
                serviceCode
            ).toString()
        )

        val response = repository.adharRepoFun(requestBody)

        response.enqueue(object : Callback<CheckByState> {
            override fun onResponse(
                call: Call<CheckByState>?,
                response: Response<CheckByState>?
            ) {
                try {
                    mCheckByState.postValue(response?.body())
                } catch (erro: Exception) {
                    errorM.postValue("error")
                }
            }

            override fun onFailure(call: Call<CheckByState>?, t: Throwable?) {
                errorM.postValue("error")
            }
        })
    }


    fun validateAdhar(
        aadhaarNo: String,
        careOf: String,
        code: String,
        dist: String,
        dobAdhar: String,
        gender: String,
        house: String,
        landMark: String,
        localityIfAny: String,
        name: String,
        phone: String,
        pht: String,
        pincode: String,
        state: String,
        adharStatus: String,
        street: String,
        villageTownCity: String,
        xmlUID: String,
        dlNo: String,
        dlOwnerName: String,
        dob: String,
        dlOwnerRelationFullName: String,
        serviceCd: Int,
        status: String,
        txNo: String,
        uid: String,
        stateCd: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            MediaType.parse("application/json"),
            ServiceUtils.validateAdhar(
                aadhaarNo, careOf, code, dist , dobAdhar,
                gender, house, landMark, localityIfAny, name,
                phone, pht, pincode, state, adharStatus, street,
                villageTownCity, xmlUID, dlNo, dlOwnerName, dob,
                dlOwnerRelationFullName, serviceCd, status, txNo, uid, stateCd
            ).toString()
        )

        val response = repository.adharFinalRepo(requestBody)

        response.enqueue(object : Callback<SubmitAdharApi> {
            override fun onResponse(
                call: Call<SubmitAdharApi>?,
                response: Response<SubmitAdharApi>?
            ) {
                try {
                    mSubmitAdharApi.postValue(response?.body())
                } catch (e : Exception) {
                    errorAdharApi.postValue("error")
                }
            }

            override fun onFailure(call: Call<SubmitAdharApi>?, t: Throwable?) {
                errorAdharApi.postValue("error")
            }
        })
    }*/
}