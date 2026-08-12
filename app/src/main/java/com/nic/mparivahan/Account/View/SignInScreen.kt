package com.nic.mparivahan.Account.View

import ai.protectt.app.security.main.AppProtecttInteractor
import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.app.KeyguardManager
import android.app.ProgressDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.text.Html
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Account.CitizenLogin
import com.nic.mparivahan.Account.ConstantFace.FaceDetection
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.NewUserIdRequest
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SecurityFactory
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Account.Utility.UtilityUserAccout.Companion.ValidationDiloge
import com.nic.mparivahan.Account.View.change.CreateForgotMpin
import com.nic.mparivahan.Account.ViewModel.OtpVerificationforLoginScreenModelFactory
import com.nic.mparivahan.Account.ViewModel.OtpVerificationforLoginScreenViewModel
import com.nic.mparivahan.Account.ViewModel.SignInModleFactory
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.BY_PASS
import com.nic.mparivahan.Conts.Contstant.Companion.CTZ_MPN
import com.nic.mparivahan.Conts.Contstant.Companion.forScreenCapture
import com.nic.mparivahan.Conts.LanguageChange.Companion.sign_in_screen
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils.Companion.hideKeyboard
import com.nic.mparivahan.Dashboard.RCDownloadService.RCDownloads
import com.nic.mparivahan.Dashboard.RCDownloadService.SaveVirtualRCService
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.DLServiceWithoutDobModel.DLWithoutdobModel
import com.nic.mparivahan.Dl.DlInterface.DlService
import com.nic.mparivahan.Dl.DlUtils.DlUtilFields
import com.nic.mparivahan.Echallan.SearchChallanOnlineActivity
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.GetVirtualDocDetails
import com.nic.mparivahan.RC.Model.MparCitizenDocInfo
import com.nic.mparivahan.Security.SecModle.SecurityModle
import com.nic.mparivahan.Security.SecurityNexGen
import com.nic.mparivahan.Session.*
import com.nic.mparivahan.Session.NapixSessionExpHandler.Companion.getNapixToken
import com.nic.mparivahan.Welcome.ValAppUser
import com.nic.mparivahan.Welcome.VersionUpdateDiloge
import com.nic.mparivahan.databinding.MvvmSignInBinding
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.Executor

class SignInScreen : AppCompatActivity()
{
    lateinit var viewModel: SignInViewModel
    lateinit var viewModel1: OtpVerificationforLoginScreenViewModel
    lateinit var create_account: TextView
    lateinit var user_name: TextView
    lateinit var change_account: TextView
    lateinit var redirectToforgotmpin: TextView
    lateinit var signInWithOtp: LinearLayout
    lateinit var mobile_number: EditText
    lateinit var signWithMpin: LinearLayout
    lateinit var mpinEditText: EditText
    lateinit var pDialog: ProgressDialog
    lateinit var backButton: ImageView
    lateinit var showmpin: ImageView
    var isaccountChange: Boolean = false
    lateinit var sessionManager: UserSessionManager
    private lateinit var binding: MvvmSignInBinding
    lateinit var languageKeySession: LanguageKeySession
    private lateinit var retrofitService: SignService
    var flage: Int = 0
    var isforgotButtonClicked: Boolean = false
    private lateinit var biometricPrompt: BiometricPrompt
    private lateinit var executor: Executor
    private lateinit var callBack: BiometricPrompt.AuthenticationCallback
    private var keyguardManager: KeyguardManager? = null

    //Protect AI change
    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity
    var mpins = ""
    var apiNumber = 0

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = MvvmSignInBinding.inflate(layoutInflater)
        forScreenCapture(this)

        /*
                if(Contstant.Nexgendebug)
                {
                    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                }
                else
                {
                    getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE)
                    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                }
        */

        setContentView(binding.root)
        sign_in_screen(this, binding)
        ValAppUser.asc(this)
        languageKeySession = LanguageKeySession(this@SignInScreen)
        Contstant.checkAndroidEmulatorDevice(this)
        create_account = findViewById(R.id.sign_up_text);
        redirectToforgotmpin = findViewById(R.id.forgotmpin);
        signInWithOtp = findViewById(R.id.signInWithOtp);
        mobile_number = findViewById(R.id.mobile_number);
        mpinEditText = findViewById(R.id.mpinEditText);
        signWithMpin = findViewById(R.id.signWithMpin);
        backButton = findViewById(R.id.backButton);
        showmpin = findViewById(R.id.showmpin);
        user_name = findViewById(R.id.user_name);
        change_account = findViewById(R.id.change_account);
        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageKeySession.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        sessionManager = UserSessionManager(this)
        retrofitService = SignService.getInstance(this@SignInScreen)

        //Protect AI change
        mGenerateSecurity = GenerateSecurity.getInstance(this@SignInScreen)
        mSecurityViewModal = ViewModelProvider(
            this,
            SecurityFactory(SecurityRepo(mGenerateSecurity))
        )[SecurityViewModal::class.java]

        try
        {
            init()
            FaceDetection.checkDeviceCanAuthenticateWithBiometrics(this,binding)
        }
        catch (e:Exception)
        {

        }
        viewModel1 = ViewModelProvider(
            this,
            OtpVerificationforLoginScreenModelFactory(SignInRepository(retrofitService))
        ).get(OtpVerificationforLoginScreenViewModel::class.java)

        var session = PaggingSession(this)
        session.savePage(0)

        if (!sessionManager.isloggin())
        {
            change_account.visibility = View.INVISIBLE
            binding.entermpinLayout.visibility = View.GONE
            binding.anotherLayout.visibility = View.GONE
            binding.signWithMpin.visibility = View.GONE
            user_name.text = "Welcome to NextGen mParivahan"
            user_name.visibility = View.VISIBLE
        }
        if (sessionManager.isloggin() && sessionManager.getMpin() != null)
        {
            signInWithOtp.visibility = View.GONE
        }
        else
        {
            signInWithOtp.visibility = View.VISIBLE
        }

