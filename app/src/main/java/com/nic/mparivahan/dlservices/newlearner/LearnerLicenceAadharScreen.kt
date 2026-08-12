package com.nic.mparivahan.dlservices.newlearner

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.text.InputFilter
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.Nexgendebug
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Model.GetCurrentRTO.RtosMaster
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.SarathiAdhrToken
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycRespository
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycViewFactory
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.AadharInterface
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharFactory
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdhrViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrFactory
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrInterface
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrRepo
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharRepo
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.DOEkycX
import com.nic.mparivahan.DLServicesAuth.eKyc.Pojo.CheckByState
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.VahanEkyc.EkYCService
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.databinding.ActivityLearnerLicenceAadharBinding
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.newlearner.Adapter.SevaCampGJAdapter
import com.nic.mparivahan.dlservices.newlearner.DataClass.CampDetailsResponseModal
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLLRepository
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLearnerLicenceViewModal
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLLServices
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLlServiceFactory
import com.nic.mparivahan.dlservices.utilities.Utility
import java.security.SecureRandom
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec


class LearnerLicenceAadharScreen : AppCompatActivity(), SevaCampItemListner {

    private lateinit var binding: ActivityLearnerLicenceAadharBinding
    private lateinit var pDialog: ProgressDialog
    private lateinit var session: LanguageKeySession
    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var sarthiSession: SarthiSession
    lateinit var retrofitService: DlServiceInt
    lateinit var mRtosMaster: ArrayList<RtosMaster>
    private var rto_code: String = ""
    private var rtoName: String = ""
    lateinit var sessionManager: UserSessionManager
    var record_id: String? = null
    private lateinit var pref: SharedPreferences

    /*
    For Aadhar verification
     */
    private var generateOtpForMobile = 0
    var type = "A"
    var serviceCode = 501
    lateinit var mView: SarthiEkycViewModel
    lateinit var retrofitService_one: EkYCService
    var txnNo: String? = null
    var owner_name_addhaar: String = MultiServiceConstants.NA
    var address: String = MultiServiceConstants.NA
    var eKYCGender: String = MultiServiceConstants.NA
    lateinit var mAadharViewModel: AdharViewModel
    lateinit var mAadharInterface: AadharInterface
    lateinit var mAadharViewModel2: AdhrViewModel
    lateinit var mAadharInterface2: AdrInterface
    lateinit var aadhaarData: Aadarkyc.DOEkyc
    var aadhaarLastFourDigitMobileNo = ""

    /*
    Camp Verification for GJ
     */
    private lateinit var viewModal: NewLearnerLicenceViewModal
    private lateinit var service: NewLLServices
    private lateinit var campList: ArrayList<CampDetailsResponseModal>
    private lateinit var campAdapter: SevaCampGJAdapter
    private var cmCampDesc: String = ""
    private var cmType: String = ""
    private lateinit var aadharDataCheckByState: CheckByState

    // new API changes
    private var tokenAdhar: String = ""
    private var traceId: String = ""
    private var tokenService: String = ""
    private var nk: String = ""
    private lateinit var adharData: DOEkycX
    private lateinit var otpAdhar: Dialog
    var eKYCId: Long = 0

    @SuppressLint("SimpleDateFormat")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLearnerLicenceAadharBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LanguageChange.learnerLicenceAadharScree(this, binding)
        pref = getSharedPreferences(MultiServiceConstants.AddLLVehicleClass, MODE_PRIVATE)
        pref.edit().clear().apply()
        initUI()

