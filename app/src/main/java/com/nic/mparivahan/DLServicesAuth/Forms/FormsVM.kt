package com.nic.mparivahan.DLServicesAuth.Forms

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FormsVM constructor(private val repository: FormRepo) : ViewModel() {

    var mFormsVMM = MutableLiveData<FormsPojo>()
    var mFormsVM1 = MutableLiveData<FormsPojo>()
    var mForms1 = MutableLiveData<FormsPojo>()
    val errorMessage = MutableLiveData<String>()


    fun form2VM(apl : String, db : String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), JSONObject().toString())
        val response = repository.form2Fun(requestBody,apl, db)

        response.enqueue(object : Callback<FormsPojo> {
            override fun onResponse(
                call: Call<FormsPojo>?,
                response: Response<FormsPojo>?
            ) {
                try {

                    mFormsVMM.postValue(response?.body())
                    Log.v("dl_response",response?.body().toString())

                } catch (erro: Exception) {
                    errorMessage.postValue("error")
                }
            }

            override fun onFailure(call: Call<FormsPojo>?, t: Throwable?) {
              //  Log.d("dl_response2","response?.body().toString()")
                errorMessage.postValue("error")
            }
        })
    }

    fun form1AVM(apl : String, db : String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), JSONObject().toString())
        val response = repository.form1AFun(requestBody,apl, db)

        response.enqueue(object : Callback<FormsPojo> {
            override fun onResponse(
                call: Call<FormsPojo>?,
                response: Response<FormsPojo>?
            ) {
                try {
                    mFormsVM1.postValue(response?.body())
                    Log.v("dl_response",response?.body().toString())

                } catch (erro: Exception) {
                    errorMessage.postValue("error")
                }
            }

            override fun onFailure(call: Call<FormsPojo>?, t: Throwable?) {
            //    Log.d("dl_response2","response?.body().toString()")
                errorMessage.postValue("error")
            }
        })
    }

   fun form1VM(apl : String, db : String) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), JSONObject().toString())
        val response = repository.form1Fun(requestBody,apl, db)

        response.enqueue(object : Callback<FormsPojo> {
            override fun onResponse(
                call: Call<FormsPojo>?,
                response: Response<FormsPojo>?
            ) {
                try {
                    mForms1.postValue(response?.body())
                    Log.v("dl_response",response?.body().toString())

                } catch (erro: Exception) {
                    errorMessage.postValue("error")
                }
            }

            override fun onFailure(call: Call<FormsPojo>?, t: Throwable?) {
            //    Log.d("dl_response2","response?.body().toString()")
                errorMessage.postValue("error")
            }
        })
    }

}