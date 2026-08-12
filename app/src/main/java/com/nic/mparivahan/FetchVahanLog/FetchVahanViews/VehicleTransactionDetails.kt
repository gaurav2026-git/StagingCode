package com.nic.mparivahan.FetchVahanLog.FetchVahanViews

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanTransactions
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.ActivityVehicleTranscationBinding
import com.nic.mparivahan.databinding.NewMyDocActivityBinding

class VehicleTransactionDetails : AppCompatActivity() {
    lateinit var mvvm_back: ImageView

    lateinit var vehicleno: TextView
    lateinit var applicationNo: TextView
    lateinit var applicationDate: TextView

    lateinit var tv_receiptno: TextView
    lateinit var receiptno: TextView
    lateinit var receiptdate: TextView
    lateinit var amount: TextView
    lateinit var tv_amount: TextView
    lateinit var transactionname: TextView
    lateinit var tv_receiptdate: TextView

    private lateinit var binding: ActivityVehicleTranscationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vehicle_transcation)
        binding = ActivityVehicleTranscationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahanTransactions(this@VehicleTransactionDetails, binding)

        init()
    }

    fun init()
    {
        vehicleno = findViewById(R.id.vehicleno)
        applicationNo = findViewById(R.id.applicationNo)
        applicationDate = findViewById(R.id.applicationDate)
        tv_receiptno = findViewById(R.id.tv_receiptno)
        receiptno = findViewById(R.id.receiptno)
        receiptdate = findViewById(R.id.receiptdate)
        tv_receiptdate = findViewById(R.id.tv_receiptdate)
        amount = findViewById(R.id.amount)
        tv_amount = findViewById(R.id.tv_amount)
        transactionname = findViewById(R.id.transactionname)
        mvvm_back = findViewById(R.id.back_icon)
        mvvm_back.setOnClickListener {
            finish()
        }
        val extras = getIntent().extras
        if (extras != null) {
            vehicleno.text = extras.getString("vehicleno")
            applicationNo.text = extras.getString("ApplicationNo")
            applicationDate.text = extras.getString("ApplicationDate")
          //  receiptdate.text = extras.getString("ReceiptDate")
            transactionname.text = extras.getString("TransactionName")
           // amount.text = extras.getString("Amount")


            if(!DashUtils.is_Null(extras.getString("ReceiptNo")))
            {
                receiptno.text = extras.getString("ReceiptNo")

            }
            else
            {
                receiptno.visibility = View.GONE
                tv_receiptno.visibility =View.GONE

            }

            if(!DashUtils.is_Null(extras.getString("ReceiptDate")))
            {
                receiptdate.text = extras.getString("ReceiptDate")

            }
            else
            {
                receiptdate.visibility = View.GONE
                tv_receiptdate.visibility =View.GONE

            }

            if(!DashUtils.is_Null(extras.getString("Amount")))
            {
                amount.text = extras.getString("Amount")

            }
            else
            {
                amount.visibility = View.GONE
                tv_amount.visibility =View.GONE

            }





        }
    }

}