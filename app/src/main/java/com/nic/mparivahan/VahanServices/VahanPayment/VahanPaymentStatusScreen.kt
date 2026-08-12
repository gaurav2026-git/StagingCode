package com.nic.mparivahan.VahanServices.VahanPayment

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.Contstant.Companion.Nexgendebug
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanPaymantStatus
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.PdfViewer.PdfViewActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.VahanServices.DownloadFormsActivity
import com.nic.mparivahan.VahanServices.SlotAppointmentBookingActivity
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanLog.VahanlogCapture
import com.nic.mparivahan.VahanServices.VahanModel.AfterPaymentResponse
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.StateCostForDms
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequest
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePaymentRequestfinal
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility.Companion.checkPermitCode
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility.Companion.checkPermitTypeCode
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility.Companion.getTranCode
import com.nic.mparivahan.VahanServices.VahanView.VahanDmsAPI
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.eSign.eSignDMS
import com.nic.mparivahan.databinding.ActivityVahanPaymentStatusScreenBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class VahanPaymentStatusScreen : AppCompatActivity() {
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    lateinit var enc_string: String
    private lateinit var binding: ActivityVahanPaymentStatusScreenBinding
    private var stateCd: String = ""
    private var offCd: String = ""
    private var receiptNo: String = ""
    var isDocUpload = false
    lateinit var languageSession: LanguageKeySession
    var stateCost: StateCostForDms? = null

    override fun onBackPressed() {
        exitAppPopUp(
            this,
            languageSession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    private var rcNo: String = ""
    private var purCd: String = ""
    lateinit var payment_response: AfterPaymentResponse
    lateinit var paymentRequest: BeforePaymentRequest
    var isFaceless: Boolean = false
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isCheckPaymentPending = false
    var purArray: ArrayList<String> = ArrayList<String>()
    var isslot: Boolean = true

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vahan_payment_status_screen)
        binding = ActivityVahanPaymentStatusScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        vahanPaymantStatus(this, binding)
        languageSession = LanguageKeySession(this)
        retrofitService = VahanProService.getInstance(this)
        enc_string = intent.getStringExtra("EncString").toString()
        paymentRequest = intent.getSerializableExtra(VContant.FINAL_SUBMIT) as BeforePaymentRequest
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        isCheckPaymentPending = intent.getBooleanExtra("isPaymentPending", false)
        Log.e("IsFaceless -- > ", isFaceless.toString())
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        viewModel =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(retrofitService))
            )[VahanProViewModle::class.java]
        pDialog.show()
        viewModel.getAfterPayment(this, enc_string)
        viewModel.PaymentAfterLiveData.observe(this) {
            try {
                payment_response = it
                if (isFaceless) {

                } else {
                    // if user came from the mobile, then we check the "facelesstransaction" param from the after payment service
                    if (payment_response.facelesstransaction == true) {
                        isFaceless = true
                    } else {
                        isFaceless = false
                    }
                }
                setData(it)
                if (Utility.isNotNullEmpty(purCd) && purCd.equals(
                        VContant.UPDATE_MOBILE_PURPOSE_CODE,
                        true
                    )
                ) {
                    msgPopUp(this@VahanPaymentStatusScreen, it.messege)
                }

                VahanlogCapture.UpdatevahanLog(
                    this,
                    payment_response,
                    VContant.vahanLogUpdatePayment
                )
                if (VContant.checkPermit(payment_response.pur_cd.toString())) {
                    viewModel.getcheckStateCostPermit(
                        this,
                        payment_response.state_cd.toString(),
                        payment_response.regn_no.toString(),
                        payment_response.pur_cd.toString()
                    )
                } else {
                    viewModel.getcheckStateCost(this, payment_response.state_cd.toString())
                }
            } catch (e: Exception) {
                pDialog.dismiss()
                e.printStackTrace()
                binding.parentPayment.visibility = View.GONE
            }
        }


        viewModel.PaymentAfterLiveDataError.observe(this) {
            pDialog.dismiss()
            binding.parentPayment.visibility = View.GONE

            if (it.toString().equals("Error", true)) {
                validate(this, "unable to process request, please try again")
            } else {
                validate(this, it.toString())

            }
        }

        binding.topHolder.mvvmBack.setOnClickListener {

            exitAppPopUp(
                this,
                languageSession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                    this.getString(R.string.are_you_sure_you_want_to_leave)
                )
            )
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }


        binding.tryAgain.setOnClickListener {
            finish()
        }
        binding.buttonTv.setOnClickListener {
            val application_no = binding.applicationNoValueTv.text.toString()
            val receiptUrl: String?
            if (application_no.length > 0) {
                receiptUrl =
                    NapixCons.getNapixReceiptForm() + "printreciept/$stateCd/$offCd/$application_no/$rcNo/$purCd"
                val intent = Intent(this, PdfViewActivity::class.java)
                intent.putExtra("url", receiptUrl)
                intent.putExtra("formType", "Fee Receipt")
                intent.putExtra("applNo", rcNo + "_" + binding.applicationNoValueTv.text.toString())
                startActivity(intent)

            }
        }

        binding.nextButton.setOnClickListener {
            try {
                if (isDocUpload) {
                    if (isFaceless) {
                        try {

                            if (payment_response.state_cd.equals(
                                    "DL",
                                    true
                                ) && !payment_response.pur_cd.equals("135")
                            ) {
                                pDialog.show()
                                val purpose_dec = VContant.getServiceName(
                                    this,
                                    payment_response.pur_cd.toString()
                                ).toString().replace(" ", "%20")
                                //val eSignParam = VUtility.getESignParam(payment_response.state_cd.toString(),purpose_dec,checkPermitTypeCode(rcdetails.pmt_type_code.toString()),getTranCode(rcdetails.vehTypeAsInt!!),checkPermitCode(rcdetails.pmt_catg_code.toString()),rc_number,payment_response.off_cd.toString(),payment_response.pur_cd.toString(),binding.applicationNoValueTv.text.toString(),payment_response.pur_cd.toString())
                                val eSignParam = VUtility.getESignParam(
                                    payment_response.state_cd.toString(),
                                    purpose_dec,
                                    checkPermitTypeCode(rcdetails.pmt_type_code.toString()),
                                    getTranCode(rcdetails.vehTypeAsInt!!),
                                    checkPermitCode(rcdetails.pmt_catg_code.toString()),
                                    rc_number,
                                    payment_response.off_cd.toString(),
                                    payment_response.pur_cd.toString(),
                                    binding.applicationNoValueTv.text.toString(),
                                    payment_response.pur_cd.toString()
                                )
                                viewModel.eSignStringURL(eSignParam.toString())
                            } else {
                                val intent = Intent(this, VahanDmsAPI::class.java)
                                intent.putExtra("state_code", payment_response.state_cd)
                                intent.putExtra(
                                    "App_no",
                                    binding.applicationNoValueTv.text.toString()
                                )
                                intent.putExtra("rc_number", payment_response.regn_no)
                                intent.putExtra("purpose_code", payment_response.pur_cd)
                                intent.putExtra("off_code", payment_response.off_cd)
                                intent.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
                                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                                intent.putExtra("RC", rc_number)
                                intent.putExtra("RcDetails", rcdetails)
                                intent.putExtra("vahlogReptDate", payment_response.rcpt_dt)
                                intent.putExtra("vahlogFeeAmt", payment_response.rcpt_amt)
                                intent.putExtra("vahlogReptNo", payment_response.rcpt_NO)
                                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                                startActivity(intent)
                                finish()
                            }
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    } else {
                        if (stateCost != null) {
                            val slot_code = stateCost?.book_app?.split(",")
                            if (!slot_code!!.contains(payment_response.pur_cd)) {
                                isFaceless = true
                            }
                        }
                        val intent = Intent(this, VahanDmsAPI::class.java)
                        intent.putExtra("state_code", payment_response.state_cd)
                        intent.putExtra("App_no", binding.applicationNoValueTv.text.toString())
                        intent.putExtra("rc_number", payment_response.regn_no)
                        intent.putExtra("purpose_code", payment_response.pur_cd)
                        intent.putExtra("off_code", payment_response.off_cd)
                        intent.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
                        intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                        intent.putExtra("RC", rc_number)
                        intent.putExtra("RcDetails", rcdetails)
                        intent.putExtra("vahlogReptDate", payment_response.rcpt_dt)
                        intent.putExtra("vahlogFeeAmt", payment_response.rcpt_amt)
                        intent.putExtra("vahlogReptNo", payment_response.rcpt_NO)
                        intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                        intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                        startActivity(intent)
                        finish()
                    }

                } else {
                    if (payment_response.pur_cd.equals(VContant.RCPARTICULAR_PURPOSE_CODE) || payment_response.pur_cd.equals(
                            VContant.UPDATE_MOBILE_PURPOSE_CODE
                        )
                    ) {
                        val intent = Intent(this, DashBoard::class.java)
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                        startActivity(intent)
                        finish()
                    } else {
                        if (!isFaceless && isslot == true) {
                            pDialog.show()
                            //  viewModel.checkSlotEligility(binding.applicationNoValueTv.text.toString())
                            requestForFinalSubmit()
                        } else {
                            pDialog.show()
                            requestForFinalSubmit()
                        }
                    }

                }

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        // for redirect to the dms or slot -->
        viewModel.getstateCostLiveData.observe(this) {
            try {
                pDialog.dismiss()
                if (it != null) {
                    stateCost = it
                    val pur_code = it.pur_cd.split(",")
                    val slot_code = it.book_app.split(",")

                    if (it.upload_doc && pur_code.contains(payment_response.pur_cd)) {
                        isDocUpload = it.upload_doc
                        if (payment_response.pur_cd.equals(VContant.RCPARTICULAR_PURPOSE_CODE)) {
                            val languageSession = LanguageKeySession(this)
                            isDocUpload = false
                            binding.nextButton.text = languageSession.getPrefsData(
                                LanguageConstants.LABEL_HOME, "Home"
                            )
                            binding.downloadFormsTv.text = languageSession.getPrefsData(
                                LanguageConstants.print_rc_particular,
                                "Print RC Particular Certificate"
                            )
                            if (!DashUtils.is_Null(it.pur_cd)) {
                                val pur_code = it.pur_cd.split(",")
                                for (i in pur_code.indices) {
                                    //  Log.e("RC Particular",i.toString()+" "+pur_code[i])
                                    if (pur_code[i].toString().trim()
                                            .equals(VContant.RCPARTICULAR_PURPOSE_CODE)
                                    ) {
                                        val languageSession = LanguageKeySession(this)
                                        isDocUpload = true
                                        binding.downloadFormsTv.visibility = View.GONE
                                        binding.nextButton.text = languageSession.getPrefsData(
                                            LanguageConstants.BTN_DL_SERV_NEXT, "Next"
                                        )
                                        binding.downloadFormsTv.text = languageSession.getPrefsData(
                                            LanguageConstants.print_rc_particular,
                                            "Print RC Particular Certificate"
                                        )
                                        break
                                    }
                                }

                            }

                        }

                    } else {
                        if (payment_response.pur_cd.equals(VContant.RCPARTICULAR_PURPOSE_CODE)) {
                            val languageSession = LanguageKeySession(this)
                            isDocUpload = false
                            binding.nextButton.text = languageSession.getPrefsData(
                                LanguageConstants.LABEL_HOME, "Home"
                            )
                            binding.downloadFormsTv.text = languageSession.getPrefsData(
                                LanguageConstants.print_rc_particular,
                                "Print RC Particular Certificate"
                            )
                        }
                        if (!isFaceless && slot_code.contains(payment_response.pur_cd)) {
                            isslot = true
                        } else {
                            isslot = false
                            binding.nextButton.text = "Home"
                            submitPreFinalSubmit()
                        }

                        if (payment_response.pur_cd.equals(VContant.ALTERATION_PURPOSE_CODE) || payment_response.pur_cd.equals(
                                VContant.UPDATE_MOBILE_PURPOSE_CODE
                            )
                        ) {
                            binding.downloadFormsTv.visibility = View.GONE
                        }
                    }
                } else {
                    pDialog.dismiss()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                pDialog.dismiss()
            }
        }
        viewModel.getstateCostLiveDataError.observe(this) {
            pDialog.dismiss()
        }

        viewModel.esignModelLiveData.observe(this)
        {
            pDialog.dismiss()
            if (!DashUtils.is_Null(it.data)) {
                val intent = Intent(this, eSignDMS::class.java)
                intent.putExtra("state_code", payment_response.state_cd)
                intent.putExtra("App_no", binding.applicationNoValueTv.text.toString())
                intent.putExtra("rc_number", payment_response.regn_no)
                intent.putExtra("purpose_code", payment_response.pur_cd)
                intent.putExtra("off_code", payment_response.off_cd)
                intent.putExtra(VContant.FINAL_SUBMIT, paymentRequest)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra("RC", rc_number)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra("vahlogReptDate", payment_response.rcpt_dt)
                intent.putExtra("vahlogFeeAmt", payment_response.rcpt_amt)
                intent.putExtra("vahlogReptNo", payment_response.rcpt_NO)
                intent.putExtra("URL", it.data.trim())
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()

            }

        }
        viewModel.slotUserDataResponseData.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                val intent = Intent(this, SlotAppointmentBookingActivity::class.java)
                intent.putExtra("appl_no", it.appl_no)
                intent.putExtra("stateCd", it.state_cd)
                intent.putExtra("purCd", payment_response.pur_cd)
                intent.putExtra("offCd", it.off_cd)
                intent.putExtra("rcNo", it.regn_no)
                intent.putExtra("vehicleClass", it.owner_dobj.vh_class)
                intent.putExtra("vehicleCat", it.owner_dobj.vch_catg)
                intent.putExtra("ownerName", it.owner_dobj.owner_name)
                intent.putExtra("vehicleClassDes", it.owner_dobj.vh_class_desc)
                intent.putExtra("RC", rc_number)
                intent.putStringArrayListExtra("availableDates", it.availableDates)
                intent.putStringArrayListExtra("alreadyBookedDates", it.alreadyBookedDates)
                intent.putStringArrayListExtra("holidayDeclareDates", it.holidayDeclareDates)
                intent.putExtra("RcDetails", rcdetails)
                intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
                intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
                intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
                startActivity(intent)
                finish()
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing)
                    pDialog.dismiss()

            }
        }

        viewModel.slotUserDataErrorData.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                if (it.equals("Internet Issue", true)) {
                    Toast.makeText(
                        this@VahanPaymentStatusScreen,
                        getString(R.string.no_internet),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    popUpErrorSlotMsg(it)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
        viewModel.FinalRequestSubmitResponseLivedata.observe(this) {
            try {
                if (it != null) {
                    if (it.application_status) {
                        if (isslot == false) {
                            val intent = Intent(this, DashBoard::class.java)
                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                            startActivity(intent)
                            finish()
                        } else {
                            viewModel.checkSlotEligility(
                                this,
                                binding.applicationNoValueTv.text.toString()
                            )
                        }
                    } else {
                        if (pDialog.isShowing) {
                            pDialog.dismiss()
                        }
                        val intent = Intent(this, DashBoard::class.java)
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                        startActivity(intent)
                        finish()
                    }
                } else {
                    if (pDialog.isShowing) {
                        pDialog.dismiss()
                    }

                    val intent = Intent(this, DashBoard::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                    startActivity(intent)
                    finish()
                }
            } catch (e: Exception) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

                val intent = Intent(this, DashBoard::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                startActivity(intent)
                finish()
            }
        }

        viewModel.FinalRequestSubmitResponseLivedataError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            exitAppPopUp(
                this,
                it
            )

            /*val intent = Intent(this, DashBoard::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()*/
        }


        binding.downloadFormsTv.setOnClickListener {

            if (payment_response.pur_cd.equals(VContant.RCPARTICULAR_PURPOSE_CODE)) {
                val application_no = binding.applicationNoValueTv.text.toString()
                val receipt_no = payment_response.rcpt_NO?.trim()
                var rc_particular = ""

                if (Nexgendebug) {
                    rc_particular =
                        "https://staging.parivahan.gov.in/vahancapi-common/getVehicleParticularDobj/$offCd/$rcNo/$application_no/$purCd/$receipt_no/$stateCd"
                } else {
                    rc_particular =
                        "https://vahan.parivahan.gov.in/vahancapi-common/getVehicleParticularDobj/$offCd/$rcNo/$application_no/$purCd/$receipt_no/$stateCd"
                }

                val intent = Intent(this, PdfViewActivity::class.java)
                intent.putExtra("url", rc_particular)
                intent.putExtra("formType", "RC Particular Certificate")
                intent.putExtra("applNo", rcNo + "_" + binding.applicationNoValueTv.text.toString())
                startActivity(intent)

            } else {
                val intent = Intent(this, DownloadFormsActivity::class.java)
                intent.putExtra("state_code", payment_response.state_cd)
                intent.putExtra("off_code", payment_response.off_cd)
                intent.putExtra("rc_number", payment_response.regn_no)
                intent.putExtra("appl_no", payment_response.appl_no)
                startActivity(intent)
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun popUpErrorSlotMsg(it: String?) {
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

    private fun setData(it: AfterPaymentResponse?) {
        binding.parentPayment.visibility = View.VISIBLE

        try {
            if (it?.regn_no?.isNotEmpty()!!) {
                rcNo = it.regn_no
                binding.registrationNoTv.text = it.regn_no
            }

            if (it.appl_no!!.isNotEmpty()) {
                binding.applicationNoValueTv.text = it.appl_no
            }

            if (it.rcpt_NO != null && it.rcpt_NO.isNotEmpty()) {
                receiptNo = it.rcpt_NO
                binding.receiptNoValueTv.text = it.rcpt_NO
            }

            if (it.owner_name!!.isNotEmpty()) {
                binding.ownerNameValueTv.text = it.owner_name
            }


            if (it.rcpt_amt != null) {
                binding.amountValueTv.text = it.rcpt_amt.toString()
            }

            if (it.state_cd?.isNotEmpty()!!) {
                stateCd = it.state_cd
            }

            if (it.off_cd?.isNotEmpty() == true) {
                offCd = it.off_cd
            }

            if (it.pur_cd?.isNotEmpty() == true) {
                purCd = it.pur_cd
            }


            if (it.status!!.isNotEmpty()) {
                when {
                    it.status.equals("S", true) -> {
                        binding.paymentResponseIv.visibility = View.VISIBLE
                        binding.paymentResponseIv.setImageResource(R.drawable.verified)
                        binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
                            LanguageConstants.lbl_Payment_Success,
                            getString(R.string.payment_success)
                        )

                        binding.transactionStatusTv.text = languageSession.getPrefsData(
                            LanguageConstants.lbl_Payment_Success,
                            getString(R.string.payment_success)
                        )

                        binding.topHolder.vahanServiceLable.setTextColor(
                            ContextCompat.getColor(
                                this,
                                R.color.green_new
                            )
                        )
                        binding.buttonTv.text = languageSession.getPrefsData(
                            LanguageConstants.download_fee_receipt,
                            "Download Fee Receipt"
                        )


                        binding.tryAgain.visibility = View.GONE
                    }

                    it.status.equals("P", true) -> {
                        binding.paymentResponseIv.visibility = View.VISIBLE
                        binding.paymentResponseIv.setImageResource(R.drawable.new_pending)
                        binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
                            LanguageConstants.payment_pending,
                            getString(R.string.payment_pending)
                        )

                        binding.transactionStatusTv.text = languageSession.getPrefsData(
                            LanguageConstants.payment_pending,
                            getString(R.string.payment_pending)
                        )

                        binding.topHolder.vahanServiceLable.setTextColor(
                            ContextCompat.getColor(
                                this,
                                R.color.blue_new
                            )
                        )
                        binding.buttonTv.visibility = View.GONE
                        binding.nextButton.visibility = View.GONE
                        binding.tryAgain.visibility = View.VISIBLE
                        binding.downloadFormsTv.visibility = View.GONE
                        binding.receiptRelative.visibility = View.GONE
                    }

                    it.status.equals("F", true) -> {
                        binding.paymentResponseIv.visibility = View.VISIBLE
                        binding.paymentResponseIv.setImageResource(R.drawable.payment_failed)
                        binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
                            LanguageConstants.payment_failed,
                            getString(R.string.payment_failed)
                        )

                        binding.transactionStatusTv.text = languageSession.getPrefsData(
                            LanguageConstants.payment_failed,
                            getString(R.string.payment_failed)
                        )

                        binding.topHolder.vahanServiceLable.setTextColor(
                            ContextCompat.getColor(
                                this,
                                R.color.red_new
                            )
                        )
                        binding.buttonTv.visibility = View.GONE
                        binding.nextButton.visibility = View.GONE
                        binding.tryAgain.visibility = View.VISIBLE
                        binding.downloadFormsTv.visibility = View.GONE
                        binding.receiptRelative.visibility = View.GONE

                    }
                }
            } else {
                binding.buttonTv.visibility = View.GONE
                binding.nextButton.visibility = View.GONE
                binding.tryAgain.visibility = View.GONE
                binding.downloadFormsTv.visibility = View.GONE
                binding.receiptRelative.visibility = View.GONE
                binding.linerRec.visibility = View.GONE
                validate(this, getString(R.string.service_unavable_please_try))

            }

        } catch (e: Exception) {
            binding.topHolder.vahanServiceLable.visibility = View.GONE
            binding.buttonTv.visibility = View.GONE
            binding.nextButton.visibility = View.GONE
            binding.tryAgain.visibility = View.GONE
            binding.downloadFormsTv.visibility = View.GONE
            binding.receiptRelative.visibility = View.GONE
            validate(this, getString(R.string.service_unavable_please_try))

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
        val langSession = LanguageKeySession(this)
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
            val intent = Intent(this, DashBoard::class.java)
            val session = PaggingSession(this)
            session.savePage(1)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()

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

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            //  (context as Activity).finish()
        }
        d.show()
    }


    fun requestForFinalSubmit() {
        val final_sub: BeforePaymentRequestfinal = BeforePaymentRequestfinal(
            paymentRequest.aadharauth, binding.applicationNoValueTv.text.toString(),
            paymentRequest.channgeOfAdressDto,
            paymentRequest.comp_cd,
            paymentRequest.durcdto,
            paymentRequest.fir_dt,
            paymentRequest.fir_no,
            paymentRequest.hpaDto,
            paymentRequest.hptDto,
            paymentRequest.idv,
            paymentRequest.ins_from.toString(),
            paymentRequest.ins_type,
            paymentRequest.ins_upto.toString(),
            paymentRequest.msg.toString(),
            paymentRequest.nocDto,
            paymentRequest.off_cd.toString(),
            paymentRequest.op_dt.toString(),
            paymentRequest.police_station.toString(),
            paymentRequest.policy_no.toString(),
            paymentRequest.pur_cd.toString(),
            payment_response.rcpt_dt.toString(),
            payment_response.rcpt_NO.toString(),
            payment_response.rcpt_amt.toString(),
            paymentRequest.reason,
            paymentRequest.regn_no.toString(),
            paymentRequest.state_cd.toString(),
            paymentRequest.state_header.toString(),
            paymentRequest.status.toString(),
            paymentRequest.tax_mode.toString(),
            paymentRequest.vh_class
        )
        viewModel.submitFinalRequest(final_sub)
    }

    fun submitPreFinalSubmit() {
        val final_sub: BeforePaymentRequestfinal = BeforePaymentRequestfinal(
            paymentRequest.aadharauth, binding.applicationNoValueTv.text.toString(),
            paymentRequest.channgeOfAdressDto,
            paymentRequest.comp_cd,
            paymentRequest.durcdto,
            paymentRequest.fir_dt,
            paymentRequest.fir_no,
            paymentRequest.hpaDto,
            paymentRequest.hptDto,
            paymentRequest.idv,
            paymentRequest.ins_from.toString(),
            paymentRequest.ins_type,
            paymentRequest.ins_upto.toString(),
            paymentRequest.msg.toString(),
            paymentRequest.nocDto,
            paymentRequest.off_cd.toString(),
            paymentRequest.op_dt.toString(),
            paymentRequest.police_station.toString(),
            paymentRequest.policy_no.toString(),
            paymentRequest.pur_cd.toString(),
            payment_response.rcpt_dt.toString(),
            payment_response.rcpt_NO.toString(),
            payment_response.rcpt_amt.toString(),
            paymentRequest.reason,
            paymentRequest.regn_no.toString(),
            paymentRequest.state_cd.toString(),
            paymentRequest.state_header.toString(),
            paymentRequest.status.toString(),
            paymentRequest.tax_mode.toString(),
            paymentRequest.vh_class
        )
        viewModel.submitPreFinalSubmit(final_sub)
    }

    private fun msgPopUp(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }
}