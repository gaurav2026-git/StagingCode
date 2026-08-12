package com.nic.mparivahan.Dashboard.EnabledServices.ViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Dashboard.EnabledServices.PojoClasses.EnableServiceResponse
import com.nic.mparivahan.Dashboard.EnabledServices.Repository.ESRepository
import com.nic.mparivahan.Dashboard.EnabledServices.UtilClass.ESUtilFields
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class ESViewModel constructor(private val repository: ESRepository) : ViewModel() {

    val mGetEnableService = MutableLiveData<EnableServiceResponse>()
    val mGetEnableServiceError = MutableLiveData<String>()

    val mGetEnableSarthiBanner = MutableLiveData<EnableServiceResponse>()
    val mGetEnableSarthiBannerError = MutableLiveData<String>()


    val mGetEnableServiceVahan = MutableLiveData<EnableServiceResponse>()
    val mGetEnableServiceVahanError = MutableLiveData<String>()

    val mGetEnableServiceChallan = MutableLiveData<EnableServiceResponse>()
    val mGetEnableServiceChallanError = MutableLiveData<String>()

    val mGetEnableServiceNotice = MutableLiveData<EnableServiceResponse>()
    val mGetEnableServiceNoticeError = MutableLiveData<String>()

    val mGetEnableServiceVahanBanner = MutableLiveData<EnableServiceResponse>()
    val mGetEnableServiceVahanBannerError = MutableLiveData<String>()




    fun getEnableServiceVM(servStateCd: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                ESUtilFields.enableServiceRequest(servStateCd).toString()
        )

        val res = repository.getESRepo(requestBody, currentTime)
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
                    //Log.d("state-", decryptedString)
                    val gson = Gson()
                    val mEnableServiceResponse: EnableServiceResponse =
                            gson.fromJson(
                                    decryptedString.toString(), EnableServiceResponse::class.java
                            )

                    mGetEnableService.postValue(mEnableServiceResponse)

                } catch (e: Exception) {
                    mGetEnableServiceError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mGetEnableServiceError.postValue(t?.message)
            }
        })
    }

    fun getEnableServiceVahan(servStateCd: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                ESUtilFields.enableServiceRequestVahan(servStateCd).toString()
        )
        val res = repository.getESRepo(requestBody, currentTime)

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
                    // Log.d("state-", decryptedString)
                    val gson = Gson()
                    val mEnableSer: EnableServiceResponse =
                            gson.fromJson(
                                    decryptedString.toString(), EnableServiceResponse::class.java
                            )
                    mGetEnableServiceVahan.postValue(mEnableSer)

                } catch (e: Exception) {
                    if (response?.code() == 401 && response.message().toString()
                                    .equals(Contstant.Unauthorized)
                    ) {
                        mGetEnableServiceVahanError.postValue("401")
                    } else {
                        mGetEnableServiceVahanError.postValue("Error")

                    }

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                mGetEnableServiceVahanError.postValue("Error")

            }
        })
    }

    // For challan -->
    fun getEnableServicechall(servStateCd: String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                ESUtilFields.enableServiceRequestChallan(servStateCd).toString()
        )

        val res = repository.getESRepo(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                    call: Call<SecurityModle>?,
                    response: Response<SecurityModle>?
            ) {
                try
                {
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
                    Log.e("Challan_details -",decryptedString)
                    val gson = Gson()
                    val mEnableServiceResponse: EnableServiceResponse =
                            gson.fromJson(
                                    decryptedString.toString(), EnableServiceResponse::class.java
                            )


                    mGetEnableServiceChallan.postValue(mEnableServiceResponse)

                }
                catch (e: Exception)
                {
                    mGetEnableServiceChallanError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                mGetEnableServiceChallanError.postValue(t?.message)
            }
        })
    }


    //For Notice-->
    fun getEnableServiceNotice(servStateCd: String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ESUtilFields.enableServiceRequestNotice(servStateCd).toString()
        )
        val res = repository.getESRepo(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try
                {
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
                //    Log.e("Notice Challan_details -",decryptedString)
                    val gson = Gson()
                    val mEnableServiceResponse: EnableServiceResponse =
                        gson.fromJson(
                            decryptedString.toString(), EnableServiceResponse::class.java
                        )
                    mGetEnableServiceNotice.postValue(mEnableServiceResponse)
                }
                catch (e: Exception)
                {
                    mGetEnableServiceNoticeError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                mGetEnableServiceNoticeError.postValue(t?.message)
            }
        })
    }


    fun getEnableServiceVahanBanner(servStateCd: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ESUtilFields.enableServiceRequestVahan(servStateCd).toString()
        )
        val res = repository.getESRepo(requestBody, currentTime)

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
                    // Log.d("state-", decryptedString)
                    val gson = Gson()
                    val mEnableSer: EnableServiceResponse =
                        gson.fromJson(
                            decryptedString.toString(), EnableServiceResponse::class.java
                        )
                    mGetEnableServiceVahanBanner.postValue(mEnableSer)

                } catch (e: Exception) {
                    if (response?.code() == 401 && response.message().toString()
                            .equals(Contstant.Unauthorized)
                    ) {
                        mGetEnableServiceVahanBannerError.postValue("401")
                    } else {
                        mGetEnableServiceVahanBannerError.postValue("Error")

                    }

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                mGetEnableServiceVahanBannerError.postValue("Error")

            }
        })
    }


    //sarthi manner -

    fun getSathiServiceBanner(servStateCd: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            ESUtilFields.enableServiceRequest(servStateCd).toString()
        )

        val res = repository.getESRepo(requestBody, currentTime)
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
                    //Log.d("state-", decryptedString)
                    val gson = Gson()
                    val mEnableServiceResponse: EnableServiceResponse =
                        gson.fromJson(
                            decryptedString.toString(), EnableServiceResponse::class.java
                        )
                    mGetEnableSarthiBanner.postValue(mEnableServiceResponse)

                } catch (e: Exception) {
                    mGetEnableSarthiBannerError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mGetEnableSarthiBannerError.postValue(t?.message)
            }
        })
    }



}
