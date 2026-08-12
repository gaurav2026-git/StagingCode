package com.nic.mparivahan.VahanServices.CompoundingFee.ComModle

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.CompoundingFee.CompoundModel.CompResponse
import com.nic.mparivahan.VahanServices.DuplicateFitness.DupFitnessModle.DuplicateFitessDraft
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DuplicateList
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DuplicatePermitRe
import com.nic.mparivahan.VahanServices.DuplicateFitness.DuplicatePermitModel.DuplicatePermitResponse
import com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessReprositry.VahanDupFitnessRespository
import com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel.RCReleaseModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.RCReleaseModel.RCReleaseResponse
import com.nic.mparivahan.VahanServices.DuplicateFitness.RCSurrenderModle.RcSurrenderResModel
import com.nic.mparivahan.VahanServices.DuplicateFitness.RcCancalltionModle.CancellationModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.RcCancalltionModle.RCCancellationResponse
import com.nic.mparivahan.VahanServices.DuplicateFitness.RcCancalltionModle.RCSurrenderModle
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.CalculateValidity.CalValidity
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.FeeModel.PermitFee
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.Submit.TempSubmitResponse
import com.nic.mparivahan.VahanServices.DuplicateFitness.TempPermitModel.TempDetailsModel
import com.nic.mparivahan.VahanServices.Nominee.NModel.NomineeDraftResponse
import com.nic.mparivahan.VahanServices.Nominee.NModel.NomineeRelationModle
import com.nic.mparivahan.VahanServices.Nominee.NModel.NomineeRequest
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ComViewModle constructor(private val repository: ComRespository) : ViewModel() {

    val comLiveData = MutableLiveData<CompResponse>()
    val comLiveDataError = MutableLiveData<String>()

    val nominRelatinLiveData = MutableLiveData<NomineeRelationModle>()
    val nominRelatinLiveDataError = MutableLiveData<String>()

    val getResultLiveData = MutableLiveData<NomineeDraftResponse>()
    val getResultLiveDataError = MutableLiveData<String>()

    fun compoundfeeothers(requestParam:String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), requestParam)
        val res = repository.compoundfeeothers(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle>{
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
            {
                try
                {
                    val res = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    Log.e("decryptedString--> ",decryptedString)
                    val gson = Gson()
                    val tempSubmitRes: CompResponse =
                        gson.fromJson(decryptedString, CompResponse::class.java)
                    comLiveData.postValue(tempSubmitRes)
                }
                catch (e: java.lang.Exception)
                {
                    comLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }
            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                 comLiveDataError.postValue(t?.message)
            }
        })
    }

    //permit Fees  --
    fun compoundfeedl(requestParam:String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), requestParam)
        val res = repository.compoundfeedl(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle>
        {
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
            {
                try
                {
                    val res = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val CompResponse: CompResponse = gson.fromJson(decryptedString, CompResponse::class.java)
                    comLiveData.postValue(CompResponse)
                }
                catch (e: java.lang.Exception)
                {

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                comLiveDataError.postValue(t?.message)
            }
        })
    }

    // Relation Ship for Nominee -
    fun relationSheepNominee()
    {
        var currentTime: String = System.currentTimeMillis().toString()
        var jsonObject = JSONObject()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), jsonObject.toString())
        val res = repository.nomineerelation(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle>{
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
            {
                try
                {
                    val res = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    var  nomineeRelation: NomineeRelationModle = gson.fromJson(decryptedString, NomineeRelationModle::class.java)
                      nominRelatinLiveData.postValue(nomineeRelation)
                }
                catch (e: java.lang.Exception)
                {
                      nominRelatinLiveDataError.postValue("Error")
                     e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                nominRelatinLiveDataError.postValue(t?.message)
            }
        })
    }

    // save Nominee in draft - --
    fun addnomineedraftCall(requestParam: String)
    {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), requestParam)
        val res = repository.addnomineedraft(requestBody,currentTime)
        res.enqueue(object : Callback<SecurityModle>{
            override fun onResponse(call: Call<SecurityModle>?, response: Response<SecurityModle>?)
            {
                try
                {
                    val res = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val  nonResponse: NomineeDraftResponse =
                        gson.fromJson(decryptedString, NomineeDraftResponse::class.java)
                    getResultLiveData.postValue(nonResponse)
                }
                catch (e: java.lang.Exception)
                {
                    getResultLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?)
            {
                getResultLiveDataError.postValue(t?.message)
            }
        })
    }


}
