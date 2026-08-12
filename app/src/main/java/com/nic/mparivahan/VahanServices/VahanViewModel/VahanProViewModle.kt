package com.nic.mparivahan.VahanServices.VahanViewModel

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.provider.Settings
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonSyntaxException
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Citizen.Models.Vhclass
import com.nic.mparivahan.Conts.Contstant.Companion.SessionTimeOut
import com.nic.mparivahan.Conts.Contstant.Companion.SessionTimeOutMessage
import com.nic.mparivahan.Conts.Contstant.Companion.VAHAN_SERVICE
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.JavaSecure.DecryptedUtils
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.VahanEkyc.Wrapper.EkycModel.eKycRequest
import com.nic.mparivahan.VahanServices.DRcModle.DReasonResponse
import com.nic.mparivahan.VahanServices.DRcModle.dulicateRcResponseModle
import com.nic.mparivahan.VahanServices.DRcModle.duprcDtoRequestModle
import com.nic.mparivahan.VahanServices.DownloadAppoinForms.DownloadNocHomeScreen
import com.nic.mparivahan.VahanServices.FitnessCertificateRescheduleAppointment.FitnessRescheduleAppointmentSuccessModal
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HPTRequestParamModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptDetailsModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptTerResponse
import com.nic.mparivahan.VahanServices.HTPModel.HptSearchResponseModal
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanLog.ApiMonitorLog
import com.nic.mparivahan.VahanServices.VahanModel.AfterPaymentResponse
import com.nic.mparivahan.VahanServices.VahanModel.ApFacelessCheckModel
import com.nic.mparivahan.VahanServices.VahanModel.ChaangeOfAddressStatus
import com.nic.mparivahan.VahanServices.VahanModel.DistictModle
import com.nic.mparivahan.VahanServices.VahanModel.EgblityStatus
import com.nic.mparivahan.VahanServices.VahanModel.FeesModle
import com.nic.mparivahan.VahanServices.VahanModel.FinalRequestSubmitResponse
import com.nic.mparivahan.VahanServices.VahanModel.FormDetailsSuccessModel
import com.nic.mparivahan.VahanServices.VahanModel.GenerateUserVerify
import com.nic.mparivahan.VahanServices.VahanModel.GetStateCode
import com.nic.mparivahan.VahanServices.VahanModel.NocDownload
import com.nic.mparivahan.VahanServices.VahanModel.NocDraftRequestParam
import com.nic.mparivahan.VahanServices.VahanModel.NocDraftResponse
import com.nic.mparivahan.VahanServices.VahanModel.NocReasonModle
import com.nic.mparivahan.VahanServices.VahanModel.OwnerDetailPuccPermit
import com.nic.mparivahan.VahanServices.VahanModel.RequireDataForBePaymet
import com.nic.mparivahan.VahanServices.VahanModel.RtoNameModle
import com.nic.mparivahan.VahanServices.VahanModel.SaveSlotBookingModel
import com.nic.mparivahan.VahanServices.VahanModel.SlotUserDataModel
import com.nic.mparivahan.VahanServices.VahanModel.StateCostForDms
import com.nic.mparivahan.VahanServices.VahanModel.TalukaMainResponseModal
import com.nic.mparivahan.VahanServices.VahanModel.VahanStateModle
import com.nic.mparivahan.VahanServices.VahanModel.Vahangenotp
import com.nic.mparivahan.VahanServices.VahanModel.ValidateChassiRes
import com.nic.mparivahan.VahanServices.VahanModel.vahanOnlineCheck
import com.nic.mparivahan.VahanServices.VahanMultiService.Model.AadhaarMobModle
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentNewResModal
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequestfinal
import com.nic.mparivahan.VahanServices.VahanPaymentModel.PaymentBeforeUrlResponse
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanUtilits
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.eSign.ModelEsign.esignModel
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import org.json.JSONArray
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.BufferedOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.Base64

class VahanProViewModle constructor(private val repository: VahanProRespository) : ViewModel() {
    val getEgblityLiveData = MutableLiveData<EgblityStatus>()
    val getEgblityLiveDataError = MutableLiveData<String>()

    val StateMaster = MutableLiveData<VahanStateModle>()
    val StateMaster_Error = MutableLiveData<String>()

    val disLiveData = MutableLiveData<DistictModle>()
    val disLiveData_Error = MutableLiveData<String>()

    val disLiveData_per = MutableLiveData<DistictModle>()
    val disLiveData_per_Error = MutableLiveData<String>()

    val change_of_Address = MutableLiveData<ChaangeOfAddressStatus>()
    val change_of_Address_Error = MutableLiveData<String>()

    val feesModleLiveData = MutableLiveData<FeesModle>()
    val feesModleLiveData_Error = MutableLiveData<String>()


    val PaymentBeforeLiveData = MutableLiveData<PaymentBeforeUrlResponse>()
    val PaymentBeforeLiveDataError = MutableLiveData<String>()

    val PaymentAfterLiveData = MutableLiveData<AfterPaymentResponse>()
    val PaymentAfterLiveDataError = MutableLiveData<String>()

    val htpDetailsForLiveData = MutableLiveData<HptDetailsModle>()
    val newHtpDetailsForLiveData = MutableLiveData<HptSearchResponseModal>()
    val htpDetailsForLiveDataError = MutableLiveData<String>()

    val htpResLiveData = MutableLiveData<HptTerResponse>()
    val htpResLiveDataError = MutableLiveData<String>()

    val duplicateRcLiveData = MutableLiveData<DReasonResponse>()
    val duplicateRcLiveDataError = MutableLiveData<String>()

    val duplicateRcSubmitLiveData = MutableLiveData<dulicateRcResponseModle>()
    val duplicateRcSubmitLiveDataError = MutableLiveData<String>()

    val slotAppointmentByDate = MutableLiveData<SlotAppointmentByDateResponse>()
    val slotCounterIdData = MutableLiveData<SlotCounterResponseDetails>()
    val slotCounterIdError = MutableLiveData<String>()
    val checkSlotPaymentStatus = MutableLiveData<SlotPaymaentStatusResponse>()
    val errorSlotPaymentStatus = MutableLiveData<String>()

    val slotAppointmentByDateError = MutableLiveData<String>()

    val kyc = MutableLiveData<Aadarkyc.Response>()
    val kyc_Error = MutableLiveData<String>()

    val ownerDetails_Livedata = MutableLiveData<String>()
    val ownerDetails_LivedataError = MutableLiveData<String>()

    val getNocDetails = MutableLiveData<NocReasonModle>()
    val getNocDetailsError = MutableLiveData<String>()

    val getRtoNameLiveData = MutableLiveData<RtoNameModle>()

    val nocdraftResponseLiveData = MutableLiveData<NocDraftResponse>()
    val nocdraftResponseLiveDataError = MutableLiveData<String>()

    var slotBookingSuccessResponse = MutableLiveData<SaveSlotBookingModel>()
    var slotBookingErrorResponse = MutableLiveData<String>()

    var getstateCostLiveData = MutableLiveData<StateCostForDms>()
    var getstateCostLiveDataError = MutableLiveData<String>()

    var FinalRequestSubmitResponseLivedata = MutableLiveData<FinalRequestSubmitResponse>()
    var FinalRequestSubmitResponseLivedataError = MutableLiveData<String>()

    val slotUserDataResponseData = MutableLiveData<SlotUserDataModel>()
    val slotUserDataErrorData = MutableLiveData<String>()

    val vahanOnlineLiveData = MutableLiveData<vahanOnlineCheck>()
    val vahanOnlineLiveDataError = MutableLiveData<String>()


    val appFaceLessLive = MutableLiveData<ApFacelessCheckModel>()
    val appFaceLessLiveError = MutableLiveData<String>()

    val validateRcNumber = MutableLiveData<String>()
    val validateRcNumberError = MutableLiveData<String>()

    //Variable for get forms data
    val getFormDataSuccessModel = MutableLiveData<FormDetailsSuccessModel>()
    val getFormDataErrorModel = MutableLiveData<String>()


