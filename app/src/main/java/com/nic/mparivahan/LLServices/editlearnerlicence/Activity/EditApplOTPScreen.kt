package com.nic.mparivahan.LLServices.editlearnerlicence.Activity

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.LLServices.editlearnerlicence.Repository.EditLLRepository
import com.nic.mparivahan.LLServices.editlearnerlicence.Repository.EditLearnerViewModal
import com.nic.mparivahan.LLServices.editlearnerlicence.Service.EditLearnerServices
import com.nic.mparivahan.LLServices.editlearnerlicence.Service.EditLlServiceFactory
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityEditAppOtpBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class EditApplOTPScreen : AppCompatActivity() {

    private lateinit var binding: ActivityEditAppOtpBinding
    private lateinit var pDialog: ProgressDialog
    private lateinit var session: LanguageKeySession
    private lateinit var editLearnerVM: EditLearnerViewModal
    private lateinit var service: EditLearnerServices
    private var fatherName: String = ""
    private var mobileNo: String = ""
    private var fullName: String = ""
    private var transactionCode: String = ""
    private var rtoCd: String = ""
    private var applNo: String = ""
    lateinit var txt_reset: TextView
    lateinit var submitOtp: TextView
    private var generatedOtp: String = ""
    private var reference: String = ""
    private lateinit var sarthiSession : SarthiSession
    private var fromResendOtpSubmit: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditAppOtpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        getIntentData()
        initUI()
        LanguageChange.elOtp(this, binding)

        editLearnerVM.otpSuccessModal.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()

            if (it.statusCode == "00") {
                generatedOtp = it.result!![0].generatedOTP
                if (!fromResendOtpSubmit)
                    validateOtp(this, it.result[0].mobileNumber)
            }else{
                Toast.makeText(this@EditApplOTPScreen, it.result!![0].error_msg, Toast.LENGTH_SHORT).show()
            }
        }

        editLearnerVM.errorM.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
        }

        editLearnerVM.validateOtpDetailsModal.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
            try {
                Log.e("Result", it.statusCode)
                if (it.statusCode == "00") {
                    val intent = Intent(this@EditApplOTPScreen, PersonalDetailsEditScreen::class.java)
                    intent.putParcelableArrayListExtra("personalDetails", it.personalDetails)
                    intent.putParcelableArrayListExtra("addressDetails", it.AddressDetails)
                    intent.putParcelableArrayListExtra("covDetails", it.covDetails)
                    intent.putParcelableArrayListExtra("selectedCovDetails", it.selectedCovList)
                    intent.putExtra("willingToDonate", it.willingToDonate)
                    intent.putExtra("licenseFromState", it.licenceFromStateCode)
                    intent.putExtra("licenceFromRTO", it.licenceFromRTO)
                    intent.putExtra("jurisdiction", it.jurisdiction)
                    intent.putExtra("licenceFromRTOCode", it.licenceFromRTOCode)
                    intent.putExtra("applicationNo", it.applicationNumber)
                    intent.putExtra("reference", it.reference)
                    intent.putExtra("applDate", it.applDate)
                    intent.putExtra("allowNewAddr", it.allowNewAddr)
                    intent.putExtra("applCatg", it.applCatg)
//                    if (it.LLDetails.LLRefDetails != null && it.LLDetails.LLRefDetails.size >0) {
//                        intent.putParcelableArrayListExtra(
//                            "llRefDetails",
//                            it.LLDetails.LLRefDetails
//                        )
//                    }
//                    if (Utility.isNotNullEmpty(it.LLDetails.bioId)) {
//                        intent.putExtra("bioId", it.LLDetails.bioId)
//                    }
//                    if (Utility.isNotNullEmpty(it.LLDetails.allClassOfVehicles)) {
//                        intent.putExtra("allClassOfVehicles", it.LLDetails.allClassOfVehicles)
//                    }
                    startActivity(intent)
                }
            }catch (err: java.lang.Exception){
                err.printStackTrace()
            }
        }
    }

    @SuppressLint("SetTextI18n")
    fun validateOtp(context: Context, mobile_no: String) {
        val d = Dialog(context)
        d.setContentView(R.layout.validateotp)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


        val ok_button = d.findViewById(R.id.pop_up_close) as ImageView
        val resendOtp = d.findViewById(R.id.resendOtp) as TextView
        val shownPin = d.findViewById(R.id.showmpin) as ImageView
        submitOtp = d.findViewById(R.id.submitOtp) as TextView
        val enterOtp = d.findViewById(R.id.enterOtp) as EditText
        val time_text = d.findViewById(R.id.time_text) as TextView
        txt_reset = d.findViewById(R.id.txt_reset) as TextView
        val disPlay_mobile = d.findViewById(R.id.disPlay_mobile) as TextView

        val disPlay = d.findViewById(R.id.disPlay) as TextView
        val enter_otp_txt = d.findViewById(R.id.enter_otp_txt) as TextView

        disPlay.text = session.getPrefsData(
            LanguageConstants.OTP_VERIFICATION,
            getString(R.string.otp_verification)
        )
        submitOtp.text =
            session.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT, getString(R.string.submit))
        txt_reset.text =
            session.getPrefsData(LanguageConstants.BTN_RESET, getString(R.string.reset))
        resendOtp.text = session.getPrefsData(
            LanguageConstants.LABEL_RESEND_OTP,
            getString(R.string.resend_otp)
        )
        enterOtp.hint = session.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            getString(R.string.enter_otp)
        )
        enter_otp_txt.text = session.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            getString(R.string.enter_otp)
        )

        try {

            if (mobile_no.length == 10) {
                //disPlay_mobile.setText("OTP has been sent to your Mobile\n+91 - XXXXXX" + mobile_no.substring(6, 10))
                disPlay_mobile.text = session.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    getString(R.string.otp_sent)
                ) + "\n+91 - XXXXXX" + mobile_no.substring(6, 10)
            } else {
                //disPlay_mobile.text = "OTP has been sent to your Mobile"
                disPlay_mobile.text = session.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    getString(R.string.otp_sent)
                )
            }

        } catch (e: Exception) {
            //disPlay_mobile.text = "OTP has been sent to your Mobile"
            disPlay_mobile.text = session.getPrefsData(
                LanguageConstants.label_otp_sent_to_mobile,
                getString(R.string.otp_sent)
            )

        }

        object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                Log.e("calling", "321")
                //time_text.text = "Time remaining : " + millisUntilFinished / 1000
                time_text.text = session.getPrefsData(
                    LanguageConstants.TIME_REMAIN,
                    getString(R.string.time_remaining)
                ) + " : " + millisUntilFinished / 1000
                resendOtp.visibility = View.GONE
                time_text.visibility = View.VISIBLE
            }

            override fun onFinish() {
                resendOtp.visibility = View.VISIBLE
                time_text.text = "0"
                time_text.visibility = View.GONE
            }
        }.start()


        shownPin.setOnClickListener {

            if (enterOtp.transformationMethod.equals(PasswordTransformationMethod.getInstance())
            ) {
                shownPin.setImageResource(R.drawable.pass_visible)
                enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                shownPin.setImageResource(R.drawable.mvvm_visibility)
                enterOtp.transformationMethod = PasswordTransformationMethod.getInstance()

            }
        }



        resendOtp.setOnClickListener {
            fromResendOtpSubmit = true
            editLearnerVM.getOtpUsingMobileNo(transactionCode, mobileNo, applNo, fullName, rtoCd)

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    //time_text.text = "Time Remaining : " + millisUntilFinished / 1000
                    time_text.text = session.getPrefsData(
                        LanguageConstants.TIME_REMAIN,
                        getString(R.string.time_remaining)
                    ) + " : " + millisUntilFinished / 1000
                    resendOtp.visibility = View.GONE
                    time_text.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    resendOtp.visibility = View.VISIBLE
                    time_text.text = "0"
                    time_text.visibility = View.GONE
                }
            }.start()


        }



        submitOtp.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                if (enterOtp.text!!.isEmpty()) {

                    //Toast.makeText(this, "Please enter the OTP", Toast.LENGTH_SHORT).show()
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP, getString(R.string.pls_enter_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (enterOtp.text!!.length < 6) {
                    //Toast.makeText(this, "Please enter the valid OTP", Toast.LENGTH_SHORT).show()
                    Toast.makeText(
                        this,
                        session.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_VAL_OTP,
                            getString(R.string.pls_enter_valid_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    d.dismiss()
                    if (pDialog.isShowing)
                        pDialog.dismiss()
                    pDialog.show()
                    editLearnerVM.confirmOtp(
                        transactionCode,
                        applNo,
                        enterOtp.text.toString(),
                        generatedOtp,
                        reference
                    )
                }

            } else {
                Toast.makeText(
                    applicationContext,
                    session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

        ok_button.setOnClickListener {
            d.dismiss()
            // finish()
        }
        d.show()
    }

    private fun getIntentData() {

        applNo = intent.getStringExtra("applNo")!!
        fullName = intent.getStringExtra("fullName")!!
        fatherName = intent.getStringExtra("fatherName")!!
        transactionCode = intent.getStringExtra("transCode")!!
        mobileNo = intent.getStringExtra("mobileNo")!!
        reference = intent.getStringExtra("reference")!!
        rtoCd = intent.getStringExtra("rtoCd")!!
        if (applNo.isNotEmpty())
            binding.applNumberTv.text = applNo

        if (mobileNo.isNotEmpty()){
            binding.mobNumber.setText(mobileNo)
            binding.mobNumber.isFocusable = false
        } else {
            binding.mobNumber.setText("")
            binding.mobNumber.isFocusable = true
        }

    }

    private fun initUI() {
        sarthiSession = SarthiSession(this@EditApplOTPScreen)
        binding.mHeader.serviceLabel.text = sarthiSession.getName()
        binding.mHeader.backIcon.setOnClickListener {
            finish()
        }
        session = LanguageKeySession(this@EditApplOTPScreen)
        pDialog = ProgressDialog(this@EditApplOTPScreen)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        service = EditLearnerServices.getInstance(this@EditApplOTPScreen)

        editLearnerVM = ViewModelProvider(
            this,
            EditLlServiceFactory(EditLLRepository(service))
        )[EditLearnerViewModal::class.java]

        binding.cancelBtn.setOnClickListener {
            onBackPressed()
        }

        binding.generateOtp.setOnClickListener {
            try {
                if (binding.mobNumber.text.length < 10){
                    Toast.makeText(this@EditApplOTPScreen, getString(R.string.invalid_mobile_no), Toast.LENGTH_SHORT).show()
                }else {
                    fromResendOtpSubmit = false
                    pDialog.show()
                    editLearnerVM.getOtpUsingMobileNo(
                        transactionCode,
                        binding.mobNumber.text.toString().trim(),
                        applNo,
                        fullName,
                        rtoCd
                    )
                }
            } catch (err: java.lang.Exception) {
                err.printStackTrace()
            }
        }

    }
}