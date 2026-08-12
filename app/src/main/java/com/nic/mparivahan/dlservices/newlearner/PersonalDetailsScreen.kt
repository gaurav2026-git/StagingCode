package com.nic.mparivahan.dlservices.newlearner


import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.text.format.DateFormat
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import android.widget.LinearLayout.LayoutParams
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.DOEkycX
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.databinding.ActivityNewLearnerPersonalDetailsBinding
import com.nic.mparivahan.dlservices.ui.newlearner.Adapter.RelationshipAdapter
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.BloodGroupMasterDataModal
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.CountryMasterResponseModal
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.QualificationMasterDataModal
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.Relationship
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLLRepository
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLearnerLicenceViewModal
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLLServices
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLlServiceFactory
import com.nic.mparivahan.dlservices.utilities.Utility
import java.time.LocalDate
import java.time.Period
import java.util.*

class PersonalDetailsScreen : AppCompatActivity() {

    private lateinit var binding: ActivityNewLearnerPersonalDetailsBinding
    private var relationList: ArrayList<Relationship> = ArrayList()
    private var selectedRelationCode: String = ""
    private var cal = Calendar.getInstance()
    private lateinit var formattedDate: String
    private lateinit var dialog: ProgressDialog
    private lateinit var sarthiSession: SarthiSession
    private lateinit var session: LanguageKeySession
    private lateinit var learnerLicenceVM: NewLearnerLicenceViewModal
    private lateinit var service: NewLLServices
    private var countryList: ArrayList<CountryMasterResponseModal> = ArrayList()
    private var selectedCountryCode: String = ""
    private var educationQualList: ArrayList<QualificationMasterDataModal> = ArrayList()
    private var selectedEduQualificationCode = ""
    private var bloodGroupList: ArrayList<BloodGroupMasterDataModal> = ArrayList()
    private var selectedBloodGroup = ""
    private var selectedGenderValue = "1"
    private var calculatedAge: Int = 0
    private var selectedStateCd: String = ""
    private var selectedRtoCd: String = ""
    private var selectedRtoName: String = ""
    private var alreadyMobileNo: String = ""
    private lateinit var aadharData: Aadarkyc.DOEkyc
    private var ekycID: Long = 0
    private var haveAadhaarData = false
    private var aadhaarLastFourDigitMobileNo = ""
    private var cmCampDesc: String = ""
    private var cmType: String = ""

    private lateinit var adharData: DOEkycX

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewLearnerPersonalDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LanguageChange.learnerLicencePersonalDetailScreen(this, binding)
        if (intent != null) {
            selectedStateCd = intent.getStringExtra("stateCd")!!
            selectedRtoCd = intent.getStringExtra("rtoCd")!!
            selectedRtoName = intent.getStringExtra("rtoName")!!
            alreadyMobileNo = intent.getStringExtra("inputMobileNo")!!
            cmCampDesc = intent.getStringExtra("campDesc")!!
            cmType = intent.getStringExtra("cmType")!!

            if (intent.hasExtra("dataFromAadhar") && intent.getBooleanExtra("dataFromAadhar", false)) {
                // new API changes
                //aadharData = intent.getParcelableExtra("aadharData")!!

                adharData = intent.getSerializableExtra("aadharData") as DOEkycX
                ekycID = intent.getLongExtra("ekycId", 0)
                haveAadhaarData = intent.getBooleanExtra("dataFromAadhar", false)
                aadhaarLastFourDigitMobileNo = intent.getStringExtra("aadhaarLastFourDigitMobileNo")!!
            }
        }
        createRelationData()
        service = NewLLServices.getInstance(this@PersonalDetailsScreen)
        learnerLicenceVM = ViewModelProvider(
                this,
                NewLlServiceFactory(NewLLRepository(service))
        )[NewLearnerLicenceViewModal::class.java]

        session = LanguageKeySession(this@PersonalDetailsScreen)
        dialog = ProgressDialog(this)
        dialog.setCancelable(false)
        dialog.setCanceledOnTouchOutside(false)
        dialog.setMessage(
                session.getPrefsData(
                        LanguageConstants.label_challan_please_wait,
                        "Please wait..."
                )
        )
        getCountryList()
        getEducationQualification()
        getBloodGroupList()
        initUI()

