package com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusModel.AuctionStatusModel
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusServices.AuctionStatusRepository
import com.nic.mparivahan.VahanServices.FancyServices.FancyFeesModel.FancyFeesModel
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionModel.RunningAuctionRequestModel
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionModel.RunningAuctionResponseModel
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionRepository.RunningAuctionRepository
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RunningAuctionViewModel constructor(private val repository: RunningAuctionRepository) : ViewModel()
{

    val runningAuctionSuccess = MutableLiveData<RunningAuctionResponseModel>()
    val runningAuctionError = MutableLiveData<String>()


    //vahan receipt -- >
    fun runningAuction(stateCode:String,rtoCode:String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val jsonObject = JSONObject()
        jsonObject.put("stateCode", stateCode)
        jsonObject.put("rtoCode", rtoCode)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())
        val res = repository.auctionStatus(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {

                val res = response?.body()
                var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                val gson = Gson()
                val runningAcution: RunningAuctionResponseModel = gson.fromJson(decryptedString, RunningAuctionResponseModel::class.java)
                if(runningAcution?.status.equals("SUCCESS"))
                {
                    runningAuctionSuccess.postValue(runningAcution)
                    runningAuctionError.postValue("SUCCESS")
                }
                else
                {
                    runningAuctionError.postValue(runningAcution?.message)
                }


            }
            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                runningAuctionError.postValue(t.toString())
                Log.e("Error3", "Error")

            }
        })
    }


}
