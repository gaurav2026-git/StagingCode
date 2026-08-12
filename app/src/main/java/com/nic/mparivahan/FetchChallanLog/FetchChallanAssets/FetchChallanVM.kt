package com.nic.mparivahan.FetchChallanLog.FetchChallanAssets

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.FetchChallanLog.PojoChallan.FetchChallanResponse
import com.nic.mparivahan.FetchVahanLog.Pojo.DltVhnTransaction
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class FetchChallanVM constructor(private val repository: FetchchallanRepo) : ViewModel() {

    var mFetchChallanResponse = MutableLiveData<FetchChallanResponse>()
    var mDltTransaction = MutableLiveData<DltVhnTransaction>()

    val errorMessage = MutableLiveData<String>()

    fun fetchCallanVM(
        CtzId: Long,
        echlogStatus: Boolean
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchChallanUtils.cllnReq(CtzId, echlogStatus).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.fetchChallanRepo(requestBody, currentTime)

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
                   Log.e("Response0012-->", decryptedString)
                    val gson = Gson()
                    val mmFetchChallanResponse: FetchChallanResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            FetchChallanResponse::class.java
                        )
                    mFetchChallanResponse.postValue(mmFetchChallanResponse)
                }
                catch (error: Exception)
                {
                    Log.e("Error-->0012->", error.toString())

                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                errorMessage.postValue(t?.message)
            }
        })
    }

    fun dltClnTras(
        cRecordId: Long,
        cStatus: Boolean
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchChallanUtils.DltRequestParam(cRecordId, cStatus).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.dltClnTrans(requestBody, currentTime)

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
                    Log.d("dlt_trn", decryptedString)
                    val gson = Gson()
                    val mmmDltVhnTransaction: DltVhnTransaction =
                        gson.fromJson(
                            decryptedString.toString(),
                            DltVhnTransaction::class.java
                        )
                    mDltTransaction.postValue(mmmDltVhnTransaction)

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