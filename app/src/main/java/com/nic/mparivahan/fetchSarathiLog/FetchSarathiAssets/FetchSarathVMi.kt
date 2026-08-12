package com.nic.mparivahan.fetchSarathiLog.FetchSarathiAssets

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.FetchVahanLog.FetchVahanLog.FetchVahanUtils
import com.nic.mparivahan.FetchVahanLog.Pojo.DltVhnTransaction
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.fetchSarathiLog.FetchSarthiPojo.FetchSarathiPojo
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*


class FetchSarathVMi constructor(private val repository: fetchSarathiRepo) : ViewModel() {

    var mFetchSarathiPojo = MutableLiveData<FetchSarathiPojo>()
    var mDltSarTransaction = MutableLiveData<DltVhnTransaction>()

    val errorMessage = MutableLiveData<String>()

    fun fetchSarathiVM(
        CtzId: Int,
        sarlogStatus: Boolean
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchSarathiUtils.getRequestParam(CtzId, sarlogStatus).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.fetchSarathiRepo(requestBody, currentTime)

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
                        } else
                        {

                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()

                        }
                    Log.d("fetchSarthiResp", decryptedString)
                    val gson = Gson()
                    val mmFetchSarathiPojo: FetchSarathiPojo =
                        gson.fromJson(
                            decryptedString.toString(),
                            FetchSarathiPojo::class.java
                        )
                    mFetchSarathiPojo.postValue(mmFetchSarathiPojo)
                } catch (error: Exception) {
                    Log.d("fetchSarthiErr", error.localizedMessage)
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

    fun dltSarathiTras(
        sRecordId: Int,
        sStatus: Boolean
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchSarathiUtils.DltSarRequestParam(sRecordId,sStatus).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.dltSarTrans(requestBody, currentTime)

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
                   // Log.d("dlt_sar_trn", decryptedString)
                    val gson = Gson()
                    val mmmDltVhnTransaction: DltVhnTransaction =
                        gson.fromJson(
                            decryptedString.toString(),
                            DltVhnTransaction::class.java
                        )
                    mDltSarTransaction.postValue(mmmDltVhnTransaction)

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