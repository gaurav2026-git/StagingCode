package com.nic.mparivahan.Language

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.InputType
import android.text.method.DigitsKeyListener
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.Window
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.View.ChangeMpinOtpVerif
import com.nic.mparivahan.Account.View.ForgotMpinScreen
import com.nic.mparivahan.Account.View.SignInScreen
import com.nic.mparivahan.Account.ViewModel.SignInModleFactory
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.changeMPIN
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.Welcome.SplashScreen
import com.nic.mparivahan.databinding.ChangeMpinBinding

class ChangeMpinActivity : AppCompatActivity () {

    private lateinit var binding : ChangeMpinBinding
    lateinit var session : LanguageKeySession
    private val digit = "0123456789"
    lateinit var viewModel: SignInViewModel
    private lateinit var retrofitService: SignService
    lateinit var pDialog: ProgressDialog


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.change_mpin)
        binding = ChangeMpinBinding.inflate(layoutInflater)
        setContentView(binding.root)
        changeMPIN(this@ChangeMpinActivity, binding)
        session = LanguageKeySession(this@ChangeMpinActivity)
        binding.toolbar.vahanServiceLable.text=session.getPrefsData(
            LanguageConstants.change_mpain,
            "Change MPIN"
        )
        pDialog = ProgressDialog(this)
        pDialog.setMessage(session.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        retrofitService = SignService.getInstance(this@ChangeMpinActivity)

        viewModel =
            ViewModelProvider(this, SignInModleFactory(SignInRepository(retrofitService))).get(
                SignInViewModel::class.java
            )

        initUI()
    }

    private fun initUI() {
        val session_manger = UserSessionManager(this)
        binding.oldMpinEt.keyListener = DigitsKeyListener.getInstance(digit)
        binding.oldMpinEt.setRawInputType(InputType.TYPE_CLASS_NUMBER)
        binding.newMpinEt.keyListener = DigitsKeyListener.getInstance(digit)
        binding.newMpinEt.setRawInputType(InputType.TYPE_CLASS_NUMBER)
        binding.confirmMpinEt.keyListener = DigitsKeyListener.getInstance(digit)
        binding.confirmMpinEt.setRawInputType(InputType.TYPE_CLASS_NUMBER)

        binding.showOldMpin.setOnClickListener {
            if (binding.oldMpinEt.transformationMethod.equals(PasswordTransformationMethod.getInstance())){
                binding.oldMpinEt.transformationMethod = HideReturnsTransformationMethod.getInstance()
                binding.showOldMpin.setImageResource(R.drawable.pass_visible)
            }else {
                binding.oldMpinEt.transformationMethod = PasswordTransformationMethod.getInstance()
                binding.showOldMpin.setImageResource(R.drawable.mvvm_visibility)

            }
        }

        binding.showNewMpin.setOnClickListener {
            if (binding.newMpinEt.transformationMethod.equals(PasswordTransformationMethod.getInstance())){
                binding.newMpinEt.transformationMethod = HideReturnsTransformationMethod.getInstance()
                binding.showNewMpin.setImageResource(R.drawable.pass_visible)

            }else {
                binding.newMpinEt.transformationMethod = PasswordTransformationMethod.getInstance()
                binding.showNewMpin.setImageResource(R.drawable.mvvm_visibility)
            }
        }

        binding.showConfirmMpin.setOnClickListener {
            if (binding.confirmMpinEt.transformationMethod.equals(PasswordTransformationMethod.getInstance())){
                binding.confirmMpinEt.transformationMethod = HideReturnsTransformationMethod.getInstance()
                binding.showConfirmMpin.setImageResource(R.drawable.pass_visible)

            }else {
                binding.confirmMpinEt.transformationMethod = PasswordTransformationMethod.getInstance()
                binding.showConfirmMpin.setImageResource(R.drawable.mvvm_visibility)
            }
        }

        binding.changeMpinTv.setOnClickListener {
            var userSessionManager = UserSessionManager(this)
            if (validateData())
            {
                if (session_manger.getMpin().toInt() == binding.oldMpinEt.text.toString().toInt())
                {
                    if(Contstant.ismPinSameAsOld(binding.newMpinEt.text.toString(), userSessionManager.getMpin()))
                {
                    Toast.makeText(
                        applicationContext, session.getPrefsData(
                            LanguageConstants.sameMpin,
                            "The mPin You Have Entered Matches With the Previous mPin"
                        ), Toast.LENGTH_LONG).show()
                }
                else if(Contstant.ismPindigitSame(binding.newMpinEt.text.toString()))
                {
                    Toast.makeText(
                        applicationContext, session.getPrefsData(
                            LanguageConstants.samedigit,
                            "Please choose a more diverse password. Avoid using all the same digits."
                        ), Toast.LENGTH_LONG
                    )
                        .show()
                }
                    else if(Contstant.isSequenceMatch(binding.newMpinEt.text.toString()))
                    {
                        pop_up_msg(this,"Password must not be a simple sequence of numbers.")
                    }
                    else if(Contstant.isRepeatedDigit(binding.newMpinEt.text.toString()))
                    {
                        pop_up_msg(this,"Password must not contain more than two repeated digits in sequence.")
                    }

                    else
                    {
                        pDialog.show()
                        viewModel.getSendOtpForChangeMpin(session_manger.getMobileNo(),session_manger.getID())
                    }
                }
                else
                {
                    ValidationDilogempin(this,
                        session.getPrefsData(LanguageConstants.pin_not_match,
                            "Old MPIN does not match. Please try again.")!!
                        , 0)
                }
            }
        }

        binding.toolbar.mvvmBack.setOnClickListener { onBackPressed() }

        binding.toolbar.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }


        //get forgot message -->
        viewModel.getSendOtpResponseforforgotMpin.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true))
                {
                    var intent = Intent(this, ChangeMpinOtpVerif::class.java)
                    intent.putExtra("otpId", it.recordId.toString())
                    intent.putExtra("MobileNumber", session_manger.getMobileNo())
                    intent.putExtra("RecreateFlag", 0)
                    intent.putExtra("NewMpin", binding.newMpinEt.text.toString())
                   // intent.putExtra("title", session.getPrefsData(LanguageConstants.generate,"Generate"))
                    intent.putExtra("title", "Change ")

                    startActivity(intent)

                } else if (!DashUtils.is_Null(it.statusDesc))
                {
                    pop_up_msg(this, it.statusDesc)
                }
                else
                {
                    val toast = Toast.makeText(
                        applicationContext,
                        session.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESET,
                            "Unable to reset the MPIN, Please try after sometime."),
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }
            }
            catch (error: Exception)
            {
                val toast = Toast.makeText(
                    applicationContext,
                    session.getPrefsData(LanguageConstants.LABEL_LOG_UNBL_RESET,
                        "Unable to reset the MPIN, Please try after sometime."),
                    Toast.LENGTH_LONG
                )
                toast.show()
            }


        }

    }

    private fun validateData(): Boolean {
        when {
            binding.oldMpinEt.text.toString().isEmpty() -> {
                binding.oldMpinEt.error = session.getPrefsData(LanguageConstants.enter_old_pin,
                    "Please enter the old MPIN")
                binding.oldMpinEt.requestFocus()
                return false
            }
            binding.oldMpinEt.text.length < 6 -> {
                binding.oldMpinEt.error = session.getPrefsData(LanguageConstants.six_digit_pin,
                    "Please enter 6 digit MPIN")
                binding.oldMpinEt.requestFocus()
                return false
            }
            binding.newMpinEt.text.toString().isEmpty() -> {
                binding.newMpinEt.error = session.getPrefsData(LanguageConstants.six_digit_new_pin,
                    "Please enter the new MPIN")
                binding.newMpinEt.requestFocus()
                return false
            }
            binding.newMpinEt.text.length < 6 -> {
                binding.newMpinEt.error = session.getPrefsData(LanguageConstants.six_digit_pin,
                    "Please enter 6 digit MPIN")
                binding.newMpinEt.requestFocus()
                return false
            }
            binding.confirmMpinEt.text.toString().isEmpty() -> {
                binding.confirmMpinEt.error = session.getPrefsData(LanguageConstants.six_digit_con_pin,
                    "Please enter the confirm MPIN")
                binding.confirmMpinEt.requestFocus()
                return false
            }
            binding.confirmMpinEt.text.length < 6 -> {
                binding.confirmMpinEt.error = session.getPrefsData(LanguageConstants.six_digit_pin,
                    "Please enter 6 digit MPIN")
                binding.confirmMpinEt.requestFocus()
                return false
            }
            binding.newMpinEt.text.toString() != binding.confirmMpinEt.text.toString() -> {
                binding.confirmMpinEt.error = session.getPrefsData(LanguageConstants.six_digit_corr_pin,
                    "Please enter correct MPIN")
                binding.confirmMpinEt.requestFocus()
                return false
            }

            binding.oldMpinEt.text.toString().trim() == binding.newMpinEt.text.toString() -> {
                binding.newMpinEt.error = session.getPrefsData(LanguageConstants.old_new_mpin,
                    "Old MPIN & New MPIN can not be same")
                binding.confirmMpinEt.requestFocus()
                return false
            }

            else -> return true
        }
    }

    fun ValidationDilogempin(context: Context, title: String, value: Int)
    {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.mvvm_number_dialog)
        val body = dialog.findViewById(R.id.txt_dialog) as TextView
        body.text = title
        val yesBtn = dialog.findViewById(R.id.ok) as TextView
        yesBtn.text = session.getPrefsData(LanguageConstants.BTN_OK,"OK")
        yesBtn.setOnClickListener {
            dialog.dismiss()
            if (value == 1)
            {
                //onBackPressed()
                var intent = Intent(this, SignInScreen::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent)
                finish()
            }
        }
        dialog.show()
    }

    private fun openHomeActivity()
    {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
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