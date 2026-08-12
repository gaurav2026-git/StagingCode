package com.nic.mparivahan.Echallan.EchallanNew

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageChange.Companion.responsePayment
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.Model.AfterPaymentResponseModal
import com.nic.mparivahan.Echallan.EchallanNew.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanRepository
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewFactory
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ChallanDemoResponsePaymentNewBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import java.text.SimpleDateFormat
import java.util.Locale

class NewPaymentResponseActivity : AppCompatActivity() {

    private lateinit var binding: ChallanDemoResponsePaymentNewBinding
    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel
    lateinit var pDialog: ProgressDialog
    private var encString = ""
    private var paymentType: String = ""
    private var fromActivity: String = ""
    private var stateCd: String = ""
    private var deptTypeValue: String = ""
    lateinit var langSession: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ChallanDemoResponsePaymentNewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        responsePayment(this, binding)
        langSession = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        retrofitService = SearchChallanService.getInstanceForEchallan(this)
        if (intent !== null) {
            if (intent.hasExtra(EchallanConstant.AFTER_PAYMENT_STRING)) {
                encString = intent.getStringExtra(EchallanConstant.AFTER_PAYMENT_STRING)!!
            }
            if (intent.hasExtra(EchallanConstant.PAYMENTTYPE))
                paymentType = intent.getStringExtra(EchallanConstant.PAYMENTTYPE)!!

            if (intent.hasExtra(EchallanConstant.FROM_ACTIVITY))
                fromActivity = intent.getStringExtra(EchallanConstant.FROM_ACTIVITY)!!

            if (intent.hasExtra(EchallanConstant.STATECD))
                stateCd = intent.getStringExtra(EchallanConstant.STATECD)!!

            if (intent.hasExtra(EchallanConstant.DTPCD))
                deptTypeValue = intent.getStringExtra(EchallanConstant.DTPCD)!!
        }
        initUI()