        if (haveAadhaarData) {
            setUpIntentData(haveAadhaarData)
        }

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
                } else {
                    popUpMessage(
                            session.getPrefsData(
                                    LanguageConstants.SERVICE_NOT_AVAIL,
                                    getString(R.string.unable_to_get_details)
                            )
                    )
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
                } else {
                    popUpMessage(
                            session.getPrefsData(
                                    LanguageConstants.SERVICE_NOT_AVAIL,
                                    getString(R.string.unable_to_get_details)
                            )
                    )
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
                } else if (it.statusCode.equals("01", true)) {
                    if (Utility.isNotNullEmpty(it.bloodGroupMasterData!![0].masterNotAvailable)) {
                        popUpMessage(it.bloodGroupMasterData[0].masterNotAvailable)
                    } else {
                        popUpMessage(
                                session.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)
                                )
                        )
                    }
                } else {
                    popUpMessage(
                            session.getPrefsData(
                                    LanguageConstants.SERVICE_NOT_AVAIL,
                                    getString(R.string.unable_to_get_details)
                            )
                    )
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

            popUpMessage(
                    session.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                    )
            )

        }

    }

    @SuppressLint("NewApi")
    private fun setUpIntentData(haveAadhaarData: Boolean) {
        if (haveAadhaarData) {
            // new API changes
//            if (Utility.isNotNullEmpty(aadharData.name)) {
//                val parts = aadharData.name!!.trim().split("\\s+".toRegex())
//                val firstAadhaarName = parts.first()
//                val lastAadhaarName = parts.last()
//                var middleAadhaarName = ""
//                if (parts.size > 2) {
//                    middleAadhaarName = parts[1]
//                }
//
//                binding.firstNameLl.setText(firstAadhaarName)
//                binding.lastNameLl.setText(lastAadhaarName)
//                binding.mdlNameLl.setText(middleAadhaarName)
//                binding.txtFullNameVal.setText(aadharData.name)
//
//                binding.firstNameLl.focusable = View.NOT_FOCUSABLE
//                binding.lastNameLl.focusable = View.NOT_FOCUSABLE
//                binding.mdlNameLl.focusable = View.NOT_FOCUSABLE
//                binding.txtFullNameVal.focusable = View.NOT_FOCUSABLE
//                binding.firstNameLl.isEnabled = false
//                binding.lastNameLl.isEnabled = false
//                binding.mdlNameLl.isEnabled = false
//                binding.txtFullNameVal.isEnabled = false
//
//
//            } else {
//                binding.firstNameLl.focusable = View.FOCUSABLE
//                binding.lastNameLl.focusable = View.FOCUSABLE
//                binding.mdlNameLl.focusable = View.FOCUSABLE
//                binding.txtFullNameVal.focusable = View.FOCUSABLE
//                binding.firstNameLl.isEnabled = true
//                binding.lastNameLl.isEnabled = true
//                binding.mdlNameLl.isEnabled = true
//                binding.txtFullNameVal.isEnabled = true
//            }
//
//            if (Utility.isNotNullEmpty(aadharData.careOf)) {
//                val careOfName: String
//                if (aadharData.careOf.contains("C/O: ")) {
//                    careOfName = aadharData.careOf.replace("C/O: ", "")
//                } else if (aadharData.careOf.contains("D/O: ")) {
//                    careOfName = aadharData.careOf.replace("D/O: ", "")
//                } else if (aadharData.careOf.contains("W/O: ")) {
//                    careOfName = aadharData.careOf.replace("W/O: ", "")
//                } else if (aadharData.careOf.contains("S/O: ")) {
//                    careOfName = aadharData.careOf.replace("S/O: ", "")
//                } else if (aadharData.careOf.contains("S\\/o ")) {
//                    careOfName = aadharData.careOf.replace("S\\/o ", "")
//                } else if (aadharData.careOf.contains("S/O ")) {
//                    careOfName = aadharData.careOf.replace("S/O ", "")
//                } else if (aadharData.careOf.contains("C/O ")) {
//                    careOfName = aadharData.careOf.replace("C/O ", "")
//                } else if (aadharData.careOf.contains("D/O ")) {
//                    careOfName = aadharData.careOf.replace("D/O ", "")
//                } else if (aadharData.careOf.contains("W/O ")) {
//                    careOfName = aadharData.careOf.replace("W/O ", "")
//                } else if (aadharData.careOf.contains("S/o ")) {
//                    careOfName = aadharData.careOf.replace("S/o ", "")
//                } else if (aadharData.careOf.contains("D/o ")) {
//                    careOfName = aadharData.careOf.replace("D/o ", "")
//                } else if (aadharData.careOf.contains("W/o ")) {
//                    careOfName = aadharData.careOf.replace("W/o ", "")
//                } else if (aadharData.careOf.contains("C/o ")) {
//                    careOfName = aadharData.careOf.replace("C/o ", "")
//                } else {
//                    careOfName = aadharData.careOf
//                }
//
//                val parts = careOfName.trim().split("\\s+".toRegex())
//                val firstRAadhaarName: String
//                val lastRAadhaarName = parts.last()
//                var middleRAadhaarName = ""
//                if (parts.size > 3) {
//                    firstRAadhaarName = parts.first() + " " + parts[1]
//                    middleRAadhaarName = parts[2]
//                } else {
//                    firstRAadhaarName = parts.first()
//                    if (parts.size > 2) {
//                        middleRAadhaarName = parts[1]
//                    }
//                }
//
//                binding.firstNameRelLl.setText(firstRAadhaarName)
//                binding.lastNameRelLl.setText(lastRAadhaarName)
//                binding.mdlNameRelLl.setText(middleRAadhaarName)
//            }
//
//            if (Utility.isNotNullEmpty(aadharData.gender)) {
//                when (aadharData.gender) {
//                    "M" -> {
//                        selectedGenderValue = "1"
//                        binding.radioMale.isChecked = true
//                        binding.radioFemale.isChecked = false
//                        binding.radiotrans.isChecked = false
//                        binding.radioMale.isEnabled = false
//                        binding.radioFemale.isEnabled = false
//                        binding.radiotrans.isEnabled = false
//                    }
//
//                    "F" -> {
//                        selectedGenderValue = "2"
//                        binding.radioMale.isChecked = false
//                        binding.radioFemale.isChecked = true
//                        binding.radiotrans.isChecked = false
//                        binding.radioMale.isEnabled = false
//                        binding.radioFemale.isEnabled = false
//                        binding.radiotrans.isEnabled = false
//                    }
//
//                    else -> {
//                        selectedGenderValue = "0"
//                        binding.radioMale.isChecked = false
//                        binding.radioFemale.isChecked = false
//                        binding.radiotrans.isChecked = true
//                        binding.radioMale.isEnabled = false
//                        binding.radioFemale.isEnabled = false
//                        binding.radiotrans.isEnabled = false
//                    }
//                }
//            } else {
//                binding.radioMale.isEnabled = true
//                binding.radioFemale.isEnabled = true
//                binding.radiotrans.isEnabled = true
//            }
//
//            if (Utility.isNotNullEmpty(aadharData.phone) && aadharData.phone > 0) {
//                binding.txtAltMob.text = session.getPrefsData(LanguageConstants.ApplicantMobNo, getString(R.string.applicant_mobile_no))
//                binding.txtAlternativeNumber.setText(aadharData.phone.toString())
//                binding.txtAlternativeNumber.isFocusable = false
//                binding.txtAlternativeNumber.isEnabled = false
//            } else {
//                binding.txtAltMob.text = session.getPrefsData(LanguageConstants.applicant_mobile_as_aadhaar, getString(R.string.applicant_mobile_as_per_aadhaar)) + " *"
//                binding.txtAlternativeNumber.isFocusable = true
//                binding.txtAlternativeNumber.isEnabled = true
//            }
//
//            if (Utility.isNotNullEmpty(aadharData.dob)) {
//                binding.txtDobVal.text = aadharData.dob
//                binding.txtDobVal.isClickable = false
//                binding.txtDobVal.isEnabled = false
//                val parts = aadharData.dob.trim().split("-".toRegex())
//                calculatedAge = getAge(parts[0].toInt(), parts[1].toInt(), parts[2].toInt())
//            } else {
//                binding.txtDobVal.isClickable = true
//                binding.txtDobVal.isEnabled = true
//            }

            if (Utility.isNotNullEmpty(adharData.name)) {
                val parts = adharData.name!!.trim().split("\\s+".toRegex())
                val firstAadhaarName = parts.first()
                val lastAadhaarName = parts.last()
                var middleAadhaarName = ""
                if (parts.size > 2) {
                    middleAadhaarName = parts[1]
                }

                binding.firstNameLl.setText(firstAadhaarName)
                binding.lastNameLl.setText(lastAadhaarName)
                binding.mdlNameLl.setText(middleAadhaarName)
                binding.txtFullNameVal.setText(adharData.name)

//                binding.firstNameLl.focusable = View.NOT_FOCUSABLE
//                binding.lastNameLl.focusable = View.NOT_FOCUSABLE
//                binding.mdlNameLl.focusable = View.NOT_FOCUSABLE
//                binding.txtFullNameVal.focusable = View.NOT_FOCUSABLE
//                binding.firstNameLl.isEnabled = false
//                binding.lastNameLl.isEnabled = false
//                binding.mdlNameLl.isEnabled = false
//                binding.txtFullNameVal.isEnabled = false

            } else {
                binding.firstNameLl.focusable = View.FOCUSABLE
                binding.lastNameLl.focusable = View.FOCUSABLE
                binding.mdlNameLl.focusable = View.FOCUSABLE
                binding.txtFullNameVal.focusable = View.FOCUSABLE
                binding.firstNameLl.isEnabled = true
                binding.lastNameLl.isEnabled = true
                binding.mdlNameLl.isEnabled = true
                binding.txtFullNameVal.isEnabled = true
            }

            if (Utility.isNotNullEmpty(adharData.careOf)) {
                val careOfName: String
                if (adharData.careOf.contains("C/O: ")) {
                    careOfName = adharData.careOf.replace("C/O: ", "")
                } else if (adharData.careOf.contains("D/O: ")) {
                    careOfName = adharData.careOf.replace("D/O: ", "")
                } else if (adharData.careOf.contains("W/O: ")) {
                    careOfName = adharData.careOf.replace("W/O: ", "")
                } else if (adharData.careOf.contains("S/O: ")) {
                    careOfName = adharData.careOf.replace("S/O: ", "")
                } else if (adharData.careOf.contains("S\\/o ")) {
                    careOfName = adharData.careOf.replace("S\\/o ", "")
                } else if (adharData.careOf.contains("S/O ")) {
                    careOfName = adharData.careOf.replace("S/O ", "")
                } else if (adharData.careOf.contains("C/O ")) {
                    careOfName = adharData.careOf.replace("C/O ", "")
                } else if (adharData.careOf.contains("D/O ")) {
                    careOfName = adharData.careOf.replace("D/O ", "")
                } else if (adharData.careOf.contains("W/O ")) {
                    careOfName = adharData.careOf.replace("W/O ", "")
                } else if (adharData.careOf.contains("S/o ")) {
                    careOfName = adharData.careOf.replace("S/o ", "")
                } else if (adharData.careOf.contains("D/o ")) {
                    careOfName = adharData.careOf.replace("D/o ", "")
                } else if (adharData.careOf.contains("W/o ")) {
                    careOfName = adharData.careOf.replace("W/o ", "")
                } else if (adharData.careOf.contains("C/o ")) {
                    careOfName = adharData.careOf.replace("C/o ", "")
                } else {
                    careOfName = adharData.careOf
                }

                val parts = careOfName.trim().split("\\s+".toRegex())
                val firstRAadhaarName: String
                val lastRAadhaarName = parts.last()
                var middleRAadhaarName = ""
                if (parts.size > 3) {
                    firstRAadhaarName = parts.first() + " " + parts[1]
                    middleRAadhaarName = parts[2]
                } else {
                    firstRAadhaarName = parts.first()
                    if (parts.size > 2) {
                        middleRAadhaarName = parts[1]
                    }
                }

                binding.firstNameRelLl.setText(firstRAadhaarName)
                binding.lastNameRelLl.setText(lastRAadhaarName)
                binding.mdlNameRelLl.setText(middleRAadhaarName)
            }

            if (Utility.isNotNullEmpty(adharData.gender)) {
                when (adharData.gender) {
                    "M" -> {
                        selectedGenderValue = "1"
                        binding.radioMale.isChecked = true
                        binding.radioFemale.isChecked = false
                        binding.radiotrans.isChecked = false
                        binding.radioMale.isEnabled = false
                        binding.radioFemale.isEnabled = false
                        binding.radiotrans.isEnabled = false
                    }

                    "F" -> {
                        selectedGenderValue = "2"
                        binding.radioMale.isChecked = false
                        binding.radioFemale.isChecked = true
                        binding.radiotrans.isChecked = false
                        binding.radioMale.isEnabled = false
                        binding.radioFemale.isEnabled = false
                        binding.radiotrans.isEnabled = false
                    }

                    else -> {
                        selectedGenderValue = "0"
                        binding.radioMale.isChecked = false
                        binding.radioFemale.isChecked = false
                        binding.radiotrans.isChecked = true
                        binding.radioMale.isEnabled = false
                        binding.radioFemale.isEnabled = false
                        binding.radiotrans.isEnabled = false
                    }
                }
            } else {
                binding.radioMale.isEnabled = true
                binding.radioFemale.isEnabled = true
                binding.radiotrans.isEnabled = true
            }

            if (Utility.isNotNullEmpty(adharData.phone) && adharData.phone > 0) {
                binding.txtAltMob.text = session.getPrefsData(LanguageConstants.ApplicantMobNo, getString(R.string.applicant_mobile_no))
                binding.txtAlternativeNumber.setText(adharData.phone.toString())
                binding.txtAlternativeNumber.isFocusable = false
                binding.txtAlternativeNumber.isEnabled = false
            } else {
                //binding.txtAltMob.text = session.getPrefsData(LanguageConstants.applicant_mobile_as_aadhaar, getString(R.string.applicant_mobile_as_per_aadhaar)) + " *"
                binding.txtAltMob.text = getString(R.string.applicant_mobile_as_per_aadhaar)
                binding.txtAlternativeNumber.isFocusable = true
                binding.txtAlternativeNumber.isEnabled = true
            }

            if (Utility.isNotNullEmpty(adharData.dob)) {
                binding.txtDobVal.text = adharData.dob
                binding.txtDobVal.isClickable = false
                binding.txtDobVal.isEnabled = false
                val parts = adharData.dob.trim().split("-".toRegex())
                calculatedAge = getAge(parts[0].toInt(), parts[1].toInt(), parts[2].toInt())
            } else {
                binding.txtDobVal.isClickable = true
                binding.txtDobVal.isEnabled = true
            }
        } else {
            binding.firstNameLl.focusable = View.FOCUSABLE
            binding.lastNameLl.focusable = View.FOCUSABLE
            binding.mdlNameLl.focusable = View.FOCUSABLE
            binding.txtFullNameVal.focusable = View.FOCUSABLE
            binding.radioMale.isEnabled = true
            binding.radioFemale.isEnabled = true
            binding.radiotrans.isEnabled = true
            binding.txtDobVal.isClickable = true
            binding.txtDobVal.isEnabled = true
            binding.firstNameLl.isEnabled = true
            binding.lastNameLl.isEnabled = true
            binding.mdlNameLl.isEnabled = true
            binding.txtFullNameVal.isEnabled = true
            binding.txtAlternativeNumber.isEnabled = true
        }
    }

    private fun popUpMessage(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text =
                session.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
                session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = session.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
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
        val bloodGroupNameList: ArrayList<String> = ArrayList()
        var getDefaultBloodGr: Int = -1
        for (i in bloodGroupList.indices) {
            bloodGroupNameList.addAll(listOf(bloodGroupList[i].bloodGroupName))
            if (bloodGroupList[i].bloodGroupName == "Unknown")
                getDefaultBloodGr = i
        }

        val arrayAdapter =
                ArrayAdapter(this, android.R.layout.simple_spinner_item, bloodGroupNameList)
        arrayAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        )
        binding.spnBloodGrp.adapter = arrayAdapter
        if (getDefaultBloodGr != -1)
            binding.spnBloodGrp.setSelection(getDefaultBloodGr)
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
        val eduQualName: ArrayList<String> = ArrayList()
        var getDefaultEdu: Int = -1
        for (i in educationQualList.indices) {
            eduQualName.addAll(listOf(educationQualList[i].qualificationName))
            if (educationQualList[i].qualificationCode == "999")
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
        val countryListName: ArrayList<String> = ArrayList()
        var getDefaultCountry: Int = -1
        for (i in countryList.indices) {
            countryListName.addAll(listOf(countryList[i].countryName))
            if (countryList[i].countryName == "INDIA") {
                getDefaultCountry = i
            }
        }

        val arrayAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, countryListName)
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

    //Create Relation Data
    private fun createRelationData() {

        relationList.add(0, Relationship("0", "Select Relation"))
        relationList.add(1, Relationship("F", "Father"))
        relationList.add(2, Relationship("M", "Mother"))
        relationList.add(3, Relationship("H", "Husband"))
        relationList.add(4, Relationship("G", "Guardian"))

        val relationAdapter = RelationshipAdapter(this, relationList)
        binding.relationSpinner.adapter = relationAdapter
    }

    @SuppressLint("SetTextI18n", "InflateParams", "NewApi")
    private fun initUI() {
        sarthiSession = SarthiSession(this@PersonalDetailsScreen)
        binding.mHeader.serviceLabel.text = sarthiSession.getName()

        binding.mHeader.backIcon.setOnClickListener {
            goBackPopup("Are you sure want to go back ?")
        }

        if (Utility.isNotNullEmpty(alreadyMobileNo)) {
            binding.txtAlternativeNumber.setText(alreadyMobileNo)
            binding.txtAlternativeNumber.focusable = View.NOT_FOCUSABLE
        } else {
            binding.txtAlternativeNumber.setText("")
            binding.txtAlternativeNumber.focusable = View.FOCUSABLE
        }

        val dateSetListener =
                DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                    cal.set(Calendar.YEAR, year)
                    cal.set(Calendar.MONTH, monthOfYear)
                    cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                    val day = DateFormat.format("dd", cal.time) as String
                    val month = DateFormat.format("MM", cal.time) as String
                    val yearValue = DateFormat.format("yyyy", cal.time) as String
                    formattedDate = "$day-$month-$yearValue"
                    binding.txtDobVal.text = "$day-$month-$yearValue"
                    calculatedAge = getAge(day.toInt(), month.toInt(), yearValue.toInt())
                }

        binding.txtDobVal.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                    this,
                    dateSetListener,
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            )

            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)

        }

        binding.ageEt.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                if (s!!.length > 1) {
                    val c = Calendar.getInstance()
                    c.add(Calendar.YEAR, -(s.toString()).toInt())
                    c.add(Calendar.MONTH, +1)
                    val year = c.get(Calendar.YEAR)
                    val month = c.get(Calendar.MONTH)
                    val day = c.get(Calendar.DAY_OF_MONTH)
                    binding.txtDobVal.text = "$day-$month-$year"
                }
            }
        })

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

        binding.firstNameLl.addTextChangedListener(
                object : TextWatcher {
                    override fun beforeTextChanged(
                            s: CharSequence?,
                            start: Int,
                            count: Int,
                            after: Int
                    ) {

                    }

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

        binding.idNextService.setOnClickListener {
            var lastFourEnterNo = ""
            if (binding.txtAlternativeNumber.text.toString().length > 8) {
                lastFourEnterNo = binding.txtAlternativeNumber.text.toString().substring(binding.txtAlternativeNumber.text.toString().length - 4, binding.txtAlternativeNumber.text.toString().length)
            }
            if (binding.firstNameLl.text.toString().isEmpty()) {
                Toast.makeText(
                        this,
                        session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                                getString(R.string.enter_first_name)
                        ),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (binding.firstNameLl.text!!.length < 3) {
                Toast.makeText(
                        this,
                        session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_VALID_FIRST_NAME,
                                getString(R.string.enter_valid_first_name)
                        ),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (binding.lastNameLl.text.toString().isEmpty()) {
                Toast.makeText(
                        this,
                        session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_LAST_NAME,
                                getString(R.string.enter_last_name)
                        ),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (binding.lastNameLl.text!!.length < 3) {
                Toast.makeText(
                        this,
                        session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_VALID_LAST_NAME,
                                getString(R.string.enter_valid_last_name)
                        ),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtFullNameVal.text.isEmpty()) {
                Toast.makeText(
                        this,
                        session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_FULL_NAME,
                                getString(R.string.enter_full_name)
                        ),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (selectedRelationCode
                            .equals("0", true)
            ) {
                Toast.makeText(
                        this,
                        session.getPrefsData(LanguageConstants.pls_enter_relation, getString(R.string.error_select_relation)),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (binding.firstNameRelLl.text.toString().isEmpty()) {
                Toast.makeText(
                        this,
                        session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_REL_FIRST_NAME,
                                getString(R.string.rel_first_name)
                        ),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (binding.firstNameRelLl.text!!.length < 3) {
                Toast.makeText(
                        this,
                        session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_REL_VALID_FIRST_NAME,
                                getString(R.string.rel_valid_first_name)
                        ),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (binding.lastNameRelLl.text.toString().isEmpty()) {
                Toast.makeText(
                        this,
                        session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_REL_LAST_NAME,
                                getString(R.string.rel_last_name)
                        ),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (binding.lastNameRelLl.text!!.length < 3) {
                Toast.makeText(
                        this,
                        session.getPrefsData(
                                LanguageConstants.PLEASE_ENTER_REL_VALID_LAST_NAME,
                                getString(R.string.rel_valid_last_name)
                        ),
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
                        session.getPrefsData(
                                LanguageConstants.KINDLY_ENTER_BD,
                                getString(R.string.please_enter_bd)
                        ),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (calculatedAge < 18) {
                Toast.makeText(
                        this,
                        session.getPrefsData(LanguageConstants.AgeAbove18, getString(R.string.error_age)),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (selectedCountryCode == "") {
                Toast.makeText(
                        this,
                        session.getPrefsData(
                                LanguageConstants.EDIT_DL_SERV_SELC_COUNTRY,
                                getString(R.string.select_country)
                        ),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (selectedEduQualificationCode == "") {
                Toast.makeText(
                        this,
                        session.getPrefsData(
                                LanguageConstants.PLEASE_SELECT_EDUCATION,
                                getString(R.string.select_education)),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (selectedBloodGroup == "" || selectedBloodGroup.equals(
                            "Select Blood Group",
                            true
                    )
            ) {
                Toast.makeText(
                        this,
                        session.getPrefsData(LanguageConstants.PLEASE_SELECT_BG,
                                getString(R.string.select_bg)),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtAlternativeNumber.text.toString().isEmpty()) {
                Toast.makeText(
                        this,
                        session.getPrefsData(LanguageConstants.LABEL_, getString(R.string.enter_mobile_no)),
                        Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtAlternativeNumber.text.toString().length < 9) {
                Toast.makeText(
                        this,
                        session.getPrefsData(LanguageConstants.LABEL_, getString(R.string.enter_mobile_no)),
                        Toast.LENGTH_SHORT
                ).show()
            }
            else if (haveAadhaarData && adharData.phone == 0 && (lastFourEnterNo != aadhaarLastFourDigitMobileNo)) {
                Toast.makeText(
                    this,
                    session.getPrefsData(LanguageConstants.valid_aadhaar_mobile_no, getString(R.string.applicant_aadhaar_mobile_error)),
                    Toast.LENGTH_SHORT
                ).show()
            }
            // new API changes
//            else if (haveAadhaarData && aadharData.phone == 0 && (lastFourEnterNo != aadhaarLastFourDigitMobileNo)) {
//                Toast.makeText(
//                        this,
//                        session.getPrefsData(LanguageConstants.valid_aadhaar_mobile_no, getString(R.string.applicant_aadhaar_mobile_error)),
//                        Toast.LENGTH_SHORT
//                ).show()
//            }

            /*else if (binding.txtEmerMobNumber.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    session.getPrefsData(LanguageConstants.ValidEmergencyMobileNo, getString(R.string.error_emergency_no)),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtEmerMobNumber.text.toString().length < 9) {
                Toast.makeText(
                    this,
                    session.getPrefsData(LanguageConstants.ValidEmergencyMobileNo, getString(R.string.error_emergency_no)),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtMarksVal.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    session.getPrefsData(LanguageConstants.EnterIdMark1, getString(R.string.error_identification_mark_1)),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (binding.txtMarksValTwo.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    session.getPrefsData(LanguageConstants.EnterIdMark1, getString(R.string.error_identification_mark_2)),
                    Toast.LENGTH_SHORT
                ).show()
            }*/ else {
                val intent = Intent(this@PersonalDetailsScreen, LearnerLicenceAddressScreen::class.java)
                intent.putExtra("stateCd", selectedStateCd)
                intent.putExtra("rtoCd", selectedRtoCd)
                intent.putExtra("rtoName", selectedRtoName)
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
                intent.putExtra("landlineNo", binding.txtLandlineNumberVal.text.toString())
                intent.putExtra("emailId", binding.txtEmailIdVal.text.toString())
                intent.putExtra("applicantMobileNo", binding.txtAlternativeNumber.text.toString())
                intent.putExtra("altMobileNo", binding.txtEmerMobNumber.text.toString())
                intent.putExtra("identificationMark1", binding.txtMarksVal.text.toString())
                intent.putExtra("identificationMark2", binding.txtMarksValTwo.text.toString())
                intent.putExtra("enteredAge", calculatedAge)
                intent.putExtra("campDesc", cmCampDesc)
                intent.putExtra("cmType", cmType)
                if (haveAadhaarData) {
                    // new API changes
                    //intent.putExtra("aadharData", aadharData)
                    intent.putExtra("aadharData", adharData)
                    Log.d("adhar_pht", adharData.pht)
                    intent.putExtra("ekycId", ekycID)
                    intent.putExtra("dataFromAadhar", haveAadhaarData)
                }
                startActivity(intent)
            }
        }

        //Reset Data
        binding.reset.setOnClickListener {
            if (intent.getBooleanExtra("dataFromAadhar", false)) {
                binding.relationSpinner.setSelection(0)
                binding.firstNameRelLl.setText("")
                binding.mdlNameRelLl.setText("")
                binding.lastNameRelLl.setText("")
                binding.txtPobVal.setText("")
                binding.spnBirthCon.setSelection(0)
                binding.spnQualification.setSelection(0)
                binding.spnBloodGrp.setSelection(0)
                binding.txtLandlineNumberVal.setText("")
                binding.txtEmailIdVal.setText("")
                binding.txtAlternativeNumber.setText("")
                binding.txtEmerMobNumber.setText("")
                binding.txtMarksVal.setText("")
                binding.txtMarksValTwo.setText("")

            } else {
                binding.firstNameLl.setText("")
                binding.mdlNameLl.setText("")
                binding.lastNameLl.setText("")
                binding.txtFullNameVal.setText("")
                binding.relationSpinner.setSelection(0)
                binding.firstNameRelLl.setText("")
                binding.mdlNameRelLl.setText("")
                binding.lastNameRelLl.setText("")
                binding.txtDobVal.text = ""
                binding.txtPobVal.setText("")
                binding.spnBirthCon.setSelection(0)
                binding.spnQualification.setSelection(0)
                binding.spnBloodGrp.setSelection(0)
                binding.txtLandlineNumberVal.setText("")
                binding.txtEmailIdVal.setText("")
                binding.txtAlternativeNumber.setText("")
                binding.txtEmerMobNumber.setText("")
                binding.txtMarksVal.setText("")
                binding.txtMarksValTwo.setText("")
            }
        }


        binding.infoIv.setOnClickListener {
            val inflater = getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
            val view: View = inflater.inflate(R.layout.dialog_info, null)
            val width = (resources.displayMetrics.widthPixels * 0.85).toInt()
            val popupWindow = PopupWindow(view, width, LayoutParams.WRAP_CONTENT)
            val message = view.findViewById<TextView>(R.id.infoMessageTv)
            val closeIv = view.findViewById<ImageView>(R.id.closeIv)
            closeIv.setOnClickListener {
                popupWindow.dismiss()
            }
            message.text = session.getPrefsData(
                    LanguageConstants.InfoDescription,
                    "If Middle name is more than 6 characters, then middle name could be entered either in First Name or Last Name and will be printed on driving licence"
            )
            popupWindow.showAsDropDown(binding.topHolder, 0, 10)
        }

    }

    fun goBackPopup(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        txt_dialog.text = message

        val okButton = d.findViewById(R.id.pop_up_proceed) as TextView
        okButton.text = "OK"

        okButton.setOnClickListener { finish() }
        val cancelButton = d.findViewById(R.id.pop_up_cancel) as TextView

        cancelButton.setOnClickListener {
            d.dismiss()

        }

        d.show()

    }

    fun getAge(dayOfMonth: Int, month: Int, year: Int): Int {
        return Period.between(
                LocalDate.of(year, month, dayOfMonth),
                LocalDate.now()
        ).years
    }
}