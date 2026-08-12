package com.nic.mparivahan.dlservices.newlearner

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Html
import android.text.format.DateFormat
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.CheckBox
import android.widget.CompoundButton
import android.widget.CompoundButton.OnCheckedChangeListener
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormFactory
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormRepo
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormVM
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitInterface
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitRequest
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormElRepo
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligFactory
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligVM
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormOneRequest
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FromEligCheck
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.DOEkycX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.NewDlScreen.Modal.DrivingSchoolDetRequestModal
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.databinding.ActivityNewLearnerTrainingBinding
import com.nic.mparivahan.dlservices.AppCatAdapter
import com.nic.mparivahan.dlservices.data.model.AppCatPojo
import com.nic.mparivahan.dlservices.newlearner.DataClass.LlDrivingSchoolDetRequestModal
import com.nic.mparivahan.dlservices.ui.newlearner.DataClass.LearnerLicenceClasDatasModal
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLLRepository
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLearnerLicenceViewModal
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLLServices
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLlServiceFactory
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import org.json.JSONArray
import org.json.JSONObject
import java.lang.reflect.Type
import java.util.Calendar

class LearnerLicenseTrainingScreen : AppCompatActivity(), OnCheckedChangeListener {

    private lateinit var learnerLicenceVM: NewLearnerLicenceViewModal
    private lateinit var binding: ActivityNewLearnerTrainingBinding
    private lateinit var pDialog: ProgressDialog
    private lateinit var session: LanguageKeySession
    private lateinit var service: NewLLServices
    private lateinit var sarthiSession: SarthiSession
    private var serviceClass: ArrayList<LearnerLicenceClasDatasModal> = ArrayList()
    private var selectedServiceClass: ArrayList<LearnerLicenceClasDatasModal> = ArrayList()
    private var selectedServiceId: ArrayList<Int> = ArrayList()
    private var apiSelectedServiceId: kotlin.collections.ArrayList<String> = ArrayList()
    private var apiSelectedServiceName: kotlin.collections.ArrayList<String> = ArrayList()
    private var dlStatusList: ArrayList<String> = ArrayList()
    private var cal = Calendar.getInstance()
    private var selectedDonationValue = "true"
    private lateinit var pref: SharedPreferences

    private var addedDSchoolData: ArrayList<DrivingSchoolDetRequestModal> = ArrayList()

    //Form 1 check

    lateinit var mFormEligVM: FormEligVM
    lateinit var mFormsInterface: FromEligCheck
    lateinit var mSubmitFormVM: SubmitFormVM
    lateinit var mSubmitInterface: SubmitInterface
    var form1FlagDLserReq: String = MultiServiceConstants.N
    var submitFormOne: String = MultiServiceConstants.N
    var aString: String = ""
    var bString: String = ""
    var cString: String = ""
    var dString: String = ""
    var eString: String = ""
    var fString: String = ""
    var gString: String = "N"

    //Previous Activity Data
    private var stateCd = ""
    private var rtoCd = ""
    private var rtoName = ""
    private var applicantFName = ""
    private var applicantMName = ""
    private var applicantLName = ""
    private var fullName = ""
    private var relationShipCd = ""
    private var relationFName = ""
    private var relationMName = ""
    private var relationLName = ""
    private var gender = ""
    private var dob = ""
    private var placeOfBirth = ""
    private var country = ""
    private var eduQualification = ""
    private var bloodGroup = ""
    private var mobileNo = ""
    private var emailID = ""
    private var altMobileNo = ""
    private var idMark1 = ""
    private var idMark2 = ""
    private var landlineNo = ""
    private var enteredAge = 0
    private var presState = ""
    private var presDistrict = ""
    private var presSubDistrict = ""
    private var presVillOrTownCode = ""
    private var presHouseNo = ""
    private var presStreet = ""
    private var presLandmark = ""
    private var presPinCode = ""
    private var presSelectedVillOrTownCd = ""
    private var presStayYear = ""
    private var presStayMonth = ""
    private var permState = ""
    private var permDistrict = ""
    private var permSubDistrict = ""
    private var permVillOrTownCode = ""
    private var permHouseNo = ""
    private var permStreet = ""
    private var permLandmark = ""
    private var permPinCode = ""
    private var permSelectedVillOrTownCd = ""
    var appCategory: String = "G"
    var appCategoryForApi: String = ""
    private var cmCampDesc: String = ""
    private var cmType: String = ""

    private lateinit var aadharData: Aadarkyc.DOEkyc
    private var ekycID: Long = 0
    private var haveAadhaarData = false
    private var aadhaarPhoto = ""
    private var form1Submitted = false
    private var form1Visible = false
    private var form1DecChecked = ""