        if (intent != null)
        {
            flage = intent.getIntExtra(Contstant.IntentFlag, 0)
        }

        // when user changed the account --
        change_account.setOnClickListener {
            isaccountChange = true
            mobile_number.isEnabled = true
            mobile_number.isClickable = true
            mobile_number.text.clear()
            mpinEditText.text.clear()
            user_name.visibility = View.GONE
            signInWithOtp.visibility = View.VISIBLE
            binding.entermpinLayout.visibility = View.GONE
            binding.anotherLayout.visibility = View.GONE
            binding.signWithMpin.visibility = View.GONE
        }

        backButton.setOnClickListener {

            finishAffinity()
            finish()
        }


        showmpin.setOnClickListener {

            if (mpinEditText.transformationMethod.equals(PasswordTransformationMethod.getInstance())) {
                showmpin.setImageResource(R.drawable.pass_visible)
                mpinEditText.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                showmpin.setImageResource(R.drawable.mvvm_visibility)
                mpinEditText.transformationMethod = PasswordTransformationMethod.getInstance()
            }
        }


        //login with face ID -->
        binding.loginWithFaceLinear.setOnClickListener(View.OnClickListener {
            try
            {
                if(DashUtils.checkForUpdate(this))
                {
                    VersionUpdateDiloge.showVersionUpdate(this!!)
                }
                else
                {
                    authenticateWithBiometrics()
                }
            }
            catch (e:Exception)
            {

            }
        })

        if (sessionManager.isloggin())
        {
            if (sessionManager.getMobileNo() != null)
            {
                mobile_number.setText(sessionManager.getMobileNo())
                mobile_number.isEnabled = false
                mobile_number.isClickable = false
                mobile_number.alpha = 1f
                user_name.text = languageKeySession.getPrefsData(
                    LanguageConstants.LABEL_LOG_WELCOME,
                    "Welcome"
                ) + " " + sessionManager.getName()

            }
        }
        else
        {
            mobile_number.isEnabled = true
        }
        create_account.setOnClickListener {

            if (CheckConnection.checkForInternet(this))
            {
                var intent = Intent(this, CreateAccountScreen::class.java)
                startActivity(intent)
                finish()
            }
            else
            {
                Toast.makeText(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        redirectToforgotmpin.setOnClickListener {
            isforgotButtonClicked = false
            val mobile_number_text: String = mobile_number.text.toString()
            mpins = mpinEditText.text.toString()
            if (mobile_number_text.isNullOrEmpty())
            {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.LABEL_MB,
                        "Please enter the mobile number"
                    ),

                    Toast.LENGTH_LONG
                ).show()
            }
            else if (mobile_number_text.length < 10)
            {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.lbl_enter_valid_number,
                        "Please enter the valid mobile number"
                    ),

                    Toast.LENGTH_LONG
                ).show()

            }
            else if (!UtilityUserAccout.isMobileValid(mobile_number_text))
            {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.lbl_enter_valid_number,
                        "Please enter the valid mobile number"
                    ),

