package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPModel.MFPResponseModel
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeRepository.TOPurposeRepository
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOPurposeData.TOPurposeResponseData.TOPurposeResponseData
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TOPurposeViewModel constructor(private val repository: TOPurposeRepository) : ViewModel() {
    val purposeLiveDataSuccess = MutableLiveData<TOPurposeResponseData>()
    val purposeLiveDataError = MutableLiveData<String>()


    fun getPuroposeData(stateCode: String)
    {
        var jsonObject = JSONObject()
        jsonObject.put("stateCode",stateCode)

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create("application/json".toMediaTypeOrNull(), jsonObject.toString())
        val res = repository.getTOPuroposeData(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?)
            {
                try
                {
                    val respo = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, respo!!.data!!)
                    val gson = Gson()
                    val mfpResponse: TOPurposeResponseData = gson.fromJson(decryptedString, TOPurposeResponseData::class.java)
                    purposeLiveDataSuccess.postValue(mfpResponse!!)
                }
                catch (e: java.lang.Exception)
                {

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {

            }
        })
    }

}