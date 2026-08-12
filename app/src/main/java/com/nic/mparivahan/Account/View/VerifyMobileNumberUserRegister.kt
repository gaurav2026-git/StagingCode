package com.nic.mparivahan.Account.View

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.CreateAccountServices
import com.nic.mparivahan.Account.Repository.CreateAccountRepoistory
import com.nic.mparivahan.Account.ViewModel.VerifyMobileNumberUserRegisterModelFactory
import com.nic.mparivahan.Account.ViewModel.VerifyMobileNumberUserRegisterViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.verify_mobile_number_user_resgister
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.PushNotification.NaxpToKenService
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.ApiCallingTimer
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityVerifyMobileNumberUserRegisterBinding
import kotlin.random.Random


class VerifyMobileNumberUserRegister : AppCompatActivity() {

    lateinit var verify_user: LinearLayout
    lateinit var fullname_text: String
    lateinit var mobile_number_text: String
    lateinit var mpin_text: String
    lateinit var email_text: String
    lateinit var param: String
    lateinit var default_otp: TextView
    lateinit var enterOtp: EditText
    lateinit var otpId: String
    lateinit var StateCode: String
    lateinit var viewModel: VerifyMobileNumberUserRegisterViewModel
    lateinit var retrofitService: CreateAccountServices
    lateinit var pDialog: ProgressDialog
    lateinit var disPlay: TextView
    lateinit var backButton: ImageView
    lateinit var resendOtp: TextView
    lateinit var showmpin: ImageView

    private lateinit var binding: ActivityVerifyMobileNumberUserRegisterBinding
    lateinit var session: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVerifyMobileNumberUserRegisterBinding.inflate(layoutInflater)
        Contstant.forScreenCapture(this)

        setContentView(binding.root)
        verify_mobile_number_user_resgister(this, binding)
        session = LanguageKeySession(this@VerifyMobileNumberUserRegister)
        verify_user = findViewById(R.id.verify_user)
        default_otp = findViewById(R.id.default_otp)
        enterOtp = findViewById(R.id.enterOtp)
        disPlay = findViewById(R.id.disPlay)
        resendOtp = findViewById(R.id.resendOtp)
        showmpin = findViewById(R.id.showmpin);
        retrofitService = CreateAccountServices.getInstance(this@VerifyMobileNumberUserRegister)

        showmpin.setOnClickListener {

            if (enterOtp.transformationMethod
                    .equals(PasswordTransformationMethod.getInstance())
            ) {
                showmpin.setImageResource(R.drawable.pass_visible);
                enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance();
            } else {
                showmpin.setImageResource(R.drawable.mvvm_visibility);
                enterOtp.transformationMethod = PasswordTransformationMethod.getInstance();

            }
        }

        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener {

            finish()
        }


        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        var sessionManager = UserSessionManager(this)
        var intent = intent
        if (intent != null) {
            try {
                if (Contstant.Nexgendebug) {
                    default_otp.visibility = View.VISIBLE
                }

                fullname_text = intent.getStringExtra("FullName").toString()
                mobile_number_text = intent.getStringExtra("MobileNo").toString()
                mpin_text = intent.getStringExtra("MPIN").toString()
                email_text = intent.getStringExtra("Email").toString()
                //   param = intent.getStringExtra("Param").toString()
                //   default_otp.setText(param)
                otpId = intent.getStringExtra("otpId").toString()
                StateCode = intent.getStringExtra("StateCode").toString()
                var strPattern: String = "\\d(?=\\d{4})"
                var mobile_Sec = ""

                for (phoneNumber in mobile_number_text) {
                    mobile_Sec = mobile_number_text.replace("[^0-9]".toRegex(), "")
                        .replace(strPattern.toRegex(), "X")
                }
                disPlay.setText("+91 ${mobile_Sec.toString()}")
                ///disPlay.text =  session.getPrefsData( LanguageKey.label_log_mobile,"mobile").plus(" +91 ${mobile_number.toString()}")

            } catch (error: Exception) {

            }

        }

