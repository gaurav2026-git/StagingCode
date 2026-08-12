package com.nic.mparivahan.Account.View

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.CountDownTimer
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.*

import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson

import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.ViewModel.ForgotMpinScreenModelFactory
import com.nic.mparivahan.Account.ViewModel.ForgotMpinScreenViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.enter_one_time_password_pin
import com.nic.mparivahan.Conts.LanguageChange.Companion.verifyDeletOtp
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.ApiCallingTimer
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Welcome.ValAppUser
import com.nic.mparivahan.databinding.MvvmForgetPinBinding

class DeleteAccountVerify : AppCompatActivity()
{
    lateinit var submit: LinearLayout
    lateinit var param: String
    lateinit var default_otp: TextView
    lateinit var enterOtp: EditText
    lateinit var otpId: String
    lateinit var mobile_number: String
    lateinit var viewModel: ForgotMpinScreenViewModel
    lateinit var retrofitService : SignService
    lateinit var disPlay: TextView
    lateinit var pDialog: ProgressDialog
    lateinit var backButton: ImageView
    lateinit var showmpin: ImageView
    lateinit var resendOtp: TextView
    lateinit var session: LanguageKeySession
    private lateinit var binding: MvvmForgetPinBinding
    lateinit var sessionManager : UserSessionManager


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        ValAppUser.asc(this)
        binding = MvvmForgetPinBinding.inflate(layoutInflater)
        Contstant.forScreenCapture(this)

        setContentView(binding.root)
        verifyDeletOtp(this,binding)
        session = LanguageKeySession(this@DeleteAccountVerify)
        sessionManager = UserSessionManager(this)

        retrofitService = SignService.getInstance(this@DeleteAccountVerify)

        submit = findViewById(R.id.submit);
        enterOtp = findViewById(R.id.enterOtp)
        disPlay = findViewById(R.id.disPlay)
        default_otp = findViewById(R.id.default_otp)
        showmpin = findViewById(R.id.showmpin);
        resendOtp = findViewById(R.id.resendOtp);

        pDialog = ProgressDialog(this)
        pDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener {

            finish()
        }


