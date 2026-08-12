package com.nic.mparivahan.dlservices.ui.appcancel

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityLlAppDetailsBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.ui.appcancel.Pojo.CancelApplSlotDetailsPojo

class ApplicantDetails : BaseActivity() {

     private lateinit var binding: ActivityLlAppDetailsBinding
    private var dlDetailsDataModal : ArrayList<CancelApplSlotDetailsPojo> = ArrayList()
    private var appNo: String = ""
    lateinit var langSession: LanguageKeySession
    lateinit var sarathiSession: SarthiSession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLlAppDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        langSession = LanguageKeySession(this)
        sarathiSession = SarthiSession(this)
        LanguageChange.appDetails(this, binding)
        if (intent.hasExtra(MultiServiceConstants.slotData))
            dlDetailsDataModal = intent.getParcelableArrayListExtra(MultiServiceConstants.slotData)!!

        appNo = intent.getStringExtra(MultiServiceConstants.applNo)!!

        binding.include3.serviceLabel.text = sarathiSession.getName()
        initUI()
    }

    private fun initUI() {
        setValue(dlDetailsDataModal)
    }

    private fun setValue(dlDetailsDataModal: ArrayList<CancelApplSlotDetailsPojo>) {

        if (dlDetailsDataModal[0].applName.isNotEmpty())
            binding.firstName.text = dlDetailsDataModal[0].applName

        if (dlDetailsDataModal[0].swdName.isNotEmpty())
            binding.fFirstName.text = dlDetailsDataModal[0].swdName

        if (dlDetailsDataModal[0].dob.isNotEmpty())
            binding.appDobVal.text = dlDetailsDataModal[0].dob

        if (dlDetailsDataModal[0].gender.isNotEmpty())
            binding.appGenderVal.text = dlDetailsDataModal[0].gender

        if (dlDetailsDataModal[0].age.isNotEmpty())
            binding.ageValue.text = dlDetailsDataModal[0].age

        if (dlDetailsDataModal[0].slotDate.isNotEmpty())
            binding.slotDataValue.text = dlDetailsDataModal[0].slotDate

        if (dlDetailsDataModal[0].slotTimings.isNotEmpty())
            binding.slotTimeValue.text = dlDetailsDataModal[0].slotTimings

        binding.proceedTv.setOnClickListener {
            showConfirmPopup()
        }

        binding.cancelTv.setOnClickListener {
            onBackPressed()
        }
    }

    private fun showConfirmPopup() {
        sarathiCustomDailog(
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, getString(R.string.app_name))!!, langSession.getPrefsData(
                LanguageConstants.LABEL_WANT_TO_PROCEED,
                getString(R.string.are_you_want_to_proceed)
            )!!, 0
        ){
            if (it.equals(MultiServiceConstants.yes, true)) {
                val intent = Intent(this@ApplicantDetails, VerifyMobileScreen::class.java)
                intent.putExtra(MultiServiceConstants.applNo, appNo)
                intent.putExtra(MultiServiceConstants.dob, binding.appDobVal.text.toString())
                startActivity(intent)
            }
        }
    }
}