    private lateinit var adharData: DOEkycX

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewLearnerTrainingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        session = LanguageKeySession(this@LearnerLicenseTrainingScreen)
        pDialog = ProgressDialog(this@LearnerLicenseTrainingScreen)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                MultiServiceConstants.pls_wait
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        pref = getSharedPreferences(MultiServiceConstants.AddLLVehicleClass, MODE_PRIVATE)
        LanguageChange.learnerLicenceTrainingScreen(this, binding)
        getIntentData()
        createDlStatusData()
        initUI()
        appCategoryFun()

        formInstance()

        //Get Response of learner licence class

        learnerLicenceVM.responseModal.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()
                if (it.statusCode.equals(MultiServiceConstants.DZ, true)) {
                    serviceClass = ArrayList()
                    serviceClass = it.llCovs!!

                    if (serviceClass.size > 0) {
                        setUpDynamicLearnerClass(serviceClass)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        learnerLicenceVM.submittedLLModal.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()

            if (it.status_desc == MultiServiceConstants.Success) {
                val intent =
                    Intent(this@LearnerLicenseTrainingScreen, LLApplicationScreen::class.java)
                intent.putExtra(
                    MultiServiceConstants.appNumber,
                    it.NewLLAcknowledgement!![0].applicationNo
                )
                intent.putExtra(MultiServiceConstants.dobValue, it.NewLLAcknowledgement[0].dob)
                intent.putExtra(MultiServiceConstants.rtoCd, rtoCd)
                intent.putExtra(MultiServiceConstants.stateCd, stateCd)
                intent.putExtra(MultiServiceConstants.mobileNo, mobileNo)
                intent.putExtra(MultiServiceConstants.rtoName, rtoName)
                intent.putExtra(MultiServiceConstants.aadharPhoto, aadhaarPhoto)
                startActivity(intent)
                finish()
            } else if (it.status_desc.equals("failure", true)) {
                if (Utility.isNotNullEmpty(it.NewLLAcknowledgement!![0].vehicleClassError)) {
                    popUpErrorMsg(
                        this@LearnerLicenseTrainingScreen,
                        it.NewLLAcknowledgement[0].vehicleClassError
                    )
                } else if (Utility.isNotNullEmpty(it.NewLLAcknowledgement[0].validLocationError)) {
                    popUpErrorMsg(
                        this@LearnerLicenseTrainingScreen,
                        it.NewLLAcknowledgement[0].validLocationError
                    )
                } else if (Utility.isNotNullEmpty(it.NewLLAcknowledgement[0].same_mob_error)) {
                    popUpErrorMsg(
                        this@LearnerLicenseTrainingScreen,
                        it.NewLLAcknowledgement[0].same_mob_error
                    )
                } else if (Utility.isNotNullEmpty(it.NewLLAcknowledgement[0].nameMismatchError)) {
                    popUpErrorMsg(
                        this@LearnerLicenseTrainingScreen,
                        it.NewLLAcknowledgement[0].nameMismatchError
                    )
                } else if (Utility.isNotNullEmpty(it.NewLLAcknowledgement[0].validSubDistrictInPermanent)) {
                    popUpErrorMsg(
                        this@LearnerLicenseTrainingScreen,
                        it.NewLLAcknowledgement[0].validSubDistrictInPermanent
                    )
                } else if (Utility.isNotNullEmpty(it.NewLLAcknowledgement[0].freshLLNotSaved)) {
                    popUpErrorMsg(
                        this@LearnerLicenseTrainingScreen,
                        it.NewLLAcknowledgement[0].freshLLNotSaved
                    )
                } else if (Utility.isNotNullEmpty(it.NewLLAcknowledgement[0].bloodGroupError)) {
                    popUpErrorMsg(
                        this@LearnerLicenseTrainingScreen,
                        it.NewLLAcknowledgement[0].bloodGroupError
                    )
                } else if (Utility.isNotNullEmpty(it.NewLLAcknowledgement[0].mobileError)) {
                    popUpErrorMsg(
                        this@LearnerLicenseTrainingScreen,
                        it.NewLLAcknowledgement[0].mobileError
                    )
                }
            } else {
                Toast.makeText(
                    this@LearnerLicenseTrainingScreen,
                    MultiServiceConstants.Service_temporary_unavailable,
                    Toast.LENGTH_LONG
                ).show()
            }

        }

        learnerLicenceVM.errorM.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
            Toast.makeText(
                this@LearnerLicenseTrainingScreen,
                session.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    MultiServiceConstants.Service_temporary_unavailable
                ),
                Toast.LENGTH_SHORT
            ).show()
        }

        mSubmitFormVM.mSubmitResponse.observe(this) {
            if (it.status_desc.equals("Success", true)) {
                form1Submitted = true
                try {
                    if (it.foneObject[0].msg != "")
                        Toast.makeText(this, it.foneObject[0].msg, Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    e.printStackTrace()
                }

            } else if (it.status_desc.equals(MultiServiceConstants.Failure, true)) {
                form1Submitted = false
                try {
                    if (it.foneObject[0].msg != "")
                        popUpErrorMsg(this, it.foneObject[0].msg)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    private fun appCategoryFun() {
        val mAppCatPojo = ArrayList<AppCatPojo>()

        mAppCatPojo.add(
            0,
            AppCatPojo(MultiServiceConstants.ZERO, MultiServiceConstants.Select_Category)
        )
        mAppCatPojo.add(1, AppCatPojo(MultiServiceConstants.G, MultiServiceConstants.General))
        mAppCatPojo.add(2, AppCatPojo(MultiServiceConstants.R, MultiServiceConstants.Repatriate))
        mAppCatPojo.add(3, AppCatPojo(MultiServiceConstants.T, MultiServiceConstants.Refugees))
        mAppCatPojo.add(4, AppCatPojo(MultiServiceConstants.X, MultiServiceConstants.Ex_Servicemen))
        mAppCatPojo.add(5, AppCatPojo(MultiServiceConstants.F, MultiServiceConstants.for_dip))
        mAppCatPojo.add(6, AppCatPojo(MultiServiceConstants.D, MultiServiceConstants.for_for))
        mAppCatPojo.add(7, AppCatPojo(MultiServiceConstants.O, MultiServiceConstants.OCI))
        mAppCatPojo.add(
            8,
            AppCatPojo(MultiServiceConstants.P, MultiServiceConstants.Differently_Abled)
        )


        val catAdapter = AppCatAdapter(this, mAppCatPojo as ArrayList<AppCatPojo?>?)
        binding.spnAppCat.adapter = catAdapter

        for (counter in 0 until mAppCatPojo.size) {
            if (sarthiSession.getAppCatValue().trim() == mAppCatPojo[counter].appCode.trim()) {
                binding.spnAppCat.setSelection(counter)
                break
            }
        }

        binding.spnAppCat.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                appCategory = mAppCatPojo[i].appCode
                appCategoryForApi = mAppCatPojo[i].appCode
                getLearnerLicenceClass()
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }
    }

    private fun getIntentData() {
        stateCd = intent.getStringExtra(MultiServiceConstants.stateCd)!!
        rtoCd = intent.getStringExtra(MultiServiceConstants.rtoCd)!!
        rtoName = intent.getStringExtra(MultiServiceConstants.rtoName)!!
        applicantFName = intent.getStringExtra(MultiServiceConstants.applicantFName)!!
        applicantMName = intent.getStringExtra(MultiServiceConstants.applicantMName)!!
        applicantLName = intent.getStringExtra(MultiServiceConstants.applicantLName)!!
        fullName = intent.getStringExtra(MultiServiceConstants.fullName)!!
        relationShipCd = intent.getStringExtra(MultiServiceConstants.relationship)!!
        relationFName = intent.getStringExtra(MultiServiceConstants.relationFName)!!
        relationMName = intent.getStringExtra(MultiServiceConstants.relationMName)!!
        relationLName = intent.getStringExtra(MultiServiceConstants.relationLName)!!
        gender = intent.getStringExtra(MultiServiceConstants.gender)!!
        dob = intent.getStringExtra(MultiServiceConstants.dob)!!
        placeOfBirth = intent.getStringExtra(MultiServiceConstants.placeOfBirth)!!
        country = intent.getStringExtra(MultiServiceConstants.country)!!
        eduQualification = intent.getStringExtra(MultiServiceConstants.educationQualification)!!
        bloodGroup = intent.getStringExtra(MultiServiceConstants.bloodGroup)!!
        mobileNo = intent.getStringExtra(MultiServiceConstants.applicantMobileNo)!!
        emailID = intent.getStringExtra(MultiServiceConstants.emailId)!!
        altMobileNo = intent.getStringExtra(MultiServiceConstants.altMobileNo)!!
        landlineNo = intent.getStringExtra(MultiServiceConstants.landlineNo)!!
        idMark1 = intent.getStringExtra(MultiServiceConstants.identificationMark1)!!
        idMark2 = intent.getStringExtra(MultiServiceConstants.identificationMark2)!!
        enteredAge = intent.getIntExtra(MultiServiceConstants.enteredAge, 0)
        //From Address class
        presState = intent.getStringExtra(MultiServiceConstants.presState)!!
        presDistrict = intent.getStringExtra(MultiServiceConstants.presDistrict)!!
        presSubDistrict = intent.getStringExtra(MultiServiceConstants.presSubDistrict)!!
        presVillOrTownCode = intent.getStringExtra(MultiServiceConstants.presVillageOrTown)!!
        presSelectedVillOrTownCd =
            intent.getStringExtra(MultiServiceConstants.preSelectedVillOrTown)!!
        presHouseNo = intent.getStringExtra(MultiServiceConstants.presHouseNo)!!
        presStreet = intent.getStringExtra(MultiServiceConstants.presStreet)!!
        presLandmark = intent.getStringExtra(MultiServiceConstants.presLocation)!!
        presPinCode = intent.getStringExtra(MultiServiceConstants.presPincode)!!
        presStayYear = intent.getStringExtra(MultiServiceConstants.year)!!
        presStayMonth = intent.getStringExtra(MultiServiceConstants.month)!!

        permState = intent.getStringExtra(MultiServiceConstants.perState)!!
        permDistrict = intent.getStringExtra(MultiServiceConstants.perDistrict)!!
        permSubDistrict = intent.getStringExtra(MultiServiceConstants.perSubDistrict)!!
        permVillOrTownCode = intent.getStringExtra(MultiServiceConstants.permVillageOrTown)!!
        permSelectedVillOrTownCd =
            intent.getStringExtra(MultiServiceConstants.permSelectedVillOrTown)!!
        permHouseNo = intent.getStringExtra(MultiServiceConstants.perHouseNo)!!
        permStreet = intent.getStringExtra(MultiServiceConstants.perStreet)!!
        permLandmark = intent.getStringExtra(MultiServiceConstants.perLocation)!!
        permPinCode = intent.getStringExtra(MultiServiceConstants.perPinCode)!!
        cmCampDesc = intent.getStringExtra("campDesc")!!
        cmType = intent.getStringExtra("cmType")!!

        if (intent.hasExtra(MultiServiceConstants.dataFromAadhar) && intent.getBooleanExtra(
                MultiServiceConstants.dataFromAadhar,
                false
            )
        ) {
            // new API changes
            //aadharData = intent.getParcelableExtra(MultiServiceConstants.aadharData)!!
            adharData = intent.getSerializableExtra(MultiServiceConstants.aadharData) as DOEkycX
            ekycID = intent.getLongExtra(MultiServiceConstants.ekycId, 0)
            haveAadhaarData = intent.getBooleanExtra(MultiServiceConstants.dataFromAadhar, false)
            //adharData = aadharData.pht
            aadhaarPhoto = adharData.pht

            Log.d("adhar_pht0000", adharData.pht)
            Log.d("adhar_pht", aadhaarPhoto)
        }

    }

    private fun createDlStatusData() {
        dlStatusList.add(0, MultiServiceConstants.Select)
        dlStatusList.add(1, MultiServiceConstants.Convicted)
        dlStatusList.add(2, MultiServiceConstants.Disqualified)
        dlStatusList.add(3, MultiServiceConstants.Cancelled)
        dlStatusList.add(4, MultiServiceConstants.Suspended)
        dlStatusList.add(5, MultiServiceConstants.Revoked)

        val arrayAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, dlStatusList)
        arrayAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        binding.statusSpn.adapter = arrayAdapter

    }

    private fun setUpDynamicLearnerClass(serviceClass: ArrayList<LearnerLicenceClasDatasModal>) {
        binding.selectLearnerClassLl.removeAllViews()
        apiSelectedServiceId = ArrayList()
        apiSelectedServiceName = ArrayList()
        selectedServiceId = ArrayList()
        selectedServiceClass = ArrayList()
        for (i in serviceClass.indices) {
            val linearLayout = LinearLayout(this@LearnerLicenseTrainingScreen)
            linearLayout.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            linearLayout.orientation = LinearLayout.VERTICAL
            val checkBox = CheckBox(this)
            checkBox.setOnCheckedChangeListener(this)
            checkBox.id = serviceClass[i].covCode.toInt()
            checkBox.text = serviceClass[i].covName
            linearLayout.addView(checkBox)
            binding.selectLearnerClassLl.addView(linearLayout)
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        sarthiSession = SarthiSession(this@LearnerLicenseTrainingScreen)
        binding.mHeader.backIcon.setOnClickListener {
            finish()
        }
        binding.mHeader.serviceLabel.text = sarthiSession.getName()
        service = NewLLServices.getInstance(this@LearnerLicenseTrainingScreen)
        learnerLicenceVM = ViewModelProvider(
            this,
            NewLlServiceFactory(NewLLRepository(service))
        )[NewLearnerLicenceViewModal::class.java]
        //getLearnerLicenceClass()

        binding.willToDonateRg.setOnCheckedChangeListener { _, checkedId ->
            val willToDonateRb: RadioButton = findViewById(checkedId)
            if (willToDonateRb.id == R.id.willing_to_donate) {
                selectedDonationValue = MultiServiceConstants.true_flag
                binding.orgMobNumber.visibility = View.VISIBLE
            } else if (willToDonateRb.id == R.id.not_willing_to_donate) {
                selectedDonationValue = MultiServiceConstants.false_flag
                binding.orgMobNumber.visibility = View.GONE
            }
        }

        binding.applicantTrainedFromDSchoolRl.setOnClickListener {
            val intent =
                Intent(this@LearnerLicenseTrainingScreen, AddLLDrivingSchoolActivity::class.java)
            intent.putExtra(MultiServiceConstants.stateCd, stateCd)
            intent.putParcelableArrayListExtra(MultiServiceConstants.addedCov, addedDSchoolData)
            intent.putParcelableArrayListExtra(
                MultiServiceConstants.selectedVehicleClassId,
                selectedServiceClass
            )
            startActivity(intent)
        }

        binding.disqualifiedLicenceCb.setOnCheckedChangeListener { buttonView, isChecked ->
            if (isChecked) {
                binding.disqualificationLl.visibility = View.VISIBLE
            } else {
                binding.disqualificationLl.visibility = View.GONE
            }
        }

        binding.statusSpn.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            @SuppressLint("SetTextI18n")
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                if (!dlStatusList[position].equals(MultiServiceConstants.Select, true)) {
                    binding.fromDate.text =
                        dlStatusList[position] + " " + getString(R.string.from_date_ll)
                    binding.toDate.text =
                        dlStatusList[position] + " " + getString(R.string.to_date_ll)
                    binding.issueAuthority.text =
                        dlStatusList[position] + " " + getString(R.string.issue_authority_sarthi)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
            }

        }

        binding.issueDateEt.setOnClickListener {
            showDatePicker(1)
        }

        binding.fromDateValue.setOnClickListener {
            showDatePicker(2)
        }

        binding.toDateValue.setOnClickListener {
            showDatePicker(3)
        }

        binding.infoIv.setOnClickListener {
            showVehicleInfo()
        }

        binding.nextTv.setOnClickListener {
            if (appCategory == MultiServiceConstants.ZERO) {
                Toast.makeText(
                    this@LearnerLicenseTrainingScreen,
                    session.getPrefsData(
                        LanguageConstants.SEL_APP_CAT,
                        getString(R.string.sel_app_category)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (apiSelectedServiceId.size == 0) {
                Toast.makeText(
                    this@LearnerLicenseTrainingScreen,
                    session.getPrefsData(
                        LanguageConstants.select_one_vehicle_class,
                        getString(R.string.please_select_vehicle_class)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (form1Visible && !form1Submitted) {
                Toast.makeText(
                    this@LearnerLicenseTrainingScreen,
                    session.getPrefsData(
                        LanguageConstants.please_submit_form1,
                        getString(R.string.please_submit_form1)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (selectedDonationValue == MultiServiceConstants.true_flag && binding.orgMobNumber.text.toString()
                    .isEmpty()
            ) {
                Toast.makeText(
                    this@LearnerLicenseTrainingScreen,
                    session.getPrefsData(
                        LanguageConstants.EDIT_DL_SERV_EMER_CONT_NO,
                        getString(R.string.emergency_contact)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else if (!binding.selfDeclartionCb.isChecked) {
                Toast.makeText(
                    this@LearnerLicenseTrainingScreen,
                    session.getPrefsData(
                        LanguageConstants.PLZ_ACCEPT_TERM_CONDITIONS,
                        getString(R.string.pls_enter_term_conditions)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                pDialog.show()
                var isDrivingSchool = MultiServiceConstants.false_flag
                val connectionsJSONString =
                    pref.getString(MultiServiceConstants.addedDSchoolDetails, null)
                if (Utility.isNotNullEmpty(connectionsJSONString)) {
                    val type: Type =
                        object : TypeToken<List<DrivingSchoolDetRequestModal?>?>() {}.type
                    addedDSchoolData = Gson().fromJson(connectionsJSONString, type)
                }

                val drivingSchoolReqModal: ArrayList<LlDrivingSchoolDetRequestModal> =
                    ArrayList()
                for (i in addedDSchoolData.indices) {
                    val data = LlDrivingSchoolDetRequestModal(
                        addedDSchoolData[i].enrollDate,
                        addedDSchoolData[i].covcd,
                        addedDSchoolData[i].trainTo,
                        addedDSchoolData[i].certDate,
                        addedDSchoolData[i].certNo,
                        addedDSchoolData[i].enrollNo,
                        addedDSchoolData[i].trainFrom,
                        addedDSchoolData[i].drivingSchoolName
                    )
                    drivingSchoolReqModal.add(data)
                }

                var selectedDSchool = JSONArray()
                if (drivingSchoolReqModal.size > 0) {
                    isDrivingSchool = MultiServiceConstants.true_flag
                    selectedDSchool = JSONArray(Gson().toJson(drivingSchoolReqModal))
                }
                //Log.v("D School", selectedDSchool.toString())
                var preVillageNameValue = ""
                var preTownNameValue = ""
                var permVillageNameValue = ""
                var permTownNameValue = ""
                if (presSelectedVillOrTownCd == MultiServiceConstants.R) {
                    preVillageNameValue = presVillOrTownCode
                } else {
                    preTownNameValue = presVillOrTownCode
                }

                if (permSelectedVillOrTownCd == MultiServiceConstants.R) {
                    permVillageNameValue = permVillOrTownCode
                } else {
                    permTownNameValue = permVillOrTownCode
                }

                var form1Value = MultiServiceConstants.false_flag
                if (form1Submitted) {
                    form1Value = MultiServiceConstants.true_flag
                }

                val form1Obj = JSONObject()
                val form1Arr = JSONArray()

                if (form1Submitted) {
                    form1Obj.put(MultiServiceConstants.scopea, aString)
                    form1Obj.put(MultiServiceConstants.scopeb, bString)
                    form1Obj.put(MultiServiceConstants.scopeb1, "")
                    form1Obj.put(MultiServiceConstants.scopeb2, "")
                    form1Obj.put(MultiServiceConstants.scopec, cString)
                    form1Obj.put(MultiServiceConstants.scoped, dString)
                    form1Obj.put(MultiServiceConstants.scopee, eString)
                    form1Obj.put(MultiServiceConstants.scopef, fString)
                    form1Obj.put(MultiServiceConstants.scopeg, gString)
                    form1Obj.put(MultiServiceConstants.declarationCheck, form1DecChecked)
                }

                form1Arr.put(form1Obj)

                Log.d("adhar_pht", aadhaarPhoto)

                learnerLicenceVM.submitNewLL(
                    stateCd,
                    rtoCd,
                    applicantFName,
                    applicantMName,
                    applicantLName,
                    relationShipCd,
                    relationFName,
                    relationMName,
                    relationLName,
                    fullName,
                    gender,
                    dob,
                    placeOfBirth,
                    country,
                    eduQualification,
                    bloodGroup,
                    landlineNo,
                    emailID,
                    mobileNo,
                    altMobileNo,
                    idMark1,
                    idMark2,
                    presState,
                    presDistrict,
                    presSubDistrict,
                    preVillageNameValue,
                    preTownNameValue,
                    presHouseNo,
                    presStreet,
                    presPinCode,
                    presStayYear,
                    presStayMonth,
                    permState,
                    permDistrict,
                    permSubDistrict,
                    permVillageNameValue,
                    permTownNameValue,
                    permHouseNo,
                    permStreet,
                    permPinCode,
                    apiSelectedServiceId,
                    selectedDonationValue,
                    presSelectedVillOrTownCd,
                    permSelectedVillOrTownCd,
                    isDrivingSchool,
                    appCategory,
                    selectedDSchool,
                    ekycID.toString(),
                    haveAadhaarData,
                    aadhaarPhoto,
                    form1Value,
                    cmCampDesc,
                    cmType,
                    form1Arr
                )
            }
        }


        binding.cancelTv.setOnClickListener {
            val intent =
                Intent(this@LearnerLicenseTrainingScreen, LearnerLicenceAadharScreen::class.java)
            startActivity(intent)
            finish()
        }

        binding.form1Tv.setOnClickListener {
            if (apiSelectedServiceId.size > 0) {
                pop_up_form()
            } else {
                Toast.makeText(
                    this@LearnerLicenseTrainingScreen,
                    session.getPrefsData(
                        LanguageConstants.select_one_vehicle_class,
                        getString(R.string.please_select_vehicle_class)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun showVehicleInfo() {
        try {
            val dialog = Dialog(this@LearnerLicenseTrainingScreen)
            dialog.setContentView(R.layout.dialog_show_vehicle_info)
            dialog.setCancelable(true)
            dialog.setCanceledOnTouchOutside(true)
            val closeIv: ImageView = dialog.findViewById(R.id.closeIv)
            val txtVehicleExplanation: TextView = dialog.findViewById(R.id.txtVehicleExplanation)
            txtVehicleExplanation.text = Html.fromHtml(
                session.getPrefsData(
                    LanguageConstants.ll_info_explanation,
                    getString(R.string.vehicle_explaination)
                )
            )
            val txtVehicleExplanation1: TextView = dialog.findViewById(R.id.txtVehicleExplanation1)
            txtVehicleExplanation1.text = Html.fromHtml(
                session.getPrefsData(
                    LanguageConstants.ll_info_non_transport,
                    getString(R.string.non_transport_explaination)
                )
            )
            val txtVehicleExplanation2: TextView = dialog.findViewById(R.id.txtVehicleExplanation2)
            txtVehicleExplanation2.text = Html.fromHtml(
                session.getPrefsData(
                    LanguageConstants.ll_info_transport,
                    getString(R.string.transport_explaination)
                )
            )
            val txtVehicleExplanation3: TextView = dialog.findViewById(R.id.txtVehicleExplanation3)
            txtVehicleExplanation3.text = Html.fromHtml(
                session.getPrefsData(
                    LanguageConstants.ll_info_light_motor,
                    getString(R.string.light_vehicle_explaination)
                )
            )
            val txtVehicleExplanation4: TextView = dialog.findViewById(R.id.txtVehicleExplanation4)
            txtVehicleExplanation4.text = Html.fromHtml(
                session.getPrefsData(
                    LanguageConstants.ll_info_medium_motor,
                    getString(R.string.medium_vehicle_explaination)
                )
            )
            val txtVehicleExplanation5: TextView = dialog.findViewById(R.id.txtVehicleExplanation5)
            txtVehicleExplanation5.text = Html.fromHtml(
                session.getPrefsData(
                    LanguageConstants.ll_info_heavy_motor,
                    getString(R.string.heavy_vehicle_explaination)
                )
            )
            closeIv.setOnClickListener {
                dialog.dismiss()
            }
            dialog.show()
            dialog.window!!.setLayout(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun showDatePicker(forWhichDate: Int) {

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format(MultiServiceConstants.dd, cal.time) as String
                val month = DateFormat.format(MultiServiceConstants.MM, cal.time) as String
                val yearValue = DateFormat.format(MultiServiceConstants.yyyy, cal.time) as String

                //formattedDate = "$day-$month-$yearValue"
                when (forWhichDate) {
                    1 -> binding.issueDateEt.text = "$day-$month-$yearValue"
                    2 -> binding.fromDateValue.text = "$day-$month-$yearValue"
                    3 -> binding.toDateValue.text = "$day-$month-$yearValue"
                }
            }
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

    private fun getLearnerLicenceClass() {
        pDialog.show()
        learnerLicenceVM.getLearnerLicenceClass(
            stateCd,
            enteredAge,
            eduQualification.toInt(),
            appCategoryForApi
        )
    }

    override fun onCheckedChanged(buttonView: CompoundButton?, isChecked: Boolean) {
        if (selectedServiceId.contains(buttonView!!.id)) {
            selectedServiceId.remove(buttonView.id)
            val id: String = buttonView.id.toString()
            apiSelectedServiceId.remove(id)
            val dataObject =
                LearnerLicenceClasDatasModal(buttonView.text.toString(), buttonView.id.toString())
            selectedServiceClass.remove(dataObject)
        } else {
            selectedServiceId.add(buttonView.id)
            val id: String = buttonView.id.toString()
            apiSelectedServiceId.add(id)
            val dataObject =
                LearnerLicenceClasDatasModal(buttonView.text.toString(), buttonView.id.toString())
            selectedServiceClass.add(dataObject)
        }

        if (selectedServiceClass.size > 0) {
            binding.selectedVehicleClassTv.visibility = View.VISIBLE
            binding.selectedVehicleClassLl.visibility = View.VISIBLE
            //setTrainingVehicleClassSpinner()
            setSelectedData()
        } else {
            binding.selectedVehicleClassLl.visibility = View.GONE
            binding.selectedVehicleClassTv.visibility = View.GONE
        }
    }

    /*private fun setTrainingVehicleClassSpinner() {
        val covNameArray = ArrayList<String>()
        covNameArray.add(0, "Select")
        for (i in selectedServiceClass.indices) {
            covNameArray.addAll(listOf(selectedServiceClass[i].covName))
        }
        val arrayAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, covNameArray)
        arrayAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        binding.trainingVehicleSpinner.adapter = arrayAdapter
    }*/

    private fun setSelectedData() {
        binding.selectedVehicleClassLl.removeAllViews()
        for (i in selectedServiceClass.indices) {
            val linearLayout = LinearLayout(this@LearnerLicenseTrainingScreen)
            linearLayout.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            linearLayout.orientation = LinearLayout.VERTICAL
            val textView = TextView(this)
            textView.setPadding(16, 5, 16, 5)
            textView.setTextColor(getColor(R.color.black))
            textView.textSize = 16F
            textView.id = selectedServiceClass[i].covCode.toInt()
            textView.text = selectedServiceClass[i].covName
            linearLayout.addView(textView)
            binding.selectedVehicleClassLl.addView(linearLayout)
        }
    }

    //Form 1 check & dialog

    private fun formInstance() {
        mFormsInterface = FromEligCheck.getInstanceFormOne(this@LearnerLicenseTrainingScreen)

        mFormEligVM = ViewModelProvider(
            this,
            FormEligFactory(FormElRepo(mFormsInterface))
        )[FormEligVM::class.java]

        mSubmitInterface = SubmitInterface.submitFormInstance(this@LearnerLicenseTrainingScreen)

        mSubmitFormVM = ViewModelProvider(
            this,
            SubmitFormFactory(SubmitFormRepo(mSubmitInterface))
        )[SubmitFormVM::class.java]

        val request = checkFormData()
        mFormEligVM.formOneVM(request)

        mFormEligVM.mFormOnePojo.observe(this) {
            try {
                form1FlagDLserReq = it.form1FlagDLserReq
                if (form1FlagDLserReq == MultiServiceConstants.YES) {
                    form1Visible = true
                    binding.form1Tv.visibility = View.VISIBLE
                } else {
                    binding.form1Tv.visibility = View.GONE
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun pop_up_form() {
        val d = Dialog(this)
        d.setContentView(R.layout.declaration_form)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val nextRequest = d.findViewById(R.id.next_request) as CustomWegetLayout

        val aY = d.findViewById(R.id.a_y) as RadioButton
        val bY = d.findViewById(R.id.b_y) as RadioButton
        val cY = d.findViewById(R.id.c_y) as RadioButton
        val dY = d.findViewById(R.id.d_y) as RadioButton
        val eY = d.findViewById(R.id.e_y) as RadioButton
        val fY = d.findViewById(R.id.f_y) as RadioButton

        val aN = d.findViewById(R.id.a_n) as RadioButton
        val bN = d.findViewById(R.id.b_n) as RadioButton
        val cN = d.findViewById(R.id.c_n) as RadioButton
        val dN = d.findViewById(R.id.d_n) as RadioButton
        val eN = d.findViewById(R.id.e_n) as RadioButton
        val fN = d.findViewById(R.id.f_n) as RadioButton
        val closeIv = d.findViewById(R.id.closeIv) as ImageView
        closeIv.setOnClickListener {
            d.dismiss()
        }

        val form_dec_check = d.findViewById(R.id.form_dec_check) as CheckBox

        aY.setOnClickListener {
            aY.isChecked = true
            aN.isChecked = false
            aString = MultiServiceConstants.Y
        }

        bY.setOnClickListener {
            bY.isChecked = true
            bN.isChecked = false
            bString = MultiServiceConstants.Y
        }

        cY.setOnClickListener {
            cY.isChecked = true
            cN.isChecked = false
            cString = MultiServiceConstants.Y
        }

        dY.setOnClickListener {
            dY.isChecked = true
            dN.isChecked = false
            dString = MultiServiceConstants.Y
        }

        eY.setOnClickListener {
            eY.isChecked = true
            eN.isChecked = false
            eString = MultiServiceConstants.Y
        }

        fY.setOnClickListener {
            fY.isChecked = true
            fN.isChecked = false
            fString = MultiServiceConstants.Y
        }

        aN.setOnClickListener {
            aN.isChecked = true
            aY.isChecked = false
            aString = MultiServiceConstants.N
        }

        bN.setOnClickListener {
            bN.isChecked = true
            bY.isChecked = false
            bString = MultiServiceConstants.N
        }

        cN.setOnClickListener {
            cN.isChecked = true
            cY.isChecked = false
            cString = MultiServiceConstants.N
        }

        dN.setOnClickListener {
            dN.isChecked = true
            dY.isChecked = false
            dString = MultiServiceConstants.N
        }

        eN.setOnClickListener {
            eN.isChecked = true
            eY.isChecked = false
            eString = MultiServiceConstants.N
        }

        fN.setOnClickListener {
            fN.isChecked = true
            fY.isChecked = false
            fString = MultiServiceConstants.N
        }

        form1DecChecked = if (form_dec_check.isChecked) {
            MultiServiceConstants.Y
        } else {
            MultiServiceConstants.N
        }

        nextRequest.setOnClickListener {

            if (aString == "") {
                pop_up_form_valid(
                    this,
                    MultiServiceConstants.Point_A
                )
            } else if (bString == "") {
                pop_up_form_valid(
                    this,
                    MultiServiceConstants.Point_B
                )
            } else if (cString == "") {
                pop_up_form_valid(
                    this,
                    MultiServiceConstants.Point_C
                )
            } else if (dString == "") {
                pop_up_form_valid(
                    this,
                    MultiServiceConstants.Point_D
                )
            } else if (eString == "") {
                pop_up_form_valid(
                    this,
                    MultiServiceConstants.Point_E
                )
            } else if (fString == "") {
                pop_up_form_valid(
                    this,
                    MultiServiceConstants.Point_F
                )
            } else if (!form_dec_check.isChecked) {
                pop_up_form_valid(
                    this, MultiServiceConstants.declaration_confirmation
                )
            } else {
                d.dismiss()
                //pDialog.show()
                val req = generateFormData()
                mSubmitFormVM.formViewModel(req)
            }
        }
        d.show()
    }

    private fun checkFormData(): FormOneRequest {

        val requestValue = ArrayList<Int>()
        if (sarthiSession.getStateCode().trim() == MultiServiceConstants.HP) {
            requestValue.add(509)
        } else {
            requestValue.add(501)
        }


        return FormOneRequest(
            MultiServiceConstants.mobSARATHI,
            MultiServiceConstants.CON_PWD,
            MultiServiceConstants.CON_IP,
            MultiServiceConstants.sar_service,
            rtoCd.trim(),
            requestValue
        )
    }

    private fun pop_up_form_valid(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun generateFormData(): SubmitRequest {

        return SubmitRequest(
            MultiServiceConstants.CON_ID_,
            MultiServiceConstants.CON_PWD_,
            MultiServiceConstants.CON_IP_,
            MultiServiceConstants.CON_NAME,
            sarthiSession.getStateCode(),
            MultiServiceConstants.G, "", "",
            aString, bString, cString, dString, eString, fString, gString, "Y",
            apiSelectedServiceId
        )
    }

    private fun popUpErrorMsg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


}