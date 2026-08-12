package com.nic.mparivahan.VahanServices.VahanMultiService

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.VahanServices.VahanModel.FinalRequestSubmitResponse
import com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel.MultiServiceBeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanMultiService.BeforePaymentModel.MultiServiceBeforePaymentResponse
import com.nic.mparivahan.VahanServices.VahanMultiService.ErroModel.ErroMultiSelection
import com.nic.mparivahan.VahanServices.VahanMultiService.FeeModel.FeeRequest
import com.nic.mparivahan.VahanServices.VahanMultiService.FeeModel.FeesResponse
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftModel.MultiServiceDraft
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.DraftResponse.DraftResponse
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.MultiSelectRequest
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.MultiSelectionResp
import com.nic.mparivahan.VahanServices.VahanTransferOwnerView.VahanTransferOfOwnership.SellerAndBuyer.SellerModel.SellerResponse
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MultiSelectionViewModel constructor(private val repository: MultiServicRepository) :
    ViewModel() {

    val getMultiSelection = MutableLiveData<MultiSelectionResp>()
    val getMultiSelectionError = MutableLiveData<String>()

    val getDraftRespose = MutableLiveData<DraftResponse>()
    val getDraftResposeError = MutableLiveData<String>()

    val FeeRespose = MutableLiveData<FeesResponse>()
    val FeeResposeError = MutableLiveData<String>()

    val multiBeforePayment = MutableLiveData<MultiServiceBeforePaymentResponse>()
    val multiBeforePaymentError = MutableLiveData<String>()

    val FinalRequestSubmitResponseLivedata = MutableLiveData<FinalRequestSubmitResponse>()
    val FinalRequestSubmitResponseLivedataError = MutableLiveData<String>()


    val SellerResponseLivedata = MutableLiveData<SellerResponse>()
    val SellerResponseLivedataError = MutableLiveData<String>()

    fun multSelectService(multiSelectRequest: MultiSelectRequest) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.convertToJson(multiSelectRequest).toString()
        )
        val res = repository.getMultiSelectionAPI(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    if (response!!.isSuccessful && response.code() == 200) {
                        val res = response?.body()
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val gson = Gson()
                        val mfpResponse: MultiSelectionResp =
                            gson.fromJson(decryptedString, MultiSelectionResp::class.java)
                        getMultiSelection.postValue(mfpResponse!!)
                    } else if (response.code() == 400) {
                        val res = response?.body()
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val gson = Gson()
                        val type = object : TypeToken<ErroMultiSelection>() {}.type
                        var errorResponse: ErroMultiSelection? =
                            gson.fromJson(decryptedString, type)
                        getMultiSelectionError.postValue(errorResponse?.apiMessage?.developerMessage!!)
                    } else {
                        getMultiSelectionError.postValue("error")
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    getMultiSelectionError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getMultiSelectionError.postValue(t?.message)
            }
        })
    }

    //save to draft --
    fun saveToDraft(multiSelectRequest: MultiServiceDraft) {
        var currentTime: String = System.currentTimeMillis().toString()
        val gson = Gson()
        val requestParam: String = gson.toJson(multiSelectRequest)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            requestParam
        )
        val res = repository.saveToDraft(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    if (response!!.isSuccessful && response.code() == 200) {
                        val res = response?.body()
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        var jsonObject = JSONObject(decryptedString)
                        if (jsonObject.has("apiMessage")) {
                            var jobj = jsonObject.getJSONObject("apiMessage")
                            if (jobj.getInt("statusCode") == 400) {
                                getDraftResposeError.postValue(jobj.getString("developerMessage"))
                            } else {
                                val gson = Gson()
                                val mfpResponse: DraftResponse =
                                    gson.fromJson(decryptedString, DraftResponse::class.java)
                                getDraftRespose.postValue(mfpResponse!!)
                            }

                        } else {
                            getDraftResposeError.postValue("error")
                        }
                    }

                } catch (e: Exception) {
                    e.printStackTrace()
                    getDraftResposeError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getDraftResposeError.postValue(t?.message)
            }
        })
    }

    //get fees details -->
    fun getMultiServiceFees(feeRequest: FeeRequest) {
        var currentTime: String = System.currentTimeMillis().toString()
        val gson = Gson()
        val requestParam: String = gson.toJson(feeRequest)
        Log.d("Multi Service Fee", requestParam)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            requestParam
        )
        val res = repository.multiServiceFees(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    if (response!!.isSuccessful && response.code() == 200) {
                        val res = response?.body()
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val gson = Gson()
                        val mfpResponse: FeesResponse =
                            gson.fromJson(decryptedString, FeesResponse::class.java)
                        FeeRespose.postValue(mfpResponse)
                    } else if (response.code() == 400) {
                        /*  val res = response.errorBody().toString()
                          val gson = Gson()
                          val type = object : TypeToken<ErroMultiSelection>() {}.type
                          var errorResponse: ErroMultiSelection? = gson.fromJson(response.errorBody()!!.charStream(), type)
                          FeeResposeError.postValue(errorResponse?.apiMessage?.developerMessage!!)*/
                        FeeResposeError.postValue("error")
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    FeeResposeError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                FeeResposeError.postValue(t?.message)
            }
        })
    }

    //get Before Payment Paymenturl -->
    fun getBeforePaymentUrl(param: MultiServiceBeforePaymentRequest) {

        val currentTime: String = System.currentTimeMillis().toString()
        val gson = Gson()
        val requestParam: String = gson.toJson(param)
        Log.d("Before Payment Multi", requestParam)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            requestParam
        )
        val res = repository.getBeforPaymentUrl(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    Log.d("MultiService Payment", decryptedString)
                    val gson = Gson()
                    val jsonObject = JSONObject(decryptedString)
                    val jObjApi = jsonObject.getJSONObject("apiMessage")
                    if (jObjApi.getInt("statusCode") == 200) {
                        val mfpResponse: MultiServiceBeforePaymentResponse =
                            gson.fromJson(
                                decryptedString,
                                MultiServiceBeforePaymentResponse::class.java
                            )
                        multiBeforePayment.postValue(mfpResponse)
                    } else {
                        if (jObjApi.has("developerMessage")) {
                            multiBeforePaymentError.postValue(jObjApi.getString("developerMessage"))

                        } else if (jObjApi.has("errorDesc")) {
                            multiBeforePaymentError.postValue(jObjApi.getString("errorDesc"))

                        } else {
                            multiBeforePaymentError.postValue("Error")
                        }
                    }
                } catch (e: Exception) {
                    multiBeforePaymentError.postValue("Error")
                    Log.e("BeforePayment_ERROR", e.stackTrace.toString())
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                multiBeforePaymentError.postValue(t?.toString())
            }
        })
    }

    //final Submit -->
    fun submitFinalRequest(finalSubmit: MultiServiceBeforePaymentRequest) {
        var currentTime: String = System.currentTimeMillis().toString()
        var gson = Gson()
        var requestParam = gson.toJson(finalSubmit)
        val requestBody: RequestBody =
            RequestBody.create("application/json".toMediaTypeOrNull(), requestParam.toString())
        val res = repository.submitFinalRequest(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val mfpResponse: FinalRequestSubmitResponse =
                        gson.fromJson(decryptedString, FinalRequestSubmitResponse::class.java)
                    FinalRequestSubmitResponseLivedata.postValue(mfpResponse!!)
                } catch (ERROR: Exception) {
                    FinalRequestSubmitResponseLivedataError.postValue("error")
                    //   Log.d("FinalRequest-ERROR", ERROR.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                FinalRequestSubmitResponseLivedataError.postValue(t?.toString())
            }
        })
    }

    // seller draft-->
    fun sellerDraft(requestParam: String, isAadhaar: Boolean) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody =
            RequestBody.create("application/json".toMediaTypeOrNull(), requestParam.toString())
        var res: Call<SecurityModle>? = null
        if (isAadhaar) {
            res = repository.applySellerAadhaar(requestBody, currentTime)
        } else {
            res = repository.applySellerAadhaar(requestBody, currentTime)
        }
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    if (response?.code() == 200) {
                        val res = response?.body()
                        var decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                        val gson = Gson()
                        val mfpResponse: SellerResponse =
                            gson.fromJson(decryptedString, SellerResponse::class.java)
                        SellerResponseLivedata.postValue(mfpResponse!!)
                    } else if (response?.code() == 400 || response?.code() == 409) {
                        val res = response.errorBody().toString()
                        // Log.e("FinalRequest-ERROR", res)
                        val gson = Gson()
                        val type = object : TypeToken<ErroMultiSelection>() {}.type
                        var errorResponse: ErroMultiSelection? =
                            gson.fromJson(response.errorBody()!!.charStream(), type)
                        SellerResponseLivedataError.postValue(errorResponse?.apiMessage?.developerMessage!!)
                    } else {
                        SellerResponseLivedataError.postValue("error")
                    }
                } catch (ERROR: Exception) {
                    SellerResponseLivedataError.postValue("error")
                    Log.e("FinalRequest-ERROR", ERROR.printStackTrace().toString())
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                SellerResponseLivedataError.postValue(t?.toString())
            }
        })
    }


}