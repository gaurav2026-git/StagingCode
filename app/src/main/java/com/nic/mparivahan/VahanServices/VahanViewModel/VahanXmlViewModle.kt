package com.nic.mparivahan.VahanServices.VahanViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.nic.mparivahan.VahanServices.VahanModel.DmsUrlModle
import com.nic.mparivahan.VahanServices.VahanRespository.VahanXmlRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class VahanXmlViewModle constructor(private val repository: VahanXmlRepository)  : ViewModel()
    {
        val getdmsUrl = MutableLiveData<DmsUrlModle>()
        val errorMessage = MutableLiveData<String>()

        fun dms_url(state_code: String,appl_no: String,rc_no: String,purpose_code:String)
        {
            val response = repository.getDmsUrl(state_code,appl_no,rc_no,purpose_code)
            response.enqueue(object : Callback<DmsUrlModle>{
                override fun onResponse(call: Call<DmsUrlModle>?, response: Response<DmsUrlModle>?)
                {
                    getdmsUrl.postValue(response?.body()!!)
                }

                override fun onFailure(call: Call<DmsUrlModle>?, t: Throwable?) {
                    errorMessage.postValue(t?.message)
                }
            })
        }








    }
