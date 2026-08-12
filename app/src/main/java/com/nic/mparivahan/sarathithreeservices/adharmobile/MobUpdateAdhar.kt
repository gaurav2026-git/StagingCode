package com.nic.mparivahan.sarathithreeservices.adharmobile

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.text.InputFilter
import android.text.SpannableString
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.text.style.UnderlineSpan
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatTextView
import androidx.cardview.widget.CardView
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.mobUpdateAdharScreen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.SarathiAdhrToken
import com.nic.mparivahan.DLServicesAuth.SarathiAdhrToken.Companion.encryptAadhaar
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycRespository
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycViewFactory
import com.nic.mparivahan.DLServicesAuth.Wrapper.SarthiEkycViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdhrViewModel
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrFactory
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrInterface
import com.nic.mparivahan.DLServicesAuth.eKyc.AdharKyc.AdrRepo
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.DOEkycX
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.VahanEkyc.AadarkycVerify
import com.nic.mparivahan.VahanEkyc.EkYCService
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.Welcome.NapixService
import com.nic.mparivahan.Welcome.Repository.NapixRepoitory
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModel
import com.nic.mparivahan.Welcome.ViewModel.NapixViewModelFactory
import com.nic.mparivahan.databinding.ActivityMobUpdateAdharBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import java.security.SecureRandom
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Random

class MobUpdateAdhar : BaseActivity() {

    lateinit var binding: ActivityMobUpdateAdharBinding

    private lateinit var dial: Dialog
    lateinit var sarthiSession: SarthiSession
    lateinit var sessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession

    var bioRecGenesis: String = ""
    var lastEndorseRtoCode: String = ""
    var lastEndorseStateCode: String = ""
    var lastEndorsedState: String = ""
    var lastEndorsedRTO: String = ""
    var state_value: String = ""
    var dlNo: String? = null
    var dob: String? = null
    var txnNo: String? = null
    var owner_name_addhaar: String = "NA"
    var address: String = "NA"

    lateinit var dlDetails: DldetobjX
    var whatServiceRequired: HashMap<String?, String?> = HashMap()

    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var mView: SarthiEkycViewModel
    lateinit var retrofitService_one: EkYCService

    lateinit var mAadharViewModel2: AdhrViewModel
    lateinit var mAadharInterface2: AdrInterface

    var allowAddrChangeAtDlservReqst: String = "allowAddrChange"

    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt

    var type = "A"

    var eKYCId = "NA"
    var ePhoto = "NA"
    var eKYCGender: String = "NA"

    var serviceCode = 0
    lateinit var retrofitServiceVahan: VahanProService
    lateinit var viewModelv1: VahanProViewModle
    var dOAuthOTP: AadarkycVerify.dOEkyc? = null

    var COA = false
    lateinit var Proceed: CustomWegetLayout
    var flag = ""
    lateinit var aadhaarData: Aadarkyc.DOEkyc
    var aadhaarLastFourDigitMobileNo = ""

