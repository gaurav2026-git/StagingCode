package com.nic.mparivahan.Citizen.ViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Citizen.Interfaces.ItmsDistictMaster
import com.nic.mparivahan.Citizen.Models.*
import com.nic.mparivahan.Citizen.Repository.ItmsStateMasterRep
import com.nic.mparivahan.Citizen.Repository.OffenceSubmitRepository
import com.nic.mparivahan.Citizen.Utility.OffenceUtilFields
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Tax.Model.Errormodel
import com.nic.mparivahan.VahanServices.VahanModel.PrintReceiptValidateModel
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import okhttp3.ResponseBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import kotlin.collections.ArrayList

class ItmsMasterViewModel constructor(private val repository: ItmsStateMasterRep) : ViewModel() {

    var ItmsDistictMasterRes = MutableLiveData<ItmsStateModle>()
    val ItmsDistictMasterResError = MutableLiveData<String>()

    fun getItmsDisMaster(state: String)
    {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            OffenceUtilFields.getItmsRequest(state).toString())
        val request = repository.itmsDisMaster(requestBody)
        request.enqueue(object : Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                if (response.isSuccessful && response.code() == 200)
                {
                   // val res = response.body()!!.string()
                    try
                    {
                        val gson = Gson()
                        val type = object : TypeToken<ItmsStateModle>() {}.type
                        var disJson: ItmsStateModle? = gson.fromJson(response.body()!!.charStream(), type)
                        Log.e("ErrorState--> ",disJson.toString())

                        if(disJson?.data?.size!!>0)
                        {
                            ItmsDistictMasterRes.postValue(disJson!!)
                        }
                        else
                        {
                            ItmsDistictMasterResError.postValue("Error")
                        }
                    }
                    catch (e:Exception)
                    {
                    e.printStackTrace()
                    }
                }
                else
                {
                    ItmsDistictMasterResError.postValue("Error")
                }


            }
            override fun onFailure(call: Call<ResponseBody>, t: Throwable)
            {
                ItmsDistictMasterResError.postValue("Error")
            }
        })
    }






}


