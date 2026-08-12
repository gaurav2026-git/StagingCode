package com.nic.mparivahan.pmRahatPack.models

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Citizen.UpdatedAPI.NewResponse.AccidentPojo
import com.nic.mparivahan.Citizen.Utility.OffenceUtilFields
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.pmRahatPack.pojos.DistictListApi
import com.nic.mparivahan.pmRahatPack.pojos.GetDistrictPojo
import com.nic.mparivahan.pmRahatPack.pojos.GroDetailsPojo
import com.nic.mparivahan.pmRahatPack.pojos.Nodal
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Base64

class PmRahatModel(private val repository: PmRahatRepo) : ViewModel() {

    var mNodalApi = MutableLiveData<Nodal>()
    var mGetDistrictList = MutableLiveData<GetDistrictPojo>()
    var mGeo = MutableLiveData<GroDetailsPojo>()

    val mState = MutableLiveData<StateMaster>()
    val mStateMasterError = MutableLiveData<String>()

    val mDistictListApi = MutableLiveData<DistictListApi>()
    val mDisError = MutableLiveData<String>()

    val errorM = MutableLiveData<String>()

    var getListValues = MutableLiveData<AccidentPojo>()
    var err = MutableLiveData<String>()

    fun nodalRequestApi(stateString: String) {

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.nodalRequest(stateString).toString()
        )

        val response = repository.nodalRepo(requestBody, currentTime)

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

                    Log.d("security_response = ", decryptedString)
                    val gson = Gson()
                    val mm: Nodal =
                        gson.fromJson(
                            decryptedString,
                            Nodal::class.java
                        )

                    Log.d("security_response_body", response?.body().toString())
                    mNodalApi.postValue(mm)
                } catch (error: Exception) {
                    errorM.postValue("error")
                    Log.d("security_error", error.localizedMessage)
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable) {
                errorM.postValue("error")
                Log.d("security_response_body_error", t.localizedMessage.toString())

            }
        })
    }

    fun geoRequestApi(state: String, disCode: Int) {

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.geoRequest(state, disCode).toString()
        )

        val response = repository.groRepo(requestBody, currentTime)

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
                    Log.d("geo_response = ", decryptedString)
                    val gson = Gson()
                    val mm: GroDetailsPojo =
                        gson.fromJson(
                            decryptedString,
                            GroDetailsPojo::class.java
                        )

                    mGeo.postValue(mm)

                } catch (error: Exception) {
                    errorM.postValue("error")
                    Log.d("security_error", error.localizedMessage)
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable) {
                errorM.postValue("error")
                Log.d("security_response_body_error", t.localizedMessage.toString())

            }
        })
    }

    fun disOfficeApi(stateString: String, districtCode: Int) {

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.geoDistrict(
                stateString, districtCode
            ).toString()
        )

        val response = repository.disRepo(requestBody, currentTime)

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
                    Log.d("districtApi_response = ", decryptedString)
                    val gson = Gson()
                    val mm: GetDistrictPojo =
                        gson.fromJson(
                            decryptedString,
                            GetDistrictPojo::class.java
                        )

                    mGetDistrictList.postValue(mm)
                } catch (error: Exception) {
                    errorM.postValue("error")
                    Log.d("security_error", error.localizedMessage)
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable) {
                errorM.postValue("error")
                Log.d("security_response_body_error", t.localizedMessage.toString())

            }
        })
    }

    fun getStateMaster() {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getRequestForGetState().toString()
        )
        val res = repository.getStateMasterList(requestBody, currentTime)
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
                    val gson = Gson()
                    val mStateMaster: StateMaster =
                        gson.fromJson(decryptedString, StateMaster::class.java)
                    mState.postValue(mStateMaster)

                } catch (e: NullPointerException) {
                    mStateMasterError.postValue("Error")
                } catch (e: Exception) {
                    e.printStackTrace()
                    mStateMasterError.postValue("401")
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mStateMasterError.postValue(t?.toString())
            }
        })
    }

    fun getDistMasterList(stateCode: String) {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.distList(stateCode).toString()
        )
        val res = repository.getDistMasterList(requestBody, currentTime)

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
                    Log.d("getDistMasterList_", decryptedString)
                    val gson = Gson()
                    val mList: DistictListApi =
                        gson.fromJson(decryptedString, DistictListApi::class.java)
                    mDistictListApi.postValue(mList)

                } catch (e: java.lang.Exception) {
                    Log.d("error+", e.localizedMessage)
                    e.printStackTrace()
                    mDisError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mDisError.postValue("Error")
            }
        })
    }

    fun getList() {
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

                    val maxLogSize = 1000
                    for (i in 0..decryptedString.length / maxLogSize) {
                        val start = i * maxLogSize
                        var end = (i + 1) * maxLogSize
                        end = if (end > decryptedString.length) decryptedString.length else end
                        Log.v("get_states---", decryptedString.substring(start, end))
                    }

                    val gson = Gson()
                    val mAccidentPojo: AccidentPojo = gson.fromJson(decryptedString, AccidentPojo::class.java)
                    getListValues.postValue(mAccidentPojo)
                } catch (error: Exception) {
                    err.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                err.postValue(t?.message)
            }
        })
    }

}