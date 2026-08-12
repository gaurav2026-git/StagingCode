package com.nic.mparivahan.VahanServices.VahanView

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.provider.Settings
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.webkit.WebView
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatImageView
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_process_with_MobileNO
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.ParcelableData.GenrateDataClass
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.ACTIVITY
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.AUTHMODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.MOBAUTH
import com.nic.mparivahan.VahanServices.VahanModel.GenerateUserVerify
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanVerifyOTPViewModleFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanVerifyOtpViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewM
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewMFactory
import com.nic.mparivahan.VahanServices.updateMobileNo.VahanUpdateMobileActivity
import com.nic.mparivahan.databinding.ActivityVahanGenerateOTPScreenBinding


class VahanGenerateOTPScreenV1 : AppCompatActivity() {
    lateinit var bottom: CoordinatorLayout
    lateinit var generateOtp: AppCompatButton
    lateinit var reset: AppCompatButton
    lateinit var txtVehicleNumber: TextView
    lateinit var term_condition: CheckBox
    lateinit var edit_mobile_number: TextView
    lateinit var mvvm_back: AppCompatImageView
    lateinit var nexGenHolder: RelativeLayout
    lateinit var pDialog: ProgressDialog
    lateinit var viewModel: VahanViewM
    lateinit var retrofitService: VahanServiceConnection
    lateinit var agreeTermCond: MyTextView
    lateinit var session_manger: UserSessionManager
    var serviceSelection_HashMap: HashMap<String, String> = HashMap()
    lateinit var mobile_number: String
    lateinit var selectedServiceTv: TextView
    lateinit var off_code: String
    lateinit var purCode: String
    lateinit var stateCode: String
    lateinit var chassiNo: String

    //Changes for verify OTP
    lateinit var enterMobileTv: TextView
    lateinit var termCndLl: LinearLayout
    lateinit var verifyOtpLl: LinearLayout
    lateinit var disPlay: TextView
    lateinit var enterOtp: EditText
    lateinit var shownPin: ImageView
    lateinit var time_text: MyTextView
    lateinit var resendOtp: MyTextView
    lateinit var verifyOtpBtn: LinearLayout
    lateinit var submitOtp: TextView
    lateinit var txt_reset: TextView
    lateinit var update_mob: TextView
    lateinit var note_text: TextView
    lateinit var viewModelv1: VahanProViewModle
    lateinit var proservice: VahanProService
    lateinit var verifyOtpViewModel: VahanVerifyOtpViewModle
    lateinit var verifyOtpRetrofitService: VahanServiceConnection
    var otpId: String = ""
    var rcNo: String = ""
    var rc_number: String = ""
    lateinit var binding: ActivityVahanGenerateOTPScreenBinding
    lateinit var session: LanguageKeySession

    var flage: String = ""
    var d: Dialog? = null
    private var mobileNoFromApi: String = "NA"
    var toBuyerPurCdFromApplStatus: String? = "0"
    var applicationNoFromApplStatus: String = ""

