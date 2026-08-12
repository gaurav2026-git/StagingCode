package com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyViewModel

import android.annotation.SuppressLint
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel.AvailableFancyModel
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyModel.Data
import com.nic.mparivahan.VahanServices.FancyServices.AvailableFancyRepository.AvailableFancyRepository
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AvailableFancyViewModel constructor(private val repository: AvailableFancyRepository) : ViewModel() {
    val availableFancyNumber = MutableLiveData<AvailableFancyModel>()
    val availableFancyNumberError = MutableLiveData<String>()

    fun getAvailbleFancyNumber(stateCode: String, rtoCode: String,pageSize:String,page:String) {
        var currentTime: String = System.currentTimeMillis().toString()

        val jsonObject = JSONObject()
        jsonObject.put("stateCode", stateCode)
        jsonObject.put("rtoCode", rtoCode)
        jsonObject.put("pageSize", pageSize)
        jsonObject.put("pageNumber", page)
        val requestBody: RequestBody =
            RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())
        val request = repository.availableFancyNumber(requestBody,currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            @SuppressLint("ObsoleteSdkInt")
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try
                {
                    val res = response.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val data: AvailableFancyModel = gson.fromJson(decryptedString.toString(), AvailableFancyModel::class.java)

                    if(data.status.equals("SUCCESS"))
                    {
                        availableFancyNumber.postValue(data)
                        availableFancyNumberError.postValue(data.status)

                    }
                    else
                    {
                        availableFancyNumberError.postValue(data.message)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    availableFancyNumberError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                availableFancyNumberError.postValue("error")

            }

        })}


}