        //Get Rto Code
        dlServicesViewModel.mCurrentRTO.observe(this) {
            pDialog.dismiss()
            try {
                if (it.status_code.equals(MultiServiceConstants.DZ, ignoreCase = true)) {

                    mRtosMaster = it.RtosMaster as ArrayList<RtosMaster>
                    mRtosMaster.add(
                        0,
                        RtosMaster(
                            session.getPrefsData(
                                LanguageConstants.SELECT_RTO,
                                getString(R.string.please_select_rto)
                            )!!, "0"
                        )
                    )
                    setUpRtoAdapter()

                } else {
                    mRtosMaster = it.RtosMaster as ArrayList<RtosMaster>
                    mRtosMaster.add(
                        0,
                        RtosMaster(
                            session.getPrefsData(
                                LanguageConstants.SELECT_RTO,
                                getString(R.string.please_select_rto)
                            )!!, "0"
                        )
                    )
                    setUpRtoAdapter()
                }
            } catch (error: Exception) {
                if (pDialog.isShowing)
                    pDialog.dismiss()
                popUpMessage(
                    session.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }

        dlServicesViewModel.mErrorCurrentRTO.observe(this) {
            pDialog.dismiss()
            popUpMessage(
                session.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        }

        //Disable/Enable aadhar according to State & RTO Response
        mAadharViewModel.mCheckByState.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
            try {
                aadharDataCheckByState = it
                if (Utility.isNotNullEmpty(sarthiSession.getStateCode()) && sarthiSession.getStateCode() != "GJ"
                ) {
                    handleAadharForState(it)
                }
            } catch (e: Exception) {
                services()
            }
        }
        mAadharViewModel.errorM.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
            services()
        }

        //Send Mobile Otp & Verify Otp
        dlServicesViewModel.getSendOtpResponse.observe(this) {

            pDialog.dismiss()

            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {

                    record_id = it.recordId.toString()
                    validate_otp(this, binding.mobileNoEt.text.toString())

                } else if (it.statusCode.equals(MultiServiceConstants.AL099, ignoreCase = true)) {
                    UtilityUserAccout.ValidationDiloge(this, it.statusDesc)
                } else {
                    popUpMsg(it.statusDesc)
                }
            } catch (e: Exception) {

                popUpMsg(
                    session.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.something_please_try_after_some_time)
                    )!!
                )
            }
        }

        dlServicesViewModel.otpverifyResult.observe(this) {
            //pDialog.dismiss()

            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    if (otpAdhar.isShowing) {
                        otpAdhar.dismiss()
                    }
                    val intent = Intent(this@LearnerLicenceAadharScreen, PersonalDetailsScreen::class.java)
                    intent.putExtra(MultiServiceConstants.stateCd, sarthiSession.getStateCode())
                    intent.putExtra(MultiServiceConstants.rtoCd, rto_code)
                    intent.putExtra(MultiServiceConstants.rtoName, rtoName)
                    intent.putExtra(
                        MultiServiceConstants.inputMobileNo,
                        binding.mobileNoEt.text.toString().trim()
                    )
                    intent.putExtra(MultiServiceConstants.dataFromAadhar, false)
                    intent.putExtra("campDesc", cmCampDesc)
                    intent.putExtra("cmType", cmType)
                    startActivity(intent)
                } else {
                    popUpMsg(it.statusDesc)
                }

            } catch (e: Exception) {
                popUpMsg(
                    session.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.something_please_try_after_some_time)
                    )!!
                )
            }

        }

        mAadharViewModel2.kyc.observe(this) {
            //Log.e("adhResp_kyc", it.toString())

            pDialog.dismiss()

            if (it != null) {
                val aadhaarResponse = it.doAadhaarResponse


                if (!aadhaarResponse?.status.toString().isNullOrEmpty()) {
                    try {
                        //Log.e("CCTVlOGE", "1")

                        if (aadhaarResponse?.dOAuthOTP?.mobileverify == true &&
                            !aadhaarResponse.dOAuthOTP?.last_four_mobile.isNullOrEmpty() &&
                            aadhaarResponse.dOAuthOTP?.status.equals(
                                MultiServiceConstants.success,
                                true
                            )
                        ) {
                            //Log.e("CCTVlOGE", "2")

                            if (aadhaarResponse.dOAuthOTP?.last_four_mobile?.length == 4) {

                                txnNo = aadhaarResponse.txnNo.toString()
                                //Log.d("txnNo", txnNo!!)

                                /* validate_otp(
                                     this,
                                     aadhaarResponse.dOAuthOTP?.last_four_mobile.toString()
                                 )*/

                                aadhaarLastFourDigitMobileNo =
                                    aadhaarResponse.dOAuthOTP?.last_four_mobile.toString()
                                validateOtpAadhar(
                                    this,
                                    aadhaarResponse.dOAuthOTP?.last_four_mobile.toString()
                                )
                            }

                        } else {
                            //Log.e("CCTVlOGE", "3")

                            if (!aadhaarResponse?.reason.isNullOrEmpty()) {
                                Log.v("reason fail", aadhaarResponse?.reason.toString())
                                if (aadhaarResponse?.reason.toString()
                                        .contains(MultiServiceConstants.Invalid_Auth_Xml, true)
                                ) {
                                    pop_up_msg(this, MultiServiceConstants.Invalid_Auth_Xml_MSG)
                                } else {
                                    pop_up_msg(this, aadhaarResponse?.reason.toString())
                                }

                            } else {
                                pop_up_msg(
                                    this,
                                    session.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)
                                    )
                                )
                            }

                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }

                }
            }
        }

        /*
                mAadharViewModel2.kyc_request.observe(this) {
                    //Log.e("adhResp_kyc_req", it.toString())
                    if (it != null) {
                        val aadhaarResponse = it.doAadhaarResponse
                        //Log.d("status_response", aadhaarResponse?.status.toString())
                        if (!aadhaarResponse?.status.toString().isNullOrEmpty() &&
                            aadhaarResponse?.status.toString().equals("Y", true)
                        ) {
                            try {
                                if (!aadhaarResponse?.dOEkyc?.name.toString().isNullOrEmpty()) {
                                    owner_name_addhaar = aadhaarResponse?.dOEkyc?.name.toString()
                                }


                                address = aadhaarResponse?.dOEkyc?.house.toString() + " " +
                                        aadhaarResponse?.dOEkyc?.street.toString() + " " +
                                        aadhaarResponse?.dOEkyc?.localityIfAny.toString() + " " +
                                        aadhaarResponse?.dOEkyc?.dist.toString() + " " +
                                        aadhaarResponse?.dOEkyc?.state.toString() + " " +
                                        aadhaarResponse?.dOEkyc?.pincode.toString()


                                if (sarthiSession.getStateCode() == MultiServiceConstants.HP) {
                                    serviceCode = 509
                                } else {
                                    serviceCode = 501
                                }

                                mAadharViewModel.validateAdhar(

                                    binding.etOtp.text.toString().trim(),
                                    aadhaarResponse?.dOEkyc?.careOf.toString(),
                                    aadhaarResponse?.dOEkyc?.code.toString(),
                                    aadhaarResponse?.dOEkyc?.dist.toString(),
                                    aadhaarResponse?.dOEkyc?.dob.toString(),
                                    aadhaarResponse?.dOEkyc?.gender.toString(),
                                    aadhaarResponse?.dOEkyc?.house.toString(),
                                    aadhaarResponse?.dOEkyc?.landMark.toString(),
                                    aadhaarResponse?.dOEkyc?.localityIfAny.toString(),
                                    aadhaarResponse?.dOEkyc?.name.toString(),
                                    aadhaarResponse?.dOEkyc?.phone.toString(),
                                    aadhaarResponse?.dOEkyc?.pht.toString(),
                                    aadhaarResponse?.dOEkyc?.pincode.toString(),
                                    aadhaarResponse?.dOEkyc?.state.toString(),
                                    aadhaarResponse?.dOEkyc?.status.toString(),
                                    aadhaarResponse?.dOEkyc?.street.toString(),
                                    aadhaarResponse?.dOEkyc?.villageTownCity.toString(),
                                    aadhaarResponse?.dOEkyc?.xmlUID.toString(),

                                    "", aadhaarResponse?.dOEkyc?.name.toString(),
                                    formtDate(aadhaarResponse?.dOEkyc?.dob.toString())!!,
                                    aadhaarResponse?.dOEkyc?.careOf.toString(),
                                    serviceCode,
                                    MultiServiceConstants.Y,
                                    txnNo!!,
                                    binding.etOtp.text.toString().trim(),
                                    sarthiSession.getStateCode()
                                )

                                aadhaarData = aadhaarResponse!!.dOEkyc!!


                            } catch (e: Exception) {
                                pDialog.dismiss()
                                e.printStackTrace()
                            }

                        } else {
                            pDialog.dismiss()
                            if (!aadhaarResponse?.reason.isNullOrEmpty()) {
                                pop_up_msg(this, aadhaarResponse?.reason.toString())
                            } else {
                                pop_up_msg(
                                    this,
                                    session.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)
                                    )
                                )
                            }
                        }
                    }
                }

                mAadharViewModel2.kyc_Error.observe(this) {
                    //Log.e("adhResp_kyc_req_err", it.toString())
                    pDialog.dismiss()
                }
        */

        /*mView.ekycWrapperResponseSarathi.observe(this) {
            pDialog.dismiss()
            Log.d("adhar_resp", it.toString())
            try {
                if (it.apiMessage?.statusCode == 200) {

                    txnNo = it.data?.txNo.toString()

                    *//*SaveOtpReq.saveOtpReqService(
                        this, binding.etOtp.text.toString(),
                        rto_code, txnNo!!, 200
                    )

                    SaveOtpRes.saveOtpResService(
                        this, binding.etOtp.text.toString(),
                        rto_code, txnNo!!, "otp_s", 200
                    )*//*

                    if (txnNo!!.length > 23 && txnNo!!.contains("T")) {

                        txnNo = txnNo!!.substring(0, 23)
                        txnNo = txnNo!!.replace("T", " ")

                        val formatter =
                            SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS")
                        val date = formatter.parse(txnNo!!) as Date
                        val output = date.time / 1000L
                        val str = java.lang.Long.toString(output)
                        val timestamp = str.toLong() * 1000

                        txnNo = timestamp.toString()

                        Log.e("time_Stamp_value", txnNo.toString())
                    }

                    val vahanSession = VahanSession(this)
                    vahanSession.saveAadhaarTraNo(it.data?.txNo.toString())
                    aadhaarLastFourDigitMobileNo = it.data?.lastFourMobileNumber.toString()
                    validateOtpAadhar(this, it.data?.lastFourMobileNumber.toString())
                } else {
                    pop_up_msg(this, it.apiMessage?.developerMessage.toString())
                }


            } catch (e: Exception) {
                *//* SaveOtpRes.saveOtpResService(
                     this, binding.etOtp.text.toString(),
                     rto_code, txnNo!!, "otp_Fail", 200
                 )*//*

                pop_up_msg(
                    this,
                    session.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )


            }
        }

        mView.ekycWrapperResponseErrorSarathi.observe(this) {
            pDialog.dismiss()

            *//*SaveOtpRes.saveOtpResService(
                this, binding.etOtp.text.toString(),
                rto_code, txnNo!!, "otp_Fail", 200
            )*//*

            pop_up_msg(
                this,
                session.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        }*/

        /*mView.ekycVerifyResSarathi.observe(this) {

            try {
                if (it != null) {
                    val aadhaarResponse = it.data?.dOAadhaarResponse
                    if (aadhaarResponse?.status.toString().isNotEmpty() &&
                        aadhaarResponse?.status.toString().equals("Y", true)
                    ) {
                        try {

                            *//*SaveKycReq.saveKycReqService(
                                this,
                                binding.etOtp.text.toString(),
                                rto_code,
                                txnNo!!,
                                "ekyc_R",
                                aadhaarResponse?.dOEkyc?.xmlUID.toString(),
                                200
                            )*//*

                            val vahanSession = VahanSession(this)
                            vahanSession.saveAadhaarTraNo(txnNo!!)

                            if (aadhaarResponse?.dOEkyc?.name.toString().isNotEmpty()) {
                                owner_name_addhaar = aadhaarResponse?.dOEkyc?.name.toString()
                            }

                            if (!aadhaarResponse?.dOEkyc?.gender.toString().isNotEmpty()) {
                                eKYCGender = aadhaarResponse?.dOEkyc?.gender.toString()
                            }

                            address = aadhaarResponse?.dOEkyc?.house.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.street.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.localityIfAny.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.dist.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.state.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.pincode.toString()


                            *//*mAadharViewModel.validateAdhar(

                                binding.etOtp.text.toString().trim(),
                                aadhaarResponse.dOEkyc.careOf.toString(),
                                aadhaarResponse.dOEkyc.code.toString(),
                                aadhaarResponse.dOEkyc.dist!!.toString(),
                                aadhaarResponse.dOEkyc.dob!!.toString(),
                                aadhaarResponse.dOEkyc.gender.toString(),
                                aadhaarResponse.dOEkyc.house.toString(),
                                aadhaarResponse.dOEkyc.landMark!!.toString(),
                                aadhaarResponse.dOEkyc.localityIfAny!!.toString(),
                                aadhaarResponse.dOEkyc.name!!.toString(),
                                aadhaarResponse.dOEkyc.phone.toString(),
                                aadhaarResponse.dOEkyc.pht.toString(),
                                aadhaarResponse.dOEkyc.pincode.toString(),
                                aadhaarResponse.dOEkyc.state.toString(),
                                aadhaarResponse.dOEkyc.status.toString(),
                                aadhaarResponse.dOEkyc.street.toString(),
                                aadhaarResponse.dOEkyc.villageTownCity.toString(),
                                aadhaarResponse.dOEkyc.xmlUID.toString(),
                                "",
                                aadhaarResponse.dOEkyc.name.toString(),
                                formtDate(aadhaarResponse.dOEkyc.dob.toString())!!,
                                aadhaarResponse.dOEkyc.careOf.toString(),
                                serviceCode,
                                "Y",
                                txnNo!!,
                                binding.etOtp.text.toString().trim(),
                                sarthiSession.getStateCode()
                            )*//*

                            mAadharViewModel.validateAdhar(

                                binding.etOtp.text.toString().trim(),
                                aadhaarResponse?.dOEkyc?.careOf.toString(),
                                aadhaarResponse?.dOEkyc?.code.toString(),
                                aadhaarResponse?.dOEkyc?.dist.toString(),
                                aadhaarResponse?.dOEkyc?.dob.toString(),
                                aadhaarResponse?.dOEkyc?.gender.toString(),
                                aadhaarResponse?.dOEkyc?.house.toString(),
                                aadhaarResponse?.dOEkyc?.landMark.toString(),
                                aadhaarResponse?.dOEkyc?.localityIfAny.toString(),
                                aadhaarResponse?.dOEkyc?.name.toString(),
                                aadhaarResponse?.dOEkyc?.phone.toString(),
                                "NA",
                                //aadhaarResponse?.dOEkyc?.pht.toString(),
                                aadhaarResponse?.dOEkyc?.pincode.toString(),
                                aadhaarResponse?.dOEkyc?.state.toString(),
                                aadhaarResponse?.dOEkyc?.status.toString(),
                                aadhaarResponse?.dOEkyc?.street.toString(),
                                aadhaarResponse?.dOEkyc?.villageTownCity.toString(),
                                aadhaarResponse?.dOEkyc?.xmlUID.toString(),

                                "",
                                aadhaarResponse?.dOEkyc?.name.toString(),
                                formtDate(aadhaarResponse?.dOEkyc?.dob.toString())!!,
                                aadhaarResponse?.dOEkyc?.careOf.toString(),
                                serviceCode,
                                "Y",
                                txnNo!!,
                                binding.etOtp.text.toString().trim(),
                                sarthiSession.getStateCode()
                            )

                            aadhaarData = aadhaarResponse!!.dOEkyc


                        } catch (e: Exception) {
                            pDialog.dismiss()
                            e.printStackTrace()
                        }

                    } else {
                        pDialog.dismiss()
                        if (!aadhaarResponse?.reason.isNullOrEmpty()) {
                            pop_up_msg(this, aadhaarResponse?.reason.toString())
                        } else {
                            pop_up_msg(
                                this,
                                session.getPrefsData(
                                    LanguageConstants.SERVICE_NOT_AVAIL,
                                    getString(R.string.unable_to_get_details)
                                )
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


        mView.ekycVerifyResErrorSarathi.observe(this) {
            pDialog.dismiss()
        }*/

        mAadharViewModel.mSubmitAdharApi.observe(this) {
            pDialog.dismiss()
            try {
                //Log.e("adhResp_submit", it.toString())
                if (it.statusCode.equals(MultiServiceConstants.EKYC001, true)) {

                    val intent =
                        Intent(this@LearnerLicenceAadharScreen, PersonalDetailsScreen::class.java)
                    intent.putExtra(MultiServiceConstants.stateCd, sarthiSession.getStateCode())
                    intent.putExtra(MultiServiceConstants.rtoCd, rto_code)
                    intent.putExtra(MultiServiceConstants.rtoName, rtoName)
                    intent.putExtra(MultiServiceConstants.inputMobileNo, "")
                    intent.putExtra(MultiServiceConstants.aadharData, aadhaarData)
                    //intent.putExtra(MultiServiceConstants.ekycId, it.ekycId)
                    intent.putExtra(MultiServiceConstants.ekycId, eKYCId)
                    intent.putExtra(
                        MultiServiceConstants.aadhaarLastFourDigitMobileNo,
                        aadhaarLastFourDigitMobileNo
                    )
                    intent.putExtra(MultiServiceConstants.dataFromAadhar, true)
                    intent.putExtra("campDesc", cmCampDesc)
                    intent.putExtra("cmType", cmType)
                    startActivity(intent)

                } else {
                    pop_up_msg(this, it.statusDesc)
                }

            } catch (e: Exception) {
                pop_up_msg(
                    this,
                    session.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )

            }
        }

        mAadharViewModel.errorAdharApi.observe(this) {
            pDialog.dismiss()
            try {
                Log.e("adhResp_submit_err", it.toString())
                pop_up_msg(
                    this,
                    session.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        /*
           Camp List Response for GJ
        */
        viewModal.campListResponseModal.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()

            try {
                if (it.status_code == "00" && it.status_desc.equals("success", true)) {
                    campList = it.CampDetails as ArrayList<CampDetailsResponseModal>
                    if (campList.size > 0) {
                        binding.campLLGJ.visibility = View.VISIBLE
                        setUpCampDataForGJ()
                    } else {
                        binding.campLLGJ.visibility = View.GONE
                        if (aadharDataCheckByState != null) {
                            handleAadharForState(aadharDataCheckByState)
                        }
                    }
                } else {
                    binding.campLLGJ.visibility = View.GONE
                    if (aadharDataCheckByState != null) {
                        handleAadharForState(aadharDataCheckByState)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing)
                    pDialog.dismiss()

                if (aadharDataCheckByState != null) {
                    handleAadharForState(aadharDataCheckByState)
                }
            }
        }

        // new API changes
        mAadharViewModel2.token.observe(this) {

            try {
                if (it.status.equals("Success", true)) {
                    tokenAdhar = it.authorization
                    traceId = it.traceId
                    tokenService = it.serviceId
                }
            } catch (e: Exception) {
            }
        }

        // new API changes
        mAadharViewModel2.getOtp.observe(this) {
            pDialog.cancel()
            try {
                if (it.status.equals("Success", true)) {
                    txnNo = it.txnNo.trim()
                    eKYCId = it.ekyid.toLong()
                    aadhaarLastFourDigitMobileNo = it.dOAuthOTP.last_four_mobile
                    validateOtpAadhar(this, it.dOAuthOTP.last_four_mobile)

                } else {
                    pop_up_msg(this, "Unable to process the request, Please try after some time")
                }
            } catch (e: Exception) {
                pop_up_msg(this, "Unable to process the request, Please try after some time")
            }
        }

        // new API changes
        mAadharViewModel2.getOtpError.observe(this) {
            pDialog.cancel()
            pop_up_msg(this, "Unable to process the request, Please try after some time")
        }

        // new API changes
        mAadharViewModel2.userDetails.observe(this) {

            try {
                Log.d("userDetails_api", it.toString())
                val aadhaarResponse = it.dOEkyc

                if (it.status.equals("Y", true)) {

                    adharData = aadhaarResponse

                    val careOf = (it.dOEkyc.careOf as? String)?.trim() ?: ""
                    var house = (it.dOEkyc.house as? String)?.trim() ?: ""
                    var landMark = (it.dOEkyc.landMark as? String)?.trim() ?: ""
                    var localityIfAny = (it.dOEkyc.localityIfAny as? String)?.trim() ?: ""
                    var name = (it.dOEkyc.name as? String)?.trim() ?: ""
                    var phone = it.dOEkyc.phone?.toString()?.trim() ?: ""
                    var ePhoto = (it.dOEkyc.pht as? String)?.trim() ?: ""
                    var pincode = (it.dOEkyc.pincode as? String)?.trim() ?: ""
                    var state = (it.dOEkyc.state as? String)?.trim() ?: ""
                    var street = (it.dOEkyc.street as? String)?.trim() ?: ""
                    var status = (it.dOEkyc.status as? String)?.trim() ?: ""
                    var villageTownCity = (it.dOEkyc.villageTownCity as? String)?.trim() ?: ""
                    var xmlUID = (it.dOEkyc.xmlUID as? String)?.trim() ?: ""
                    var dist = (it.dOEkyc.dist as? String)?.trim() ?: ""
                    var dob = (it.dOEkyc.dob as? String)?.trim() ?: ""
                    var gender = (it.dOEkyc.gender as? String)?.trim() ?: ""
                    var code = (it.dOEkyc.code as? String)?.trim() ?: ""



                    if (it.dOEkyc.house != null) {
                        house = it.dOEkyc.house
                    }
                    if (it.dOEkyc.landMark != null) {
                        landMark = it.dOEkyc.landMark
                    }
                    if (it.dOEkyc.localityIfAny != null) {
                        localityIfAny = it.dOEkyc.localityIfAny
                    }
                    if (it.dOEkyc.name != null) {
                        name = it.dOEkyc.name
                    }
                    if (it.dOEkyc.phone != null) {
                        phone = it.dOEkyc.phone.toString()
                    }
                    if (it.dOEkyc.pht != null) {
                        ePhoto = it.dOEkyc.pht
                        Log.d("adhar_pht", ePhoto)
                    }

                    if (it.dOEkyc.pincode != null) {
                        pincode = it.dOEkyc.pincode
                    }
                    if (it.dOEkyc.state != null) {
                        state = it.dOEkyc.state
                    }
                    if (it.dOEkyc.street != null) {
                        street = it.dOEkyc.street
                    }
                    if (it.dOEkyc.status != null) {
                        status = it.dOEkyc.status
                    }
                    if (it.dOEkyc.villageTownCity != null) {
                        villageTownCity = it.dOEkyc.villageTownCity
                    }
                    if (it.dOEkyc.xmlUID != null) {
                        xmlUID = it.dOEkyc.xmlUID
                    }
                    if (it.dOEkyc.code != null) {
                        code = it.dOEkyc.code
                    }
                    if (it.dOEkyc.gender != null && it.dOEkyc.gender.equals("M", true)) {
                        eKYCGender = "M"
                    }

                    serviceCode = if (sarthiSession.getStateCode() == MultiServiceConstants.HP) {
                        509
                    } else {
                        501
                    }

                    if (!Nexgendebug) {
                        mAadharViewModel.validateAdharNew(

                            binding.etOtp.text.toString().trim(),
                            careOf,
                            code,
                            dist,
                            dob,
                            gender,
                            house,
                            landMark.trim(),
                            localityIfAny.trim(),
                            name.trim(),
                            phone.trim(),
                            ePhoto.trim(),
                            pincode.trim(),
                            state.trim(),
                            status.trim(),
                            street.trim(),
                            villageTownCity.trim(),
                            xmlUID.trim(),
                            "", name.trim(),
                            formtDate(it.dOEkyc.dob)!!,
                            careOf,
                            serviceCode,
                            MultiServiceConstants.Y,
                            txnNo!!,
                            binding.etOtp.text.toString().trim(),
                            sarthiSession.getStateCode()
                        )
                    }else{
                        try {
                            pDialog.dismiss()
                            val intent = Intent(this@LearnerLicenceAadharScreen, PersonalDetailsScreen::class.java)
                            intent.putExtra(MultiServiceConstants.stateCd, sarthiSession.getStateCode())
                            intent.putExtra(MultiServiceConstants.rtoCd, rto_code)
                            intent.putExtra(MultiServiceConstants.rtoName, rtoName)
                            intent.putExtra(MultiServiceConstants.inputMobileNo, "")
                            intent.putExtra(MultiServiceConstants.aadharData, adharData)
                            intent.putExtra(MultiServiceConstants.ekycId, eKYCId) //175023651547000410
                            intent.putExtra(
                                MultiServiceConstants.aadhaarLastFourDigitMobileNo,
                                aadhaarLastFourDigitMobileNo
                            )
                            intent.putExtra(MultiServiceConstants.dataFromAadhar, true)
                            intent.putExtra("campDesc", cmCampDesc)
                            intent.putExtra("cmType", cmType)
                            startActivity(intent)

                        } catch (e: Exception) {
                            sarthiSession.saveKyc("NA", "N", "NA", "NA")
                        }
                    }

                    adharData = aadhaarResponse


                } else {
                    pDialog.dismiss()
                    if (!aadhaarResponse.reason.isNullOrEmpty()) {
                        pop_up_msg(this, aadhaarResponse.reason.toString())
                    } else {
                        pop_up_msg(
                            this,
                            session.getPrefsData(
                                "1" +
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                            )
                        )
                    }
                }

            } catch (e: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    this@LearnerLicenceAadharScreen,
                    "Unable to proceed your request, Please try after some time"
                )
            }
        }

        // new API changes
        mAadharViewModel2.mUserDetails.observe(this)
        {
            pDialog.dismiss()
            pop_up_msg(
                this@LearnerLicenceAadharScreen,
                "Unable to proceed your request, Please try after some time"
            )
        }

        // new API changes
        mAadharViewModel.mSubmitNewAdharApi.observe(this)
        {
            pDialog.dismiss()

            try {
                Log.e("adhResp_submit", it.toString())

                if (Nexgendebug) {
                    try {
                        val intent = Intent(
                            this@LearnerLicenceAadharScreen,
                            PersonalDetailsScreen::class.java
                        )
                        intent.putExtra(MultiServiceConstants.stateCd, sarthiSession.getStateCode())
                        intent.putExtra(MultiServiceConstants.rtoCd, rto_code)
                        intent.putExtra(MultiServiceConstants.rtoName, rtoName)
                        intent.putExtra(MultiServiceConstants.inputMobileNo, "")
                        intent.putExtra(MultiServiceConstants.aadharData, adharData)
                        intent.putExtra(MultiServiceConstants.ekycId, eKYCId) //175023651547000410
                        intent.putExtra(
                            MultiServiceConstants.aadhaarLastFourDigitMobileNo,
                            aadhaarLastFourDigitMobileNo
                        )
                        intent.putExtra(MultiServiceConstants.dataFromAadhar, true)
                        intent.putExtra("campDesc", cmCampDesc)
                        intent.putExtra("cmType", cmType)
                        startActivity(intent)

                    } catch (e: Exception) {
                        sarthiSession.saveKyc("NA", "N", "NA", "NA")
                    }
                } else {
                    if (it.statusCode.equals("EKYC001", true)) {
                        try {
                            val intent = Intent(
                                this@LearnerLicenceAadharScreen,
                                PersonalDetailsScreen::class.java
                            )
                            intent.putExtra(
                                MultiServiceConstants.stateCd,
                                sarthiSession.getStateCode()
                            )
                            intent.putExtra(MultiServiceConstants.rtoCd, rto_code)
                            intent.putExtra(MultiServiceConstants.rtoName, rtoName)
                            intent.putExtra(MultiServiceConstants.inputMobileNo, "")
                            intent.putExtra(MultiServiceConstants.aadharData, adharData)
                            //intent.putExtra(MultiServiceConstants.ekycId, it.ekycId)
                            intent.putExtra(MultiServiceConstants.ekycId, eKYCId)
                            intent.putExtra(
                                MultiServiceConstants.aadhaarLastFourDigitMobileNo,
                                aadhaarLastFourDigitMobileNo
                            )
                            intent.putExtra(MultiServiceConstants.dataFromAadhar, true)
                            intent.putExtra("campDesc", cmCampDesc)
                            intent.putExtra("cmType", cmType)
                            startActivity(intent)


                        } catch (e: Exception) {
                            sarthiSession.saveKyc("NA", "N", "NA", "NA")
                        }
                    } else {
                        pop_up_msg(this, it.statusDesc)
                    }
                }


            } catch (e: Exception) {
                sarthiSession.saveKyc("NA", "N", "NA", "NA")
                pop_up_msg(
                    this,
                    getString(R.string.unable_to_get_details)
                )
            }
        }
    }

    private fun handleAadharForState(checkByState: CheckByState) {
        binding.allOtherLL.visibility = View.VISIBLE
        if (checkByState.ekycRequired.equals("N", true)) {
            binding.aadharRg.visibility = View.VISIBLE
            binding.withAadharRb.visibility = View.GONE
            binding.withoutAadharRb.visibility = View.VISIBLE
            binding.withoutAadharRb.isChecked = true
            binding.linearMob.visibility = View.VISIBLE
            binding.aadharLL.visibility = View.GONE
        } else {
            binding.aadharRg.visibility = View.VISIBLE
            binding.withAadharRb.visibility = View.VISIBLE
            binding.withoutAadharRb.visibility = View.VISIBLE
            binding.linearMob.visibility = View.GONE
            binding.aadharLL.visibility = View.VISIBLE
        }

        if (Utility.isNotNullEmpty(sarthiSession.getStateCode()) && sarthiSession.getStateCode() == "GJ")
            binding.allOtherLL.requestFocus()
    }

    /*
        Setup Camp Data for GJ State
     */
    private fun setUpCampDataForGJ() {
        campAdapter = SevaCampGJAdapter(this@LearnerLicenceAadharScreen, campList, session, this)
        binding.campRv.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.campRv.adapter = campAdapter
    }

    private fun checkAadhaarEnableOrNot() {
        if (pDialog.isShowing)
            pDialog.dismiss()
        pDialog.show()
        if (sarthiSession.getStateCode() == MultiServiceConstants.HP) {
            mAadharViewModel.checkAdhar(
                sarthiSession.getStateCode(),
                509, rto_code.trim()
            )
        } else {
            mAadharViewModel.checkAdhar(
                sarthiSession.getStateCode(),
                serviceCode, rto_code.trim()
            )

        }

    }

    @SuppressLint("SimpleDateFormat")
    fun formtDate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
        val d = SimpleDateFormat(MultiServiceConstants.DD_MMM_YYYY)
        try {
            val convertedDate: Date = inputFormat.parse(fdate!!)!!
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return datetime
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }

    private fun setUpRtoAdapter() {
        val rtoNameList: ArrayList<String> = ArrayList()
        var rtoDL1Pos = -1
        for (i in mRtosMaster.indices) {
            rtoNameList.addAll(listOf(mRtosMaster[i].rto_name))
            if (sarthiSession.getStateCode() == MultiServiceConstants.DL) {
                if (mRtosMaster[i].rto_code.trim() == MultiServiceConstants.DL1) {
                    rtoDL1Pos = i
                }
            }
        }

        val arrayAdapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_item, rtoNameList)
        arrayAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        if (sarthiSession.getStateCode() == "DL") {
            binding.rtoSpn.isClickable = false
            binding.rtoSpn.isEnabled = false
        }
        binding.rtoSpn.adapter = arrayAdapter
        if (rtoDL1Pos > 0)
            binding.rtoSpn.setSelection(rtoDL1Pos)


    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        sarthiSession = SarthiSession(this@LearnerLicenceAadharScreen)
        binding.mHeader.serviceLabel.text = sarthiSession.getName()
        binding.mHeader.backIcon.setOnClickListener {
            onBackPressed()
        }
        session = LanguageKeySession(this@LearnerLicenceAadharScreen)
        pDialog = ProgressDialog(this@LearnerLicenceAadharScreen)
        sessionManager = UserSessionManager(this@LearnerLicenceAadharScreen)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        retrofitService = DlServiceInt.getDlInstance(this@LearnerLicenceAadharScreen)

        dlServicesViewModel = ViewModelProvider(
            this,
            DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        )[DlServicesViewModel::class.java]


        retrofitService_one = EkYCService.getInstance(this)
        mView = ViewModelProvider(
            this,
            SarthiEkycViewFactory(SarthiEkycRespository(retrofitService_one))
        )[SarthiEkycViewModel::class.java]

        mAadharInterface = AadharInterface.getInstance(this)
        mAadharViewModel = ViewModelProvider(
            this,
            AdharFactory(AdharRepo(mAadharInterface))
        )[AdharViewModel::class.java]

        mAadharInterface2 = AdrInterface.getSarInstance(this)
        mAadharViewModel2 = ViewModelProvider(
            this,
            AdrFactory(AdrRepo(mAadharInterface2))
        )[AdhrViewModel::class.java]

        service = NewLLServices.getInstance(this@LearnerLicenceAadharScreen)

        viewModal = ViewModelProvider(
            this,
            NewLlServiceFactory(NewLLRepository(service))
        )[NewLearnerLicenceViewModal::class.java]

        getRtoForSelectedState(sarthiSession.getStateCode())

        MultiServiceConstants.campid = MultiServiceConstants.ZERO
        MultiServiceConstants.campcd = MultiServiceConstants.ZERO

        binding.rtoSpn.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                    rto_code = if (i == 0) {
                        "0"
                    } else {
                        //rto_name = mRtosMaster[i].rto_name
                        mRtosMaster[i].rto_code
                    }
                    rtoName = mRtosMaster[i].rto_name
                    //Log.e("Rto Cd", rto_code)
                    if (rto_code != "" && rto_code != MultiServiceConstants.ZERO
                    ) {
                        checkAadhaarEnableOrNot()
                        if (sarthiSession.getStateCode() == "GJ") {
                            checkCampService()
                        }
                    }
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

        //binding.stateEt.focusable

        binding.stateEt.setText(VContant.createStateList(sarthiSession.getStateCode()))

        //binding.aadharLL.visibility = View.VISIBLE
        binding.generateOtp.text = session.getPrefsData(
            LanguageConstants.BTN_DL_SERV_GEN_OTP,
            getString(R.string.generate_otp)
        )
        /*val first = session.getPrefsData(LanguageConstants.have_read_agree, "I have read and agree to")
        val next =
                "<font color=\"#008ed8\"><b><u>Aadhaar based e-KYC consent</u></b></font>"
        *//*val strUnderLine =  SpannableString(session.getPrefsData(LanguageConstants.AGREE_WITH_AADHAR_TERMS, getString(R.string.agree_with_aadhar_terms)))
        strUnderLine.setSpan(UnderlineSpan(),0,strUnderLine.length,0)
*//*
        binding.adharTerm.text = Html.fromHtml(first + next)*/
        //binding.adharTerm.text = strUnderLine

        binding.adharTerm.text = session.getPrefsData(
            LanguageConstants.adhar_terms,
            getString(R.string.agree_with_adhar_terms)
        )
        type = "A"

        binding.adharTerm.setOnClickListener {
            val dialog = Dialog(this)
            dialog.setContentView(R.layout.term_cond_aadhar_dialog)
            dialog.let {
                val width = ViewGroup.LayoutParams.MATCH_PARENT
                val height = ViewGroup.LayoutParams.MATCH_PARENT
                it.window?.setLayout(width, height)
            }

            dialog.setCanceledOnTouchOutside(true)
            dialog.setCancelable(true)

            val cancelIv: ImageView = dialog.findViewById(R.id.cancelIv)
            val termConditionWv: WebView = dialog.findViewById(R.id.termConditionWv)
            val title: TextView = dialog.findViewById(R.id.title)

            if (binding.vidRadio.isChecked) {
                title.text = session.getPrefsData(
                    LanguageConstants.vid_based_consent,
                    MultiServiceConstants.vid_based_consent
                )
            } else {
                title.text = session.getPrefsData(
                    LanguageConstants.aadhar_based_consent,
                    MultiServiceConstants.aadhar_based_consent
                )
            }
            cancelIv.setOnClickListener {
                dialog.dismiss()
            }
            val aboutUsUrl: String = NapixCons.getNapixPages() + session.getlangCode()
                .toString() + MultiServiceConstants.mparivahan_info
            termConditionWv.loadUrl(
                aboutUsUrl
            )
            termConditionWv.clearCache(true)
            dialog.show()
        }

        binding.aadharRg.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.withoutAadharRb) {
                binding.linearMob.visibility = View.VISIBLE
                binding.aadharLL.visibility = View.GONE
                binding.generateOtp.text = session.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_GEN_OTP,
                    getString(R.string.generate_otp)
                )
                generateOtpForMobile = 1
            } else {
                binding.linearMob.visibility = View.GONE
                binding.aadharLL.visibility = View.VISIBLE
                binding.generateOtp.text = session.getPrefsData(
                    LanguageConstants.BTN_DL_SERV_GEN_OTP,
                    getString(R.string.generate_otp)
                )
                generateOtpForMobile = 0
            }
        }

        binding.adharRadio.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                binding.vidRadio.isChecked = false
                binding.adharRadio.isChecked = true
                binding.etOtp.hint = session.getPrefsData(
                    LanguageConstants.enter_id_no,
                    getString(R.string.enter_vid)
                )
                binding.etOtp.filters = arrayOf(InputFilter.LengthFilter(12))

                /*val first = "I have read and agree to "
                val next =
                        "<font color=\"#008ed8\"><b><u>Aadhaar based e-KYC consent</u></b></font>"
                binding.adharTerm.text = Html.fromHtml(first + next)*/
                binding.adharTerm.text = session.getPrefsData(
                    LanguageConstants.adhar_terms,
                    getString(R.string.agree_with_aadhar_terms)
                )
                type = "A"
            }
        }

        binding.vidRadio.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                binding.adharRadio.isChecked = false
                binding.vidRadio.isChecked = true
                binding.etOtp.hint = session.getPrefsData(
                    LanguageConstants.enter_id_no,
                    getString(R.string.enter_vid)
                )
                binding.etOtp.filters = arrayOf(InputFilter.LengthFilter(16))
                /* val first = "I have read and agree to "
                 val next = "<font color=\"#008ed8\"><b><u>VID based e-KYC consent</u></b></font>"
                 binding.adharTerm.text = Html.fromHtml(first + next)
                 */
                binding.adharTerm.text = session.getPrefsData(
                    LanguageConstants.vid_terms,
                    getString(R.string.agree_with_vid_terms)
                )
                type = "V"
            }
        }

        binding.generateOtp.setOnClickListener {
            if (binding.generateOtp.text.equals(
                    session.getPrefsData(
                        LanguageConstants.BTN_DL_SERV_GEN_OTP,
                        getString(R.string.generate_otp)
                    )
                )
            ) {
                if (rto_code == "" || rto_code.equals(MultiServiceConstants.ZERO, true)) {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.SELECT_RTO,
                            getString(R.string.please_select_rto)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.campLLGJ.visibility == View.VISIBLE && Utility.isEmpty(cmCampDesc)) {
                    Toast.makeText(this, "Please select at least one RTO Camps", Toast.LENGTH_SHORT)
                        .show()
                } else if (binding.linearMob.visibility == View.VISIBLE && binding.mobileNoEt.text.toString()
                        .isEmpty()
                ) {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.EDIT_DL_SERV_MOB_NO,
                            getString(R.string.enter_mobile_no)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.linearMob.visibility == View.VISIBLE && binding.mobileNoEt.text.toString().length < 9) {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.EDIT_DL_SERV_MOB_NO,
                            getString(R.string.enter_mobile_no)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.aadharLL.visibility == View.VISIBLE && binding.etOtp.text.isEmpty() && binding.adharRadio.visibility == View.VISIBLE && binding.adharRadio.isChecked) {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.aadhar_number_error_msg,
                            MultiServiceConstants.enter_aadhar
                        ),
                        Toast.LENGTH_SHORT
                    )
                        .show()
                } else if (binding.aadharLL.visibility == View.VISIBLE && binding.etOtp.text.length < 12 && binding.adharRadio.visibility == View.VISIBLE && binding.adharRadio.isChecked) {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.valid_aadhaar_no,
                            MultiServiceConstants.valid_enter_aadhar
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.aadharLL.visibility == View.VISIBLE && binding.etOtp.text.length > 12 && binding.adharRadio.visibility == View.VISIBLE && binding.adharRadio.isChecked) {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.valid_aadhaar_no,
                            MultiServiceConstants.valid_enter_aadhar
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.aadharLL.visibility == View.VISIBLE && binding.etOtp.text.isEmpty() && binding.vidRadio.visibility == View.VISIBLE && binding.vidRadio.isChecked) {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.enter_virtual_id,
                            MultiServiceConstants.valid_enter_vid
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.aadharLL.visibility == View.VISIBLE && binding.etOtp.text.length < 16 && binding.vidRadio.visibility == View.VISIBLE && binding.vidRadio.isChecked) {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.enter_virtual_id,
                            MultiServiceConstants.valid_enter_vid
                        ),
                        Toast.LENGTH_SHORT
                    )
                        .show()
                } else if (binding.aadharLL.visibility == View.VISIBLE && !binding.decKyc.isChecked && binding.vidRadio.visibility == View.VISIBLE && binding.vidRadio.isChecked) {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.agree_with_kyc,
                            MultiServiceConstants.valid_enter_vid_ekyc
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.aadharLL.visibility == View.VISIBLE && !binding.decKyc.isChecked && binding.adharRadio.visibility == View.VISIBLE && binding.adharRadio.isChecked) {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.agree_with_adhar_bases_kyc,
                            MultiServiceConstants.valid_enter_adhar_ekyc
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    if (generateOtpForMobile == 1) {
                        pDialog.show()
                        dlServicesViewModel.getSendOtpResult(
                            this@LearnerLicenceAadharScreen,
                            binding.mobileNoEt.text.toString(),
                            sessionManager.getID()
                        )
                    } else {
                        pDialog.show()


                        /*mView.otpGenerateRequestSarathi(
                            sarthiSession.getStateCode(),
                            binding.etOtp.text.toString(),
                            "", type, serviceCode.toString()
                        )*/
                        /*
                                                val rnd = Random()
                                                val number: Int = rnd.nextInt(9999999999.toInt())
                                                val clNumber =
                                                        binding.etOtp.text.toString().trim().toByteArray(charset(MultiServiceConstants.UTF8))
                                                val aadharBase64 =
                                                        android.util.Base64.encodeToString(
                                                                clNumber,
                                                                android.util.Base64.DEFAULT
                                                        )

                                                mAadharViewModel2.doAadhaarRequest(
                                                        aadharBase64,
                                                        false,
                                                        false,
                                                        false,
                                                        true,
                                                        number.toString(),
                                                        "",
                                                        "",
                                                        false
                                                )
                        */
                        // new API changes

                        val rnd = Random()
                        val number: Int = rnd.nextInt(9999999999.toInt())
                        nk = SarathiAdhrToken.generateToken(this@LearnerLicenceAadharScreen)!!
                        Log.d("token_adhar", nk)
                        mAadharViewModel2.newRepo(
                            encryptAadhaar(binding.etOtp.text.toString().trim()),
                            LanguageConstants.adharKey,
                            nk,
//                            traceId,
//                            tokenService,
//                            tokenAdhar,
                            number.toString(),
                            sarthiSession.getStateCode(), serviceCode.toString()
                        )
                    }
                }
            } else {
                if (rto_code == "" || rto_code.equals(MultiServiceConstants.ZERO, true)) {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.SELECT_RTO,
                            getString(R.string.please_select_rto)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.campLLGJ.visibility == View.VISIBLE && Utility.isEmpty(cmCampDesc)) {
                    Toast.makeText(this, "Please select at least one RTO Camps", Toast.LENGTH_SHORT)
                        .show()
                } else {
                    val intent =
                        Intent(this@LearnerLicenceAadharScreen, PersonalDetailsScreen::class.java)
                    intent.putExtra(MultiServiceConstants.stateCd, sarthiSession.getStateCode())
                    intent.putExtra(MultiServiceConstants.rtoCd, rto_code)
                    intent.putExtra(MultiServiceConstants.rtoName, rtoName)
                    intent.putExtra(
                        MultiServiceConstants.inputMobileNo,
                        binding.mobileNoEt.text.toString().trim()
                    )
                    intent.putExtra(MultiServiceConstants.dataFromAadhar, false)
                    intent.putExtra("campDesc", cmCampDesc)
                    intent.putExtra("cmType", cmType)
                    startActivity(intent)
                }
            }
        }

        binding.reset.setOnClickListener {
            binding.mobileNoEt.setText("")
        }

        // new API changes
        //mAadharViewModel2.newToken()
    }

    private fun checkCampService() {
        try {
            cmCampDesc = ""
            cmType = ""
            binding.campLLGJ.visibility = View.GONE
            binding.aadharRg.visibility = View.GONE
            binding.withAadharRb.visibility = View.GONE
            binding.withoutAadharRb.visibility = View.GONE
            binding.linearMob.visibility = View.GONE
            binding.aadharLL.visibility = View.GONE
            binding.allOtherLL.visibility = View.GONE
            if (pDialog.isShowing)
                pDialog.dismiss()
            pDialog.show()
            viewModal.getAllCampList(rto_code.trim())
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun getRtoForSelectedState(stateCode: String) {
        try {
            pDialog.show()
            dlServicesViewModel.getCurrentRTO(this@LearnerLicenceAadharScreen, stateCode)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun popUpMessage(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        ok_button.text =
            session.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        txt_dialog.text = message

        val tv_title: TextView = d.findViewById(R.id.tv_title)
        tv_title.text =
            session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    @SuppressLint("SetTextI18n")
    fun validateOtpAadhar(context: Context, mobile_no: String) {

        otpAdhar = Dialog(context)
        otpAdhar.setContentView(R.layout.validateotp)
        otpAdhar.setCanceledOnTouchOutside(false)
        otpAdhar.setCancelable(false)
        otpAdhar.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val resendOtp: TextView = otpAdhar.findViewById(R.id.resendOtp)
        val shownPin: ImageView = otpAdhar.findViewById(R.id.showmpin)
        val submitOtp: TextView = otpAdhar.findViewById(R.id.submitOtp)
        val enterOtp: EditText = otpAdhar.findViewById(R.id.enterOtp)
        val time_text: TextView = otpAdhar.findViewById(R.id.time_text)
        val txt_reset: TextView = otpAdhar.findViewById(R.id.txt_reset)
        val disPlay_mobile: TextView = otpAdhar.findViewById(R.id.disPlay_mobile)
        val pop_up_close: ImageView = otpAdhar.findViewById(R.id.pop_up_close)
        val disPlay: TextView = otpAdhar.findViewById(R.id.disPlay)
        val enter_otp_txt: TextView = otpAdhar.findViewById(R.id.enter_otp_txt)

        disPlay.text = session.getPrefsData(
            LanguageConstants.OTP_VERIFICATION,
            getString(R.string.otp_verification)
        )
        enter_otp_txt.text = session.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            getString(R.string.enter_otp)
        )
        enterOtp.hint = session.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            getString(R.string.enter_otp)
        )
        resendOtp.text = session.getPrefsData(
            LanguageConstants.LABEL_RESEND_OTP,
            getString(R.string.resend_otp)
        )
        submitOtp.text =
            session.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT, getString(R.string.submit))
        txt_reset.text =
            session.getPrefsData(LanguageConstants.BTN_RESET, getString(R.string.reset))
        pop_up_close.setOnClickListener {
            otpAdhar.dismiss()
        }
        try {
            disPlay_mobile.text =
                session.getPrefsData(
                    LanguageConstants.aadhar_otp_register_mobile_no,
                    context.getString(R.string.aadhaar_otp_sent_registe)
                ) + "\n" + "\n+91-XXXXXX" + mobile_no
        } catch (e: Exception) {
            disPlay_mobile.text =
                session.getPrefsData(
                    LanguageConstants.aadhar_otp_register_mobile_no,
                    context.getString(R.string.aadhaar_otp_sent_registe)
                )

        }


        object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                time_text.text = MultiServiceConstants.Time_remaining + millisUntilFinished / 1000
                resendOtp.visibility = View.GONE
                time_text.visibility = View.VISIBLE
            }

            override fun onFinish() {
                resendOtp.visibility = View.VISIBLE
                time_text.text = MultiServiceConstants.ZERO
                time_text.visibility = View.GONE
            }
        }.start()


        shownPin.setOnClickListener {

            if (enterOtp.transformationMethod
                    .equals(PasswordTransformationMethod.getInstance())
            ) {
                shownPin.setImageResource(R.drawable.pass_visible)
                enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                shownPin.setImageResource(R.drawable.mvvm_visibility)
                enterOtp.transformationMethod = PasswordTransformationMethod.getInstance()

            }
        }



        resendOtp.setOnClickListener {
            pDialog.show()

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    time_text.text =
                        MultiServiceConstants.Time_remaining + millisUntilFinished / 1000
                    resendOtp.visibility = View.GONE
                    time_text.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    resendOtp.visibility = View.VISIBLE
                    time_text.text = MultiServiceConstants.ZERO
                    time_text.visibility = View.GONE
                }
            }.start()

            /*
                        val clNumber = binding.etOtp.text.toString().trim()
                            .toByteArray(charset(MultiServiceConstants.UTF8))
                        val aadharBase64 =
                            android.util.Base64.encodeToString(clNumber, android.util.Base64.DEFAULT)

                        val rnd = Random()
                        val number: Int = rnd.nextInt(9999999999.toInt())

                        mAadharViewModel2.doAadhaarRequest(
                            aadharBase64,
                            false,
                            false,
                            false,
                            true,
                            number.toString(),
                            "",
                            "",
                            false
                        )
            */

            // new API changes
            val rnd = SecureRandom()
            val number: Int = rnd.nextInt(9999999999.toInt())
            nk = SarathiAdhrToken.generateToken(this@LearnerLicenceAadharScreen)!!
            Log.d("token_adhar", nk)
            mAadharViewModel2.newRepo(
                encryptAadhaar(binding.etOtp.text.toString().trim()),
                LanguageConstants.adharKey,
                nk,
//                    traceId,
//                    tokenService,
//                    tokenAdhar,
                number.toString(),
                sarthiSession.getStateCode(),
                serviceCode.toString()
            )
        }

        submitOtp.setOnClickListener {
            val otp = enterOtp.text.toString()

            when {
                otp.isEmpty() -> {

                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP, getString(R.string.pls_enter_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                }

                otp.length < 6 -> {
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_VAL_OTP,
                            getString(R.string.pls_enter_valid_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()

                }

                else -> {
                    pDialog.show()

                    /*
                                        val clNumber =  binding.etOtp.text.toString().trim().toByteArray(charset("UTF-8"))
                                        val aadharBase64 = android.util.Base64.encodeToString(
                                            clNumber,
                                            android.util.Base64.DEFAULT
                                        )

                                        mAadharViewModel2.doAadhaarRequest(
                                            aadharBase64,
                                            isAuth = false,
                                            isDemo = false,
                                            isEkyc = true,
                                            isOTP = true,
                                            random_number = MultiServiceConstants.Random_number,
                                            trans_no = txnNo!!,
                                            otp = enterOtp.text.toString(),
                                            is_verify = true
                                        )
                    */

                    mAadharViewModel2.userDetails(
                        encryptAadhaar(binding.etOtp.text.toString().trim()),
                        LanguageConstants.adharKey,
//                        traceId,
//                        tokenService,
//                        tokenAdhar,
                        enterOtp.text.toString(),
                        txnNo.toString(),
                        nk,
                        sarthiSession.getStateCode(),
                        sarthiSession.getCode(), eKYCId.toString()
                    )
                }
            }

            txt_reset.setOnClickListener {
                enterOtp.setText("")
            }

        }
        otpAdhar.show()
    }


    @SuppressLint("SetTextI18n")
    fun validate_otp(context: Context, mobile_no: String) {
        val d = Dialog(context)
        d.setContentView(R.layout.validateotp)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


        val ok_button: ImageView = d.findViewById(R.id.pop_up_close)
        val resendOtp: TextView = d.findViewById(R.id.resendOtp)
        val shownPin: ImageView = d.findViewById(R.id.showmpin)
        val submitOtp: TextView = d.findViewById(R.id.submitOtp)
        val enterOtp: EditText = d.findViewById(R.id.enterOtp)
        val time_text: TextView = d.findViewById(R.id.time_text)
        val txt_reset: TextView = d.findViewById(R.id.txt_reset)
        val disPlay_mobile: TextView = d.findViewById(R.id.disPlay_mobile)

        val disPlay: TextView = d.findViewById(R.id.disPlay)
        val enter_otp_txt: TextView = d.findViewById(R.id.enter_otp_txt)

        disPlay.text = session.getPrefsData(
            LanguageConstants.OTP_VERIFICATION,
            getString(R.string.otp_verification)
        )
        submitOtp.text =
            session.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT, getString(R.string.submit))
        txt_reset.text =
            session.getPrefsData(LanguageConstants.BTN_RESET, getString(R.string.reset))
        resendOtp.text =
            session.getPrefsData(LanguageConstants.LABEL_RESEND_OTP, getString(R.string.resend_otp))
        enterOtp.hint =
            session.getPrefsData(LanguageConstants.EDIT_ENTER_OTP, getString(R.string.enter_otp))
        enter_otp_txt.text =
            session.getPrefsData(LanguageConstants.EDIT_ENTER_OTP, getString(R.string.enter_otp))
        try {

            if (mobile_no.length == 10) {
                //disPlay_mobile.setText("OTP has been sent to your Mobile\n+91 - XXXXXX" + mobile_no.substring(6, 10))
                disPlay_mobile.text = session.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    getString(R.string.otp_sent)
                ) + "\n" + MultiServiceConstants.n_XX + mobile_no.substring(6, 10)
            } else {
                //disPlay_mobile.text = "OTP has been sent to your Mobile"
                disPlay_mobile.text = session.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    getString(R.string.otp_sent)
                )
            }

        } catch (e: Exception) {
            //disPlay_mobile.text = "OTP has been sent to your Mobile"
            disPlay_mobile.text = session.getPrefsData(
                LanguageConstants.label_otp_sent_to_mobile,
                getString(R.string.otp_sent)
            )

        }

        object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                Log.e("calling", "321")
                //time_text.text = "Time remaining : " + millisUntilFinished / 1000
                time_text.text = session.getPrefsData(
                    LanguageConstants.TIME_REMAIN,
                    getString(R.string.time_remaining)
                ) + " : " + millisUntilFinished / 1000
                resendOtp.visibility = View.GONE
                time_text.visibility = View.VISIBLE
            }

            override fun onFinish() {
                resendOtp.visibility = View.VISIBLE
                time_text.text = "0"
                time_text.visibility = View.GONE
            }
        }.start()


        shownPin.setOnClickListener {

            if (enterOtp.transformationMethod.equals(PasswordTransformationMethod.getInstance())
            ) {
                shownPin.setImageResource(R.drawable.pass_visible)
                enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                shownPin.setImageResource(R.drawable.mvvm_visibility)
                enterOtp.transformationMethod = PasswordTransformationMethod.getInstance()

            }
        }



        resendOtp.setOnClickListener {

            dlServicesViewModel.getOtpResend(this@LearnerLicenceAadharScreen, record_id.toString())

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    //time_text.text = "Time Remaining : " + millisUntilFinished / 1000
                    time_text.text = session.getPrefsData(
                        LanguageConstants.TIME_REMAIN,
                        getString(R.string.time_remaining)
                    ) + " : " + millisUntilFinished / 1000
                    resendOtp.visibility = View.GONE
                    time_text.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    resendOtp.visibility = View.VISIBLE
                    time_text.text = "0"
                    time_text.visibility = View.GONE
                }
            }.start()


        }



        submitOtp.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                if (enterOtp.text!!.isEmpty()) {

                    //Toast.makeText(this, "Please enter the OTP", Toast.LENGTH_SHORT).show()
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP, getString(R.string.pls_enter_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (enterOtp.text!!.length < 6) {
                    //Toast.makeText(this, "Please enter the valid OTP", Toast.LENGTH_SHORT).show()
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_VAL_OTP,
                            getString(R.string.pls_enter_valid_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {


                    dlServicesViewModel.otpVerfication(
                        this@LearnerLicenceAadharScreen,
                        enterOtp.text.toString(), record_id!!
                    )
                }

            } else {
                Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

        ok_button.setOnClickListener {
            d.dismiss()
            // finish()
        }
        d.show()
    }

    private fun popUpMsg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.setCanceledOnTouchOutside(false)
        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        val tv_title: TextView = d.findViewById(R.id.tv_title)

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            MultiServiceConstants.NextGen_Par
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }

        d.show()
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onClick(position: Int) {
        binding.campRv.post(Runnable { campAdapter.notifyDataSetChanged() })
        if (campList.size > 0) {
            cmCampDesc = campList[position].cmCampDesc
            cmType = campList[position].cmType
            MultiServiceConstants.campid = campList[position].cmCampDesc
            MultiServiceConstants.campcd = campList[position].cmCampCode
        }
        handleAadharForState(aadharDataCheckByState)
    }

    fun services() {
        if (Nexgendebug) {
            // for testing
            binding.allOtherLL.visibility = View.VISIBLE
            binding.aadharRg.visibility = View.VISIBLE
            binding.withAadharRb.visibility = View.VISIBLE
            binding.withoutAadharRb.visibility = View.VISIBLE
            binding.withoutAadharRb.isChecked = false
            binding.linearMob.visibility = View.GONE
            binding.aadharLL.visibility = View.VISIBLE
        } else {
            binding.allOtherLL.visibility = View.VISIBLE
            binding.aadharRg.visibility = View.VISIBLE
            binding.withAadharRb.visibility = View.GONE
            binding.withoutAadharRb.visibility = View.VISIBLE
            binding.withoutAadharRb.isChecked = true
            binding.linearMob.visibility = View.VISIBLE
            binding.aadharLL.visibility = View.GONE
        }
    }

    @Throws(Exception::class)
    fun encryptAadhaar(aadhaarNumber: String): String {
        val keyBytes = Base64.getDecoder().decode("mUI66/XQZ0KfpKwbfh3/LYcFTM1nnHl8kV0+PkD40fw=")
        val key = SecretKeySpec(keyBytes, "AES")

        val iv = ByteArray(16)
        SecureRandom().nextBytes(iv)

        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        val gcmSpec = GCMParameterSpec(128, iv)
        cipher.init(Cipher.ENCRYPT_MODE, key, gcmSpec)

        val plaintext = aadhaarNumber.toByteArray(Charsets.UTF_8)
        val cipherText = cipher.doFinal(plaintext)

        val encryptedData = ByteArray(iv.size + cipherText.size)
        System.arraycopy(iv, 0, encryptedData, 0, iv.size)
        System.arraycopy(cipherText, 0, encryptedData, iv.size, cipherText.size)

        return Base64.getEncoder().encodeToString(encryptedData)
    }
}