package com.nic.mparivahan.Account.View.change

import ai.protectt.app.security.main.AppProtecttInteractor
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.provider.Settings
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.ActionMode
import android.view.Menu
import android.view.MenuItem
import android.view.Window
import android.view.WindowManager
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.Account.Model.MparCitizenUser
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SecurityFactory
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.View.ForgotMpinScreen
import com.nic.mparivahan.Account.ViewModel.OtpVerificationforLoginScreenModelFactory
import com.nic.mparivahan.Account.ViewModel.OtpVerificationforLoginScreenViewModel
import com.nic.mparivahan.Account.ViewModel.SignInModleFactory
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.CTZ_MPN
import com.nic.mparivahan.Conts.Contstant.Companion.CTZ_SIG
import com.nic.mparivahan.Conts.Contstant.Companion.isRepeatedDigit
import com.nic.mparivahan.Conts.Contstant.Companion.isSequenceMatch
import com.nic.mparivahan.Conts.Contstant.Companion.ismPinSameAsOld
import com.nic.mparivahan.Conts.Contstant.Companion.ismPindigitSame
import com.nic.mparivahan.Conts.LanguageChange.Companion.create_new_mpin_language
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.RCDownloadService.SaveVirtualRCService
import com.nic.mparivahan.ProfileDetails.ProfileInterface.UserBloodDetails
import com.nic.mparivahan.ProfileDetails.ProfileService.SaveCitizenProfileService
import com.nic.mparivahan.ProfileDetails.ProfileUtils.ProfileUtilsFields
import com.nic.mparivahan.ProfileDetails.Repository.UserBloodRepository
import com.nic.mparivahan.ProfileDetails.ViewModel.UserBloodFactory
import com.nic.mparivahan.ProfileDetails.ViewModel.UserBloodViewModel
import com.nic.mparivahan.PushNotification.NaxpToKenService.Companion.NapixToken
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.ApiCallingTimer
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Welcome.ValAppUser
import com.nic.mparivahan.databinding.MvvmNewPinBinding

class CreateForgotMpin : AppCompatActivity()
{
    lateinit var mpinEditText: EditText
    lateinit var confirmMpinEt: EditText
    lateinit var mobile_number: String
    lateinit var EventSMS: String


    lateinit var mParivhanUser: String
    lateinit var backButton: ImageView
    lateinit var showmpin: ImageView
    lateinit var confirmShowMpin: ImageView
    lateinit var viewModel: OtpVerificationforLoginScreenViewModel
    lateinit var viewModelOtp: SignInViewModel

    lateinit var retrofitService: SignService
    lateinit var userSessionManager: UserSessionManager
    lateinit var pDialog: ProgressDialog
    lateinit var databaseHelper: DatabaseHelper
    lateinit var langSession: LanguageKeySession
    private lateinit var binding: MvvmNewPinBinding
    lateinit var mUserBloodViewModel: UserBloodViewModel
    lateinit var mUserService: UserBloodDetails