    // for
    val getBeforeLiveData = MutableLiveData<RequireDataForBePaymet>()
    val getBeforeLiveDataError = MutableLiveData<String>()

    val getStateCode = MutableLiveData<GetStateCode>()
    val getStateCodeError = MutableLiveData<String>()


    var rclist1 = MutableLiveData<OwnerDetailPuccPermit>()
    var rcListError1 = MutableLiveData<String>()

    var rclistvh = MutableLiveData<Vhclass>()
    var rclistvhError1 = MutableLiveData<String>()


    var checkPostRes = MutableLiveData<String>()
    var checkPostResError = MutableLiveData<String>()

    val getBeforeLiveData1 = MutableLiveData<RequireDataForBePaymet>()
    val getBeforeLiveData1Error = MutableLiveData<String>()

    var rclist2 = MutableLiveData<OwnerDetailPuccPermit>()
    var rclistError2 = MutableLiveData<String>()

    var valAadhaarStatus = MutableLiveData<Boolean>()
    var valAadhaarStatusError = MutableLiveData<String>()

    var esignModelLiveData = MutableLiveData<esignModel>()
    var esignModelLiveDataError = MutableLiveData<String>()

    var NocDownloadLiveData = MutableLiveData<String>()
    var NocDownloadLiveDataError = MutableLiveData<String>()


    val vahanotpstatus = MutableLiveData<Vahangenotp>()
    val vahanotpstatusError = MutableLiveData<String>()

    val vahanReSendOTPstatus = MutableLiveData<Vahangenotp>()
    val vahanReSendOTPstatusError = MutableLiveData<String>()


    var vahanOtpVerResult = MutableLiveData<String>()
    var vahanOtpVerResultError = MutableLiveData<String>()

    val aadharMobCheck = MutableLiveData<AadhaarMobModle>()
    val aadharMobCheckDataError = MutableLiveData<String>()

    //For Fitness Reschedule Appointment
    val fitnessRescheduleAppointmentSuccess =
        MutableLiveData<FitnessRescheduleAppointmentSuccessModal>()
    val fitnessRescheduleAppointmentError = MutableLiveData<String>()

    //New Url Before Payment Data
    val NewPaymentBeforeLiveData = MutableLiveData<BeforePaymentNewResModal>()
    //Taluka Data

    val talukaResponseSucess =
        MutableLiveData<TalukaMainResponseModal>()
    val talukaResponseFail = MutableLiveData<String>()


    fun getEgblity(context: Context, regNo: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.allowedServices(regNo).toString()
        )
        val res = repository.getallowedservices(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getallowedservicesbyregnno",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    //      Log.d("getEgblity", decryptedString)
                    val gson = Gson()
                    val mEgblityStatus: EgblityStatus =
                        gson.fromJson(decryptedString.toString(), EgblityStatus::class.java)
                    getEgblityLiveData.postValue(mEgblityStatus)

                } catch (e: java.lang.Exception) {
                    Log.d("getEgblity-ERROR", e.localizedMessage)
                    getEgblityLiveDataError.postValue("ERROR")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getallowedservicesbyregnno",
                    SessionTimeOut, SessionTimeOutMessage
                )