        // for resend the otp -- >
        resendOtp.setOnClickListener {
            pDialog.show()
            viewModel.getOtpResend(otpId)

        }

        viewModel = ViewModelProvider(
            this,
            VerifyMobileNumberUserRegisterModelFactory(CreateAccountRepoistory(retrofitService))
        ).get(VerifyMobileNumberUserRegisterViewModel::class.java)
        viewModel.otpverifyResult.observe(this) {
            // Log.e("otpVerfyResult", it.toString())
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    if (sessionManager.isloggin()) {
                        sessionManager.logoutUser()
                        val helper: DatabaseHelper = DatabaseHelper.getInstance(this)
                        helper.deleteCreateDocTable()
                        helper.close()
                        var alert = ApiCallingTimer(this)
                        alert.logoutUser()

                        NaxpToKenService.NapixToken(this)
                    }
                    pDialog.dismiss()
                    sessionManager.createUserSession(
                        it.mparCitizenUser?.ctzRecordId.toString(),
                        mobile_number_text,
                        fullname_text,
                        email_text,
                        mpin_text,
                        it.mparCitizenUser?.ctzStateCd, true, it.mparCitizenUser?.ctzMpinStatus
                    )
                    // LoginServiceToken.loginService(this)
                    Toast.makeText(
                        applicationContext,
                        session.getPrefsData(
                            LanguageConstants.register_app,
                            "User registered successfully with NextGen mParivahan"
                        ),
                        Toast.LENGTH_LONG
                    ).show()

                    var intent = Intent(this, SignInScreen::class.java)
                    startActivity(intent)
                    finishAffinity()
                } else if (it.statusCode.equals("AL002", ignoreCase = true)) {
                    pDialog.dismiss()
                    pop_up_msg(
                        this,
                        it.statusDesc.toString()
                    )

                } else if (it.statusCode.equals("AL003", ignoreCase = true)) {
                    pDialog.dismiss()
                    pop_up_msg(
                        this,
                        it.statusDesc.toString()
                    )
                } else if (it.statusCode.equals("AL004", ignoreCase = true)) {
                    pDialog.dismiss()
                    pop_up_msg(
                        this,
                        it.statusDesc.toString()
                    )
                } else {
                    pDialog.dismiss()
                    if (!DashUtils.is_Null(it.statusDesc)) {
                        pop_up_msg(
                            this,
                            it.statusDesc
                        )
                    } else {
                        pop_up_msg(
                            this,
                            session.getPrefsData(
                                LanguageConstants.LABEL_LOG_INVALID_OTP,
                                "The OTP you entered is invalid, Please enter the correct OTP"
                            )
                        )
                    }
                }
            } catch (error: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    this,
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time."
                    )
                )
            }

        }

        viewModel.errorMessage.observe(this) {
            pDialog.dismiss()
            Log.e("error", it.toString())
            pop_up_msg(
                this, session.getPrefsData(
                    LanguageConstants.LABEL_LOG_UNBL_SIGNUP,
                    "Unable to SignUp, Please try after some times"
                )
            )
        }


        verify_user.setOnClickListener {

            var otp = enterOtp.text.toString()
            if (otp.isNullOrEmpty()) {
                pop_up_msg(
                    this,
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_ENTR_OTP,
                        "Please enter the OTP"
                    )
                )
            } else if (otp.length < 6) {
                pop_up_msg(
                    this, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_ENTR_OTP,
                        "Please enter the valid OTP"
                    )
                )

            } else {
                /*
                pDialog.show()
                viewModel.otpVerfication(
                    otp,
                    otpId,
                    mobile_number_text,
                    fullname_text,
                    email_text,
                    mpin_text,
                    StateCode,
                    this
                )
*/
                pDialog.show()
               // pickup()
                viewModel.otpVerfication(
                    otp,
                    otpId,
                    mobile_number_text,
                    fullname_text,
                    email_text,
                    mpin_text,
                    StateCode,
                    this
                )
            }
        }

        viewModel.getresendotpResponse.observe(this) {

            //   Log.e("if", it.toString())
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    pDialog.dismiss()
                    pop_up_msg(
                        this, session.getPrefsData(
                            LanguageConstants.LABEL_LOG_RESEND_OTP,
                            "We have resent the OTP Verification to your mobile number"
                        )
                    )


                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    pop_up_msg(
                        this,
                        it.statusDesc
                    )

                } else {
                    pDialog.dismiss()
                    pop_up_msg(
                        this,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_INVALID_OTP,
                            "The OTP you entered is invalid, Please enter the correct OTP"
                        )
                    )
                }


            } catch (error: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    this,
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time."
                    )
                )
            }

        }


        viewModel.getresendotpError.observe(this) {
            pDialog.dismiss()
            Log.e("error", it.toString())

            pop_up_msg(
                this, session.getPrefsData(
                    LanguageConstants.LABEL_LOG_UNBL_RESEND_OTP,
                    "Unable to resend the OTP, Please try after sometime."
                )
            )
        }