        showmpin.setOnClickListener {

            if (enterOtp.transformationMethod.equals(PasswordTransformationMethod.getInstance()))
            {
                showmpin.setImageResource(R.drawable.pass_visible);
                enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance();
            }
            else
            {
                showmpin.setImageResource(R.drawable.mvvm_visibility);
                enterOtp.transformationMethod = PasswordTransformationMethod.getInstance();
            }
        }
        var intent = intent
        if (intent != null)
        {
            try
            {
                binding.tvSecurityMpin.visibility = View.VISIBLE
                binding.tvForgot.setText(intent.getStringExtra("title"))
                otpId = intent.getStringExtra("otpId").toString()
                mobile_number = intent.getStringExtra("MobileNumber").toString()
                var strPattern:String = "\\d(?=\\d{4})"
                var mobile_Sec =""
                for (phoneNumber in mobile_number)
                {
                    mobile_Sec =  mobile_number.replace("[^0-9]".toRegex(), "").replace(strPattern.toRegex(), "X")
                }
                binding.tvSendOtp.text = session.getPrefsData(LanguageConstants.label_otp_sent_to_mobile,
                    "OTP has been sent to your registered mobile +91") + mobile_Sec

                object : CountDownTimer(30000, 1000) {
                    @SuppressLint("SetTextI18n")
                    override fun onTick(millisUntilFinished: Long) {
                        //   Log.e("calling", "321")
                        binding.timeText.text = session.getPrefsData(LanguageConstants.TIME_REMAIN,
                            "Time remaining")+ " " + millisUntilFinished / 1000
                        binding.lineraOtp.visibility = View.GONE
                        binding.timeText.visibility = View.VISIBLE
                    }

                    override fun onFinish()
                    {
                        binding.lineraOtp.visibility = View.VISIBLE
                        binding.timeText.text = "0"
                        binding.timeText.visibility = View.GONE
                    }
                }.start()
            }
            catch (error: Exception)
            {

            }
        }
        resendOtp.setOnClickListener {

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    binding.timeText.text = session.getPrefsData(LanguageConstants.TIME_REMAIN,
                        "Time remaining")+ " " + + millisUntilFinished / 1000
                    binding.lineraOtp.visibility = View.GONE
                    binding.timeText.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    binding.lineraOtp.visibility = View.VISIBLE
                    binding.timeText.text = "0"
                    binding.timeText.visibility = View.GONE
                }
            }.start()

            pDialog.show()
            viewModel.getOtpResend(otpId)
            //mSignInVM.getOtpResend(otpId)
        }

        submit.setOnClickListener {

            var otp = enterOtp.text.toString()
            if (otp.isNullOrEmpty())
            {
                pop_up_msg(this,
                    session.getPrefsData(LanguageConstants.LABEL_LOG_ENTR_OTP,
                        "Please enter the OTP"))
            }
            else if (otp.length < 6)
            {
                pop_up_msg(this, session.getPrefsData(LanguageConstants.LABEL_LOG_ENTR_OTP,
                    "Please enter the valid OTP"))

            }
            else
            {
                pDialog.show()
                viewModel.otpVerficationdet(otp, otpId,mobile_number,this)
            }

        }
        viewModel = ViewModelProvider(
                this,
                ForgotMpinScreenModelFactory(SignInRepository(retrofitService))
        ).get(ForgotMpinScreenViewModel::class.java)
        viewModel.otpverifyResult.observe(this) {
            try
            {
                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true))
                {
                    sessionManager.logoutUser()
                    val helper: DatabaseHelper = DatabaseHelper.getInstance(this)
                    helper.deleteCreateDocTable()
                    helper.close()
                    val validateTimer = ApiCallingTimer(this)
                    validateTimer.logoutUser()
                    // getNapixToken(this)
                    NaxpToKenService.NapixToken(this)
                    if(it.statusDesc.equals("Success",ignoreCase = true)|| it.statusDesc.equals("Success",ignoreCase = true))
                    {
                        pop_up_msg(this, "Your account is successfully deleted")
                    }
                    else
                    {
                        pop_up_msg(this, it.statusDesc.toString())
                    }
                }
                else
                {
                    pop_up_msg(this, it.statusDesc.toString())
                }
            }
            catch (error: Exception)
            {
                pop_up_msg(this,
                    session.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time."))
            }

        }


        viewModel.errorMessage.observe(this) {
            pDialog.dismiss()
            //  Log.e("error", it.toString())
            pop_up_msg(this,
                session.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                    "Unable to Verify the OTP, Please try after some time."))
        }


        viewModel.getresendotpResponse.observe(this) {

            //   Log.e("if", it.toString())
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true))
                {
                    pDialog.dismiss()
                    pop_up_msg(this,
                        session.getPrefsData(LanguageConstants.LABEL_LOG_RESEND_OTP,
                            "We have resent the OTP Verification to your mobile number"))

                }
                else if(!DashUtils.is_Null(it.statusDesc))
                {
                    pDialog.dismiss()
                    pop_up_msg(this, it.statusDesc)
                }

            } catch (error: Exception) {
                pDialog.dismiss()
                pop_up_msg(this,
                    session.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time."))
            }

        }

        viewModel.getresendotpError.observe(this) {
            pDialog.dismiss()
            //   Log.e("error", it.toString())
            pop_up_msg(
                    this,
                session.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESEND_OTP,
                    "Unable to resend the OTP, Please try after sometime.")
            )
        }

    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan")

        ok_button.text = session.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK")

        ok_button.setOnClickListener {
            d.dismiss()
            val intent = Intent(this, SignInScreen::class.java)
            startActivity(intent)
            finish()
        }
        d.show()
    }


}