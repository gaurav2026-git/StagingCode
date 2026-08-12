package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.VahanModel.PrintReceiptValidateModel
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftModel.TOSaveToDraftResponse
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftModel.ToSavetoDraftModelX
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOSaveToDraftRepository.TOSaveToDraftRepository
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.ToCommonModel2.ToCommonModel2
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TOSaveToDraftViewModel constructor(private val repository: TOSaveToDraftRepository) : ViewModel() {

    val toSavetoDraftSuccess = MutableLiveData<TOSaveToDraftResponse>()
    val toSavetoDraftFail = MutableLiveData<String>()

    fun toSaveToDraft(toSavetoDraftModelX: ToSavetoDraftModelX)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        var gson = Gson()
        val requestBody: RequestBody = RequestBody.create("application/json".toMediaTypeOrNull(), gson.toJson(toSavetoDraftModelX).toString())
        val res = repository.toSaveToDraftService(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            )
            {
                try
                {
                    val respo = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, respo!!.data!!)
                    val gson = Gson()
                    val torespose: TOSaveToDraftResponse =
                        gson.fromJson(decryptedString, TOSaveToDraftResponse::class.java)
                    toSavetoDraftSuccess.postValue(torespose!!)
                    /*else
                    {
                        val mError = gson.fromJson(response?.errorBody()!!.string(), TOSaveToDraftResponse::class.java)
                        toSavetoDraftSuccess.postValue(mError)
                    }
*/ }
                catch (e: java.lang.Exception)
                {
                    toSavetoDraftFail.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                toSavetoDraftFail.postValue(t?.message)
                Log.e("Result -->","error on Failure" )

            }
        })
    }

}