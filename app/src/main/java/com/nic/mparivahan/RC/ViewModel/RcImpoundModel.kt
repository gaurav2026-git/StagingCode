package com.nic.mparivahan.RC.ViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Echallan.Model.VirtualChallanDetailsModel
import com.nic.mparivahan.RC.Model.ImpoundDlSuccessModel
import com.nic.mparivahan.RC.Model.ImpoundRcSuccessModel
import com.nic.mparivahan.RC.Repository.RcImpoundRepository
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class RcImpoundModel constructor(private val repository: RcImpoundRepository) : ViewModel() {

    var rcImpoundSuccess = MutableLiveData<ImpoundRcSuccessModel>()
    var rcImpoundError = MutableLiveData<String>()

    var dlImpoundSuccess = MutableLiveData<ImpoundDlSuccessModel>()
    var dlImpoundError = MutableLiveData<String>()

    fun getRcImpound(jsonObject: JSONObject) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString()
        )
        val request = repository.getRcImpound(requestBody, currentTime)

        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response.body()
                    val decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res?.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                  //  Log.d("Impound Rc", decryptedString)
                    val gson = Gson()
                    val impoundRc: ImpoundRcSuccessModel =
                        gson.fromJson(
                            decryptedString.toString(),
                            ImpoundRcSuccessModel::class.java
                        )

                    rcImpoundSuccess.postValue(impoundRc)
                }catch (e: Exception){
                    e.printStackTrace()
                    rcImpoundError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                rcImpoundError.postValue("Error")
            }

        })

    }

    fun getImpoundDl(jsonObject: JSONObject) {

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString()
        )
        val request = repository.getDlImpound(requestBody, currentTime)

        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response.body()
                    val decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res?.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                   // Log.d("Impound Dl", decryptedString)
                    val gson = Gson()
                    val impoundDl: ImpoundDlSuccessModel =
                        gson.fromJson(
                            decryptedString.toString(),
                            ImpoundDlSuccessModel::class.java
                        )

                    dlImpoundSuccess.postValue(impoundDl)
                }catch (e: Exception){
                    e.printStackTrace()
                    dlImpoundError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                dlImpoundError.postValue("Error")
            }

        })

    }

}