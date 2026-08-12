package com.nic.mparivahan.LLServices.editlearnerlicence.Activity

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.text.format.DateFormat
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.*
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityEditAppPersonalDetailsBinding
import com.nic.mparivahan.dlservices.ui.newlearner.Adapter.RelationshipAdapter
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.BloodGroupMasterDataModal
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.CountryMasterResponseModal
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.QualificationMasterDataModal
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.Relationship
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLLRepository
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLearnerLicenceViewModal
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLLServices
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLlServiceFactory
import java.util.*
import kotlin.collections.ArrayList

class PersonalDetailsEditScreen : AppCompatActivity() {

    private lateinit var binding: ActivityEditAppPersonalDetailsBinding
    private var personalDetails: ArrayList<PersonalDetailsModal> = ArrayList()
    private var addressDetails: ArrayList<AddressDetailsModal> = ArrayList()
    private var covDetails: ArrayList<CovDetailsModal> = ArrayList()
    private var selectedCovList: ArrayList<SelectedCovListModal> = ArrayList()
    private var relationList: java.util.ArrayList<Relationship> = java.util.ArrayList()
    private var selectedRelationCode: String = ""
    private var selectedGenderValue = ""
    private var cal = Calendar.getInstance()
    private lateinit var formattedDate: String
    private lateinit var learnerLicenceVM: NewLearnerLicenceViewModal
    private lateinit var service: NewLLServices
    private var countryList: java.util.ArrayList<CountryMasterResponseModal> = java.util.ArrayList()
    private var selectedCountryCode: String = ""
    private var educationQualList: java.util.ArrayList<QualificationMasterDataModal> =
        java.util.ArrayList()
    private var selectedEduQualificationCode = ""
    private var bloodGroupList: java.util.ArrayList<BloodGroupMasterDataModal> =
        java.util.ArrayList()
    private var selectedBloodGroup = ""
    private lateinit var dialog: ProgressDialog
    private lateinit var session: LanguageKeySession
    private var apiCountryCode: String = ""
    private var apiBloodGroup: String = ""
    private var apiEduQualCode: String = ""
    private var willingToDonate: Boolean = false
    private var licenseFromState: String = ""
    private var licenceFromRTO: String = ""
    private var jurisdiction: String = ""
    private var licenceFromRTOCode: String = ""
    private var applicationNo: String = ""
    private var reference: String = ""
    private var applDate: String = ""
    private var allowNewAddr: Boolean = false
    private var applCatg: String = ""
    private var bioId: String = ""
    private var allClassOfVehicles: String = ""
    private lateinit var sarthiSession : SarthiSession
    private var llRefDetails: java.util.ArrayList<LLRefDetailsModal> = java.util.ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditAppPersonalDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        service = NewLLServices.getInstance(this@PersonalDetailsEditScreen)
        learnerLicenceVM = ViewModelProvider(
            this,
            NewLlServiceFactory(NewLLRepository(service))
        )[NewLearnerLicenceViewModal::class.java]
        session = LanguageKeySession(this@PersonalDetailsEditScreen)
        dialog = ProgressDialog(this)
        dialog.setCancelable(false)
        dialog.setCanceledOnTouchOutside(false)
        dialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
        getIntentData()
        getCountryList()
        getEducationQualification()
        getBloodGroupList()
        initUI()
        LanguageChange.elPer(this, binding)

