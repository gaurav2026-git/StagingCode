package com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.TOCommonRepository.TOCommonRepository
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.ToCommonModel2.ToCommonModel2
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TOCommonViewModel constructor(private val repository: TOCommonRepository) : ViewModel() {
    val commonLiveDataSuccess = MutableLiveData<ToCommonModel2>()
    val commonLiveDataFailure = MutableLiveData<String>()


    fun getCommonData() {
        val jsonObject = JSONObject()
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody =
            RequestBody.create("application/json".toMediaTypeOrNull(), jsonObject.toString())

        val res = repository.getTOCommonData(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    if (response.isSuccessful && response.body() != null) {
                        val respo = response.body()
                        val decryptedString =
                            DecryptedUtils.getDecResult(currentTime, respo?.data ?: "")

                        Log.e("common data", decryptedString.toString())

                        val gson = Gson()
                        val toResponse: ToCommonModel2 =
                            gson.fromJson(decryptedString, ToCommonModel2::class.java)

                        commonLiveDataSuccess.postValue(toResponse)
                    } else {
                        // Handle 4xx / 5xx
                        val errorCode = response.code()
                        val errorMsg = response.errorBody()?.string()
                        Log.e("API_ERROR", "Code: $errorCode, Msg: $errorMsg")

                        commonLiveDataFailure.postValue("Server error ($errorCode). Please try again.")
                    }
                } catch (e: Exception) {
                    Log.e("API_EXCEPTION", "Parsing error: ${e.message}", e)
                    commonLiveDataFailure.postValue("Something went wrong while processing data.")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                Log.e("API_FAILURE", "Network failure: ${t.message}", t)
                commonLiveDataFailure.postValue("Unable to connect. Please check your network.")
            }
        })
    }


}