        viewModel.afterPaymentResponseModal.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            if (it.statusCode == "EPAY204" || it.statusCode == "EPAY001") {
                setData(it)
            } else {
                popUpMsg(it.statusDesc)
            }
        }

        viewModel.error.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            popUpMsg(
                langSession.getPrefsData(
                    LanguageConstants.LABEL_WENT_WRONG,
                    getString(R.string.something_please_try_after_some_time)
                )!!
            )
        }
    }

    private fun initUI() {
        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        )[EchallanViewModel::class.java]

        callAfterPaymentApi()

        binding.buttonTv.setOnClickListener {
            if (Utility.isNotNullEmpty(fromActivity) && fromActivity == "verifyPayment") {
                val intent1 =
                    Intent(this@NewPaymentResponseActivity, VerifyPaymentChallan::class.java)
                intent1.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                startActivity(intent1)
                finish()
            } else {
                val intent1 =
                    Intent(this@NewPaymentResponseActivity, PaymentSearchChallan::class.java)
                intent1.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                startActivity(intent1)
                finish()
            }
        }

        binding.reprintReceiptBtn.setOnClickListener {
            /*val intent =
                Intent(this@NewPaymentResponseActivity, PrintChallanWebView::class.java)
            intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, receiptUrlValue)
            intent.putExtra(EchallanConstant.CHALLAN_RECEIPT_URL, "")
            intent.putExtra(EchallanConstant.CHALLAN_NO, challanNoValue)
            intent.putExtra(EchallanConstant.FROM_ACTIVITY, "byPassPayment")
            startActivity(intent)*/
        }
    }

    @SuppressLint("SimpleDateFormat", "SetTextI18n")
    private fun setData(it: AfterPaymentResponseModal?) {
        if (it?.paymentStatus!!.isNotEmpty()) {
            if (it.paymentStatus.equals(
                    EchallanConstant.CASH,
                    true
                ) || it.paymentStatus.equals(
                    EchallanConstant.SUCCESS,
                    true
                ) || it.paymentStatus.equals("success", true)
            ) {
                binding.paymentResponseIv.setImageResource(R.drawable.verified)
                binding.transactionStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.TITEL_CHALLAN_TRANS_SUCCESS,
                    getString(R.string.transaction_success)
                )
                binding.transactionStatusTv.setTextColor(
                    ContextCompat.getColor(
                        this,
                        R.color.green_new
                    )
                )
                binding.buttonTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.BTN_GO_BACK,
                    "Home"
                )
                binding.reprintReceiptBtn.visibility = View.VISIBLE
            } else if (it.paymentStatus.equals(
                    EchallanConstant.PENDING,
                    true
                ) || it.paymentStatus.equals("pending", true)
            ) {
                binding.paymentResponseIv.setImageResource(R.drawable.new_pending)
                binding.transactionStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.TITEL_CHALLAN_TRANS_PENDING,
                    getString(R.string.transaction_pending)
                )
                binding.transactionStatusTv.setTextColor(
                    ContextCompat.getColor(
                        this,
                        R.color.blue_new
                    )
                )
                binding.buttonTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.BTN_GO_BACK,
                    "Go Back"
                )
            } else if (it.paymentStatus.equals(
                    EchallanConstant.FAILED,
                    true
                ) || it.paymentStatus.equals("failed", true)
            ) {
                binding.paymentResponseIv.setImageResource(R.drawable.payment_failed)
                binding.transactionStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.TITEL_CHALLAN_TRANS_FAILED,
                    getString(R.string.transaction_failed)
                )
                binding.transactionStatusTv.setTextColor(
                    ContextCompat.getColor(
                        this,
                        R.color.red_new
                    )
                )
                binding.buttonTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.BTN_TRY_AGAIN,
                    getString(R.string.payment_try_again)
                )
            }
        }

        if (Utility.isNotNullEmpty(it.challanNo))
            binding.challanNoValueTv.text = it.challanNo
        else
            binding.challanNoValueTv.text = ""

        if (Utility.isNotNullEmpty(it.regnNo))
            binding.vehcileNoValueTv.text = it.regnNo
        else
            binding.vehcileNoValueTv.text = ""

        if (Utility.isNotNullEmpty(it.amount))
            binding.amountValueTv.text = it.amount
        else
            binding.amountValueTv.text = ""

        if (Utility.isNotNullEmpty(it.transId))
            binding.transactionIdTv.text = it.transId
        else
            binding.transactionIdTv.text = ""

        if (Utility.isNotNullEmpty(it.paymentId))
            binding.paymentIdValueTv.text = it.paymentId
        else
            binding.paymentIdValueTv.text = ""

        var inputFormattedPaymentDate: String? = ""
        try {
            if (Utility.isNotNullEmpty(it.paymentDt)) {
                val inputFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault())
                val outputFormat = SimpleDateFormat("yyyy-MM-dd hh:mm:ss", Locale.getDefault())

                inputFormattedPaymentDate = if (it.paymentDt != "") {
                    val inputPaymentDate = inputFormat.parse(it.paymentDt)
                    inputPaymentDate?.let { outputFormat.format(it) }
                } else {
                    ""
                }
            }
        } catch (err: Exception) {
            err.printStackTrace()
        }
        if (Utility.isNotNullEmpty(inputFormattedPaymentDate))
            binding.paymentDateValueTv.text = inputFormattedPaymentDate
        else
            binding.paymentDateValueTv.text = ""

        if (Utility.isNotNullEmpty(it.paymentStatus))
            binding.statusValueTv.text = it.paymentStatus
        else
            binding.statusValueTv.text = ""

        if (Utility.isNotNullEmpty(it.paymentStatus)) {
            if (it.paymentStatus.equals("pending", true)) {
                binding.reasonValueTv.text = "Awaiting Bank Confirmation"
            } else if (it.paymentStatus.equals("failed", true)) {
                binding.reasonValueTv.text = "Failed"
            } else if (it.paymentStatus.equals("success", true)) {
                binding.reasonRl.visibility = View.GONE
                binding.bankRefRl.visibility = View.VISIBLE
                if (Utility.isNotNullEmpty(it.bankRefNo)) {
                    binding.bankRefValueTv.text = it.bankRefNo
                } else {
                    binding.bankRefValueTv.text = ""
                }
            }

        } else {
            binding.reasonValueTv.text = ""
        }
    }

    private fun callAfterPaymentApi() {
        try {
            pDialog.show()
            var deptType = 0
            if (deptTypeValue == "Traffic") {
                deptType = 1
            }
            viewModel.newAfterPayment(
                this@NewPaymentResponseActivity,
                stateCd,
                deptType,
                paymentType,
                encString
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val intent1 = Intent(this@NewPaymentResponseActivity, PaymentSearchChallan::class.java)
        intent1.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent1)
        finish()
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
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

}