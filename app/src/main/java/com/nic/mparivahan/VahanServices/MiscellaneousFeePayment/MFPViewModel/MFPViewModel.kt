package com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.FeeModel.PermitFee
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPModel.MFPRequestModel
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPModel.MFPResponseModel
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPRepository.MFPRepository
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MFPViewModel constructor(private val repository: MFPRepository) : ViewModel() {

    val mfpSavetoDraftSuccess = MutableLiveData<MFPResponseModel>()
    val mfpSavetoDraftError = MutableLiveData<String>()

    fun mfpSaveToDraft(mfp: MFPRequestModel)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.getMFPJson(mfp))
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
                    val mfpResponse: MFPResponseModel =
                        gson.fromJson(decryptedString, MFPResponseModel::class.java)
                    mfpSavetoDraftSuccess.postValue(mfpResponse)
                }
                catch (e: java.lang.Exception)
                {
                    mfpSavetoDraftError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mfpSavetoDraftError.postValue(t?.message)
            }
        })
    }

}