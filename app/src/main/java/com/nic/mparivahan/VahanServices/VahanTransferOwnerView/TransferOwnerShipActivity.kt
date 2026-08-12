package com.nic.mparivahan.VahanServices.VahanTransferOwnerView

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.VahanTransferOwnershipBinding

class TransferOwnerShipActivity : AppCompatActivity() {

    lateinit var binding : VahanTransferOwnershipBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vahan_transfer_ownership)
        binding = VahanTransferOwnershipBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }


    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

}