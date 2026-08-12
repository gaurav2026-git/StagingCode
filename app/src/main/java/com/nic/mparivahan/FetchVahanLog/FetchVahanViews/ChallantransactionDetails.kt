package com.nic.mparivahan.FetchVahanLog.FetchVahanViews

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageChange.Companion.challanTransactions
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.databinding.ActivityChallanTransactionBinding

class ChallantransactionDetails : AppCompatActivity() {


    lateinit var binding: ActivityChallanTransactionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_challan_transaction)
        binding = ActivityChallanTransactionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        challanTransactions(this@ChallantransactionDetails, binding)


        init()
    }

    fun init() {

        binding.include3.backIcon.setOnClickListener {

            finish()
        }

        val extras = getIntent().extras
        if (extras != null) {
            val challan_no = extras.getString("echlogchallannumber")
            val doc_no = extras.getString("echlogDocNumber")
            val state_code = extras.getString("echlogStateCd")
            val challan_date = extras.getString("echlogChallanDate")
            val challan_amount = extras.getString("challanAmt")
            val challanStatus = extras.getString("echlogChallanStatus")
            val paymentdate = extras.getString("echlogPaymentDate")
            val echlogTransId = extras.getString("echlogTransId")
            val echlogReceiptNo = extras.getString("echlogReceiptNo")
            val doctype = extras.getString("doctype")

            binding.challanNumber.text = challan_no
            binding.applicationDate.text = challan_date
            binding.amount.text = challan_amount
            binding.status.text = challanStatus
            binding.state.text = VContant.createStateList(state_code.toString())
            binding.transationId.text = echlogTransId
            binding.receiptNo.text = echlogReceiptNo
            binding.paymentDate.text = paymentdate


            if (DashUtils.is_Null(echlogTransId) || echlogTransId.equals("NA")) {
                binding.challanTransationLinear.visibility = View.GONE
            }
            if (DashUtils.is_Null(echlogReceiptNo) || echlogReceiptNo.equals("NA")) {
                binding.challanReceiptLinear.visibility = View.GONE
            }
            if (DashUtils.is_Null(paymentdate) || paymentdate.equals("NA")) {
                binding.challanPaymentdateLinear.visibility = View.GONE
            }

            if (DashUtils.is_Null(challan_amount) || challan_amount.equals("NA")) {
                binding.challanAmountLinear.visibility = View.GONE
            }

            if (doctype.equals("RC")) {
                binding.drivingLinear.visibility = View.GONE
                binding.drivinglicNo.text = doc_no
            }
            if (doctype.equals("DL")) {
                binding.vehicleLinear.visibility = View.GONE
                binding.vehicleno.text = doc_no
            }

            if (!DashUtils.is_Null(doc_no)) {
                if (doc_no.toString().length > 11) {

                    binding.vehicleLinear.visibility = View.GONE
                    binding.drivinglicNo.text = doc_no
                } else {
                    binding.drivingLinear.visibility = View.GONE
                    binding.vehicleno.text = doc_no

                }

            }

        }
    }

}