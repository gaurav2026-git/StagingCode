package com.nic.mparivahan.Tax.ViewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.google.gson.JsonObject
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.Account.Model.SendOtpResult
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Tax.Adapter.TaxModle.BeforePaymentRequestItem
import com.nic.mparivahan.Tax.Adapter.TaxModle.TaxCalculateModle
import com.nic.mparivahan.Tax.Model.*
import com.nic.mparivahan.Tax.PayTaxRepoitory
import com.nic.mparivahan.VahanServices.DuplicateFitness.DupFitnessModle.DuplicateFitessDraft
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*


class PaytaxViewModel constructor(private val repository: PayTaxRepoitory) : ViewModel() {

    val errorMessagebp = MutableLiveData<String>()
    val Responsebp = MutableLiveData<BeforeResponse>()
    val beforepaymentresponse: LiveData<BeforeResponse> = Responsebp

    fun postbeforepaymentone(param: CalculateTaxResponse) {
        val currentTime: String = System.currentTimeMillis().toString()
        var gson = Gson()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            gson.toJson(param).toString())
        val response = repository.beforepayment(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                if (response.isSuccessful)
                {
                    val res = response.body()
                    if (res != null)
                    {
                        val res = response?.body()
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res?.data!!)
                        var taxJSONObject = JSONObject(decryptedString)
                        if(taxJSONObject.has("errorcode"))
                        {
                            var error:String = taxJSONObject.getString("errorDesc")
                            errorMessagebp.postValue(error.toString())
                        }
                        else
                        {
                            val gson = Gson()
                            val beforepayment: BeforeResponse =
                                gson.fromJson(decryptedString, BeforeResponse::class.java)
                            Responsebp.postValue(beforepayment)
                        }
                     }
                }
                else
                {
                    if (response.code() == 400)
                    {
                        Log.e("Test-1","1test400")
                        val gson = Gson()
                        val type = object : TypeToken<Errormodel>() {}.type
                        var errorResponse: Errormodel? = gson.fromJson(response.errorBody()!!.charStream(), type)
                        if (errorResponse != null)
                        {
                            errorMessagebp.postValue(errorResponse.errorDesc)
                        }
                    }
                    else
                    {

                        errorMessagebp.postValue("Error")
                    }

                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorMessagebp.postValue(t.message)
            }
        })
    }

    val errorMessagetaxMode = MutableLiveData<String?>()
    val ResponsetaxMode = MutableLiveData<CalculateTaxResponse?>()
    val vahanresponsetaxMode: LiveData<CalculateTaxResponse?> = ResponsetaxMode

    fun gettaxModeListener(
        state_cd: String,
        regn_no: String,
        tax_mode: String,
        pur_cd: String,
        noofperm: String
    ) {

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.getTaxModeParam( state_cd, regn_no, tax_mode, pur_cd, noofperm))
        val response = repository.gettaxModeListener(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {
                if (response.isSuccessful)
                {
                    if (response.code()==200)
                    {

                        try
                        {

                            val res = response?.body()
                            var decryptedString = DecryptedUtils.getDecResult(currentTime, res?.data!!)
                            var jsonObject = JSONObject(decryptedString)
                            if(jsonObject.has("errorcode"))
                            {
                                val gson = Gson()
                                val type = object : TypeToken<Errormodel>() {}.type
                                var errorResponse: Errormodel? = gson.fromJson(decryptedString, type) ;
                                if (errorResponse != null)
                                {
                                    errorMessagetaxMode.postValue(errorResponse.errorDesc)
                                }
                            }
                            else
                            {
                                val gson = Gson()
                                val calTax: CalculateTaxResponse =
                                    gson.fromJson(decryptedString, CalculateTaxResponse::class.java)
                                ResponsetaxMode.postValue(calTax)
                            }
                        }
                        catch (e:Exception)
                        {
                            errorMessagetaxMode.postValue("Error")

                        }

                    }

                }

            }
            override fun onFailure(call: Call<SecurityModle>, t: Throwable)
            {
                errorMessagetaxMode.postValue("Error")
            }
        })
    }

    val errorMessage = MutableLiveData<String>()
    private val Response = MutableLiveData<TaxDataFormat>()
    val vahanresponse: LiveData<TaxDataFormat> = Response

    fun getvahancapi(state_cd: String, regn_no: String, chassis_no: String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.ReqtaxPurCdDesc(state_cd,regn_no,chassis_no))
        val response = repository.getvahancapi(requestBody,currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {

                try
                {
                    if (response.isSuccessful)
                    {
                        val res = response.body()
                        if (res != null)
                        {
                            val res = response?.body()
                            var decryptedString:String = DecryptedUtils.getDecResult(currentTime, res?.data!!)
                            var jsonObject = JSONObject(decryptedString)
                            if(jsonObject.has("errorDesc"))
                            {
                                if (jsonObject.getString("errorDesc").toString() != null)
                                {
                                    errorMessage.postValue(jsonObject.getString("errorDesc").toString())
                                }
                            }
                            else
                            {
                                val gson = Gson()
                                val taxDataFormat: TaxDataFormat = gson.fromJson(decryptedString, TaxDataFormat::class.java)
                                Response.postValue(taxDataFormat)
                            }
                        }
                    }

                }
                catch (e:Exception)
                {
                    e.printStackTrace()
                    errorMessage.postValue("Error")
                }
            }
            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorMessage.postValue("Error")
            }
        })
    }

    val errorMessageh = MutableLiveData<String>()
    private val Responseh = MutableLiveData<TaxPurCdDesc>()
    val homeresponse: LiveData<TaxPurCdDesc> = Responseh

    fun getprintreciept(offCd: String, purCd: String, regNo: String, stateCode: String, transNo: String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.getTaxPrintRequest(stateCode,offCd,transNo,regNo,purCd))
        val response = repository.getprintreciept(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {
                if (response.isSuccessful) {
                    val res = response.body()
                    if (res != null)
                    {
                        try
                        {
                            val res = response?.body()
                            var decryptedString:String = DecryptedUtils.getDecResult(currentTime, res?.data!!)
                            var jsonObject = JSONObject(decryptedString)
                          //  Log.d("DecRes-", decryptedString)
                        }
                        catch (e: Exception)
                        {
                             e.printStackTrace()
                             Log.d("DecRes-", e.localizedMessage)
                         }
                    }
                }
                else
                {
                    errorMessageh.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorMessageh.postValue(t.message)
            }
        })
    }

    val errorMessageap = MutableLiveData<String>()
    private val Responseap = MutableLiveData<Afterpayment>()
    val Afterpaymentresponse: LiveData<Afterpayment> = Responseap

    fun getafterpayment(encstring: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        var jsonObject = JSONObject()
        jsonObject.put("encstring",encstring)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())
        val response = repository.getafterpayment(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {
                if (response.isSuccessful) {
                    val res = response.body()
                    if (res != null) {
                        val res = response.body()
                        if (res != null)
                        {
                            val res = response?.body()
                            var decryptedString = DecryptedUtils.getDecResult(currentTime, res?.data!!)
                            val gson = Gson()
                            val afterpayment: Afterpayment = gson.fromJson(decryptedString, Afterpayment::class.java)
                            Responseap.postValue(afterpayment)
                        }
                    }
                }
                else
                {
                    errorMessageap.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable)
            {
                errorMessageap.postValue(t.message)
            }
        })
    }


}