package com.nic.mparivahan.FetchVahanLog.FetchVahanViews

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.ActivityDlTransactionBinding

class DrivingLicenceTransactionDetails : AppCompatActivity() {

    lateinit var mvvm_back: ImageView

    lateinit var applicationNo: TextView
    lateinit var applicationDate: TextView
    lateinit var receiptno: TextView
    lateinit var receiptdate: TextView
    lateinit var tv_receiptdate: TextView
    lateinit var amount: TextView
    lateinit var tv_receiptno: TextView
    lateinit var tv_transactionname: TextView
    lateinit var transactionname: TextView
    lateinit var drivinglic_no: TextView

    //lateinit var tv_receiptdate: TextView
    lateinit var tv_amount: TextView

    private lateinit var binding: ActivityDlTransactionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dl_transaction)



        binding = ActivityDlTransactionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LanguageChange.sarathiTransactions(this@DrivingLicenceTransactionDetails, binding)

        init()

    }

    fun init()
    {
        applicationNo = findViewById(R.id.applicationNo)
        applicationDate = findViewById(R.id.applicationDate)
        receiptno = findViewById(R.id.receiptno)
        tv_receiptno = findViewById(R.id.tv_receiptno)
        receiptdate = findViewById(R.id.receiptdate)

        amount = findViewById(R.id.amount)
        transactionname = findViewById(R.id.transactionname)
        tv_transactionname = findViewById(R.id.tv_transactionname)
        drivinglic_no= findViewById(R.id.drivinglic_no)
        mvvm_back = findViewById(R.id.back_icon)

        tv_receiptdate= findViewById(R.id.tv_receiptdate)
        tv_amount= findViewById(R.id.tv_amount)

        mvvm_back.setOnClickListener {
            finish()
        }
        val extras = getIntent().extras
        if (extras != null) {

            applicationNo.text = extras.getString("ApplicationNo")
            applicationDate.text = extras.getString("ApplicationDate")

            if(!DashUtils.is_Null(extras.getString("ReceiptNo")))
            {
                receiptno.text = extras.getString("ReceiptNo")

            }
            else
            {
                receiptno.visibility = View.GONE
                tv_receiptno.visibility = View.GONE
            }

/*            if(!DashUtils.is_Null(extras.getString("ReceiptDate")))
            {
                receiptdate.text = extras.getString("ReceiptDate")
            }
            else
            {
                receiptdate.visibility = View.GONE
                tv_receiptdate.visibility = View.GONE
            }*/

            if(!DashUtils.is_Null(extras.getString("TransactionName")))
            {
                transactionname.text = extras.getString("TransactionName")
            }
            else
            {
                transactionname.visibility = View.GONE
                tv_transactionname.visibility = View.GONE
            }
            amount.text = extras.getString("Amount")
            drivinglic_no.text= extras.getString("sarlogDlNumber")

            if(extras.getString("sarlogFeeDate").isNullOrEmpty()||extras.getString("sarlogFeeDate").equals("NA")){
                tv_receiptdate.visibility = View.GONE
                receiptdate.visibility = View.GONE
            }else{
                tv_receiptdate.visibility = View.VISIBLE
                receiptdate.visibility = View.VISIBLE
                receiptdate.text = extras.getString("sarlogFeeDate")
            }


            if(extras.getString("Amount").isNullOrEmpty() ||
                    extras.getString("Amount").equals("NA",ignoreCase = true)){
                tv_amount.visibility = View.GONE
                amount.visibility = View.GONE
            }else{
                tv_amount.visibility = View.VISIBLE
                amount.visibility = View.VISIBLE
                amount.text = extras.getString("Amount")
            }

        }
    }


}