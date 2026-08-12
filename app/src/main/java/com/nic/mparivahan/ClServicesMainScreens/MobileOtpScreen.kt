package com.nic.mparivahan.ClServicesMainScreens

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.text.Editable
import android.text.TextWatcher
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServices.View.ChangeNameCl
import com.nic.mparivahan.ClServices.View.ChangeOfAddressCl
import com.nic.mparivahan.ClServices.View.DuplicateCl
import com.nic.mparivahan.ClServices.View.RenewalCl
import com.nic.mparivahan.ClServices.View.clAdharMobUpdate.ClMobUpdateAdhar
import com.nic.mparivahan.ClServices.View.clobileupdate.ClMobileUpdateActivity
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityMobileOtpScreenBinding
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.utilities.Utility
import java.text.SimpleDateFormat
import java.util.*

class MobileOtpScreen : AppCompatActivity() {

    private lateinit var mbBinding: ActivityMobileOtpScreenBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession

    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt
    lateinit var sessionManager: UserSessionManager

    var record_id: String? = null

    lateinit var txt_reset: TextView
    lateinit var submitOtp: TextView

    lateinit var dlValue: String
    lateinit var dobValue: String
    lateinit var fatherName: String
    lateinit var clName: String
    lateinit var clPhoto: String

    lateinit var rtoCode: String
    lateinit var rtoName: String
    lateinit var stateCode: String
    lateinit var stateName: String

    var address: String = ""
    var issuing_authority: String = ""
    var validity: String = ""
    var cl_Status: String = ""
    var mobNo: String = ""

    lateinit var mobileNumber: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mbBinding = ActivityMobileOtpScreenBinding.inflate(layoutInflater)
        setContentView(mbBinding.root)

        initFun()
        LanguageChange.clMobile(this, mbBinding)

        mbBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        mbBinding.generateOtp.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {

                if (mbBinding.iHaveTerms.isChecked) {
                    if (mbBinding.mobNumber.text.toString().length < 10 && mbBinding.mobNumber.isFocusable) {
                        pop_up_msg(
                                langSession.getPrefsData(
                                        LanguageConstants.LABEL_,
                                        getString(R.string.enter_mobile_no)
                                )!!
                        )

                    } else if (mbBinding.mobNumber.isFocusable && !UtilityUserAccout.isMobileValid(mbBinding.mobNumber.text.toString())) {
                        pop_up_msg(
                                langSession.getPrefsData(
                                        LanguageConstants.LABEL_,
                                        getString(R.string.enter_mobile_no)
                                )!!
                        )
                    } else {
                        pDialog.show()
                        dlServicesViewModel.getSendOtpResult(
                                this@MobileOtpScreen,
                                mobNo,
                                sessionManager.getID()
                        )
                    }

                } else {
                    pop_up_msg(
                            langSession.getPrefsData(
                                    LanguageConstants.PLZ_ACCEPT_TERM_CONDITIONS,
                                    getString(R.string.pls_enter_term_conditions)
                            )
                    )
                }

            } else {
                Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                        ),
                        Toast.LENGTH_SHORT
                ).show()
            }
        }

        dlServicesViewModel.getSendOtpResponse.observe(this) {

            pDialog.dismiss()

            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {

                    record_id = it.recordId.toString()
                    validate_otp(this, mobNo.trim())

                } else if (it.statusCode.equals(MultiServiceConstants.AL099, ignoreCase = true)) {
                    UtilityUserAccout.ValidationDiloge(this, it.statusDesc)
                } else {
                    pop_up_msg(it.statusDesc)
                }
            } catch (e: Exception) {

                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.LABEL_WENT_WRONG,
                                getString(R.string.something_please_try_after_some_time)
                        )!!
                )
            }
        }

        dlServicesViewModel.otpverifyResult.observe(this) {
            Log.e("sub", it.toString())
            //pDialog.dismiss()
            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {
                    when {
                        sarthiSession.getCode() == MultiServiceConstants.FFN -> {
                            val intent = Intent(this, ChangeNameCl::class.java)
                            intNew(intent)
                        }

                        sarthiSession.getCode() == MultiServiceConstants.FFT -> {
                            val intent = Intent(this, RenewalCl::class.java)
                            intNew(intent)
                        }

                        sarthiSession.getCode() == MultiServiceConstants.FFTH -> {
                            val intent = Intent(this, ChangeOfAddressCl::class.java)
                            intNew(intent)
                        }

                        else -> {
                            val intent = Intent(this, DuplicateCl::class.java)
                            intNew(intent)
                        }
                    }
                } else {
                    pop_up_msg(it.statusDesc)
                }

            } catch (e: Exception) {
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.LABEL_WENT_WRONG,
                                getString(R.string.something_please_try_after_some_time)
                        )!!
                )
            }

        }

        mbBinding.resetButton.setOnClickListener {
            if (mbBinding.mobNumber.isFocusable) {
                mbBinding.mobNumber.setText("")
            }
            mbBinding.iHaveTerms.isChecked = false
        }

        mbBinding.agreeTermCond.setOnClickListener {
            val dialog = Dialog(mContext)
            dialog.setContentView(R.layout.term_cond_dialog)
            dialog.let {
                val width = ViewGroup.LayoutParams.MATCH_PARENT
                val height = ViewGroup.LayoutParams.MATCH_PARENT
                it.window?.setLayout(width, height)
            }

            dialog.setCanceledOnTouchOutside(true)
            dialog.setCancelable(true)
            val aboutUsUrl: String = NapixCons.getNapixPages() + Contstant.base_language + MultiServiceConstants.html_page

            val cancelIv: ImageView = dialog.findViewById(R.id.cancelIv)
            val termConditionWv: WebView = dialog.findViewById(R.id.termConditionWv)

            cancelIv.setOnClickListener {
                dialog.dismiss()
            }

            termConditionWv.loadUrl(aboutUsUrl)
            dialog.show()
        }

        mbBinding.updateMob.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {

                // Aadhar Mobile Changes

                /*
                                val clMobileUpdate = ClMobileUpdateActivity()
                                clMobileUpdate.startCl(this, dlValue, formatdate(dobValue), rtoCode, mobileNumber)
                */
                try {
                    val intent = Intent(this, ClMobUpdateAdhar::class.java)
                    intent.putExtra(MultiServiceConstants.dlValue, dlValue)
                    intent.putExtra(MultiServiceConstants.dobValue, formatdate(dobValue))
                    startActivity(intent)
                } catch (e: Exception) {
                }
            } else {
                Toast.makeText(

                        applicationContext,
                        langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                        ),
                        Toast.LENGTH_LONG
                ).show()
            }
        }

        // Aadhar Mobile Changes
        SContant.clUpdateMobile = ""

    }

    override fun onResume() {
        super.onResume()

        // Aadhar Mobile Changes

        try {

            if (SContant.clUpdateMobile.length > 8) {
                //mbBinding.mobNumber.setText("XXXXXX" + SContant.clUpdateMobile.substring(6, 10))
                mbBinding.mobNumber.setText(SContant.clUpdateMobile)
                mobNo = SContant.clUpdateMobile.trim()
            }
        } catch (e: Exception) {

        }

        mbBinding.mobNumber.isFocusable = mbBinding.mobNumber.text.toString().length <= 8

    }


    private fun intNew(intent: Intent) {

        try {
            intent.putExtra(MultiServiceConstants.dlValue, dlValue)
            intent.putExtra(MultiServiceConstants.dobValue, dobValue)
            intent.putExtra(MultiServiceConstants.fatherName, fatherName)
            intent.putExtra(MultiServiceConstants.clName, clName)
            intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
            intent.putExtra(MultiServiceConstants.stateCode, stateCode)
            intent.putExtra(MultiServiceConstants.rtoCode, rtoCode)
            intent.putExtra(MultiServiceConstants.rtoName, rtoName)
            intent.putExtra(MultiServiceConstants.stateName, stateName)
            intent.putExtra(MultiServiceConstants.Mobile_no, mobNo)

            intent.putExtra(MultiServiceConstants.address, address)
            intent.putExtra(MultiServiceConstants.validity, validity)
            intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority)
            intent.putExtra(MultiServiceConstants.cl_Status, cl_Status)

            startActivity(intent)
            finish()

        } catch (e: Exception) {
        }

    }

    @SuppressLint("SetTextI18n")
    private fun initFun() {

        mContext = this@MobileOtpScreen
        langSession = LanguageKeySession(mContext)
        sessionManager = UserSessionManager(mContext)
        sarthiSession = SarthiSession(mContext)

        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
                langSession.getPrefsData(
                        LanguageConstants.label_challan_please_wait,
                        getString(R.string.please_wait)
                )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        retrofitService = DlServiceInt.getDlInstance(this@MobileOtpScreen)

        dlServicesViewModel = ViewModelProvider(
                this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        ).get(DlServicesViewModel::class.java)

        try {
            dobValue = intent.getStringExtra(MultiServiceConstants.dobValue).toString()
            dlValue = intent.getStringExtra(MultiServiceConstants.dlValue).toString()
            fatherName = intent.getStringExtra(MultiServiceConstants.fatherName).toString()
            clName = intent.getStringExtra(MultiServiceConstants.clName).toString()
            clPhoto = intent.getStringExtra(MultiServiceConstants.clPhoto).toString()

            rtoCode = intent.getStringExtra(MultiServiceConstants.rtoCode).toString()
            rtoName = intent.getStringExtra(MultiServiceConstants.rtoName).toString()
            stateCode = intent.getStringExtra(MultiServiceConstants.stateCode).toString()
            stateName = intent.getStringExtra(MultiServiceConstants.stateName).toString()

            mobNo = intent.getStringExtra(MultiServiceConstants.mobileNumber).toString()

            mbBinding.dlNumber.text = dlValue.trim()

            mbBinding.tvClDetails.text = "CL No : $dlValue"

            mbBinding.mHeader.serviceLabel.text = sarthiSession.getName()

            if (clPhoto.isNullOrEmpty()) {
                mbBinding.mHeader.roundCardView.visibility = View.GONE
            } else {
                mbBinding.mHeader.roundCardView.visibility = View.VISIBLE
                mbBinding.mHeader.ivReportTrafficViolationIcon.setImageBitmap(
                        Utility.decodeBase64Bitmap(
                                clPhoto
                        )
                )
            }

            address = intent.getStringExtra(MultiServiceConstants.address).toString()
            validity = intent.getStringExtra(MultiServiceConstants.validity).toString()
            issuing_authority = intent.getStringExtra(MultiServiceConstants.issuing_authority).toString()
            cl_Status = intent.getStringExtra(MultiServiceConstants.cl_Status).toString()

            mobileNumber = intent.getStringExtra(MultiServiceConstants.mobileNumber).toString()
/*
            if (!mobileNumber.isNullOrEmpty()) {
                mbBinding.mobNumber.setText(mobileNumber)
            }
*/
        } catch (e: Exception) {
            e.printStackTrace()
        }

        if (!mobNo.isNullOrEmpty()) {
            try {
                Log.d("dob_Call_1111", mobNo)
                //mbBinding.mobNumber.setText("XXXXXX" + mobNo.substring(6, 10))
                mbBinding.mobNumber.setText(mobNo.trim())
            } catch (e: Exception) {
                mbBinding.mobNumber.text = null
            }
        }

    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.setCanceledOnTouchOutside(false)
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK,
                MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }

        d.show()
    }

    @SuppressLint("SetTextI18n")
    fun validate_otp(context: Context, mobile_no: String) {
        val d = Dialog(context)
        d.setContentView(R.layout.validateotp)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


        val ok_button = d.findViewById(R.id.pop_up_close) as ImageView
        val resendOtp = d.findViewById(R.id.resendOtp) as TextView
        val shownPin = d.findViewById(R.id.showmpin) as ImageView
        submitOtp = d.findViewById(R.id.submitOtp) as TextView
        val enterOtp = d.findViewById(R.id.enterOtp) as EditText
        val time_text = d.findViewById(R.id.time_text) as TextView
        txt_reset = d.findViewById(R.id.txt_reset) as TextView
        val disPlay_mobile = d.findViewById(R.id.disPlay_mobile) as TextView

        val disPlay = d.findViewById(R.id.disPlay) as TextView
        val enter_otp_txt = d.findViewById(R.id.enter_otp_txt) as TextView

        disPlay.text = langSession.getPrefsData(
                LanguageConstants.OTP_VERIFICATION,
                getString(R.string.otp_verification)
        )
        submitOtp.text =
                langSession.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT, getString(R.string.submit))
        txt_reset.text =
                langSession.getPrefsData(LanguageConstants.BTN_RESET, getString(R.string.reset))
        resendOtp.text = langSession.getPrefsData(
                LanguageConstants.LABEL_RESEND_OTP,
                getString(R.string.resend_otp)
        )
        enterOtp.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                getString(R.string.enter_otp)
        )
        enter_otp_txt.text = langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                getString(R.string.enter_otp)
        )
        try {

            if (mobile_no.length == 10) {
                //disPlay_mobile.setText("OTP has been sent to your Mobile\n+91 - XXXXXX" + mobile_no.substring(6, 10))
                disPlay_mobile.setText(
                        langSession.getPrefsData(
                                LanguageConstants.label_otp_sent_to_mobile,
                                getString(R.string.otp_sent)
                        ) + "\n+91 - XXXXXX" + mobile_no.substring(6, 10)
                )
            } else {
                //disPlay_mobile.text = "OTP has been sent to your Mobile"
                disPlay_mobile.text = langSession.getPrefsData(
                        LanguageConstants.label_otp_sent_to_mobile,
                        getString(R.string.otp_sent)
                )
            }

        } catch (e: Exception) {
            //disPlay_mobile.text = "OTP has been sent to your Mobile"
            disPlay_mobile.text = langSession.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    getString(R.string.otp_sent)
            )

        }

        object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                Log.e("calling", "321")
                //time_text.text = "Time remaining : " + millisUntilFinished / 1000
                time_text.text = langSession.getPrefsData(
                        LanguageConstants.TIME_REMAIN,
                        getString(R.string.time_remaining)
                ) + " : " + millisUntilFinished / 1000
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

            dlServicesViewModel.getOtpResend(this@MobileOtpScreen, record_id.toString())

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    //time_text.text = "Time Remaining : " + millisUntilFinished / 1000
                    time_text.text = langSession.getPrefsData(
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
                            langSession.getPrefsData(
                                    LanguageConstants.LABEL_LOG_ENTR_OTP, getString(R.string.pls_enter_otp)
                            ),
                            Toast.LENGTH_SHORT
                    ).show()
                } else if (enterOtp.text!!.length < 6) {
                    //Toast.makeText(this, "Please enter the valid OTP", Toast.LENGTH_SHORT).show()
                    Toast.makeText(
                            this,
                            langSession.getPrefsData(
                                    LanguageConstants.LABEL_LOG_ENTR_VAL_OTP,
                                    getString(R.string.pls_enter_valid_otp)
                            ),
                            Toast.LENGTH_SHORT
                    ).show()
                } else {


                    dlServicesViewModel.otpVerfication(
                            this@MobileOtpScreen,
                            enterOtp.text.toString(),
                            record_id!!
                    )
                }

            } else {
                Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(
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


    @SuppressLint("SimpleDateFormat")
    fun formatdate(fdate: String): String {
        val datetime: String
        val inputFormat: java.text.DateFormat = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
        val d = SimpleDateFormat(MultiServiceConstants.DD_MMM_YYYY)
        try {
            val convertedDate: Date = inputFormat.parse(fdate)!!
            datetime = d.format(convertedDate)
        } catch (e: Exception) {
            return fdate

        }
        return datetime
    }
}