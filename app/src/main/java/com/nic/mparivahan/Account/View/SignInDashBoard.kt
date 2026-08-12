package com.nic.mparivahan.Account.View

import androidx.appcompat.app.AppCompatActivity
import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.text.Html
import android.util.Log
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.ViewModel.SignInModleFactory
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.sign_in_dash_board
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Conts.RootUtils
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Welcome.ValAppUser
import com.nic.mparivahan.databinding.MvvmSignOptionBinding

class SignInDashBoard : AppCompatActivity()
{
    lateinit var redirectToSignInScreen:LinearLayout
    lateinit var create_textview:TextView
    private lateinit var binding: MvvmSignOptionBinding
    lateinit var session: LanguageKeySession
    lateinit var viewModel: SignInViewModel
    private lateinit var retrofitService: SignService


    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = MvvmSignOptionBinding.inflate(layoutInflater)
        Contstant.forScreenCapture(this)

        setContentView(binding.root)
        sign_in_dash_board(this,binding)
        ValAppUser.asc(this)
        session = LanguageKeySession(this@SignInDashBoard)

        Contstant.checkAndroidEmulatorDevice(this)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        redirectToSignInScreen = findViewById(R.id.sign_in)
        create_textview = findViewById(R.id.create_account)

        create_textview.setOnClickListener {

            if (CheckConnection.checkForInternet(this))
            {
                var intent = Intent(this, CreateAccountScreen::class.java)
                startActivity(intent)
            }
            else
            {
                Toast.makeText(
                    this, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        "Please check you internet connection"
                    ), Toast.LENGTH_SHORT
                ).show()
            }

        }

        redirectToSignInScreen.setOnClickListener {

            var intent = Intent(this, SignInScreen::class.java)
            intent.putExtra(Contstant.IntentFlag, Contstant.IntentOtherVal)
            startActivity(intent)

        }

        // Alert pop up code
        retrofitService = SignService.getInstance(this@SignInDashBoard)
        viewModel = ViewModelProvider(
            this,
            SignInModleFactory(SignInRepository(retrofitService))
        )[SignInViewModel::class.java]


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
                    popUpAlert(this@SignInDashBoard, it.mparMessageList[0].msgDesc)
                }
            } catch (e: Exception) {
            }
        }

        viewModel.mError.observe(this) {
        }


    }

    private fun languageData() {

        session = LanguageKeySession(this)
        /*
                val jsonFileString = getJsonDataFromAsset(applicationContext, "hi.json")
                Log.i("data", jsonFileString.toString())
                val array = JSONArray(jsonFileString)
                for (i in 0 until array.length()) {
                    val `object`: JSONObject = array.getJSONObject(i)
                    session.setPrefsData(`object`.getString("text_code"), `object`.getString("text_value"))
                }
        */

        binding.tvSignIn.text = session.getPrefsData( LanguageKey.title_sign_in_to,"Sign in to")
        binding.tvYourAccount.text = session.getPrefsData( LanguageKey.title_your_account,"Your Account !")
        binding.tvDisc.text = session.getPrefsData( LanguageKey.title_sign_desc,"Virtual Copies of Driving Licence (DL), Registration Certificate (RC) and after documents presented through mParivahan platform are legal as per with the original documents as per IT Act 2000 and Motor Vehicle Act 1989")
        binding.btnSignIn.text = session.getPrefsData( LanguageKey.label_signin,"Sign In")
        binding.tvNewMpariv.text = session.getPrefsData( LanguageKey.btn_new_mparivahan,"New to mParivahan?")
        binding.createAccount.text = session.getPrefsData( LanguageKey.title_create_account,"Create Account")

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

        closeButton.text = session.getPrefsData(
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


}