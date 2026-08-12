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
import com.nic.mparivahan.databinding.ActivityDlPersonalDetailsBinding
import com.nic.mparivahan.dlservices.ui.newlearner.Adapter.RelationshipAdapter
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.Relationship
import com.nic.mparivahan.dlservices.utilities.Utility

class NewDLPersonalDetailsActivity: AppCompatActivity() {

    private lateinit var binding : ActivityDlPersonalDetailsBinding
    private var llDetails : ArrayList<LLDetailsResultModal> = ArrayList()
    private var relationList: ArrayList<Relationship> = ArrayList()
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession
    private var llNo: String = ""
    private var dob: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDlPersonalDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LanguageChange.dlPersonalDetails(this, binding)
        getIntentData()
        initUI()
    }

    private fun initUI() {
        sarthiSession = SarthiSession(this@NewDLPersonalDetailsActivity)
        langSession = LanguageKeySession(this@NewDLPersonalDetailsActivity)
        binding.mHeader.serviceLabel.text = sarthiSession.getName()
        binding.etApplicantName.isFocusable = false
        binding.etApplicantmdlName.isFocusable = false
        binding.etApplicantlastName.isFocusable = false
        binding.txtrelfnameval.isFocusable = false
        binding.txtrelmnameval.isFocusable = false
        binding.txtrellnameval.isFocusable = false
        binding.txtFullNameVal.isFocusable = false
        binding.genderRg.isEnabled = false
        binding.genderRg.isClickable = false
        binding.etCountryName.isFocusable = false
        binding.etEducationQualification.isFocusable = false
        binding.etBloodGroup.isFocusable = false
        binding.etMobileNo.isFocusable = false
        binding.etAltMobileNo.isFocusable = false
        binding.etIdentificationMark1.isFocusable = false
        binding.etIdentificationMark2.isFocusable = false
        binding.maleRb.isEnabled = false
        binding.femaleRb.isEnabled = false
        binding.transgenderRb.isEnabled = false
        binding.spnRelation.isEnabled = false
        binding.etEmailId.isFocusable = false
        binding.etBirthPlace.isFocusable = false

        binding.btnNext.setOnClickListener {
            val intent = Intent(this@NewDLPersonalDetailsActivity, NewDLAddressDetailsActivity::class.java)
            intent.putParcelableArrayListExtra(MultiServiceConstants.LLDetails, llDetails)
            intent.putExtra(MultiServiceConstants.llNo, llNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            startActivity(intent)
        }

        binding.mHeader.backIcon.setOnClickListener {
            onBackPressed()
        }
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
    private fun setData(llDetails: java.util.ArrayList<LLDetailsResultModal>) {
        if (Utility.isNotNullEmpty(llDetails[0].fname))
            binding.etApplicantName.setText(llDetails[0].fname)
        else
            binding.etApplicantName.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].mname))
            binding.etApplicantmdlName.setText(llDetails[0].mname)
        else
            binding.etApplicantmdlName.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].lname))
            binding.etApplicantlastName.setText(llDetails[0].lname)
        else
            binding.etApplicantlastName.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].relationType[0].relationCode)){
            binding.relationDetails.text = llDetails[0].relationType[0].relationDesc +MultiServiceConstants.s_val + MultiServiceConstants.space_name
            createRelationData(llDetails[0].relationType[0].relationCode)
        }

        if (Utility.isNotNullEmpty(llDetails[0].swdfName))
            binding.txtrelfnameval.setText(llDetails[0].swdfName)
        else
            binding.txtrelfnameval.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].swdmName))
            binding.txtrelmnameval.setText(llDetails[0].swdmName)
        else
            binding.txtrelmnameval.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].swdlName))
            binding.txtrellnameval.setText(llDetails[0].swdlName)
        else
            binding.txtrellnameval.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].newFullName))
            binding.txtFullNameVal.setText(llDetails[0].newFullName)
        else
            binding.txtFullNameVal.setText(MultiServiceConstants.NA)

        when (llDetails[0].gender[0].genderCode) {
            1 -> {
                binding.maleRb.isChecked = true
            }
            2 -> {
                binding.femaleRb.isChecked = true
            }
            else -> {
                binding.transgenderRb.isChecked = true
            }
        }

        if (Utility.isNotNullEmpty(llDetails[0].dateOfBirth))
            binding.dlDob.text = llDetails[0].dateOfBirth
        else
            binding.dlDob.text = MultiServiceConstants.NA

        if (Utility.isNotNullEmpty(llDetails[0].placeOfBirth))
            binding.etBirthPlace.setText(llDetails[0].placeOfBirth)
        else
            binding.etBirthPlace.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].countryOfBirth[0].countryOfBirthName))
            binding.etCountryName.setText(llDetails[0].countryOfBirth[0].countryOfBirthName)
        else
            binding.etCountryName.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].eduQual[0].qualDesc))
            binding.etEducationQualification.setText(llDetails[0].eduQual[0].qualDesc)
        else
            binding.etEducationQualification.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].bloodGroup[0].bloodGroupDesc))
            binding.etBloodGroup.setText(llDetails[0].bloodGroup[0].bloodGroupDesc)
        else
            binding.etBloodGroup.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].email))
            binding.etEmailId.setText(llDetails[0].email)
        else
            binding.etEmailId.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].mobileNumber))
            binding.etMobileNo.setText(llDetails[0].mobileNumber)
        else
            binding.etMobileNo.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].alternatemobileNumber))
            binding.etAltMobileNo.setText(llDetails[0].alternatemobileNumber)
        else
            binding.etAltMobileNo.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].idMarks1))
            binding.etIdentificationMark1.setText(llDetails[0].idMarks1)
        else
            binding.etIdentificationMark1.setText(MultiServiceConstants.NA)

        if (Utility.isNotNullEmpty(llDetails[0].idMarks2))
            binding.etIdentificationMark2.setText(llDetails[0].idMarks2)
        else
            binding.etIdentificationMark2.setText(MultiServiceConstants.NA)
    }

    private fun createRelationData(relationType: String) {

        relationList.add(0, Relationship(MultiServiceConstants.ZERO, MultiServiceConstants.select_relation))
        relationList.add(1, Relationship(MultiServiceConstants.F, MultiServiceConstants.Father))
        relationList.add(2, Relationship(MultiServiceConstants.M, MultiServiceConstants.Mother))
        relationList.add(3, Relationship(MultiServiceConstants.H, MultiServiceConstants.Husband))
        relationList.add(4, Relationship(MultiServiceConstants.G, MultiServiceConstants.Guardian))

        var position = -1
        for (i in relationList.indices) {
            if (relationList[i].relationCode.equals(relationType, true)) {
                position = i
            }
        }
        val relationAdapter = RelationshipAdapter(this, relationList)
        binding.spnRelation.adapter = relationAdapter
        binding.spnRelation.setSelection(position)
    }
}