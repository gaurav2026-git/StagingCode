package com.nic.mparivahan.Account.View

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
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Account.Model.MparCitizenUser
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.ViewModel.OtpVerificationforLoginScreenModelFactory
import com.nic.mparivahan.Account.ViewModel.OtpVerificationforLoginScreenViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.ismPinSameAsOld
import com.nic.mparivahan.Conts.Contstant.Companion.ismPindigitSame
import com.nic.mparivahan.Conts.LanguageChange.Companion.create_new_mpin_language
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.ProfileDetails.ProfileInterface.UserBloodDetails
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

class CreateNewMPIN : AppCompatActivity() {
    lateinit var mpinEditText: EditText
    lateinit var confirmMpinEt: EditText
    lateinit var mobile_number: String
    lateinit var mParivhanUser: String
    lateinit var backButton: ImageView
    lateinit var showmpin: ImageView
    lateinit var confirmShowMpin: ImageView
    lateinit var viewModel: OtpVerificationforLoginScreenViewModel
    lateinit var retrofitService: SignService
    lateinit var userSessionManager: UserSessionManager
    lateinit var pDialog: ProgressDialog
    lateinit var databaseHelper: DatabaseHelper
    lateinit var langSession: LanguageKeySession
    private lateinit var binding: MvvmNewPinBinding
    private var otpId: String = ""
    lateinit var mUserBloodViewModel: UserBloodViewModel
    lateinit var mUserService: UserBloodDetails

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = MvvmNewPinBinding.inflate(layoutInflater)
        Contstant.forScreenCapture(this)

        setContentView(binding.root)
        ValAppUser.asc(this)
        create_new_mpin_language(this, binding)
        langSession = LanguageKeySession(this@CreateNewMPIN)
        retrofitService = SignService.getInstance(this@CreateNewMPIN)
        mpinEditText = findViewById(R.id.mpinEditText)
        confirmMpinEt = findViewById(R.id.confirmMpinEt)
        showmpin = findViewById(R.id.showmpin)
        confirmShowMpin = findViewById(R.id.confirmShowmpin)
        databaseHelper = DatabaseHelper.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        otpId = intent.getStringExtra("otpId").toString()
        userSessionManager = UserSessionManager(this)
        backButton = findViewById(R.id.backButton);
        mUserService = UserBloodDetails.getInstance(this)
        mUserBloodViewModel =
            ViewModelProvider(this, UserBloodFactory(UserBloodRepository(mUserService))).get(
                UserBloodViewModel::class.java
            )

        backButton.setOnClickListener {
            val intent = Intent(this, SignInScreen::class.java)
            startActivity(intent)
            finish()
        }

        mpinEditText.customSelectionActionModeCallback = object : ActionMode.Callback {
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
        if (intent != null) {
            try {
                mobile_number = intent.getStringExtra("Mobile_no").toString()
                mParivhanUser = intent.getStringExtra("OTP").toString()
            } catch (error: Exception) {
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

            } else if (confirmMpin.length < 6) {
                Toast.makeText(
                    applicationContext, langSession.getPrefsData(
                        LanguageConstants.confirm_enter_valid_mpin,
                        "Please enter the valid confirm MPIN"
                    ), Toast.LENGTH_LONG
                )
                    .show()
            } else if (mpin != confirmMpin) {
                Toast.makeText(
                    applicationContext, langSession.getPrefsData(
                        LanguageConstants.mismatch_mpin,
                        "MPIN & confirm MPIN should be same"
                    ), Toast.LENGTH_LONG
                )
                    .show()
            } else if (ismPinSameAsOld(mpin, userSessionManager.getMpin())) {
                Toast.makeText(
                    applicationContext, langSession.getPrefsData(
                        LanguageConstants.sameMpin,
                        "The mPin You Have Entered Matches With the Previous mPin"
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (ismPindigitSame(mpin)) {
                Toast.makeText(
                    applicationContext, langSession.getPrefsData(
                        LanguageConstants.samedigit,
                        "Please choose a more diverse password./n Avoid using all the same digits."
                    ), Toast.LENGTH_LONG
                )
                    .show()
            } else {
                try {
                    val gson = Gson()
                    val mCitizen: MparCitizenUser =
                        gson.fromJson(mParivhanUser, MparCitizenUser::class.java)
                    val mId =
                        Settings.Secure.getString(this.contentResolver, Settings.Secure.ANDROID_ID)
                    var citizenDetailsReq: String = ProfileUtilsFields.mPimParam(
                        mCitizen.ctzRecordId,
                        mobile_number,
                        mCitizen.ctzDispName.toString(),
                        mCitizen.ctzEmail.toString(),
                        mCitizen.ctzStateCd.toString(),
                        true,
                        mId,
                        mCitizen.ctzMobile.toString(),
                        otpId,
                        binding.mpinEditText.text.toString()
                    ).toString()
                    pDialog.show()
                    mUserBloodViewModel.saveCtzmPin(citizenDetailsReq, this)
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }
        }

        mUserBloodViewModel.mPinSaveStatus.observe(this, Observer {
            pDialog.dismiss()
            if (it == 1) {
                val gson = Gson()
                val mCitizen: MparCitizenUser =
                    gson.fromJson(mParivhanUser, MparCitizenUser::class.java)
                if (userSessionManager.isloggin()) {
                    userSessionManager.logoutUser()
                    val helper: DatabaseHelper = DatabaseHelper.getInstance(this)
                    helper.deleteCreateDocTable()
                    helper.close()
                    val validateTimer = ApiCallingTimer(this)
                    validateTimer.logoutUser()
                    // getNapixToken(this)
                    NapixToken(this)
                }

                userSessionManager.createUserSession(
                    mCitizen.ctzRecordId.toString(),
                    mobile_number,
                    mCitizen.ctzDispName,
                    mCitizen.ctzEmail,
                    mpinEditText.text.toString(),
                    mCitizen.ctzStateCd,
                    true, mCitizen.ctzMpinStatus
                )


                ValidationDiloge(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_MPIN_REST_SUCC,
                        "MPIN reset successfully!"
                    )!!
                )

            } else {
                pDialog.cancel()
                val toast = Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_CTRT_MPIN,
                        "Unable to create the MPIN, Please try after some time"
                    ),

                    Toast.LENGTH_LONG
                )
                toast.show()

            }
        })

        mUserBloodViewModel.errorMessage.observe(this, Observer {
            pDialog.cancel()
            val toast = Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_UNBL_CTRT_MPIN,
                    "Unable to create the MPIN, Please try after some time"
                ),

                Toast.LENGTH_LONG
            )
            toast.show()
        })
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
            val intent = Intent(this, SignInScreen::class.java)
            startActivity(intent)
            finish()

        }
        dialog.show()
    }


}