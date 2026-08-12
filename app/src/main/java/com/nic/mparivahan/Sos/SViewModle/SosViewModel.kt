package com.nic.mparivahan.Sos.SViewModle

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Sos.SModle.ContactSaveSucess
import com.nic.mparivahan.Sos.SModle.ContactUpdate
import com.nic.mparivahan.Sos.SModle.DeletResult
import com.nic.mparivahan.Sos.SModle.GetRelationMaster
import com.nic.mparivahan.Sos.SRepository.SosRepository
import com.nic.mparivahan.Sos.SosUtilis
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class SosViewModel constructor(private val repository: SosRepository) : ViewModel() {

    var getrelationMasterList = MutableLiveData<GetRelationMaster>()
    var getrelationMasterListError = MutableLiveData<String>()

    var getContList = MutableLiveData<String>()
    var getContListError = MutableLiveData<String>()


    var contactsaveResult = MutableLiveData<ContactSaveSucess>()
    var contactsaveError = MutableLiveData<String>()

    var updateSosContact = MutableLiveData<ContactUpdate>()
    var updateSosContactError = MutableLiveData<String>()

    var deletresult = MutableLiveData<DeletResult>()
    var deletresultError = MutableLiveData<String>()


    fun getRelationMaster() {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            SosUtilis.getParamForRelation().toString()
        )

        val res = repository.getRelationMaster(requestBody, currentTime)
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

                    ///Log.d("offences-", decryptedString)

                    val gson = Gson()
                    val mGetRelationMaster: GetRelationMaster =
                        gson.fromJson(decryptedString, GetRelationMaster::class.java)

                    getrelationMasterList.postValue(mGetRelationMaster)
                } catch (ERROR: Exception) {
                    getrelationMasterListError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getrelationMasterListError.postValue(t?.toString())
            }
        })
    }

    fun getContactListService(citizenId: Long) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            SosUtilis.getReqParContatlist(citizenId).toString()
        )
        val res = repository.getContactList(requestBody, currentTime)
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
                        }
                        else
                        {
                            SecurityNexGen.decryptWithAES(currentTime, String(android.util.Base64.decode(res?.data, android.util.Base64.DEFAULT))).toString()
                        }

                  //  Log.d("getContact", decryptedString.toString())
/*
                    val gson = Gson()
                    val mGetRelationMaster: String =
                        gson.fromJson(decryptedString, String::class.java)

                    val res = response?.body()?.string()
*/
                    getContList.postValue(decryptedString)

                } catch (ERROR: Exception) {
                    getContListError.postValue("error")
                    Log.d("getContact", ERROR.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getContListError.postValue(t?.toString())
            }
        })
    }

    fun saveContactDetails(citizenId: Long, name: String, number: String, relation_id: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            SosUtilis.getReqParForSaveContact(citizenId, number, name, relation_id).toString()
        )
        val res = repository.saveEmgContact(requestBody, currentTime)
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

                  //  Log.d("saveContact", decryptedString.toString())

                    val gson = Gson()
                    val mContactSaveSucess: ContactSaveSucess =
                        gson.fromJson(decryptedString, ContactSaveSucess::class.java)

                    contactsaveResult.postValue(mContactSaveSucess)

                } catch (ERROR: Exception) {
                    contactsaveError.postValue("error")
                    Log.d("saveContact-", ERROR.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                contactsaveError.postValue(t?.toString())
            }
        })
    }


    fun updateSosContact(
        record_id: Long,
        citizenId: Long,
        mobile: String,
        name: String,
        sosrelation: String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            SosUtilis.gerRequestUpdate(record_id, citizenId, mobile, name, sosrelation).toString()
        )
        val res = repository.updatesos(requestBody, currentTime)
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

                  //  Log.d("updateContact", decryptedString.toString())

                    val gson = Gson()
                    val mContactUpdate: ContactUpdate =
                        gson.fromJson(decryptedString, ContactUpdate::class.java)

                    updateSosContact.postValue(mContactUpdate)

                } catch (ERROR: Exception) {
                    updateSosContactError.postValue("error")
                    Log.d("updateContact-", ERROR.localizedMessage)

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                updateSosContactError.postValue(t?.toString())
            }
        })
    }


// delet contact for list -->

    fun deletTheResult(soscRecordId: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            SosUtilis.getRequestParDeletContact(soscRecordId).toString()
        )
        val res = repository.deletContact(requestBody, currentTime)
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

                   // Log.d("dltResult", decryptedString.toString())

                    val gson = Gson()
                    val mDeletResult: DeletResult =
                        gson.fromJson(decryptedString, DeletResult::class.java)

                    deletresult.postValue(mDeletResult)

                } catch (ERROR: Exception) {
                    Log.d("dltResult", ERROR.toString())
                    deletresultError.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                deletresultError.postValue(t?.toString())
            }
        })
    }


}

