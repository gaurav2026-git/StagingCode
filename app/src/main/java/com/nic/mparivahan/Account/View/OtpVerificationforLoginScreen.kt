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
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.ViewModel.OtpVerificationforLoginScreenModelFactory
import com.nic.mparivahan.Account.ViewModel.OtpVerificationforLoginScreenViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.otp_verification_login_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.RCDownloadService.SaveVirtualRCService.Companion.doSaveRC
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.SearchChallanOnlineActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Welcome.ValAppUser
import com.nic.mparivahan.databinding.ActivityVerifyMobileNumberUserRegisterBinding

class OtpVerificationforLoginScreen : AppCompatActivity() {
    lateinit var verify_user: LinearLayout
    lateinit var fullname_text: String
    lateinit var mobile_number_text: String
    lateinit var mpin_text: String
    lateinit var email_text: String
    lateinit var param: String
    lateinit var default_otp: TextView
    lateinit var enterOtp: EditText
    lateinit var otpId: String
    lateinit var mobile_number: String
    lateinit var resendOtp: TextView

    lateinit var viewModel: OtpVerificationforLoginScreenViewModel

    //private val retrofitService = SignService.getInstance(this)
    lateinit var disPlay: TextView
    lateinit var pDialog: ProgressDialog
    lateinit var backButton: ImageView
    lateinit var showmpin: ImageView
    lateinit var databaseHelper: DatabaseHelper
    lateinit var userSessionManager: UserSessionManager
    private lateinit var binding: ActivityVerifyMobileNumberUserRegisterBinding
    lateinit var session: LanguageKeySession
    var flage: Int = 0

    // private val mSignInInterface = SignInInterface.getInstance(this)
    private lateinit var retrofitService: SignService
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVerifyMobileNumberUserRegisterBinding.inflate(layoutInflater)
        Contstant.forScreenCapture(this)

        setContentView(binding.root)
        ValAppUser.asc(this)
        otp_verification_login_screen(this, binding)
        session = LanguageKeySession(this@OtpVerificationforLoginScreen)
        retrofitService = SignService.getInstance(this@OtpVerificationforLoginScreen)
        verify_user = findViewById(R.id.verify_user)
        default_otp = findViewById(R.id.default_otp)
        enterOtp = findViewById(R.id.enterOtp)
        disPlay = findViewById(R.id.disPlay)
        resendOtp = findViewById(R.id.resendOtp)
        showmpin = findViewById(R.id.showmpin);
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        userSessionManager = UserSessionManager(this)
        databaseHelper = DatabaseHelper.getInstance(this)

        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener {
            finish()
        }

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

        var sessionManager = UserSessionManager(this)
        var intent = intent
        if (intent != null) {
            try {
                if (Contstant.Nexgendebug) {
                    default_otp.visibility = View.VISIBLE
                }
                flage = intent.getIntExtra(Contstant.IntentFlag, 0)

                //  param = intent.getStringExtra("Param").toString()
                otpId = intent.getStringExtra("otpId").toString()
                mobile_number = intent.getStringExtra("MobileNumber").toString()
                var strPattern: String = "\\d(?=\\d{4})"
                var mobile_Sec = ""

                for (phoneNumber in mobile_number) {
                    mobile_Sec = mobile_number.replace("[^0-9]".toRegex(), "")
                        .replace(strPattern.toRegex(), "X")
                }

                disPlay.setText("+91 ${mobile_Sec.toString()}")
                ///disPlay.text =  session.getPrefsData( LanguageKey.label_log_mobile,"mobile").plus(" +91 ${mobile_number.toString()}")

            } catch (error: Exception) {
                error.printStackTrace()
            }

        }

// for resend the otp -- >
        resendOtp.setOnClickListener {
            pDialog.show()
            viewModel.getOtpResend(otpId)

        }
        viewModel = ViewModelProvider(
            this,
            OtpVerificationforLoginScreenModelFactory(SignInRepository(retrofitService))
        ).get(OtpVerificationforLoginScreenViewModel::class.java)
        viewModel.otpverifyResult.observe(this) {

            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
//                    viewModel.getCitizendetails(mobile_number)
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
                error.printStackTrace()

                pDialog.dismiss()
                pop_up_msg(
                    this,
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time"
                    )
                )
            }
        }



        viewModel.errorMessage.observe(this) {

            pDialog.dismiss()
        }


        //observer for resend the OTP -- >
        viewModel.getresendotpResponse.observe(this) {

            // Log.e("if", it.toString())
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    pDialog.dismiss()

                    pop_up_msg(
                        this, session.getPrefsData(
                            LanguageConstants.LABEL_LOG_RESEND_OTP,
                            "We have resent the OTP Verification to your mobile number"
                        )
                    )


                } else if (it.statusCode.equals("AL002", ignoreCase = true)) {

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
                        "Unable to Verify the OTP, Please try after some time"
                    )
                )
            }

        }

        //calling --009
