package com.nic.mparivahan.VahanServices.DownloadReceiptPackage

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.GsonBuilder
import com.nic.mparivahan.VahanServices.VahanModel.*
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import kotlin.Exception

class ReceiptViewModle constructor(private val repository: ReceiptRespository) : ViewModel()
{

    val vahanPrinReceipt = MutableLiveData<String>()
    val vahanPrinReceiptError = MutableLiveData<String>()


//vahan receipt -- >
    fun validateReceipt(appNo:String,rc_no:String,chassi_no:String)
    {
        val res = repository.validateDownloadReceipt(appNo,rc_no,chassi_no)
         res.enqueue(object : Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>?, response: Response<ResponseBody>?) {
                try {

                    if (response!!.code() == 400)
                    {
                        val gson = GsonBuilder().create()
                        try
                        {
                            val mError = gson.fromJson(response.errorBody()!!.string(), PrintReceiptValidateModel::class.java)
                            vahanPrinReceipt.postValue(mError.errorDesc.toString())
                        }
                        catch (e:Exception)
                        {
                            Log.e("Error2", "Error")
                            vahanPrinReceiptError.postValue("Error")
                        }
                    }
                    else
                    {
                        Log.e("Error2", "Error")
                        vahanPrinReceiptError.postValue("Error")
                    }

                }
                catch (e:Exception)
                {
                    vahanPrinReceiptError.postValue("Error")
                    Log.e("Error2", "Error")
                }
            }

            override fun onFailure(call: Call<ResponseBody>?, t: Throwable?)
            {
                vahanPrinReceiptError.postValue(t?.toString())
                Log.e("Error3", "Error")

            }
        })
    }


}
