package com.nic.mparivahan.Echallan.EchallanNew

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageChange.Companion.responsePayment
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.echallanLog.SaveLog
import com.nic.mparivahan.Echallan.EchallanNew.echallanLog.UpdateLog
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ChallanDemoResponsePaymentBinding
import com.nic.mparivahan.databinding.ChallanDemoResponsePaymentNewBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import java.text.SimpleDateFormat
import java.util.*


class ResponsePaymentActivity : AppCompatActivity() {

    var challanNoValue: String = ""
    var vehicleNoValue: String = ""
    var transactionIdValue: String = ""
    var transactionStatusValue: String = ""
    var receiptUrlValue: String = ""
    var amountValue: String = ""
    var paymentDate: String = ""
    var receiptNo: String = ""
    var deptCd: String = ""
    var rtoCd: String = ""
    var challanDate: String = ""
    var stateCd: String = ""
    var inputType: String = ""
    lateinit var langSession: LanguageKeySession

    private var fromActivity: String = ""

    private lateinit var binding: ChallanDemoResponsePaymentNewBinding
    lateinit var session: LanguageKeySession
    private var paymentType: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ChallanDemoResponsePaymentNewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        responsePayment(this, binding)
        langSession = LanguageKeySession(this)
        challanNoValue = intent.getStringExtra(EchallanConstant.CHALLAN_NO)!!
        vehicleNoValue = intent.getStringExtra(EchallanConstant.VEHICLE_NO)!!
        transactionIdValue = intent.getStringExtra(EchallanConstant.TRANSACTION_ID)!!
        transactionStatusValue = intent.getStringExtra(EchallanConstant.STATUS)!!
        receiptUrlValue = intent.getStringExtra(EchallanConstant.CHALLAN_PDF_URL)!!
        amountValue = intent.getStringExtra(EchallanConstant.AMOUNT)!!
        if (intent.hasExtra(EchallanConstant.PAYMENTDATE))
            paymentDate = intent.getStringExtra(EchallanConstant.PAYMENTDATE)!!

        if (intent.hasExtra(EchallanConstant.RECEIPTNO))
            receiptNo = intent.getStringExtra(EchallanConstant.RECEIPTNO)!!

        if (intent.hasExtra(EchallanConstant.DTPCD))
            deptCd = intent.getStringExtra(EchallanConstant.DTPCD)!!

        if (intent.hasExtra(EchallanConstant.RTOCD))
            rtoCd = intent.getStringExtra(EchallanConstant.RTOCD)!!

        if (intent.hasExtra(EchallanConstant.CHALLANDATE))
            challanDate = intent.getStringExtra(EchallanConstant.CHALLANDATE)!!

        if (intent.hasExtra(EchallanConstant.STATECD))
            stateCd = intent.getStringExtra(EchallanConstant.STATECD)!!

        if (intent.hasExtra(EchallanConstant.SEARCHTYPE))
            inputType = intent.getStringExtra(EchallanConstant.SEARCHTYPE)!!

        if (intent.hasExtra(EchallanConstant.PAYMENTTYPE))
            paymentType = intent.getStringExtra(EchallanConstant.PAYMENTTYPE)!!

        if (intent.hasExtra(EchallanConstant.FROM_ACTIVITY))
            fromActivity = intent.getStringExtra(EchallanConstant.FROM_ACTIVITY)!!

