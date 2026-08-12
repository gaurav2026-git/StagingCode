package com.nic.mparivahan.VahanServices.VahanViewModel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.GsonBuilder
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.VahanServices.DRcModle.DReasonResponse
import com.nic.mparivahan.VahanServices.DRcModle.dulicateRcResponseModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptDetailsModle
import com.nic.mparivahan.VahanServices.HPTModel.HTPModel.HptTerResponse
import com.nic.mparivahan.VahanServices.VahanModel.*
import com.nic.mparivahan.VahanServices.VahanPaymentModel.PaymentBeforeUrlResponse
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProStagingRespository
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import okhttp3.MediaType
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class VahanProStagViewModle constructor(private val repository: VahanProStagingRespository) :
    ViewModel() {

    val StateMaster = MutableLiveData<VahanStateModle>()
    val StateMaster_Error = MutableLiveData<String>()
    val disLiveData_Error = MutableLiveData<String>()
    val change_of_Address = MutableLiveData<ChaangeOfAddressStatus>()
    val change_of_Address_Error = MutableLiveData<String>()
    val kyc = MutableLiveData<Aadarkyc.Response>()
    val getNocDetails = MutableLiveData<NocReasonModle>()
    val getNocDetailsError = MutableLiveData<String>()

    val validateRcNumber = MutableLiveData<String>()
    val validateRcNumberError = MutableLiveData<String>()


/*    fun getEgblity(rc_number: String) {
        val res = repository.getallowedservices(rc_number)
        res.enqueue(object : Callback<EgblityStatus> {
            override fun onResponse(
                call: Call<EgblityStatus>?,
                response: Response<EgblityStatus>?
            ) {
                try {
                    getEgblityLiveData.postValue(response?.body()!!)

                } catch (e: Exception) {
                    getEgblityLiveDataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<EgblityStatus>?, t: Throwable?) {
                getEgblityLiveDataError.postValue(t?.toString())
            }
        })
    }*/


/*
    fun getdist(state_code: String) {
        val res = repository.getdistict(state_code)
        res.enqueue(object : Callback<DistictModle> {
            override fun onResponse(call: Call<DistictModle>?, response: Response<DistictModle>?) {
                disLiveData.postValue(response?.body()!!)
            }

            override fun onFailure(call: Call<DistictModle>?, t: Throwable?) {
                disLiveData_Error.postValue(t?.toString())
            }
        })
    }
*/


/*
    fun getdist_perm(state_code: String) {
        val res = repository.getdistict(state_code)
        res.enqueue(object : Callback<DistictModle> {
            override fun onResponse(call: Call<DistictModle>?, response: Response<DistictModle>?) {
                disLiveData_per.postValue(response?.body()!!)
            }

            override fun onFailure(call: Call<DistictModle>?, t: Throwable?) {
                disLiveData_per_Error.postValue(t?.toString())
            }
        })
    }
*/




/*
    fun SendRequestForCoA(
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
        Log.e("requestBody", requestBody.toString())
        val res = repository.sendChangeOfAddress(requestBody)
        res.enqueue(object : Callback<ChaangeOfAddressStatus> {
            override fun onResponse(
                call: Call<ChaangeOfAddressStatus>?,
                response: Response<ChaangeOfAddressStatus>?
            ) {
                try {
                    change_of_Address.postValue(response?.body()!!)

                } catch (ERROR: Exception) {
                    change_of_Address_Error.postValue("error")

                }
            }

            override fun onFailure(call: Call<ChaangeOfAddressStatus>?, t: Throwable?) {
                change_of_Address_Error.postValue(t?.toString())
            }
        })
    }
*/


/*
    fun getfeesdetails(param: String, state_code: String, purCode: String) {
        val res = repository.getFeesDetails(param, state_code, purCode)
        res.enqueue(object : Callback<FeesModle> {
            override fun onResponse(call: Call<FeesModle>?, response: Response<FeesModle>?) {
                try {
                    feesModleLiveData.postValue(response?.body()!!)

                } catch (e: Exception) {
                    feesModleLiveData_Error.postValue("Eroor")

                }
            }

            override fun onFailure(call: Call<FeesModle>?, t: Throwable?) {
                feesModleLiveData_Error.postValue(t?.toString())
            }
        })
    }
*/


    // get before Payment  --->
/*
    fun getBeforePaymentUrl(param: BeforePaymentRequest) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.jsonRequestForBeforPayment(param)
        )
        Log.e("Issue of duplicate -->", VUtility.jsonRequestForBeforPayment(param).toString())

        val res = repository.getBeforPaymentUrl(requestBody)
        res.enqueue(object : Callback<PaymentBeforeUrlResponse> {
            override fun onResponse(
                call: Call<PaymentBeforeUrlResponse>?,
                response: Response<PaymentBeforeUrlResponse>?
            ) {
                try {
                    PaymentBeforeLiveData.postValue(response?.body()!!)

                } catch (e: Exception) {
                    PaymentBeforeLiveDataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<PaymentBeforeUrlResponse>?, t: Throwable?) {
                PaymentBeforeLiveDataError.postValue(t?.toString())
            }
        })
    }
*/


//// HPT--->
//        fun sendRequestForHpa(hpt_request: HPTRequestParamModle)
//        {
//            val requestBody: RequestBody = RequestBody.create(
         //   "application/json".toMediaTypeOrNull(), VUtility.requestParamForHPT(fncr_add1,fncr_add2,fncr_add3,dis_code,fncr_name,fncr_pincode,fncr_state,from_dt,op_dt,state_cd,regn_no).toString())
//            Log.e("Hpa requestBody - > ", HpaUtils.requestParamForHPA(fncr_add1,fncr_add2,fncr_add3,dis_code,fncr_name,fncr_pincode,fncr_state,from_dt,op_dt,state_cd,regn_no).toString())
//            val res = repository.requestHptService(requestBody)
////            res.enqueue(object : Callback<ChaangeOfAddressStatus>
////            {
////                override fun onResponse(call: Call<ChaangeOfAddressStatus>?, response: Response<ChaangeOfAddressStatus>?)
////                {
////                    try {
////                     //   change_of_Address.postValue(response?.body()!!)
////
////                    }
////                    catch (ERROR: Exception)
////                    {
////                        change_of_Address_Error.postValue("error")
////
////                    }
////                }
////
////                override fun onFailure(call: Call<ChaangeOfAddressStatus>?, t: Throwable?)
////                {
////                    change_of_Address_Error.postValue(t?.toString())
////                }
////            })
//        }


    // get the hpt details -- >
/*    fun getHptDetails(rc_number: String) {
        val res = repository.gethptDetails(rc_number)
        res.enqueue(object : Callback<HptDetailsModle> {
            override fun onResponse(
                call: Call<HptDetailsModle>?,
                response: Response<HptDetailsModle>?
            ) {
                try {
                    htpDetailsForLiveData.postValue(response?.body()!!)

                } catch (e: Exception) {
                    htpDetailsForLiveDataError.postValue("Eroor")

                }
            }

            override fun onFailure(call: Call<HptDetailsModle>?, t: Throwable?) {
                htpDetailsForLiveDataError.postValue(t?.toString())
            }
        })
    }*/


    //Request for htp -- >
/*
    fun sendRequestForhtp(hpt_request: HPTRequestParamModle) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.requestParamForHPT(hpt_request).toString()
        )
        val res = repository.requestHptService(requestBody)
        res.enqueue(object : Callback<HptTerResponse> {
            override fun onResponse(
                call: Call<HptTerResponse>?,
                response: Response<HptTerResponse>?
            ) {
                try {
                    htpResLiveData.postValue(response?.body()!!)

                } catch (e: Exception) {
                    htpResLiveDataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<HptTerResponse>?, t: Throwable?) {
                htpResLiveDataError.postValue(t?.toString())
            }
        })
    }
*/


    //get the reson for duplicate Rc -- >
/*    fun getResonForDuplicate(purCode: String) {
        val res = repository.getReson(purCode)
        res.enqueue(object : Callback<DReasonResponse> {
            override fun onResponse(
                call: Call<DReasonResponse>?,
                response: Response<DReasonResponse>?
            ) {
                try {
                    duplicateRcLiveData.postValue(response?.body()!!)
                } catch (e: Exception) {
                    duplicateRcLiveDataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<DReasonResponse>?, t: Throwable?) {
                duplicateRcLiveDataError.postValue(t?.toString())
            }
        })
    }*/


    // request for issue of duplicate Rc -- >

/*    fun sendRequestForIssueOfDuplicateRc(duplicate_Rc_request: duprcDtoRequestModle) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.requestParamforDulicateRc(duplicate_Rc_request).toString()
        )
        val res = repository.requestForduplicateRc(requestBody)
        res.enqueue(object : Callback<dulicateRcResponseModle> {
            override fun onResponse(
                call: Call<dulicateRcResponseModle>?,
                response: Response<dulicateRcResponseModle>?
            ) {
                try {
                    duplicateRcSubmitLiveData.postValue(response?.body()!!)

                } catch (e: Exception) {
                    duplicateRcSubmitLiveDataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<dulicateRcResponseModle>?, t: Throwable?) {
                duplicateRcSubmitLiveDataError.postValue(t?.toString())
            }
        })
    }*/


/*    fun getSlotAppointmentDetailsByDate(requestBody: SlotAppointmentRequest) {
        val response = repository.getSlotAppointmentAccDate(requestBody)

        response.enqueue(object : Callback<SlotAppointmentByDateResponse> {
            override fun onResponse(
                call: Call<SlotAppointmentByDateResponse>?,
                response: Response<SlotAppointmentByDateResponse>?
            ) {
                if (response?.code() == 200) {
                    try {
                        slotAppointmentByDate.postValue(response.body()!!)
                    } catch (error: Exception) {
                        error.printStackTrace()
                    }
                } else {
                    val gson = GsonBuilder().create()

                    try {
                        val mError = gson.fromJson(
                            response!!.errorBody()!!.string(),
                            SlotAppointmentErrorModel::class.java
                        )
                        slotAppointmentByDateError.postValue(mError.errorDesc)
                    } catch (e: IOException) {
                        e.printStackTrace()
                    }
                }
            }

            override fun onFailure(call: Call<SlotAppointmentByDateResponse>?, t: Throwable?) {
                slotAppointmentByDateError.postValue("Network Issue")

            }
        })
    }*/

/*    fun getCounterIdForSlotAppointment(purCode: String, stateCode: String, offCd: String) {
        val req = repository.getCounterIdForSlotAppointment(purCode, stateCode, offCd)
        req.enqueue(object : Callback<SlotCounterResponseDetails> {
            override fun onResponse(
                call: Call<SlotCounterResponseDetails>,
                response: Response<SlotCounterResponseDetails>
            ) {
                if (response.code() == 200)
                    slotCounterIdData.postValue(response.body()!!)
                else
                    slotCounterIdError.postValue("Error")
            }

            override fun onFailure(call: Call<SlotCounterResponseDetails>, t: Throwable) {
                slotCounterIdError.postValue("Error")
            }
        })
    }*/

/*    fun checkPaymentStatusForSlot(applnNo: String, purCd: String) {
        val request = repository.checkPaymentStatusForSlot(applnNo, purCd)
        request.enqueue(object : Callback<SlotPaymaentStatusResponse> {
            override fun onResponse(
                call: Call<SlotPaymaentStatusResponse>,
                response: Response<SlotPaymaentStatusResponse>
            ) {
                if (response.code() == 200) {
                    checkSlotPaymentStatus.postValue(response.body())
                } else {
                    errorSlotPaymentStatus.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SlotPaymaentStatusResponse>, t: Throwable) {
                errorSlotPaymentStatus.postValue("Error")
            }

        })
    }*/


    /*fun saveSlotAppointment(request: JSONArray) {
        try {
            //val array = JSONArray()
            //array.put(request)

            val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
                request.toString()
            )
            val req = repository.saveSlotAppointment(requestBody)
            req.enqueue(object : Callback<SaveSlotBookingModel> {
                override fun onResponse(call: Call<SaveSlotBookingModel>, response: Response<SaveSlotBookingModel>) {
                    if (response.code() == 200) {
                        slotBookingSuccessResponse.postValue(response.body())
                    } else if (response.code() == 400) {
                        val gson = GsonBuilder().create()

                        try {
                            val mError = gson.fromJson(
                                response.errorBody()!!.string(),
                                SlotAppointmentErrorModel::class.java
                            )
                            slotBookingErrorResponse.postValue(mError.errorDesc)
                        } catch (e: IOException) {
                            e.printStackTrace()
                        }
                    }
                }

                override fun onFailure(call: Call<SaveSlotBookingModel>, t: Throwable) {
                    slotBookingErrorResponse.postValue("Error")
                }

            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }*/

    // Not used
/*    fun saveSlotBooking(request: JSONArray) {

        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            request.toString()
        )
        val req = repository.saveSlotAppointment(requestBody)

        req.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(
                call: Call<SecurityModle>,
                response: Response<SecurityModle>
            ) {
                if (response.code() == 200) {
                    slotBookingSuccessResponse.postValue(response.body())
                } else if (response.code() == 400) {
                    val gson = GsonBuilder().create()

                    try {
                        val mError = gson.fromJson(
                            response.errorBody()!!.string(),
                            SlotAppointmentErrorModel::class.java
                        )
                        slotBookingErrorResponse.postValue(mError.errorDesc)
                    } catch (e: IOException) {
                        e.printStackTrace()
                    }
                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable) {
                slotBookingErrorResponse.postValue("Error")
            }

        })
    }*/


    // Not used
/*    fun getAfterPayment(enc_string: String) {
        val res = repository.afterPayment(enc_string)
        res.enqueue(object : Callback<AfterPaymentResponse> {
            override fun onResponse(
                call: Call<AfterPaymentResponse>?,
                response: Response<AfterPaymentResponse>?
            ) {
                try {
                    PaymentAfterLiveData.postValue(response?.body()!!)

                } catch (e: Exception) {
                    PaymentAfterLiveDataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<AfterPaymentResponse>?, t: Throwable?) {
                PaymentAfterLiveDataError.postValue(t?.toString())
            }
        })
    }*/



    // owner details --

/*    fun getOwnerdetails(rc: String, state_code: String, pcode: String) {
        val res = repository.getOwnerDetails(rc, state_code, pcode)
        res.enqueue(object : Callback<VahanOwnerDetails> {
            override fun onResponse(
                call: Call<VahanOwnerDetails>?,
                response: Response<VahanOwnerDetails>?
            ) {
                try {
                    ownerDetails_Livedata.postValue(response?.body()!!)

                } catch (e: Exception) {
                    ownerDetails_LivedataError.postValue("Error")

                }
            }

            override fun onFailure(call: Call<VahanOwnerDetails>?, t: Throwable?) {
                ownerDetails_LivedataError.postValue(t?.toString())
            }
        })
    }*/

    //getNocReasonData
/*
    fun getNocResonForSpinner() {
        val res = repository.getNocReasonData()
        res.enqueue(object : Callback<NocReasonModle> {
            override fun onResponse(
                call: Call<NocReasonModle>?,
                response: Response<NocReasonModle>?
            ) {
                try {
                    getNocDetails.postValue(response?.body()!!)

                } catch (ERROR: Exception) {
                    getNocDetailsError.postValue("error")

                }
            }

            override fun onFailure(call: Call<NocReasonModle>?, t: Throwable?) {
                getNocDetailsError.postValue(t?.toString())
            }
        })
    }
*/

    //get the rto name -- >
/*
    fun getRtoName(state_code: String) {
        val res = repository.getRtoNameForNoc(state_code)
        res.enqueue(object : Callback<RtoNameModle> {
            override fun onResponse(call: Call<RtoNameModle>?, response: Response<RtoNameModle>?) {
                try {
                    getRtoNameLiveData.postValue(response?.body()!!)

                } catch (ERROR: Exception) {
                    getRtoNameError.postValue("error")

                }
            }

            override fun onFailure(call: Call<RtoNameModle>?, t: Throwable?) {
                getRtoNameError.postValue(t?.toString())
            }
        })
    }
*/

    //  submitRequestForNocDraft
/*    fun sendRequestForNocDraft(noc: NocDraftRequestParam) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.requestParamForNocDraft(noc).toString()
        )
        Log.e("NocRequest --> ", requestBody.toString())
        val res = repository.submitRequestForNocDraft(requestBody)
        res.enqueue(object : Callback<NocDraftResponse> {
            override fun onResponse(
                call: Call<NocDraftResponse>?,
                response: Response<NocDraftResponse>?
            ) {
                try {
                    nocdraftResponseLiveData.postValue(response?.body()!!)

                } catch (ERROR: Exception) {
                    nocdraftResponseLiveDataError.postValue("error")

                }
            }

            override fun onFailure(call: Call<NocDraftResponse>?, t: Throwable?) {
                nocdraftResponseLiveDataError.postValue(t?.toString())
            }
        })
    }*/

/*    fun checkPaymentForSlot(applnNo: String, purCd: String) {
        val request = repository.checkPaymentStatusForSlot(applnNo, purCd)
        request.enqueue(object : Callback<SlotPaymaentStatusResponse> {
            override fun onResponse(
                call: Call<SlotPaymaentStatusResponse>,
                response: Response<SlotPaymaentStatusResponse>
            ) {
                if (response.code() == 200) {
                    checkSlotPaymentStatus.postValue(response.body()!!)
                } else {
                    errorSlotPaymentStatus.postValue("Error")
                }
            }

            override fun onFailure(call: Call<SlotPaymaentStatusResponse>, t: Throwable) {
                errorSlotPaymentStatus.postValue("Error")
            }

        })
    }*/

    //get the document state coustomization status -- >
/*    fun getcheckStateCost(state_code: String) {
        val res = repository.checkStateCoustomization(state_code)
        res.enqueue(object : Callback<StateCostForDms> {
            override fun onResponse(
                call: Call<StateCostForDms>?,
                response: Response<StateCostForDms>?
            ) {
                try {
                    getstateCostLiveData.postValue(response?.body()!!)

                } catch (ERROR: Exception) {
                    getstateCostLiveDataError.postValue("error")

                }
            }

            override fun onFailure(call: Call<StateCostForDms>?, t: Throwable?) {
                getstateCostLiveDataError.postValue(t?.toString())
            }
        })
    }*/

    // submit request for final submit -->
/*    fun submitFinalRequest(finalSubmit: BeforePaymentRequest) {
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            VUtility.requestParamForfinalSubmit(finalSubmit).toString()
        )
        val res = repository.submitFinalRequest(requestBody)
        res.enqueue(object : Callback<FinalRequestSubmitResponse> {
            override fun onResponse(
                call: Call<FinalRequestSubmitResponse>?,
                response: Response<FinalRequestSubmitResponse>?
            ) {
                try {
                    FinalRequestSubmitResponseLivedata.postValue(response?.body()!!)
                } catch (ERROR: Exception) {
                    FinalRequestSubmitResponseLivedataError.postValue("error")
                }
            }

            override fun onFailure(call: Call<FinalRequestSubmitResponse>?, t: Throwable?) {
                FinalRequestSubmitResponseLivedataError.postValue(t?.toString())
            }
        })
    }*/

    //get slot user data
/*    fun checkSlotEligility(applnNo: String) {
        val request = repository.checkSlotEligibility(applnNo)
        request.enqueue(object : Callback<SlotUserDataModel> {
            override fun onResponse(
                call: Call<SlotUserDataModel>,
                response: Response<SlotUserDataModel>
            ) {
                try {
                    if (response.isSuccessful && response.code() == 200) {
                        slotUserDataResponseData.postValue(response.body())
                    } else if (response.code() == 400) {
                        val gson = GsonBuilder().create()

                        try {
                            val mError = gson.fromJson(
                                response.errorBody()!!.string(),
                                SlotAppointmentErrorModel::class.java
                            )
                            slotUserDataErrorData.postValue(mError.errorDesc)
                        } catch (e: IOException) {
                            e.printStackTrace()
                        }
                        *//*val error = JSONObject(response.errorBody().toString())

                        if (error.has("errorcode") && error.getInt("errorcode") == 200){
                            if (error.has("errorDesc")){
                                slotUserDataErrorData.postValue(error.getString("errorDesc"))
                            }
                        }*//*
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }

            override fun onFailure(call: Call<SlotUserDataModel>, t: Throwable) {
                slotUserDataErrorData.postValue("Internet Issue")
            }

        })
    }*/

    //for check the aadhaar or mobile no -->
/*    fun checkAadorMobi(statecode: String) {
        val request = repository.getAadMobCheck(statecode)
        request.enqueue(object : Callback<vahanOnlineCheck> {
            override fun onResponse(
                call: Call<vahanOnlineCheck>,
                response: Response<vahanOnlineCheck>
            ) {
                try {
                    vahanOnlineLiveData.postValue(response?.body()!!)
                } catch (ERROR: Exception) {
                    vahanOnlineLiveDataError.postValue("error")
                }
            }

            override fun onFailure(call: Call<vahanOnlineCheck>, t: Throwable) {
                vahanOnlineLiveDataError.postValue("error")
            }

        })
    }*/

    // get aadhar check  -->
/*    fun doAadharFacelessAppCheck(statecode: String) {
        val request = repository.getAadharFacelessAppCheck(statecode)
        request.enqueue(object : Callback<ApFacelessCheckModle> {
            override fun onResponse(
                call: Call<ApFacelessCheckModle>,
                response: Response<ApFacelessCheckModle>
            ) {
                try {
                    appFaceLessLive.postValue(response?.body()!!)
                } catch (ERROR: Exception) {
                    appFaceLessLiveError.postValue("error")
                }
            }

            override fun onFailure(call: Call<ApFacelessCheckModle>, t: Throwable) {
                appFaceLessLiveError.postValue("error")
            }

        })
    }*/



/*
    fun validateRcNumberChassi(
        reg_number: String,
        chassi_no: String,
        state_code: String,
        purpose_code: String
    ) {
        val response =
            repository.getValidateregandchasino(reg_number, chassi_no, state_code, purpose_code)
        response.enqueue(object : Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                try {
                    if (response.isSuccessful && response.code() == 200) {
                        val gson = GsonBuilder().create()
                        try {
                            val res = gson.fromJson(
                                response.body()!!.string(),
                                ValidateChassinoRes::class.java
                            )
                            if (!res.chasi_no.isNullOrEmpty()) {

                                validateRcNumber.postValue("200")
                            } else {
                                validateRcNumberError.postValue("Service temporarily unavailable, Please try again later.")

                            }
                        } catch (e: Exception) {
                            e.printStackTrace()
                            validateRcNumberError.postValue("Service temporarily unavailable, Please try again later.")

                        }

                    } else if (response.code() == 400) {
                        val gson = GsonBuilder().create()

                        try {
                            val mError = gson.fromJson(
                                response.errorBody()!!.string(), VahanValidateError::class.java
                            )
                            validateRcNumberError.postValue(mError.errorDesc)
                        } catch (e: IOException) {
                            e.printStackTrace()
                        }

                    } else {
                        validateRcNumberError.postValue("Service temporarily unavailable, Please try again later.")

                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }


            }

            override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                validateRcNumberError.postValue("Service temporarily unavailable, Please try again later.")
            }
        })
    }
*/




}