        //Get Country List Response
        learnerLicenceVM.countryModal.observe(this) {
            try {
                if (dialog.isShowing)
                    dialog.dismiss()

                if (it.statusCode.equals("00", true)) {
                    countryList = it.drivingSchoolMasterList!!

                    if (countryList.size > 0) {
                        setUpCountryAdapter()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (dialog.isShowing)
                    dialog.dismiss()
            }
        }

        //Get Education Qualification Data
        learnerLicenceVM.educationQualModal.observe(this) {
            try {
                if (dialog.isShowing)
                    dialog.dismiss()

                if (it.statusCode.equals("00", true)) {
                    educationQualList = it.qualificationMasterData!!

                    if (educationQualList.size > 0) {
                        setUpEducationQualAdapter()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (dialog.isShowing)
                    dialog.dismiss()
            }
        }

        //Get Blood Group
        learnerLicenceVM.bloodGroupModal.observe(this) {
            try {
                if (dialog.isShowing)
                    dialog.dismiss()

                if (it.statusCode.equals("00", true)) {
                    bloodGroupList = it.bloodGroupMasterData!!

                    if (bloodGroupList.size > 0) {
                        setUpBloodGroupAdapter()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (dialog.isShowing)
                    dialog.dismiss()
            }
        }

        learnerLicenceVM.errorM.observe(this) {
            if (dialog.isShowing)
                dialog.dismiss()
        }
    }

    private fun getIntentData() {

        personalDetails = (intent.getParcelableArrayListExtra("personalDetails"))!!
        addressDetails = intent.getParcelableArrayListExtra("addressDetails")!!
        covDetails = intent.getParcelableArrayListExtra("covDetails")!!
        selectedCovList = intent.getParcelableArrayListExtra("selectedCovDetails")!!
        willingToDonate = intent.getBooleanExtra("willingToDonate", false)
        licenseFromState = intent.getStringExtra("licenseFromState")!!
        licenceFromRTO = intent.getStringExtra("licenceFromRTO")!!
        jurisdiction = intent.getStringExtra("jurisdiction")!!
        licenceFromRTOCode = intent.getStringExtra("licenceFromRTOCode")!!
        applicationNo = intent.getStringExtra("applicationNo")!!
        reference = intent.getStringExtra("reference")!!
        applDate = intent.getStringExtra("applDate")!!
        allowNewAddr = intent.getBooleanExtra("allowNewAddr", false)
        applCatg = intent.getStringExtra("applCatg")!!
        if (intent.hasExtra("bioId")) {
            bioId = intent.getStringExtra("bioId")!!
        }
        if (intent.hasExtra("allClassOfVehicles")) {
            allClassOfVehicles = intent.getStringExtra("allClassOfVehicles")!!
        }
        if (intent.hasExtra("llRefDetails")) {
            llRefDetails = intent.getParcelableArrayListExtra("llRefDetails")!!
        }
        if (personalDetails.size > 0) {
            setData(personalDetails)
        }
    }

    private fun setData(personalDetails: java.util.ArrayList<PersonalDetailsModal>) {
        binding.firstNameLl.setText(personalDetails[0].fname)
        binding.lastNameLl.setText(personalDetails[0].lname)
        binding.mdlNameLl.setText(personalDetails[0].mname)
        binding.txtFullNameVal.setText(personalDetails[0].fullName)
        createRelationData(personalDetails[0].relationType)
        binding.firstNameRelLl.setText(personalDetails[0].swdFname)
        binding.mdlNameRelLl.setText(personalDetails[0].swdMname)
        binding.lastNameRelLl.setText(personalDetails[0].swdLname)
        if (personalDetails[0].gender.equals("1", true)) {
            binding.radioMale.isChecked = true
            selectedGenderValue = "1"
        } else if (personalDetails[0].gender.equals("0", true)) {
            binding.radioFemale.isChecked = true
            selectedGenderValue = "2"
        } else {
            binding.radiotrans.isChecked = true
            selectedGenderValue = "0"
        }

        binding.txtDobVal.text = personalDetails[0].dateOfBirth
        binding.txtPobVal.setText(personalDetails[0].countryOfBirth)
        apiCountryCode = personalDetails[0].countryOfBirthCode
        apiBloodGroup = personalDetails[0].bloodGroupCode
        apiEduQualCode = personalDetails[0].eduQualCode
        binding.txtEmailIdVal.setText(personalDetails[0].email)
        binding.txtAlternativeNumber.setText(personalDetails[0].mobileNumber)
        binding.txtEmerMobNumber.setText(personalDetails[0].altMobileNo)
        binding.txtMarksVal.setText(personalDetails[0].idMarks1)
        binding.txtMarksValTwo.setText(personalDetails[0].idMarks2)
    }

    private fun createRelationData(relationType: String) {

        relationList.add(0, Relationship("0", "Select Relation"))
        relationList.add(1, Relationship("F", "Father"))
        relationList.add(2, Relationship("M", "Mother"))
        relationList.add(3, Relationship("H", "Husband"))
        relationList.add(4, Relationship("G", "Guardian"))

        var position = -1
        for (i in relationList.indices) {
            if (relationList[i].relationCode.equals(relationType, true)) {
                position = i
            }
        }
        val relationAdapter = RelationshipAdapter(this, relationList)
        binding.relationSpinner.adapter = relationAdapter
        binding.relationSpinner.setSelection(position)
    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        sarthiSession = SarthiSession(this@PersonalDetailsEditScreen)
        binding.mHeader.serviceLabel.text = sarthiSession.getName()
        binding.mHeader.backIcon.setOnClickListener {
            finish()
        }
        binding.radioMale.isEnabled = false
        binding.radioFemale.isEnabled = false
        binding.radiotrans.isEnabled = false
        binding.txtAlternativeNumber.isFocusable = false
        binding.relationSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
                ) {
                    selectedRelationCode = relationList[i].relationCode
                }

                override fun onNothingSelected(adapterView: AdapterView<*>?) {}
            }

        binding.firstNameLl.addTextChangedListener(
            object : TextWatcher {
                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {

                }

                @SuppressLint("SetTextI18n")
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (s!!.isNotEmpty()
                    ) {
                        if (binding.mdlNameLl.text.toString().isNotEmpty()) {
                            binding.txtFullNameVal.setText(
                                s.toString() + " " + binding.mdlNameLl.text.toString() + " " + binding.lastNameLl.text.toString()
                            )
                        } else
                            binding.txtFullNameVal.setText(
                                s.toString() + " " + binding.mdlNameLl.text.toString() + binding.lastNameLl.text.toString()
                            )
                    }
                }

                override fun afterTextChanged(s: Editable?) {

                }

            }
        )

        binding.mdlNameLl.addTextChangedListener(
            object : TextWatcher {
                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {

                }

                @SuppressLint("SetTextI18n")
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (s.toString().isNotEmpty()
                    ) {
                        binding.txtFullNameVal.setText(
                            binding.firstNameLl.text.toString() + " " + s.toString() + " " + binding.lastNameLl.text.toString()
                        )
                    }
                }

                override fun afterTextChanged(s: Editable?) {

                }

            }
        )

        binding.lastNameLl.addTextChangedListener(
            object : TextWatcher {
                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {

                }

                @SuppressLint("SetTextI18n")
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (s.toString().isNotEmpty()
                    ) {
                        if (binding.mdlNameLl.text.toString().isNotEmpty()) {
                            binding.txtFullNameVal.setText(
                                binding.firstNameLl.text.toString() + " " + binding.mdlNameLl.text.toString() + " " + s.toString()
                            )
                        } else {
                            binding.txtFullNameVal.setText(
                                binding.firstNameLl.text.toString() + " " + binding.mdlNameLl.text.toString() + s.toString()
                            )
                        }
                    }
                }

                override fun afterTextChanged(s: Editable?) {

                }

            }
        )

        binding.radioGroupGender.setOnCheckedChangeListener { _, checkedId ->
            val selectedGender: RadioButton = findViewById(checkedId)
            selectedGenderValue = when (selectedGender.text) {
                "Male" -> "1"
                "Female" -> "2"
                else -> "0"
            }
        }

//        val dateSetListener =
//            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
//                cal.set(Calendar.YEAR, year)
//                cal.set(Calendar.MONTH, monthOfYear)
//                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)
//
//                val day = DateFormat.format("dd", cal.time) as String
//                val month = DateFormat.format("MM", cal.time) as String
//                val yearValue = DateFormat.format("yyyy", cal.time) as String
//
//                formattedDate = "$day-$month-$yearValue"
//                binding.txtDobVal.text = "$day-$month-$yearValue"
//            }
//
//        binding.txtDobVal.setOnClickListener {
//            val datePickerDialog = DatePickerDialog(
//                this,
//                dateSetListener,
//                cal.get(Calendar.YEAR),
//                cal.get(Calendar.MONTH),
//                cal.get(Calendar.DAY_OF_MONTH)
//            )
//
//            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
//            datePickerDialog.show()
//            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
//            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
//
//        }

        binding.spnBirthCon.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                selectedCountryCode = countryList[position].countryCode
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }

        }

        binding.spnQualification.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    selectedEduQualificationCode = educationQualList[position].qualificationCode
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                }

            }

        binding.spnBloodGrp.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                selectedBloodGroup = bloodGroupList[position].bloodGroupCode
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }

        }

        binding.idNextService.setOnClickListener {
            if (binding.firstNameLl.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.error_first_name),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.firstNameLl.text!!.length < 3) {
                Toast.makeText(
                    this,
                    getString(R.string.error_valid_first_name),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.lastNameLl.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.error_last_name),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.lastNameLl.text!!.length < 3) {
                Toast.makeText(
                    this,
                    getString(R.string.error_valid_last_name),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtFullNameVal.text.isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.error_valid_full_name),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (selectedRelationCode
                    .equals("0", true)
            ) {
                Toast.makeText(
                    this,
                    getString(R.string.error_select_relation),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.firstNameRelLl.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.error_first_name_rel),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.firstNameRelLl.text!!.length < 3) {
                Toast.makeText(
                    this,
                    getString(R.string.error_valid_first_name_rel),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.lastNameRelLl.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.error_last_name_rel),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.lastNameRelLl.text!!.length < 3) {
                Toast.makeText(
                    this,
                    getString(R.string.error_valid_last_name_rel),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (selectedGenderValue == "") {
                Toast.makeText(
                    this,
                    getString(R.string.error_gender),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtDobVal.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.error_dob),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtPobVal.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.error_place_of_birth),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (selectedCountryCode == "") {
                Toast.makeText(
                    this,
                    getString(R.string.error_select_country),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (selectedEduQualificationCode == "") {
                Toast.makeText(
                    this,
                    getString(R.string.error_select_education_qual),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (selectedBloodGroup == "" || selectedBloodGroup.equals(
                    "Select Blood Group",
                    true
                )
            ) {
                Toast.makeText(
                    this,
                    getString(R.string.error_select_blood_group),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtAlternativeNumber.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.enter_mobile_no),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtAlternativeNumber.text.toString().length < 9) {
                Toast.makeText(
                    this,
                    getString(R.string.enter_mobile_no),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtEmerMobNumber.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.error_emergency_no),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtEmerMobNumber.text.toString().length < 9) {
                Toast.makeText(
                    this,
                    getString(R.string.error_emergency_no),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtMarksVal.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.error_identification_mark_1),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtMarksValTwo.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    getString(R.string.error_identification_mark_2),
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val intent =
                    Intent(this@PersonalDetailsEditScreen, AddressDetailEditScreen::class.java)
                intent.putParcelableArrayListExtra("addressDetails", addressDetails)
                intent.putParcelableArrayListExtra("covDetails", covDetails)
                intent.putParcelableArrayListExtra("selectedCovDetails", selectedCovList)
                intent.putExtra("willingToDonate", willingToDonate)
                intent.putExtra("licenseFromState", licenseFromState)
                intent.putExtra("licenceFromRTO", licenceFromRTO)
                intent.putExtra("jurisdiction", jurisdiction)
                intent.putExtra("licenceFromRTOCode", licenceFromRTOCode)
                intent.putExtra("applicationNo", applicationNo)
                intent.putExtra("reference", reference)
                intent.putExtra("applDate", applDate)
                intent.putExtra("allowNewAddr", allowNewAddr)
                intent.putExtra("applCatg", applCatg)
                intent.putParcelableArrayListExtra("llRefDetails", llRefDetails)
                intent.putExtra("bioId", bioId)
                intent.putExtra("allClassOfVehicles", allClassOfVehicles)
                intent.putExtra("applicantFName", binding.firstNameLl.text.toString())
                intent.putExtra("applicantMName", binding.mdlNameLl.text.toString())
                intent.putExtra("applicantLName", binding.lastNameLl.text.toString())
                intent.putExtra("fullName", binding.txtFullNameVal.text.toString())
                intent.putExtra("relationship", selectedRelationCode)
                intent.putExtra("relationFName", binding.firstNameRelLl.text.toString())
                intent.putExtra("relationMName", binding.mdlNameRelLl.text.toString())
                intent.putExtra("relationLName", binding.lastNameRelLl.text.toString())
                intent.putExtra("gender", selectedGenderValue)
                intent.putExtra("dob", binding.txtDobVal.text.toString())
                intent.putExtra("placeOfBirth", binding.txtPobVal.text.toString())
                intent.putExtra("country", selectedCountryCode)
                intent.putExtra("educationQualification", selectedEduQualificationCode)
                intent.putExtra("bloodGroup", selectedBloodGroup)
                intent.putExtra("mobileNo", binding.txtLandlineNumberVal.text.toString())
                intent.putExtra("emailId", binding.txtEmailIdVal.text.toString())
                intent.putExtra("applicantMobileNo", binding.txtAlternativeNumber.text.toString())
                intent.putExtra("emergencyContactNo", binding.txtEmerMobNumber.text.toString())
                intent.putExtra("identificationMark1", binding.txtMarksVal.text.toString())
                intent.putExtra("identificationMark2", binding.txtMarksValTwo.text.toString())
                startActivity(intent)
            }

        }
    }

    private fun getBloodGroupList() {
        try {
            dialog.show()
            learnerLicenceVM.getBloodGroup()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun setUpBloodGroupAdapter() {
        val bloodGroupNameList: java.util.ArrayList<String> = java.util.ArrayList()
        var getDefaultBloodGroupPos: Int = -1
        for (i in bloodGroupList.indices) {
            bloodGroupNameList.addAll(listOf(bloodGroupList[i].bloodGroupName))
            if (bloodGroupList[i].bloodGroupCode.equals(apiBloodGroup, true)) {
                getDefaultBloodGroupPos = i
            }
        }

        val arrayAdapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_item, bloodGroupNameList)
        arrayAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        binding.spnBloodGrp.adapter = arrayAdapter
        if (getDefaultBloodGroupPos != -1)
            binding.spnBloodGrp.setSelection(getDefaultBloodGroupPos)
    }

    private fun getEducationQualification() {
        try {
            dialog.show()
            learnerLicenceVM.getEducationQualification()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun setUpEducationQualAdapter() {
        val eduQualName: java.util.ArrayList<String> = java.util.ArrayList()
        var getDefaultEdu: Int = -1
        for (i in educationQualList.indices) {
            eduQualName.addAll(listOf(educationQualList[i].qualificationName))
            if (educationQualList[i].qualificationCode.equals(apiEduQualCode, true))
                getDefaultEdu = i
        }

        val arrayAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, eduQualName)
        arrayAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        binding.spnQualification.adapter = arrayAdapter

        if (getDefaultEdu != -1)
            binding.spnQualification.setSelection(getDefaultEdu)
    }

    private fun setUpCountryAdapter() {
        val countryListName: java.util.ArrayList<String> = java.util.ArrayList()
        var getDefaultCountry: Int = -1
        for (i in countryList.indices) {
            countryListName.addAll(listOf(countryList[i].countryName))
            if (countryList[i].countryCode.equals(apiCountryCode, true)) {
                getDefaultCountry = i
            }
        }

        val arrayAdapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_item, countryListName)
        arrayAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        binding.spnBirthCon.adapter = arrayAdapter
        if (getDefaultCountry != -1)
            binding.spnBirthCon.setSelection(getDefaultCountry)
    }

    private fun getCountryList() {
        try {
            dialog.show()
            learnerLicenceVM.getCountryList()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}