package com.nic.mparivahan.Sarathithreeservices.view

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityApplicationOtpVerifyBinding
import com.nic.mparivahan.Sarathithreeservices.network.NetworkStatus
import com.nic.mparivahan.Sarathithreeservices.repository.GetApplInfoRepo
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVM
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVMFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.Sarathithreeservices.network.GetApplStatusService


class ApplicationOTPVerifyActivity : BaseActivity() {

    lateinit var mBinding: ActivityApplicationOtpVerifyBinding
    private lateinit var appStatusVM: ApplicationStatusVM
    //private val appInfoService = ApiInstance.getApiInstanceMParivahan()
    lateinit var appInfoService : GetApplStatusService
    //private lateinit var pdialog: ProgressDialog
    private var progress: Progress? = null
    private lateinit var mob_no: String
    private lateinit var user_id: String
    private lateinit var app_no: String
    private lateinit var dob: String
    private lateinit var sms_id: String
    private lateinit var otp: String
    lateinit var sessionManager: UserSessionManager
    lateinit var sarthiSession: SarthiSession
    private lateinit var title_name: String
	
	 lateinit var session: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = ActivityApplicationOtpVerifyBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        appInfoService = GetApplStatusService.getlInstance(this@ApplicationOTPVerifyActivity)

        initView()
        listener()

    }

    private fun initView(){

        mob_no = intent.getStringExtra(MultiServiceConstants.mob_no) as String
        app_no = intent.getStringExtra(MultiServiceConstants.app_no) as String
        dob    = intent.getStringExtra(MultiServiceConstants.dob) as String

        sessionManager = UserSessionManager(this)
        sarthiSession = SarthiSession(this)
        title_name = sarthiSession.getName()

        appStatusVM = ViewModelProvider(this, ApplicationStatusVMFactory(GetApplInfoRepo(appInfoService))
        ).get(ApplicationStatusVM::class.java)

        mBinding.topTitleTv.text = title_name
        mBinding.myApplicationNo.text = app_no
        mBinding.myDateOfBirth.text = dob
        user_id = sessionManager.getID()

        if (mob_no.isNotEmpty()) {
            getMobileNo()
        }else{
            Toast.makeText(this,getString(R.string.empty_mobile_no), Toast.LENGTH_LONG).show()
        }

        verifyOTP()
    }

    private fun languageData(){
        session = LanguageKeySession(this)
        mBinding.topTitleTv.text = session.getPrefsData(LanguageKey.label_application_status,"Application Status")
        mBinding.myApplicationNoTl.text = session.getPrefsData(LanguageKey.label_app_no,"Application No")
        mBinding.myDateOfBirthTl.text = session.getPrefsData(LanguageKey.label_dob,"Date of Birth")
        mBinding.enterOtpTl.text = session.getPrefsData(LanguageKey.label_enter_otp_below,"Enter OTP in below field that was sent to registered mobile number.")
        mBinding.otpNoEt.hint = session.getPrefsData(LanguageKey.edit_enter_otp,"Enter OTP")
        mBinding.resendOtpTl.text = session.getPrefsData(LanguageKey.label_resend_otp,"Resend OTP")
        mBinding.verifyTv.text = session.getPrefsData(LanguageKey.button_verify,"Verify")
        mBinding.cancelTv.text = session.getPrefsData(LanguageKey.button_cancel,"Cancel")
    }

    private fun listener(){

        mBinding.resendOtpTl.setOnClickListener {
            if (NetworkStatus.networkAvailable(this)) {
                //callProgress()
                setProgressDialogVisibility(true)
                appStatusVM.getResendOTP(this@ApplicationOTPVerifyActivity, sms_id)
                appStatusVM.getAppInfoResendOTP.observe(this, Observer {
                    //pdialog.dismiss()
                    setProgressDialogVisibility(false)
                    if (it.statusCode.equals(MultiServiceConstants.AL001)){
                        mBinding.otpText.text = it.param
                        //Toast.makeText(this,it.statusDesc, Toast.LENGTH_LONG).show()
                    }else{
                        //Toast.makeText(this,it.statusDesc, Toast.LENGTH_LONG).show()
                        otpErrorMsg(it.statusDesc)
                    }
                })

            }else{
                Toast.makeText(this,getString(R.string.no_internet), Toast.LENGTH_LONG).show()
            }
        }
        mBinding.verifyTv.setOnClickListener {
            otp = mBinding.otpNoEt.text.toString()
            if (otp == ""){
                otpErrorMsg(getString(R.string.enter_otp))
            }else if (mBinding.otpNoEt.text!!.length < 6) {
                otpErrorMsg(getString(R.string.enter_valid_otp))
            }else{
                if (NetworkStatus.networkAvailable(this)) {
                    //callProgress()
                    setProgressDialogVisibility(true)
                    appStatusVM.getVerifyOTP(this@ApplicationOTPVerifyActivity, sms_id,otp)
                }else{
                    Toast.makeText(this,getString(R.string.no_internet), Toast.LENGTH_LONG).show()
                }
            }
        }

        mBinding.cancelTv.setOnClickListener {
            finish()
        }

        mBinding.include3.backIcon.setOnClickListener {
            finish()
        }
    }

    private fun getMobileNo(){
        if (NetworkStatus.networkAvailable(this)) {
            //callProgress()
            setProgressDialogVisibility(true)
            appStatusVM.getCallOTP(this@ApplicationOTPVerifyActivity, user_id, mob_no)
            appStatusVM.getAppInfoOTPCall.observe(this, Observer {
                //pdialog.dismiss()
                setProgressDialogVisibility(false)
                if (it.statusCode.equals(MultiServiceConstants.AL001)){
                    mBinding.otpText.text = it.param
                    sms_id = it.recordId.toString()

                    object : CountDownTimer(30000, 1000) {
                        @SuppressLint("SetTextI18n")
                        override fun onTick(millisUntilFinished: Long) {
                            mBinding.otpTime.text = MultiServiceConstants.Time_remaining + millisUntilFinished / 1000
                            mBinding.otpTime.visibility = View.VISIBLE
                            mBinding.resendOtpTl.visibility = View.GONE
                        }

                        override fun onFinish() {
                            mBinding.resendOtpTl.visibility = View.VISIBLE
                            mBinding.otpTime.text = MultiServiceConstants.ZERO
                            mBinding.otpTime.visibility = View.GONE
                        }
                    }.start()
                    //Toast.makeText(this,it.statusDesc, Toast.LENGTH_LONG).show()
                }else if(it.statusCode.equals(MultiServiceConstants.AL099)){
                    mobNoErrorMsg(this)
                }else{
                    //Toast.makeText(this,it.param, Toast.LENGTH_LONG).show()
                    otpErrorMsg(it.statusDesc)
                }
            })
        }else{
            Toast.makeText(this,getString(R.string.no_internet), Toast.LENGTH_LONG).show()
        }
    }

    private fun verifyOTP(){
        appStatusVM.getAppInfoVerifyOTP.observe(this, {
            //pdialog.dismiss()
            setProgressDialogVisibility(false)
            if (it.statusCode.equals("AL001")){
                //Toast.makeText(this,it.statusDesc, Toast.LENGTH_LONG).show()
                if (title_name == "Withdraw Services"){
                    val intent = Intent()
                    intent.setClass(this, WithdrawDetailsActivity::class.java)
                    intent.putExtra(MultiServiceConstants.app_no, app_no)
                    intent.putExtra(MultiServiceConstants.dob, dob)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent)
                    finish()
                }else {
                    val intent = Intent()
                    intent.setClass(this, ApplicationDetailsActivity::class.java)
                    intent.putExtra(MultiServiceConstants.app_no, app_no)
                    intent.putExtra(MultiServiceConstants.dob, dob)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent)
                    finish()
                }
            }else{
                //Toast.makeText(this,it.statusDesc, Toast.LENGTH_LONG).show()
                otpErrorMsg(it.statusDesc)
            }
        })
    }
    /*private fun callProgress(){
        pdialog = ProgressDialog(this)
        pdialog.setMessage("Please wait...")
        pdialog.setCancelable(false)
        pdialog.setCanceledOnTouchOutside(false)
        pdialog.show()
    }*/

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) progress = Progress(this, R.string.please_wait, cancelable = true)
            progress?.apply { if (visible) show() else dismiss() }
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        }
    }

    override fun onBackPressed() {
        val intent = Intent()
        intent.setClass(this, DashBoard::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent)
        finish()
    }

     private fun otpErrorMsg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }

        d.show()

    }

     private fun mobNoErrorMsg(context: Context?) {
        val dialog = Dialog(context!!)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body = dialog.findViewById(R.id.txt_dialog) as TextView

        body.text = title
        val yesBtn = dialog.findViewById(R.id.ok) as TextView
        yesBtn.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }
}