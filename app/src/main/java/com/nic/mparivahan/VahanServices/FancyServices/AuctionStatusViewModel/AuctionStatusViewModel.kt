package com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.FancyServices.AllotmentLetterModel.AllotmentLetterModel
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusModel.AuctionStatusModel
import com.nic.mparivahan.VahanServices.FancyServices.AuctionStatusServices.AuctionStatusRepository
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AuctionStatusViewModel constructor(private val repository: AuctionStatusRepository) : ViewModel()
{

    val auctionStatusView = MutableLiveData<AuctionStatusModel>()
    val auctionStatusError = MutableLiveData<String>()


    //vahan receipt -- >
    fun validateReceipt(ackNumber:String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        var json = JSONObject()
        json.put("ackNo",ackNumber)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), json.toString())
        val res = repository.auctionStatus(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {

                try
                {
                    var it=response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, it!!.data!!)
                    val gson = Gson()
                    val appLetterModel: AuctionStatusModel = gson.fromJson(decryptedString, AuctionStatusModel::class.java)

                    if(appLetterModel!!.message.equals("Record found."))
                    {
                        auctionStatusView.postValue(appLetterModel!!)
                    }
                    else
                    {
                        auctionStatusError.postValue(appLetterModel.message!!)
                    }
                }
                catch (e:Exception)
                {
                    auctionStatusError.postValue("Please try after some time!")

                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                auctionStatusError.postValue(t.toString())
            }
        })
    }


}
