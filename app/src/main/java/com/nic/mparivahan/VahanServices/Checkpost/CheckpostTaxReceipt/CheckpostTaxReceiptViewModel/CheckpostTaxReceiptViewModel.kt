package com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptViewModel

import android.annotation.SuppressLint
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptModel.CheckpostTaxReceiptDownload
import com.nic.mparivahan.VahanServices.Checkpost.CheckpostTaxReceipt.CheckpostTaxReceiptRepository.CheckpostTaxReceiptRepo
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel.AvailableFancyModel
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CheckpostTaxReceiptViewModel constructor(private val repository: CheckpostTaxReceiptRepo) : ViewModel() {
    val availableFancyNumber = MutableLiveData<CheckpostTaxReceiptDownload>()
    val availableFancyNumberError = MutableLiveData<String>()

    fun getAvailbleTaxReceipt(stateCode: String, regnNo: String) {

        var currentTime: String = System.currentTimeMillis().toString()
        val jsonObject = JSONObject()
        jsonObject.put("stateCd", stateCode)
        jsonObject.put("regnNo", regnNo)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())
        val request = repository.availableReceipt(requestBody,currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            @SuppressLint("ObsoleteSdkInt")
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val data: CheckpostTaxReceiptDownload = gson.fromJson(decryptedString.toString(), CheckpostTaxReceiptDownload::class.java)
                    if(data!!.isEmpty())
                    {
                        availableFancyNumberError.postValue("error")
                    }
                    else
                    {
                        availableFancyNumberError.postValue("SUCCESS")
                        availableFancyNumber.postValue(data!!)
                    }
                }
                catch (e: Exception)
                {
                    e.printStackTrace()
                    availableFancyNumberError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable)
            {
                availableFancyNumberError.postValue("error")
            }

        })}


}