//0009
//        viewModel.getCitizenDetails_livedata.observe(this) {
//            try {
//
//             //   Log.e("error-obv", it.toString())
//                if (it.statusCode.equals("CTZN001", ignoreCase = true))
//                {
//                    if (sessionManager.isloggin())
//                    {
//                        sessionManager.logoutUser()
//                        val helper: DatabaseHelper = DatabaseHelper.getInstance(this)
//                        helper.deleteCreateDocTable()
//                        helper.close()
//                        var alert  = ApiCallingTimer(this)
//                        alert.logoutUser()
//
//                    }
//                    pDialog.dismiss()
//                    sessionManager.createUserSession(
//                        it.mparCitizenUser.ctzRecordId.toString(),
//                        mobile_number_text,
//                        fullname_text,
//                        email_text,
//                        mpin_text,
//                        it.mparCitizenUser.ctzStateCd, true,it.mparCitizenUser.ctzMpinStatus
//                    )
//                    Toast.makeText(
//                        applicationContext,
//                        "User registered successfully with mParivahan",
//                        Toast.LENGTH_LONG
//                    ).show()
//
//
//                    var intent = Intent(this, DashBoard::class.java)
//                    startActivity(intent)
//                    finishAffinity()
//                } else if (it.statusCode.equals("CTZN099", ignoreCase = true)) {
//                    if (it.statusDesc.equals("No Record(s) Found.", ignoreCase = true)) {
//
//                    } else {
//
//                    }
//
//                } else {
//                    pDialog.dismiss()
//
//                    pop_up_msg(this, "Unable to SignUp, Please try after some times")
//
//                }
//
//
//            } catch (error: Exception) {
//                pDialog.dismiss()
//
//                Log.e("error-1-", it.toString())
//                error.printStackTrace()
//
//                pop_up_msg(this, "Unable to SignUp, Please try after some times")
//            }
//
//
//        }

        viewModel.getCitizenDetails_error.observe(this) {
            Log.e("error--", it.toString())
            pDialog.dismiss()

            //   progressBar!!.visibility=View.GONE
            pop_up_msg(
                this,
                session.getPrefsData(
                    LanguageConstants.LABEL_LOG_UNBL_SIGNUP,
                    "Unable to SignUp, Please try after some time"
                )
            )

        }
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView

        parivahan.text = session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, "OK")

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    fun pickup()
    {

        var ran = Random.nextInt(1000000)

        for (item in 1..10)
        {
            viewModel.otpVerfication(
                ran.toString(),
                otpId,
                mobile_number_text,
                fullname_text,
                email_text,
                mpin_text,
                StateCode,
                this
            )
        }


    }


}