                disLiveData_Error.postValue(t?.message)
            }
        })
    }

    fun getdist(context: Context, state_code: String) {
        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getdistrictlistbyStateCode(state_code).toString()
        )
        val res = repository.getdistict(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getdistrictlistbyStateCode",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    val decryptedString: String =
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
                    //     Log.d("OtpVerify_resp_", decryptedString)
                    val gson = Gson()
                    val mDistictModle: DistictModle =
                        gson.fromJson(decryptedString.toString(), DistictModle::class.java)
                    disLiveData.postValue(mDistictModle)

                } catch (e: java.lang.Exception) {
                    Log.d("OtpVerify_error+", e.localizedMessage)
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {

                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getdistrictlistbyStateCode",
                    SessionTimeOut, SessionTimeOutMessage
                )

                disLiveData_Error.postValue(t?.message)
            }
        })
    }

    fun getdist_perm(context: Context, state_code: String) {
        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getdistrictlistbyStateCode(state_code).toString()
        )
        val res = repository.getdistict(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getdistrictlistbyStateCode",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    // Log.d("vhn_disLiveData", decryptedString)
                    val gson = Gson()
                    val mDistictModle: DistictModle =
                        gson.fromJson(decryptedString.toString(), DistictModle::class.java)
                    disLiveData_per.postValue(mDistictModle)

                } catch (e: java.lang.Exception) {
                    Log.d("vhn_disLiveData+", e.localizedMessage)
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getdistrictlistbyStateCode",
                    SessionTimeOut, SessionTimeOutMessage
                )
                disLiveData_per_Error.postValue(t?.message)
            }
        })
    }

    fun getStateMaster(context: Context) {
        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getStates().toString()
        )
        val res = repository.getStateMasterList(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getstates",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    //   Log.d("StateMaster", decryptedString)
                    val gson = Gson()
                    val mVahanStateModle: VahanStateModle =
                        gson.fromJson(decryptedString.toString(), VahanStateModle::class.java)
                    StateMaster.postValue(mVahanStateModle)

                } catch (e: java.lang.Exception) {
                    Log.d("StateMaster_error+", e.localizedMessage)
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getstates",
                    SessionTimeOut, SessionTimeOutMessage
                )
                StateMaster_Error.postValue(t?.message)
            }
        })
    }


    fun SendRequestForCoA(
        context: Context,
        c_add1: String,
        c_add2: String,
        c_add3: String,
        c_dist: String,
        c_pincode: String,
        c_state: String,
        from_dt: String,
        p_add1: String,
        p_add2: String,
        p_add3: String,
        p_district: String,
        p_pincode: String,
        p_state: String,
        regn_no: String,
        state_code: String,
        off_code: String
    ) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VahanUtilits.requestParamForCOA(
                c_add1,
                c_add2,
                c_add3,
                c_dist,
                c_pincode,
                c_state,
                from_dt,
                p_add1,
                p_add2,
                p_add3,
                p_district,
                p_pincode,
                p_state,
                regn_no,
                state_code, off_code
            ).toString()
        )
        val currentTime = System.currentTimeMillis().toString()
        //Log.e("requestBody", requestBody.toString())
        val res = repository.sendChangeOfAddress(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "coadraft",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    //  Log.d("BeforePayment", decryptedString)
                    val gson = Gson()
                    val mChaangeOfAddressStatus: ChaangeOfAddressStatus =
                        gson.fromJson(
                            decryptedString.toString(),
                            ChaangeOfAddressStatus::class.java
                        )

                    change_of_Address.postValue(mChaangeOfAddressStatus)
                } catch (ERROR: Exception) {
                    change_of_Address_Error.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "coadraft",
                    SessionTimeOut, SessionTimeOutMessage
                )

                change_of_Address_Error.postValue(t?.toString())
            }
        })
    }

    fun getfeesdetails(context: Context, regn_no: String, state_code: String, purCode: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.feeParam(regn_no, state_code, purCode).toString()
        )
        val res = repository.getFeesDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getfeedetails",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("Fee Details Res", decryptedString)
                    val gson = Gson()
                    val mFeesModle: FeesModle =
                        gson.fromJson(decryptedString.toString(), FeesModle::class.java)
                    feesModleLiveData.postValue(mFeesModle)
                } catch (e: Exception) {
                    feesModleLiveData_Error.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getfeedetails",
                    SessionTimeOut, SessionTimeOutMessage
                )
                feesModleLiveData_Error.postValue(t?.message)
            }
        })
    }

    // get before Payment  --->
    /*fun getBeforePaymentUrl(context: Context, param: BeforePaymentRequest) {

        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.jsonRequestForBeforPayment(param)
        )
        val res = repository.getBeforPaymentUrl(requestBody, currentTime)
        //val res = repository.getBeforPaymentUrl1(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "beforepayment",
                        response?.code().toString(),
                        response?.message().toString()
                    )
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
                    Log.d("BeforePaymentRes", decryptedString)

                    var jsonObject = JSONObject(decryptedString)
                    if (jsonObject.has("returnUrl")) {
                        val gson = Gson()
                        val mPaymentBeforeUrlResponse: PaymentBeforeUrlResponse =
                            gson.fromJson(
                                decryptedString.toString(),
                                PaymentBeforeUrlResponse::class.java
                            )

                        PaymentBeforeLiveData.postValue(mPaymentBeforeUrlResponse)
                    } else {
                        Log.d("Before Payment Else Case", "true")
                        if (jsonObject.has("errorDesc")) {
                            PaymentBeforeLiveDataError.postValue(jsonObject.getString("errorDesc"))

                        } else {
                            PaymentBeforeLiveDataError.postValue("Error")
                        }
                    }
                } catch (e: Exception) {
                    Log.d("Before Payment Catch Case", "true")
                    PaymentBeforeLiveDataError.postValue("Error")
                    //    Log.e("BeforePayment_ERROR", e.stackTrace.toString())
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "beforepayment",
                    SessionTimeOut, SessionTimeOutMessage
                )
                Log.d("Before Payment Failure Case", "true")
                PaymentBeforeLiveDataError.postValue(t?.toString())
            }
        })
    }*/

    //Before Payment New Api
    fun getNewBeforePaymentUrl(context: Context, param: BeforePaymentRequest) {

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.jsonRequestForBeforPayment(param)
        )
        val res = repository.getBeforPaymentUrl1(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "beforepayment",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("New BeforePaymentRes", decryptedString)
                    val jsonObject = JSONObject(decryptedString)
                    val jObjApi = jsonObject.getJSONObject("apiMessage")
                    if (jObjApi.getInt("statusCode") == 200) {
                        val gson = Gson()
                        val mPaymentBeforeUrlResponse: BeforePaymentNewResModal =
                            gson.fromJson(
                                decryptedString.toString(),
                                BeforePaymentNewResModal::class.java
                            )

                        NewPaymentBeforeLiveData.postValue(mPaymentBeforeUrlResponse)
                    } else {
                        if (jObjApi.has("developerMessage")) {
                            PaymentBeforeLiveDataError.postValue(jObjApi.getString("developerMessage"))

                        } else {
                            PaymentBeforeLiveDataError.postValue("Error")
                        }
                    }


                } catch (e: Exception) {
                    Log.d("Before Payment Catch Case", e.message!!)
                    PaymentBeforeLiveDataError.postValue("Error")
                    //    Log.e("BeforePayment_ERROR", e.stackTrace.toString())
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "beforepayment",
                    SessionTimeOut, SessionTimeOutMessage
                )
                Log.d("Before Payment Failure Case", "true")
                PaymentBeforeLiveDataError.postValue(t?.toString())
            }
        })
    }

    fun getHptDetails(context: Context, rc_number: String) {
        val currentTime: String = System.currentTimeMillis().toString()

        /*val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.gethptdet(rc_number).toString()
        )*/

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getNewHptdet(rc_number).toString()
        )
        //val res = repository.gethptDetails(requestBody, currentTime)
        val res = repository.getNewHptDetails(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "gethptdetails",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("gethptdet", decryptedString)
                    val gson = Gson()
                    val mHptDetailsModle: HptSearchResponseModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            HptSearchResponseModal::class.java
                        )
                    newHtpDetailsForLiveData.postValue(mHptDetailsModle)

                } catch (e: java.lang.Exception) {
                    Log.d("gethptdet-err", e.localizedMessage)
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "gethptdetails",
                    SessionTimeOut, SessionTimeOutMessage
                )
                htpDetailsForLiveDataError.postValue(t?.message)
            }
        })
    }

    //Request for htp -- >
    fun sendRequestForhtp(context: Context, hpt_request: HPTRequestParamModle) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.requestParamForHPT(hpt_request).toString()
        )

        val res = repository.requestHptService(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "hptdraft",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("sendRequest", decryptedString)
                    val gson = Gson()
                    val mHptTerResponse: HptTerResponse =
                        gson.fromJson(decryptedString.toString(), HptTerResponse::class.java)

//                    htpDetailsForLiveData.postValue(HptTerResponse)
                    htpResLiveData.postValue(mHptTerResponse)

                } catch (e: Exception) {
                    htpResLiveDataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "hptdraft",
                    SessionTimeOut, SessionTimeOutMessage
                )
                htpResLiveDataError.postValue(t?.toString())
            }
        })
    }

    fun getResonForDuplicate(context: Context, getResonForDuplicate: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getdupreason(getResonForDuplicate).toString()
        )
        val res = repository.getReson(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getdupreason",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    //     Log.d("getReson", decryptedString)
                    val gson = Gson()
                    val mDReasonResponse: DReasonResponse =
                        gson.fromJson(decryptedString.toString(), DReasonResponse::class.java)
                    duplicateRcLiveData.postValue(mDReasonResponse)

                } catch (e: Exception) {
                    Log.d("getReson_error+", e.localizedMessage)
                    e.printStackTrace()
                    duplicateRcLiveDataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getdupreason",
                    SessionTimeOut, SessionTimeOutMessage
                )
                duplicateRcLiveDataError.postValue(t?.message)
            }
        })
    }

    // request for issue of duplicate Rc -- >

    fun sendRequestForIssueOfDuplicateRc(
        context: Context,
        duplicate_Rc_request: duprcDtoRequestModle
    ) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.requestParamforDulicateRc(duplicate_Rc_request).toString()
        )
        val res = repository.requestForduplicateRc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "duprcappl",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    val mdulicateRcResponseModle: dulicateRcResponseModle =
                        gson.fromJson(
                            decryptedString.toString(),
                            dulicateRcResponseModle::class.java
                        )

                    duplicateRcSubmitLiveData.postValue(mdulicateRcResponseModle)
                } catch (e: Exception) {
                    duplicateRcSubmitLiveDataError.postValue("Error")
                    Log.d("duplicateRcSubmiterror", e.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "duprcappl",
                    SessionTimeOut, SessionTimeOutMessage
                )
                duplicateRcSubmitLiveDataError.postValue(t?.toString())
            }
        })
    }


    fun getSlotAppointmentDetailsByDate(context: Context, requestBody: SlotAppointmentRequest) {

        val gson = Gson()
        val requestParam = gson.toJson(requestBody)
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), requestParam
        )
        val response = repository.getSlotAppointmentAccDate(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getavailabledataforbookappt",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    val decryptedString: String =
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
                    //      Log.d("SlotAppointment", decryptedString)
                    val gson = Gson()
                    val mSlotAppointmentByDateResponse: SlotAppointmentByDateResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            SlotAppointmentByDateResponse::class.java
                        )

                    slotAppointmentByDate.postValue(mSlotAppointmentByDateResponse)

                } catch (e: Exception) {
                    slotAppointmentByDateError.postValue("Error")
                    Log.d("SlotAppointmentError", e.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getavailabledataforbookappt",
                    SessionTimeOut, SessionTimeOutMessage
                )
                slotAppointmentByDateError.postValue("Network Issue")
            }
        })
    }

    fun getCounterIdForSlotAppointment(
        context: Context,
        stateCode: String,
        offCd: String,
        purCd: String
    ) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.counterbyservices(stateCode, offCd, purCd).toString()
        )
        val req = repository.getCounterIdForSlotAppointment(requestBody, currentTime)
        req.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getcounterbyservicesalloted",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    // Log.d("checkSlot", decryptedString)
                    val gson = Gson()
                    val slotCounterIdValueResponse: SlotCounterResponseDetails =
                        gson.fromJson(
                            decryptedString.toString(),
                            SlotCounterResponseDetails::class.java
                        )

                    slotCounterIdData.postValue(slotCounterIdValueResponse)

                } catch (e: Exception) {
                    Log.d("checkSlotError", e.localizedMessage)
                    slotCounterIdError.postValue("Error")
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getcounterbyservicesalloted",
                    SessionTimeOut, SessionTimeOutMessage
                )
                slotCounterIdError.postValue("Error")
            }

        })
    }

    fun checkPaymentStatusForSlot(context: Context, applNo: String, purCd: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.checkSucessfulPayment(applNo, purCd).toString()
        )
        val req = repository.checkPaymentStatusForSlot(requestBody, currentTime)

        req.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "checkSucessfulPaymentorNot",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    //     Log.d("saveSlotBooking", decryptedString)
                    val gson = Gson()
                    val mSlotPaymaentStatusResponse: SlotPaymaentStatusResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            SlotPaymaentStatusResponse::class.java
                        )

                    checkSlotPaymentStatus.postValue(mSlotPaymaentStatusResponse)

                } catch (e: Exception) {
                    Log.d("saveSlotBookingError", e.localizedMessage)
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "checkSucessfulPaymentorNot",
                    SessionTimeOut, SessionTimeOutMessage
                )
                errorSlotPaymentStatus.postValue("Error")
            }

        })
    }

    fun saveSlotBooking(context: Context, request: JSONArray) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            request.toString()
        )
        val req = repository.saveSlotAppointment(requestBody, currentTime)

        req.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "savebookapptdetails",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    val decryptedString: String =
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
                    //   Log.d("saveSlotBooking", decryptedString)
                    val gson = Gson()
                    val mSaveSlotBookingModel: SaveSlotBookingModel =
                        gson.fromJson(decryptedString.toString(), SaveSlotBookingModel::class.java)

                    slotBookingSuccessResponse.postValue(mSaveSlotBookingModel)

                } catch (e: Exception) {
                    Log.d("saveSlotBookingError", e.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "savebookapptdetails",
                    SessionTimeOut, SessionTimeOutMessage
                )
                slotBookingErrorResponse.postValue("Error")
            }

        })
    }

    fun getAfterPayment(context: Context, enc_string: String) {
        val currentTime = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getAfterPayment(enc_string).toString()
        )
        val res = repository.afterPayment(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "afterpayment",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.e("After Payment Dec", decryptedString)
                    val jsonObj = JSONObject(decryptedString)
                    if (jsonObj.has("errorcode")) {
                        PaymentAfterLiveDataError.postValue(
                            jsonObj.getString("errorDesc").toString()
                        )
                    } else {
                        val gson = Gson()
                        val mAfterPaymentResponse: AfterPaymentResponse =
                            gson.fromJson(
                                decryptedString.toString(),
                                AfterPaymentResponse::class.java
                            )
                        PaymentAfterLiveData.postValue(mAfterPaymentResponse)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    PaymentAfterLiveDataError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "afterpayment",
                    SessionTimeOut, SessionTimeOutMessage
                )
                PaymentAfterLiveDataError.postValue(t?.message)
            }
        })
    }

    fun getOwnerdetails(
        context: Context,
        rc: String,
        state_code: String,
        chassi_no: String,
        offCd: String,
        purCd: String
    ) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.ownerInfo(rc, state_code, chassi_no, offCd, purCd).toString()
        )

        val res = repository.getOwnerDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    // ApiMonitorLog.SaveAPIMonitoringLogs(context,VAHAN_SERVICE,"ownerinformation",response?.code().toString(),response?.message().toString())
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("Mobile No Response", decryptedString)
                    val jObject = JSONObject(decryptedString)
                    val jObjApi = jObject.getJSONObject("apiMessage")
                    if (jObjApi.getInt("statusCode") == 200) {
                        val jObj = jObject.getJSONObject("data")
                        val jmobile = jObj.getString("mobileNo")
                        ownerDetails_Livedata.postValue(jmobile)
                    } else {
                        ownerDetails_LivedataError.postValue(jObjApi.getString("developerMessage"))
                    }
                } catch (e: java.lang.Exception) {
                    ownerDetails_LivedataError.postValue("Error")
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "ownerinformation",
                    SessionTimeOut, SessionTimeOutMessage
                )

                ownerDetails_LivedataError.postValue("Error")
            }
        })
    }


    fun getNocResonForSpinner() {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getNoc().toString()
        )
        val res = repository.getNocReasonData(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    val decryptedString: String =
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
                    val mNocReasonModle: NocReasonModle =
                        gson.fromJson(decryptedString.toString(), NocReasonModle::class.java)
                    getNocDetails.postValue(mNocReasonModle)
                } catch (e: java.lang.Exception) {
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                getNocDetailsError.postValue(t?.message)
            }
        })
    }

    //get the rto name -- >
    fun getRtoName(state_code: String) {
        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getdistrictlistbyStateCode(state_code).toString()
        )
        val res = repository.getRtoNameForNoc(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    val decryptedString: String =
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
//                    val gson = Gson()
//                    val mRtoNameModle: RtoNameModle =
//                        gson.fromJson(decryptedString.toString(), RtoNameModle::class.java)

                    val rtoNameModle: RtoNameModle = VContant.convertNocAuthToModle(decryptedString)
                    getRtoNameLiveData.postValue(rtoNameModle)

                } catch (e: java.lang.Exception) {
                    e.printStackTrace()
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                disLiveData_Error.postValue(t?.message)
            }
        })
    }


    fun getRtoName2(state_code: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getdistrictlistbyStateCode(state_code).toString()
        )
        val res = repository.getRtoNameForNoc(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    val decryptedString: String =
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
                    //  Log.d("RtoName", decryptedString)
                    val gson = Gson()
                    // val mRtoNameModle: RtoNameModle =
                    //     gson.fromJson(decryptedString.toString(), RtoNameModle::class.java)
                    val mRtoNameModle: RtoNameModle = VContant.convertFancyModel(decryptedString)
                    getRtoNameLiveData.postValue(mRtoNameModle)

                } catch (e: Exception) {
                    //   Log.d("RtoName+", e.localizedMessage)
                    e.printStackTrace()
                    disLiveData_Error.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                disLiveData_Error.postValue(t?.message)
            }
        })
    }


    //FANCY STATE RTO SERVICE --
    /*fun rtoService(state_code: String) {
        var currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getdistrictlistbyStateCode(state_code).toString()
        )
        val res = repository.getRtoNameForNoc(requestBody, currentTime)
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
                    //  Log.d("RtoName", decryptedString)
                    val gson = Gson()
                    // val mRtoNameModle: RtoNameModle =
                    //     gson.fromJson(decryptedString.toString(), RtoNameModle::class.java)
                    var mRtoNameModle: RtoNameModle = VContant.convertFancyModel(decryptedString)
                    getRtoNameLiveData.postValue(mRtoNameModle)

                } catch (e: Exception) {
                    //   Log.d("RtoName+", e.localizedMessage)
                    e.printStackTrace()
                    disLiveData_Error.postValue("Error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                disLiveData_Error.postValue(t?.message)
            }
        })
    }*/


    //  submitRequestForNocDraft
    fun sendRequestForNocDraft(noc: NocDraftRequestParam) {

        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.requestParamForNocDraft(noc).toString()
        )
        val res = repository.submitRequestForNocDraft(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("ForNocDraft", decryptedString)
                    val gson = Gson()

                    val mNocDraftResponse: NocDraftResponse =
                        gson.fromJson(decryptedString.toString(), NocDraftResponse::class.java)
                    nocdraftResponseLiveData.postValue(mNocDraftResponse)


                } catch (ERROR: Exception) {
                    nocdraftResponseLiveDataError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                nocdraftResponseLiveDataError.postValue(t?.toString())
            }
        })
    }


    fun getcheckStateCost(context: Context, state_code: String) {

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.stReq(state_code).toString()
        )

        val res = repository.checkStateCoustomization(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "fillvmonlineconfigurationdata",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("FinalRequest", decryptedString)
                    val gson = Gson()
                    val mStateCostForDms: StateCostForDms =
                        gson.fromJson(
                            decryptedString.toString(),
                            StateCostForDms::class.java
                        )

                    getstateCostLiveData.postValue(mStateCostForDms)
                } catch (ERROR: Exception) {
                    getstateCostLiveDataError.postValue("error")
                    Log.d("FinalRequest-ERROR", ERROR.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "fillvmonlineconfigurationdata",
                    SessionTimeOut, SessionTimeOutMessage
                )
                getstateCostLiveDataError.postValue(t?.toString())
            }
        })
    }

    // submit request for final submit -->
    fun submitFinalRequest(finalSubmit: BeforePaymentRequestfinal) {

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.requestParamForfinalSubmit(finalSubmit).toString()
        )
        val res = repository.submitFinalRequest(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.e("FinalRequest", decryptedString)
                    val gson = Gson()
                    val mFinalRequestSubmitResponse: FinalRequestSubmitResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            FinalRequestSubmitResponse::class.java
                        )

                    FinalRequestSubmitResponseLivedata.postValue(mFinalRequestSubmitResponse)
                } catch (ERROR: Exception) {
                    FinalRequestSubmitResponseLivedataError.postValue("error")
                    Log.d("FinalRequest-ERROR", ERROR.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                FinalRequestSubmitResponseLivedataError.postValue(t?.toString())
            }
        })
    }


    fun submitPreFinalSubmit(finalSubmit: BeforePaymentRequestfinal) {

        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.requestParamForfinalSubmit(finalSubmit).toString()
        )
        val res = repository.submitFinalRequest(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    val decryptedString: String =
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
                    val mFinalRequestSubmitResponse: FinalRequestSubmitResponse =
                        gson.fromJson(
                            decryptedString.toString(),
                            FinalRequestSubmitResponse::class.java
                        )

                } catch (ERROR: Exception) {
                    //   FinalRequestSubmitResponseLivedataError.postValue("error")
                    Log.d("FinalRequest-ERROR", ERROR.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                //  FinalRequestSubmitResponseLivedataError.postValue(t?.toString())
            }
        })
    }

    //get slot user data
    fun checkAadorMobi(context: Context, statecode: String) {

        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.stReq(statecode).toString()
        )
        val res = repository.getAadMobCheck(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "fillvmonlineservicechecksdata",
                        response.code().toString(),
                        response.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    // Log.d("checkAadorMobi", decryptedString)
                    val gson = Gson()
                    val mvahanOnlineCheck: vahanOnlineCheck =
                        gson.fromJson(
                            decryptedString.toString(),
                            vahanOnlineCheck::class.java
                        )

                    vahanOnlineLiveData.postValue(mvahanOnlineCheck)

                } catch (e: Exception) {
                    vahanOnlineLiveDataError.postValue("error")
                    e.printStackTrace()
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "fillvmonlineservicechecksdata", SessionTimeOut,
                    SessionTimeOutMessage
                )

                vahanOnlineLiveDataError.postValue("Internet Issue")

            }

        })
    }

    fun checkSlotEligility(context: Context, applNo: String) {

        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.checkSlot(applNo).toString()
        )
        val res = repository.checkSlotEligibility(requestBody, currentTime)

        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                var decryptedString: String = " "
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getuserdetailsdobjdata",
                        response.code().toString(),
                        response.message().toString()
                    )
                    val res = response?.body()
                    decryptedString =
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

                    if (!DashUtils.is_Null(decryptedString)) {

                        val json_obj = JSONObject(decryptedString)
                        if (json_obj.has("errorDesc")) {
                            slotUserDataErrorData.postValue(json_obj.getString("errorDesc"))
                        } else {
                            val gson = Gson()
                            val mSlotUserDataModel: SlotUserDataModel =
                                gson.fromJson(
                                    decryptedString.toString(),
                                    SlotUserDataModel::class.java
                                )
                            slotUserDataResponseData.postValue(mSlotUserDataModel)

                        }
                    }
                } catch (e: Exception) {
                    try {
                        if (!DashUtils.is_Null(decryptedString)) {
                            val json_obj = JSONObject(decryptedString)
                            if (json_obj.has("errorDesc")) {
                                slotUserDataErrorData.postValue(json_obj.getString("errorDesc"))
                            }
                        } else {
                            slotUserDataErrorData.postValue("error")

                        }

                    } catch (e: Exception) {
                        slotUserDataErrorData.postValue("error")
                    }
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getuserdetailsdobjdata",
                    SessionTimeOut, SessionTimeOutMessage
                )
                slotUserDataErrorData.postValue("Internet Issue")
            }

        })
    }


    // get aadhar check  -->
    fun doAadharFacelessAppCheck(context: Context, statecode: String) {

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), VUtility.fillvmauthent(statecode).toString()
        )

        val request = repository.getAadharFacelessAppCheck(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "fillvmauthenticationdata",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("checkSlotEligility", decryptedString)
                    val gson = Gson()
                    val mApResponseBody: ApFacelessCheckModel =
                        gson.fromJson(
                            decryptedString.toString(),
                            ApFacelessCheckModel::class.java
                        )


                    appFaceLessLive.postValue(mApResponseBody)
                } catch (ERROR: Exception) {
                    appFaceLessLiveError.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "fillvmauthenticationdata",
                    SessionTimeOut, SessionTimeOutMessage
                )
                appFaceLessLiveError.postValue("error")
            }

        })
    }

    fun validateRcNumberChassi(
        context: Context,
        reg_number: String,
        chassi_no: String,
        state_code: String,
        purpose_code: String, offCd: String
    ) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.validateRcNumberChassi(reg_number, chassi_no, state_code, purpose_code, offCd)
                .toString()
        )
        val res = repository.getValidateregandchasino(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "validateregandchasino",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.e("Rto Response", decryptedString)
                    val gson = GsonBuilder().create()
                    try {
                        val res = gson.fromJson(
                            decryptedString,
                            ValidateChassiRes::class.java
                        )
                        if (res.apiMessage.statusCode == 200) {
                            validateRcNumber.postValue("200")
                        } else {
                            if (!res.apiMessage.message.isNullOrBlank()) {
                                validateRcNumberError.postValue(res.apiMessage.developerMessage.toString())
                            } else {
                                validateRcNumberError.postValue("Service temporarily unavailable, Please try again later.")
                            }

                        }

                    } catch (e: Exception) {
                        e.printStackTrace()
                        validateRcNumberError.postValue("Service temporarily unavailable, Please try again later.")

                    }

                } catch (e: java.lang.Exception) {
                    Log.d("validateRcNumber++", e.localizedMessage)
                    validateRcNumberError.postValue("Service temporarily unavailable, Please try again later.")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    VAHAN_SERVICE,
                    "validateregandchasino",
                    SessionTimeOut,
                    SessionTimeOutMessage
                )
                validateRcNumberError.postValue(t?.message)
            }
        })
    }

    //API Request to get form data
    fun getFormDetails(
        context: Context,
        state_code: String,
        offCd: String,
        applnNo: String,
        regn_no: String
    ) {

        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.requestPreFillForms(regn_no, state_code, offCd, applnNo).toString()
        )

        val request = repository.getFormsDetails(requestBody, currentTime)

        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {

                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getprefilledforms",
                        response.code().toString(),
                        response.message().toString()
                    )

                    val res = response?.body()
                    val decryptedString: String =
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
                    //  Log.d("validateRcNumber", decryptedString)

                    val gson = GsonBuilder().create()
                    try {
                        val res = gson.fromJson(
                            decryptedString,
                            FormDetailsSuccessModel::class.java
                        )
                        if (response.isSuccessful && response.code() == 200) {
                            getFormDataSuccessModel.postValue(res)
                        } else if (res.errorcode.equals("400")) {
                            getFormDataErrorModel.postValue(res.errorDesc.toString())
                        } else {
                            getFormDataErrorModel.postValue("Service temporarily unavailable, Please try again later.")

                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                        getFormDataErrorModel.postValue("Service temporarily unavailable, Please try again later.")

                    }

                } catch (e: java.lang.Exception) {
                    Log.d("validateRcNumber++", e.localizedMessage)
                    getFormDataErrorModel.postValue("Service temporarily unavailable, Please try again later.")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getprefilledforms",
                    SessionTimeOut, SessionTimeOutMessage
                )

                getFormDataErrorModel.postValue("Error")
            }
        })
    }

    // get the beforepayment data -->
    fun getBeforePayment(context: Context, applnNo: String) {

        val currentTime: String = System.currentTimeMillis().toString()

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getAppliResp(applnNo)
                .toString()
        )

        val request = repository.requestForBefoPayment(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                if (response.isSuccessful && response.code() == 200) {
                    try {
                        ApiMonitorLog.SaveAPIMonitoringLogs(
                            context,
                            VAHAN_SERVICE,
                            "getdatafrofinlsubmit",
                            response.code().toString(),
                            response.message().toString()
                        )

                        val res = response?.body()
                        val decryptedString: String =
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

                        val gson = GsonBuilder().create()
                        try {
                            val res: RequireDataForBePaymet = gson.fromJson(
                                decryptedString,
                                RequireDataForBePaymet::class.java
                            )
                            getBeforeLiveData.postValue(res)
                        } catch (e: Exception) {
                            getBeforeLiveDataError.postValue("Error")

                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                } else {
                    getBeforeLiveDataError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getdatafrofinlsubmit",
                    SessionTimeOut, SessionTimeOutMessage
                )

                getBeforeLiveDataError.postValue("Error")
            }

        })
    }

    //get state code Service --
    fun doStateCode(context: Context, rc: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getStateCode(rc)
                .toString()
        )
        val request = repository.getStateCode(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getstate_cdOffcd",
                        response.code().toString(),
                        response.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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

                    val gson = GsonBuilder().create()
                    try {
                        if (response.isSuccessful && response.code() == 200) {
                            val json = JSONObject(decryptedString)
                            Log.d("State Off", decryptedString)
                            if (json.has("errorDesc")) {
                                getStateCodeError.postValue(json.getString("errorDesc"))
                            }else if(json.has("statusDesc")){
                                getStateCodeError.postValue(json.getString("statusDesc"))
                            } else {
                                val res = gson.fromJson(decryptedString, GetStateCode::class.java)
                                getStateCode.postValue(res)
                            }
                        } else if (response.code() == 400) {
                            val res = gson.fromJson(decryptedString, GetStateCode::class.java)
                            getStateCodeError.postValue(res.errorDesc.toString())
                        }
                    } catch (e: Exception) {
                        Log.e("Print ---", "22")

                        getStateCodeError.postValue("Error")

                    }
                } catch (e: Exception) {
                    getStateCodeError.postValue("Error")
                }
            }


            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                getStateCodeError.postValue("Error")
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getstate_cdOffcd",
                    SessionTimeOut, SessionTimeOutMessage
                )

            }

        })
    }

    @SuppressLint("HardwareIds")
    fun getRcDetails(
        context: Context,
        rc: String,
        state_code: String,
        pcode: String,
        chassi_no: String
    ) {
        val currentTime: String = System.currentTimeMillis().toString()
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        val UserSessionManager = UserSessionManager(context)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getRcResNew(
                rc,
                state_code,
                UserSessionManager.getID(),
                mId,
                UserSessionManager.getMobileNo(),
                UserSessionManager.getCitizenToken(),
                chassi_no,
                pcode
            ).toString()
        )
        val response = repository.getRcValues(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "ownerinformationforinsurancepuccpermit",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    if (response?.code() == 200) {
                        val jsonObject = JSONObject(decryptedString)
                        val jObj = jsonObject.getJSONObject("apiMessage")
                        if (jObj.getInt("statusCode") == 400) {
                            rcListError1.postValue(jObj.getString("developerMessage").toString())
                        } else {
                            val resultJson = jsonObject.getJSONObject("data")
                            val gson = GsonBuilder().create()
                            val res1: OwnerDetailPuccPermit = gson.fromJson(
                                resultJson.toString(),
                                OwnerDetailPuccPermit::class.java
                            )
                            rclist1.postValue(res1)
                        }
                    } else if (response?.code() == 400) {
                        val jsonObject = JSONObject(decryptedString)
                        val jObj = jsonObject.getJSONObject("apiMessage")

                        if (jObj.has("developerMessage")) {
                            rcListError1.postValue(jObj.getString("developerMessage").toString())
                        } else {
                            rcListError1.postValue("error")
                        }
                    } else {
                        val gson = GsonBuilder().create()
                        val res1: OwnerDetailPuccPermit =
                            gson.fromJson(decryptedString, OwnerDetailPuccPermit::class.java)
                        rclist1.postValue(res1)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    rcListError1.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    VAHAN_SERVICE,
                    "ownerinformationforinsurancepuccpermit",
                    SessionTimeOut,
                    "Connection time out"
                )
                rcListError1.postValue(t?.message)
            }
        })
    }


    // vahan checkhold --
    fun checkHold(context: Context, application: String, state_code: String) {

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getCheckPost(application, state_code)
                .toString()
        )
        val response = repository.checkHold(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {

                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "checkhold",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    checkPostRes.postValue("Success")

                } catch (e: Exception) {
                    e.printStackTrace()
                    checkPostResError.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {

                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "checkhold",
                    SessionTimeOut, SessionTimeOutMessage
                )
                checkPostResError.postValue("error")

            }
        })
    }

    @SuppressLint("HardwareIds")
    fun getRcDetailsApplStatus(
        context: Context,
        rc: String,
        state_code: String,
        chassi_no: String,
        pur_code: String
    ) {
        val currentTime: String = System.currentTimeMillis().toString()
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        val UserSessionManager = UserSessionManager(context)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getRcRes(
                rc,
                state_code,
                UserSessionManager.getID(),
                mId,
                UserSessionManager.getMobileNo(),
                UserSessionManager.getCitizenToken(),
                chassi_no,
                pur_code
            ).toString()
        )
        val response = repository.getRcValues(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "ownerinformationforinsurancepuccpermit",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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

                    val gson = GsonBuilder().create()
                    val jsonObject = JSONObject(decryptedString)
                    val jObject = jsonObject.getJSONObject("data")
                    val res1: OwnerDetailPuccPermit =
                        gson.fromJson(jObject.toString(), OwnerDetailPuccPermit::class.java)
                    rclist2.postValue(res1)
                } catch (e: Exception) {
                    e.printStackTrace()
                    rclistError2.postValue("error")

                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {

                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "ownerinformationforinsurancepuccpermit",
                    SessionTimeOut, SessionTimeOutMessage
                )
                rclistError2.postValue(t?.message)

            }
        })
    }


    fun getBeforePaymentAppStatus(context: Context, applnNo: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getAppliResp(applnNo)
                .toString()
        )

        val request = repository.requestForBefoPayment(requestBody, currentTime)
        request.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    VAHAN_SERVICE,
                    "getdatafrofinlsubmit",
                    response?.code().toString(),
                    response?.message().toString()
                )

                if (response.isSuccessful && response.code() == 200) {
                    try {
                        val res = response?.body()
                        val decryptedString: String =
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

                        val gson = GsonBuilder().create()
                        try {
                            val res: RequireDataForBePaymet = gson.fromJson(
                                decryptedString,
                                RequireDataForBePaymet::class.java
                            )
                            getBeforeLiveData1.postValue(res)
                        } catch (e: Exception) {
                            getBeforeLiveData1Error.postValue("Error")

                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                } else {
                    getBeforeLiveDataError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getdatafrofinlsubmit",
                    SessionTimeOut, SessionTimeOutMessage
                )

                getBeforeLiveDataError.postValue("Error")
            }

        })
    }

    fun getValidateAddhaar(context: Context, request: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        Log.d("Validate Aadhar Rc", request)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), request
        )
        val response = repository.validateAadhaar(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "validateaadhaardatabyregno",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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

                    if (decryptedString.equals("true", true)) {
                        valAadhaarStatus.postValue(true)
                    } else {
                        valAadhaarStatusError.postValue(decryptedString)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    valAadhaarStatusError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "validateaadhaardatabyregno",
                    SessionTimeOut, SessionTimeOutMessage
                )
                valAadhaarStatusError.postValue("Error")
            }
        })
    }

    //beforePayment methord for Miscellaneous Payment -- >
    fun getBeforePaymentString(context: Context, param: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        Log.d("Before Payment Req", param)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            param
        )
        val res = repository.getBeforPaymentUrl(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "beforepayment",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("BeforePayment", decryptedString)

                    val jsonObject = JSONObject(decryptedString)
                    if (jsonObject.has("returnUrl")) {
                        val gson = Gson()
                        val mPaymentBeforeUrlResponse: PaymentBeforeUrlResponse =
                            gson.fromJson(
                                decryptedString.toString(),
                                PaymentBeforeUrlResponse::class.java
                            )

                        PaymentBeforeLiveData.postValue(mPaymentBeforeUrlResponse)
                    } else {
                        if (jsonObject.has("errorDesc")) {
                            PaymentBeforeLiveDataError.postValue(jsonObject.getString("errorDesc"))

                        } else {
                            PaymentBeforeLiveDataError.postValue("Error")
                        }
                    }
                } catch (e: Exception) {
                    PaymentBeforeLiveDataError.postValue("Error")
                    Log.e("BeforePayment_ERROR", e.stackTrace.toString())
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "beforepayment",
                    SessionTimeOut, SessionTimeOutMessage
                )
                PaymentBeforeLiveDataError.postValue(t?.toString())
            }
        })
    }

    //get esign String -
    fun eSignStringURL(param: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            param
        )
        val res = repository.eSign(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("E-Sign Res", decryptedString)
                    val mPaymentBeforeUrlResponse: esignModel =
                        gson.fromJson(
                            decryptedString.toString(),
                            esignModel::class.java
                        )

                    esignModelLiveData.postValue(mPaymentBeforeUrlResponse)

                } catch (e: Exception) {
                    esignModelLiveDataError.postValue("Error")
                    //    Log.e("BeforePayment_ERROR", e.stackTrace.toString())
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                esignModelLiveDataError.postValue(t?.toString())
            }
        })
    }

    //download Noc certificate -
    fun downloadNocCertificate(
        context: Context,
        application_no: String,
        noc: DownloadNocHomeScreen
    ) {
        val request = JSONObject()
        request.put("applNo", application_no)

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            request.toString()
        )
        val res = repository.downloadNoc(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            @RequiresApi(Build.VERSION_CODES.O)
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getNOCCertificate",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    val nodownload: NocDownload =
                        gson.fromJson(
                            decryptedString.toString(),
                            NocDownload::class.java
                        )

                    if (nodownload.apiMessage?.statusCode == 200 && !DashUtils.is_Null(nodownload.data)) {

                        val data1: ByteArray = Base64.getDecoder().decode(nodownload.data)
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            val application = application_no
                            if (writeResponseBodyToDiskNocCertificate(data1, application, noc)) {
                                NocDownloadLiveData.postValue(application.toString())
                            }
                        } else {
                            TODO("VERSION.SDK_INT < O")
                        }
                    } else {
                        NocDownloadLiveDataError.postValue(nodownload.apiMessage?.developerMessage.toString())
                    }
                } catch (e: Exception) {
                    NocDownloadLiveDataError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getNOCCertificate",
                    SessionTimeOut, SessionTimeOutMessage
                )
                NocDownloadLiveDataError.postValue("Error")
            }
        })
    }


    private fun writeResponseBodyToDiskNocCertificate(
        body: ByteArray,
        rc_no: String,
        duplicateFitnessCertificateDownload: DownloadNocHomeScreen
    ): Boolean {
        try {
            var timeStap = System.currentTimeMillis()
            val fileName = "fitness_pdf_file.pdf"

            val filesDir = duplicateFitnessCertificateDownload.filesDir
            val pdfFile = File(filesDir, fileName)
            //   Log.e("filepath",filesDir.path.toString())

            if (pdfFile.exists()) {
                pdfFile.delete()
            }
            writeToFile(body, pdfFile)
        } catch (e: IOException) {
            return false
        }
        return true
    }


    private fun writeToFile(toString: ByteArray, futureStudioIconFile: File) {
        var bos: BufferedOutputStream? = null
        try {
            val fos = FileOutputStream(futureStudioIconFile)
            bos = BufferedOutputStream(fos)
            bos.write(toString)
        } finally {
            if (bos != null) {
                try {
                    bos.flush()
                    bos.close()
                } catch (e: java.lang.Exception) {
                }
            }
        }
    }

    //get class and decription --
    fun getClassDecription(context: Context, rc: String, state_code: String) {
        val jsonObject = JSONObject()
        jsonObject.put("regnNo", rc)
        jsonObject.put("stateCode", state_code)

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody =
            RequestBody.create("application/json".toMediaTypeOrNull(), jsonObject.toString())
        val response = repository.getclassDes(requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "ownerinformationforinsurancepuccpermit",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res = response?.body()
                    val decryptedString: String =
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
                    if (response?.code() == 200) {
                        val jsonObject = JSONObject(decryptedString)
                        if (jsonObject.has("errorDesc")) {
                            rclistvhError1.postValue(jsonObject.getString("errorDesc").toString())
                        } else {
                            Log.e("test", "test21")
                            try {
                                val gson = GsonBuilder().create()
                                val res1: Vhclass =
                                    gson.fromJson(decryptedString, Vhclass::class.java)
                                rclistvh.postValue(res1)
                            } catch (e: JsonSyntaxException) {
                                val jsonObject: JSONObject = jsonObject.getJSONObject("apiMessage")
                                if (jsonObject.has("developerMessage")) {
                                    rclistvhError1.postValue(
                                        jsonObject.getString("developerMessage").toString()
                                    )
                                }
                            }
                        }

                    } else if (response?.code() == 400) {
                        val jsonObject = JSONObject(decryptedString)
                        Log.e("test", "test1")
                        if (jsonObject.has("errorDesc")) {
                            rclistvhError1.postValue(jsonObject.getString("errorDesc").toString())
                        } else {
                            rclistvhError1.postValue("error")
                        }
                    } else {
                        Log.e("test", "test2")
                        try {
                            val gson = GsonBuilder().create()
                            val res1: Vhclass = gson.fromJson(decryptedString, Vhclass::class.java)
                            rclistvh.postValue(res1)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }

                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    rclistvhError1.postValue("error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context,
                    VAHAN_SERVICE,
                    "ownerinformationforinsurancepuccpermit",
                    SessionTimeOut,
                    "Connection time out"
                )
                rclistvhError1.postValue(t?.message)
            }
        })
    }

    fun vahanUserVerifyRequest(context: Context, generateOtp: GenerateUserVerify) {
        val currentTime: String = System.currentTimeMillis().toString()
        val gson = Gson()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            gson.toJson(generateOtp).toString()
        )
        Log.d("Generate OTP", gson.toJson(generateOtp).toString())
        val res = repository.vahanGenerateOtp(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("Generate Otp", decryptedString)
                    val gson = Gson()
                    val mvahanOnlineCheck: Vahangenotp =
                        gson.fromJson(
                            decryptedString.toString(),
                            Vahangenotp::class.java
                        )

                    vahanotpstatus.postValue(mvahanOnlineCheck)
                } catch (e: Exception) {
                    vahanotpstatusError.postValue("error")
                    e.printStackTrace()
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "fillvmonlineservicechecksdata", SessionTimeOut,
                    SessionTimeOutMessage
                )

                vahanOnlineLiveDataError.postValue("Internet Issue")
            }

        })
    }

    fun vahanVerifyOtp(
        context: Context,
        mobile_no: String,
        rc_number: String,
        state: String,
        type: String,
        purposeCode: String,
        otp: String,
        tran_no: String,
        userId: String,
        chassiNo: String
    ) {
        val purlist = ArrayList<String>()
        purlist.add(purposeCode)
        val ekyc = eKycRequest(
            "", type, chassiNo, "no", "", mobile_no, otp, true, purlist,
            rc_number, state, tran_no, userId, ""
        )

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            UtilityUserAccout.eKycRequest(ekyc).toString()
        )
        Log.d("Verfiy OTP", UtilityUserAccout.eKycRequest(ekyc).toString())
        val res = repository.vahanVerifyOtp(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    val decryptedString = DecryptedUtils.getDecResult(currentTime, res!!.data!!)
                    val jObject = JSONObject(decryptedString)
                    if (jObject.has("apiMessage")) {
                        val resObj: JSONObject = jObject.getJSONObject("apiMessage")
                        if (resObj.getInt("statusCode") == 200) {
                            val developerMessage: String = resObj.getString("developerMessage")
                            vahanOtpVerResult.postValue(developerMessage)
                        } else {
                            val developerMessage: String = resObj.getString("developerMessage")
                            vahanOtpVerResultError.postValue(developerMessage)

                        }
                    }

                } catch (ERROR: Exception) {
                    //  ekycVerifyResError.postValue("error")
                    vahanOtpVerResultError.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "verifyOtp", SessionTimeOut,
                    SessionTimeOutMessage
                )
                vahanOtpVerResultError.postValue("Error")

            }
        })
    }


    fun vahanResendOtp(context: Context, generateOtp: GenerateUserVerify) {
        val currentTime: String = System.currentTimeMillis().toString()
        val gson = Gson()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            gson.toJson(generateOtp).toString()
        )
        val res = repository.vahanGenerateOtp(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("Generate Otp", decryptedString)
                    val gson = Gson()
                    val mvahanOnlineCheck: Vahangenotp =
                        gson.fromJson(
                            decryptedString.toString(),
                            Vahangenotp::class.java
                        )

                    vahanReSendOTPstatus.postValue(mvahanOnlineCheck)
                } catch (e: Exception) {
                    vahanReSendOTPstatusError.postValue("error")
                    e.printStackTrace()
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "fillvmonlineservicechecksdata", SessionTimeOut,
                    SessionTimeOutMessage
                )

                vahanReSendOTPstatusError.postValue("Internet Issue")
            }

        })
    }


    fun checkAadorMobiV1(
        context: Context,
        statecode: String,
        purposeCode: String,
        offCode: String
    ) {
        val currentTime = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.aadhaarReq(statecode, purposeCode, offCode).toString()
        )

        val res = repository.getAadMobCheckV1(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    val res = response?.body()
                    val decryptedString: String =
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
                    val mvahanOnlineCheck: AadhaarMobModle =
                        gson.fromJson(
                            decryptedString.toString(),
                            AadhaarMobModle::class.java
                        )
                    aadharMobCheck.postValue(mvahanOnlineCheck)
                } catch (e: Exception) {
                    Log.d("Exception", e.localizedMessage!!)
                    aadharMobCheckDataError.postValue("error")
                    e.printStackTrace()
                }

            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "fillvmonlineservicechecksdata", SessionTimeOut,
                    SessionTimeOutMessage
                )

                aadharMobCheckDataError.postValue("Internet Issue")
            }

        })
    }

    //Permit custom methord-->
    fun getcheckStateCostPermit(
        context: Context,
        state_code: String,
        regn_no: String,
        purCd: String
    ) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.stReqPermitCoust(state_code, regn_no, purCd).toString()
        )
        val res = repository.checkStateCoustomPermit(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    //  ApiMonitorLog.SaveAPIMonitoringLogs(context,VAHAN_SERVICE,"fillvmonlineconfigurationdata",response?.code().toString(),response?.message().toString())
                    val res = response?.body()
                    val decryptedString: String =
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
                    val mStateCostForDms: StateCostForDms =
                        gson.fromJson(
                            decryptedString.toString(),
                            StateCostForDms::class.java
                        )

                    getstateCostLiveData.postValue(mStateCostForDms)
                } catch (ERROR: Exception) {
                    getstateCostLiveDataError.postValue("error")
                    Log.d("FinalRequest-ERROR", ERROR.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "fillvmonlineconfigurationdata",
                    SessionTimeOut, SessionTimeOutMessage
                )
                getstateCostLiveDataError.postValue(t?.toString())
            }
        })
    }

    /*
        For Fitness Re-Appointment
     */
    fun getAppointmentDetailsForReschedule(context: Context, appointmentNo: String) {
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.getAppliResp(appointmentNo).toString()
        )
        val res = repository.getAppointmentDetails(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "getallowedservicesbyregnno",
                        response?.code().toString(),
                        response?.message().toString()
                    )
                    val res1 = response?.body()
                    val decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res1?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res1?.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }
                    Log.d("Reschedule Appointment", decryptedString)
                    val gson = Gson()
                    val responseModal: FitnessRescheduleAppointmentSuccessModal =
                        gson.fromJson(
                            decryptedString.toString(),
                            FitnessRescheduleAppointmentSuccessModal::class.java
                        )
                    fitnessRescheduleAppointmentSuccess.postValue(responseModal)

                } catch (e: java.lang.Exception) {
                    Log.d("getEgblity-ERROR", e.localizedMessage)
                    fitnessRescheduleAppointmentError.postValue("ERROR")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                disLiveData_Error.postValue(t?.message)
            }
        })
    }

    fun getSlotListForAppointmentDetails(context: Context, requestBody: SlotAppointmentRequest) {

        val gson = Gson()
        val requestParam = gson.toJson(requestBody)
        Log.d("Req", requestParam.toString())
        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody1: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(), requestParam
        )
        val response = repository.getAppointmentSlot(requestBody1, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {
                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("SlotAppointment", decryptedString)
                    val gson1 = Gson()
                    val mSlotAppointmentByDateResponse: SlotAppointmentByDateResponse =
                        gson1.fromJson(
                            decryptedString.toString(),
                            SlotAppointmentByDateResponse::class.java
                        )

                    slotAppointmentByDate.postValue(mSlotAppointmentByDateResponse)

                } catch (e: Exception) {
                    slotAppointmentByDateError.postValue("Error")
                    Log.d("SlotAppointmentError", e.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "getavailabledataforbookappt",
                    SessionTimeOut, SessionTimeOutMessage
                )
                slotAppointmentByDateError.postValue("Network Issue")
            }
        })
    }

    fun saveRescheduleFitnessSlotBooking(context: Context, request: JSONArray) {
        val currentTime: String = System.currentTimeMillis().toString()
        Log.d("Req", request.toString())
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            request.toString()
        )
        val req = repository.insertRescheduleAppointment(requestBody, currentTime)

        req.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                try {
                    ApiMonitorLog.SaveAPIMonitoringLogs(
                        context,
                        VAHAN_SERVICE,
                        "savebookapptdetails",
                        response?.code().toString(),
                        response?.message().toString()
                    )

                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("saveFitnessSlotBooking", decryptedString)
                    val gson = Gson()
                    val mSaveSlotBookingModel: SaveSlotBookingModel =
                        gson.fromJson(decryptedString.toString(), SaveSlotBookingModel::class.java)

                    slotBookingSuccessResponse.postValue(mSaveSlotBookingModel)

                } catch (e: Exception) {
                    Log.d("saveSlotBookingError", e.localizedMessage)
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                ApiMonitorLog.SaveAPIMonitoringLogs(
                    context, VAHAN_SERVICE, "savebookapptdetails",
                    SessionTimeOut, SessionTimeOutMessage
                )
                slotBookingErrorResponse.postValue("Error")
            }

        })
    }

    //Get Taluka for AP State
    fun getTalukaForAp(context: Context, purCd: String, regNo: String, stateCode: String) {

        val currentTime: String = System.currentTimeMillis().toString()
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.reqForTaluka(purCd, regNo, stateCode).toString()
        )
        val res = repository.getTaluka(requestBody, currentTime)
        res.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>?,
                response: Response<SecurityModle>?
            ) {
                try {

                    val res = response?.body()
                    val decryptedString: String =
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
                    Log.d("Taluka", decryptedString)
                    val jsonObject = JSONObject(decryptedString)
                    if (jsonObject.has("errorDesc")) {
                        talukaResponseFail.postValue(jsonObject.getString("errorDesc"))
                    } else {
                        val gson = Gson()
                        val talukaModal: TalukaMainResponseModal =
                            gson.fromJson(
                                decryptedString.toString(),
                                TalukaMainResponseModal::class.java
                            )

                        talukaResponseSucess.postValue(talukaModal)
                    }
                } catch (e: Exception) {
                    talukaResponseFail.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SecurityModle>?, t: Throwable?) {
                talukaResponseFail.postValue(t?.toString())
            }
        })
    }


}
