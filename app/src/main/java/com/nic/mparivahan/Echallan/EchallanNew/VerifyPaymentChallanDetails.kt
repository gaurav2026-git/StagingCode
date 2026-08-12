package com.nic.mparivahan.Echallan.EchallanNew

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageChange.Companion.verifyPaymentChallan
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
import com.nic.mparivahan.databinding.ActivityPaymentChallanBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import io.github.glailton.expandabletextview.EXPAND_TYPE_LAYOUT

class VerifyPaymentChallanDetails : AppCompatActivity() {

    var selectedChallan: SearchChallanResultModel? = null
    private var paymentStatusValue: Int = 0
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

        /*
        New Verify Challan Combined dated 08-05
         */
        viewModel.newVerifyPaymentResponseModal.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE

            if (it.statusCode == "EVPAY001" && it.type == EchallanConstant.ETRANS_PGI) {
                val intent =
                    Intent(
                        this@VerifyPaymentChallanDetails,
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
                        this@VerifyPaymentChallanDetails,
                        NewChallanPaymentPgiWebView::class.java
                    )
                intent.putExtra(EchallanConstant.SELECTED_DATA, selectedChallan)
                intent.putExtra(EchallanConstant.TYPE, inputType)
                intent.putExtra(EchallanConstant.FROM_ACTIVITY, "challanPayment")
                intent.putExtra(EchallanConstant.PAYMENTTYPE, EchallanConstant.VAHAN_PGI)
                intent.putExtra(EchallanConstant.REQUEST_URL, it.pgi_url)
                startActivity(intent)
            } else {
                Toast.makeText(this@VerifyPaymentChallanDetails, it.statusDesc, Toast.LENGTH_SHORT)
                    .show()
            }
        }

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
                } else if (Utility.isNotNullEmpty(it.message)) {
                    Toast.makeText(this@VerifyPaymentChallanDetails, it.message, Toast.LENGTH_SHORT)
                        .show()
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
                if (Utility.isNotNullEmpty(it.message)) {
                    Toast.makeText(this@VerifyPaymentChallanDetails, it.message, Toast.LENGTH_SHORT)
                        .show()
                } else {
                    Toast.makeText(this@VerifyPaymentChallanDetails, it.reason, Toast.LENGTH_SHORT)
                        .show()
                }

            }
        }

        viewModel.error.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE
        }

    }

    private fun setValue(selectedChallan: SearchChallanResultModel?) {
        Log.e("Challan Verify", selectedChallan.toString())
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
        Log.e("Till date", "true")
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

                0 -> {
                    if (selectedChallan?.paymentEligibility?.payment_gateway == 1) {
                        //callVerifyEtransPayment()
                        callNewVerifyPayment()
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

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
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
                //callVerifyPayment()
                callNewVerifyPayment()
            }
        }


        d.show()
    }

    /*private fun callVerifyPayment() {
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
    }*/

    private fun callNewVerifyPayment() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            var deptType = 0
            if (selectedChallan!!.trafficPolice == "Traffic") {
                deptType = 1
            }
            viewModel.newVerifyPayment(
                this@VerifyPaymentChallanDetails,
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