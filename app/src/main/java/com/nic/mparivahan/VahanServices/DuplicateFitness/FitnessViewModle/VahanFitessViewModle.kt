package com.nic.mparivahan.VahanServices.DuplicateFitness.FitnessViewModle

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant.Companion.SessionTimeOut
import com.nic.mparivahan.Conts.Contstant.Companion.SessionTimeOutMessage
import com.nic.mparivahan.Conts.Contstant.Companion.VAHAN_SERVICE
import com.nic.mparivahan.JavaSecure.DecryptedUtils.Companion.getDecResult
import com.nic.mparivahan.Security.SecModle.SecurityModle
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
import com.nic.mparivahan.VahanServices.SpecialPermit.SaveDraftSpPermitResponse
import com.nic.mparivahan.VahanServices.SpecialPermit.SpecialPermitDetail
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class VahanFitessViewModle constructor(private val repository: VahanDupFitnessRespository) :
    ViewModel() {

    val dupFitnessLiveData = MutableLiveData<DuplicateFitessDraft>()
    val dupFitnessLiveDataError = MutableLiveData<String>()

    val rcCancellationLiveData = MutableLiveData<RCCancellationResponse>()
    val rcCancellationLiveError = MutableLiveData<String>()

    val rcSurrenderLiveData = MutableLiveData<RcSurrenderResModel>()
    val rcSurrenderLiveDataError = MutableLiveData<String>()

    val dupPermitLiveData = MutableLiveData<DuplicatePermitResponse>()
    val dupPermitLiveDataError = MutableLiveData<String>()

    val duplicateListLiveData = MutableLiveData<DuplicateList>()
    val duplicateListLiveDataError = MutableLiveData<String>()

    val rcReleaseLiveData = MutableLiveData<RCReleaseResponse>()
    val rcReleaseLiveError = MutableLiveData<String>()

    val tempDetailsLiveData = MutableLiveData<TempDetailsModel>()
    val tempDetailsLiveDataError = MutableLiveData<String>()

    val calValidityLiveData = MutableLiveData<CalValidity>()
    val calValidityLiveDataError = MutableLiveData<String>()

    val goodsTypeLiveData = MutableLiveData<CalValidity>()
    val goodsTypeLiveDataError = MutableLiveData<String>()

    val tempLiveData = MutableLiveData<TempSubmitResponse>()
    val tempLiveDataError = MutableLiveData<String>()

    val permitLiveData = MutableLiveData<PermitFee>()
    val permitLiveDataError = MutableLiveData<String>()

    val specialPermitDetailsLiveData = MutableLiveData<SpecialPermitDetail>()
    val specialPermitDetailsDataError = MutableLiveData<String>()

    val saveDraftAppSpPermitSuccessData = MutableLiveData<SaveDraftSpPermitResponse>()
    val saveDraftAppSpPermitErrorData = MutableLiveData<String>()


    fun sendReqForDupFitness(context: Context, dfcObject: DuplicateFitessDraft) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.getParamDFC(dfcObject)
        )
        val res = repository.sendReqForDFC(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "saveduplicatefitnessdraft",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    var decryptedString = getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val duplicateFitessDraft: DuplicateFitessDraft =
                        gson.fromJson(decryptedString, DuplicateFitessDraft::class.java)
                    dupFitnessLiveData.postValue(duplicateFitessDraft)
                } catch (e: java.lang.Exception) {
                    dupFitnessLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {

                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "saveduplicatefitnessdraft",
                    SessionTimeOut, SessionTimeOutMessage
                )
                dupFitnessLiveDataError.postValue(t?.message)
            }
        })
    }

    // request for ---RC Surrender -- >
    fun sendReqForRcSurrender(context: Context, rcSurrenderObject: RCSurrenderModle) {
        var gson = Gson()
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), gson.toJson(rcSurrenderObject).toString()
        )
        val res = repository.sendReqForRCS(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "rcsurrenderdraft",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString = getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val rcSurrenderObject: RcSurrenderResModel =
                        gson.fromJson(decryptedString, RcSurrenderResModel::class.java)
                    rcSurrenderLiveData.postValue(rcSurrenderObject)
                } catch (e: java.lang.Exception) {
                    rcSurrenderLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "rcsurrenderdraft",
                    SessionTimeOut, SessionTimeOutMessage
                )
                rcSurrenderLiveDataError.postValue(t?.message)
            }
        })
    }

    //RC CANCELLATION-->
    fun sendReqForRCCancellation(context: Context, canObject: CancellationModle) {
        var currentTime: String = System.currentTimeMillis().toString()
        var gson = Gson()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), gson.toJson(canObject).toString()
        )
        val res = repository.sendReqForRCC(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "rccanceldraft",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    var decryptedString = getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val rcCancellationResponse: RCCancellationResponse =
                        gson.fromJson(decryptedString, RCCancellationResponse::class.java)
                    rcCancellationLiveData.postValue(rcCancellationResponse)
                } catch (e: java.lang.Exception) {
                    rcCancellationLiveError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "rccanceldraft",
                    SessionTimeOut, SessionTimeOutMessage
                )

                rcCancellationLiveError.postValue(t?.message)
            }
        })
    }

    // RC -->
    fun sendReqForDupPermit(context: Context, dfcObject: DuplicatePermitRe) {
        var currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.getParamDP(dfcObject)
        )
        val res = repository.sendReqForDP(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "duppermitdraft",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    var decryptedString = getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val duplicatePermitResponse: DuplicatePermitResponse =
                        gson.fromJson(decryptedString, DuplicatePermitResponse::class.java)
                    dupPermitLiveData.postValue(duplicatePermitResponse)
                } catch (e: java.lang.Exception) {
                    dupPermitLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "duppermitdraft",
                    SessionTimeOut, SessionTimeOutMessage
                )
                dupPermitLiveDataError.postValue(t?.message)
            }
        })
    }

    // for document list for Duplicate Permit --
    fun getPermitDocList(context: Context, rc: String, state: String?) {

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getdupListReq(rc, state.toString()).toString()
        )

        val res = repository.sendReqDupList(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getPermitDocumentList",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    var decryptedString = getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val duplicatePermitResponse: DuplicateList =
                        gson.fromJson(decryptedString, DuplicateList::class.java)
                    duplicateListLiveData.postValue(duplicatePermitResponse)
                } catch (e: java.lang.Exception) {
                    duplicateListLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getPermitDocumentList",
                    SessionTimeOut, SessionTimeOutMessage
                )
                duplicateListLiveDataError.postValue(t?.message)
            }
        })
    }


    fun sendReqForRCRelease(context: Context, canObject: RCReleaseModle) {
        var currentTime: String = System.currentTimeMillis().toString()
        var gson = Gson()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), gson.toJson(canObject).toString()
        )
        val res = repository.sendReqForRCR(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(

                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "rcreleasedraft",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    var decryptedString = getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val rcReleaseRes: RCReleaseResponse =
                        gson.fromJson(decryptedString, RCReleaseResponse::class.java)
                    rcReleaseLiveData.postValue(rcReleaseRes)
                } catch (e: java.lang.Exception) {
                    rcReleaseLiveError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "rcreleasedraft",
                    SessionTimeOut, SessionTimeOutMessage
                )
                rcReleaseLiveError.postValue(t?.message)
                Log.e("myrequest", "something went wrong working")

            }
        })
    }


    //getDetails for temp -->
    fun getTempPermitDetails(context: Context, rc: String, state: String?, offcode: String?) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getTemReq(rc, state.toString(), offcode.toString()).toString()
        )
        val res = repository.temPermit(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "temppermitdetails",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString = getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val tempDetailsModel: TempDetailsModel =
                        gson.fromJson(decryptedString, TempDetailsModel::class.java)
                    tempDetailsLiveData.postValue(tempDetailsModel)
                    Log.d("temppermitdetails", decryptedString)
                } catch (e: java.lang.Exception) {
                    Log.d("temppermitdetails-", e.toString())
                    tempDetailsLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                Log.d("temppermitdetails--", t.toString())
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "temppermitdetails",
                    SessionTimeOut, SessionTimeOutMessage
                )
                tempDetailsLiveDataError.postValue(t?.message)
            }
        })
    }

    //temp calculate valid from-->
    fun calValidDetails(
        context: Context,
        statecd: String,
        validFrom: String,
        perMode: String,
        period: String
    ) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getCallValidity(statecd, validFrom, perMode, period).toString()
        )
        val res = repository.calculateValidupto(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "calculatevalidupto",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString = getDecResult(currentTime, res!!.data!!)
                    Log.e("Valid Upto", decryptedString)
                    val gson = Gson()
                    val calValidity: CalValidity =
                        gson.fromJson(decryptedString, CalValidity::class.java)
                    calValidityLiveData.postValue(calValidity)
                } catch (e: java.lang.Exception) {
                    calValidityLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "calculatevalidupto",
                    SessionTimeOut, SessionTimeOutMessage
                )
                calValidityLiveDataError.postValue(t?.message)
            }
        })
    }

    // FOR GOODS TYPE --
    fun forGoodsType(context: Context, googdsNature: String, statecd: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getGoodsType(googdsNature, statecd).toString()
        )
        val res = repository.searchgoodstype(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "searchgoodstype",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    var decryptedString = getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val calValidity: CalValidity =
                        gson.fromJson(decryptedString, CalValidity::class.java)
                    goodsTypeLiveData.postValue(calValidity)
                } catch (e: java.lang.Exception) {
                    goodsTypeLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "searchgoodstype",
                    SessionTimeOut, SessionTimeOutMessage
                )
                goodsTypeLiveDataError.postValue(t?.message)
            }
        })
    }

    //For Submit the Request for Temp -->
    fun forSubmitTheTempSubmit(context: Context, requestParam: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), requestParam
        )
        val res = repository.sendReqTemPermit(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "savetempdraftappl",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    var decryptedString = getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val tempSubmitRes: TempSubmitResponse =
                        gson.fromJson(decryptedString, TempSubmitResponse::class.java)
                    tempLiveData.postValue(tempSubmitRes)
                } catch (e: java.lang.Exception) {
                    tempLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "savetempdraftappl",
                    SessionTimeOut, SessionTimeOutMessage
                )
                tempLiveDataError.postValue(t?.message)
            }
        })
    }

    //permit Fees  --
    fun getPermitFees(context: Context, requestParam: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        Log.e("Permit Fee Req", requestParam)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), requestParam
        )
        val res = repository.getPermitFees(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getPermitFeeDetails",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString = getDecResult(currentTime, res!!.data!!)
                    Log.e("Fee Permit Response", decryptedString)
                    val gson = Gson()
                    val tempSubmitRes: PermitFee =
                        gson.fromJson(decryptedString, PermitFee::class.java)
                    permitLiveData.postValue(tempSubmitRes)
                } catch (e: java.lang.Exception) {
                    permitLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getPermitFeeDetails",
                    SessionTimeOut, SessionTimeOutMessage
                )
                permitLiveDataError.postValue(t?.message)
            }
        })
    }


    //Request for details of Special Permit
    fun getSpecialPermitDetails(context: Context, rc: String, state: String?, offcode: String?) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getTemReq(rc, state.toString(), offcode.toString()).toString()
        )
        val res = repository.getSpPermitDetail(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    //ApiMonitorLog.SaveAPIMonitoringLogs(context,VAHAN_SERVICE,"temppermitdetails",response?.code().toString(),response?.message().toString())

                    val res = response?.body()
                    val decryptedString = getDecResult(currentTime, res!!.data!!)
                    Log.e("Special Permit", decryptedString)
                    val gson = Gson()
                    val tempDetailsModel: SpecialPermitDetail =
                        gson.fromJson(decryptedString, SpecialPermitDetail::class.java)
                    specialPermitDetailsLiveData.postValue(tempDetailsModel)
                } catch (e: java.lang.Exception) {
                    specialPermitDetailsDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                /*ApiMonitorLog.SaveAPIMonitoringLogs(context,VAHAN_SERVICE,"temppermitdetails",
                    SessionTimeOut, SessionTimeOutMessage)*/
                specialPermitDetailsDataError.postValue(t?.message)
            }
        })
    }

    fun calValidUptoSpPermit(
        context: Context,
        statecd: String,
        validFrom: String,
        perMode: String,
        period: String
    ) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getCallValidity(statecd, validFrom, perMode, period).toString()
        )
        val res = repository.validateDateSpPermit(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    //ApiMonitorLog.SaveAPIMonitoringLogs(context,VAHAN_SERVICE,"calculatevalidupto",response?.code().toString(),response?.message().toString())
                    val res = response?.body()
                    val decryptedString = getDecResult(currentTime, res!!.data!!)
                    val gson = Gson()
                    val calValidity: CalValidity =
                        gson.fromJson(decryptedString, CalValidity::class.java)
                    calValidityLiveData.postValue(calValidity)
                } catch (e: java.lang.Exception) {
                    calValidityLiveDataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                /*ApiMonitorLog.SaveAPIMonitoringLogs(context,VAHAN_SERVICE,"calculatevalidupto",
                    SessionTimeOut, SessionTimeOutMessage)*/
                calValidityLiveDataError.postValue(t?.message)
            }
        })
    }

    //For Submit the Request for Temp -->
    fun saveDraftAppSpPermit(context: Context, requestParam: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), requestParam
        )
        val res = repository.saveReqSaveSpPermit(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    //ApiMonitorLog.SaveAPIMonitoringLogs(context,VAHAN_SERVICE,"savetempdraftappl",response?.code().toString(),response?.message().toString())
                    val res = response?.body()
                    val decryptedString = getDecResult(currentTime, res!!.data!!)
                    Log.e("Special Permit Draft", decryptedString)
                    val gson = Gson()
                    val submitSpPermitRes: SaveDraftSpPermitResponse =
                        gson.fromJson(decryptedString, SaveDraftSpPermitResponse::class.java)
                    saveDraftAppSpPermitSuccessData.postValue(submitSpPermitRes)
                } catch (e: java.lang.Exception) {
                    saveDraftAppSpPermitErrorData.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
//                ApiMonitorLog.SaveAPIMonitoringLogs(context,VAHAN_SERVICE,"savetempdraftappl",
//                    SessionTimeOut, SessionTimeOutMessage)
                saveDraftAppSpPermitErrorData.postValue(t?.message)
            }
        })
    }


}
