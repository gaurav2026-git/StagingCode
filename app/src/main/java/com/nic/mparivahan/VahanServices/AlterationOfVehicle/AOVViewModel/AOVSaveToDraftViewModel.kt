package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVRepository.AOVSaveToDraftRepository
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel.AOVSaveToDraftRequest
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel.AOVSaveToDraftReponse
import com.nic.mparivahan.VahanServices.Nominee.NModel.NomineeDraftResponse
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AOVSaveToDraftViewModel constructor(private val repository: AOVSaveToDraftRepository) : ViewModel() {

    val aovSavetoDraftSuccess = MutableLiveData<AOVSaveToDraftReponse>()
    val aovSavetoDraftError = MutableLiveData<String>()


    fun aovSaveToDraft(aov: AOVSaveToDraftRequest) {

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.getAOVJson(aov))
        val res = repository.saveToDraft(requestBody,currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try
                {
                    val res = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val  nonResponse: AOVSaveToDraftReponse =
                        gson.fromJson(decryptedString, AOVSaveToDraftReponse::class.java)
                    aovSavetoDraftSuccess.postValue(nonResponse!!)
                }
                catch (e: java.lang.Exception)
                {
                    aovSavetoDraftError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                aovSavetoDraftError.postValue(t?.message)
            }
        })
    }

}