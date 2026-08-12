package com.nic.mparivahan.VahanServices.VahanApplicationStatus

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.ActivityVerifyPendingTransactionDetailsBinding

class VahanVerifyPendingTransactionDetails : AppCompatActivity() {

    private lateinit var binding: ActivityVerifyPendingTransactionDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify_pending_transaction_details)
        binding = ActivityVerifyPendingTransactionDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

    }
}