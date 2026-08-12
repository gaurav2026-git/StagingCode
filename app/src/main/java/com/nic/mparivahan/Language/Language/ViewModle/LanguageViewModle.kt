package com.nic.mparivahan.Welcome.ViewModle

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.FetchVahanLog.FetchVahanLog.FetchVahanUtils
import com.nic.mparivahan.Language.Modle.GetLanguageStrings
import com.nic.mparivahan.Language.Modle.LanguageModle
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Welcome.Repository.LanguageRepository
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class LanguageViewModle constructor(private val repository: LanguageRepository) : ViewModel() {

    val language_list = MutableLiveData<LanguageModle>()
    val errorMessage = MutableLiveData<String>()

    val mGetLanguageStrings = MutableLiveData<GetLanguageStrings>()
    val mError = MutableLiveData<String>()

    fun getLanuguageList() {

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchVahanUtils.getLangListRequest().toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getLanguageDetails(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {
                    val res = response?.body()
                    var decryptedString: String =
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
                    val maxLogSize = 1000
                    for (i in 0..decryptedString.length / maxLogSize) {
                        val start = i * maxLogSize
                        var end = (i + 1) * maxLogSize
                        end = if (end > decryptedString.length) decryptedString.length else end
                        Log.v("lang_val", decryptedString.substring(start, end))
                    }
                    //     Log.d("fetchVhnLogResp", decryptedString)
                    val gson = Gson()
                    val mmLanguageModle: LanguageModle =
                        gson.fromJson(decryptedString, LanguageModle::class.java)

                    language_list.postValue(mmLanguageModle)
                } catch (error: Exception) {
                    errorMessage.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

    fun getLanuguageValues(langCode : String) {

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            FetchVahanUtils.getLangListValUtils(langCode).toString()
        )

        val currentTime = System.currentTimeMillis().toString()
        val response = repository.getLanguageValRepo(requestBody, currentTime)

        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {
                    val res = response?.body()
                    var decryptedString: String =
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
                    val gson = Gson()
                    val mmmGetLanguageStrings: GetLanguageStrings =
                        gson.fromJson(decryptedString, GetLanguageStrings::class.java)

                    mGetLanguageStrings.postValue(mmmGetLanguageStrings)
                } catch (error: Exception) {
                    mError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }

/*    fun getLanuguageList() {
        val res = repository.getLanguageDetails(JSONObject())
        res.enqueue(object : Callback<LanguageModle> {
            override fun onResponse(
                call: Call<LanguageModle>?,
                response: Response<LanguageModle>?
            ) {
                try {
                    language_list.postValue(response?.body()!!)

                } catch (error: Exception) {

                    errorMessage.postValue("error")

                }

            }

            override fun onFailure(call: Call<LanguageModle>?, t: Throwable?) {
                errorMessage.postValue(t?.message)
            }
        })
    }*/
}