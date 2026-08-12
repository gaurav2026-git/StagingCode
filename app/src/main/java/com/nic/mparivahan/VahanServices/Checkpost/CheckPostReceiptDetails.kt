package com.nic.mparivahan.Checkpost

import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import com.nic.mparivahan.Checkpost.CheckPostModel.CheckPostReceiptDetailNewItem
import com.nic.mparivahan.Conts.LanguageChange.Companion.checkpost_receipt_details

import com.nic.mparivahan.databinding.ActivityCheckPostReceiptDetailsBinding
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*

class CheckPostReceiptDetails : AppCompatActivity() {


    lateinit var binding: ActivityCheckPostReceiptDetailsBinding
    private var inputType: String = ""
    var selectedCheckPostData: CheckPostReceiptDetailNewItem? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckPostReceiptDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //LanguageChange.challanTransactions(this@C, binding)
        selectedCheckPostData = intent.getParcelableExtra("selectedData")
        inputType = intent.getStringExtra("inputType")!!
        checkpost_receipt_details(this,binding)
        init()
    }

    fun init() {

        binding.include3.backIcon.setOnClickListener {

            finish()
        }

        val outputFormat: DateFormat = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            SimpleDateFormat("dd/MM/YYYY", Locale.US)
        } else {
            TODO("VERSION.SDK_INT < N")
        }
        val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US)

        val paymentDate= selectedCheckPostData?.paymentDate!!.replace(" ","T")
        val date: Date = inputFormat.parse(paymentDate)
        val OutpaymentDate: String = outputFormat.format(date)

        val taxFrom= selectedCheckPostData?.taxFrom!!.replace(" ","T")
        val datetaxfrom: Date = inputFormat.parse(taxFrom)
        val OutTaFrom: String = outputFormat.format(datetaxfrom)

        val taxUpto= selectedCheckPostData?.paymentDate!!.replace(" ","T")
        val datetaxUpto: Date = inputFormat.parse(taxUpto)
        val OutTaUpto: String = outputFormat.format(datetaxUpto)




        binding.ownerName.text = selectedCheckPostData?.ownerName
            binding.vehicleNumber.text = selectedCheckPostData?.regnNo
            binding.receiptNo.text = selectedCheckPostData?.rcptNo
            binding.paymentDate.text=OutpaymentDate
            binding.vehicleClass.text = selectedCheckPostData?.vehicleClass
            binding.vehcielType.text = selectedCheckPostData?.vehicleType
            binding.chasisNo.text = selectedCheckPostData?.chassisNo
            binding.taxFrom.text=OutTaFrom
            binding.taxUpto.text=OutTaUpto

            binding.amount.text = selectedCheckPostData?.amount.toString()
            binding.taxMode.text = selectedCheckPostData?.taxMode.toString()
            binding.paymentMode.text=selectedCheckPostData?.paymentMode
            binding.paymentStatus.text = selectedCheckPostData?.paymentStatus


        }

        }

