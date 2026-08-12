package com.nic.mparivahan.LLMainScreen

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
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.LLMainScreen.LlAdharMobUpdate.LlMobUpdateAdhar
import com.nic.mparivahan.LLMainScreen.LlMobileUpdate.LlMobileUpdateActivity
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.LLServices.UI.ChangeAddressLL
import com.nic.mparivahan.LLServices.UI.ChangeNameLL
import com.nic.mparivahan.LLServices.UI.DuplicateLL
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityLlMobileOtpBinding
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import java.text.SimpleDateFormat
import java.util.Date

class LlMobileOtp : AppCompatActivity() {

    private lateinit var mbBinding: ActivityLlMobileOtpBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession

    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt
    lateinit var sessionManager: UserSessionManager

    var record_id: String? = null
    var mobNo: String? = ""

    lateinit var txt_reset: TextView
    lateinit var submitOtp: TextView
    lateinit var llDetails: FetchLlDetails

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_ll_mobile_otp)

        mbBinding = ActivityLlMobileOtpBinding.inflate(layoutInflater)
        setContentView(mbBinding.root)

        initFun()
        LanguageChange.llMobile(this, mbBinding)

        mbBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        mbBinding.mobNumber.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
            }

            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (s.length >= 9) {
                    mobNo = mbBinding.mobNumber.text.toString()
                    mbBinding.generateOtp.alpha = 1f
                } else {
                    mobNo = ""
                    mbBinding.generateOtp.alpha = .6f
                }
            }
        })

        mbBinding.generateOtp.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {

                if (mbBinding.iHaveTerms.isChecked) {
                    if (mbBinding.mobNumber.text.toString().length < 10) {
                        pop_up_msg(
                                langSession.getPrefsData(
                                        LanguageConstants.LABEL_,
                                        getString(R.string.enter_mobile_no)
                                )!!
                        )

                    } else if (!UtilityUserAccout.isMobileValid(mbBinding.mobNumber.text.toString())) {
                        pop_up_msg(
                                langSession.getPrefsData(
                                        LanguageConstants.LABEL_,
                                        getString(R.string.enter_mobile_no)
                                )!!
                        )
                    } else {
                        pDialog.show()
                        dlServicesViewModel.getSendOtpResult(this@LlMobileOtp,
                                mobNo!!,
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
                    validate_otp(this, mobNo!!)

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

        dlServicesViewModel.otpverifyResult.observe(this, androidx.lifecycle.Observer {
            Log.e("sub", it.toString())
            //pDialog.dismiss()

            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {

                    when {
                        sarthiSession.getCode() == MultiServiceConstants.FSF -> {
                            val intent = Intent(this, ChangeNameLL::class.java)
                            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                            intent.putExtra(MultiServiceConstants.Mobile_no, mobNo)
                            startActivity(intent)
                            finish()
                        }

                        sarthiSession.getCode() == MultiServiceConstants.FZF -> {
                            val intent = Intent(this, ChangeAddressLL::class.java)
                            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                            intent.putExtra(MultiServiceConstants.Mobile_no, mobNo)
                            startActivity(intent)
                            finish()
                        }

                        sarthiSession.getCode() == MultiServiceConstants.FZT -> {
                            val intent = Intent(this, DuplicateLL::class.java)
                            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                            intent.putExtra(MultiServiceConstants.Mobile_no, mbBinding.mobNumber.text.toString().trim())
                            startActivity(intent)
                            finish()
                        }

                        else -> {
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

        })

        mbBinding.resetButton.setOnClickListener {
            mbBinding.mobNumber.setText("")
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
            val aboutUsUrl: String =
                    NapixCons.getNapixPages() + Contstant.base_language + MultiServiceConstants.html_page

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
                /*
                                                val mLlMobileUpdateActivity = LlMobileUpdateActivity()
                                                llDetails.DateOfBirth = formatdate(llDetails.DateOfBirth)
                                                mLlMobileUpdateActivity.startLl(this, llDetails)
                */
                // Aadhar Mobile Changes
                try {
                    val intent = Intent(mContext, LlMobUpdateAdhar::class.java)
                    intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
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
        SContant.llUpdateMobile = ""

        if (!mobNo.isNullOrEmpty()) {
            try {
                //mbBinding.mobNumber.setText("XXXXXX" + mobNo!!.substring(6, 10))
                mbBinding.mobNumber.setText(mobNo!!.trim())
            } catch (e: Exception) {
                mbBinding.mobNumber.text = null
            }
        }

    }

    override fun onResume() {
        super.onResume()

        // Aadhar Mobile Changes
        try {
            if (SContant.llUpdateMobile.length > 8) {
                mbBinding.mobNumber.setText(SContant.llUpdateMobile)
                mobNo = SContant.llUpdateMobile.trim()
            }
        } catch (e: Exception) {

        }

        mbBinding.mobNumber.isFocusable = mbBinding.mobNumber.text.toString().length <= 8

    }

    private fun initFun() {

        mContext = this@LlMobileOtp
        langSession = LanguageKeySession(mContext)
        sessionManager = UserSessionManager(mContext)
        sarthiSession = SarthiSession(mContext)

        mbBinding.mHeader.serviceLabel.text = sarthiSession.getName()

        mbBinding.generateOtp.alpha = .6f

        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
                langSession.getPrefsData(
                        LanguageConstants.label_challan_please_wait,
                        getString(R.string.please_wait)
                )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        retrofitService = DlServiceInt.getDlInstance(this@LlMobileOtp)

        dlServicesViewModel = ViewModelProvider(
                this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        )[DlServicesViewModel::class.java]

        try {

            try {

                llDetails = intent.getSerializableExtra(MultiServiceConstants.LLDetails) as FetchLlDetails
                mbBinding.dlNumber.text = llDetails.learningLicence.trim()
                mobNo = llDetails.MobileNumber.trim()
            } catch (e: Exception) {

            }

            mbBinding.mHeader.serviceLabel.text = sarthiSession.getName()
            mbBinding.mHeader.roundCardView.visibility = View.GONE

        } catch (e: Exception) {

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
                LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK, MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }

        d.show()
    }

    fun validate_otp(context: Context, mobile_no: String) {
        val d = Dialog(context)
        d.setContentView(R.layout.validateotp)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


        val ok_button = d.findViewById(R.id.pop_up_close) as ImageView
        var resendOtp = d.findViewById(R.id.resendOtp) as TextView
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

            dlServicesViewModel.getOtpResend(this@LlMobileOtp, record_id.toString())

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
                    time_text.text = MultiServiceConstants.ZERO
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
                    dlServicesViewModel.otpVerfication(this@LlMobileOtp, enterOtp.text.toString(), record_id!!)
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

    fun formatdate(fdate: String): String {
        var datetime = ""
        val inputFormat: java.text.DateFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
        val d = SimpleDateFormat(MultiServiceConstants.DD_MMM_YYYY)
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: Exception) {
            return fdate

        }
        return datetime
    }
}