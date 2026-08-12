package com.nic.mparivahan.Echallan.Repository

import android.annotation.SuppressLint
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Echallan.Echallan.EtransChallanPayment
import com.nic.mparivahan.Echallan.Echallan.Model.PaymentEtransPgi
import com.nic.mparivahan.Echallan.Echallan.Repository.StagingEchallanRepo
import com.nic.mparivahan.Echallan.Model.SearchChallanModel
import com.nic.mparivahan.Echallan.Model.VerifyPaymentModel
import com.nic.mparivahan.Echallan.Model.VirtualChallanDetailsModel
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.dlservices.utilities.Utility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class StagingEchallanViewModel constructor(private val repository: StagingEchallanRepo) : ViewModel() {


    val etransPgiModal = MutableLiveData<PaymentEtransPgi>()
    val error = MutableLiveData<String>()

    fun getEtransPgiData(challanNo: String, mobileNo: String) {
        try {

            val jsonObject = JSONObject()
            jsonObject.put("challan_no", challanNo)
            jsonObject.put("mobile_no", mobileNo)
            val requestBody: RequestBody =
                RequestBody.create(
                    "application/json".toMediaTypeOrNull(), jsonObject.toString())
            val request = repository.stagingEtransPgi(requestBody, "Bearer M2mr4MR0i5cL0LFljgrRPsdfKJLLNRGlLlksdfKM8o0JDutQ4ZwBVEl3C6wUYK6moxgDd1hRGs6N1dDYDmZ")
            request.enqueue(object : Callback<PaymentEtransPgi> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<PaymentEtransPgi>,
                    response: Response<PaymentEtransPgi>
                ) {
                    try {
                        etransPgiModal.postValue(response.body())
                    } catch (e: Exception) {
                        e.printStackTrace()
                        error.postValue("error")
                    }
                }

                override fun onFailure(call: Call<PaymentEtransPgi>, t: Throwable) {
                    error.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun verifyEtransPayment(challanNo: String, vehicleNo: String, challanAmt: String, status: String, stateCd: String) {
        try {
            val jsonObject = JSONObject()
            jsonObject.put("vehicle_number", vehicleNo)
            jsonObject.put("challan_number", challanNo)
            jsonObject.put("challan_amt", challanAmt)
            jsonObject.put("status", status)
            jsonObject.put("state_code", stateCd)
            val requestBody: RequestBody =
                RequestBody.create(
                    "application/json".toMediaTypeOrNull(), jsonObject.toString())
            val request = repository.verifyEtransPgi(requestBody, "Bearer M2mr4MR0i5cL0LFljgrRPsdfKJLLNRGlLlksdfKM8o0JDutQ4ZwBVEl3C6wUYK6moxgDd1hRGs6N1dDYDmZ")
            request.enqueue(object : Callback<PaymentEtransPgi> {
                @SuppressLint("ObsoleteSdkInt")
                override fun onResponse(
                    call: Call<PaymentEtransPgi>,
                    response: Response<PaymentEtransPgi>
                ) {
                    try {
                        etransPgiModal.postValue(response.body())
                    } catch (e: Exception) {
                        e.printStackTrace()
                        error.postValue("error")
                    }
                }

                override fun onFailure(call: Call<PaymentEtransPgi>, t: Throwable) {
                    error.postValue("error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


}