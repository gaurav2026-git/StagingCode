package com.nic.mparivahan.Account.View

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Repository.SignInRepository
import com.nic.mparivahan.Account.SignService
import com.nic.mparivahan.Account.ViewModel.SignInModleFactory
import com.nic.mparivahan.Account.ViewModel.SignInViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.deletAccountInfo
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityDeleteAccountBinding

class DeleteAccount : AppCompatActivity() {

    private lateinit var binding: ActivityDeleteAccountBinding
    lateinit var languageKeySession: LanguageKeySession
    lateinit var viewModel: SignInViewModel
    private lateinit var retrofitService: SignService
    lateinit var sessionManager :UserSessionManager
    lateinit var pDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDeleteAccountBinding.inflate(layoutInflater)
        Contstant.forScreenCapture(this)
        setContentView(binding.root)
        deletAccountInfo(this,binding)
        languageKeySession = LanguageKeySession(this)
        sessionManager = UserSessionManager(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageKeySession.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        retrofitService = SignService.getInstance(this)
        viewModel = ViewModelProvider(this, SignInModleFactory(SignInRepository(retrofitService))).get(SignInViewModel::class.java)

        initUI()
        binding.deleteAccountButton.setOnClickListener {
            exitAppPopUp(this,languageKeySession.getPrefsData(LanguageConstants.AccountDeler,this.getString(R.string.deletaccount)))
        }

        viewModel.adR.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode.equals("AL001", ignoreCase = true))
                {
                    var intent = Intent(this, DeleteAccountVerify::class.java)
                    intent.putExtra("otpId", it.recordId.toString())
                    intent.putExtra("MobileNumber", sessionManager.getMobileNo())
                    intent.putExtra("title", languageKeySession.getPrefsData(LanguageConstants.DELET_ACCOUNT,"Delete Account"))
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

    }

    private fun initUI() {
        binding.header.backIcon.setOnClickListener {
            onBackPressed()
        }

        binding.header.notificationIv.visibility = View.GONE
        binding.header.serviceLabel.text = getString(R.string.delete_account)
    }

    fun exitAppPopUp(context: Context, message: String?)
    {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        var langSession = LanguageKeySession(context)
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))
        cancle.text = langSession.getPrefsData(LanguageConstants.VAHAN_BTN_CANCEL, context.getString(R.string.cancel))


        txt_dialog.text = message
        ok_button.setOnClickListener {
            d.dismiss()
            pDialog.show()
            viewModel.ad(sessionManager.getMobileNo(),sessionManager.getID().toString())
          //  finish()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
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


}