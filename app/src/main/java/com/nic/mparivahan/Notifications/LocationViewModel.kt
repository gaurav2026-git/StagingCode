package com.nic.mparivahan.Notifications

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Sos.SModle.ContactSaveSucess
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class LocationViewModel constructor(private val repository: LocationRepository) : ViewModel(){

    var mLocation = MutableLiveData<LocationResponse>()
    val errorMessage = MutableLiveData<String>()

    fun submitLocationNotification(
            userId: Int,
            disticId: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                LocationUtilFields.getLocationStatus(userId, disticId).toString()
        )
        var currentTime: String = System.currentTimeMillis().toString()

        val response = repository.getNotificationLocation(requestBody,currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                    call: Call<SecurityModle>?,
                    response: Response<SecurityModle>?
            ) {

                try
                {

                    val res = response?.body()
                    var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            }
                            else
                            {
                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                            }


                    val gson = Gson()
                    val LocationResponse: LocationResponse =
                            gson.fromJson(decryptedString, LocationResponse::class.java)


             //       Log.d("submit_offence_resp", response?.body().toString())
                    mLocation.postValue(LocationResponse)
                } catch (error: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

}