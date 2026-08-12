package com.nic.mparivahan.Echallan.EchallanNew

import android.annotation.SuppressLint
import android.app.Dialog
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
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageChange.Companion.paymentSearchChallan
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.Model.SearchChallanResultModel
import com.nic.mparivahan.Echallan.EchallanNew.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.EchallanNew.Networking.StagingEchallanService
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanRepository
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewFactory
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewModel
import com.nic.mparivahan.Echallan.EchallanNew.Repository.StagingEchallanRepo
import com.nic.mparivahan.Echallan.EchallanNew.Repository.StagingEchallanViewFactory
import com.nic.mparivahan.Echallan.EchallanNew.Repository.StagingEchallanViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.VahanUpdateMobiActivity
import com.nic.mparivahan.databinding.ActivityPaymentChallanBinding
import com.nic.mparivahan.dlservices.lib.AES
import com.nic.mparivahan.dlservices.utilities.Utility
import io.github.glailton.expandabletextview.EXPAND_TYPE_LAYOUT

class PaymentSearchChallanDetails : AppCompatActivity() {

    var selectedChallan: SearchChallanResultModel? = null
    private var paymentStatusValue: Int = 0
    private lateinit var binding: ActivityPaymentChallanBinding
    private var inputType: String = ""
    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel
    private lateinit var stagingRetrofitService: StagingEchallanService
    private lateinit var stagingViewModal: StagingEchallanViewModel
    lateinit var langSession: LanguageKeySession
    lateinit var sessionManager: UserSessionManager
    private var selectedButton = ""
    private var challanNo = ""
    private var dlNo = ""
    private var challanPlace = ""

    //private var stateCodeValue = ""
    private var chassisNo = ""
    private var recordId: String = ""
    private var mobileNo: String = ""

