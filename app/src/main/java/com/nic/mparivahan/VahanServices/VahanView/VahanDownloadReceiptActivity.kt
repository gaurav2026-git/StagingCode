package com.nic.mparivahan.VahanServices.VahanView

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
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
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahan_download_receipt_Activity
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.PdfViewer.PdfViewActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationOtpRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationServiceOtp
import com.nic.mparivahan.VahanServices.VahanService.DownloadReceiptService
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplOtpViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplOtpViewFactory
import com.nic.mparivahan.databinding.ActivityDownloadReceiptBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class VahanDownloadReceiptActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDownloadReceiptBinding
    lateinit var pDialog: ProgressDialog
    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"
    lateinit var retrofitService: DownloadReceiptService

    //lateinit var receiptViewModle: ReceiptViewModle
    lateinit var languageSession: LanguageKeySession
    private lateinit var otpViewModel: ApplOtpViewModel
    private lateinit var otpRetrofitService: ApplicationServiceOtp

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_download_receipt)
        binding = ActivityDownloadReceiptBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahan_download_receipt_Activity(this, binding)
        languageSession = LanguageKeySession(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            languageSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        //retrofitService = DownloadReceiptService.getInstance(this)
        //receiptViewModle = ViewModelProvider(this, ReceiptViewModleFactory(ReceiptRespository(retrofitService)))[ReceiptViewModle::class.java]
        otpRetrofitService = ApplicationServiceOtp.getInstance(this)
        otpViewModel = ViewModelProvider(
            this,
            VahanApplOtpViewFactory(ApplicationOtpRepository(otpRetrofitService))
        )[ApplOtpViewModel::class.java]
        initUI()

        /*receiptViewModle.vahanPrinReceipt.observe(this) {
            try
            {
                pDialog.dismiss()
                validate(this,it.toString())
            } catch (error: Exception)
            {
                error.printStackTrace()
            }

        }

        receiptViewModle.vahanPrinReceiptError.observe(this) {
            pDialog.dismiss()

            Log.e("CallingError", it.toString())

            callApplicationStatusAPI()
        }*/

        otpViewModel.applStatusResponseSuccess.observe(this) {
            try {
                if (it.transList.size > 0) {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                    callApplicationStatusAPI()
                } else {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }
                    showErrorMsg(
                        languageSession.getPrefsData(
                            LanguageConstants.no_application_status,
                            "No application status found for this application no."
                        )
                    )
                }
            } catch (e: Exception) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                e.printStackTrace()
                showErrorMsg(getString(R.string.service_unavable_please_try))
            }

        }

        otpViewModel.applStatusError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            showErrorMsg(
                languageSession.getPrefsData(
                    LanguageConstants.no_application_status,
                    "No application status found for this application no."
                )
            )
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {

        try {
            if (intent != null) {
                binding.applicationStatusHeader.vahanServiceLable.text =
                    intent.getStringExtra("service_name")
            } else {
                binding.applicationStatusHeader.vahanServiceLable.text = "Print Receipt"

            }


        } catch (e: Exception) {
            e.printStackTrace()
        }

        binding.applicationStatusHeader.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.applicationStatusHeader.mvvmBack.setOnClickListener { finish() }
        binding.idSubmit.setOnClickListener {
            if (validateData()) {
                var stateCdFromApplNo: String = ""
                if (Utility.isNotNullEmpty(binding.txtApplicationNo.text.toString())) {
                    stateCdFromApplNo = binding.txtApplicationNo.text.toString().substring(0, 2)
                }
                pDialog.show()
                otpViewModel.getApplicationStatus(
                    this,
                    binding.txtApplicationNo.text.toString(),
                    stateCdFromApplNo
                )

                //receiptViewModle.validateReceipt(binding.txtApplicationNo.text.toString(),binding.txtRegNo.text.toString(),binding.txtChassisNo.text.toString())

                //need to be after validate the -->
                //    callApplicationStatusAPI()
            }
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
                binding.txtApplicationNo.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_APPLICATION,
                    this.getString(R.string.please_enter_valid_app_no)
                )
                binding.txtApplicationNo.requestFocus()
                false
            }

            binding.txtRegNo.text!!.isEmpty() -> {
                binding.txtRegNo.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_REG,
                    this.getString(R.string.please_enter_reg_no)
                )
                binding.txtRegNo.requestFocus()
                false
            }

            binding.txtRegNo.text.toString().length < 4 -> {
                binding.txtRegNo.error = languageSession.getPrefsData(
                    LanguageConstants.label_challan_invalid_vehicle_no,
                    this.getString(R.string.invalid_rc_no)
                )
                binding.txtRegNo.requestFocus()
                false
            }

            binding.txtChassisNo.text!!.isEmpty() -> {
                binding.txtChassisNo.error = languageSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_CHASSI,
                    this.getString(R.string.please_enter_chassis_no)
                )
                binding.txtChassisNo.requestFocus()
                false
            }

            binding.txtChassisNo.text.toString().length < 5 -> {
                binding.txtChassisNo.error = languageSession.getPrefsData(
                    LanguageConstants.INVALID_CHASSI,
                    this.getString(R.string.invalid_chassis_no)
                )
                binding.txtChassisNo.requestFocus()
                false
            }

            else -> true
        }
    }


    private fun callApplicationStatusAPI() {
        val application_no = binding.txtApplicationNo.text.toString()
        val rc_no = binding.txtRegNo.text.toString()
        val chassi_no = binding.txtChassisNo.text.toString()
        val receiptUrl: String =
            NapixCons.getNapixReceiptForm() + "reprintreciept/$application_no/$rc_no/$chassi_no"
        Log.d("Receipt Url", receiptUrl)
        val intent = Intent(this, PdfViewActivity::class.java)
        intent.putExtra("url", receiptUrl)
        intent.putExtra("formType", "Fee Receipt")
        intent.putExtra("applNo", rc_no + "_" + application_no)
        startActivity(intent)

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

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        cancle.visibility = View.GONE
        ok_button.text = "Ok"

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

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val languageSession = LanguageKeySession(context)

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val tv_title: TextView = d.findViewById(R.id.tv_title)

        txt_dialog.text = message
        tv_title.text =
            languageSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text =
            languageSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_text))

        ok_button.setOnClickListener {
            d.dismiss()

        }
        d.show()
    }


}