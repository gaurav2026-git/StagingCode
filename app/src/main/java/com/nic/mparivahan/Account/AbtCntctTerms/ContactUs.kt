package com.nic.mparivahan.Account.AbtCntctTerms

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import com.nic.mparivahan.Conts.LanguageChange.Companion.contactUs
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import com.nic.mparivahan.AbtCntctTerms.ComplaintActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.databinding.ActivityContactUsBinding

class ContactUs : AppCompatActivity() {
    lateinit var callNumber : ConstraintLayout
    lateinit var timings : LinearLayout
    lateinit var email : ConstraintLayout
    lateinit var mvvm_back: ImageView
    private val STORAGE_PERMISSION_CODE = 23
    lateinit var complaint_ll:LinearLayout
    private lateinit var binding :ActivityContactUsBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact_us)
        binding = ActivityContactUsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        contactUs(this@ContactUs, binding)

        getId()
    }

    private fun getId() {
        mvvm_back = findViewById(R.id.mvvm_Back)
        mvvm_back.setOnClickListener {
            finish()
        }

        callNumber = findViewById(R.id.text_number)
        timings = findViewById(R.id.layout_timing)
        email = findViewById(R.id.challan_help)
        complaint_ll = findViewById(R.id.raise_complaint_ll)

        callNumber.setOnClickListener {
            if (isCallAllowed())
            {
                callHelpDesk()
                return@setOnClickListener
            }
            callPermission()
        }


        email.setOnClickListener {
            val emailIntent = Intent(
                Intent.ACTION_SENDTO, Uri.fromParts(
                    "mailto", "helpdesk-mparivahan@gov.in", null
                )
            )
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "")
            emailIntent.putExtra(Intent.EXTRA_TEXT, "")
            startActivity(Intent.createChooser(emailIntent, ""))

        }

        complaint_ll.setOnClickListener{
            startActivity(Intent(this, ComplaintActivity::class.java))
        }

    }

    fun callHelpDesk() {
        val number = "0120-4925505"
        val callIntent = Intent(Intent.ACTION_CALL)
        callIntent.data = Uri.parse("tel:$number")
        startActivity(callIntent)
    }

    private fun isCallAllowed(): Boolean {
        val result: Int = androidx.core.content.ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CALL_PHONE
        )
        return result == PackageManager.PERMISSION_GRANTED
    }

    private fun callPermission() {
        if (androidx.core.app.ActivityCompat.shouldShowRequestPermissionRationale(
                this,   Manifest.permission.CALL_PHONE
            )
        ) {
        }
        androidx.core.app.ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.CALL_PHONE),
            STORAGE_PERMISSION_CODE
        )
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == STORAGE_PERMISSION_CODE) {
            //If permission is granted
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                callHelpDesk()
            } else {
                Toast.makeText(this, "Oops you just denied the permission", Toast.LENGTH_LONG)
                    .show()
            }
        }
    }


}