package com.nic.mparivahan.Echallan

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageChange.Companion.paymentSearchChallan
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageChange.Companion.verifyPaymentChallan
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Echallan.EtransChallanPayment
import com.nic.mparivahan.Echallan.Echallan.Networking.StagingEchallanService
import com.nic.mparivahan.Echallan.Echallan.Repository.StagingEchallanRepo
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.Echallan.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.Repository.*
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.databinding.ActivityPaymentChallanBinding
import com.nic.mparivahan.dlservices.lib.AES
import com.nic.mparivahan.dlservices.utilities.Utility
import io.github.glailton.expandabletextview.EXPAND_TYPE_LAYOUT

class VerifyPaymentChallanDetails : AppCompatActivity() {

    var selectedChallan: SearchChallanResultModel? = null
    private var paymentStatusValue: Int = 0
    private var selectedButton = ""

    private var inputType: String = ""
    private lateinit var binding: ActivityPaymentChallanBinding
    lateinit var session: LanguageKeySession

    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel
    lateinit var langSession: LanguageKeySession

    //Staging Etrans Pgi
    private lateinit var stagingRetrofitService: StagingEchallanService
    private lateinit var stagingViewModal: StagingEchallanViewModel
    //private var challanNo = ""
    private var dlNo = ""
    private var challanPlace = ""
    private var chassisNo = ""
    //private var stateCodeValue = ""

