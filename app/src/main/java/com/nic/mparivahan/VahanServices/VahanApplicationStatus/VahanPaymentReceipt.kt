package com.nic.mparivahan.VahanServices.VahanApplicationStatus

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.ActivityPaymentReceiptBinding

class VahanPaymentReceipt : AppCompatActivity() {

    private lateinit var binding : ActivityPaymentReceiptBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment_receipt)
        binding = ActivityPaymentReceiptBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }
    }
}