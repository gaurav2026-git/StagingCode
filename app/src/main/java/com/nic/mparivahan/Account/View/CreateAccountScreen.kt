package com.nic.mparivahan.Account.View

import ai.protectt.app.security.main.AppProtecttInteractor
import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.text.Html
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.ViewGroup
import android.view.Window
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.AbtCntctTerms.AboutUs
import com.nic.mparivahan.Account.Adapter.StateAdapter
import com.nic.mparivahan.Account.CreateAccountServices
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.Model.State
import com.nic.mparivahan.Account.Model.StateMaster
import com.nic.mparivahan.Account.Repository.CreateAccountRepoistory
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SecurityFactory
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Account.ViewModel.CreateAccountScreenModelFactory
import com.nic.mparivahan.Account.ViewModel.CreateAccountViewModel
import com.nic.mparivahan.Account.ViewModel.SignInModleFactory
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.Account.ViewModel.VerifyMobileNumberUserRegisterModelFactory
import com.nic.mparivahan.Account.ViewModel.VerifyMobileNumberUserRegisterViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.BY_PASS
import com.nic.mparivahan.Conts.Contstant.Companion.USERALREADY
import com.nic.mparivahan.Conts.LanguageChange.Companion.create_account_screen_language
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Welcome.ValAppUser
import com.nic.mparivahan.databinding.MvvmSignUpBinding

class CreateAccountScreen : AppCompatActivity() {
    override fun onBackPressed() {
        var intent = Intent(this, SignInScreen::class.java)
        startActivity(intent)
        finish()
    }

    private lateinit var binding: MvvmSignUpBinding
    lateinit var redirectToSignScreen: TextView
    lateinit var submit: LinearLayout
    lateinit var fullname: EditText
    lateinit var mobile_number: EditText
    lateinit var mpin: EditText
    lateinit var confirmMpin: EditText
    lateinit var email: EditText
    lateinit var viewModel: CreateAccountViewModel
    lateinit var retrofitService: CreateAccountServices
    lateinit var pDialog: ProgressDialog
    lateinit var backButton: ImageView
    lateinit var showmpin: ImageView
    lateinit var confirmShowMpin: ImageView
    lateinit var select_spinner: Spinner
    lateinit var signUpTermCond: TextView
    lateinit var viewModelReg: VerifyMobileNumberUserRegisterViewModel
    lateinit var retrofitServiceReg: CreateAccountServices
    var rootcondition: Int = 0

    lateinit var langSession: LanguageKeySession
    lateinit var mSignInViewModel: SignInViewModel
    private lateinit var mSignService: SignService

    //Protect AI change
    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity

    //Protect AI change
    var mobile_number_texts = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = MvvmSignUpBinding.inflate(layoutInflater)
        Contstant.forScreenCapture(this)
        setContentView(binding.root)
        ValAppUser.asc(this)
        create_account_screen_language(this, binding)
        langSession = LanguageKeySession(this@CreateAccountScreen)
        redirectToSignScreen = findViewById(R.id.sign_in)
        submit = findViewById(R.id.submit);
        fullname = findViewById(R.id.full_name)
        mobile_number = findViewById(R.id.mobile_number)
        mpin = findViewById(R.id.mpin)
        confirmMpin = findViewById(R.id.confirmMpin)
        email = findViewById(R.id.email)
        showmpin = findViewById(R.id.showmpin)
        confirmShowMpin = findViewById(R.id.confirmShowMpin)
        select_spinner = findViewById(R.id.select_spinner)
        signUpTermCond = findViewById(R.id.signUpTermCond)
        retrofitService = CreateAccountServices.getInstance(this@CreateAccountScreen)
        viewModel = ViewModelProvider(
            this,
            CreateAccountScreenModelFactory(CreateAccountRepoistory(retrofitService))
        )[CreateAccountViewModel::class.java]

        viewModelReg = ViewModelProvider(
            this,
            VerifyMobileNumberUserRegisterModelFactory(CreateAccountRepoistory(retrofitService))
        )[VerifyMobileNumberUserRegisterViewModel::class.java]

