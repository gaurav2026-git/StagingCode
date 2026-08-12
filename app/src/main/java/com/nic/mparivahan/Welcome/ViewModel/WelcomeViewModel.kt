package com.nic.mparivahan.Welcome.ViewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.GetEnableStateModel
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Welcome.Model.Version
import com.nic.mparivahan.Welcome.Repository.VersionRepoitory
import com.nic.mparivahan.Welcome.Utility.UtlityFields
import com.nic.mparivahan.Welcome.Utility.UtlityFields.Companion.getResponse
import okhttp3.MediaType
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull


class WelcomeViewModel constructor(private val repository: VersionRepoitory) : ViewModel() {

    val versionlist = MutableLiveData<Version>()
    val errorMessage = MutableLiveData<String>()

    val getEnableStateLiveData = MutableLiveData<GetEnableStateModel>()
    val getEnableStateLiveDataError = MutableLiveData<String>()

    val StateMaster = MutableLiveData<StateMaster>()
    val StateMaster_Error = MutableLiveData<String>()

    val AlertUpdates = MutableLiveData<ArrayList<Document>>()
    val AlertUpdates_Error = MutableLiveData<String>()

    fun getMparivahanVersion() {
        var currentTime: String = System.currentTimeMillis().toString()
     //   Log.e("currentTime1 -", currentTime)

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtlityFields.getRequestParam().toString()
        )
        val response = repository.getVersion(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {
                if (response.isSuccessful) {
                  //  Log.e("currentTime2 -", currentTime)
                    val res = response.body()
                    if (res != null) {
                        try {
                            var decryptedString: String =
                                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                                    SecurityNexGen.decryptWithAES(
                                        currentTime,
                                        String(Base64.getDecoder().decode(res.data))
                                    ).toString()
                                }
                                else
                                {
                                    SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res.data, android.util.Base64.DEFAULT))).toString()
                                }
                            versionlist.postValue(getResponse(decryptedString))
                        } catch (e: Exception) {
                            e.printStackTrace()
                            Log.d("DecRes-", e.localizedMessage)
                        }
                    }

                } else {
                    errorMessage.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                errorMessage.postValue(t.message)
            }
        })
    }

    //get mparivahan enable state -->
    fun getEnableState(requestParam: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody =
            RequestBody.create(
            "application/json".toMediaTypeOrNull(), requestParam)
        val response = repository.getServiceEnabledStates(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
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
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    Log.d("en_state-", decryptedString)
                    val gson = Gson()
                    val mGetEnableStateModel: GetEnableStateModel =   gson.fromJson( decryptedString.toString(),
                            GetEnableStateModel::class.java)

                    getEnableStateLiveData.postValue(mGetEnableStateModel)
                } catch (e: Exception) {
                    Log.d("en_state-", e.localizedMessage)
                    getEnableStateLiveDataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                getEnableStateLiveDataError.postValue(t.message)
            }
        })
    }

    fun getStateMaster()
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.getRequestForGetState().toString()
        )
        val res = repository.getStateMasterList(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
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
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }
                    val gson = Gson()
                    val mStateMaster: StateMaster = gson.fromJson(decryptedString, com.nic.mparivahan.Account.Model.StateMaster::class.java)
                    StateMaster.postValue(mStateMaster)

                }
                catch (e:NullPointerException)
                {
                    StateMaster_Error.postValue("Error")
                }
                catch (ERROR: Exception)
                {
                    ERROR.printStackTrace()
                  //  Log.d("state-", ERROR.localizedMessage)
                    StateMaster_Error.postValue("401")
                }

            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                StateMaster_Error.postValue(t?.toString())
            }
        })
    }


    fun getAlertData(context: Context)
    {
        var databaseHelper = DatabaseHelper.getInstance(context)
        if (databaseHelper.checkRCExpireAfterUpdate() != null)
        {
            if (databaseHelper.checkRCExpireAfterUpdate().size > 0)
            {
                try
                {
                    var arrylits_Expire = databaseHelper.checkRCExpireAfterUpdate()
                    AlertUpdates.postValue(arrylits_Expire)
                }
                catch (e:Exception)
                {
                    AlertUpdates_Error.postValue("error")
                }
            }
            else
            {
                AlertUpdates_Error.postValue("error")
            }

        }
        else
         {
             AlertUpdates_Error.postValue("error")

        }
    }


}