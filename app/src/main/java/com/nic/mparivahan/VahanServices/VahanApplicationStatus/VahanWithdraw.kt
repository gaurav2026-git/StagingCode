package com.nic.mparivahan.VahanServices.VahanApplicationStatus

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.InputType
import android.text.method.DigitsKeyListener
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanDisposeApplication
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplViewFactory
import com.nic.mparivahan.databinding.LayoutApplicationVehicleServicesBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class VahanWithdraw : AppCompatActivity() {

    private lateinit var binding: LayoutApplicationVehicleServicesBinding
    private lateinit var viewModel: ApplViewModel
    private lateinit var retrofitService: ApplicationService
    lateinit var pDialog: ProgressDialog

    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"
    private var engineNo: String? = ""
    private var mobileNoValue: String? = ""
    private var ownerName: String? = ""
    private var stateCd: String? = ""

    lateinit var languageSession:LanguageKeySession
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_application_vehicle_services)
        binding = LayoutApplicationVehicleServicesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahanDisposeApplication(this,binding)
         languageSession = LanguageKeySession(this)

        retrofitService = ApplicationService.getInstance(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageSession.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        initUI()


        viewModel.appDisposeSuccessModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            if (!DashUtils.is_Null(it.regn_no) && !DashUtils.is_Null(it.mobile_no))
            {
                engineNo = it.eng_no
                mobileNoValue = it.mobile_no
                ownerName = it.owner_name
                stateCd = it.state_name

                sendMobileOtp(mobileNoValue.toString())
            }
            else
            {
                if (pDialog.isShowing)
                {
                    pDialog.dismiss()
                }
                if (Utility.isNotNullEmpty(it.developerMessage)){
                    showErrorMsg(it.developerMessage)
                }else {
                    showErrorMsg(languageSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
                }

            }

        }

        viewModel.appDisposeErrorModel.observe(this) {
            if (pDialog.isShowing)
            {
                pDialog.dismiss()
            }
            Log.e("it",it.toString())
            if (!it.equals("Error",true))
            {
                showErrorMsg(it)
            }
            else
            {
                showErrorMsg(languageSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
            }
        }

        viewModel.appDisposeOtpSuccessModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            when {
                it.statusCode.equals("AL001", ignoreCase = true) -> {
                    val intent = Intent(this@VahanWithdraw, VahanWithdrawOtpVerify::class.java)
                    intent.putExtra("applicationNo", binding.txtApplicationNo.text.toString())
                    intent.putExtra("chassisNo", binding.txtChassisNo.text.toString())
                    intent.putExtra("engineNo", engineNo)
                    intent.putExtra("regNo", binding.txtRegNo.text.toString())
                    intent.putExtra("mobileNo", mobileNoValue)
                    intent.putExtra("otp", it.recordId)
                    intent.putExtra("ownerName", ownerName)
                    intent.putExtra("stateCd", stateCd)
                    startActivity(intent)
                }
                it.statusCode.equals("AL099", ignoreCase = true) -> {
                    showErrorMsg("Unable to send the OTP, Please try after some times!")

                }
                else -> {
                    showErrorMsg(languageSession.getPrefsData(LanguageConstants.record_error_msg,getString(R.string.service_unavable_please_try)))
                }
            }

        }

        viewModel.appDisposeOtpErrorModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            if (!it.equals("Error")) {
                showErrorMsg(it)
            }else {
               showErrorMsg("Unable to send the OTP, Please try after some times!")
            }
        }

    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {


        binding.applicationStatusHeader.vahanServiceLable.text = languageSession.getPrefsData(
                LanguageConstants.LABEL_DISPOSE_APPLICATIONL,
            "Dispose Application"
        )
        viewModel = ViewModelProvider(
            this,
            VahanApplViewFactory(ApplicationRepository(retrofitService))
        ).get(ApplViewModel::class.java)

        binding.applicationStatusHeader.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.applicationStatusHeader.mvvmBack.setOnClickListener { finish() }
        binding.idSubmit.setOnClickListener {
            if (validateData())
                callApplicationStatusAPI()
        }
        binding.idCancel.setOnClickListener { finish() }

        binding.txtRegNo.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtRegNo.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        binding.txtApplicationNo.keyListener = DigitsKeyListener.getInstance(digit)
        binding.txtApplicationNo.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)
    }

    private fun validateData(): Boolean {
        return when {
            binding.txtApplicationNo.text!!.isEmpty() -> {
                binding.txtApplicationNo.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_APPLICATION,this.getString(R.string.please_enter_valid_app_no))
                binding.txtApplicationNo.requestFocus()
                false
            }
            binding.txtRegNo.text!!.isEmpty() -> {
                binding.txtRegNo.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_REG,this.getString(R.string.please_enter_reg_no))
                binding.txtRegNo.requestFocus()
                false
            }

            binding.txtRegNo.text!!.length<4 -> {
                binding.txtRegNo.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_REG,this.getString(R.string.please_enter_reg_no))
                binding.txtRegNo.requestFocus()
                false
            }

            binding.txtChassisNo.text!!.isEmpty() -> {
                binding.txtChassisNo.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_CHASSI,this.getString(R.string.please_enter_chassis_no))
                binding.txtChassisNo.requestFocus()
                false
            }
            binding.txtChassisNo.text.toString().length < 5 -> {
                binding.txtChassisNo.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_CHASSI,this.getString(R.string.please_enter_chassis_no))
                binding.txtChassisNo.requestFocus()
                false
            }

            else -> true
        }
    }

    private fun sendMobileOtp(mobileNo: String) {
        try {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            pDialog.show()
            val session = UserSessionManager(this)
            viewModel.getMobileOtp(this,mobileNo, session.getID())

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun callApplicationStatusAPI() {
        try {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            pDialog.show()



            viewModel.getAppDetails(this,
                binding.txtRegNo.text.toString(),
                binding.txtApplicationNo.text.toString(),
                binding.txtChassisNo.text.toString()
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("SetTextI18n")
    private fun showErrorMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
        cancle.visibility = View.GONE
        ok_button.text = languageSession.getPrefsData(LanguageConstants.BTN_OK,getString(R.string.ok_text))

        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

}