package com.nic.mparivahan.VahanServices.HPA.HpaViewModle

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.HPA.HPAResModle
import com.nic.mparivahan.VahanServices.HPA.HpaUtils
import com.nic.mparivahan.VahanServices.HPA.Repo.HpaRespository
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HtpTypeModle
import com.nic.mparivahan.VahanServices.VahanModel.DistictModle
import com.nic.mparivahan.VahanServices.VahanModel.FeesModle
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModle
import com.nic.mparivahan.VahanServices.VahanPaymentModel.PaymentBeforeUrlResponse
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class HpaVModle constructor(private val repository: HpaRespository) : ViewModel() {

    val StateMaster = MutableLiveData<VahanStateModle>()
    val StateMaster_Error = MutableLiveData<String>()

    val disLiveData = MutableLiveData<DistictModle>()
    val disLiveData_Error = MutableLiveData<String>()

    val disLiveData_per = MutableLiveData<DistictModle>()
    val disLiveData_per_Error = MutableLiveData<String>()

    val feesModleLiveData = MutableLiveData<FeesModle>()
    val feesModleLiveData_Error = MutableLiveData<String>()

    val PaymentBeforeLiveData = MutableLiveData<PaymentBeforeUrlResponse>()
    val PaymentBeforeLiveDataError = MutableLiveData<String>()

    val HpaResLiveData = MutableLiveData<HPAResModle>()
    val HpaResLiveDataError = MutableLiveData<String>()

    val getHtpTypeLiveDatat = MutableLiveData<HtpTypeModle>()
    val getHtpTypeLiveDatat_Error = MutableLiveData<String>()


    fun getdist(state_code: String) {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getdistrictlistbyStateCode(state_code).toString()
        )
        val res = repository.getdistict(requestBody, currentTime)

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
                    Log.d("getdist", decryptedString)
                    val gson = Gson()
                    val mDistictModle: DistictModle =
                        gson.fromJson(decryptedString.toString(), DistictModle::class.java)
                    disLiveData.postValue(mDistictModle)

                } catch (e: java.lang.Exception) {
                    Log.d("getdist_error+", e.localizedMessage)
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                disLiveData_Error.postValue(t?.message)
            }
        })
    }

/*
        fun getdist(state_code: String)
        {
            val res = repository.getdistict (state_code)
            res.enqueue(object : Callback<DistictModle>
            {
                override fun onResponse(call: Call<DistictModle>?, response: Response<DistictModle>?)
                {
                    disLiveData.postValue(response?.body()!!)
                }

                override fun onFailure(call: Call<DistictModle>?, t: Throwable?)
                {
                    disLiveData_Error.postValue(t?.toString())
                }
            })
        }
*/


/*
        fun getdist_perm(state_code: String)
        {
            val res = repository.getdistict (state_code)
            res.enqueue(object : Callback<DistictModle>
            {
                override fun onResponse(call: Call<DistictModle>?, response: Response<DistictModle>?)
                {
                    disLiveData_per.postValue(response?.body()!!)
                }

                override fun onFailure(call: Call<DistictModle>?, t: Throwable?)
                {
                    disLiveData_per_Error.postValue(t?.toString())
                }
            })
        }
*/

    fun getStateMaster() {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getStates().toString()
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
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    Log.d("getdist", decryptedString)
                    val gson = Gson()
                    val mVahanStateModle: VahanStateModle =
                        gson.fromJson(decryptedString.toString(), VahanStateModle::class.java)
                    StateMaster.postValue(mVahanStateModle)

                } catch (e: java.lang.Exception) {
                    Log.d("getdist_error+", e.localizedMessage)
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                StateMaster_Error.postValue(t?.message)
            }
        })
    }


/*
        fun getStateMaster()
        {
            val res = repository.getStateMasterList()
            res.enqueue(object : Callback<VahanStateModle>
            {
                override fun onResponse(call: Call<VahanStateModle>?, response: Response<VahanStateModle>?)
                {
                    try {
                        StateMaster.postValue(response?.body()!!)

                    }
                    catch (ERROR: Exception)
                    {
                        StateMaster_Error.postValue("error")

                    }
                }

                override fun onFailure(call: Call<VahanStateModle>?, t: Throwable?)
                {
                    StateMaster_Error.postValue(t?.toString())
                }
            })
        }
*/

/*    fun getfeesdetails(param: String, state_code: String, purCode: String) {
        val res = repository.getFeesDetails(param, state_code, purCode)
        res.enqueue(object : Callback<FeesModle> {
            override fun onResponse(call: Call<FeesModle>?, response: Response<FeesModle>?) {
                try {
                    feesModleLiveData.postValue(response?.body()!!)

                } catch (e: Exception) {
                    feesModleLiveData_Error.postValue("Eroor")

                }
            }

            override fun onFailure(call: Call<FeesModle>?, t: Throwable?) {
                feesModleLiveData_Error.postValue(t?.toString())
            }
        })
    }*/



    ////------------------------------Request For HPA -----------------------////
    fun sendRequestForHpa(
        fncr_add1: String,
        fncr_add2: String,
        fncr_add3: String,
        dis_code: String,
        fncr_name: String,
        fncr_pincode: String,
        fncr_state: String,
        from_dt: String,
        op_dt: String,
        state_cd: String,
        regn_no: String,
        off_code: String,
        htpCode: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            HpaUtils.requestParamForHPA(
                fncr_add1,
                fncr_add2,
                fncr_add3,
                dis_code,
                fncr_name,
                fncr_pincode,
                fncr_state,
                from_dt,
                op_dt,
                state_cd,
                regn_no,
                off_code,
                htpCode
            ).toString()
        )

        var currentTime: String = System.currentTimeMillis().toString()

        val res = repository.RequestForHpa(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {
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
                    Log.d("RequestForHpa", decryptedString)
                    val gson = Gson()

                    val mHPAResModle: HPAResModle =
                        gson.fromJson(
                            decryptedString.toString(),
                            HPAResModle::class.java
                        )

                    HpaResLiveData.postValue(mHPAResModle)

//                    HpaResLiveData.postValue(response?.body()!!)

                } catch (ERROR: Exception) {
                    HpaResLiveDataError.postValue("error")
                    Log.d("RequestForHpa-", ERROR.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                HpaResLiveDataError.postValue("error")
            }
        })
    }


    //hpa type  --
    fun getHtpType()
    {

        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                VUtility.gethtptype().toString()
        )

        val res = repository.getHtpType(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {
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
                    Log.d("RequestForHpa", decryptedString)
                    val gson = Gson()

                    val mHPAResModle: HtpTypeModle =
                            gson.fromJson(
                                    decryptedString.toString(),
                                    HtpTypeModle::class.java
                            )

                    getHtpTypeLiveDatat.postValue(mHPAResModle)

                }
                catch (e: Exception)
                {
                    getHtpTypeLiveDatat_Error.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getHtpTypeLiveDatat_Error.postValue(t?.toString())
            }
        })
    }


}
