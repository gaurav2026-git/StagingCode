package com.nic.mparivahan.NewDlScreen.Activity

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.NewDlScreen.Modal.LLDetailsResultModal
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityDlAddressDetailsBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class NewDLAddressDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDlAddressDetailsBinding
    private var llDetails : ArrayList<LLDetailsResultModal> = ArrayList()
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession
    private var llNo: String = ""
    private var dob: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDlAddressDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LanguageChange.dlAddressDetails(this, binding)
        getIntentData()
        initUI()
    }

    private fun initUI() {
        sarthiSession = SarthiSession(this@NewDLAddressDetailsActivity)
        langSession = LanguageKeySession(this@NewDLAddressDetailsActivity)
        binding.mHeader.serviceLabel.text = sarthiSession.getName()
        binding.villageTownRg.isEnabled = false
        binding.villageRb.isEnabled = false
        binding.townRb.isEnabled = false
        binding.dlSelectHouseNumberEt.isFocusable = false
        binding.dlSelectVillaTownStreetEt.isFocusable = false
        binding.dlSelectVillaTownLandmarkEt.isFocusable = false
        binding.dlSelectVillaTownPincodeEt.isFocusable = false
        binding.yearEt.isFocusable = false
        binding.monthsEt.isFocusable = false
        binding.sameAsCurrentAddressCb.isEnabled = false
        binding.dlPermanentVillageTownRg.isEnabled = false
        binding.dlPermanentVillageRb.isEnabled = false
        binding.dlPermanentTownRb.isEnabled = false

        binding.submitRequest.setOnClickListener {
            val intent = Intent(this@NewDLAddressDetailsActivity, NewCovActivity::class.java)
            intent.putParcelableArrayListExtra(MultiServiceConstants.LLDetails, llDetails)
            intent.putExtra(MultiServiceConstants.llNo, llNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            startActivity(intent)
        }

        binding.mHeader.backIcon.setOnClickListener {
            onBackPressed()
        }

        binding.dlParmanentHouseNumberEt.isFocusable = false
        binding.dlParmanentVillaTownStreetEt.isFocusable = false
        binding.dlParmanentVillaTownLandmarkEt.isFocusable = false
        binding.dlParmanentVillaTownPincodeEt.isFocusable = false
    }

    private fun getIntentData() {
        if (intent.hasExtra(MultiServiceConstants.LLDetails))
            llDetails = intent.getParcelableArrayListExtra(MultiServiceConstants.LLDetails)!!

        if (intent.hasExtra(MultiServiceConstants.llNo))
            llNo = intent.getStringExtra(MultiServiceConstants.llNo)!!

        if (intent.hasExtra(MultiServiceConstants.dob))
            dob = intent.getStringExtra(MultiServiceConstants.dob)!!

        if (llDetails.size > 0){
            setData(llDetails)
        }
    }

    @SuppressLint("SetTextI18n")
    private fun setData(llDetails: ArrayList<LLDetailsResultModal>) {
        if (Utility.isNotNullEmpty(llDetails[0].presState[0].presStateName))
            binding.dlCurrentAddressStateEt.setText( llDetails[0].presState[0].presStateName)
        else
            binding.dlCurrentAddressStateEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].presDistrict[0].presDistName))
            binding.dlCurrentAddressDistEt.setText(llDetails[0].presDistrict[0].presDistName)
        else
            binding.dlCurrentAddressDistEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].presSubDistrict[0].presSubDistName))
            binding.dlCurrentSubDistrictEt.setText(llDetails[0].presSubDistrict[0].presSubDistName)
        else
            binding.dlCurrentSubDistrictEt.setText("")

        if (Utility.isNotNullEmpty(llDetails[0].PresVillageOrTown)){
            if (llDetails[0].PresVillageOrTown == MultiServiceConstants.ONE){
                binding.villageRb.isChecked = true
            }else {
                binding.townRb.isChecked = false
            }
        }

        if (Utility.isNotNullEmpty(llDetails[0].presCity[0].presVillName))
            binding.dlSelectVillaTownEt.setText(llDetails[0].presCity[0].presVillName)
        else
            binding.dlSelectVillaTownEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].presHouseNo))
            binding.dlSelectHouseNumberEt.setText(llDetails[0].presHouseNo)
        else
            binding.dlSelectHouseNumberEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].presStreet))
            binding.dlSelectVillaTownStreetEt.setText(llDetails[0].presStreet)
        else
            binding.dlSelectVillaTownStreetEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].presLocation))
            binding.dlSelectVillaTownLandmarkEt.setText(llDetails[0].presLocation)
        else
            binding.dlSelectVillaTownLandmarkEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].presPinCode))
            binding.dlSelectVillaTownPincodeEt.setText(llDetails[0].presPinCode)
        else
            binding.dlSelectVillaTownPincodeEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].presStayYears))
            binding.yearEt.setText(llDetails[0].presStayYears)
        else
            binding.yearEt.setText("NA")

        if (Utility.isNotNullEmpty(llDetails[0].presStayMonths))
            binding.monthsEt.setText(llDetails[0].presStayMonths)
        else
            binding.monthsEt.setText("NA")

        if (Utility.isNotNullEmpty(llDetails[0].presSameAsPerm)){
            binding.sameAsCurrentAddressCb.isChecked =
                llDetails[0].presSameAsPerm.equals(MultiServiceConstants.true_flag, true)
        }

        if (Utility.isNotNullEmpty(llDetails[0].permState[0].permStateName))
            binding.dlPermanentAddressStateEt.setText(llDetails[0].permState[0].permStateName)
        else
            binding.dlPermanentAddressStateEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].permDistrict[0].permDistName))
            binding.dlPermanentAddressDistEt.setText(llDetails[0].permDistrict[0].permDistName)
        else
            binding.dlPermanentAddressDistEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].permSubDistrict[0].permSubDistName))
            binding.dlPermanentAddressCityEt.setText(llDetails[0].permSubDistrict[0].permSubDistName)
        else
            binding.dlPermanentAddressCityEt.setText(MultiServiceConstants.NA)
        if (Utility.isNotNullEmpty(llDetails[0].permVillageOrTown)){
            if (llDetails[0].permVillageOrTown == "1"){
                binding.dlPermanentVillageRb.isChecked = true
            }else{
                binding.dlPermanentTownRb.isChecked = false
            }
        }

        if (Utility.isNotNullEmpty(llDetails[0].permCity[0].permVillName))
            binding.dlPermanentSelectVillaTownEt.setText(llDetails[0].permCity[0].permVillName)
        else
            binding.dlPermanentSelectVillaTownEt.setText(MultiServiceConstants.NA)
        if (Utility.isNotNullEmpty(llDetails[0].permHouseNo))
            binding.dlParmanentHouseNumberEt.setText(llDetails[0].permHouseNo)
        else
            binding.dlParmanentHouseNumberEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].permStreet))
            binding.dlParmanentVillaTownStreetEt.setText(llDetails[0].permStreet)
        else
            binding.dlParmanentVillaTownStreetEt.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].permLocation))
            binding.dlParmanentVillaTownLandmarkEt.setText(llDetails[0].permLocation)
        else
            binding.dlParmanentVillaTownLandmarkEt.setText("")

        if (Utility.isNotNullEmpty(llDetails[0].permPinCode))
            binding.dlParmanentVillaTownPincodeEt.setText(llDetails[0].permPinCode)
        else
            binding.dlParmanentVillaTownPincodeEt.setText(MultiServiceConstants.NA)
    }
}