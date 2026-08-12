package com.nic.mparivahan.LLServices.editlearnerlicence.Activity

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.AddressDetailsModal
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.CovDetailsModal
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.LLRefDetailsModal
import com.nic.mparivahan.LLServices.editlearnerlicence.ModalData.SelectedCovListModal
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityEditApplAddressBinding
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.ui.coa.ChangeOfAddressVM
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_CURRENT_ADDRESS
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_PERMANENT_ADDRESS
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.StringPickerDialog

class AddressDetailEditScreen : AppCompatActivity() {

    private lateinit var binding: ActivityEditApplAddressBinding
    private lateinit var viewModel: ChangeOfAddressVM
    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter
    private var mStateList: List<StateMasterItem?>? = null
    private var mCurrDistList: List<DistrictsMasterItem?>? = null
    private var mPermDistList: List<DistrictsMasterItem?>? = null
    private var mCurrTalukaList: List<TalukaMasterItem?>? = null
    private var mPermTalukaList: List<TalukaMasterItem?>? = null
    private var mCurrVillageOrTownList: List<VillageOrTownMasterItem?>? = null
    private var mPermVillageOrTownList: List<VillageOrTownMasterItem?>? = null

    private var covDetails: ArrayList<CovDetailsModal> = ArrayList()
    private var selectedCovList: ArrayList<SelectedCovListModal> = ArrayList()
    private var isCurrentOrPermanentAddress: String = ""

