package com.nic.mparivahan.RC.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Conts.Contstant.Companion.PERMITSUCCESS
import com.nic.mparivahan.RC.Repository.PermitRepository
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import okhttp3.ResponseBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PermitViewModel constructor(private val repository: PermitRepository) : ViewModel() {

    var permitLiveData = MutableLiveData<HashMap<String, String>>()
    var permitLiveDataError = MutableLiveData<String>()

    fun getAllIndiaPermit(jsonObject: JSONObject) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody =
            RequestBody.create("application/json".toMediaTypeOrNull(), jsonObject.toString())
        val request = repository.getAllIndiaPermit(requestBody, currentTime)

        request.enqueue(object : Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                try {
                    if (response.isSuccessful && response.code() == 200) {
                        try {
                            val res = response.body()!!.string()
                            var details = JSONObject(res)
                            if (details.has("errorCode")) {
                                if (details.getString("errorCode").equals(PERMITSUCCESS)) {
                                    var decryptedText: String? =
                                        com.nic.mparivahan.RC.javafile.Encryptor.decrypt(
                                            details.getString("data"),
                                            APIController.getInstance().PermitKey()
                                        )
                                    var permitJson = JSONObject(decryptedText)
                                    if (permitJson.has("permitNo") && permitJson.has("permitUpto")) {
                                        var hashMap = HashMap<String, String>()
                                        hashMap.clear()
                                        hashMap.put("permitNo", permitJson.getString("permitNo"))
                                        hashMap.put(
                                            "permitUpto",
                                            permitJson.getString("permitUpto")
                                        )
                                        permitLiveData.postValue(hashMap)
                                    } else {
                                        permitLiveDataError.postValue("Error")

                                    }
                                } else {
                                    permitLiveDataError.postValue("Error")

                                }

                            } else {
                                permitLiveDataError.postValue("Error")

                            }
                        } catch (e: Exception) {
                            e.printStackTrace()
                            permitLiveDataError.postValue("Error")

                        }
                    } else {
                        permitLiveDataError.postValue("Error")
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    permitLiveDataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                permitLiveDataError.postValue("Error")
            }

        })

    }

}