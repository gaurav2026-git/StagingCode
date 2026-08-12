package com.nic.mparivahan.Welcome.ViewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Welcome.Model.NapixTokenModel
import com.nic.mparivahan.Welcome.Repository.NapixRepoitory
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class NapixViewModel constructor(private val repository: NapixRepoitory)  : ViewModel()
{

    val getTokenLiveData = MutableLiveData<NapixTokenModel>()
    val TokenerrorMessage = MutableLiveData<String>()


    fun getNapixToken()
    {
        val response = repository.getToken("client_credentials","napix")
        response.enqueue(object : Callback<NapixTokenModel>
        {
            override fun onResponse(call: Call<NapixTokenModel>, response: Response<NapixTokenModel>)
            {
                try
                {
                   // Log.e("NapixToken -->",response?.body()!!.toString())
                    getTokenLiveData.postValue(response?.body()!!)
                }
                catch (e:Exception)
                {
                    TokenerrorMessage.postValue("ERROR")

                }


            }

            override fun onFailure(call: Call<NapixTokenModel>, t: Throwable)
            {
                TokenerrorMessage.postValue(t.message)
            }
        })
    }

//get napix token for ch-->
    fun getNapixTokenCh(context:Context)
    {
        val response = repository.getChallNapix("client_credentials","napix")
        response.enqueue(object : Callback<NapixTokenModel>
        {
            override fun onResponse(call: Call<NapixTokenModel>, response: Response<NapixTokenModel>)
            {
                try
                {


                    var sessionManager = UserSessionManager(context)
                    sessionManager.saveChallanToken(response?.body()!!.access_token)

                    getTokenLiveData.postValue(response?.body()!!)
                }
                catch (e:Exception)
                {
                    TokenerrorMessage.postValue("ERROR")

                }


            }

            override fun onFailure(call: Call<NapixTokenModel>, t: Throwable)
            {
                TokenerrorMessage.postValue(t.message)
            }
        })
    }


    fun getNapixSarathi() {

        val response = repository.getSarNapix("client_credentials", "napix")
        response.enqueue(object : Callback<NapixTokenModel> {
            override fun onResponse(
                call: Call<NapixTokenModel>,
                response: Response<NapixTokenModel>
            ) {
                try {
                    getTokenLiveData.postValue(response?.body()!!)
                } catch (e: Exception) {
                    TokenerrorMessage.postValue("ERROR")

                }
            }

            override fun onFailure(call: Call<NapixTokenModel>, t: Throwable) {
                TokenerrorMessage.postValue(t.message)
            }
        })
    }





}