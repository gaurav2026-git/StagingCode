package com.nic.mparivahan.Tax.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.GsonBuilder
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanServices.VahanModel.OwnerDetailPuccPermit
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class TaxVahanProModle constructor(private val repository: VahanProRespository) : ViewModel() {


    var rclist1 = MutableLiveData<OwnerDetailPuccPermit>()
    var rcListError1 = MutableLiveData<String>()
//    fun getRcDetails(rc: String, state_code: String, pcode: String) {
//
//        var currentTime: String = System.currentTimeMillis().toString()
//
//        val requestBody: RequestBody = RequestBody.create(
//            MediaType.parse("application/json"),
//            VUtility.getRcRes(rc,state_code)
//                .toString()
//        )
//        val response = repository.gettaxRcValues(requestBody, currentTime)
//        response.enqueue(object : Callback<SecurityModle> {
//            override fun onResponse(
//                call: Call<SecurityModle>?,
//                response: Response<SecurityModle>?
//            ) {
//
//                //OwnerDetailPuccPermit
//                try
//                {
//                    val res = response?.body()
//                    var decryptedString: String =
//                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
//                            SecurityNexGen.decryptWithAES(
//                                currentTime,
//                                String(Base64.getDecoder().decode(res?.data))
//                            ).toString()
//                        } else {
//                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
//                        }
//
//                    val gson = GsonBuilder().create()
//                    val res1: OwnerDetailPuccPermit = gson.fromJson(decryptedString, OwnerDetailPuccPermit::class.java)
//
//                    rclist1.postValue(res1)
//
//                }
//                catch (e: Exception)
//                {
//                    e.printStackTrace()
//                    rcListError1.postValue("error")
//
//                }
//            }
//
//            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
//                rcListError1.postValue(t?.message)
//
//            }
//        })
//    }
}