        //Protect AI change
        mGenerateSecurity = GenerateSecurity.getInstance(this@CreateAccountScreen)
        mSecurityViewModal = ViewModelProvider(
            this,
            SecurityFactory(SecurityRepo(mGenerateSecurity))
        )[SecurityViewModal::class.java]

        showmpin.setOnClickListener {

            if (mpin.transformationMethod.equals(PasswordTransformationMethod.getInstance())) {
                showmpin.setImageResource(R.drawable.pass_visible);
                mpin.transformationMethod = HideReturnsTransformationMethod.getInstance();
            } else {
                showmpin.setImageResource(R.drawable.mvvm_visibility);
                mpin.transformationMethod = PasswordTransformationMethod.getInstance();

            }
        }

        confirmShowMpin.setOnClickListener {

            if (confirmMpin.transformationMethod.equals(PasswordTransformationMethod.getInstance())) {
                confirmShowMpin.setImageResource(R.drawable.pass_visible);
                confirmMpin.transformationMethod = HideReturnsTransformationMethod.getInstance();
            } else {
                confirmShowMpin.setImageResource(R.drawable.mvvm_visibility);
                confirmMpin.transformationMethod = PasswordTransformationMethod.getInstance();

            }
        }

        backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener {

            val intent = Intent(this, SignInScreen::class.java)
            startActivity(intent)
            finish()
        }

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        if (intent != null) {
            rootcondition = intent.getIntExtra(BY_PASS, 0)
        }

        val stateMas = PaggingSession(this)
        val state = stateMas.getStateMaster()


        if (state.equals("0")) {
            pDialog.show()
            viewModel.getStateMasterForSignUp()
        } else {
            pDialog.show()
            viewModel.getStateMasterForSignUp()
        }

        viewModel.getSendOtpResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    val fullname_text: String = fullname.text.toString()
                    val mobile_number_text: String = mobile_number.text.toString()
                    val mpin_text: String = mpin.text.toString()
                    val email_text: String = email.text.toString()
                    val seleted_state_code = select_spinner.selectedItem as State

