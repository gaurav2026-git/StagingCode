package com.nic.mparivahan.PushNoti

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.FetchVahanLog.Pojo.DltVhnTransaction
import com.nic.mparivahan.PushNoti.Pojo.DltNotPojo
import com.nic.mparivahan.PushNoti.Pojo.NotificationResponse
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*


class NotVM constructor(private val repository: NotRepo) : ViewModel() {

    var mNotificationResponse = MutableLiveData<NotificationResponse>()
    val mError = MutableLiveData<String>()

    var dltNotResponse = MutableLiveData<DltVhnTransaction>()

    fun notiVM(
            idValue: Long
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                PushUtils.pushUtilsFun(
                        idValue
                ).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.fetcNotRes(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                    call: Call<SecurityModle>?,
                    response: Response<SecurityModle>?
            ) {

                try {
                    val res = response?.body()
                    var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            } else {

                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()

                            }
                    //      Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mmNotificationResponse: NotificationResponse =
                            gson.fromJson(
                                    decryptedString.toString(),
                                    NotificationResponse::class.java
                            )

                    //   Log.d("response", response?.body().toString())
                    mNotificationResponse.postValue(mmNotificationResponse)
                } catch (error: Exception) {
                    mError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mError.postValue(t?.message)
            }
        })
    }

    fun dltNotVM(
            idValue: Any
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                PushUtils.dltpushUtilsFun(idValue as Long).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.notDelRepo(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                    call: Call<SecurityModle>?,
                    response: Response<SecurityModle>?
            ) {

                try {
                    val res = response?.body()
                    var decryptedString: String =
                            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res?.data))
                                ).toString()
                            } else {
                                SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                            }
                 //   Log.d("Response", decryptedString)
                    val gson = Gson()
                    val mmNotificationResponse: DltVhnTransaction =
                            gson.fromJson(
                                    decryptedString.toString(),
                                    DltVhnTransaction::class.java
                            )

                  //  Log.d("response", response?.body().toString())
                    dltNotResponse.postValue(mmNotificationResponse)
                } catch (error: Exception) {
                    mError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                mError.postValue(t?.message)
            }
        })
    }
}