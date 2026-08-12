package com.nic.mparivahan.VahanServices.TransferOfPermit

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.displayServiceName
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.databinding.ActivityTransferPermitBinding

class TransferOfPermit : AppCompatActivity() {

    private lateinit var binding: ActivityTransferPermitBinding
    lateinit var languageKeySession: LanguageKeySession
    lateinit var rc_number:String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    var serviceSelection_HashMap: HashMap<String, String> = HashMap()
    lateinit var session: VahanSession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTransferPermitBinding.inflate(layoutInflater)
        setContentView(binding.root)
        languageKeySession = LanguageKeySession(this)
        session = VahanSession(this)
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails
        serviceSelection_HashMap =
            (intent.getSerializableExtra("map") as HashMap<String, String>?)!!

        initUI(rcdetails)
    }

    @SuppressLint("SetTextI18n")
    private fun initUI(rcdetails: NrvDetails) {
        val service_name = displayServiceName(this, session)
        binding.topHolder.vahanServiceLable.text = service_name

        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }
        if (rcdetails != null) {
            if (rcdetails.rc_permit_no!!.isNotEmpty()) {
                binding.permitNoEt.setText(rcdetails.rc_permit_no)
            }

            if (rcdetails.rc_permit_valid_upto!!.isNotEmpty()) {
                binding.validUptoValueTv.text = rcdetails.rc_permit_valid_upto
            }

            if (rcdetails.rc_permit_valid_from!!.isNotEmpty()) {
                binding.validFromValueTv.text = rcdetails.rc_permit_valid_from
            }
        }

        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        )+" "+rc_number

        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.paintFlags = binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        binding.vehicleView.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }

        binding.btnSubmit.setOnClickListener {
            val intent = Intent(this@TransferOfPermit, TransferOfPermitDetailActivity::class.java)
            intent.putExtra("RC", rcdetails.rc_regn_no)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra("off_code", rcdetails.rc_off_cd)
            intent.putExtra("map", serviceSelection_HashMap)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless)
            intent.putExtra(VContant.NEXGEN_addahar_name, aadhar_name)
            intent.putExtra(VContant.NEXGEN_addahar_address, aadhar_address)
            startActivity(intent)
        }
    }

    override fun onBackPressed() {
        //super.onBackPressed()
        VUtility.exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }
}