                    Toast.LENGTH_LONG
                ).show()
            } else if (!CheckConnection.checkForInternet(this)) {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        "Please check your internet"
                    ),
                    Toast.LENGTH_LONG
                ).show()

            }
            else
            {
                if(DashUtils.checkForUpdate(this))
                {
                    VersionUpdateDiloge.showVersionUpdate(this!!)
                }
                else
                {

                    var intent = Intent(this, CreateForgotMpin::class.java)
                    intent.putExtra("Event",CTZ_MPN)
                    intent.putExtra("Mobile_no",mobile_number.text.toString())
                    startActivity(intent)
                }


                //  finish()
            }
        }

        signWithMpin.setOnClickListener {
            hideKeyboard(this)
            val mobile_number_text: String = mobile_number.text.toString()
            mpins = mpinEditText.text.toString()
            var session_manger = UserSessionManager(this)

            if (mobile_number_text.isNullOrEmpty())
            {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.LABEL_MB,
                        "Please enter the mobile number"
                    ),
                    Toast.LENGTH_LONG
                ).show()

            }
            else if (mobile_number_text.length < 10)
            {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.lbl_enter_valid_number,
                        "Please enter the valid mobile number"
                    ),

                    Toast.LENGTH_LONG
                ).show()

            } else if (!UtilityUserAccout.isMobileValid(mobile_number_text)) {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.lbl_enter_valid_number,
                        "Please enter the valid mobile number"
                    ),

                    Toast.LENGTH_LONG
                ).show()

            } else if (mpins.isEmpty()) {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.LABEL_LOG_ENTR_SIX_MPIN,
                        "Please enter the 6 digit MPIN"
                    ),
                    Toast.LENGTH_LONG
                ).show()

            } else if (mpins.length < 6) {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.LABEL_LOG_ENTR_SIX_MPIN,
                        "Please enter the 6 digit MPIN"
                    ),
                    Toast.LENGTH_LONG
                ).show()

            }
            else
            {
                if (session_manger.isloggin())
                {
                    if (CheckConnection.checkForInternet(this))
                    {
                        if(DashUtils.checkForUpdate(this))
                        {
                            VersionUpdateDiloge.showVersionUpdate(this!!)
                        }
                        else
                        {
                            pDialog.show()
                            //Protect AI change
                            apiNumber = 1
                            mSecurityViewModal.generateApi()
                            /*viewModel1.getUserLogin(this,mpin)*/
                        }
                    }
                    else
                    {
                        var intent = Intent(this, DashBoard::class.java)
                        startActivity(intent)
                        finish()
                        //006

                        /*
                                                Toast.makeText(
                                                    applicationContext,
                                                    languageKeySession.getPrefsData(
                                                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                                        "Please check your internet connection"
                                                    ),

                                                    Toast.LENGTH_LONG
                                                ).show()
                        */

                        /*
                                                if (flage == 1)
                                                {
                                                    var challan = Intent(this, SearchChallanOnlineActivity::class.java)
                                                    startActivity(challan)
                                                    finish()

                                                }
                                                else
                                                {
                                                    var intent = Intent(this, DashBoard::class.java)
                                                    startActivity(intent)
                                                    finish()
                                                }
                        */
                    }
                }
                else
                {
                    pDialog.show()
                    viewModel.getCitizendetailsForOtp(mobile_number_text,this)
                }

            }
        }

        signInWithOtp.setOnClickListener {
            isforgotButtonClicked = true
            hideKeyboard(this)
            val mobile_number_text: String = mobile_number.text.toString()
            if (mobile_number_text.isNullOrEmpty())
            {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.LABEL_MB,
                        "Please enter the mobile number"
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
            else if (mobile_number_text.length < 10)
            {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.lbl_enter_valid_number,
                        "Please enter the valid mobile number"
                    ),

                    Toast.LENGTH_LONG
                ).show()

            }
            else if (!UtilityUserAccout.isMobileValid(mobile_number_text))
            {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.lbl_enter_valid_number,
                        "Please enter the valid mobile number"
                    ),

                    Toast.LENGTH_LONG
                ).show()

            }
            else if (!CheckConnection.checkForInternet(this))
            {
                Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        "Please check your internet connection"
                    ),

                    Toast.LENGTH_LONG
                ).show()
            }
            else
            {
                // Log.e("calling_me","23123")
                pDialog.show()
                viewModel.getCitizendetailsforfogot(mobile_number_text,this)
            }

        }

        viewModel =
            ViewModelProvider(this, SignInModleFactory(SignInRepository(retrofitService))).get(
                SignInViewModel::class.java
            )
        viewModel.getSendOtpResponse.observe(this) {
            try {
                pDialog.dismiss()

                //    Log.e("error-obv", it.toString())
                if (it.statusCode.equals("AL001", ignoreCase = true))
                {
                    var intent = Intent(this, OtpVerificationforLoginScreen::class.java)
                    intent.putExtra("Param", it.param)
                    intent.putExtra(Contstant.IntentFlag, flage)
                    intent.putExtra("otpId", it.recordId.toString())
                    intent.putExtra("MobileNumber", mobile_number.text.toString())
                    startActivity(intent)
                    finish()

                }
                else if (it.statusCode.equals("AL022", ignoreCase = true)) {
                    UtilityUserAccout.ValidationDiloge(this, it.statusDesc)
                } else if (it.statusCode.equals("AL099", ignoreCase = true)) {
                    UtilityUserAccout.ValidationDiloge(this, it.statusDesc)
                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    val toast = Toast.makeText(
                        applicationContext,
                        it.statusDesc,
                        Toast.LENGTH_LONG
                    )
                    toast.show()

                } else {
                    val toast = Toast.makeText(
                        applicationContext,
                        "Unable to Sign In, Please try after sometime.",
                        Toast.LENGTH_LONG
                    )
                    toast.show()


                }


            } catch (error: Exception) {
                //  Log.e("error-1-", it.toString())

                val toast = Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
            }
        }

        viewModel.errorMessage.observe(this) {
            pDialog.dismiss()
            getNapixToken(this)

            val toast = Toast.makeText(
                applicationContext,
                languageKeySession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                ),
                Toast.LENGTH_LONG
            )
            toast.show()

        }
        // for verify the register user - >
        viewModel.getCitizenDetails_livedata.observe(this) {
            try {
                // Log.e("error-obv", it.toString())
                if (it.statusCode.equals("CTZN001", ignoreCase = true)) {

                    viewModel.getSendOtpResult(mobile_number.text.toString().toString())
                } else if (it.statusCode.equals("CTZN099", ignoreCase = true)) {
                    pDialog.dismiss()
                    if (it.statusDesc.equals("No Record(s) Found.", ignoreCase = true)) {
                        ValidationDilogelogin(
                            this, languageKeySession.getPrefsData(LanguageConstants.LABEL_LOGIN_NOT_REGT,
                                applicationContext.getString(R.string.mobile_number_not_registered)
                            )!!
                        )

                    } else {
                        ValidationDilogelogin(this, it.statusDesc.toString())
                    }
                } else {
                    pDialog.dismiss()
                    val toast = Toast.makeText(
                        applicationContext,
                        languageKeySession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                        ),
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }
            }
            catch (error: Exception)
            {
                pDialog.dismiss()

                // Log.e("error-1-", it.toString())
                error.printStackTrace()
                getNapixToken(this)

                val toast = Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
                /* val toast = Toast.makeText(applicationContext, session.getPrefsData( LanguageKey.label_log_unbl_sigin,"Unable to SignIn, Please try after some time"), Toast.LENGTH_LONG)
                   toast.show()*/
            }
        }

        viewModel.getCitizenDetails_error.observe(this) {
            pDialog.dismiss()

            if (it.toString().equals(Contstant.SessionExpiredCode)) {
                getNapixToken(this)
            } else {
                val toast = Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
                /* val toast = Toast.makeText(applicationContext, session.getPrefsData( LanguageKey.label_log_unbl_sigin,"Unable to SignIn, Please try after some time"), Toast.LENGTH_LONG)
                   toast.show()*/
            }
        }

        // for mPin --
        viewModel.getCitizenDetailsForOTPlivedata.observe(this) {
            try {

                // Log.e("error-obv", it.toString())
                if (it.statusCode.equals("CTZN001", ignoreCase = true))
                {
                    pDialog.dismiss()
                    if (!sessionManager.isloggin()) {
                        ValidationDilogempin(
                            this, languageKeySession.getPrefsData(
                                LanguageConstants.LABEL_LOG_SET_MPIN,
                                "You haven't set the MPIN yet, Please request for new MPIN using 'Forgot security MPIN'"
                            )!!
                        )
                    }
                }
                else if (it.statusCode.equals("CTZN099", ignoreCase = true))
                {
                    pDialog.dismiss()
                    if (it.statusDesc.equals("No Record(s) Found.", ignoreCase = true))
                    {
                        ValidationDilogelogin(
                            this, languageKeySession.getPrefsData(LanguageConstants.LABEL_LOGIN_NOT_REGT,
                                applicationContext.getString(R.string.mobile_number_not_registered)
                            )!!
                        )
                    }
                    else
                    {
                        ValidationDilogelogin(this, it.statusDesc.toString())
                    }
                }
                else
                {
                    pDialog.dismiss()
                    val toast = Toast.makeText(
                        applicationContext,
                        languageKeySession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)),
                        Toast.LENGTH_LONG)
                    toast.show()

                }


            } catch (error: Exception) {
                pDialog.dismiss()

                //   Log.e("error-1-", it.toString())
                error.printStackTrace()
                val toast = Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)),
                    Toast.LENGTH_LONG
                )
                toast.show()

                /* val toast = Toast.makeText(applicationContext, session.getPrefsData( LanguageKey.label_log_unbl_sigin,"Unable to SignIn, Please try after some time"), Toast.LENGTH_LONG)
                   toast.show()*/

            }


        }

        viewModel.getCitizenDetailsForOTPerror.observe(this) {
            //  Log.e("error--", it.toString())
            pDialog.dismiss()

            //   progressBar!!.visibility=View.GONE
            val toast = Toast.makeText(
                applicationContext,
                languageKeySession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)),
                Toast.LENGTH_LONG
            )
            toast.show()

            /* val toast = Toast.makeText(applicationContext, session.getPrefsData( LanguageKey.label_log_unbl_sigin,"Unable to SignIn, Please try after some time"), Toast.LENGTH_LONG)
                   toast.show()*/

        }

        // for forget otp --- >
        viewModel.getSendOtpResponseforforgotMpin.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true))
                {
                    var intent = Intent(this, ForgotMpinScreen::class.java)
                    intent.putExtra("otpId", it.recordId.toString())
                    intent.putExtra("MobileNumber", mobile_number.text.toString())
                    intent.putExtra("RecreateFlag", 0)

                    if (isforgotButtonClicked)
                    {
                        intent.putExtra("title", languageKeySession.getPrefsData(LanguageConstants.generate,"Generate"))
                    }
                    else
                    {
                        intent.putExtra("title", languageKeySession.getPrefsData(LanguageConstants.TITLE_FORGOT,"Forgot"))
                    }
                    startActivity(intent)

                }
                else if (!DashUtils.is_Null(it.statusDesc))
                {
                    pop_up_msg(this, it.statusDesc)
                }
                else
                {
                    val toast = Toast.makeText(
                        applicationContext,
                        languageKeySession.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESET,
                            "Unable to reset the MPIN, Please try after sometime."),
                        Toast.LENGTH_LONG
                    )
                    toast.show()

                }


            } catch (error: Exception) {
                val toast = Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESET,
                        "Unable to reset the MPIN, Please try after sometime."),
                    Toast.LENGTH_LONG
                )
                toast.show()
            }


        }

        viewModel.errorMessageforMpin.observe(this) {
            pDialog.dismiss()

            pop_up_msg(this, languageKeySession.getPrefsData(LanguageConstants.unable_to_reset_mpin,
                "Unable to reset the MPIN, Please try after sometime."))
            if (CheckConnection.checkForInternet(this))
            {
                getNapixToken(this)
            }
        }

        viewModel.getCitizenDetailsForgot_livedata.observe(this) {
            try
            {
                if (it.statusCode.equals("CTZN001", ignoreCase = true))
                {
                    var intent = Intent(this, CreateForgotMpin::class.java)
                    intent.putExtra("Event",CTZ_MPN)
                    intent.putExtra("Mobile_no",mobile_number.text.toString())
                    startActivity(intent)
                    finish()

                    // viewModel.getSendOtpResultforForgotMpin(mobile_number.text.toString(),this)
                }
                else if (it.statusCode.equals("CTZN099", ignoreCase = true))
                {
                    pDialog.dismiss()
                    if (it.statusDesc.equals("No Record(s) Found.", ignoreCase = true)) {
                        ValidationDiloge(this, languageKeySession.getPrefsData(LanguageConstants.LABEL_LOGIN_NOT_REGT,
                            applicationContext.getString(R.string.mobile_number_not_registered))!!)
                    }
                    else
                    {
                        ValidationDiloge(this, it.statusDesc.toString())
                    }
                }
                else if (it.statusCode.equals("CTZN028", ignoreCase = true)||it.statusCode.equals("CTZN027", ignoreCase = true))
                {
                    /*pDialog.dismiss()
                    var intent = Intent(this, CreateAccountScreen::class.java)
                    intent.putExtra(BY_PASS,1)
                    startActivity(intent)
                    finish()
*/
                    pDialog.dismiss()
                    if (!DashUtils.is_Null(it.statusDesc.toString()))
                    {
                        redirectPopupSignUp(this,it.statusDesc.toString())
                    }
                }
                else
                {
                    pDialog.dismiss()
                    if (!DashUtils.is_Null(it.statusDesc.toString()))
                    {
                        ValidationDiloge(this, it.statusDesc.toString())
                    }
                    else
                    {
                        val toast = Toast.makeText(
                            applicationContext,
                            languageKeySession.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESET,
                                "Unable to reset the MPIN, Please try after sometime."),
                            Toast.LENGTH_LONG
                        )
                        toast.show()

                    }
                }

            }
            catch (error: Exception)
            {
                // Log.e("error-1-", it.toString())
                pDialog.dismiss()
                val toast = Toast.makeText(
                    applicationContext,
                    languageKeySession.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESET,
                        "Unable to reset the MPIN, Please try after sometime."),

                    Toast.LENGTH_LONG)
                toast.show()
                /* val toast = Toast.makeText(applicationContext, session.getPrefsData(LanguageKey.label_log_unbl_sigin, "Unable to SignIn, Please try after some times"), Toast.LENGTH_LONG)
                    toast.show()*/
            }
        }
        viewModel.getCitizenDetailsForgot_error.observe(this) {
            // Log.e("error--", it.toString())
            pDialog.dismiss()
            if (CheckConnection.checkForInternet(this)) {
                getNapixToken(this)
            }

            //   progressBar!!.visibility=View.GONE
            val toast = Toast.makeText(
                applicationContext,
                languageKeySession.getPrefsData(LanguageConstants.unable_to_reset_mpin,
                    "Unable to change/reset the MPIN, Please try after sometime."),
                Toast.LENGTH_LONG
            )
            toast.show()
            /* val toast = Toast.makeText(applicationContext, session.getPrefsData( LanguageKey.label_log_unbl_change_rest,"Unable to Change reset the MPIN, Please try after some times"), Toast.LENGTH_LONG)
            toast.show()*/
        }

        mpinEditText.customSelectionActionModeCallback = object : ActionMode.Callback {
            override fun onCreateActionMode(mode: ActionMode?, menu: Menu?): Boolean
            {
                return false
            }

            override fun onPrepareActionMode(mode: ActionMode?, menu: Menu?): Boolean
            {
                return false
            }

            override fun onActionItemClicked(mode: ActionMode?, item: MenuItem?): Boolean
            {
                return false
            }

            override fun onDestroyActionMode(mode: ActionMode?)
            {
            }
        }

        viewModel1.getVirtualDocResult.observe(this) {
            pDialog.dismiss()
            if (it.statusCode.equals("VTLD005", true))
            {
                pDialog.dismiss()
                if (flage == 1)
                {
                    var challan = Intent(this, SearchChallanOnlineActivity::class.java)
                    startActivity(challan)
                    finish()
                }
                else
                {
                    var intent = Intent(this, DashBoard::class.java)
                    startActivity(intent)
                    finishAffinity()
                }

            }
            else if (it.statusCode.equals("VTLD001", true))
            {
                if (it.mparCitizenDocInfo.size > 12)
                {
                    try
                    {
                        virtualDocDownloder(it)
                    }
                    catch (e: Exception)
                    {

                    }
                }
                else
                {
                    SaveVirtualRCService.doSaveRC(this, it)
                }
                pDialog.dismiss()
                if (flage == 1)
                {
                    var challan = Intent(this, SearchChallanOnlineActivity::class.java)
                    startActivity(challan)
                    finish()
                }
                else
                {
                    var intent = Intent(this, DashBoard::class.java)
                    startActivity(intent)
                    finishAffinity()
                }
            }
            else if (it.statusCode.equals("VTLD090", true))
            {
                pDialog.dismiss()
                pop_up_msg(this, it.statusDesc)
            }
            else
            {
                pDialog.dismiss()
                if (flage == 1)
                {
                    var challan = Intent(this, SearchChallanOnlineActivity::class.java)
                    startActivity(challan)
                    finish()
                }
                else
                {
                    var intent = Intent(this, DashBoard::class.java)
                    startActivity(intent)
                    finishAffinity()
                }
            }
        }
        viewModel1.getVirtualDocResultError.observe(this) {
            getNapixToken(this)
            pDialog.dismiss()
            if (flage == 1)
            {
                var challan = Intent(this, SearchChallanOnlineActivity::class.java)
                startActivity(challan)
                finish()
            }
            else
            {
                var intent = Intent(this, DashBoard::class.java)
                startActivity(intent)
                finishAffinity()
            }
        }

        //get login --
        viewModel1.userLoginSuccessModel.observe(this) {

            try
            {
                if (it.statusCode.equals("CTZN001"))
                {
                    var validateTimer = ApiCallingTimer(this)
                    val dateFormat: DateFormat = SimpleDateFormat("dd-MM-yyyy")
                    val date = Date()
                    var TodayDate = dateFormat.format(date)
                    val alertsUpdateStatus = viewModel1.doValVirtualDoc(this)
                    if (!alertsUpdateStatus)
                    {
                        //Protect AI change
                        Contstant.keySet = Contstant.randomString(10)
                        var request = generateRequest()
                        mSecurityViewModal.generateUserIdApi(request)
                        /*
                                                val sessionManager = UserSessionManager(this)
                                                viewModel1.getVirtualRcDetails(sessionManager.getID(), this)
                        */
                    }
                    else
                    {
                        pDialog.dismiss()
                        if (flage == 1)
                        {
                            var challan = Intent(this, SearchChallanOnlineActivity::class.java)
                            startActivity(challan)
                            finish()
                        }
                        else
                        {

                            var intent = Intent(this, DashBoard::class.java)
                            startActivity(intent)
                            finishAffinity()

                        }
                    }
                }
                else if (it.statusCode.equals("CTZN091"))
                {
                    pDialog.dismiss()
                    pop_up_msg(this, it.statusDesc)
                }
                /* else if (it.statusCode.equals("CTZN092"))
                 {
                     //for only login with otp no need to regenerate the mPin
                     pDialog.dismiss()
                     pop_up_msg(this, it.statusDesc)
                 }*/
                else if (it.statusCode.equals("CTZN085"))
                {
                    pDialog.dismiss()
                    pop_up_msg(this, it.statusDesc)
                }
                else if (it.statusCode.equals("CTZN086"))
                {
                    pDialog.dismiss()
                    pop_up_msg(this, it.statusDesc)
                }
                else if(it.statusCode.equals("CTZN028")||it.statusCode.equals("CTZN027"))
                {
                    pDialog.dismiss()
                    redirectPopupSignUp(this,it.statusDesc)
                }
                else if (!DashUtils.is_Null(it.statusDesc))
                {
                    pDialog.dismiss()
                    pop_up_msg(this, it.statusDesc)
                }

            }
            catch (e: Exception)
            {
                pDialog.show()
                var intent = Intent(this, DashBoard::class.java)
                startActivity(intent)
                finishAffinity()

            }
        }

        viewModel1.userLoginErrorModel.observe(this) {
            pDialog.show()
            var intent = Intent(this, DashBoard::class.java)
            startActivity(intent)
            finishAffinity()
        }

        // Alert pop up code
        DashUtils.checkAndShowPopup {
            viewModel.getInformation(true)
        }

        viewModel.mPopUpResponse.observe(this) {
            try {
                if (it.statusDesc.equals(
                        "Success",
                        true
                    ) && it.mparMessageList[0].msgDesc.isNotEmpty() && it.mparMessageList[0].msgDesc.isNotBlank()
                ) {
                    popUpAlert(this@SignInScreen, it.mparMessageList[0].msgDesc)
                }
            } catch (e: Exception) {
            }
        }

        viewModel.mError.observe(this) {
        }

        //Protect AI Change
        mSecurityViewModal.mGenerateResponse.observe(this@SignInScreen) {
            pDialog.dismiss()
            try{
                if (it.data.isNullOrEmpty()) {
                    pop_up_msg(
                        this@SignInScreen,
                        "Service is temporary unavailable. Try After some time"
                    )
                } else {
                    Contstant.hashKey = AppProtecttInteractor.getProtecttTrust(
                        it.data.toString(),
                        applicationContext,
                        "prod"
                    )
                    when (apiNumber) {
                        1 -> viewModel1.getUserLogin(this@SignInScreen, mpins)
                        2 -> viewModel1.getUserLogin(this@SignInScreen, "")
                    }

                }

            }catch (e : Exception){
                pop_up_msg(
                    this@SignInScreen,
                    "Service is temporary unavailable. Try After some time"
                )
            }
        }

        //Protect AI Change
        mSecurityViewModal.mUpdateApiResponse.observe(this) {
            try {
                if (it.statusCode == "TSSP001") {
                    Contstant.keyAfterLogin = AppProtecttInteractor.getProtecttTrust(
                        it.data.toString(),
                        applicationContext,
                        "prod"
                    )
                    val sessionManager = UserSessionManager(this)
                    viewModel1.getVirtualRcDetails(sessionManager.getID(), this)

                } else {
                    pop_up_msg(
                        this@SignInScreen,
                        "Service is temporary unavailable. Try After some time"
                    )
                }
            } catch (e: Exception) {
                pop_up_msg(
                    this@SignInScreen,
                    "Service is temporary unavailable. Try After some time"
                )
            }
        }

        mSecurityViewModal.errorM.observe(this) {
            pDialog.dismiss()
            pop_up_msg(
                this@SignInScreen,
                "Service is temporary unavailable. Try After some time"
            )
        }
    }

    override fun onResume()
    {
        super.onResume()
        getNapixToken(this)
    }

    public fun ValidationDilogempin(context: Context, title: String) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body = dialog.findViewById(R.id.txt_dialog) as TextView
        body.text = title
        val yesBtn = dialog.findViewById(R.id.ok) as TextView
        yesBtn.text = languageKeySession.getPrefsData(LanguageConstants.BTN_OK,"OK")

        yesBtn.setOnClickListener {
            dialog.dismiss()
        }
        dialog.show()

    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = languageKeySession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = languageKeySession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )
        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    override fun onBackPressed()
    {
        finishAffinity()
        finish()
    }

    fun ValidationDilogelogin(context: Context, title: String) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body = dialog.findViewById(R.id.txt_dialog) as TextView
        body.text = title
        val yesBtn = dialog.findViewById(R.id.ok) as TextView
        yesBtn.setOnClickListener {
            dialog.dismiss()
            var intent = Intent(this, CreateAccountScreen::class.java)
            startActivity(intent)
            finish()
        }
        dialog.show()

    }

    private fun checkAndroidEmulatorDevice() {
        val model = Build.MODEL
        val product = Build.PRODUCT
        var isEmulator = false
        if (product != null)
        {
            isEmulator = product == "sdk" || product.contains("_sdk") || product.contains("sdk_")
        }
        if (isEmulator)
        {
            val dialogBuilder = AlertDialog.Builder(this)
            dialogBuilder.setMessage("It seems device is virtual, Please proceed with real device.")
                .setCancelable(false)
                .setPositiveButton("Okay", DialogInterface.OnClickListener {

                        dialog, id ->
                    finish()

                })

            val alert = dialogBuilder.create()
            alert.setTitle("Information")
            alert.show()
        }
        else if(Contstant.isDebugModeEnable(this))
        {
            Contstant.alertDilogSec(this, getString(R.string.usbdebug))
        }

    }


    fun virtualDocDownloder(virtualdetails: GetVirtualDocDetails) {
        var databasehelper = DatabaseHelper(this)
        var mparCitizenDocInfo: ArrayList<MparCitizenDocInfo> = virtualdetails.mparCitizenDocInfo

        if (mparCitizenDocInfo.size > 0) {
            val helper: DatabaseHelper = DatabaseHelper.getInstance(this)
            helper.deleteCreateDocRCTable()
            helper.close()
        }
        for (i in mparCitizenDocInfo.indices) {
            if (mparCitizenDocInfo[i].docType.trim().equals("RC", true)) {
                var count = databasehelper.saveRCDetails(
                    mparCitizenDocInfo[i].docNumber,
                    mparCitizenDocInfo[i].docId.toString(),
                    null,
                    0
                )
                RCDownloads.doDownloadRC(this, mparCitizenDocInfo[i].docId.toString())
            }

            if (mparCitizenDocInfo[i].docType.trim().equals("DL", true)) {
                if (!DashUtils.is_Null(mparCitizenDocInfo[i].docDob)) {
                    var dl_number: String = mparCitizenDocInfo[i].docNumber
                    if (DashUtils.is_Null(mparCitizenDocInfo[i].docDob) || mparCitizenDocInfo[i].docDob.equals(
                            "null",
                            true
                        )
                    ) {
                        getDOB(dl_number, mparCitizenDocInfo[i].docId.toString(), this)
                    } else {
                        var count = databasehelper.saveDLDetails(
                            dl_number,
                            null,
                            mparCitizenDocInfo[i].docId.toString(),
                            mparCitizenDocInfo[i].docDob
                        )
                    }
                }
                else {
                    getDOB(
                        mparCitizenDocInfo[i].docNumber,
                        mparCitizenDocInfo[i].docId.toString(),
                        this)
                }
            }
        }
        var validateTimer = ApiCallingTimer(this)
        val dateFormat: DateFormat = SimpleDateFormat("dd-MM-yyyy")
        val date = Date()
        var TodayDate = dateFormat.format(date)
        validateTimer.saveTimer(TodayDate)
    }

    fun getDOB(dl: String, doc: String, context: Context)
    {
        val mId = Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        var UserSessionManager = UserSessionManager(context)
        var currentTime: String = System.currentTimeMillis().toString()
        val mDlService = DlService.getInstance(context)
        val requestBody: RequestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            DlUtilFields.getRequestParamV1(dl, null, context, mId, UserSessionManager.getMobileNo())
                .toString()
        )
        val response = mDlService.getDlDetailsWitoutDOB(NapixCons.getNexgenNrapi()+ APIController.getInstance().GetLicenceDetails(),requestBody, currentTime)
        response.enqueue(object : Callback<SecurityModle> {
            override fun onResponse(call: Call<SecurityModle>, response: Response<SecurityModle>) {
                try {
                    val res = response?.body()
                    var decryptedString: String =
                        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(Base64.getDecoder().decode(res?.data))
                            ).toString()
                        } else {
                            SecurityNexGen.decryptWithAES(
                                currentTime,
                                String(
                                    android.util.Base64.decode(
                                        res?.data,
                                        android.util.Base64.DEFAULT
                                    )
                                )
                            ).toString()
                        }

                    val gson = Gson()
                    val mDLNewServiceModle: DLWithoutdobModel =
                        gson.fromJson(decryptedString.toString(), DLWithoutdobModel::class.java)
                    if (!DashUtils.is_Null(mDLNewServiceModle.dlobj.dlLicno)) {
                        var databaseHelper = DatabaseHelper(context)
                        var count = databaseHelper.saveOrUpdateDLDetails(
                            mDLNewServiceModle.dlobj.dlLicno.trim(),
                            null,
                            doc,
                            mDLNewServiceModle.bioObj?.bioDob
                        )
                    } else {
                        var databaseHelper = DatabaseHelper(context)
                        var count = databaseHelper.saveOrUpdateDLDetails(dl, null, doc, null)

                        //deletDOC(doc,context)
                    }
                } catch (erro: Exception) {
                    erro.printStackTrace()
                    //  deletDOC(doc,context)
                    var databaseHelper = DatabaseHelper(context)
                    var count = databaseHelper.saveOrUpdateDLDetails(dl, null, doc, null)


                }
            }

            override fun onFailure(call: Call<SecurityModle>, t: Throwable?) {
                var databaseHelper = DatabaseHelper(context)
                var count = databaseHelper.saveOrUpdateDLDetails(dl, null, doc, null)

            }
        })
    }

    //--->

    private fun init() {
        executor = ContextCompat.getMainExecutor(this)
        callBack = object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationFailed() {
                super.onAuthenticationFailed()
                //   Toast.makeText(this@SignInScreen, getString(R.string.error_unknown), Toast.LENGTH_LONG).show()
            }

            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                super.onAuthenticationSucceeded(result)
                var session_manger = UserSessionManager(this@SignInScreen)
                if (session_manger.isloggin())
                {
                    if (CheckConnection.checkForInternet(this@SignInScreen))
                    {
                        //Protect AI change
                        pDialog.show()
                        apiNumber = 2
                        mSecurityViewModal.generateApi()
                        /*viewModel1.getUserLogin(this@SignInScreen," ")*/
                    }
                    else
                    {
                        //006

                        var intent = Intent(this@SignInScreen, DashBoard::class.java)
                        startActivity(intent)
                        finish()
//
                        /*
                                                Toast.makeText(
                                                    applicationContext,
                                                    languageKeySession.getPrefsData(
                                                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                                        "Please check your internet connection"
                                                    ),

                                                    Toast.LENGTH_LONG
                                                ).show()
                        */

//                        if (flage == 1)
//                        {
//                            var challan = Intent(this@SignInScreen, SearchChallanOnlineActivity::class.java)
//                            startActivity(challan)
//                            finish()
//
//                        }
//                        else
//                        {
//                            var intent = Intent(this@SignInScreen, DashBoard::class.java)
//                            startActivity(intent)
//                            finish()
//
//                        }
                    }
                }
            }

            override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                super.onAuthenticationError(errorCode, errString)
                //  Toast.makeText(this@SignInScreen, getErrorMessage(errorCode), Toast.LENGTH_LONG).show()
            }
        }
        biometricPrompt = BiometricPrompt(this, executor, callBack)
    }


    private fun authenticateWithBiometrics()
    {
        val promptInfo = BiometricPrompt.PromptInfo.Builder().apply {
            setTitle(getString(R.string.title_biometric_dialog))
            setDescription(getString(R.string.text_description_biometrics_dialog))
            setAllowedAuthenticators(BiometricManager.Authenticators.BIOMETRIC_WEAK or BiometricManager.Authenticators.DEVICE_CREDENTIAL)
        }.build()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP && Build.VERSION.SDK_INT < Build.VERSION_CODES.N) {
            keyguardManager = getSystemService(KEYGUARD_SERVICE) as KeyguardManager
            keyguardManager?.let { manager ->
                if (manager.isKeyguardSecure)
                {
                    biometricPrompt.authenticate(promptInfo)
                }
                else
                {
                    startActivityForResult(setUpDeviceLockInAPIBelow23Intent(),
                        FaceDetection.RC_DEVICE_CREDENTIAL_ENROLL
                    )
                }
            }
        } else {
            biometricPrompt.authenticate(promptInfo)
        }
    }




    private fun getErrorMessage(errorCode: Int): String {
        return when (errorCode) {
            BiometricPrompt.ERROR_NEGATIVE_BUTTON -> {
                getString(R.string.message_user_app_authentication)
            }
            BiometricPrompt.ERROR_HW_UNAVAILABLE -> {
                getString(R.string.error_hw_unavailable)
            }
            BiometricPrompt.ERROR_UNABLE_TO_PROCESS -> {
                getString(R.string.error_unable_to_process)
            }
            BiometricPrompt.ERROR_TIMEOUT -> {
                getString(R.string.error_time_out)
            }
            BiometricPrompt.ERROR_NO_SPACE -> {
                getString(R.string.error_no_space)
            }
            BiometricPrompt.ERROR_CANCELED -> {
                getString(R.string.error_canceled)
            }
            BiometricPrompt.ERROR_LOCKOUT -> {
                getString(R.string.error_lockout)
            }
            BiometricPrompt.ERROR_VENDOR -> {
                getString(R.string.error_vendor)
            }
            BiometricPrompt.ERROR_LOCKOUT_PERMANENT -> {
                getString(R.string.error_lockout_permanent)
            }
            BiometricPrompt.ERROR_USER_CANCELED -> {
                getString(R.string.error_user_canceled)
            }
            BiometricPrompt.ERROR_NO_BIOMETRICS -> {
                checkAPILevelAndProceed()
                getString(R.string.error_no_biometrics)
            }
            BiometricPrompt.ERROR_HW_NOT_PRESENT -> {
                getString(R.string.error_hw_not_present)
            }
            BiometricPrompt.ERROR_NO_DEVICE_CREDENTIAL -> {
                startActivityForResult(biometricsEnrollIntent(), FaceDetection.RC_BIOMETRICS_ENROLL)
                getString(R.string.error_no_device_credentials)
            }
            BiometricPrompt.ERROR_SECURITY_UPDATE_REQUIRED -> {
                getString(R.string.error_security_update_required)
            }
            else -> {
                getString(R.string.error_unknown)
            }
        }
    }

    private fun biometricsEnrollIntent(): Intent {
        return Intent(Settings.ACTION_BIOMETRIC_ENROLL).apply {
            putExtra(
                Settings.EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED,
                BiometricManager.Authenticators.BIOMETRIC_WEAK or BiometricManager.Authenticators.DEVICE_CREDENTIAL
            )
        }
    }

    private fun setUpDeviceLockInAPIBelow23Intent(): Intent {
        return Intent(Settings.ACTION_SECURITY_SETTINGS)
    }

    private fun checkAPILevelAndProceed()
    {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP && Build.VERSION.SDK_INT < Build.VERSION_CODES.N)
        {
            startActivityForResult(setUpDeviceLockInAPIBelow23Intent(), FaceDetection.RC_DEVICE_CREDENTIAL_ENROLL)
        }
        else
        {
            startActivityForResult(biometricsEnrollIntent(), FaceDetection.RC_BIOMETRICS_ENROLL)
        }
    }

    fun redirectPopupSignUp(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = languageKeySession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = languageKeySession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )
        ok_button.setOnClickListener {
            var intent = Intent(this, CreateAccountScreen::class.java)
            intent.putExtra(BY_PASS,1)
            startActivity(intent)
            finish()
            d.dismiss()
        }
        d.show()
    }

    // Alert pop up code
    private fun popUpAlert(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.alert_pop_up)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val msg: TextView = d.findViewById(R.id.pop_up_msg)
        val closeButton: TextView = d.findViewById(R.id.pop_up_close)
        val tvTitle: TextView = d.findViewById(R.id.tv_title)
        val alertCross: ImageView = d.findViewById(R.id.alert_cross)

        closeButton.text = languageKeySession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )
        closeButton.setOnClickListener {
            d.dismiss()
        }
        alertCross.setOnClickListener {
            d.dismiss()
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            msg.text = Html.fromHtml(message, Html.FROM_HTML_MODE_LEGACY)
        } else {
            msg.text = Html.fromHtml(message)
        }
        msg.movementMethod = android.text.method.LinkMovementMethod.getInstance()


        d.show()
    }

    private fun generateRequest(): NewUserIdRequest {
        Log.d("keyAfterLogin==", Contstant.keySet)

        val mm = UserSessionManager(this@SignInScreen)
        return NewUserIdRequest(
            citizenLogin = CitizenLogin(
                ctzRecordId = mm.getID().toInt(), ctzMobile = mm.getMobileNo()
            ), recordId = mm.getID().toInt(), mid = mm.getMobileNo(), cgid = Contstant.keySet
        )
    }
}

