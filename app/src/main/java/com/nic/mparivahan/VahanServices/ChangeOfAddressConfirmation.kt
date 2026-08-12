package com.nic.mparivahan.VahanServices

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.KeyEvent
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageChange.Companion.change_of_address_confirmation
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanLog.SaveVahanlog
import com.nic.mparivahan.VahanServices.VahanModel.ChaangeOfAddressStatus
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.databinding.ActivityChangeOfAddressConfirmationBinding

class ChangeOfAddressConfirmation : AppCompatActivity() {
    lateinit var binding: ActivityChangeOfAddressConfirmationBinding
    lateinit var application: String
    lateinit var Rc: String
    lateinit var confirm_details: ChaangeOfAddressStatus
    lateinit var state_code: String
    lateinit var rc_number: String
    lateinit var purpose_code: String
    lateinit var off_code: String
    var isFaceless: Boolean = false
    lateinit var languageKeySession: LanguageKeySession

    override fun onResume() {
        super.onResume()
        try {
            SaveVahanlog.SaveVahanLogService(
                this,
                rcdetails,
                isFaceless,
                application,
                purpose_code,
                rc_number.substring(0, 4)
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }

    }

    override fun onBackPressed() {
        //super.onBackPressed()

        exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                exitAppPopUp(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                        this.getString(R.string.are_you_sure_you_want_to_leave)
                    )
                )

                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }

    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    lateinit var rcdetails: NrvDetails


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_of_address_confirmation)
        binding = ActivityChangeOfAddressConfirmationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        change_of_address_confirmation(this, binding)
        application = intent.getStringExtra("App_no").toString()
        confirm_details = intent.getSerializableExtra("COV") as ChaangeOfAddressStatus
        state_code = intent.getStringExtra("state_code").toString()
        rc_number = intent.getStringExtra("rc_number").toString()
        purpose_code = intent.getStringExtra("purpose_code").toString()
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        languageKeySession = LanguageKeySession(this)


        binding.topHolder.vahanServiceLable.text = VContant.service_name(this, purpose_code)

        binding.topHolder.mvvmBack.setOnClickListener {

            exitAppPopUp(
                this,
                languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.confirmTxt.text = languageKeySession.getPrefsData(
            LanguageConstants.change_of_Address_Confirm,
            "Application for Change of Address In RC saved successfully in draft with application no."
        ) + " " + application

        binding.okButton.setOnClickListener {

            val intent = Intent(this, FeesDetailsScreen::class.java)
            intent.putExtra(VContant.NEXGEN_INTENT_CODE, VContant.CHANGE_OF_ADDRESS_CODE)
            intent.putExtra("App_no", application)
            intent.putExtra("state_code", state_code)
            intent.putExtra("rc_number", rc_number)
            intent.putExtra("purpose_code", purpose_code)
            intent.putExtra("COV", confirm_details)
            intent.putExtra("off_code", off_code)
            intent.putExtra(VContant.SERVICE_NAME, "Change of Address in RC")
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
            startActivity(intent)
            finish()


        }

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun exitAppPopUp(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)

        val tv_title: TextView = d.findViewById(R.id.tv_title)

        val langSession = LanguageKeySession(context)
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, context.getString(R.string.ok_txt))
        cancle.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_BTN_CANCEL,
            context.getString(R.string.cancel)
        )


        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

}