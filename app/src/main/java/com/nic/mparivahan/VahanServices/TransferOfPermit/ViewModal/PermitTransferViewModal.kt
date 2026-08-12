package com.nic.mparivahan.VahanServices.TransferOfPermit.ViewModal

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.SpecialPermit.SaveDraftSpPermitResponse
import com.nic.mparivahan.VahanServices.TransferOfPermit.Repository.PermitTransferRepo
import com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal.PermitDetailModal
import com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal.SaveDraftPermitResponse
import com.nic.mparivahan.VahanServices.TransferOfPermit.TransferPermitModal.SurrenderPurposeModal
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PermitTransferViewModal constructor(private val repository: PermitTransferRepo) : ViewModel() {

    val surrenderPurposeSuccessModal = MutableLiveData<SurrenderPurposeModal>()
    val permitDetailsSuccessModal = MutableLiveData<PermitDetailModal>()
    val saveDraftPermitSuccessModal = MutableLiveData<SaveDraftPermitResponse>()
    val error = MutableLiveData<String>()


    fun getSurrenderPurposeList(stateCd:String)
    {
        val currentTime: String = System.currentTimeMillis().toString()
        val json = JSONObject()
        json.put("stateCd", stateCd)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            json.toString()
        )
        val res = repository.surrenderPurList(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            @RequiresApi(Build.VERSION_CODES.O)
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {
                try {

                    if (response?.code()==200)
                    {
                        val res = response?.body()
                        val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val gson = Gson()
                        val tempDetailsModel: SurrenderPurposeModal =
                            gson.fromJson(decryptedString, SurrenderPurposeModal::class.java)
                        surrenderPurposeSuccessModal.postValue(tempDetailsModel)
                    }
                    else
                    {
                        error.postValue("Error")
                    }
                }
                catch (e:Exception)
                {
                    error.postValue("Error")
                    Log.e("Error2", "Error ${e.printStackTrace()}")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                error.postValue(t?.toString())
                Log.e("Error3", "Error ${t.toString()}")
            }
        })
    }

    fun getPermitDetails(regNo:String)
    {
        val currentTime: String = System.currentTimeMillis().toString()
        val json = JSONObject()
        json.put("regNo", regNo)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            json.toString()
        )
        val res = repository.permitDetails(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            @RequiresApi(Build.VERSION_CODES.O)
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {
                try {

                    if (response?.code()==200)
                    {
                        val res = response?.body()
                        val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val gson = Gson()
                        val permitDetailModal: PermitDetailModal =
                            gson.fromJson(decryptedString, PermitDetailModal::class.java)
                        permitDetailsSuccessModal.postValue(permitDetailModal)
                        Log.e("Permit D", decryptedString)
                    }
                    else
                    {
                        error.postValue("Error")
                    }
                }
                catch (e:Exception)
                {
                    error.postValue("Error")
                    Log.e("Error2", "Error ${e.printStackTrace()}")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                error.postValue(t?.toString())
                Log.e("Error3", "Error ${t.toString()}")
            }
        })
    }

    fun saveApplicationInDraft(jsonObj:JSONObject)
    {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            jsonObj.toString()
        )
        Log.e("SaveDraftPermitReq", jsonObj.toString())
        val res = repository.permitDraft(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            @RequiresApi(Build.VERSION_CODES.O)
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?) {
                try {

                    if (response?.code()==200)
                    {
                        val res = response?.body()
                        val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        Log.e("Save Draft Permit", decryptedString)
                        val gson = Gson()
                        val savePermitDraft: SaveDraftPermitResponse =
                            gson.fromJson(decryptedString, SaveDraftPermitResponse::class.java)
                        saveDraftPermitSuccessModal.postValue(savePermitDraft)
                    }
                    else
                    {
                        error.postValue("Error")
                    }
                }
                catch (e:Exception)
                {
                    error.postValue("Error")
                    Log.e("Error2", "Error ${e.printStackTrace()}")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                error.postValue(t?.toString())
                Log.e("Error3", "Error ${t.toString()}")
            }
        })
    }
}