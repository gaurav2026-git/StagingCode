package com.nic.mparivahan.VahanServices.VahanApplicationStatus

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.ActivityServiceWithdrawnAcceptedBinding

class VahanServiceWithdrawnAccepted:AppCompatActivity() {

    private lateinit var binding : ActivityServiceWithdrawnAcceptedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_service_withdrawn_accepted)
        binding = ActivityServiceWithdrawnAcceptedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        binding.btnOkay.setOnClickListener {
            val intent = Intent(this , VahanWithdraw::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }
    }
}