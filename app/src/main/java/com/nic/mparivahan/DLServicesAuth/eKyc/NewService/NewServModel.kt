package com.nic.mparivahan.DLServicesAuth.eKyc.NewService

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.NewService.NewServPojo.ServPojo
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


//class NewServModel constructor(private val repository: NewServRepo) : ViewModel() {
//
//    var mServPojo = MutableLiveData<ServPojo>()
//    val errorM = MutableLiveData<String>()
//
//    fun newCheckList(
//        stateCd: String, rtoCode: String) {
//        val requestBody: RequestBody = RequestBody.create(
//            "application/json".toMediaTypeOrNull(),
//            submitService(
//                stateCd,
//                rtoCode
//            ).toString()
//        )
//
//        val response = repository.newServRepo(requestBody)
//
//        response.enqueue(object : Callback<ServPojo> {
//            override fun onResponse(
//                call: Call<ServPojo>?,
//                response: Response<ServPojo>?
//            ) {
//                try {
//                    mServPojo.postValue(response?.body())
//                } catch (erro: Exception) {
//                    errorM.postValue("error")
//                }
//            }
//
//            override fun onFailure(call: Call<ServPojo>?, t: Throwable?) {
//                errorM.postValue("error")
//            }
//        })
//    }
//
//    private fun submitService(
//        stateCd: String, rtoCode: String
//    ): JSONObject {
//
//        val obj = JSONObject()
//
//        obj.put("stateCd", stateCd)
//        obj.put("rtoCode", rtoCode)
//
//        return obj
//    }
//
//}