package com.nic.mparivahan.dlservices.ui.appcancel

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityApplCancelVerifyMobileBinding
import com.nic.mparivahan.dlservices.data.network.DlServiceInt

class VerifyMobileScreen: AppCompatActivity() {

     private lateinit var binding: ActivityApplCancelVerifyMobileBinding
    private var applNo: String = ""
    private var dob: String = ""
    lateinit var langSession: LanguageKeySession
    lateinit var pDialog: ProgressDialog
    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt
    lateinit var sessionManager: UserSessionManager
    lateinit var txt_reset: TextView
    lateinit var submitOtp: TextView
    var record_id: String? = null
    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter

    lateinit var sarathiSession: SarthiSession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityApplCancelVerifyMobileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applNo = intent.getStringExtra(MultiServiceConstants.applNo)!!
        dob = intent.getStringExtra(MultiServiceConstants.dob)!!
        langSession = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(langSession.getPrefsData(LanguageConstants.label_challan_please_wait,
            getString(R.string.please_wait)))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        initUI()
        LanguageChange.appCancelMob(this, binding)

        dlServicesViewModel.getSendOtpResponse.observe(this) {

            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()
                when {
                    it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true) -> {

                        record_id = it.recordId.toString()

                        validate_otp(this, binding.mobNumber.text.toString())

                    }
                    it.statusCode.equals(MultiServiceConstants.AL099, ignoreCase = true) -> {
                        UtilityUserAccout.ValidationDiloge(this, it.statusDesc)
                    }
                    else -> {
                        pop_up_msg(it.statusDesc)
                    }
                }
            } catch (e: Exception) {
                if (pDialog.isShowing)
                    pDialog.dismiss()
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.something_please_try_after_some_time)
                    )!!
                )
            }
        }

        dlServicesViewModel.otpverifyResult.observe(this) {
            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {
                    pDialog.show()
                    mClDlViewModel.appCancelModel(this@VerifyMobileScreen,
                        applNo,
                        dob
                    )
                }else {
                    pop_up_msg(it.statusDesc)
                }
            }catch (e: Exception){
                e.printStackTrace()
            }
        }

        mClDlViewModel.mCancelAppPojo.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

//                Log.e("Result Desc", it.status_desc)
//                Log.e("Result Code", it.status_code)
                if(it.status_code == MultiServiceConstants.DZ){
                    popupMsgExit(langSession.getPrefsData(LanguageConstants.APPOINTMENT_CANCELLED_SUCCESS,
                            MultiServiceConstants.app_cancel))
                }else{
                    pop_up_msg(it.status_desc)
                }

            }catch (e: Exception){
                e.printStackTrace()
            }
        }
    }

    private fun initUI() {

        sessionManager = UserSessionManager(this)
        sarathiSession = SarthiSession(this)

        binding.mHeader.serviceLabel.text = sarathiSession.getName()

        retrofitService = DlServiceInt.getDlInstance(this)
        dlServicesViewModel = ViewModelProvider(
            this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        )[DlServicesViewModel::class.java]

        mClInter = ClInter.getInstance(this)

        mClDlViewModel = ViewModelProvider(
            this,
            ClModeFactory(ClDlRepo(mClInter))
        )[ClDlViewModel::class.java]

        if (applNo.isNotEmpty())
            binding.applNumberTv.text = applNo

        binding.generateOtp.setOnClickListener {
            try {
                if (binding.mobNumber.text.toString().length < 10){
                    Toast.makeText(this, langSession.getPrefsData(LanguageConstants.LABEL_,getString(R.string.enter_mobile_no)), Toast.LENGTH_SHORT).show()
                }else if (!UtilityUserAccout.isMobileValid(binding.mobNumber.text.toString())){
                    Toast.makeText(this, langSession.getPrefsData(LanguageConstants.LABEL_,getString(R.string.enter_mobile_no)), Toast.LENGTH_SHORT).show()
                }else {
                    pDialog.show()
                    dlServicesViewModel.getSendOtpResult(this@VerifyMobileScreen,
                        binding.mobNumber.text.toString(),
                        sessionManager.getID()
                    )
                }
            }catch (e: Exception){
                if (pDialog.isShowing)
                    pDialog.dismiss()
                e.printStackTrace()
            }

        }

        binding.resetButton.setOnClickListener {
            binding.mobNumber.setText("")
        }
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
                disPlay_mobile.text = langSession.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    getString(R.string.otp_sent)
                ) + "\n" + MultiServiceConstants.n_XX + mobile_no.substring(6, 10)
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
                //Log.e("calling", "321")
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

            dlServicesViewModel.getOtpResend(this@VerifyMobileScreen, record_id.toString())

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
                    d.dismiss()
                    dlServicesViewModel.otpVerfication(this@VerifyMobileScreen, enterOtp.text.toString(), record_id!!)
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
            LanguageConstants.NEXTPARIVAHAN,
            MultiServiceConstants.NextGen_Par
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

    private fun popupMsgExit(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.setCanceledOnTouchOutside(false)
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()

            val intent = Intent(this, ApplicationCancel::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }

        d.show()
    }

}