                    val intent = Intent(this, VerifyMobileNumberUserRegister::class.java)
                    intent.putExtra("Param", it.param)
                    intent.putExtra("FullName", fullname_text)
                    intent.putExtra("MobileNo", mobile_number_text)
                    intent.putExtra("MPIN", mpin_text)
                    intent.putExtra("Email", email_text)
                    intent.putExtra("StateCode", seleted_state_code.stateCode.toString())
                    intent.putExtra("otpId", it.recordId.toString())
                    startActivity(intent)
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
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_UNBL_SIGNUP,
                            "Unable to SignUp, Please try after some time"
                        ),
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }

            } catch (error: Exception) {
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_SIGNUP,
                        "Unable to SignUp, Please try after some time"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()

            }

        }

        viewModel.errorMessage.observe(this) {
            pDialog.dismiss()
            val toast = Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_UNBL_SIGNUP,
                    "Unable to SignUp, Please try after some time"
                ),
                Toast.LENGTH_LONG
            )
            toast.show()

        }
        redirectToSignScreen.setOnClickListener {
            val intent = Intent(this, SignInScreen::class.java)
            startActivity(intent)
            finish()
        }

        submit.setOnClickListener {

            val fullname_text: String = fullname.text.toString()
            val mobile_number_text: String = mobile_number.text.toString()
            mobile_number_texts = mobile_number.text.toString()
            val mpin_text: String = mpin.text.toString()
            val confirmMpinTxt: String = confirmMpin.text.toString()
            val email_text: String = email.text.toString()


            if (select_spinner.selectedItemPosition == 0) {
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_SEL_STATE,
                        "Please select state"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()

            } else if (fullname_text.length < 3) {
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_ENTR_NAME,
                        "Please enter the full name"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
            } else if (mobile_number_text.isNullOrEmpty() || mobile_number_text.length < 10) {
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_,
                        "Please enter the valid mobile number"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
            } else if (mpin_text.length < 6) {
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_ENTR_VALID_DIG_PIN,
                        "Please enter valid 6 digit MPIN"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()

            } else if (confirmMpinTxt.length < 6) {
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_ENTR_VALID_DIG_PIN,
                        "Please enter valid 6 digit MPIN"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
            } else if (mpin_text != confirmMpinTxt) {
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.mismatch_mpin,
                        "MPIN & confirm MPIN should be same"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
            } else if (email_text.isNullOrEmpty()) {
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_ENTR_EMAILID,
                        "Please enter the email Id"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()

            } else if (!UtilityUserAccout.isValidString(email_text)) {
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABLE_LOG_ENTR_VALID_EMAIL,
                        "Please enter the valid email Id"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
            } else if (!UtilityUserAccout.isMobileValid(mobile_number_text)) {
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_,
                        "Please enter the valid mobile number"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()

            } else {
                pDialog.show()

                //Protect AI change
                mSecurityViewModal.generateApi()

                /*
                                if (rootcondition == 1) {
                                    viewModel.getSendOtpResult(mobile_number.text.toString(), 101)
                                } else {
                                    viewModel.getCitizendetails(mobile_number_text, this)
                                }
                */
            }
        }

        viewModel.getCitizenDetails_livedata.observe(this) {
            try {
                if (it.statusCode.equals("CTZN001", ignoreCase = true)) {

                    pDialog.dismiss()
                    ValidationDilogeRegister(this, USERALREADY)
                } else if (it.statusCode.equals(
                        "CTZN099",
                        ignoreCase = true
                    ) || it.statusCode.equals("CTZN089", ignoreCase = true)
                ) {
                    try {
                        val fullname_text: String = fullname.text.toString()
                        val mobile_number_text: String = mobile_number.text.toString()
                        val mpin_text: String = mpin.text.toString()
                        val email_text: String = email.text.toString()
                        var seleted_state_code = select_spinner.selectedItem as State
                        //  pDialog.dismiss()

                        //Protect AI change
                        mSecurityViewModal.generateApi()
                        /*viewModel.getSendOtpResult(mobile_number.text.toString(), 101)*/

                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    val toast = Toast.makeText(
                        applicationContext,
                        it.statusDesc,
                        Toast.LENGTH_LONG
                    )
                    toast.show()


                } else {
                    pDialog.dismiss()

                    val toast = Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_UNBL_SIGNUP,
                            "Unable to SignUp, Please try after some time"
                        ),

                        Toast.LENGTH_LONG
                    )
                    toast.show()

                }


            } catch (error: Exception) {
                pDialog.dismiss()

                error.printStackTrace()

                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_SIGNUP,
                        "Unable to SignUp, Please try after some time"
                    ),

                    Toast.LENGTH_LONG
                )
                toast.show()

            }


        }

        viewModel.getCitizenDetails_error.observe(this) {
            //  Log.e("error--", it.toString())
            pDialog.dismiss()

            //   progressBar!!.visibility=View.GONE
            val toast = Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.LABLE_LOG_UNBL_SIGNIN,
                    "Unable to SignIn, Please try after some time"
                ),
                Toast.LENGTH_LONG
            )
            toast.show()

        }


        //register user -- >
        viewModelReg.userRegisterResult.observe(this) {
            //   Log.e("if", it.toString())
            try {
                if (it.statusCode.equals("CTZN001", ignoreCase = true)) {
                    //need to be citizen details in mParivahan
                    viewModel.getCitizendetailsReg(mobile_number.text.toString(), this)
                } else {
                    pDialog.dismiss()
                    pop_up_msg(
                        this, langSession.getPrefsData(
                            LanguageConstants.unable_to_regsiter,
                            "Unable to register the user. Please try after some time"
                        )
                    )
                }
            } catch (error: Exception) {
                pDialog.dismiss()
                pop_up_msg(
                    this, langSession.getPrefsData(
                        LanguageConstants.unable_to_regsiter,
                        "Unable to register the user. Please try after some time"
                    )
                )
            }

        }

        viewModelReg.UserRegisterError.observe(this) {
            pDialog.dismiss()
            //   Log.e("error", it.toString())
            pop_up_msg(
                this, langSession.getPrefsData(
                    LanguageConstants.unable_to_regsiter,
                    "Unable to register the user. Please try after some time"
                )
            )
        }


        //for showing the statelist -- >
        viewModel.StateMaster.observe(this) {
            try {
                if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                    pDialog.dismiss()
                    val state_list = it.states as ArrayList<State>
                    state_list.add(
                        0, State(
                            langSession.getPrefsData(
                                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                                "Select State"
                            ).toString(), "0", false, false, 0
                        )
                    )
                    val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
                    select_spinner.adapter = adapter

                } else {
                    pDialog.dismiss()
                    val state_list = ArrayList<State>()
                    state_list.add(
                        0, State(
                            langSession.getPrefsData(
                                LanguageConstants.EDIT_DL_SERV_SELC_STATE,
                                "Select State"
                            ).toString(), "0", false, false, 0
                        )
                    )
                    val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
                    select_spinner.adapter = adapter

                }
            } catch (error: Exception) {
                pDialog.dismiss()
                error.printStackTrace()
                val state_list = ArrayList<State>()
                state_list.add(0, State("Select State", "0", false, false, 0))
                val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
                select_spinner.adapter = adapter
            }


        }

        viewModel.StateMaster_Error.observe(this) {
            pDialog.dismiss()
            val state_list = ArrayList<State>()
            state_list.add(0, State("Select State", "0", false, false, 0))
            val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
            select_spinner.adapter = adapter


        }


        //citizen id for reg -- >
        viewModel.getCitizenDetailsReg_livedata.observe(this) {
            try {
                // Log.e("error-obv", it.toString())
                if (it.statusCode.equals("CTZN001", ignoreCase = true)) {

                } else if (it.statusCode.equals("CTZN099", ignoreCase = true)) {

                } else {
                    pDialog.dismiss()

                    val toast = Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABLE_LOG_UNBL_SIGNIN,
                            "Unable to SignIn, Please try after some time"
                        ),
                        Toast.LENGTH_LONG
                    )
                    toast.show()

                }


            } catch (error: Exception) {
                pDialog.dismiss()

                //  Log.e("error-1-", it.toString())
                error.printStackTrace()

                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABLE_LOG_UNBL_SIGNIN,
                        "Unable to SignIn, Please try after some time"
                    ),
                    Toast.LENGTH_LONG
                )
                toast.show()
            }


        }

        viewModel.getCitizenDetailsReg_error.observe(this) {
            //  Log.e("error--", it.toString())
            pDialog.dismiss()

            //   progressBar!!.visibility=View.GONE
            val toast = Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.LABLE_LOG_UNBL_SIGNIN,
                    "Unable to SignIn, Please try after some time"
                ),

                Toast.LENGTH_LONG
            )
            toast.show()
        }

        signUpTermCond.setOnClickListener {
            val dialog = Dialog(this@CreateAccountScreen)
            dialog.setContentView(R.layout.term_cond_dialog)
            dialog.let {
                val width = ViewGroup.LayoutParams.MATCH_PARENT
                val height = ViewGroup.LayoutParams.MATCH_PARENT
                it.window?.setLayout(width, height)
            }

            dialog.setCanceledOnTouchOutside(true)
            dialog.setCancelable(true)

            val aboutUsUrl: String = NapixCons.getNapixPages() + langSession.getlangCode()
                .toString() + "/mparivahan-info-terms-of-use.html"
            val cancelIv: ImageView = dialog.findViewById(R.id.cancelIv)
            val termConditionWv: WebView = dialog.findViewById(R.id.termConditionWv)

            cancelIv.setOnClickListener {
                dialog.dismiss()
            }
            termConditionWv.webViewClient = AboutUs.MyWebViewClient()
            termConditionWv.loadUrl(aboutUsUrl)
            termConditionWv.clearCache(true)
            dialog.show()
        }

        // Alert pop up code
        mSignService = SignService.getInstance(this@CreateAccountScreen)
        mSignInViewModel = ViewModelProvider(
            this,
            SignInModleFactory(SignInRepository(mSignService))
        )[SignInViewModel::class.java]

        // Alert pop up code
        DashUtils.checkAndShowPopup {
            mSignInViewModel.getInformation(true)
        }

        mSignInViewModel.mPopUpResponse.observe(this) {
            try {
                if (it.statusDesc.equals(
                        "Success",
                        true
                    ) && it.mparMessageList[0].msgDesc.isNotEmpty() && it.mparMessageList[0].msgDesc.isNotBlank()
                ) {
                    popUpAlert(this@CreateAccountScreen, it.mparMessageList[0].msgDesc)
                }
            } catch (e: Exception) {
            }
        }

        mSignInViewModel.mError.observe(this) {
        }


        mSecurityViewModal.mGenerateResponse.observe(this) {
            pDialog.dismiss()
            try{
                if (it.data.isNullOrEmpty()) {
                    pop_up_msg(
                        this@CreateAccountScreen,
                        "Service is temporary unavailable. Try After some time"
                    )
                } else {
                    Contstant.hashKey = AppProtecttInteractor.getProtecttTrust(
                        it.data.toString(),
                        applicationContext,
                        "prod"
                    )
                    if (rootcondition == 1) {
                        viewModel.getSendOtpResult(mobile_number.text.toString(), 101)
                    } else {
                        viewModel.getCitizendetails(mobile_number_texts, this)
                    }
                }
            }catch (e : Exception){
                pDialog.dismiss()
                pop_up_msg(
                    this@CreateAccountScreen,
                    "Service is temporary unavailable. Try After some time"
                )
            }
        }

        mSecurityViewModal.errorM.observe(this){
            pDialog.dismiss()
            pop_up_msg(
                this@CreateAccountScreen,
                "Service is temporary unavailable. Try After some time"
            )
        }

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

        closeButton.text = langSession.getPrefsData(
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

    private class MyWebViewClient : WebViewClient() {

        @SuppressLint("NewApi")
        override fun shouldOverrideUrlLoading(
            view: WebView?,
            request: WebResourceRequest?
        ): Boolean {
            val url = request?.url.toString()
            view?.loadUrl(url)
            return true
        }


        override fun onReceivedError(
            view: WebView,
            request: WebResourceRequest,
            error: WebResourceError
        ) {
            super.onReceivedError(view, request, error)
        }

    }


    public fun ValidationDilogeRegister(context: Context, title: String) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body = dialog.findViewById(R.id.txt_dialog) as TextView
        body.text = title
        val yesBtn = dialog.findViewById(R.id.ok) as TextView
        yesBtn.setOnClickListener {
            dialog.dismiss()
            var intent = Intent(this, SignInScreen::class.java)
            startActivity(intent)
            finish()
        }
        dialog.show()

    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    fun setState(it: StateMaster) {

        try {

            if (it.statusCode.equals("MSTR001", ignoreCase = true)) {
                pDialog.dismiss()
                var state_list = it.states as ArrayList<State>
                state_list.add(0, State("Select State", "0", false, false, 0))
                /////session.getPrefsData( LanguageKey.select_traff_state,"Select State")
                val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
                //    adapter.setDropDownViewResource(R.layout.custom_spinner)
                select_spinner.adapter = adapter


            } else {
                pDialog.dismiss()
                var state_list = ArrayList<State>()
                state_list.add(0, State("Select State", "0", false, false, 0))
                val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
                select_spinner.adapter = adapter
            }
        } catch (error: Exception) {
            pDialog.dismiss()
            error.printStackTrace()
            var state_list = ArrayList<State>()
            state_list.add(0, State("Select State", "0", false, false, 0))
            val adapter = StateAdapter(this, state_list as ArrayList<State?>?)
            select_spinner.adapter = adapter
        }

    }
}

