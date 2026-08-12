package com.nic.mparivahan.VahanServices.FancyServices

import android.os.Build
import android.os.Bundle
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageChange.Companion.allocate_status_detail
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityAllocateStatusDetailsBinding
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*

class AllocateStatusDetails : AppCompatActivity() {
    lateinit var binding: ActivityAllocateStatusDetailsBinding
    lateinit var languageSession: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAllocateStatusDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageSession = LanguageKeySession(this)

        binding.include3.serviceLabel.text="Allocate Status Details"
        allocate_status_detail(this,binding)



        //LanguageChange.challanTransactions(this@C, binding)
        init()
    }

    fun init() {

        binding.include3.backIcon.setOnClickListener {

            finish()
        }

        val extras = getIntent().extras
        if (extras != null) {
            val regno = extras.getString("regno")
            val ackNo = extras.getString("ackNo")
            val recpno = extras.getString("recpno")
            val ownerName = extras.getString("ownerName")
            val fatherName = extras.getString("fatherName")
            val mobileNumber = extras.getString("mobileNumber")
            val address = extras.getString("address")
            val pincode = extras.getString("pincode")
            val state = extras.getString("state")
            val rto = extras.getString("rto")
            val reserve_amt = extras.getInt("reserve_amt")
            val auctionAmt = extras.getInt("auctionAmt")
            var bookingDate = extras.getString("bookingDate")
            val allotmentType = extras.getString("allotmentType")
            val status = extras.getString("status")

            val inputDate= bookingDate!!.replace(" ","T")

            val outputFormat: DateFormat = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                SimpleDateFormat("dd/MM/YYYY", Locale.US)
            } else {
                TODO("VERSION.SDK_INT < N")
            }
            val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US)
            val date: Date = inputFormat.parse(inputDate)
            val outputDate: String = outputFormat.format(date)

            binding.regnNo.text = regno
            binding.ackNumber.text = ackNo
            binding.receiptNo.text = recpno
            binding.ownerName.text = ownerName
            binding.fatherName.text = fatherName
            binding.mobileNo.text = mobileNumber
            binding.address.text = address
            binding.pincode.text = pincode
            binding.state.text = state
            binding.rto.text = rto
            binding.reserveAmt.text = reserve_amt.toString()
            binding.auctionAmt.text = auctionAmt.toString()
            binding.bookDate.text = outputDate
            binding.alloted.text = allotmentType
            binding.status.text=status


        }

    }



}