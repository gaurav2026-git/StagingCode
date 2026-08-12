package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.RCSurrenderModle.RcSurrenderResModel
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel.RPSaveToDraftModel
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel.RPSaveToDraftResponse
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftRepository.RPSaveToDraftRepository
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RPSaveToDraftViewModel constructor(private val repository: RPSaveToDraftRepository) : ViewModel() {

    val rpSavetoDraftSuccess = MutableLiveData<RPSaveToDraftResponse>()
    val rpSavetoDraftFail = MutableLiveData<String>()

    fun rpSaveToDraft(rpSaveToDraftModel: RPSaveToDraftModel)
    {
        val currentTime: String = System.currentTimeMillis().toString()
        val gson = Gson()
        Log.e("Renewal Req", gson.toJson(rpSaveToDraftModel).toString())
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), gson.toJson(rpSaveToDraftModel).toString())
        val res = repository.rpSaveToDraftService(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try
                {
                    val respo = response?.body()
                    val decryptedString = DecryptedUtils.getDecResult(currentTime, respo!!.data!!)
                    Log.e("Renewal Of Permit D", decryptedString)
                    val gson = Gson()
                    val rpSavetodraft: RPSaveToDraftResponse =
                        gson.fromJson(decryptedString, RPSaveToDraftResponse::class.java)
                    rpSavetoDraftSuccess.postValue(rpSavetodraft)
                }
                catch (e: java.lang.Exception)
                {
                    rpSavetoDraftFail.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                rpSavetoDraftFail.postValue(t?.message)
            }
        })
    }

}