//        viewModel.getUserDetails.observe(this) {
//
//            //  Log.e("if", it.toString())
//            try {
//                if (it.statusCode.equals("CTZN001", ignoreCase = true))
//                {
//                    if (userSessionManager.isloggin() && !userSessionManager.getMobileNo().equals(it.mparCitizenUser.ctzMobile, true))
//                    {
//                        userSessionManager.logoutUser()
//                        val helper: DatabaseHelper = DatabaseHelper.getInstance(this)
//                        helper.deleteCreateDocTable()
//                        helper.close()
//                    }
//
//                    if (userSessionManager.isloggin() && userSessionManager.getMobileNo().equals(
//                            it.mparCitizenUser.ctzMobile,
//                            true
//                        ) && (userSessionManager.getMpin() != null)
//                    ) {
//                        sessionManager.createUserSession(
//                            it.mparCitizenUser.ctzRecordId.toString(),
//                                mobile_number,
//                            it.mparCitizenUser.ctzDispName,
//                            it.mparCitizenUser.ctzEmail,
//                            userSessionManager.getMpin().toString(),
//                            it.mparCitizenUser.ctzStateCd,
//                            true,it.mparCitizenUser.ctzMpinStatus
//                        )
//                        viewModel.getVirtualRcDetails(it.mparCitizenUser.ctzRecordId.toString(),this)
//                        loginService(this)
//                    } else {
//                        sessionManager.createUserSession(
//                            it.mparCitizenUser.ctzRecordId.toString(),
//                                mobile_number,
//                            it.mparCitizenUser.ctzDispName,
//                            it.mparCitizenUser.ctzEmail,
//                            userSessionManager.getMpin().toString(),
//                            it.mparCitizenUser.ctzStateCd,
//                            true,it.mparCitizenUser.ctzMpinStatus
//                        )
//                        viewModel.getVirtualRcDetails(it.mparCitizenUser.ctzRecordId.toString(),this)
//                        loginService(this)
//
//                    }
//                } else {
//                    pDialog.dismiss()
//                    pop_up_msg(this, "The OTP you entered is invalid, Please enter the correct OTP")
//                }
//
//
//            } catch (error: Exception) {
//                pDialog.dismiss()
//                error.printStackTrace()
//
//                pop_up_msg(this, "Unable to Verify the OTP, Please try after some time")
//            }
//
//        }


        viewModel.getVirtualDocResult.observe(this) {

            if (it.statusCode.equals("VTLD005", true)) {
                pDialog.dismiss()
                Toast.makeText(
                    applicationContext,
                    "User Successfully Logged into mParivahan",
                    Toast.LENGTH_LONG
                ).show()



                if (flage == 1) {
                    var challan = Intent(this, SearchChallanOnlineActivity::class.java)
                    startActivity(challan)
                    finish()
                } else {
                    var intent = Intent(this, DashBoard::class.java)
                    startActivity(intent)
                    finishAffinity()

                }

            } else if (it.statusCode.equals("VTLD001", true)) {
                val mparCitizenDocInfo = it.mparCitizenDocInfo
                doSaveRC(this, it)
                pDialog.dismiss()
                Toast.makeText(
                    applicationContext,
                    "User Successfully Logged into mParivahan",
                    Toast.LENGTH_LONG
                ).show()
                ///Toast.makeText(applicationContext,  session.getPrefsData( LanguageKey.label_log_succ_login,"User Successfully Login in mParivahan"), Toast.LENGTH_LONG).show()


                if (flage == 1) {
                    var challan = Intent(this, SearchChallanOnlineActivity::class.java)
                    startActivity(challan)
                    finish()

                } else {
                    var intent = Intent(this, DashBoard::class.java)
                    startActivity(intent)
                    finishAffinity()

                }


            } else {
                pDialog.dismiss()
                Toast.makeText(
                    applicationContext,
                    "User Successfully Logged into mParivahan",
                    Toast.LENGTH_LONG
                ).show()
                ///Toast.makeText(applicationContext,  session.getPrefsData( LanguageKey.label_log_succ_login,"User Successfully Login in mParivahan"), Toast.LENGTH_LONG).show()

                if (flage == 1) {
                    var challan = Intent(this, SearchChallanOnlineActivity::class.java)
                    startActivity(challan)
                    finish()

                } else {
                    var intent = Intent(this, DashBoard::class.java)
                    startActivity(intent)
                    finishAffinity()

                }


            }
        }


        viewModel.getVirtualDocResultError.observe(this) {

            pDialog.cancel()
            Toast.makeText(
                applicationContext,
                "User Successfully Logged into mParivahan",
                Toast.LENGTH_LONG
            ).show()

            if (flage == 1) {
                var challan = Intent(this, SearchChallanOnlineActivity::class.java)
                startActivity(challan)
                finish()

            } else {
                var intent = Intent(this, DashBoard::class.java)
                startActivity(intent)
                finishAffinity()

            }


        }



        verify_user.setOnClickListener {
            DashUtils.hideKeyboard(this)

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
                    this,
                    session.getPrefsData(
                        LanguageConstants.ENTER_VALID_OTP,
                        "Please enter the valid OTP"
                    )
                )
            } else {
                pDialog.show()
                viewModel.otpVerfication(otp, otpId)

            }

        }
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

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


}