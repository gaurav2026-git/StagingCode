package com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitModel.NPAPermitResponseModel
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitRepository.RenewalOfNPAPermitRepository
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility.Companion.getNpPermitViewModle
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RenewalOfNPAPermitViewModel constructor(private val repository: RenewalOfNPAPermitRepository) : ViewModel() {
    val permitControllerSuccess = MutableLiveData<NPAPermitResponseModel>()
    val permitControllerFailure = MutableLiveData<String>()


    fun getpermitCOntrollerData(regnNo: String,stateCode: String,officeCode: String)
    {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getNpPermitViewModle(regnNo,stateCode,officeCode))
        val res = repository.getNPAPermitDetail(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try
                {
                    val respo = response?.body()
                    val decryptedString = DecryptedUtils.getDecResult(currentTime, respo!!.data!!)
                    Log.e("Home Permit D", decryptedString)
                    val gson = Gson()
                    val permitResponse: NPAPermitResponseModel = gson.fromJson(decryptedString, NPAPermitResponseModel::class.java)
                    permitControllerSuccess.postValue(permitResponse)
                }
                catch (e: java.lang.Exception)
                {
                    permitControllerFailure.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                permitControllerFailure.postValue("Error")

            }
        })
    }


}