    @SuppressLint("SimpleDateFormat")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentChallanBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@VerifyPaymentChallanDetails)

        verifyPaymentChallan(this, binding)
        selectedChallan = intent.getParcelableExtra(EchallanConstant.SELECTED_DATA)
        inputType = intent.getStringExtra(EchallanConstant.INPUT_TYPE)!!
        //challanNo = intent.getStringExtra(EchallanConstant.CHALLAN_NO)!!
        dlNo = intent.getStringExtra(EchallanConstant.DL_NO)!!
        challanPlace = intent.getStringExtra(EchallanConstant.CHALLAN_PLACE)!!
        if (intent.hasExtra(EchallanConstant.INPUT_CHASSIS_NO)) {
            chassisNo = intent.getStringExtra(EchallanConstant.INPUT_CHASSIS_NO)!!
        }
        retrofitService = SearchChallanService.getInstanceForEchallan(this)
        stagingRetrofitService = StagingEchallanService.getInstanceForEchallan(this)
        //stateCodeValue = selectedChallan!!.docNo.trim().substring(0, 2)
        initUI()
        setValue(selectedChallan)

        viewModel.demoVerifyPaymentSuccessModel.observe(this) {
            try {
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE

                if (it?.status.equals(EchallanConstant.STATUS_SUCCESS, true)) {
                    val intent = Intent(
                        this@VerifyPaymentChallanDetails,
                        VerifyPendingChallanWebView::class.java
                    )
                    intent.putExtra(EchallanConstant.PGI_URL, it.pgiUrl)
                    intent.putExtra(EchallanConstant.FROM_ACTIVITY, "verifyPayment")
                    startActivity(intent)
                    finish()
                } else if (Utility.isNotNullEmpty(it.message)){
                    Toast.makeText(this@VerifyPaymentChallanDetails, it.message, Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE
            }
        }

        viewModel.demoVerifyPaymentErrorModel.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE
        }

        viewModel.etransPgiModal.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE

            if (it.status == 200 && it.type == EchallanConstant.ETRANS_PGI) {
                val intent =
                    Intent(
                        this@VerifyPaymentChallanDetails,
                        EtransChallanPayment::class.java
                    )
                intent.putExtra(EchallanConstant.REQUEST_URL, it.vurl)
                intent.putExtra(EchallanConstant.REQUEST_DATA, it.venData)
                intent.putExtra(EchallanConstant.SELECTED_DATA, selectedChallan)
                intent.putExtra(EchallanConstant.TYPE, inputType)
                intent.putExtra(EchallanConstant.PAYMENTTYPE, EchallanConstant.ETRANS)
                intent.putExtra(EchallanConstant.FROM_ACTIVITY, "verifyPayment")
                startActivity(intent)
            } else {
                if (Utility.isNotNullEmpty(it.message)){
                    Toast.makeText(this@VerifyPaymentChallanDetails, it.message, Toast.LENGTH_SHORT)
                        .show()
                } else {
                    Toast.makeText(this@VerifyPaymentChallanDetails, it.reason, Toast.LENGTH_SHORT)
                        .show()
                }

            }
        }

        viewModel.challanPdfData.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE

            if (it.status == 200) {
                if (selectedButton === "Challan") {
                    val pdfUrl = it.results.pdf_url
                    val decryptValue = AES.decrypt(pdfUrl, EchallanConstant.DECRYPT)
                    val intent =
                        Intent(this@VerifyPaymentChallanDetails, PrintChallanWebView::class.java)
                    intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, decryptValue)
                    intent.putExtra(EchallanConstant.CHALLAN_RECEIPT_URL, "")
                    intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallan?.docNo)
                    intent.putExtra(EchallanConstant.FROM_ACTIVITY, "verifyPaymentChallanDetails")
                    startActivity(intent)
                } else {
                    val pdfUrl = it.results.receipt_url
                    if (Utility.isNotNullEmpty(pdfUrl)) {
                        val decryptValue = AES.decrypt(pdfUrl, EchallanConstant.DECRYPT)
                        val intent = Intent(
                            this@VerifyPaymentChallanDetails,
                            PrintChallanWebView::class.java
                        )
                        intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, "")
                        intent.putExtra(EchallanConstant.CHALLAN_RECEIPT_URL, decryptValue)
                        intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallan?.docNo)
                        intent.putExtra(
                            EchallanConstant.FROM_ACTIVITY,
                            "verifyPaymentChallanDetails"
                        )
                        startActivity(intent)
                    }
                }

            }
        }

        viewModel.error.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE
        }

    }

    private fun setValue(selectedChallan: SearchChallanResultModel?) {

        if (selectedChallan?.ownerName?.isNotEmpty()!!)
            binding.ownerNameValue.text = selectedChallan.ownerName

        if (selectedChallan.docNo.isNotEmpty())
            binding.dlRcValue.text = selectedChallan.docNo

        if (dlNo.length > 7)
            binding.dlNoValue.text = dlNo
        else
            binding.dlNoHolder.visibility = View.GONE

        if (selectedChallan.challanNo.isNotEmpty())
            binding.challanValue.text = selectedChallan.challanNo

        if (selectedChallan.dateTime.isNotEmpty())
            binding.challanDateValue.text =
                echallanUtils.dateformat_for_echallan(selectedChallan.dateTime)

        if (challanPlace.isNotEmpty())
            binding.challanPlaceValue.text = challanPlace

        if (selectedChallan.amount.isNotEmpty())
            binding.amountValue.text = selectedChallan.amount

        var offenceStringValue = ""
        if (selectedChallan.offences.size > 0) {
            for (i in selectedChallan.offences.indices) {
                if (i == 0) {
                    offenceStringValue =
                        (i + 1).toString() + ". " + selectedChallan.offences[i].offenceName
                } else {
                    offenceStringValue += "\n" + (i + 1).toString() + ". " + selectedChallan.offences[i].offenceName
                }
            }
        }

        binding.expandableTv
            .setEllipsizedTextColor(ContextCompat.getColor(this, R.color.back_color))
        binding.expandableTv.setExpandType(EXPAND_TYPE_LAYOUT)
        binding.expandableTv.setReadLessText("Read More")
        binding.expandableTv.setReadLessText("Read Less")
        binding.expandableTv.setAnimationDuration(500)
        binding.expandableTv.text = offenceStringValue


        if (selectedChallan.challanStatus.isNotEmpty())
            binding.paymentStatusValue.text = selectedChallan.challanStatus

        if (selectedChallan.paymentDate.isNotEmpty()) {
            binding.paymentDateRl.visibility = View.VISIBLE
            binding.paymentDateValue.text =
                echallanUtils.dateformat_for_echallan(selectedChallan.paymentDate)
        } else
            binding.paymentDateRl.visibility = View.GONE

        paymentStatusValue = selectedChallan.paymentEligible

        when (selectedChallan.paymentEligible) {

            0 -> {
                binding.payNowTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_VERIFY_PAYMENT,
                    getString(R.string.verify_payment)
                )
                binding.bottomBtnHolderLl.visibility = View.GONE
                binding.challanPrint1Tv.visibility = View.GONE
                binding.paymentCb.isChecked = false
                binding.receiptCb.isChecked = false
                binding.paymentView.setBackgroundColor(
                    ContextCompat.getColor(
                        this@VerifyPaymentChallanDetails,
                        R.color.geyser
                    )
                )
            }

            1 -> {
                binding.payNowTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAY_NOW,
                    getString(R.string.pay_now)
                )
                binding.bottomBtnHolderLl.visibility = View.GONE
                binding.challanPrint1Tv.visibility = View.GONE
                binding.paymentCb.isChecked = false
                binding.receiptCb.isChecked = false
                binding.paymentView.setBackgroundColor(
                    ContextCompat.getColor(
                        this@VerifyPaymentChallanDetails,
                        R.color.geyser
                    )
                )
            }

            2 -> {
                binding.payNowTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAY_STATUS,
                    getString(R.string.status)
                )
                binding.bottomBtnHolderLl.visibility = View.GONE
                binding.challanPrint1Tv.visibility = View.GONE
                binding.paymentCb.isChecked = false
                binding.receiptCb.isChecked = false
                binding.paymentView.setBackgroundColor(
                    ContextCompat.getColor(
                        this@VerifyPaymentChallanDetails,
                        R.color.geyser
                    )
                )
            }

            3 -> {
                binding.payNowTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PAY_PAID,
                    getString(R.string.paid)
                )

                binding.bottomBtnHolderLl.visibility = View.GONE
                binding.challanPrint1Tv.visibility = View.GONE
                binding.receiptCb.isChecked = true
                binding.paymentCb.isChecked = true

                binding.paymentView.setBackgroundColor(
                    ContextCompat.getColor(
                        this@VerifyPaymentChallanDetails,
                        R.color.dodger_blue_new
                    )
                )
            }

        }

        if (selectedChallan.pdfUrl.isNotEmpty()) {
            binding.challanPrintTv.visibility = View.GONE
        } else {
            binding.challanPrintTv.visibility = View.GONE
        }

        if (selectedChallan.stateCd.isNotEmpty()) {
            binding.stateValue.text =
                VContant.createStateList(selectedChallan.stateCd).toString().trim()

        }

    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        )[EchallanViewModel::class.java]

        stagingViewModal = ViewModelProvider(
            this,
            StagingEchallanViewFactory(StagingEchallanRepo(stagingRetrofitService))
        )[StagingEchallanViewModel::class.java]

        binding.titleTv.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_VERIFY_PAYMENT_STATUS,
            "Verify Payment Status"
        )
        binding.topHolder.mvvmBack.setOnClickListener { onBackPressed() }

        binding.payNowTv.setOnClickListener {
            when (paymentStatusValue) {
                2 -> {
                    if (selectedChallan?.statusTxt!!.isNotEmpty()) {
                        confirmPopUp(
                            this@VerifyPaymentChallanDetails,
                            selectedChallan?.statusTxt,
                            0
                        )
                    }
                }

                1 -> {
                    /*if (Contstant.isDebugModeEnable(this@VerifyPaymentChallanDetails)) {
                        if (selectedChallan?.paymentGateway == 1) {
                            callGetEtransApiData()
                        } else {
                            val intent =
                                Intent(
                                    this@VerifyPaymentChallanDetails,
                                    ChallanPaymentWebView::class.java
                                )
                            intent.putExtra("selectedData", selectedChallan)
                            intent.putExtra("type", inputType)
                            startActivity(intent)
                        }
                    }else {
                        val intent =
                            Intent(
                                this@VerifyPaymentChallanDetails,
                                ChallanPaymentWebView::class.java
                            )
                        intent.putExtra("selectedData", selectedChallan)
                        intent.putExtra("type", inputType)
                        startActivity(intent)
                    }*/

                    if (selectedChallan?.paymentGateway == 1) {
                        callGetEtransApiData()
                    } else {
                        val intent =
                            Intent(
                                this@VerifyPaymentChallanDetails,
                                ChallanPaymentWebView::class.java
                            )
                        intent.putExtra("selectedData", selectedChallan)
                        intent.putExtra("type", inputType)
                        intent.putExtra(EchallanConstant.FROM_ACTIVITY, "verifyPayment")
                        startActivity(intent)
                    }
                    // callSaveChallanPayment()
                }

                0 -> {
                    /*if (Contstant.isDebugModeEnable(this@VerifyPaymentChallanDetails)) {

                    }else {
                        confirmPopUp(
                            this@VerifyPaymentChallanDetails,
                            langSession.getPrefsData(
                                EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_VERIFICATION,
                                getString(R.string.payment_verification_in_progress)
                            ),
                            1
                        )
                    }*/

                    if (selectedChallan?.paymentGateway == 1) {
                        callVerifyEtransPayment()
                    } else {
                        confirmPopUp(
                            this@VerifyPaymentChallanDetails,
                            langSession.getPrefsData(
                                EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_VERIFICATION,
                                getString(R.string.payment_verification_in_progress)
                            ),
                            1
                        )
                    }
                }
            }
        }

        binding.challanPrintTv.visibility = View.GONE
        binding.challanPrintTv.setOnClickListener {
            selectedButton = "Challan"
            callChallanPdfAPI()
        }
        binding.challanPrint1Tv.visibility = View.GONE
        binding.challanPrint1Tv.setOnClickListener {
            selectedButton = "Challan"
            callChallanPdfAPI()
        }
        binding.receiptTv.visibility = View.GONE
        binding.receiptTv.setOnClickListener {
            selectedButton = "Receipt"
            callChallanPdfAPI()
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
    }

    private fun callChallanPdfAPI() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getChallanPdfData(
                this@VerifyPaymentChallanDetails,
                selectedChallan?.challanNo!!, "", "", selectedChallan?.stateCd!!, selectedChallan?.docNo!!, "62", chassisNo
            )
        } catch (e: Exception) {
            e.printStackTrace()
            binding.progressBar.visibility = View.GONE
        }
    }

    private fun callGetEtransApiData() {
        try {
            val userSession = UserSessionManager(this)
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getEtransPgiData(
                this@VerifyPaymentChallanDetails,
                selectedChallan?.challanNo!!,
                userSession.getMobileNo()
            )
        } catch (e: Exception) {
            e.printStackTrace()
            binding.progressBar.visibility = View.GONE
        }
    }

    private fun callVerifyEtransPayment() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.verifyEtransPayment(
                this@VerifyPaymentChallanDetails,
                selectedChallan!!.challanNo,
                selectedChallan!!.docNo,
                selectedChallan!!.amount,
                selectedChallan!!.challanStatus,
                selectedChallan!!.stateCd
            )
        } catch (e: Exception) {
            e.printStackTrace()
            binding.progressBar.visibility = View.GONE
        }
    }


    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    private fun confirmPopUp(context: Context, message: String?, fromVerifyPayment: Int) {
        val d = Dialog(context)
        d.setContentView(R.layout.confirm_echallan_msg_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_close: TextView = d.findViewById(R.id.pop_up_close)
        val process: TextView = d.findViewById(R.id.process)
        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val close: TextView = d.findViewById(R.id.close)
        val btnHolderLl: LinearLayout = d.findViewById(R.id.btnHolderLl)

        val parivahan: TextView = d.findViewById(R.id.titleTv)
        txt_dialog.text = message
        //close.text = getString(R.string.ok_text)
        close.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_OK_DIALOG_TEXT,
            getString(R.string.ok_txt)
        )

        close.setOnClickListener {
            d.dismiss()
            if (fromVerifyPayment == 1) {
                callVerifyPayment()
            }
        }


        d.show()
    }

    private fun callVerifyPayment() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.verifyPayment(
                this@VerifyPaymentChallanDetails,
                selectedChallan!!.challanNo,
                selectedChallan!!.stateCd,
                selectedChallan!!.docNo,
                selectedChallan!!.amount,
                selectedChallan!!.challanStatus
            )

        } catch (e: Exception) {
            e.printStackTrace()
            binding.progressBar.visibility = View.GONE
        }
    }

    private fun paymentErrorMsg(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.confirm_echallan_msg_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val close: TextView = d.findViewById(R.id.close)

        txt_dialog.text = message
        close.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_OK_DIALOG_TEXT,
            getString(R.string.ok_txt)
        )

        val titleTv: TextView = d.findViewById(R.id.titleTv)
        titleTv.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_DIALOG_MPARIVAHAN,
            getString(R.string.app_name)
        )
        close.setOnClickListener {
            d.dismiss()
            val intent = Intent(this, VerifyPaymentChallan::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }

        d.show()
    }
}