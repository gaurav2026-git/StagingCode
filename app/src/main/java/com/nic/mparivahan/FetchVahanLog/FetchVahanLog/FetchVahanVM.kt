package com.nic.mparivahan.FetchVahanLog.FetchVahanLog

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.FetchVahanLog.Pojo.DltVhnTransaction
import com.nic.mparivahan.FetchVahanLog.Pojo.VahanPojo
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.fetchSarathiLog.FetchSarthiPojo.FetchSarathiPojo
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class FetchVahanVM constructor(private val repository: VahanLogRepo) : ViewModel() {

    var mVahanPojo = MutableLiveData<VahanPojo>()
    var mDltVhnTransaction = MutableLiveData<DltVhnTransaction>()

    val errorMessage = MutableLiveData<String>()

    fun fetchVahan(
        vahlogCtzId: Int,
        vahlogStatus: Boolean
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchVahanUtils.getRequestParam(vahlogCtzId,vahlogStatus).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        val response = repository.fetchVahanRepo(requestBody, currentTime)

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
               //     Log.d("fetchVhnLogResp", decryptedString)
                    val gson = Gson()
                    val mmVahanPojo: VahanPojo =
                        gson.fromJson(
                            decryptedString.toString(),
                            VahanPojo::class.java
                        )

                    mVahanPojo.postValue(mmVahanPojo)
                } catch (error: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

    fun dltVahanTras(
        vahlogRecordId: Int,
        vahlogStatus: Boolean
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchVahanUtils.getDltRequestParam(vahlogRecordId,vahlogStatus).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.dltVahanTrans(requestBody, currentTime)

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
             //       Log.d("dlt_vhn_trn", decryptedString)
                    val gson = Gson()
                    val mmmDltVhnTransaction: DltVhnTransaction =
                        gson.fromJson(
                            decryptedString.toString(),
                            DltVhnTransaction::class.java
                        )

                    mDltVhnTransaction.postValue(mmmDltVhnTransaction)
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