    var presentAdd = DlAddress("", "", "", "", "", "", "", "")
    var permanentAdd = DlAddress("", "", "", "", "", "", "", "")
    lateinit var currStateCd: String
    lateinit var perStateCd: String
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    lateinit var sarathiSession: SarthiSession
    private var addressDetails: ArrayList<AddressDetailsModal> = ArrayList()
    private var apiPreStateCd: String = ""
    private var apiPreDistrictCd: String = ""
    private var apiPreSubDivisionCd: String = ""
    private var apiPreTownVill: String = ""
    private var apiCityCode: String = ""
    private var apiPermStateCd: String = ""
    private var apiPermDistrictCd: String = ""
    private var apiPermSubDivisionCd: String = ""
    private var apiPermTownVill: String = ""
    private var apiPermCityCode: String = ""
    private var isTalukaFromApiCall: Boolean = false
    private var isForCurrentTalukaApiCall: Boolean = false
    private var isCityFromApiCall: Boolean = false
    private var isForCurrentCityApiCall: Boolean = false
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
    private var presVillTown: Int = 0
    private var premVillTown: Int = 0
    private var llRefDetails: java.util.ArrayList<LLRefDetailsModal> = java.util.ArrayList()
    private var applicantFName: String = ""
    private var applicantMName: String = ""
    private var applicantLName: String = ""
    private var fullName: String = ""
    private var relationship: String = ""
    private var relationFName: String = ""
    private var relationMName: String = ""
    private var relationLName: String = ""
    private var gender: String = ""
    private var dob: String = ""
    private var placeOfBirth: String = ""
    private var countryCd: String = ""
    private var eduQualificationCd: String = ""
    private var bloodGroupCd: String = ""
    private var phoneNo: String = ""
    private var emailId: String = ""
    private var applicantMobileNo: String = ""
    private var emergencyContactNo: String = ""
    private var idMark1: String = ""
    private var idMark2: String = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditApplAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)
        mContext = this@AddressDetailEditScreen
        session = LanguageKeySession(mContext)
        sarathiSession = SarthiSession(mContext)
        mClInter = ClInter.getInstance(mContext)
        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        mClDlViewModel = ViewModelProvider(
            this,
            ClModeFactory(ClDlRepo(mClInter))
        )[ClDlViewModel::class.java]

        viewModel = ViewModelProvider(this).get(ChangeOfAddressVM::class.java)
        getIntentData()
        initUI()
        apiCallingFun()
        apiResponseFun()
        listener()
        LanguageChange.elAddress(this, binding)

    }

    private fun getIntentData() {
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
        bioId = intent.getStringExtra("bioId")!!
        allClassOfVehicles = intent.getStringExtra("allClassOfVehicles")!!
        llRefDetails = intent.getParcelableArrayListExtra("llRefDetails")!!
        applicantFName = intent.getStringExtra("applicantFName")!!
        applicantMName = intent.getStringExtra("applicantMName")!!
        applicantLName = intent.getStringExtra("applicantLName")!!
        fullName = intent.getStringExtra("fullName")!!
        relationship = intent.getStringExtra("relationship")!!
        relationFName = intent.getStringExtra("relationFName")!!
        relationMName = intent.getStringExtra("relationMName")!!
        relationLName = intent.getStringExtra("relationLName")!!
        gender = intent.getStringExtra("gender")!!
        dob = intent.getStringExtra("dob")!!
        placeOfBirth = intent.getStringExtra("placeOfBirth")!!
        countryCd = intent.getStringExtra("country")!!
        eduQualificationCd = intent.getStringExtra("educationQualification")!!
        bloodGroupCd = intent.getStringExtra("bloodGroup")!!
        phoneNo = intent.getStringExtra("mobileNo")!!
        emailId = intent.getStringExtra("emailId")!!
        applicantMobileNo = intent.getStringExtra("applicantMobileNo")!!
        emergencyContactNo = intent.getStringExtra("emergencyContactNo")!!
        idMark1 = intent.getStringExtra("identificationMark1")!!
        idMark2 = intent.getStringExtra("identificationMark2")!!
        if (addressDetails.size > 0) {
            setData(addressDetails)
        }
    }

    private fun setData(addressDetails: java.util.ArrayList<AddressDetailsModal>) {
        try {
            apiPreStateCd = addressDetails[0].presStateCode
            apiPreDistrictCd = addressDetails[0].presDistrictCode
            apiPreSubDivisionCd = addressDetails[0].presSubDistrictCode
            apiPreTownVill = addressDetails[0].presVillageOrTown
            apiCityCode = addressDetails[0].presCityCode
            currStateCd = apiPreStateCd
            perStateCd = currStateCd
            presentAdd.district = apiPreDistrictCd
            presentAdd.subDistrict = apiPreSubDivisionCd
            presentAdd.villageOrTown = apiCityCode
            Log.e("Sub District", apiPreSubDivisionCd)
            if (Utility.isNotNullEmpty(apiPreTownVill))
                presVillTown = apiPreTownVill.toInt()

            //For Permanent Address
            apiPermStateCd = addressDetails[0].permStateCode
            apiPermDistrictCd = addressDetails[0].permDistrictCode
            apiPermSubDivisionCd = addressDetails[0].permSubDistrictCode
            apiPermTownVill = addressDetails[0].permVillageOrTown
            apiPermCityCode = addressDetails[0].permCityCode
            permanentAdd.district = apiPermDistrictCd
            permanentAdd.subDistrict = apiPermSubDivisionCd
            permanentAdd.villageOrTown = apiPermCityCode
            if (Utility.isNotNullEmpty(apiPermTownVill))
                premVillTown = apiPermTownVill.toInt()

            //Setting present address value

            apiPreStateCd.let {
                pDialog.dismiss()
                viewModel.getDistrict(apiPreStateCd)
            }
            isTalukaFromApiCall = true
            isCityFromApiCall = true

            if (addressDetails[0].presState.isNotEmpty()) {
                binding.dlCurrentAddressStateEt.setText(addressDetails[0].presState)
                binding.dlCurrentAddressStateEt.contentDescription = apiPreStateCd
            }

            if (addressDetails[0].presDistrict.isNotEmpty()) {
                binding.dlCurrentAddressDistEt.setText(addressDetails[0].presDistrict)
                binding.dlCurrentAddressDistEt.contentDescription = apiPreDistrictCd
            }

            if (addressDetails[0].presSubDistrict.isNotEmpty()) {
                isForCurrentTalukaApiCall = true
                binding.dlCurrentAddressCityEt.setText(addressDetails[0].presSubDistrict)
                pDialog.dismiss()
                viewModel.getTaluka(apiPreStateCd, apiPreDistrictCd)
            }

            if (addressDetails[0].presVillageOrTown.equals("1", true)) {
                binding.villageRb.isChecked = true
                binding.townRb.isChecked = false
            } else {
                binding.villageRb.isChecked = false
                binding.townRb.isChecked = true
            }

            if (addressDetails[0].presCity.isNotEmpty()) {
                binding.dlSelectVillaTownEt.setText(addressDetails[0].presCity)
                pDialog.dismiss()
                isForCurrentCityApiCall = true
                val villTownValue: String = if (binding.townRb.isChecked) {
                    "U"
                } else
                    "R"
                viewModel.getVillageOrTown(
                    apiPreStateCd,
                    apiPreDistrictCd, apiPreSubDivisionCd, villTownValue
                )
            }

            if (addressDetails[0].presHouseNo.isNotEmpty())
                binding.dlSelectHouseNumberEt.setText(addressDetails[0].presHouseNo)

            if (addressDetails[0].presStreet.isNotEmpty())
                binding.dlSelectVillaTownStreetEt.setText(addressDetails[0].presStreet)

            if (addressDetails[0].presLocation.isNotEmpty())
                binding.dlSelectVillaTownLandmarkEt.setText(addressDetails[0].presLocation)

            if (addressDetails[0].presPinCode.isNotEmpty())
                binding.dlSelectVillaTownPincodeEt.setText(addressDetails[0].presPinCode)

            if (addressDetails[0].stayPeriodMonths.isNotEmpty())
                binding.monthsEt.setText(addressDetails[0].stayPeriodMonths)

            if (addressDetails[0].stayPeriodYears.isNotEmpty())
                binding.yearEt.setText(addressDetails[0].stayPeriodYears)

            //Setting Permanent Address Value

            if (addressDetails[0].permState.isNotEmpty()) {
                binding.dlPermanentAddressStateEt.setText(addressDetails[0].permState)
                binding.dlPermanentAddressStateEt.contentDescription = apiPermStateCd
            }

            if (addressDetails[0].permDistrict.isNotEmpty()) {
                binding.dlPermanentAddressDistEt.setText(addressDetails[0].presDistrict)
                binding.dlPermanentAddressDistEt.contentDescription = apiPermDistrictCd
            }

            if (addressDetails[0].permSubDistrict.isNotEmpty()) {
                isForCurrentTalukaApiCall = false
                binding.dlPermanentAddressCityEt.setText(addressDetails[0].permSubDistrict)
                pDialog.dismiss()
                viewModel.getTaluka(apiPermStateCd, apiPermDistrictCd)
            }

            if (addressDetails[0].permVillageOrTown.equals("1", true)) {
                binding.dlPermanentVillageRb.isChecked = true
                binding.dlPermanentTownRb.isChecked = false
            } else {
                binding.dlPermanentVillageRb.isChecked = false
                binding.dlPermanentTownRb.isChecked = true
            }

            if (addressDetails[0].permCity.isNotEmpty()) {
                binding.dlPermanentSelectVillaTownEt.setText(addressDetails[0].permCity)
                pDialog.dismiss()
                isForCurrentCityApiCall = false
                val villTownValue: String = if (binding.townRb.isChecked) {
                    "U"
                } else
                    "R"
                viewModel.getVillageOrTown(
                    apiPermStateCd,
                    apiPermDistrictCd, apiPermSubDivisionCd, villTownValue
                )
            }

            if (addressDetails[0].permHouseNo.isNotEmpty())
                binding.dlParmanentHouseNumberEt.setText(addressDetails[0].permHouseNo)

            if (addressDetails[0].permStreet.isNotEmpty())
                binding.dlParmanentVillaTownStreetEt.setText(addressDetails[0].permStreet)

            if (addressDetails[0].permLocation.isNotEmpty())
                binding.dlParmanentVillaTownLandmarkEt.setText(addressDetails[0].permLocation)

            if (addressDetails[0].permPinCode.isNotEmpty())
                binding.dlParmanentVillaTownPincodeEt.setText(addressDetails[0].permPinCode)


        } catch (err: java.lang.Exception) {
            err.printStackTrace()
        }
    }

    @SuppressLint("SetTextI18n", "InflateParams")
    private fun initUI() {
        binding.mHeader.serviceLabel.text = sarathiSession.getName()
        binding.mHeader.backIcon.setOnClickListener { finish() }
        binding.infoIv.setOnClickListener {
            val inflater = getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
            val view: View = inflater.inflate(R.layout.dialog_info, null)
            val width = (resources.displayMetrics.widthPixels * 0.85).toInt()
            val popupWindow = PopupWindow(view, width, LinearLayout.LayoutParams.WRAP_CONTENT)
            val message = view.findViewById<TextView>(R.id.infoMessageTv)
            val closeIv = view.findViewById<ImageView>(R.id.closeIv)
            closeIv.setOnClickListener {
                popupWindow.dismiss()
            }
            message.text = session.getPrefsData(LanguageConstants.address_ll_print_msg, "Address 1, Address 2, Address 3 & Pincode will be printed on your Driving Licence Number")
            popupWindow.showAsDropDown(binding.topHolder, 0, 10)
        }

        binding.submitRequest.setOnClickListener {
            if (isValidFormData()) {
                val intent1 =
                    Intent(this@AddressDetailEditScreen, SelectedCovDetailsScreen::class.java)
                intent1.putParcelableArrayListExtra("covDetails", covDetails)
                intent1.putParcelableArrayListExtra("selectedCovDetails", selectedCovList)
                intent1.putExtra("willingToDonate", willingToDonate)
                intent1.putExtra("licenseFromState", licenseFromState)
                intent1.putExtra("licenceFromRTO", licenceFromRTO)
                intent1.putExtra("jurisdiction", jurisdiction)
                intent1.putExtra("licenceFromRTOCode", licenceFromRTOCode)
                intent1.putExtra("applicationNo", applicationNo)
                intent1.putExtra("reference", reference)
                intent1.putExtra("applDate", applDate)
                intent1.putExtra("allowNewAddr", allowNewAddr)
                intent1.putExtra("applCatg", applCatg)
                intent1.putParcelableArrayListExtra("llRefDetails", llRefDetails)
                intent1.putExtra("bioId", bioId)
                intent1.putExtra("allClassOfVehicles", allClassOfVehicles)
                intent1.putExtra("applicantFName", intent.getStringExtra("applicantFName"))
                intent1.putExtra("applicantMName", intent.getStringExtra("applicantMName"))
                intent1.putExtra("applicantLName", intent.getStringExtra("applicantLName"))
                intent1.putExtra("fullName", intent.getStringExtra("fullName"))
                intent1.putExtra("relationship", intent.getStringExtra("relationship"))
                intent1.putExtra("relationFName", intent.getStringExtra("relationFName"))
                intent1.putExtra("relationMName", intent.getStringExtra("relationMName"))
                intent1.putExtra("relationLName", intent.getStringExtra("relationLName"))
                intent1.putExtra("gender", intent.getStringExtra("gender"))
                intent1.putExtra("dob", intent.getStringExtra("dob"))
                intent1.putExtra("placeOfBirth", intent.getStringExtra("placeOfBirth"))
                intent1.putExtra("country", intent.getStringExtra("country"))
                intent1.putExtra(
                    "educationQualification",
                    intent.getStringExtra("educationQualification")
                )
                intent1.putExtra("bloodGroup", intent.getStringExtra("bloodGroup"))
                intent1.putExtra("mobileNo", intent.getStringExtra("mobileNo"))
                intent1.putExtra("emailId", intent.getStringExtra("emailId"))
                intent1.putExtra("applicantMobileNo", intent.getStringExtra("applicantMobileNo"))
                intent1.putExtra("emergencyContactNo", intent.getStringExtra("emergencyContactNo"))
                intent1.putExtra(
                    "identificationMark1",
                    intent.getStringExtra("identificationMark1")
                )
                intent1.putExtra(
                    "identificationMark2",
                    intent.getStringExtra("identificationMark2")
                )
                intent1.putExtra("presHouseNo", binding.dlSelectHouseNumberEt.text.toString())
                intent1.putExtra("presStreet", binding.dlSelectVillaTownStreetEt.text.toString())
                intent1.putExtra(
                    "presLocation",
                    binding.dlSelectVillaTownLandmarkEt.text.toString()
                )
                intent1.putExtra("presVillageOrTown", presentAdd.villageOrTown)
                intent1.putExtra("presSubDistrict", presentAdd.subDistrict)
                intent1.putExtra("presDistrict", presentAdd.district)
                intent1.putExtra("presState", currStateCd)
                intent1.putExtra("presVillTown", presVillTown)
                intent1.putExtra("presPincode", binding.dlSelectVillaTownPincodeEt.text.toString())

                intent1.putExtra("perHouseNo", binding.dlParmanentHouseNumberEt.text.toString())
                intent1.putExtra("perStreet", binding.dlParmanentVillaTownStreetEt.text.toString())
                intent1.putExtra(
                    "perLocation",
                    binding.dlParmanentVillaTownLandmarkEt.text.toString()
                )
                intent1.putExtra("permVillageOrTown", permanentAdd.villageOrTown)
                intent1.putExtra("perSubDistrict", permanentAdd.subDistrict)
                intent1.putExtra("perDistrict", permanentAdd.district)
                intent1.putExtra("perState", perStateCd)
                intent1.putExtra("premVillTown", premVillTown)
                intent1.putExtra("perPinCode", binding.dlSelectVillaTownPincodeEt.text.toString())
                intent1.putExtra("permanentAdd", permanentAdd)
                intent1.putExtra("stayMonths", binding.monthsEt.text.toString())
                intent1.putExtra("stayYears", binding.yearEt.text.toString())

                startActivity(intent1)
            }
        }

        binding.back.setOnClickListener {
            val intent = Intent(this@AddressDetailEditScreen, EditLearnerAppScreen::class.java)
            startActivity(intent)
            finish()
        }

    }

    private fun listener() {
//        binding.dlCurrentAddressStateEt.setOnClickListener {
//
//            if (CheckConnection.checkForInternet(this)) {
//                openStatePicker(
//                    DL_RENEWAL_CURRENT_ADDRESS
//                )
//            } else {
//                Toast.makeText(
//                    mContext,
//                    "Please Check Your Internet connection",
//                    Toast.LENGTH_LONG
//                ).show()
//            }
//        }

        binding.dlCurrentAddressDistEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openDistPicker(
                    DL_RENEWAL_CURRENT_ADDRESS
                )
            } else {
                Toast.makeText(
                    mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ), Toast.LENGTH_LONG
                ).show()
            }
        }

        binding.dlCurrentAddressCityEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openTalukaPicker(
                    DL_RENEWAL_CURRENT_ADDRESS
                )
            } else {
                Toast.makeText(
                    mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ), Toast.LENGTH_LONG
                ).show()
            }

        }
        binding.dlSelectVillaTownEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openVillageOrTownPicker(
                    DL_RENEWAL_CURRENT_ADDRESS
                )
            } else {
                Toast.makeText(
                    mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ), Toast.LENGTH_LONG
                ).show()
            }
        }

        binding.villageTownRg.setOnCheckedChangeListener { group, checkedId ->
            if (mCurrTalukaList?.isNotEmpty() == true) {
                when (checkedId) {
                    R.id.village_rb -> {
                        presVillTown = 1
                        getCurrentVillageOrTownList("R")
                    }
                    R.id.town_rb -> {
                        presVillTown = 2
                        getCurrentVillageOrTownList("U")
                    }
                }
            }

        }