    @SuppressLint("SetTextI18n", "HardwareIds")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_generate_o_t_p_screen)
        binding = ActivityVahanGenerateOTPScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        session = LanguageKeySession(this)
        bottom = findViewById(R.id.bottom)
        generateOtp = findViewById(R.id.generate_otp)
        reset = findViewById(R.id.reset_button)
        vahan_process_with_MobileNO(this, binding, reset, generateOtp)
        txtVehicleNumber = findViewById(R.id.txt_vehicle_number)
        term_condition = findViewById(R.id.term_condition)
        edit_mobile_number = findViewById(R.id.edit_mobile_number)
        mvvm_back = findViewById(R.id.mvvm_back)
        nexGenHolder = findViewById(R.id.nexGenHolder)
        agreeTermCond = findViewById(R.id.agreeTermCond)
        selectedServiceTv = findViewById(R.id.selectedServiceTv)
        note_text = findViewById(R.id.note_text)
        proservice = VahanProService.getInstance(this)
        d = Dialog(this)

        mvvm_back.setOnClickListener {

            Log.e("TagTest", "calling")
            val vahanIntent = Intent(this, VahanGenerateOTPScreenV1::class.java)
            vahanIntent.putExtra(AUTHMODE, "A")
            vahanIntent.putExtra(ACTIVITY, flage)
            if (serviceSelection_HashMap.containsKey(VContant.M_VALUE)) {
                vahanIntent.putExtra(
                    VContant.M_VALUE,
                    serviceSelection_HashMap[VContant.M_VALUE]
                )
            }
            setResult(RESULT_OK, vahanIntent)
            finish()

        }


        viewModelv1 =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(proservice))
            )[VahanProViewModle::class.java]
        retrofitService = VahanServiceConnection.getInstance(this@VahanGenerateOTPScreenV1)
        verifyOtpRetrofitService = VahanServiceConnection.getInstance(this@VahanGenerateOTPScreenV1)
        enterMobileTv = findViewById(R.id.enterMobileTv)
        termCndLl = findViewById(R.id.termCndLl)
        verifyOtpLl = findViewById(R.id.verifyOtpLl)
        disPlay = findViewById(R.id.disPlay)
        enterOtp = findViewById(R.id.enterOtp)
        shownPin = findViewById(R.id.showmpin)
        time_text = findViewById(R.id.time_text)
        resendOtp = findViewById(R.id.resendOtp)
        verifyOtpBtn = findViewById(R.id.verifyOtpBtn)
        submitOtp = findViewById(R.id.submitOtp)
        txt_reset = findViewById(R.id.txt_reset)
        update_mob = findViewById(R.id.update_mob)
        generateOtp.isEnabled = false
        generateOtp.alpha = .5f
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        session_manger = UserSessionManager(this)
        verifyOtpViewModel = ViewModelProvider(
            this, VahanVerifyOTPViewModleFactory(VahanRepository(verifyOtpRetrofitService))
        )[VahanVerifyOtpViewModle::class.java]
        viewModel =
            ViewModelProvider(
                this,
                VahanViewMFactory(VahanRepository(retrofitService))
            )[VahanViewM::class.java]
        if (intent != null) {
            val mobileAuth = intent.getParcelableExtra<GenrateDataClass>(MOBAUTH)
            rc_number = mobileAuth!!.rc
            serviceSelection_HashMap = mobileAuth.serHashMap
            off_code = mobileAuth.offCode
            purCode = mobileAuth.purCode
            stateCode = mobileAuth.stateCode
            chassiNo = mobileAuth.chassiNo
            flage = mobileAuth.flag
            if (!rc_number.isNullOrEmpty()) {
                txtVehicleNumber.text = rc_number.toString()
            }
            if (intent.hasExtra(VContant.PASS_TO_PUR_CODE_BUYER)) {
                toBuyerPurCdFromApplStatus = intent.getStringExtra(VContant.PASS_TO_PUR_CODE_BUYER)
                Log.e("TOPURCODE", toBuyerPurCdFromApplStatus!!)
            }
            if (intent.hasExtra(VContant.APP_NO)) {
                applicationNoFromApplStatus = intent.getStringExtra(VContant.APP_NO)!!
            }
            callForGetOwnerMobile(viewModelv1)
        }

        /*if (!toBuyerPurCdFromApplStatus.equals("0", true)) {
            binding.aadherTitle.text = session.getPrefsData(
                LanguageConstants.TO_MOBILE_EKYC_MSG,
                getString(R.string.ekyc_to_mobile_msg)
            )
        }*/
        if (serviceSelection_HashMap.size > 0) {
            if (serviceSelection_HashMap.containsKey(VContant.M_VALUE)) {
                binding.topHolder.vahanServiceLable.text = VContant.service_name(this, purCode)
            } else {
                binding.topHolder.vahanServiceLable.text =
                    conditionForLable(serviceSelection_HashMap)
            }
        }
        if (serviceSelection_HashMap.containsKey(VContant.MULTI_SELECT_SERVICE)) {
            binding.topHolder.multiServiceLabel.visibility = View.GONE
        }

        nexGenHolder.setOnClickListener { openHomeActivity() }

        generateOtp.setOnClickListener {
            if (mobileNoFromApi.length < 10) {
                Toast.makeText(this, "Invalid mobile number", Toast.LENGTH_SHORT).show()
            } else {
                pDialog.show()
                var newPurCd = purCode
                if (!toBuyerPurCdFromApplStatus.equals("0", true)) {
                    newPurCd = toBuyerPurCdFromApplStatus!!
                }
                val session = UserSessionManager(this)
                val purList = ArrayList<String>()
                purList.clear()
                purList.add(newPurCd)
                val mId =
                    Settings.Secure.getString(this.contentResolver, Settings.Secure.ANDROID_ID)
                val generateOtp = GenerateUserVerify(
                    " ",
                    "M",
                    chassiNo,
                    mId,
                    "No",
                    " ",
                    session.getMobileNo(),
                    mobileNoFromApi,
                    " ",
                    true,
                    purList,
                    rc_number,
                    stateCode,
                    session.getCitizenToken(),
                    "",
                    session.getID()
                )
                viewModelv1.vahanUserVerifyRequest(this, generateOtp)
            }
        }
        reset.setOnClickListener {
            if (term_condition.isChecked) {
                term_condition.isChecked = false
            }
        }
        update_mob.setOnClickListener {
            val intent = Intent(this, VahanUpdateMobileActivity::class.java)
            startActivity(intent)
            finish()
        }
        term_condition.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                generateOtp.isEnabled = true
                generateOtp.alpha = 1f
            } else if (!isChecked) {
                generateOtp.isEnabled = false
                generateOtp.alpha = .5f
            }
        }

        //get the result of the owner number -->
        viewModelv1.ownerDetails_Livedata.observe(this) {
            try {
                pDialog.dismiss()
                if (!DashUtils.is_Null(it)) {
                    mobile_number = it.toString()
                    if (!mobile_number.isNullOrEmpty() && !mobile_number.equals("null", true)) {
                        val strPattern = "\\d(?=\\d{4})"
                        var mobile_Sec = ""

                        for (phoneNumber in mobile_number) {
                            mobile_Sec =
                                mobile_number.replace("[^0-9]".toRegex(), "")
                                    .replace(strPattern.toRegex(), "X")
                        }
                        mobileNoFromApi = it.toString()
                        edit_mobile_number.text = mobile_Sec
                    } else {
                        edit_mobile_number.text = "NA"
                    }
                }
            } catch (e: Exception) {
                pDialog.dismiss()
                e.printStackTrace()
            }
        }

        viewModelv1.ownerDetails_LivedataError.observe(this) {
            pDialog.dismiss()

        }

        viewModel.getCitizenDetails_livedata.observe(this) {
            try {
                if (it.statusCode.equals("CTZN001", ignoreCase = true)) {
                    viewModel.getSendOtpResult(
                        this,
                        it.mparCitizenUser.ctzMobile.toString(),
                        it.mparCitizenUser.ctzRecordId.toString()
                    )
                } else if (it.statusCode.equals("CTZN099", ignoreCase = true)) {
                    pDialog.dismiss()
                } else {
                    pDialog.dismiss()
                    val toast = Toast.makeText(
                        applicationContext,
                        "Unable to send the OTP, Please try after some times!",
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }
            } catch (error: Exception) {
                error.printStackTrace()
                pDialog.dismiss()
                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to send the OTP, Please try after some times",
                    Toast.LENGTH_LONG
                )
                toast.show()
            }
        }

        viewModelv1.vahanOnlineLiveDataError.observe(this) {
            try {
                pDialog.dismiss()
            } catch (error: Exception) {
                error.printStackTrace()
            }

        }

        viewModelv1.vahanotpstatus.observe(this) {
            try {
                pDialog.dismiss()
                if (it.apiMessage.statusCode == 200) {
                    if (Contstant.Nexgendebug) {
                        validate_otp(
                            this,
                            mobileNoFromApi,
                            it.apiMessage.developerMessage.toString() + " otp :" + it.data.otp.toString()
                        )
                    } else {
                        validate_otp(
                            this,
                            mobileNoFromApi,
                            it.apiMessage.developerMessage.toString()
                        )
                    }
                    rcNo = txtVehicleNumber.text.toString()
                } else {
                    val toast = Toast.makeText(
                        applicationContext,
                        it.apiMessage.developerMessage,
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }

            } catch (error: Exception) {
                error.printStackTrace()
                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to send the OTP, Please try after some times",
                    Toast.LENGTH_LONG
                )

                toast.show()

            }

        }

        viewModelv1.vahanotpstatusError.observe(this) {
            try {
                pDialog.dismiss()
            } catch (error: Exception) {
                error.printStackTrace()
                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to send the OTP, Please try after some times",
                    Toast.LENGTH_LONG
                )
                toast.show()
            }
        }
        viewModel.getSendOtpResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    validate_otp(this, mobileNoFromApi, " ")
                    otpId = it.recordId.toString()
                    rcNo = txtVehicleNumber.text.toString()

                } else if (it.statusCode.equals("AL022", ignoreCase = true)) {
                    val toast = Toast.makeText(
                        applicationContext,
                        it.statusDesc.toString(),
                        Toast.LENGTH_LONG
                    )
                    toast.show()

                } else if (it.statusCode.equals("AL014", ignoreCase = true)) {
                    val toast = Toast.makeText(
                        applicationContext,
                        it.statusDesc.toString(),
                        Toast.LENGTH_LONG
                    )
                    toast.show()

                } else if (it.statusCode.equals("AL099", ignoreCase = true)) {
                    val toast = Toast.makeText(
                        applicationContext,
                        "Unable to send the OTP, Please try after some times!",
                        Toast.LENGTH_LONG
                    )
                    toast.show()

                } else {
                    val toast = Toast.makeText(
                        applicationContext,
                        "Unable to send the OTP, Please try after some times!",
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (error: Exception) {
                //   Log.e("error-1-", it.toString())
                error.printStackTrace()
                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to send the OTP, Please try after some times",
                    Toast.LENGTH_LONG
                )

                toast.show()

            }

        }

        viewModel.errorMessage.observe(this) {
            pDialog.dismiss()
            validate(this, getString(R.string.service_unavable_please_try))
        }


        agreeTermCond.setOnClickListener {
            val dialog = Dialog(this@VahanGenerateOTPScreenV1)
            dialog.setContentView(R.layout.term_cond_dialog)
            dialog.let {
                val width = ViewGroup.LayoutParams.MATCH_PARENT
                val height = ViewGroup.LayoutParams.MATCH_PARENT
                it.window?.setLayout(width, height)
            }

            dialog.setCanceledOnTouchOutside(true)
            dialog.setCancelable(true)

            val aboutUsUrl: String =
                NapixCons.getNapixPages() + session.getlangCode() + "/mparivahan-info-terms-of-use.html"

            val cancelIv: ImageView = dialog.findViewById(R.id.cancelIv)
            val termConditionWv: WebView = dialog.findViewById(R.id.termConditionWv)

            cancelIv.setOnClickListener {
                dialog.dismiss()
            }

            termConditionWv.loadUrl(aboutUsUrl)
            dialog.show()
        }


        // for resend the otp -- >
        resendOtp.setOnClickListener {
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
            verifyOtpViewModel.getOtpResend(this, otpId)
        }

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

        viewModelv1.vahanReSendOTPstatus.observe(this) {
            try {
                pDialog.dismiss()
                if (it.apiMessage.statusCode == 200) {
                    pop_up_msg(
                        this,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_RESEND_OTP,
                            "We have resent the OTP Verification to your mobile number"
                        )
                    )
                } else {
                    pop_up_msg(this, "Unable to send the OTP, Please try after some time")
                }

            } catch (error: Exception) {
                error.printStackTrace()
                pop_up_msg(this, "Unable to send the OTP, Please try after some time")
            }

        }

        submitOtp.setOnClickListener {

            val otp = enterOtp.text.toString()
            when {
                otp.isEmpty() -> {
                    pop_up_msg(
                        this,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP,
                            "Please enter the OTP"
                        )
                    )
                }

                otp.length < 6 -> {
                    pop_up_msg(
                        this, session.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP,
                            "Please enter the valid OTP"
                        )
                    )
                }

                else -> {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                    pDialog.show()
                    verifyOtpViewModel.otpVerfication(this, otp, otpId)
                }
            }
        }

        viewModelv1.vahanOtpVerResult.observe(this) {
            try {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                if (d != null) {
                    d!!.dismiss()
                }
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
                val vahanIntent = Intent(this, VahanGenerateOTPScreenV1::class.java)
                vahanIntent.putExtra(AUTHMODE, "M")
                vahanIntent.putExtra(ACTIVITY, flage)
                if (serviceSelection_HashMap.containsKey(VContant.M_VALUE)) {
                    vahanIntent.putExtra(
                        VContant.M_VALUE,
                        serviceSelection_HashMap[VContant.M_VALUE]
                    )
                }
                setResult(RESULT_OK, vahanIntent)
                finish()

            } catch (error: Exception) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                error.printStackTrace()
                pop_up_msg(
                    this,
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time."
                    )
                )
            }
        }

        viewModelv1.vahanOtpVerResultError.observe(this) {
            pDialog.dismiss()
            if (it.equals("ERROR", true)) {
                pop_up_msg(
                    this,
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time."
                    )
                )
            } else {
                pop_up_msg(this, it)
            }
        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("SetTextI18n")
    fun conditionForLable(serviceSelection_HashMap: java.util.HashMap<String, String>): String {
        Log.e("ServiceSele", serviceSelection_HashMap.toString())
        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_RC)) {
            return LanguageChange.changeMultiLang(this, "Issue of Duplicate RC")
        }
        if (serviceSelection_HashMap.containsKey(VContant.TRANFER_OF_OWNERSHIP)) {

            return LanguageChange.changeMultiLang(this, "Transfer of Ownership")
        }
        if (serviceSelection_HashMap.containsKey(VContant.CHANGE_OF_ADDRESS)) {
            //selectedServiceTv.text = "Change of Address In RC"
            return LanguageChange.changeMultiLang(this, "Change of Address in RC")
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHICATION_TERMINATION)) {
            return LanguageChange.changeMultiLang(this, "Hypothecation Termination")

        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_CONTINUATION)) {
            return LanguageChange.changeMultiLang(this, "Hypothecation Continuation")
        }
        if (serviceSelection_HashMap.containsKey(VContant.HYPOTHECATION_ADDITION)) {
            return LanguageChange.changeMultiLang(this, "Hypothecation Addition")
        }
        if (serviceSelection_HashMap.containsKey(VContant.RCPARTICULAR)) {
            return LanguageChange.changeMultiLang(this, "RC Particulars against Fee")
        }
        if (serviceSelection_HashMap.containsKey(VContant.NOC)) {
            return LanguageChange.changeMultiLang(this, "No Objection Certificate (NOC)")
        }
        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_FITNESS)) {
            return LanguageChange.changeMultiLang(this, "Duplicate Fitness Certificate")
        }
        if (serviceSelection_HashMap.containsKey(VContant.DUPLICATE_PERMIT)) {
            return LanguageChange.changeMultiLang(this, "Duplicate Permit Certificate")
        }
        if (serviceSelection_HashMap.containsKey(VContant.RC_SURRENDER)) {
            return LanguageChange.changeMultiLang(this, "RC Surrender")
        }
        if (serviceSelection_HashMap.containsKey(VContant.RC_CANCALATION)) {
            return LanguageChange.changeMultiLang(this, "RC Cancellation")
        }
        if (serviceSelection_HashMap.containsKey(VContant.PAY_TAX)) {
            return LanguageChange.changeMultiLang(this, "Pay Tax")
        }
        if (serviceSelection_HashMap.containsKey(VContant.PAY_TAXASS)) {
            return LanguageChange.changeMultiLang(this, "Tax Assessment")
        }
        if (serviceSelection_HashMap.containsKey(VContant.RC_RELEASE)) {
            return LanguageChange.changeMultiLang(this, "RC Release")
        }
        if (serviceSelection_HashMap.containsKey(VContant.Temp_Permit)) {
            return LanguageChange.changeMultiLang(this, "Temporary Permit")
        }
        if (serviceSelection_HashMap.containsKey(VContant.NP_Permit)) {
            return LanguageChange.changeMultiLang(this, "Renewal of NP Authorization Permit")
        }
        if (serviceSelection_HashMap.containsKey(VContant.PERMIT_RENEWAL)) {
            return LanguageChange.changeMultiLang(this, "Permit Renewal")
        }
        if (serviceSelection_HashMap.containsKey(VContant.Nominee_Addition)) {
            return LanguageChange.changeMultiLang(this, "Addition of Nominee")
        }
        if (serviceSelection_HashMap.containsKey(VContant.COMPOUND_FEE)) {
            return LanguageChange.changeMultiLang(this, "Compounding Fee Payment")
        }
        if (serviceSelection_HashMap.containsKey(VContant.MISELL_PAYMENT)) {
            return LanguageChange.changeMultiLang(this, "Miscellaneous Fee Payment")
        }
        if (serviceSelection_HashMap.containsKey(VContant.ALTERATION)) {
            return LanguageChange.changeMultiLang(this, "Alteration of Vehicle")
        }
        if (serviceSelection_HashMap.containsKey(VContant.MULTI_SELECT_SERVICE)) {
            return LanguageChange.changeMultiLang(this, "RC Services")
        }
        if (serviceSelection_HashMap.containsKey(VContant.SPEICAL_PERMIT)) {
            return LanguageChange.changeMultiLang(this, "Special Permit")
        }
        if (serviceSelection_HashMap.containsKey(VContant.TRANSFER_OF_PERMIT)) {
            return LanguageChange.changeMultiLang(this, "TransferofPermit")
        }
        return ""
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val tv_title: TextView = d.findViewById(R.id.tv_title)
        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )


        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    // validate the otp -->
    @SuppressLint("SetTextI18n", "HardwareIds")
    fun validate_otp(context: Context, mobile_no: String, developermess: String) {
        d?.setContentView(R.layout.validateotp)
        d?.setCanceledOnTouchOutside(false)
        d?.setCancelable(false)
        d?.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val ok_button: ImageView = d?.findViewById(R.id.pop_up_close)!!
        val resendOtp: TextView = d?.findViewById(R.id.resendOtp)!!
        val shownPin: ImageView = d?.findViewById(R.id.showmpin)!!
        val submitOtp: TextView = d?.findViewById(R.id.submitOtp)!!
        val enterOtp: EditText = d?.findViewById(R.id.enterOtp)!!
        val time_text: TextView = d?.findViewById(R.id.time_text)!!
        val txt_reset: TextView = d?.findViewById(R.id.txt_reset)!!
        val disPlay_mobile: TextView = d?.findViewById(R.id.disPlay_mobile)!!
        val enter_otp_txt: TextView = d?.findViewById(R.id.enter_otp_txt)!!
        val disPlay: TextView = d?.findViewById(R.id.disPlay)!!
        val otpdisplay: TextView = d?.findViewById(R.id.otpdisplay)!!
        if (Contstant.Nexgendebug) {
            Log.e("OTP:", developermess)
            otpdisplay.text = developermess
        }
        val langSession = LanguageKeySession(context)
        enter_otp_txt.text = langSession.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            context.getString(R.string.enter_otp)
        )
        disPlay.text = langSession.getPrefsData(
            LanguageConstants.OTP_VERIFICATION,
            context.getString(R.string.otp_verification)
        )
        submitOtp.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_BTN_SUBMIT,
            context.getString(R.string.submit)
        )
        txt_reset.text =
            langSession.getPrefsData(LanguageConstants.BTN_RESET, context.getString(R.string.reset))
        resendOtp.text = langSession.getPrefsData(
            LanguageConstants.LABEL_RESEND_OTP,
            context.getString(R.string.resend_otp)
        )
        enterOtp.hint = langSession.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            context.getString(R.string.enter_otp)
        )

        val strPattern = "\\d(?=\\d{4})"
        var mobile_Sec = ""

        for (phoneNumber in mobile_no) {
            mobile_Sec =
                mobile_no.replace("[^0-9]".toRegex(), "").replace(strPattern.toRegex(), "X")
        }

        // disPlay_mobile.text = "OTP has been sent to your mobile \n+91 $mobile_Sec"
        if (!Contstant.Nexgendebug) {
            disPlay_mobile.text =
                langSession.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    context.getString(R.string.otp_sent)
                ) + "\n" + "+91 $mobile_Sec"
        }



        object : CountDownTimer(30000, 1000) {
            @SuppressLint("SetTextI18n")
            override fun onTick(millisUntilFinished: Long) {

                time_text.text = langSession.getPrefsData(
                    LanguageConstants.TIME_REMAIN,
                    context.getString(R.string.time_remaining)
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

                    time_text.text = langSession.getPrefsData(
                        LanguageConstants.TIME_REMAIN,
                        context.getString(R.string.time_remaining)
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

            pDialog.show()
            val session = UserSessionManager(this)
            val purList = ArrayList<String>()
            purList.clear()
            var newPurCd = purCode
            if (!toBuyerPurCdFromApplStatus.equals("0", true)) {
                newPurCd = toBuyerPurCdFromApplStatus!!
            }
            purList.add(newPurCd)
            val mId = Settings.Secure.getString(this.contentResolver, Settings.Secure.ANDROID_ID)
            val generateOtp = GenerateUserVerify(
                " ",
                "M",
                chassiNo,
                mId,
                "No",
                " ",
                session.getMobileNo(),
                mobileNoFromApi,
                " ",
                true,
                purList,
                rc_number,
                stateCode,
                session.getCitizenToken(),
                "",
                session.getID()
            )
            viewModelv1.vahanResendOtp(this, generateOtp)
        }



        submitOtp.setOnClickListener {
            val otp = enterOtp.text.toString()
            when {
                otp.isEmpty() -> {

                    Toast.makeText(
                        context,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP,
                            context.getString(R.string.pls_enter_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                }

                otp.length < 4 -> {
                    Toast.makeText(
                        context,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_VAL_OTP, "Please enter the valid OTP"
                        ),
                        Toast.LENGTH_SHORT
                    ).show()

                }

                else -> {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                    pDialog.show()
                    var newPurCd = purCode
                    if (!toBuyerPurCdFromApplStatus.equals("0", true)) {
                        newPurCd = toBuyerPurCdFromApplStatus!!
                    }
                    val session = UserSessionManager(this)
                    viewModelv1.vahanVerifyOtp(
                        this,
                        mobile_no,
                        rc_number,
                        stateCode,
                        "M",
                        newPurCd,
                        otp,
                        "",
                        session.getID(),
                        chassiNo
                    )
                }
            }

        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

        ok_button.setOnClickListener {
            d?.dismiss()
            // finish()
        }
        d?.show()
    }


    fun callForGetOwnerMobile(viewModelv1: VahanProViewModle) {
        pDialog.show()
        var newPurCd = purCode
        if (!toBuyerPurCdFromApplStatus.equals("0", true)) {
            newPurCd = toBuyerPurCdFromApplStatus!!
        }
        viewModelv1.getOwnerdetails(this, rc_number, stateCode, chassiNo, off_code, newPurCd)
    }


}