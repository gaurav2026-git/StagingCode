package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.BuyerView.TOBuyer.TOBuyerApplication.TOBuyerModel.TOFetchApplicationDetails
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerApplicationRepo.TOBuyerApplicationRepo
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TOBuyerApplicationViewModel constructor(private val repository: TOBuyerApplicationRepo) : ViewModel() {

    var getApplicantDetailSuccess = MutableLiveData<TOFetchApplicationDetails>()
    var getApplicatntDetailError = MutableLiveData<String>()

    fun getAppDetails(applNo: String,isRC:Boolean,reg:String,chassi:String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        var res: Call<SecurityModle>? = null
        if(isRC)
        {
            var jsonObject = JSONObject()
            jsonObject.put("chassisNo",chassi)
            jsonObject.put("regnNo",reg)
            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(), jsonObject.toString())
            res = repository.getSelledetailsByRcChassis(requestBody,currentTime)
        }
        else
        {
            var jsonObject = JSONObject()
            jsonObject.put("applNo",applNo)
            val requestBody: RequestBody = RequestBody.create(
                "application/json".toMediaTypeOrNull(), jsonObject.toString())
            res = repository.getAppDetails(requestBody,currentTime)
        }
        res?.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try
                {
                    val res = response?.body()
                    if(response?.code() == 200)
                    {
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        var jsonObject = JSONObject(decryptedString)
                        if(jsonObject.has("apiMessage"))
                        {
                            var jobj = jsonObject.getJSONObject("apiMessage")
                            if(jobj.getInt("statusCode")==200)
                            {
                                val gson = Gson()
                                val mfpResponse: TOFetchApplicationDetails = gson.fromJson(decryptedString, TOFetchApplicationDetails::class.java)
                                getApplicantDetailSuccess.postValue(mfpResponse)
                            }
                            else
                            {
                                getApplicatntDetailError.postValue(jobj.getString("developerMessage"))
                            }
                        }
                    }
                                   }
                catch (e:Exception)
                {
                    Log.e("applicantDetailError", e.toString())
                    getApplicatntDetailError.postValue("Error")
                }}

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getApplicatntDetailError.postValue("Error")
                Log.e("applicantDetailError","something went wrong")
            }
        })
    }

}