    @SuppressLint("SimpleDateFormat")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentChallanBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@PaymentSearchChallanDetails)
        paymentSearchChallan(this, binding)
        sessionManager = UserSessionManager(this@PaymentSearchChallanDetails)
        challanNo = intent.getStringExtra(EchallanConstant.CHALLAN_NO)!!
        dlNo = intent.getStringExtra(EchallanConstant.DL_NO)!!
        challanPlace = intent.getStringExtra(EchallanConstant.CHALLAN_PLACE)!!
        inputType = intent.getStringExtra(EchallanConstant.INPUT_TYPE)!!
        if (intent.hasExtra(EchallanConstant.INPUT_CHASSIS_NO)) {
            chassisNo = intent.getStringExtra(EchallanConstant.INPUT_CHASSIS_NO)!!
        }
        selectedChallan = intent.getParcelableExtra(EchallanConstant.SELECTED_DATA)
        retrofitService = SearchChallanService.getInstanceForEchallan(this)
        stagingRetrofitService = StagingEchallanService.getInstanceForEchallan(this)
        //stateCodeValue = selectedChallan!!.docNo.trim().substring(0, 2)
        initUI()
        setValue(selectedChallan)
        //getChallanDetails(challanNo)

        viewModel.demoVerifyPaymentSuccessModel.observe(this) {
            try {
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE

                if (it?.status.equals(EchallanConstant.STATUS_SUCCESS, true)) {
                    val intent = Intent(
                        this@PaymentSearchChallanDetails,
                        VerifyPendingChallanWebView::class.java
                    )
                    intent.putExtra(EchallanConstant.PGI_URL, it.pgiUrl)
                    intent.putExtra(
                        EchallanConstant.FROM_ACTIVITY,
                        EchallanConstant.CHALLAN_DETAILS
                    )
                    startActivity(intent)
                    finish()
                } else if (it?.status.equals(EchallanConstant.STATUS_ERROR, true)) {
                    paymentErrorMsg(this, it?.message)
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
                        this@PaymentSearchChallanDetails,
                        EtransChallanPayment::class.java
                    )
                intent.putExtra(EchallanConstant.REQUEST_URL, it.vurl)
                intent.putExtra(EchallanConstant.REQUEST_DATA, it.venData)
                intent.putExtra(EchallanConstant.SELECTED_DATA, selectedChallan)
                intent.putExtra(EchallanConstant.TYPE, inputType)
                intent.putExtra(EchallanConstant.PAYMENTTYPE, EchallanConstant.ETRANS_PGI)
                intent.putExtra(EchallanConstant.FROM_ACTIVITY, EchallanConstant.CHALLAN_DETAILS)
                startActivity(intent)
            } else {
                Toast.makeText(this@PaymentSearchChallanDetails, it.reason, Toast.LENGTH_SHORT)
                    .show()
            }
        }

        viewModel.challanPdfData.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE

            if (it.statusCode == "EPAY001") {
                if (selectedButton === "Challan") {
                    val pdfUrl = it.challanPrintUrl
                    val decryptValue = AES.decrypt(pdfUrl, EchallanConstant.DECRYPT)
                    val intent =
                        Intent(this@PaymentSearchChallanDetails, PrintChallanWebView::class.java)
                    intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, decryptValue)
                    intent.putExtra(EchallanConstant.CHALLAN_RECEIPT_URL, "")
                    intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallan?.docNo)
                    intent.putExtra(EchallanConstant.FROM_ACTIVITY, "paymentSearchChallanDetails")
                    startActivity(intent)
                } else {
                    val pdfUrl = it.receiptPrintUrl
                    if (Utility.isNotNullEmpty(pdfUrl)) {
                        val decryptValue = AES.decrypt(pdfUrl, EchallanConstant.DECRYPT)
                        val intent = Intent(
                            this@PaymentSearchChallanDetails,
                            PrintChallanWebView::class.java
                        )
                        intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, "")
                        intent.putExtra(EchallanConstant.CHALLAN_RECEIPT_URL, decryptValue)
                        intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallan?.docNo)
                        intent.putExtra(
                            EchallanConstant.FROM_ACTIVITY,
                            "paymentSearchChallanDetails"
                        )
                        startActivity(intent)
                    } else {
                        Toast.makeText(
                            this@PaymentSearchChallanDetails,
                            "Payment is pending so can't download receipt",
                            Toast.LENGTH_SHORT
                        )
                            .show()
                    }
                }
            } else {
                if (Utility.isNotNullEmpty(it.statusDesc)) {
                    popUpMsg(it.statusDesc)
                } else {
                    popUpMsg(
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_WENT_WRONG,
                            getString(R.string.something_please_try_after_some_time)
                        )!!
                    )
                }
            }
        }

        viewModel.error.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE
        }

        viewModel.getSendOtpResponse.observe(this) {

            if (binding.progressBar.isVisible) {
                binding.progressBar.visibility = View.GONE
            }

            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {

                    recordId = it.recordId.toString()
                    validate_otp(this, mobileNo)

                } else if (it.statusCode.equals(MultiServiceConstants.AL099, ignoreCase = true)) {
                    UtilityUserAccout.ValidationDiloge(this, it.statusDesc)
                } else {
                    popUpMsg(it.statusDesc)
                }
            } catch (e: Exception) {

                popUpMsg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.something_please_try_after_some_time)
                    )!!
                )
            }
        }

        viewModel.otpverifyResult.observe(this) {
            if (binding.progressBar.isVisible) {
                binding.progressBar.visibility = View.GONE
            }
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    if (selectedChallan!!.isContested) {
                        Log.e("Is Contested", selectedChallan!!.isContested.toString())
                        showContestedPaymentPopup()
                    } else {
                        //callGetEtransApiData()
                        var contested = "N"
                        if (selectedChallan?.isContested == true) {
                            contested = "Y"
                        }
                        functionToInitPayment(contested)
                    }
                    /*if (selectedChallan?.paymentEligibility?.payment_gateway == 1) {
                        //callGetEtransApiData()
                        functionToInitPayment()
                    } else {
                        val intent =
                            Intent(
                                this@PaymentSearchChallanDetails,
                                ChallanPaymentWebView::class.java
                            )
                        intent.putExtra(EchallanConstant.SELECTED_DATA, selectedChallan)
                        intent.putExtra(EchallanConstant.TYPE, inputType)
                        intent.putExtra(EchallanConstant.FROM_ACTIVITY, "challanPayment")
                        intent.putExtra(EchallanConstant.PAYMENTTYPE, EchallanConstant.PGI)
                        startActivity(intent)
                    }*/
                } else {
                    popUpMsg(it.statusDesc)
                }

            } catch (e: Exception) {
                popUpMsg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.something_please_try_after_some_time)
                    )!!
                )
            }

        }

        viewModel.errorMessage.observe(this) {
            if (binding.progressBar.isVisible) {
                binding.progressBar.visibility = View.GONE
            }
        }

        /*
        New Init Payment For Echallan on 08-05
         */
        viewModel.initiatePaymentResponseModal.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE

            if (it.statusCode == "EPAY001" && it.type == EchallanConstant.ETRANS_PGI) {
                val intent =
                    Intent(
                        this@PaymentSearchChallanDetails,
                        EtransChallanPayment::class.java
                    )
                intent.putExtra(EchallanConstant.REQUEST_URL, it.vurl)
                intent.putExtra(EchallanConstant.REQUEST_DATA, it.encData)
                intent.putExtra(EchallanConstant.SELECTED_DATA, selectedChallan)
                intent.putExtra(EchallanConstant.TYPE, inputType)
                intent.putExtra(EchallanConstant.PAYMENTTYPE, EchallanConstant.ETRANS_PGI)
                intent.putExtra(EchallanConstant.FROM_ACTIVITY, EchallanConstant.CHALLAN_DETAILS)
                startActivity(intent)
            } else if (it.statusCode == "EPAY001" && it.type == EchallanConstant.VAHAN_PGI) {
                /*val intent = Intent(
                    this@PaymentSearchChallanDetails,
                    VerifyPendingChallanWebView::class.java
                )
                intent.putExtra(EchallanConstant.PGI_URL, it.pgi_url)
                intent.putExtra(
                    EchallanConstant.FROM_ACTIVITY,
                    EchallanConstant.CHALLAN_DETAILS
                )
                startActivity(intent)
                finish()*/

                val intent =
                    Intent(
                        this@PaymentSearchChallanDetails,
                        NewChallanPaymentPgiWebView::class.java
                    )
                intent.putExtra(EchallanConstant.SELECTED_DATA, selectedChallan)
                intent.putExtra(EchallanConstant.TYPE, inputType)
                intent.putExtra(EchallanConstant.FROM_ACTIVITY, "challanPayment")
                intent.putExtra(EchallanConstant.PAYMENTTYPE, EchallanConstant.VAHAN_PGI)
                intent.putExtra(EchallanConstant.REQUEST_URL, it.pgi_url)
                startActivity(intent)
            } else {
                Toast.makeText(this@PaymentSearchChallanDetails, it.statusDesc, Toast.LENGTH_SHORT)
                    .show()
            }
        }

        /*
        New Verify Challan Combined dated 08-05
         */
        viewModel.newVerifyPaymentResponseModal.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE

            if (it.statusCode == "EVPAY001" && it.type == EchallanConstant.ETRANS_PGI) {
                val intent =
                    Intent(
                        this@PaymentSearchChallanDetails,
                        EtransChallanPayment::class.java
                    )
                intent.putExtra(EchallanConstant.REQUEST_URL, it.vurl)
                intent.putExtra(EchallanConstant.REQUEST_DATA, it.encData)
                intent.putExtra(EchallanConstant.SELECTED_DATA, selectedChallan)
                intent.putExtra(EchallanConstant.TYPE, inputType)
                intent.putExtra(EchallanConstant.PAYMENTTYPE, EchallanConstant.ETRANS_PGI)
                intent.putExtra(EchallanConstant.FROM_ACTIVITY, EchallanConstant.CHALLAN_DETAILS)
                startActivity(intent)
            } else if (it.statusCode == "EVPAY001" && it.type == EchallanConstant.VAHAN_PGI) {
                val intent =
                    Intent(
                        this@PaymentSearchChallanDetails,
                        NewChallanPaymentPgiWebView::class.java
                    )
                intent.putExtra(EchallanConstant.SELECTED_DATA, selectedChallan)
                intent.putExtra(EchallanConstant.TYPE, inputType)
                intent.putExtra(EchallanConstant.FROM_ACTIVITY, "challanPayment")
                intent.putExtra(EchallanConstant.PAYMENTTYPE, EchallanConstant.VAHAN_PGI)
                intent.putExtra(EchallanConstant.REQUEST_URL, it.pgi_url)
                startActivity(intent)
            } else {
                Toast.makeText(this@PaymentSearchChallanDetails, it.statusDesc, Toast.LENGTH_SHORT)
                    .show()
            }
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


        if (selectedChallan.amount.isNotEmpty())
            binding.amountValue.text = selectedChallan.amount

        if (selectedChallan.challanStatus.isNotEmpty())
            binding.paymentStatusValue.text = selectedChallan.challanStatus

        if (selectedChallan.paymentDate.isNotEmpty()) {
            binding.paymentDateRl.visibility = View.VISIBLE
            binding.paymentDateValue.text =
                echallanUtils.dateformat_for_echallan(selectedChallan.paymentDate)
        } else
            binding.paymentDateRl.visibility = View.GONE

        //paymentStatusValue = selectedChallan.paymentEligible
        paymentStatusValue = selectedChallan.paymentEligibility.paymentEligible

        when (selectedChallan.paymentEligibility.paymentEligible) {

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
                        this@PaymentSearchChallanDetails,
                        R.color.geyser
                    )
                )
            }

            1 -> {
                if (selectedChallan.isContested) {
                    binding.payNowTv.text = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_PAY_CONTESTED,
                        getString(R.string.pay_contest)
                    )
                } else {
                    binding.payNowTv.text = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_PAY_NOW,
                        getString(R.string.pay_now)
                    )
                }

                binding.bottomBtnHolderLl.visibility = View.GONE
                binding.challanPrint1Tv.visibility = View.GONE
                binding.paymentCb.isChecked = false
                binding.receiptCb.isChecked = false
                binding.paymentView.setBackgroundColor(
                    ContextCompat.getColor(
                        this@PaymentSearchChallanDetails,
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
                        this@PaymentSearchChallanDetails,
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
                        this@PaymentSearchChallanDetails,
                        R.color.dodger_blue_new
                    )
                )
            }

        }

        if (selectedChallan.stateCd.isNotEmpty()) {
            binding.stateValue.text =
                VContant.createStateList(selectedChallan.stateCd).toString().trim()
        }

    }

    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        )[EchallanViewModel::class.java]

        stagingViewModal = ViewModelProvider(
            this,
            StagingEchallanViewFactory(StagingEchallanRepo(stagingRetrofitService))
        )[StagingEchallanViewModel::class.java]

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        binding.topHolder.mvvmBack.setOnClickListener { onBackPressed() }

        binding.payNowTv.setOnClickListener {
            when (paymentStatusValue) {
                2 -> {
                    if (selectedChallan?.vcourt_eligible == 1) {
                        val intent = Intent(this, EchallanVirtualCourtActivity::class.java)
                        intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallan?.challanNo)
                        startActivity(intent)
                    } else if (selectedChallan?.statusTxt!!.isNotEmpty()) {
                        confirmPopUp(
                            this@PaymentSearchChallanDetails,
                            selectedChallan?.statusTxt,
                            0
                        )
                    }
                }

                1 -> {

                    val stateCd = selectedChallan!!.docNo.trim().substring(0, 2)
                    if (stateCd.equals("AP", true)) {
                        mobileNo = sessionManager.getMobileNo()
                        viewModel.getSendOtpResult(
                            this@PaymentSearchChallanDetails,
                            mobileNo,
                            sessionManager.getID()
                        )
                    } else {
                        if (selectedChallan!!.isContested) {
                            Log.e("Is Contested", selectedChallan!!.isContested.toString())
                            showContestedPaymentPopup()
                        } else {
                            //callGetEtransApiData()
                            var contested = "N"
                            if (selectedChallan?.isContested == true) {
                                contested = "Y"
                            }
                            functionToInitPayment(contested)
                        }
                    }
                    /*else {
                       val stateCd = selectedChallan!!.docNo.trim().substring(0, 2)
                       if (stateCd.equals("AP", true)) {
                           mobileNo = sessionManager.getMobileNo()
                           viewModel.getSendOtpResult(
                               this@PaymentSearchChallanDetails,
                               mobileNo,
                               sessionManager.getID()
                           )
                       } else {
                           val intent =
                               Intent(
                                   this@PaymentSearchChallanDetails,
                                   ChallanPaymentWebView::class.java
                               )
                           intent.putExtra(EchallanConstant.SELECTED_DATA, selectedChallan)
                           intent.putExtra(EchallanConstant.TYPE, inputType)
                           intent.putExtra(EchallanConstant.FROM_ACTIVITY, "challanPayment")
                           intent.putExtra(EchallanConstant.PAYMENTTYPE, EchallanConstant.PGI)
                           startActivity(intent)
                       }

                   }*/
                }

                0 -> {
                    if (selectedChallan?.paymentEligibility?.payment_gateway == 1) {
                        //callVerifyEtransPayment()
                        callNewVerifyPayment()
                    } else {
                        confirmPopUp(
                            this@PaymentSearchChallanDetails, langSession.getPrefsData(
                                EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_VERIFICATION,
                                getString(R.string.payment_verification_in_progress)
                            ), 1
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
    }


    private fun showContestedPaymentPopup() {
        val d = Dialog(this@PaymentSearchChallanDetails)
        d.setContentView(R.layout.echallan_contest_dialog)
        d.setCanceledOnTouchOutside(true)
        d.setCancelable(true)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.let {
            val width = ViewGroup.LayoutParams.MATCH_PARENT
            val height = ViewGroup.LayoutParams.MATCH_PARENT
            it.window?.setLayout(width, height)
        }
        val payNowLl: LinearLayout = d.findViewById(R.id.payNowLl)
        val contestLl: LinearLayout = d.findViewById(R.id.contestLl)

        payNowLl.setOnClickListener {
            d.dismiss()
            functionToInitPayment("N")
        }

        contestLl.setOnClickListener {
            d.dismiss()
            functionToInitPayment("Y")
        }
        d.show()
    }

    private fun callChallanPdfAPI() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getChallanPdfData(
                this@PaymentSearchChallanDetails,
                selectedChallan?.challanNo!!,
                "",
                "",
                selectedChallan!!.stateCd,
                selectedChallan!!.docNo,
                "62",
                chassisNo
            )
        } catch (e: Exception) {
            e.printStackTrace()
            binding.progressBar.visibility = View.GONE
        }
    }

    /*private fun callGetEtransApiData() {
        try {
            val userSession = UserSessionManager(this)
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getEtransPgiData(
                this@PaymentSearchChallanDetails,
                selectedChallan?.challanNo!!,
                userSession.getMobileNo()
            )
        } catch (e: Exception) {
            e.printStackTrace()
            binding.progressBar.visibility = View.GONE
        }
    }*/

    /*private fun callVerifyEtransPayment() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.verifyEtransPayment(
                this@PaymentSearchChallanDetails,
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
    }*/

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

        parivahan.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_DIALOG_MPARIVAHAN,
            getString(R.string.app_name)
        )
        txt_dialog.text = message

        close.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_OK_DIALOG_TEXT,
            getString(R.string.ok_txt)
        )

        close.setOnClickListener {
            d.dismiss()
            if (fromVerifyPayment == 1) {
                //callVerifyPayment()
                callNewVerifyPayment()

            }
        }


        d.show()
    }

    /*
        Call verify payment in Production
     */

    /*private fun callVerifyPayment() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.verifyPayment(
                this@PaymentSearchChallanDetails,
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
    }*/

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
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
            val intent = Intent(this, PaymentSearchChallan::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }

        d.show()
    }

    @SuppressLint("SetTextI18n")
    fun validate_otp(context: Context, mobile_no: String) {
        val d = Dialog(context)
        d.setContentView(R.layout.validateotp_echallan)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


        val ok_button: ImageView = d.findViewById(R.id.pop_up_close)
        val resendOtp: TextView = d.findViewById(R.id.resendOtp)
        val shownPin: ImageView = d.findViewById(R.id.showmpin)
        val submitOtp: TextView = d.findViewById(R.id.submitOtp)
        val enterOtp: EditText = d.findViewById(R.id.enterOtp)
        val time_text: TextView = d.findViewById(R.id.time_text)
        val txt_reset: TextView = d.findViewById(R.id.txt_reset)
        val disPlay_mobile: TextView = d.findViewById(R.id.disPlay_mobile)
        val update_mob: TextView = d.findViewById(R.id.update_mob)
        val note_text: TextView = d.findViewById(R.id.note_text)
        note_text.visibility = View.GONE
        update_mob.visibility = View.GONE
        val disPlay: TextView = d.findViewById(R.id.disPlay)
        val enter_otp_txt: TextView = d.findViewById(R.id.enter_otp_txt)

        update_mob.text = langSession.getPrefsData(
            LanguageConstants.update_Mobile_No,
            context.getString(R.string.update2)
        )
        note_text.text = langSession.getPrefsData(
            LanguageConstants.mobile_number_is_added,
            context.getString(R.string.mobile_correct_added)
        )

        disPlay.text = langSession.getPrefsData(
            LanguageConstants.OTP_VERIFICATION,
            getString(R.string.otp_verification)
        )
        submitOtp.text =
            langSession.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT, getString(R.string.submit))
        txt_reset.text =
            langSession.getPrefsData(LanguageConstants.BTN_RESET, getString(R.string.reset))
        resendOtp.text =
            langSession.getPrefsData(
                LanguageConstants.LABEL_RESEND_OTP,
                getString(R.string.resend_otp)
            )
        enterOtp.hint =
            langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                getString(R.string.enter_otp)
            )
        enter_otp_txt.text =
            langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                getString(R.string.enter_otp)
            )
        try {

            if (mobile_no.length == 10) {
                //disPlay_mobile.setText("OTP has been sent to your Mobile\n+91 - XXXXXX" + mobile_no.substring(6, 10))
                disPlay_mobile.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_OTP_MSG,
                    getString(R.string.echallan_otp_msg)
                ) + " " + MultiServiceConstants.n_XX + mobile_no.substring(6, 10)
            } else {
                //disPlay_mobile.text = "OTP has been sent to your Mobile"
                disPlay_mobile.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_OTP_MSG,
                    getString(R.string.echallan_otp_msg)
                )
            }

        } catch (e: Exception) {
            //disPlay_mobile.text = "OTP has been sent to your Mobile"
            disPlay_mobile.text = langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_ECHALLAN_OTP_MSG,
                getString(R.string.echallan_otp_msg)
            )

        }

        object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                Log.e("calling", "321")
                //time_text.text = "Time remaining : " + millisUntilFinished / 1000
                time_text.text = langSession.getPrefsData(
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

            viewModel.getOtpResend(this@PaymentSearchChallanDetails, recordId)

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    //time_text.text = "Time Remaining : " + millisUntilFinished / 1000
                    time_text.text = langSession.getPrefsData(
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
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP, getString(R.string.pls_enter_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (enterOtp.text!!.length < 6) {
                    //Toast.makeText(this, "Please enter the valid OTP", Toast.LENGTH_SHORT).show()
                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_VAL_OTP,
                            getString(R.string.pls_enter_valid_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    d.dismiss()
                    binding.progressBar.visibility = View.VISIBLE
                    viewModel.otpVerfication(
                        this@PaymentSearchChallanDetails,
                        enterOtp.text.toString(), recordId
                    )
                }

            } else {
                Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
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

        update_mob.setOnClickListener {
            d.dismiss()
            val intent = Intent(context, VahanUpdateMobiActivity::class.java)
            context.startActivity(intent)
        }
        d.show()
    }

    private fun popUpMsg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.setCanceledOnTouchOutside(false)
        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        val tv_title: TextView = d.findViewById(R.id.tv_title)

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }

        d.show()
    }

    private fun functionToInitPayment(contestValue: String) {
        try {
            val userSession = UserSessionManager(this)
            binding.progressBar.visibility = View.VISIBLE
            viewModel.initPayment(
                this@PaymentSearchChallanDetails,
                selectedChallan?.challanNo!!,
                userSession.getMobileNo(), contestValue
            )
        } catch (e: Exception) {
            e.printStackTrace()
            binding.progressBar.visibility = View.GONE
        }
    }

    private fun callNewVerifyPayment() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            var deptType = 0
            if (selectedChallan!!.trafficPolice == "Traffic") {
                deptType = 1
            }
            viewModel.newVerifyPayment(
                this@PaymentSearchChallanDetails,
                selectedChallan!!.challanNo,
                selectedChallan!!.stateCd,
                selectedChallan!!.docNo,
                selectedChallan!!.amount,
                selectedChallan!!.dptCd,
                deptType
            )
        } catch (e: Exception) {
            e.printStackTrace()
            binding.progressBar.visibility = View.GONE
        }
    }

}