        initUI()
    }

    @SuppressLint("SimpleDateFormat", "SetTextI18n")
    private fun initUI() {

        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        var inputFormattedPaymentDate: String? = ""
        try {
            if (Utility.isNotNullEmpty(paymentDate)) {
                if (paymentType == EchallanConstant.ETRANS_PGI) {
                    val inputFormat = SimpleDateFormat("yyyy-MM-dd hh:mm:ss")
                    val outputFormat = SimpleDateFormat("yyyy-MM-dd")

                    inputFormattedPaymentDate = if (paymentDate != "") {
                        val inputPaymentDate = inputFormat.parse(paymentDate)
                        inputPaymentDate?.let { outputFormat.format(it) }
                    } else {
                        ""
                    }
                } else {
                    val inputFormat = SimpleDateFormat("dd-MM-yyyy hh:mm:ssaa")
                    val outputFormat = SimpleDateFormat("yyyy-MM-dd")

                    inputFormattedPaymentDate = if (paymentDate != "") {
                        val inputPaymentDate = inputFormat.parse(paymentDate)
                        inputPaymentDate?.let { outputFormat.format(it) }
                    } else {
                        ""
                    }
                }
            }
        } catch (err: Exception) {
            err.printStackTrace()
        }

        if (transactionStatusValue.isNotEmpty()) {
            if (transactionStatusValue.equals(
                    EchallanConstant.CASH,
                    true
                ) || transactionStatusValue.equals(EchallanConstant.SUCCESS, true)
            ) {
                binding.paymentResponseIv.setImageResource(R.drawable.verified)
                binding.transactionStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.TITEL_CHALLAN_TRANS_SUCCESS,
                    getString(R.string.transaction_success)
                )
                binding.transactionStatusTv.setTextColor(ContextCompat.getColor(this, R.color.green_new))
                if (Utility.isNotNullEmpty(receiptUrlValue)) {
                    binding.buttonTv.text = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_PRINT_RECEIPT,
                        getString(R.string.print_receipt)
                    )
                }else {
                    binding.buttonTv.text = langSession.getPrefsData(
                        EchallanLanguageConstants.BTN_GO_BACK,
                        "Go Back"
                    )
                }
                try {
                    callSaveLogApi(EchallanConstant.DISPOSED)
                    UpdateLog.updateLog(
                        this,
                        transactionStatusValue,
                        inputFormattedPaymentDate!!,
                        receiptNo,
                        transactionIdValue,
                        challanNoValue,
                        amountValue.toDouble()
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                ///binding.transactionStatusTv.text = session.getPrefsData(LanguageKey.title_challan_trans_success, "Transaction Success")
            } else if (transactionStatusValue.equals(EchallanConstant.PENDING, true)) {
                binding.paymentResponseIv.setImageResource(R.drawable.new_pending)
                binding.transactionStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.TITEL_CHALLAN_TRANS_PENDING,
                    getString(R.string.transaction_pending)
                )
                binding.transactionStatusTv.setTextColor(ContextCompat.getColor(this, R.color.blue_new))
                binding.buttonTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.BTN_GO_BACK,
                    "Go Back"
                )
                /*try {
                    UpdateLog.updateLog(this, transactionStatusValue, inputFormattedPaymentDate!!.time, "", transactionIdValue, challanNoValue, amountValue)
                }catch (e: Exception){
                    e.printStackTrace()
                }*/
                ///binding.transactionStatusTv.text = session.getPrefsData(LanguageKey.title_challan_trans_pending, "Transaction Pending")
            } else if (transactionStatusValue.equals(EchallanConstant.FAILED, true)) {
                binding.paymentResponseIv.setImageResource(R.drawable.payment_failed)
                binding.transactionStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.TITEL_CHALLAN_TRANS_FAILED,
                    getString(R.string.transaction_failed)
                )
                binding.transactionStatusTv.setTextColor(ContextCompat.getColor(this, R.color.red_new))
                binding.buttonTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.BTN_TRY_AGAIN,
                    getString(R.string.payment_try_again)
                )
                ////binding.transactionStatusTv.text = session.getPrefsData(LanguageKey.title_challan_trans_failed, "Transaction Failed")
                /*try {
                    UpdateLog.updateLog(this, transactionStatusValue, inputFormattedPaymentDate!!.time, "", transactionIdValue, challanNoValue, amountValue)
                }catch (e: Exception){
                    e.printStackTrace()
                }*/
            }
        }

        if (challanNoValue.isNotEmpty())
            binding.challanNoValueTv.text = challanNoValue
        else
            binding.challanNoValueTv.text = ""

        if (vehicleNoValue.isNotEmpty())
            binding.vehcileNoValueTv.text = vehicleNoValue
        else
            binding.vehcileNoValueTv.text = ""

        if (amountValue.isNotEmpty())
            binding.amountValueTv.text = amountValue
        else
            binding.amountValueTv.text = ""

        binding.buttonTv.setOnClickListener {
            if (transactionStatusValue == EchallanConstant.CASH || transactionStatusValue == EchallanConstant.SUCCESS) {
                if (receiptUrlValue.isNotEmpty()) {
                    val intent =
                        Intent(this@ResponsePaymentActivity, PrintChallanWebView::class.java)
                    intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, receiptUrlValue)
                    intent.putExtra(EchallanConstant.CHALLAN_RECEIPT_URL, "")
                    intent.putExtra(EchallanConstant.CHALLAN_NO, challanNoValue)
                    intent.putExtra(EchallanConstant.FROM_ACTIVITY, "byPassPayment")
                    startActivity(intent)
                } else {
                    if (Utility.isNotNullEmpty(fromActivity) && fromActivity == "verifyPayment") {
                        val intent1 =
                            Intent(this@ResponsePaymentActivity, VerifyPaymentChallan::class.java)
                        intent1.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                        startActivity(intent1)
                        finish()
                    } else {
                        val intent1 =
                            Intent(this@ResponsePaymentActivity, PaymentSearchChallan::class.java)
                        intent1.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                        startActivity(intent1)
                        finish()
                    }
                }
            } else {
                if (Utility.isNotNullEmpty(fromActivity) && fromActivity == "verifyPayment") {
                    val intent1 =
                        Intent(this@ResponsePaymentActivity, VerifyPaymentChallan::class.java)
                    intent1.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent1)
                    finish()
                } else {
                    val intent1 =
                        Intent(this@ResponsePaymentActivity, PaymentSearchChallan::class.java)
                    intent1.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent1)
                    finish()
                }
            }
        }

    }

    @SuppressLint("SimpleDateFormat")
    private fun callSaveLogApi(transactionStatusValue: String) {
        try {
            if (Utility.isNotNullEmpty(challanNoValue)) {
                val inputFormat = if (paymentType == "eTrans") {
                    SimpleDateFormat("yyyy-MM-dd hh:mm:ss")
                } else {
                    SimpleDateFormat("dd-MM-yyyy hh:mm:ssaa")
                }
                val challanDateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                val outputFormat = SimpleDateFormat("yyyy-MM-dd")
                //Log.v("Challan Date", challanDate)
                val inputFormattedDate = challanDateFormat.parse(challanDate) as Date
                val challanTimeAfterFormat = outputFormat.format(inputFormattedDate)

                val inputFormattedPaymentDate: String? = if (paymentDate != "") {
                    inputFormat.parse(paymentDate)?.let { outputFormat.format(it) }
                } else {
                    ""
                }

                val inputTypeValue: String = if (inputType.equals("Challan", true)) {
                    "CH"
                } else {
                    inputType
                }

                val number: String = amountValue
                if (Utility.isNotNullEmpty(inputFormattedPaymentDate)) {
                    //Log.v("Payment Date", inputFormattedPaymentDate!!)
                    SaveLog.saveEchallanLog(
                        this,
                        challanTimeAfterFormat,
                        deptCd.toInt(),
                        vehicleNoValue,
                        inputFormattedPaymentDate!!,
                        rtoCd.toInt(),
                        stateCd,
                        transactionIdValue,
                        challanNoValue,
                        transactionStatusValue,
                        inputTypeValue,
                        "",
                        number.toDouble()
                    )
                } else {
                    SaveLog.saveEchallanLog(
                        this,
                        challanTimeAfterFormat,
                        deptCd.toInt(),
                        vehicleNoValue,
                        "",
                        rtoCd.toInt(),
                        stateCd,
                        transactionIdValue,
                        challanNoValue,
                        transactionStatusValue,
                        inputTypeValue,
                        "",
                        number.toDouble()
                    )
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val intent1 = Intent(this@ResponsePaymentActivity, PaymentSearchChallan::class.java)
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

}