    //Protect AI change
    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = MvvmNewPinBinding.inflate(layoutInflater)
        if(Contstant.Nexgendebug)
        {
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
        else
        {
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE)
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
        setContentView(binding.root)
        ValAppUser.asc(this)
        create_new_mpin_language(this, binding)
        langSession = LanguageKeySession(this@CreateForgotMpin)
        retrofitService = SignService.getInstance(this@CreateForgotMpin)
        mpinEditText = findViewById(R.id.mpinEditText)
        confirmMpinEt = findViewById(R.id.confirmMpinEt)
        showmpin = findViewById(R.id.showmpin)
        confirmShowMpin = findViewById(R.id.confirmShowmpin)
        databaseHelper = DatabaseHelper.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(langSession.getPrefsData(
            LanguageConstants.label_challan_please_wait,
            "Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        userSessionManager = UserSessionManager(this)
        backButton = findViewById(R.id.backButton);
        mUserService = UserBloodDetails.getInstance(this)
        mUserBloodViewModel =
            ViewModelProvider(this, UserBloodFactory(UserBloodRepository(mUserService))).get(
                UserBloodViewModel::class.java)

        viewModelOtp =
            ViewModelProvider(this, SignInModleFactory(SignInRepository(retrofitService))).get(
                SignInViewModel::class.java
            )

        backButton.setOnClickListener {
            //  val intent = Intent(this, CreateForgotMpin::class.java)
            //  startActivity(intent)
            finish()
        }

        mpinEditText.customSelectionActionModeCallback = object : ActionMode.Callback
        {
            override fun onCreateActionMode(mode: ActionMode?, menu: Menu?): Boolean
            {
                return false
            }
            override fun onPrepareActionMode(mode: ActionMode?, menu: Menu?): Boolean {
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
        confirmMpinEt.customSelectionActionModeCallback = object : ActionMode.Callback {
            override fun onCreateActionMode(mode: ActionMode?, menu: Menu?): Boolean {
                return false
            }

            override fun onPrepareActionMode(mode: ActionMode?, menu: Menu?): Boolean {
                return false
            }

            override fun onActionItemClicked(mode: ActionMode?, item: MenuItem?): Boolean {
                return false
            }

            override fun onDestroyActionMode(mode: ActionMode?) {
            }
        }

        showmpin.setOnClickListener {

            if (mpinEditText.transformationMethod
                    .equals(PasswordTransformationMethod.getInstance())
            ) {
                showmpin.setImageResource(R.drawable.pass_visible);
                mpinEditText.transformationMethod = HideReturnsTransformationMethod.getInstance();
            } else {
                showmpin.setImageResource(R.drawable.mvvm_visibility);
                mpinEditText.transformationMethod = PasswordTransformationMethod.getInstance();

            }
        }
        confirmShowMpin.setOnClickListener {

            if (confirmMpinEt.transformationMethod
                    .equals(PasswordTransformationMethod.getInstance())
            ) {
                confirmShowMpin.setImageResource(R.drawable.pass_visible);
                confirmMpinEt.transformationMethod = HideReturnsTransformationMethod.getInstance();
            } else {
                confirmShowMpin.setImageResource(R.drawable.mvvm_visibility);
                confirmMpinEt.transformationMethod = PasswordTransformationMethod.getInstance();

            }
        }

        val intent = intent
        if (intent != null)
        {
            try
            {
                mobile_number = intent.getStringExtra("Mobile_no").toString()
                EventSMS = intent.getStringExtra("Event").toString()
            }
            catch (error: Exception)
            {
                error.printStackTrace()
            }
        }

        viewModel = ViewModelProvider(
            this,
            OtpVerificationforLoginScreenModelFactory(SignInRepository(retrofitService))
        ).get(OtpVerificationforLoginScreenViewModel::class.java)


        binding.submit.setOnClickListener {
            val mpin: String = mpinEditText.text.toString()
            val confirmMpin: String = confirmMpinEt.text.toString()
            if (mpin.isNullOrEmpty()) {
                Toast.makeText(
                    applicationContext, langSession.getPrefsData(
                        LanguageConstants.enter_mpin,
                        "Please enter the MPIN"
                    ), Toast.LENGTH_LONG
                )
                    .show()

            } else if (mpin.length < 6) {
                Toast.makeText(
                    applicationContext, langSession.getPrefsData(
                        LanguageConstants.enter_valid_mpin,
                        "Please enter the valid MPIN"
                    ), Toast.LENGTH_LONG
                )
                    .show()
            } else if (confirmMpin.isNullOrEmpty()) {
                Toast.makeText(
                    applicationContext, langSession.getPrefsData(
                        LanguageConstants.confirm_enter_mpin,
                        "Please enter the confirm MPIN"
                    ), Toast.LENGTH_LONG
                )
                    .show()

            } else if (confirmMpin.length < 6)
            {
                Toast.makeText(
                    applicationContext, langSession.getPrefsData(
                        LanguageConstants.confirm_enter_valid_mpin,
                        "Please enter the valid confirm MPIN"
                    ), Toast.LENGTH_LONG
                )
                    .show()
            }
            else if (mpin != confirmMpin)
            {
                Toast.makeText(
                    applicationContext, langSession.getPrefsData(
                        LanguageConstants.mismatch_mpin,
                        "MPIN & confirm MPIN should be same"
                    ), Toast.LENGTH_LONG
                )
                    .show()
            }
            else if(ismPinSameAsOld(mpin,userSessionManager.getMpin()))
            {

                pop_up_msg(this,langSession.getPrefsData(
                    LanguageConstants.sameMpin,
                    "The mPin You Have Entered Matches With the Previous mPin"
                ))
            }
            else if(ismPindigitSame(mpin))
            {

                pop_up_msg(this,langSession.getPrefsData(
                    LanguageConstants.samedigit,
                    "Please choose a more diverse password./n Avoid using all the same digits."
                ))
            }
            else if(isSequenceMatch(mpin))
            {
                pop_up_msg(this,"Password must not be a simple sequence of numbers.")
            }
            else if(isRepeatedDigit(mpin))
            {
                pop_up_msg(this,"Password must not contain more than two repeated digits in sequence."
                )
            }
            else
            {
                try
                {
                    //Protect AI change
                    pDialog.show()
                    mSecurityViewModal.generateApi()
                    /*
                                        if(EventSMS.equals(CTZ_SIG))
                                        {
                                            pDialog.show()
                                            viewModelOtp.sendFM(mobile_number,this,CTZ_SIG)

                                        }
                                        else
                                        {
                                            pDialog.show()
                                            viewModelOtp.sendFM(mobile_number,this,CTZ_MPN)
                                        }
                    */
                }
                catch (e:Exception)
                {
                    e.printStackTrace()
                }

            }
        }


        viewModelOtp.getSendOtpResponseforforgotMpin.observe(this) {
            try
            {
                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true))
                {
                    var intent = Intent(this, ForgotMpinScreen::class.java)
                    intent.putExtra("otpId", it.recordId.toString())
                    intent.putExtra("MobileNumber", mobile_number)
                    intent.putExtra("Mpin", mpinEditText.text.toString())
                    intent.putExtra("RecreateFlag", 0)
                    intent.putExtra("title", langSession.getPrefsData(LanguageConstants.generate,"Generate"))
                    startActivity(intent)
                    finish()
                }
                else if (!DashUtils.is_Null(it.statusDesc))
                {
                    pop_up_msg(this, it.statusDesc)
                }
                else
                {
                    val toast = Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESET,
                            "Unable to reset the MPIN, Please try after sometime."),
                        Toast.LENGTH_LONG
                    )
                    toast.show()

                }


            } catch (error: Exception) {
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESET,
                        "Unable to reset the MPIN, Please try after sometime."),
                    Toast.LENGTH_LONG
                )
                toast.show()
            }


        }

        viewModelOtp.errorMessageforMpin.observe(this)
        {
            pDialog.dismiss()
        }

        //Protect AI Change
        mGenerateSecurity = GenerateSecurity.getInstance(this@CreateForgotMpin)
        mSecurityViewModal = ViewModelProvider(
            this,
            SecurityFactory(SecurityRepo(mGenerateSecurity))
        )[SecurityViewModal::class.java]

        //Protect AI Change
        mSecurityViewModal.mGenerateResponse.observe(this) { response ->
            try {
                if (response.data.isNullOrEmpty()) {
                    pDialog.dismiss()
                    pop_up_msg(
                        this@CreateForgotMpin,
                        "Service is temporarily unavailable. Try after some time"
                    )
                } else {
                    Contstant.hashKey = AppProtecttInteractor.getProtecttTrust(
                        response.data.toString(),
                        applicationContext,
                        "prod"
                    )
                    pDialog.show()
                    if (EventSMS.equals(CTZ_SIG)) {
                        viewModelOtp.sendFM(mobile_number, this, CTZ_SIG)
                    } else {
                        viewModelOtp.sendFM(mobile_number, this, CTZ_MPN)
                    }
                }

            } catch (e: Exception) {
                pop_up_msg(
                    this@CreateForgotMpin,
                    "Service is temporarily unavailable. Try after some time"
                )
            }
        }

        mSecurityViewModal.errorM.observe(this){
            pDialog.dismiss()
            pop_up_msg(
                this@CreateForgotMpin,
                "Service is temporarily unavailable. Try after some time"
            )
        }

    }

    fun ValidationDiloge(context: Context, title: String) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.succes_mpin)
        dialog.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val body = dialog.findViewById(R.id.txt_dialog) as TextView
        body.text = title
        val yesBtn = dialog.findViewById(R.id.ok) as TextView

        yesBtn.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )


        yesBtn.setOnClickListener {
            dialog.dismiss()
            // LoginServiceToken.loginService(this)
            // SaveFireBaseTokenService.deviceService(this)
            val intent = Intent(this, CreateForgotMpin::class.java)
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
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )
        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }



}