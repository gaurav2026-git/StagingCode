package com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVModel.AOVModel
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVRepository.AOVRepository
import com.nic.mparivahan.VahanServices.AlterationOfVehicle.AOVSaveToDraftModel.AOVSaveToDraftReponse
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AOVViewModel constructor(private val repository: AOVRepository) : ViewModel() {

    val aovViewModelSuccess= MutableLiveData<AOVModel>()
    val aovViewModelError = MutableLiveData<String>()

    fun getaovData(regNo:String,offCd:String,purCd:String,stateCd:String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.getRcDetailsForAlter(regNo,offCd,purCd,stateCd))
        val res = repository.getAOVData(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try
                {
                    val res = response?.body()
                    val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    Log.d("Alternation Res", decryptedString)
                    val gson = Gson()
                    val  nonResponse: AOVModel =
                        gson.fromJson(decryptedString, AOVModel::class.java)
                    aovViewModelSuccess.postValue(nonResponse!!)

                }
                catch (e: java.lang.Exception)
                {
                    aovViewModelError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                aovViewModelError.postValue(t?.message)
            }
        })
    }

}