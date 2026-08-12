package com. nic.mparivahan.Checkpost.CheckPostViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Checkpost.CheckPostModel.CheckPostReceiptDetailNew
import com.nic.mparivahan.Checkpost.CheckPostRepository.CheckPostRepository
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterModel.AllotmentLetterModel

import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CheckPostViewModel constructor(private val repository: CheckPostRepository):ViewModel() {
    val checKPostSuccessModel = MutableLiveData<CheckPostReceiptDetailNew>()
    val checkPostErrorModel = MutableLiveData<String>()

    val checkPostVehcileModel=MutableLiveData<CheckPostReceiptDetailNew>()
    val checkPostVehicleErrorModel=MutableLiveData<String>()

    fun getCheckpotsUsingReceiptNo(inputValue: String)
    {
        try
        {
            var currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.chekPostStat(inputValue).toString())
            val request = repository.getCheckPostDetail(requestBody,currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                override fun onResponse(
                    call: Call<SecurityModle>?,
                    response: Response<SecurityModle>?
                ) {
                    try
                    {
                        val res = response?.body()
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val gson = Gson()
                        val checkpostreceiptDetails: CheckPostReceiptDetailNew = gson.fromJson(decryptedString, CheckPostReceiptDetailNew::class.java)
                        checKPostSuccessModel.postValue(checkpostreceiptDetails)
                    }
                    catch (e: java.lang.Exception)
                    {
                        checkPostErrorModel.postValue("Error")
                        e.printStackTrace()
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    checkPostErrorModel.postValue("error")
                    Log.e("testPostError",t.toString())
                    Log.e("testPost", VUtility.chekPostStat(inputValue).toString())
                }
            }
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    fun getCheckpotsUsingVehicleNo(stateCd: String,regnNo:String) {
        Log.e("VehicleTest",stateCd+":"+regnNo)
        try
        {
            var currentTime: String = System.currentTimeMillis().toString()
            val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                VUtility.chekPostStatVehicle(stateCd,regnNo).toString())
            val request = repository.getCheckPostDetailVehicle(requestBody,currentTime)
            request.enqueue(object : Callback<SecurityModle> {
                override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
                {
                    try
                    {
                        val res = response?.body()
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val gson = Gson()
                        val checkpostreceiptDetails: CheckPostReceiptDetailNew = gson.fromJson(decryptedString, CheckPostReceiptDetailNew::class.java)
                        checkPostVehcileModel.postValue(checkpostreceiptDetails)

                    }
                    catch (e: java.lang.Exception)
                    {
                        checkPostVehicleErrorModel.postValue("No data available")
                        e.printStackTrace()
                    }
                }

                override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                    checkPostVehicleErrorModel.postValue("error")

                }

            }


            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }




}