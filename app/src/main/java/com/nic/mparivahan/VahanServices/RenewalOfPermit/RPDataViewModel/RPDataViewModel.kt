package com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataModel.RPDataModel
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPDataRepository.RPDataRepository
import com.nic.mparivahan.VahanServices.RenewalOfPermit.RPSaveToDraftModel.RPSaveToDraftResponse
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility.Companion.getRpRequest
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RPDataViewModel constructor(private val repository: RPDataRepository) : ViewModel() {

    val rpDataViewModelSuceess= MutableLiveData<RPDataModel>()
    val rpDataViewModelError = MutableLiveData<String>()

    fun getRPData(regNo:String, stateCd:String,offCode:String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), getRpRequest(regNo, stateCd,offCode))
        val res = repository.getRpData(requestBody,currentTime)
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
                    val rpdetails: RPDataModel =
                        gson.fromJson(decryptedString, RPDataModel::class.java)
                    rpDataViewModelSuceess.postValue(rpdetails!!)
                    Log.d("vehiclepermitdetails", decryptedString)
                }
                catch (e: java.lang.Exception)
                {
                    Log.d("vehiclepermitdetails--", e.toString())
                    rpDataViewModelError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                Log.d("vehiclepermitdetails----", t.toString())
                rpDataViewModelError.postValue(t?.message)
            }
        })
    }

}