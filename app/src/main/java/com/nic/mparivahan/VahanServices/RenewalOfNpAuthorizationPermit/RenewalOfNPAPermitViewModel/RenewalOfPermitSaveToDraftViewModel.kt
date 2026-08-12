package com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.FeeModel.PermitFee
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfNPAPermitRepository.RenewalOfNPARepositorySaveToDraftRepository
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfPermitSaveToDraftModel.RenewalOfPermitSaveToDraftResponse
import com.nic.mparivahan.VahanServices.RenewalOfNpAuthorizationPermit.RenewalOfPermitSaveToDraftModel.RenewalOfPermitSavetoDraftRequest
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RenewalOfPermitSaveToDraftViewModel constructor(private val repository: RenewalOfNPARepositorySaveToDraftRepository) : ViewModel() {

    val permitSavetoDraftSuccess = MutableLiveData<RenewalOfPermitSaveToDraftResponse>()
    val permitSavetoDraftError = MutableLiveData<String>()


    fun permitSaveToDraft(renewal: RenewalOfPermitSavetoDraftRequest) {

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.getPermitRenewal(renewal))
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
                    val response: RenewalOfPermitSaveToDraftResponse =
                        gson.fromJson(decryptedString, RenewalOfPermitSaveToDraftResponse::class.java)
                    permitSavetoDraftSuccess.postValue(response!!)
                }
                catch (e: java.lang.Exception)
                {
                    permitSavetoDraftError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                permitSavetoDraftError.postValue(t?.message)
            }
        })
    }

}