package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerSaveToDraftAAdhar.TOSavetoDraftViewModelBuyerAAdahar

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.SellerResponse
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOBuyer.TOBuyerApplication.TOBuyerSaveToDraftAAdhar.ToSaveToDraftBuyerRepo.ToDraftRepoBuyer
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ToVModelBuyerAadhar constructor(private val repository: ToDraftRepoBuyer) : ViewModel() {

    val toSavetoDraftSuccess = MutableLiveData<SellerResponse>()
    val toSavetoDraftFail = MutableLiveData<String>()

    fun toSaveToDraft(request:String)
    {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create("application/json".toMediaTypeOrNull(), request)
        val res = repository.toSaveToDraftService(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?)
            {
                try
                {
                    val respo = response?.body()
                    if(response?.code() ==200)
                    {
                        val decryptedString = DecryptedUtils.getDecResult(currentTime, respo!!.data!!)
                        Log.d("Save To Draft", decryptedString)
                        val jsonObject = JSONObject(decryptedString)
                        if(jsonObject.has("apiMessage"))
                        {
                            val jobj = jsonObject.getJSONObject("apiMessage")
                            if(jobj.getInt("statusCode")==200)
                            {
                                val gson = Gson()
                                val mfpResponse: SellerResponse = gson.fromJson(decryptedString, SellerResponse::class.java)
                                toSavetoDraftSuccess.postValue(mfpResponse)
                            }
                            else
                            {
                                toSavetoDraftFail.postValue(jobj.getString("developerMessage"))
                            }
                        }
                    }
                }
                catch (e: java.lang.Exception)
                {
                    toSavetoDraftFail.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                toSavetoDraftFail.postValue(t?.message)
            }
        })
    }

}