//        binding.dlPermanentAddressStateEt.setOnClickListener {
//            if (CheckConnection.checkForInternet(this)) {
//                openStatePicker(
//                    DL_RENEWAL_PERMANENT_ADDRESS
//                )
//
//            } else {
//                Toast.makeText(
//                    mContext,
//                    "Please Check Your Internet connection",
//                    Toast.LENGTH_LONG
//                ).show()
//            }
//        }

        binding.dlPermanentAddressDistEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openDistPicker(
                    DL_RENEWAL_PERMANENT_ADDRESS
                )
            } else {
                Toast.makeText(
                    mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ), Toast.LENGTH_LONG
                ).show()
            }

        }

        binding.dlPermanentAddressCityEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openTalukaPicker(
                    DL_RENEWAL_PERMANENT_ADDRESS
                )

            } else {
                Toast.makeText(
                    mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ), Toast.LENGTH_LONG
                ).show()

            }
        }

        binding.dlPermanentSelectVillaTownEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openVillageOrTownPicker(
                    DL_RENEWAL_PERMANENT_ADDRESS
                )
            } else {
                Toast.makeText(
                    mContext, session.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ), Toast.LENGTH_LONG
                ).show()

            }

        }

        binding.dlPermanentVillageTownRg.setOnCheckedChangeListener { group, checkedId ->
            if (mPermTalukaList?.isNotEmpty() == true) {
                when (checkedId) {
                    R.id.dl_permanent_village_rb -> {
                        premVillTown = 1
                        getPermanentVillageOrTownList("R")
                    }
                    R.id.dl_permanent_town_rb -> {
                        premVillTown = 0
                        getPermanentVillageOrTownList("U")
                    }
                }
            }

        }

        binding.sameAsCurrentAddressCb.setOnCheckedChangeListener { buttonView, isChecked ->
            try {
                if (isChecked) {
                    sameAsCurrentAddress()
                } else {
                    permanentAdd = DlAddress("", "", "", "", "", "", "", "")

                    binding.dlPermanentAddressDistEt.setText("")
                    binding.dlPermanentAddressCityEt.setText("")
                    binding.dlPermanentSelectVillaTownEt.setText("")

                    binding.dlParmanentHouseNumberEt.setText("")
                    binding.dlParmanentVillaTownStreetEt.setText("")
                    binding.dlParmanentVillaTownLandmarkEt.setText("")
                    binding.dlParmanentVillaTownPincodeEt.setText("")
                }

                binding.permanentAddress = permanentAdd
                binding.notifyChange()

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }


    }

    private fun apiCallingFun() {
        if (CheckConnection.checkForInternet(this)) {
            pDialog.show()
            viewModel.getState()
        } else {
            Toast.makeText(
                mContext,
                "Please Check Your Internet connection",
                Toast.LENGTH_LONG
            ).show()
        }

    }

    private fun apiResponseFun() {

        viewModel.dlStateResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode == "00") {
                    if (it.stateMaster?.isNotEmpty() == true) {
                        mStateList = it.stateMaster
                    }
                } else {
                    popUpMsg(
                        session.getPrefsData(
                            LanguageConstants.NO_DETAILS,
                            getString(R.string.no_Details_are_avail)
                        )
                    )
                }
            } catch (e: Exception) {
                popUpMsg(
                    session.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }


        viewModel.dlDistResponse.observe(this) {

            try {
                pDialog.dismiss()
                if (it?.statusCode == "00") {
                    mCurrDistList = it.distMaster
                    mPermDistList = it.distMaster
                } else {
                    popUpMsg(
                        session.getPrefsData(
                            LanguageConstants.NO_DETAILS,
                            getString(R.string.unable_to_get_details)
                        )
                    )
                }
            } catch (e: Exception) {
                popUpMsg(
                    session.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }

        viewModel.dlTalukaResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it?.statusCode == "00") {
                    if (isTalukaFromApiCall) {
                        if (isForCurrentTalukaApiCall) {
                            mCurrTalukaList = it.takulaMaster
                        } else
                            mPermTalukaList = it.takulaMaster
                    } else if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS)
                        mCurrTalukaList = it.takulaMaster
                    else
                        mPermTalukaList = it.takulaMaster
                } else if (it?.statusCode == "01") {
                    popUpMsg(session.getPrefsData(LanguageConstants.NO_TALUKA_FOUND, ""))
                } else {
                    popUpMsg(
                        session.getPrefsData(
                            LanguageConstants.NO_DETAILS,
                            getString(R.string.unable_to_get_details)
                        )
                    )
                }
                Log.e("dl_taluka", it.toString())

            } catch (e: Exception) {
                popUpMsg(
                    session.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }

        viewModel.dlVillageOrTownResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it?.statusCode == "00") {
                    if (isCityFromApiCall) {
                        if (isForCurrentCityApiCall) {
                            mCurrVillageOrTownList = it.villageMaster
                        } else {
                            mPermVillageOrTownList = it.villageMaster
                        }
                    } else if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS)
                        mCurrVillageOrTownList = it.villageMaster
                    else
                        mPermVillageOrTownList = it.villageMaster
                } else {
                    popUpMsg(session.getPrefsData(LanguageConstants.NO_VILL_FOUND, ""))
                }

            } catch (e: Exception) {
                popUpMsg(
                    session.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }
    }

    private fun popUpMsg(message: String?) {
        val d = Dialog(this)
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

    private fun openStatePicker(fromWhere: String) {
        try {
            isCurrentOrPermanentAddress = fromWhere

            val states: ArrayList<String> = ArrayList()
            mStateList?.forEach { states.add(it?.stateName.toString()) }

            val stringPickerDialog = StringPickerDialog.newInstance("Select State", states)
            stringPickerDialog.show(supportFragmentManager, "StatePicker")

            stringPickerDialog.setOnSelectedListener(object :
                StringPickerDialog.OnSelectedListener {
                override fun onSelect(`val`: String?, which: Int) {
                    when (isCurrentOrPermanentAddress) {
                        DL_RENEWAL_CURRENT_ADDRESS -> {
                            try {
                                currStateCd = mStateList?.get(which)?.stateCode!!

                                binding.dlCurrentAddressStateEt.setText(`val`)
                                binding.dlCurrentAddressStateEt.contentDescription = currStateCd

                                clearCurrentDist()
                                currStateCd.let {
                                    pDialog.dismiss()
                                    viewModel.getDistrict(it)
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }

                        }
                        DL_RENEWAL_PERMANENT_ADDRESS -> {
                            try {
                                perStateCd = mStateList?.get(which)?.stateCode!!

                                binding.dlPermanentAddressStateEt.setText(`val`)
                                binding.dlPermanentAddressStateEt.contentDescription = perStateCd

                                clearPermanentDist()
                                perStateCd.let {
                                    pDialog.dismiss()
                                    viewModel.getDistrict(it)
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    }

                }
            })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun openDistPicker(fromWhere: String) {
        try {
            isCurrentOrPermanentAddress = fromWhere

            val dists: ArrayList<String> = ArrayList()
            if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS) {
                mCurrDistList?.forEach { dists.add(it?.distName.toString()) }
            } else {
                mPermDistList?.forEach { dists.add(it?.distName.toString()) }
            }

            val stringPickerDialog = StringPickerDialog.newInstance("Select Districts", dists)
            stringPickerDialog.show(supportFragmentManager, "DistPicker")

            stringPickerDialog.setOnSelectedListener(object :
                StringPickerDialog.OnSelectedListener {
                override fun onSelect(`val`: String?, which: Int) {
                    isTalukaFromApiCall = false
                    when (isCurrentOrPermanentAddress) {
                        DL_RENEWAL_CURRENT_ADDRESS -> {
                            val code = mCurrDistList?.get(which)?.distCode
                            binding.dlCurrentAddressDistEt.setText(`val`)
                            binding.dlCurrentAddressDistEt.contentDescription = code
                            presentAdd.district = code
                            clearCurrentTaluka()
                            code?.let {
                                pDialog.dismiss()
                                viewModel.getTaluka(
                                    binding.dlCurrentAddressStateEt.contentDescription.toString(),
                                    it
                                )

                            }
                        }
                        DL_RENEWAL_PERMANENT_ADDRESS -> {
                            val code = mPermDistList?.get(which)?.distCode
                            binding.dlPermanentAddressDistEt.setText(`val`)
                            binding.dlPermanentAddressDistEt.contentDescription = code
                            permanentAdd.district = code
                            clearPermanentTaluka()
                            code?.let {
                                pDialog.dismiss()
                                viewModel.getTaluka(
                                    binding.dlPermanentAddressStateEt.contentDescription.toString(),
                                    it
                                )
                            }
                        }
                    }
                }
            })

        } catch (e: Exception) {
            e.printStackTrace()
        }

    }

    private fun openTalukaPicker(fromWhere: String) {

        try {
            isCurrentOrPermanentAddress = fromWhere

            var villageOrTown = ""

            val lists: ArrayList<String> = ArrayList()
            villageOrTown = when (isCurrentOrPermanentAddress) {
                DL_RENEWAL_CURRENT_ADDRESS -> {
                    mCurrTalukaList?.forEach { lists.add(it?.subDistname.toString()) }
                    if (binding.townRb.isChecked) "U" else "R"
                }
                else -> {
                    mPermTalukaList?.forEach { lists.add(it?.subDistname.toString()) }
                    if (binding.dlPermanentTownRb.isChecked) "U" else "R"
                }
            }

            val stringPickerDialog = StringPickerDialog.newInstance("Select Taluka", lists)
            stringPickerDialog.show(supportFragmentManager, "TalukaPicker")

            stringPickerDialog.setOnSelectedListener(object :
                StringPickerDialog.OnSelectedListener {
                @SuppressLint("SetTextI18n")
                override fun onSelect(`val`: String?, which: Int) {
                    isCityFromApiCall = false
                    when (isCurrentOrPermanentAddress) {
                        DL_RENEWAL_CURRENT_ADDRESS -> {
                            val code = mCurrTalukaList?.get(which)?.subDistcode
                            binding.dlCurrentAddressCityEt.setText(`val`)
                            binding.dlCurrentAddressCityEt.contentDescription = code
                            presentAdd.subDistrict = code
                            getCurrentVillageOrTownList(villageOrTown)

                            binding.dlSelectVillaTownLandmarkEt.setText(
                                binding.dlCurrentAddressCityEt.text.toString() + ", " +
                                        binding.dlCurrentAddressDistEt.text.toString() + ", " +
                                        binding.dlCurrentAddressStateEt.text.toString()
                            )

                        }
                        else -> {
                            val code = mPermTalukaList?.get(which)?.subDistcode
                            binding.dlPermanentAddressCityEt.setText(`val`)
                            binding.dlPermanentAddressCityEt.contentDescription = code
                            permanentAdd.subDistrict = code
                            getPermanentVillageOrTownList(villageOrTown)

                            binding.dlParmanentVillaTownLandmarkEt.setText(
                                binding.dlPermanentAddressCityEt.text.toString() + ", " +
                                        binding.dlPermanentAddressDistEt.text.toString() + ", " +
                                        binding.dlPermanentAddressStateEt.text.toString()
                            )


                        }
                    }
                }
            })

        } catch (e: Exception) {
            e.printStackTrace()
        }

    }

    private fun clearCurrentDist() {
        binding.dlCurrentAddressDistEt.setText("")
        binding.dlCurrentAddressDistEt.hint = session.getPrefsData(
            LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
            getString(R.string.select_district)
        )
        mCurrTalukaList = emptyList()
        clearCurrentTaluka()
    }

    private fun clearCurrentTaluka() {
        binding.dlCurrentAddressCityEt.setText("")
        binding.dlCurrentAddressCityEt.hint = session.getPrefsData(
            LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
            getString(R.string.select_taluka)
        )
        mCurrTalukaList = emptyList()
        clearCurrentVillage()
        clearCurrentVillage()
    }

    private fun clearCurrentVillage() {
        binding.dlSelectVillaTownEt.setText("")
        binding.dlSelectVillaTownEt.hint = session.getPrefsData(
            LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
            getString(R.string.sel_vt)
        )
        mCurrVillageOrTownList = emptyList()
    }

    private fun clearPermanentDist() {
        binding.dlPermanentAddressDistEt.setText("")
        binding.dlPermanentAddressDistEt.hint = session.getPrefsData(
            LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
            getString(R.string.select_district)
        )
        mPermDistList = emptyList()
        clearPermanentTaluka()
    }

    private fun clearPermanentTaluka() {
        binding.dlPermanentAddressCityEt.setText("")
        binding.dlPermanentAddressCityEt.hint = session.getPrefsData(
            LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
            getString(R.string.select_taluka)
        )
        mPermTalukaList = emptyList()
        clearPermanentVillage()

    }

    private fun clearPermanentVillage() {
        binding.dlPermanentSelectVillaTownEt.setText("")
        binding.dlPermanentSelectVillaTownEt.hint = session.getPrefsData(
            LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
            getString(R.string.sel_vt)
        )
        mPermVillageOrTownList = emptyList()
    }

    private fun getCurrentVillageOrTownList(villaOrTown: String) {
        try {
            val code = binding.dlCurrentAddressCityEt.contentDescription.toString()
            clearCurrentVillage()
            code.let {
                pDialog.dismiss()
                viewModel.getVillageOrTown(
                    binding.dlCurrentAddressStateEt.contentDescription.toString(),
                    binding.dlCurrentAddressDistEt.contentDescription.toString(), it, villaOrTown
                )
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }

    }

    private fun getPermanentVillageOrTownList(villaOrTown: String) {
        try {
            val code = binding.dlPermanentAddressCityEt.contentDescription.toString()

            clearPermanentVillage()
            code.let {
                viewModel.getVillageOrTown(
                    binding.dlPermanentAddressStateEt.contentDescription.toString(),
                    binding.dlPermanentAddressDistEt.contentDescription.toString(), it, villaOrTown
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun openVillageOrTownPicker(fromWhere: String) {
        try {
            isCurrentOrPermanentAddress = fromWhere

            val lists: ArrayList<String> = ArrayList()
            if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS) {
                mCurrVillageOrTownList?.forEach { lists.add(it?.villageName.toString()) }
            } else {
                mPermVillageOrTownList?.forEach { lists.add(it?.villageName.toString()) }
            }

            val stringPickerDialog = StringPickerDialog.newInstance("Select Village/Town", lists)
            stringPickerDialog.show(supportFragmentManager, "VillageTownPicker")
            stringPickerDialog.setOnSelectedListener(object :
                StringPickerDialog.OnSelectedListener {
                override fun onSelect(`val`: String?, which: Int) {
                    if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS) {
                        val code = mCurrVillageOrTownList?.get(which)?.villageCode
                        binding.dlSelectVillaTownEt.setText(`val`)
                        binding.dlSelectVillaTownEt.contentDescription = code
                        presentAdd.villageOrTown = code
                    } else {
                        val code = mPermVillageOrTownList?.get(which)?.villageCode
                        binding.dlPermanentSelectVillaTownEt.setText(`val`)
                        binding.dlPermanentSelectVillaTownEt.contentDescription = code
                        permanentAdd.villageOrTown = code
                    }
                }
            })

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun sameAsCurrentAddress() {
        try {
            permanentAdd = presentAdd
            perStateCd = currStateCd

            binding.dlPermanentAddressStateEt.text = binding.dlCurrentAddressStateEt.text

            binding.dlPermanentAddressDistEt.text = binding.dlCurrentAddressDistEt.text
            binding.dlPermanentAddressCityEt.text = binding.dlCurrentAddressCityEt.text
            binding.dlPermanentSelectVillaTownEt.text = binding.dlSelectVillaTownEt.text

            binding.dlParmanentHouseNumberEt.text = binding.dlSelectHouseNumberEt.text
            binding.dlParmanentVillaTownStreetEt.text = binding.dlSelectVillaTownStreetEt.text
            binding.dlParmanentVillaTownLandmarkEt.text = binding.dlSelectVillaTownLandmarkEt.text

            binding.dlParmanentVillaTownPincodeEt.text = binding.dlSelectVillaTownPincodeEt.text

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun isValidFormData(): Boolean {

        if (binding.dlCurrentAddressStateEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_STATE,
                    getString(R.string.select_state)
                ),
                Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (binding.dlCurrentAddressDistEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_DISTRCIT,
                    getString(R.string.select_district)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (binding.dlCurrentAddressCityEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_TALUKA,
                    getString(R.string.select_taluka)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (binding.dlSelectVillaTownLandmarkEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_MARK,
                    getString(R.string.sel_landmark)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (binding.dlSelectVillaTownPincodeEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PINCODE,
                    getString(R.string.enter_pincode)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (binding.dlSelectVillaTownPincodeEt.text.length < 6) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PIN_CODE,
                    getString(R.string.enter_correct_pincode)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        }

        if (binding.dlPermanentAddressStateEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PSTATE,
                    getString(R.string.sel_p_state)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (binding.dlPermanentAddressDistEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PDISTRCIT,
                    getString(R.string.sel_p_dis)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (binding.dlPermanentAddressCityEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PTALUKA,
                    getString(R.string.sel_p_tal)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (binding.dlParmanentVillaTownLandmarkEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PMARK,
                    getString(R.string.sel_p_lm)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (binding.dlParmanentVillaTownPincodeEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PIN_CODE,
                    getString(R.string.enter_correct_pincode)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (binding.dlParmanentVillaTownPincodeEt.text.length < 6) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PPIN_CODE,
                    getString(R.string.sel_pc_pin)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        }

        return true
    }

}