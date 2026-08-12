package com.nic.mparivahan.DPTNotice

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityVerifyNoticePaymentResponseBinding

class VerifyNoticePaymentResponseScreen : AppCompatActivity() {

    private lateinit var binding: ActivityVerifyNoticePaymentResponseBinding
    var challanNoValue: String = ""
    var vehicleNoValue: String = ""
    var transactionIdValue: String = ""
    var transactionStatusValue: String = ""
    var receiptUrlValue: String = ""
    var amountValue: String = ""
    var paymentDate: String = ""
    var receiptNo: String = ""
    var serviceName: String = ""

    lateinit var langSession: LanguageKeySession
    lateinit var session: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVerifyNoticePaymentResponseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        langSession = LanguageKeySession(this)
        challanNoValue = intent.getStringExtra(EchallanConstant.CHALLAN_NO)!!
        vehicleNoValue = intent.getStringExtra(EchallanConstant.VEHICLE_NO)!!
        transactionIdValue = intent.getStringExtra(EchallanConstant.TRANSACTION_ID)!!
        transactionStatusValue = intent.getStringExtra(EchallanConstant.STATUS)!!
        receiptUrlValue = intent.getStringExtra(EchallanConstant.CHALLAN_PDF_URL)!!
        amountValue = intent.getStringExtra(EchallanConstant.AMOUNT)!!
        serviceName = intent.getStringExtra(EchallanConstant.SERV_NAME)!!

        if (intent.hasExtra(EchallanConstant.PAYMENTDATE))
            paymentDate = intent.getStringExtra(EchallanConstant.PAYMENTDATE)!!

        if (intent.hasExtra(EchallanConstant.RECEIPTNO))
            receiptNo = intent.getStringExtra(EchallanConstant.RECEIPTNO)!!

        initUI()
    }

    private fun initUI() {
        binding.holder.mvvmBack.setOnClickListener {
            onBackPressed()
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
                binding.transactionStatusTv.setTextColor(
                    ContextCompat.getColor(
                        this,
                        R.color.green_new
                    )
                )
                binding.buttonTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PRINT_RECEIPT,
                    getString(R.string.print_receipt)
                )
            } else if (transactionStatusValue.equals(EchallanConstant.PENDING, true)) {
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
            } else if (transactionStatusValue.equals(EchallanConstant.FAILED, true)) {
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
                        Intent(this@VerifyNoticePaymentResponseScreen, DownloadNoticeActivity::class.java)
                    intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, receiptUrlValue)
                    intent.putExtra(EchallanConstant.CHALLAN_NO, challanNoValue)
                    intent.putExtra(EchallanConstant.FROM_ACTIVITY, "byPassPayment")
                    startActivity(intent)
                }
            } else {
                val intent1 = Intent(this@VerifyNoticePaymentResponseScreen, NoticeSearch::class.java)
                intent1.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                intent1.putExtra(EchallanConstant.SERV_NAME, serviceName)
                startActivity(intent1)
                finish()
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val intent1 = Intent(this@VerifyNoticePaymentResponseScreen, NoticeSearch::class.java)
        intent1.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        intent1.putExtra(EchallanConstant.SERV_NAME, serviceName)
        startActivity(intent1)
        finish()
    }
}