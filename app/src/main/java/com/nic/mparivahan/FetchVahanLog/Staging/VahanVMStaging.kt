package com.nic.mparivahan.FetchVahanLog.Staging

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.nic.mparivahan.FetchVahanLog.FetchVahanLog.FetchVahanUtils
import com.nic.mparivahan.FetchVahanLog.FetchVahanLog.VahanLogRepo
import com.nic.mparivahan.FetchVahanLog.Pojo.DltVhnTransaction
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class VahanVMStaging constructor(private val repository: VahanLogRepoStaging) : ViewModel() {

    var mDltVhnTransaction = MutableLiveData<DltVhnTransaction>()
    var mDltSarTransaction = MutableLiveData<DltVhnTransaction>()
    var mDltTransaction = MutableLiveData<DltVhnTransaction>()
    val errorMessage = MutableLiveData<String>()

    fun dltVahanTranStg(
        vahlogRecordId: Int,
        vahlogStatus: Boolean
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchVahanUtils.getDltRequestParam(vahlogRecordId,vahlogStatus).toString()
        )

        val response = repository.dltVahanTranStg(requestBody)

        response.enqueue(object : Callback<DltVhnTransaction> {
            override fun onResponse(
                call: Call<DltVhnTransaction>?,
                response: Response<DltVhnTransaction>?
            ) {

                try {
                    mDltVhnTransaction.postValue(response?.body()!!)
                } catch (error: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<DltVhnTransaction>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

/*
    fun dltSarthiTranStg(
        vahlogRecordId: Int,
        vahlogStatus: Boolean
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchVahanUtils.DltSarRequestParam(vahlogRecordId,vahlogStatus).toString()
        )

        val response = repository.dltSarthiTranStg(requestBody)

        response.enqueue(object : Callback<DltVhnTransaction> {
            override fun onResponse(
                call: Call<DltVhnTransaction>?,
                response: Response<DltVhnTransaction>?
            ) {

                try {
                    mDltSarTransaction.postValue(response?.body()!!)
                } catch (error: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<DltVhnTransaction>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

    fun dltTranStg(
        RecordId: Int,
        mStatus: Boolean
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchVahanUtils.DltRequestParam(RecordId, mStatus).toString()
        )

        val response = repository.dltClnTranStg(requestBody)

        response.enqueue(object : Callback<DltVhnTransaction> {
            override fun onResponse(
                call: Call<DltVhnTransaction>?,
                response: Response<DltVhnTransaction>?
            ) {

                try {
                    mDltTransaction.postValue(response?.body()!!)
                } catch (error: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<DltVhnTransaction>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }
*/

}