    // new API changes
    private var nk = ""
    private lateinit var adharData: DOEkycX
    lateinit var napixViewModel: NapixViewModel
    private val napixService = NapixService.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_mob_update_adhar)

        binding = ActivityMobUpdateAdharBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@MobUpdateAdhar

        langSession = LanguageKeySession(mContext)
        sarthiSession = SarthiSession(this)

        mobUpdateAdharScreen(mContext, binding)

        try {
            binding.multiHead.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
                "Update Mobile Number"
            )
            binding.multiHead.serviceLabelDl.visibility = View.GONE
            binding.multiHead.mvvmBack.setOnClickListener {
                finish()
            }

        } catch (e: Exception) {
        }


        initFun()
        clickListner()
        observerValues()

        binding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        binding.adharRadio.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                try {
                    binding.vidRadio.isChecked = false
                    binding.adharRadio.isChecked = true
                    binding.etOtp.hint = langSession.getPrefsData(
                        LanguageConstants.ENTER_AADHAAR_NO,
                        getString(R.string.enter_aadhaar_no)
                    )

                    binding.etOtp.filters = arrayOf(InputFilter.LengthFilter(12))

                    /*
                                        val first = "I have read and agree to "
                                        val next =  "<font color=\"#008ed8\"><b><u>Aadhaar based e-KYC consent</u></b></font>"
                                        binding.adharTerm.text = Html.fromHtml(first + next)
                    */
                    var strUnderLine = SpannableString(
                        langSession.getPrefsData(
                            LanguageConstants.AGREE_WITH_AADHAR_TERMS,
                            getString(R.string.agree_with_aadhar_terms)
                        )
                    )

                    strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
                    binding.adharTerm.text = strUnderLine

                    type = "A"

                } catch (e: Exception) {
                }
            }
        }

        binding.vidRadio.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                try {
                    binding.adharRadio.isChecked = false
                    binding.vidRadio.isChecked = true
                    binding.etOtp.hint = langSession.getPrefsData(
                        LanguageConstants.lbl_enter_vid_number,
                        getString(R.string.enter_vid_number)
                    )

                    binding.etOtp.filters = arrayOf(InputFilter.LengthFilter(16))
                    /*
                                        val first = "I have read and agree to "
                                        val next = "<font color=\"#008ed8\"><b><u>VID based e-KYC consent</u></b></font>"
                                        binding.adharTerm.text = Html.fromHtml(first + next)
                    */

                    var strUnderLine = SpannableString(
                        langSession.getPrefsData(
                            LanguageConstants.vid_terms_condition,
                            getString(R.string.agree_with_vid_terms)
                        )
                    )

                    strUnderLine.setSpan(UnderlineSpan(), 0, strUnderLine.length, 0)
                    binding.adharTerm.text = strUnderLine

                    type = "V"

                } catch (e: Exception) {
                }
            }
        }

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
                title.text = langSession.getPrefsData(
                    LanguageConstants.vid_terms_condition,
                    getString(R.string.vid_bases_ekyc)
                )
            } else {
                title.text = langSession.getPrefsData(
                    LanguageConstants.aadhar_bases_ekyc,
                    getString(R.string.aadhar_bases_ekyc)
                )
            }
            cancelIv.setOnClickListener {
                dialog.dismiss()
            }
            val aboutUsUrl: String = NapixCons.getNapixPages() + langSession.getlangCode()
                .toString() + "/mparivahan-info-terms-of-use-aadhaar.html"
            termConditionWv.loadUrl(
                aboutUsUrl
            )
            termConditionWv.clearCache(true)
            dialog.show()
        }

        binding.showmpin.setOnClickListener {
            if (binding.etOtp.transformationMethod.equals(PasswordTransformationMethod.getInstance())) {
                binding.showmpin.setImageResource(R.drawable.pass_visible)
                binding.etOtp.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                binding.showmpin.setImageResource(R.drawable.mvvm_visibility)
                binding.etOtp.transformationMethod = PasswordTransformationMethod.getInstance()
            }
        }

    }

    private fun observerValues() {

        mAadharViewModel2.kyc.observe(this) {

            pDialog.dismiss()
            try {
                Log.e("response_1", it.toString())
                if (it != null) {
                    val aadhaarResponse = it.doAadhaarResponse

                    if (!aadhaarResponse?.status.toString().isNullOrEmpty()) {
                        try {
                            Log.e("CCTVlOGE", "1")

                            if (aadhaarResponse?.dOAuthOTP?.mobileverify == true &&
                                !aadhaarResponse?.dOAuthOTP?.last_four_mobile.isNullOrEmpty() &&
                                aadhaarResponse?.dOAuthOTP?.status.equals(
                                    "success",
                                    true
                                )
                            ) {
                                Log.e("CCTVlOGE", "2")

                                if (aadhaarResponse?.dOAuthOTP?.last_four_mobile?.length == 4) {

                                    txnNo = aadhaarResponse.txnNo.toString()
                                    Log.d("txnNo", txnNo!!)
                                    aadhaarLastFourDigitMobileNo =
                                        aadhaarResponse.dOAuthOTP?.last_four_mobile.toString()

                                    validate_otp(
                                        this,
                                        aadhaarResponse.dOAuthOTP?.last_four_mobile.toString()
                                    )

                                }

                            } else {
                                Log.e("CCTVlOGE", "3")

                                if (!aadhaarResponse?.reason.isNullOrEmpty()) {
                                    Log.v("reason fail", aadhaarResponse?.reason.toString())
                                    if (aadhaarResponse?.reason.toString()
                                            .equals("Invalid Auth Xml Format.", true)
                                    ) {
                                        pop_up_msg(this, "Invalid Aadhaar No.\nPlease try again")
                                    } else {
                                        pop_up_msg(this, aadhaarResponse?.reason.toString())
                                    }

                                } else {
                                    pop_up_msg(
                                        this,
                                        langSession.getPrefsData(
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
            } catch (e: Exception) {
            }


        }

        mAadharViewModel2.kyc_Error.observe(this) {
            Log.e("response_2", it.toString())
            pDialog.dismiss()

            pop_up_msg(
                this,
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )

        }

        mAadharViewModel2.kyc_request.observe(this) {

            pDialog.dismiss()

            try {
                Log.e("response_3", it.toString())

                if (it != null) {

                    val aadhaarResponse = it.doAadhaarResponse
                    Log.d("status_response", aadhaarResponse?.status.toString())

                    if (!aadhaarResponse?.status.toString().isNullOrEmpty() &&
                        aadhaarResponse?.status.toString().equals("Y", true)
                    ) {
                        try {
                            if (!aadhaarResponse?.dOEkyc?.name.toString().isNullOrEmpty()) {
                                owner_name_addhaar = aadhaarResponse?.dOEkyc?.name.toString()
                            }

                            eKYCGender = aadhaarResponse?.dOEkyc?.gender.toString().trim()
                            ePhoto = aadhaarResponse?.dOEkyc?.pht.toString().trim()

                            address = aadhaarResponse?.dOEkyc?.house.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.street.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.localityIfAny.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.dist.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.state.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.pincode.toString()

                            when {
                                sarthiSession.getCode() == "1" -> {
                                    serviceCode = 514
                                }

                                sarthiSession.getCode() == "2" -> {
                                    serviceCode = 513
                                }

                                sarthiSession.getCode() == "3" -> {
                                    serviceCode = 515
                                }

                                sarthiSession.getCode() == "4" -> {
                                    serviceCode = 525
                                }

                                sarthiSession.getCode() == "5" -> {
                                    serviceCode = 523
                                }

                                sarthiSession.getCode() == "6" -> {
                                    serviceCode = 516
                                }

                                else -> {
                                    serviceCode = sarthiSession.getCode().toInt()
                                }
                            }
                            Log.d("files", "files")
                            aadhaarData = aadhaarResponse!!.dOEkyc!!

                            if (dial.isShowing) {
                                dial.dismiss()
                            }

                            aadharDetails()
                            /*
                                                    val intent = Intent(this@MobUpdateAdhar, UserAdharDetails::class.java)
                                                    intent.putExtra("aadharData", aadhaarData)
                                                    intent.putExtra("DLDetails", dlDetails)
                                                    intent.putExtra("DL", dlNo)
                                                    intent.putExtra("dob", dob)
                                                    intent.putExtra("aadhaarLastFourDigitMobileNo", aadhaarLastFourDigitMobileNo)
                                                    startActivity(intent)
                            */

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
                                langSession.getPrefsData(
                                    LanguageConstants.SERVICE_NOT_AVAIL,
                                    getString(R.string.unable_to_get_details)
                                )
                            )
                        }
                    }
                } else {
                    if (dial.isShowing) {
                        dial.dismiss()
                    }

                    pop_up_msg(
                        this, langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                        )
                    )
                }

            } catch (e: Exception) {
                if (dial.isShowing) {
                    dial.dismiss()
                }

                pop_up_msg(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }

        mAadharViewModel2.kyc_Error.observe(this) {
            //Log.e("adhResp_kyc_req_err", it.toString())
            try {
                pDialog.dismiss()
                if (dial.isShowing) {
                    dial.dismiss()
                }
                pop_up_msg(
                    this, langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )

            } catch (e: Exception) {
            }
        }


        mView.ekycWrapperResponseSarathi.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            Log.d("adhar_resp", it.toString())
            try {
                if (it.apiMessage?.statusCode == 200) {

                    txnNo = it.data?.txNo.toString()


                    if (txnNo!!.length > 23 && txnNo!!.contains("T")) {

                        txnNo = txnNo!!.substring(0, 23)
                        txnNo = txnNo!!.replace("T", " ")

                        val formatter: SimpleDateFormat =
                            SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS")
                        val date = formatter.parse(txnNo) as Date
                        val output = date.time / 1000L
                        val str = java.lang.Long.toString(output)
                        val timestamp = str.toLong() * 1000

                        txnNo = timestamp.toString()

                        Log.e("time_Stamp_value", txnNo.toString())
                    }

                    var vahanSession = VahanSession(this)
                    vahanSession.saveAadhaarTraNo(it.data?.txNo.toString())
                    validate_otp(this, it.data?.lastFourMobileNumber.toString())
                } else {
                    pop_up_msg(this, it.apiMessage?.developerMessage.toString())
                }
            } catch (e: Exception) {
                pop_up_msg(
                    this,
                    "Unable to process the request, Please try after some time"
                )

            }
        })

        mView.ekycWrapperResponseErrorSarathi.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
            pop_up_msg(
                this,
                "Unable to process the request, Please try after some time"
            )
        })

        mView.ekycVerifyResSarathi.observe(this, androidx.lifecycle.Observer {
            Log.d("ekycVerifyResSarathi", it.toString())
            try {
                if (it != null) {
                    val aadhaarResponse = it.data?.dOAadhaarResponse
                    if (!aadhaarResponse?.status.toString().isNullOrEmpty() &&
                        aadhaarResponse?.status.toString().equals("Y", true)
                    ) {
                        try {
                            var vahanSession = VahanSession(this)
                            vahanSession.saveAadhaarTraNo(txnNo!!)

                            if (!aadhaarResponse?.dOEkyc?.name.toString().isNullOrEmpty()) {
                                owner_name_addhaar = aadhaarResponse?.dOEkyc?.name.toString()
                            }

                            if (!aadhaarResponse?.dOEkyc?.gender.toString().isNullOrEmpty()) {
                                eKYCGender = aadhaarResponse?.dOEkyc?.gender.toString()
                            }

                            address = aadhaarResponse?.dOEkyc?.house.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.street.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.localityIfAny.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.dist.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.state.toString() + " " +
                                    aadhaarResponse?.dOEkyc?.pincode.toString()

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
                                "Unable to verify the request, Please try after some time"
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                pop_up_msg(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )

            }

        })

        mView.ekycVerifyResErrorSarathi.observe(this, androidx.lifecycle.Observer {
            pDialog.dismiss()
        })

        // new API changes
        mAadharViewModel2.getOtp.observe(this) {
            pDialog.cancel()
            try {
                if (it.status.equals("Success", true)) {
                    eKYCId = it.ekyid.toString().trim()
                    txnNo = it.txnNo.trim()
                    aadhaarLastFourDigitMobileNo = it.dOAuthOTP?.last_four_mobile.toString()
                    validate_otp(this, it.dOAuthOTP.last_four_mobile)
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

                if (it.status.equals("Y", true)) {

                    val aadhaarResponse = it.dOEkyc
                    adharData = aadhaarResponse

                    var house = "NA"
                    var landMark = "NA"
                    var localityIfAny = "NA"
                    var name = "NA"
                    var phone = "NA"
                    var pht = "NA"
                    var pincode = "NA"
                    var state = "NA"
                    var street = "NA"
                    var status = "NA"
                    var villageTownCity = "NA"
                    var xmlUID = "NA"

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
                        pht = it.dOEkyc.pht
                    } else {
                        ePhoto = it.dOEkyc.pht
                    }

                    if (it.dOEkyc.gender != null && it.dOEkyc.gender.equals("M", true)) {
                        eKYCGender = "M"
                    }

                    when {
                        sarthiSession.getCode() == "1" -> {
                            serviceCode = 514
                        }

                        sarthiSession.getCode() == "2" -> {
                            serviceCode = 513
                        }

                        sarthiSession.getCode() == "3" -> {
                            serviceCode = 515
                        }

                        sarthiSession.getCode() == "4" -> {
                            serviceCode = 525
                        }

                        sarthiSession.getCode() == "5" -> {
                            serviceCode = 523
                        }

                        sarthiSession.getCode() == "6" -> {
                            serviceCode = 516
                        }

                        else -> {
                            serviceCode = sarthiSession.getCode().toInt()
                        }

                    }

                    if (dial.isShowing) {
                        dial.dismiss()
                    }

                    adharDetails()

                } else {
                    pDialog.dismiss()
                    pop_up_msg(
                        mContext,
                        "Unable to proceed your request, Please try after some time"
                    )
                }

            } catch (e: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    mContext,
                    "Unable to proceed your request, Please try after some time"
                )
            }
        }

        // new API changes
        mAadharViewModel2.mUserDetails.observe(this) {
            pDialog.dismiss()
            pop_up_msg(
                mContext,
                "Unable to proceed your request, Please try after some time"
            )
        }

    }

    // new API changes
    private fun adharDetails() {
        val d = Dialog(mContext)
        d.setContentView(R.layout.user_adhar_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txtDlHolder: AppCompatTextView = d.findViewById(R.id.tv_dl_holder_name)
        val txtD: AppCompatTextView = d.findViewById(R.id.txt_dob)
        val tvRel: AppCompatTextView = d.findViewById(R.id.tv_rel)
        val tvGen: AppCompatTextView = d.findViewById(R.id.tv_gen)

        txtDlHolder.text =
            langSession.getPrefsData(LanguageConstants.Name_text, getString(R.string.name))
        txtD.text =
            langSession.getPrefsData(LanguageConstants.LBL_DOB, getString(R.string.date_of_birth))
        tvRel.text =
            langSession.getPrefsData(LanguageConstants.RELATION, getString(R.string.relative_name))
        tvGen.text =
            langSession.getPrefsData(LanguageConstants.appl_gender, getString(R.string.gender))

        val txtDlHolderName: AppCompatTextView = d.findViewById(R.id.txt_dl_holder_name)
        val txtDob: AppCompatTextView = d.findViewById(R.id.txt_dob_value)
        val txtRelation: AppCompatTextView = d.findViewById(R.id.txt_relation)
        val txtGender: AppCompatTextView = d.findViewById(R.id.txt_gender)
        val close: CustomWegetLayout = d.findViewById(R.id.close_request)
        val next: CustomWegetLayout = d.findViewById(R.id.next_request)
        val imageView: ImageView = d.findViewById(R.id.iv_report_traffic_violation_icon_in)
        val roundCardViewIn: CardView = d.findViewById(R.id.round_card_view_in)
        val txtDlNo: TextView = d.findViewById(R.id.txt_dl_no)

        close.text =
            langSession.getPrefsData(LanguageConstants.VAHAN_BTN_CANCEL, getString(R.string.cancel))
        next.text =
            langSession.getPrefsData(LanguageConstants.BUTTON_PROCEED, getString(R.string.proceed))

        try {
            txtDlHolderName.text = adharData.name!!.trim()
            txtDob.text = adharData.dob
            txtRelation.text = adharData.careOf.trim()

            if (adharData.gender.trim() == "M") {
                txtGender.text = "Male"
            } else {
                txtGender.text = "Female"
            }

            txtDlNo.text = langSession.getPrefsData(
                LanguageConstants.DL_NO,
                "DL No. : "
            ) + " " + dlDetails.bioObj.bioDlno
            if (adharData.pht.isNullOrEmpty() || adharData.pht == "") {
                roundCardViewIn.visibility = View.GONE
            } else {
                roundCardViewIn.visibility = View.VISIBLE
                imageView.setImageBitmap(Utility.decodeBase64Bitmap(adharData.pht))
            }
        } catch (e: Exception) {
        }

        next.setOnClickListener {
            d.dismiss()
            try {
                val intent = Intent(mContext, ConfirmMobNo::class.java)

                intent.putExtra("aadharData", adharData)
                intent.putExtra("DLDetails", dlDetails)
                intent.putExtra("DL", dlNo)
                intent.putExtra("dob", dob)
                intent.putExtra("aadhaarLastFourDigitMobileNo", aadhaarLastFourDigitMobileNo)
                startActivity(intent)
                finish()

            } catch (e: Exception) {
            }
        }

        close.setOnClickListener {
            d.dismiss()
        }

        d.show()

    }

    private fun aadharDetails() {
        val d = Dialog(mContext)
        d.setContentView(R.layout.user_adhar_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txtDlHolder = d.findViewById(R.id.tv_dl_holder_name) as AppCompatTextView
        val txtD = d.findViewById(R.id.txt_dob) as AppCompatTextView
        val tvRel = d.findViewById(R.id.tv_rel) as AppCompatTextView
        val tvGen = d.findViewById(R.id.tv_gen) as AppCompatTextView

        txtDlHolder.text =
            langSession.getPrefsData(LanguageConstants.Name_text, getString(R.string.name))
        txtD.text =
            langSession.getPrefsData(LanguageConstants.LBL_DOB, getString(R.string.date_of_birth))
        tvRel.text =
            langSession.getPrefsData(LanguageConstants.RELATION, getString(R.string.relative_name))
        tvGen.text =
            langSession.getPrefsData(LanguageConstants.appl_gender, getString(R.string.gender))

        val txtDlHolderName = d.findViewById(R.id.txt_dl_holder_name) as AppCompatTextView
        val txtDob = d.findViewById(R.id.txt_dob_value) as AppCompatTextView
        val txtRelation = d.findViewById(R.id.txt_relation) as AppCompatTextView
        val txtGender = d.findViewById(R.id.txt_gender) as AppCompatTextView
        val close = d.findViewById(R.id.close_request) as CustomWegetLayout
        val next = d.findViewById(R.id.next_request) as CustomWegetLayout
        val imageView = d.findViewById(R.id.iv_report_traffic_violation_icon_in) as ImageView
        val roundCardViewIn = d.findViewById(R.id.round_card_view_in) as CardView
        val txtDlNo = d.findViewById(R.id.txt_dl_no) as TextView

        close.text =
            langSession.getPrefsData(LanguageConstants.VAHAN_BTN_CANCEL, getString(R.string.cancel))
        next.text =
            langSession.getPrefsData(LanguageConstants.BUTTON_PROCEED, getString(R.string.proceed))

        try {
            txtDlHolderName.text = aadhaarData.name!!.trim()
            txtDob.text = aadhaarData.dob
            txtRelation.text = aadhaarData.careOf.trim()

            if (aadhaarData.gender.trim() == "M") {
                txtGender.text = "Male"
            } else {
                txtGender.text = "Female"
            }

            txtDlNo.text = langSession.getPrefsData(
                LanguageConstants.DL_NO,
                "DL No. : "
            ) + " " + dlDetails.bioObj.bioDlno
            if (aadhaarData.pht.isNullOrEmpty() || aadhaarData.pht == "") {
                roundCardViewIn.visibility =
                    View.GONE
            } else {
                roundCardViewIn.visibility =
                    View.VISIBLE
                imageView.setImageBitmap(
                    Utility.decodeBase64Bitmap(aadhaarData.pht)
                )
            }


        } catch (e: Exception) {
        }

        next.setOnClickListener {
            d.dismiss()
            try {
                val intent = Intent(mContext, ConfirmMobNo::class.java)
                intent.putExtra("aadharData", aadhaarData)
                intent.putExtra("DLDetails", dlDetails)
                intent.putExtra("DL", dlNo)
                intent.putExtra("dob", dob)
                intent.putExtra("aadhaarLastFourDigitMobileNo", aadhaarLastFourDigitMobileNo)
                startActivity(intent)
                finish()

            } catch (e: Exception) {
            }
        }

        close.setOnClickListener {
            d.dismiss()
        }

        d.show()

    }

    private fun clickListner() {

        binding.txtReset.setOnClickListener {
            binding.etOtp.text.clear()
        }

        binding.txtServiceSubmit.setOnClickListener {
            if (binding.etOtp.text.isEmpty() && binding.adharRadio.isChecked) {
                pop_up_msg(
                    this, langSession.getPrefsData(
                        LanguageConstants.aadhar_number_error_msg,
                        "Please enter aadhaar number"
                    )
                )
            } else if (binding.etOtp.text.length < 12 && binding.adharRadio.isChecked) {
                pop_up_msg(
                    this, langSession.getPrefsData(
                        LanguageConstants.valid_aadhaar_no,
                        "Please enter the valid Aadhaar Number"
                    )
                )
            } else if (binding.etOtp.text.length > 12 && binding.adharRadio.isChecked) {
                pop_up_msg(
                    this, langSession.getPrefsData(
                        LanguageConstants.valid_aadhaar_no,
                        "Please enter the valid Aadhaar Number"
                    )
                )
            } else if (binding.etOtp.text.isEmpty() && binding.vidRadio.isChecked) {
                pop_up_msg(
                    this, langSession.getPrefsData(
                        LanguageConstants.enter_virtual_id,
                        "Please enter the Virtual Id"
                    )
                )
            } else if (binding.etOtp.text.length < 16 && binding.vidRadio.isChecked) {
                pop_up_msg(
                    this, langSession.getPrefsData(
                        LanguageConstants.enter_valid_virtual_id,
                        "Please enter the valid Virtual Id"
                    )
                )
            } else if (!binding.decKyc.isChecked && binding.vidRadio.isChecked) {
                pop_up_msg(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.agree_with_kyc,
                        "Please agree with VID based e-KYC consent"
                    ),
                )
            } else if (!binding.decKyc.isChecked && binding.adharRadio.isChecked) {
                pop_up_msg(
                    this, langSession.getPrefsData(
                        LanguageConstants.agree_with_adhar_bases_kyc,
                        "Please agree with Aadhaar based e-KYC consent"
                    )
                )
            } else {
                pDialog.show()

                try {
                    // new API changes
                    val rnd = SecureRandom()
                    val number: Int = rnd.nextInt(9999999999.toInt())
                    nk = SarathiAdhrToken.generateToken(mContext)!!
                    mAadharViewModel2.newRepo(
                        encryptAadhaar(binding.etOtp.text.toString().trim()),
                        LanguageConstants.adharKey,
                        nk,
                        number.toString(),
                        sarthiSession.getStateCode(),
                        serviceCode.toString()
                    )

                    /*
                                        val clNumber = binding.etOtp.text.toString().trim().toByteArray(charset("UTF-8"))
                                        val aadharBase64 = android.util.Base64.encodeToString(clNumber, android.util.Base64.DEFAULT)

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

                } catch (e: Exception) {
                }
            }
        }
    }

    private fun initFun() {

        sessionManager = UserSessionManager(this)
        langSession = LanguageKeySession(this)
        retrofitService_one = EkYCService.getInstance(this)
        retrofitServiceVahan = VahanProService.getInstance(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        // new API changes
        napixViewModel = ViewModelProvider(
            this,
            NapixViewModelFactory(NapixRepoitory(napixService))
        )[NapixViewModel::class.java]
        napixViewModel.getNapixSarathi()

        napixViewModel.getTokenLiveData.observe(this, Observer {
            try {
                Log.d("sartoken", it.access_token)
                LanguageConstants.sarathi_aadhar_token = it.access_token
            } catch (e: Exception) {
            }
        })

        when {
            sarthiSession.getCode() == "1" -> {
                serviceCode = 514
            }

            sarthiSession.getCode() == "2" -> {
                serviceCode = 513
            }

            sarthiSession.getCode() == "3" -> {
                serviceCode = 515
            }

            sarthiSession.getCode() == "4" -> {
                serviceCode = 525
            }

            sarthiSession.getCode() == "5" -> {
                serviceCode = 523
            }

            sarthiSession.getCode() == "6" -> {
                serviceCode = 516
            }

            else -> {
                serviceCode = sarthiSession.getCode().toInt()
            }
        }

        if (intent != null) {
            dlDetails = intent.getSerializableExtra("DLDetails") as DldetobjX
            dob = dlDetails.bioObj.bioDob
            dlNo = dlDetails.dlobj.dlLicno.trim()

            Log.d("d11", dob!!)
        }

        binding.txtDlNumber.text = dlNo!!.trim()

        retrofitService = DlServiceInt.getDlInstance(mContext)
        dlServicesViewModel = ViewModelProvider(
            this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        )[DlServicesViewModel::class.java]

        mView = ViewModelProvider(
            this,
            SarthiEkycViewFactory(SarthiEkycRespository(retrofitService_one))
        )[SarthiEkycViewModel::class.java]

        viewModelv1 = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitServiceVahan))
        )[VahanProViewModle::class.java]

        mAadharInterface2 = AdrInterface.getSarInstance(mContext)
        mAadharViewModel2 = ViewModelProvider(
            this,
            AdrFactory(AdrRepo(mAadharInterface2))
        )[AdhrViewModel::class.java]

        binding.txtDlNumber.text = dlNo
        binding.mvvmId.serviceLabel.text = sarthiSession.getName()

    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }

    fun validate_otp(context: Context, mobile_no: String) {

        dial = Dialog(context)
        dial.setContentView(R.layout.validateotp)
        dial.setCanceledOnTouchOutside(false)
        dial.setCancelable(false)
        dial.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val ok_button = dial.findViewById(R.id.pop_up_close) as ImageView
        val resendOtp = dial.findViewById(R.id.resendOtp) as TextView
        val shownPin = dial.findViewById(R.id.showmpin) as ImageView
        val submitOtp = dial.findViewById(R.id.submitOtp) as TextView
        val enterOtp = dial.findViewById(R.id.enterOtp) as EditText
        val time_text = dial.findViewById(R.id.time_text) as TextView
        val txt_reset = dial.findViewById(R.id.txt_reset) as TextView
        val disPlay_mobile = dial.findViewById(R.id.disPlay_mobile) as TextView
        val pop_up_close = dial.findViewById(R.id.pop_up_close) as ImageView

        val disPlay = dial.findViewById(R.id.disPlay) as TextView
        val otpText = dial.findViewById(R.id.enter_otp_txt) as TextView

        txt_reset.text = langSession.getPrefsData(
            LanguageConstants.BTN_RESET,
            getString(R.string.reset)
        )


        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

        submitOtp.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_BTN_SUBMIT,
            getString(R.string.submit)
        )
        resendOtp.text = langSession.getPrefsData(
            LanguageConstants.LABEL_RESEND_OTP,
            getString(R.string.resend_otp)
        )

        disPlay.text = langSession.getPrefsData(
            LanguageConstants.OTP_VERIFICATION,
            getString(R.string.otp_verification)
        )
        otpText.text = langSession.getPrefsData(
            LanguageConstants.LABEL_DL_SERV_ENTER_OTP,
            context.getString(R.string.enter_otp)
        )
        enterOtp.hint = langSession.getPrefsData(
            LanguageConstants.LABEL_DL_SERV_ENTER_OTP,
            context.getString(R.string.enter_otp)
        )


        pop_up_close.setOnClickListener {
            dial.dismiss()
        }
        try {
            disPlay_mobile.text =
                langSession.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    context.getString(R.string.otp_sent)
                ) + "\n" + "+91-XXXXXX$mobile_no"
        } catch (e: Exception) {
            disPlay_mobile.text =
                langSession.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    context.getString(R.string.otp_sent)
                )

        }


        object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                time_text.text = "Time remaining : " + millisUntilFinished / 1000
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
            try {
                pDialog.show()

                object : CountDownTimer(30000, 1000) {
                    override fun onTick(millisUntilFinished: Long) {
                        time_text.text = "Time remaining : " + millisUntilFinished / 1000
                        resendOtp.visibility = View.GONE
                        time_text.visibility = View.VISIBLE
                    }

                    override fun onFinish() {
                        resendOtp.visibility = View.VISIBLE
                        time_text.text = "0"
                        time_text.visibility = View.GONE
                    }
                }.start()


                val clNumber = binding.etOtp.text.toString().trim().toByteArray(charset("UTF-8"))
                val aadharBase64 =
                    android.util.Base64.encodeToString(clNumber, android.util.Base64.DEFAULT)

                val rnd = Random()
                val number: Int = rnd.nextInt(9999999999.toInt())

                // new API changes
                nk = SarathiAdhrToken.generateToken(this@MobUpdateAdhar)!!
                mAadharViewModel2.newRepo(
                    encryptAadhaar(binding.etOtp.text.toString().trim()),
                    LanguageConstants.adharKey,
                    nk,
                    number.toString(),
                    sarthiSession.getStateCode(),
                    serviceCode.toString()
                )

                /*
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

            } catch (e: Exception) {
            }

        }

        submitOtp.setOnClickListener {

            try {
                val otp = enterOtp.text.toString()

                when {
                    otp.isEmpty() -> {

                        Toast.makeText(
                            this,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_ENTR_OTP,
                                getString(R.string.pls_enter_otp)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()


                    }

                    otp.length < 6 -> {
                        Toast.makeText(
                            this,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_ENTR_VAL_OTP,
                                getString(R.string.pls_enter_valid_otp)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()

                    }

                    else -> {
                        pDialog.show()
                        // new API changes
                        mAadharViewModel2.userDetails(
                            encryptAadhaar(binding.etOtp.text.toString().trim()),
                            LanguageConstants.adharKey,
                            enterOtp.text.toString(),
                            txnNo.toString(),
                            nk,
                            sarthiSession.getStateCode(),
                            serviceCode.toString(),
                            eKYCId
                        )

                        /*
                                                val clNumber =  binding.etOtp.text.toString().trim().toByteArray(charset("UTF-8"))
                                                val aadharBase64 = android.util.Base64.encodeToString(
                                                    clNumber,
                                                    android.util.Base64.DEFAULT
                                                )

                                                mAadharViewModel2.doAadhaarRequest(
                                                    aadharBase64, false, false, true, true,
                                                    "987612345", txnNo!!, enterOtp.text.toString(), true
                                                )
                        */
                    }
                }


                ok_button.setOnClickListener {
                    dial.dismiss()
                }

            } catch (e: Exception) {
            }
        }
        dial.show()
    }

    fun formtDate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd")
        val d = SimpleDateFormat("dd-MMM-yyyy")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }
}