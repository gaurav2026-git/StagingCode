package com.nic.mparivahan.dlservices.newlearner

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
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.DOEkycX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.databinding.ActivityLearnerLicenceAddressBinding
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.ui.coa.ChangeOfAddressVM
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_CURRENT_ADDRESS
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_PERMANENT_ADDRESS
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.StringPickerDialog

class LearnerLicenceAddressScreen : AppCompatActivity() {

    private lateinit var binding: ActivityLearnerLicenceAddressBinding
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

    private var isCurrentOrPermanentAddress: String = ""

    var presentAdd = DlAddress("", "", "", "", "", "", "", "")
    var permanentAdd = DlAddress("", "", "", "", "", "", "", "")
    lateinit var currStateCd: String
    lateinit var perStateCd: String
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    lateinit var sarathiSession: SarthiSession
    private var presSelectedVillOrTown = ""
    private var permSelectedVillOrTown = ""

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
    private var cmCampDesc: String = ""
    private var cmType: String = ""

    private lateinit var aadharData: Aadarkyc.DOEkyc
    private var ekycID: Long = 0
    private var haveAadhaarData = false

    private lateinit var adharData: DOEkycX

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLearnerLicenceAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LanguageChange.learnerLicenceAddressScreen(this, binding)
        getIntentData()
        initUI()
        apiCallingFun()
        apiResponseFun()
        listener()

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
		cmCampDesc = intent.getStringExtra("campDesc")!!
        cmType = intent.getStringExtra("cmType")!!

        binding.dlCurrentAddressStateEt.setText(stateCd)
        binding.dlPermanentAddressStateEt.setText(stateCd)

        if (intent.hasExtra(MultiServiceConstants.dataFromAadhar) && intent.getBooleanExtra(MultiServiceConstants.dataFromAadhar, false)) {
            // new API changes
            //aadharData = intent.getParcelableExtra(MultiServiceConstants.aadharData)!!
            adharData = intent.getSerializableExtra(MultiServiceConstants.aadharData) as DOEkycX
            ekycID = intent.getLongExtra(MultiServiceConstants.ekycId, 0)
            haveAadhaarData = intent.getBooleanExtra(MultiServiceConstants.dataFromAadhar, false)
        }

        setUpData()
    }

    @SuppressLint("SetTextI18n")
    private fun setUpData() {
        // new API changes
/*
        if (haveAadhaarData) {
            binding.sameAsCurrentAddressCb.isEnabled = false
            binding.sameAsCurrentAddressCb.isClickable = false
            binding.sameAsCurrentAddressCb.isChecked = false
            binding.dlParmanentHouseNumberEt.isFocusable = false
            binding.dlParmanentVillaTownLandmarkEt.isFocusable = false
            binding.dlParmanentVillaTownStreetEt.isFocusable = false
            binding.dlParmanentVillaTownPincodeEt.isFocusable = false
            binding.dlPermanentAddressDistEt.isFocusable = false
            binding.dlPermanentAddressDistEt.isEnabled = false
            binding.dlPermanentAddressCityEt.isFocusable = false
            binding.dlPermanentAddressCityEt.isEnabled = false
            binding.dlPermanentSelectVillaTownEt.isEnabled = false
            binding.dlPermanentVillageRb.isClickable = false
            binding.dlPermanentVillageRb.isEnabled = false
            binding.dlPermanentTownRb.isEnabled = false
            binding.dlPermanentTownRb.isClickable = false
            binding.dlPermanentSelectVillaTownEt.isFocusable = false
            if (Utility.isNotNullEmpty(aadharData.house)) {
                binding.dlParmanentHouseNumberEt.setText(aadharData.house)
                binding.dlSelectHouseNumberEt.setText(aadharData.house)
            }

            if (Utility.isNotNullEmpty(aadharData.localityIfAny)) {
                binding.dlParmanentVillaTownStreetEt.setText(aadharData.localityIfAny)
                binding.dlSelectVillaTownStreetEt.setText(aadharData.localityIfAny)
            }

            if (Utility.isNotNullEmpty(aadharData.landMark)) {
                binding.dlParmanentVillaTownLandmarkEt.setText(aadharData.landMark)
                binding.dlSelectVillaTownLandmarkEt.setText(aadharData.landMark)
            }else {
                binding.dlParmanentVillaTownLandmarkEt.setText(aadharData.localityIfAny + ", " + aadharData.dist + ", " + aadharData.state)
                binding.dlSelectVillaTownLandmarkEt.setText(aadharData.localityIfAny + ", " + aadharData.dist + ", " + aadharData.state)
            }
            if (Utility.isNotNullEmpty(aadharData.pincode)) {
                binding.dlParmanentVillaTownPincodeEt.setText(aadharData.pincode)
                binding.dlSelectVillaTownPincodeEt.setText(aadharData.pincode)
            }

            isCurrentOrPermanentAddress = DL_RENEWAL_CURRENT_ADDRESS

        } else {
            binding.sameAsCurrentAddressCb.isEnabled = true
            binding.sameAsCurrentAddressCb.isClickable = true
            binding.dlParmanentHouseNumberEt.isFocusable = true
            binding.dlParmanentVillaTownLandmarkEt.isFocusable = true
            binding.dlParmanentVillaTownStreetEt.isFocusable = true
            binding.dlParmanentVillaTownPincodeEt.isFocusable = true
            binding.dlPermanentAddressDistEt.isFocusable = true
            binding.dlPermanentAddressDistEt.isEnabled = true
            binding.dlPermanentAddressCityEt.isFocusable = false
            binding.dlPermanentAddressCityEt.isEnabled = true
            binding.dlPermanentVillageRb.isClickable = true
            binding.dlPermanentVillageRb.isEnabled = true
            binding.dlPermanentTownRb.isEnabled = true
            binding.dlPermanentTownRb.isClickable = true
            binding.dlPermanentSelectVillaTownEt.isFocusable = true
            binding.dlPermanentSelectVillaTownEt.isEnabled = true
        }
*/
        if (haveAadhaarData) {
            binding.sameAsCurrentAddressCb.isEnabled = false
            binding.sameAsCurrentAddressCb.isClickable = false
            binding.sameAsCurrentAddressCb.isChecked = false
            binding.dlParmanentHouseNumberEt.isFocusable = false
            binding.dlParmanentVillaTownLandmarkEt.isFocusable = false
            binding.dlParmanentVillaTownStreetEt.isFocusable = false
            binding.dlParmanentVillaTownPincodeEt.isFocusable = false
            binding.dlPermanentAddressDistEt.isFocusable = false
            binding.dlPermanentAddressDistEt.isEnabled = false
            binding.dlPermanentAddressCityEt.isFocusable = false
            binding.dlPermanentAddressCityEt.isEnabled = false
            binding.dlPermanentSelectVillaTownEt.isEnabled = false
            binding.dlPermanentVillageRb.isClickable = false
            binding.dlPermanentVillageRb.isEnabled = false
            binding.dlPermanentTownRb.isEnabled = false
            binding.dlPermanentTownRb.isClickable = false
            binding.dlPermanentSelectVillaTownEt.isFocusable = false
            if (Utility.isNotNullEmpty(adharData.house)) {
                binding.dlParmanentHouseNumberEt.setText(adharData.house)
                binding.dlSelectHouseNumberEt.setText(adharData.house)
            }

            if (Utility.isNotNullEmpty(adharData.localityIfAny)) {
                binding.dlParmanentVillaTownStreetEt.setText(adharData.localityIfAny)
                binding.dlSelectVillaTownStreetEt.setText(adharData.localityIfAny)
            }

            if (Utility.isNotNullEmpty(adharData.landMark)) {
                binding.dlParmanentVillaTownLandmarkEt.setText(adharData.landMark)
                binding.dlSelectVillaTownLandmarkEt.setText(adharData.landMark)
            }else {
                binding.dlParmanentVillaTownLandmarkEt.setText(adharData.localityIfAny + ", " + adharData.dist + ", " + adharData.state)
                binding.dlSelectVillaTownLandmarkEt.setText(adharData.localityIfAny + ", " + adharData.dist + ", " + adharData.state)
            }
            if (Utility.isNotNullEmpty(adharData.pincode)) {
                binding.dlParmanentVillaTownPincodeEt.setText(adharData.pincode)
                binding.dlSelectVillaTownPincodeEt.setText(adharData.pincode)
            }

            isCurrentOrPermanentAddress = DL_RENEWAL_CURRENT_ADDRESS

        } else {
            binding.sameAsCurrentAddressCb.isEnabled = true
            binding.sameAsCurrentAddressCb.isClickable = true
            binding.dlParmanentHouseNumberEt.isFocusable = true
            binding.dlParmanentVillaTownLandmarkEt.isFocusable = true
            binding.dlParmanentVillaTownStreetEt.isFocusable = true
            binding.dlParmanentVillaTownPincodeEt.isFocusable = true
            binding.dlPermanentAddressDistEt.isFocusable = true
            binding.dlPermanentAddressDistEt.isEnabled = true
            binding.dlPermanentAddressCityEt.isFocusable = false
            binding.dlPermanentAddressCityEt.isEnabled = true
            binding.dlPermanentVillageRb.isClickable = true
            binding.dlPermanentVillageRb.isEnabled = true
            binding.dlPermanentTownRb.isEnabled = true
            binding.dlPermanentTownRb.isClickable = true
            binding.dlPermanentSelectVillaTownEt.isFocusable = true
            binding.dlPermanentSelectVillaTownEt.isEnabled = true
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
                        presSelectedVillOrTown = MultiServiceConstants.R
                        getCurrentVillageOrTownList(MultiServiceConstants.R)
                    }
                    R.id.town_rb -> {
                        presSelectedVillOrTown = MultiServiceConstants.U
                        getCurrentVillageOrTownList(MultiServiceConstants.U)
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
                        permSelectedVillOrTown = MultiServiceConstants.R
                        getPermanentVillageOrTownList(MultiServiceConstants.R)
                    }
                    R.id.dl_permanent_town_rb -> {
                        permSelectedVillOrTown = MultiServiceConstants.U
                        getPermanentVillageOrTownList(MultiServiceConstants.U)
                    }
                }
            }

        }

        binding.sameAsCurrentAddressCb.setOnCheckedChangeListener { buttonView, isChecked ->
            try {
                if (isChecked) {
                    sameAsCurrentAddress()
                    binding.dlPermanentAddressStateEt.isEnabled = false
                    binding.dlPermanentAddressDistEt.isEnabled = false
                    binding.dlPermanentAddressCityEt.isEnabled = false
                    binding.dlPermanentSelectVillaTownEt.isEnabled = false
                    binding.dlParmanentVillaTownLandmarkEt.isEnabled = false
                    binding.dlParmanentHouseNumberEt.isEnabled = false
                    binding.dlParmanentVillaTownStreetEt.isEnabled = false
                    binding.dlParmanentVillaTownPincodeEt.isEnabled = false
                } else {
                    permanentAdd = DlAddress("", "", "", "", "", "", "", "")

                    binding.dlPermanentAddressDistEt.setText("")
                    binding.dlPermanentAddressCityEt.setText("")
                    binding.dlPermanentSelectVillaTownEt.setText("")

                    binding.dlParmanentHouseNumberEt.setText("")
                    binding.dlParmanentVillaTownStreetEt.setText("")
                    binding.dlParmanentVillaTownLandmarkEt.setText("")
                    binding.dlParmanentVillaTownPincodeEt.setText("")
                    binding.dlPermanentAddressStateEt.isEnabled = true
                    binding.dlPermanentAddressDistEt.isEnabled = true
                    binding.dlPermanentAddressCityEt.isEnabled = true
                    binding.dlPermanentSelectVillaTownEt.isEnabled = true
                    binding.dlParmanentVillaTownLandmarkEt.isEnabled = true
                    binding.dlParmanentHouseNumberEt.isEnabled = true
                    binding.dlParmanentVillaTownStreetEt.isEnabled = true
                    binding.dlParmanentVillaTownPincodeEt.isEnabled = true
                }

                binding.permanentAddress = permanentAdd
                binding.notifyChange()

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        binding.submitRequest.setOnClickListener {
            if (isValidFormData()) {

                Log.d("adhar_pht", adharData.pht)
                val intent = Intent(this, LearnerLicenseTrainingScreen::class.java)

                intent.putExtra(MultiServiceConstants.stateCd, stateCd)
                intent.putExtra(MultiServiceConstants.rtoCd, rtoCd)
                intent.putExtra(MultiServiceConstants.rtoName, rtoName)
                intent.putExtra(MultiServiceConstants.applicantFName, applicantFName)
                intent.putExtra(MultiServiceConstants.applicantMName, applicantMName)
                intent.putExtra(MultiServiceConstants.applicantLName, applicantLName)
                intent.putExtra(MultiServiceConstants.fullName, fullName)
                intent.putExtra(MultiServiceConstants.relationship, relationShipCd)
                intent.putExtra(MultiServiceConstants.relationFName, relationFName)
                intent.putExtra(MultiServiceConstants.relationMName, relationMName)
                intent.putExtra(MultiServiceConstants.relationLName, relationLName)
                intent.putExtra(MultiServiceConstants.gender, gender)
                intent.putExtra(MultiServiceConstants.dob, dob)
                intent.putExtra(MultiServiceConstants.placeOfBirth, placeOfBirth)
                intent.putExtra(MultiServiceConstants.country, country)
                intent.putExtra(MultiServiceConstants.educationQualification, eduQualification)
                intent.putExtra(MultiServiceConstants.bloodGroup, bloodGroup)
                intent.putExtra(MultiServiceConstants.landlineNo, landlineNo)
                intent.putExtra(MultiServiceConstants.emailId, emailID)
                intent.putExtra(MultiServiceConstants.applicantMobileNo, mobileNo)
                intent.putExtra(MultiServiceConstants.altMobileNo, altMobileNo)
                intent.putExtra(MultiServiceConstants.identificationMark1, idMark1)
                intent.putExtra(MultiServiceConstants.identificationMark2, idMark2)
                intent.putExtra(MultiServiceConstants.enteredAge, enteredAge)
                intent.putExtra(MultiServiceConstants.presHouseNo, binding.dlSelectHouseNumberEt.text.toString())
                intent.putExtra(MultiServiceConstants.presStreet, binding.dlSelectVillaTownStreetEt.text.toString())
                intent.putExtra(MultiServiceConstants.presLocation, binding.dlSelectVillaTownLandmarkEt.text.toString())
                intent.putExtra(MultiServiceConstants.presVillageOrTown, presentAdd.villageOrTown)
                intent.putExtra(MultiServiceConstants.presSubDistrict, presentAdd.subDistrict)
                intent.putExtra(MultiServiceConstants.presDistrict, presentAdd.district)
                intent.putExtra(MultiServiceConstants.presState, currStateCd)
                intent.putExtra(MultiServiceConstants.presPincode, binding.dlSelectVillaTownPincodeEt.text.toString())
                intent.putExtra(MultiServiceConstants.preSelectedVillOrTown, presSelectedVillOrTown)
                intent.putExtra(MultiServiceConstants.perHouseNo, binding.dlParmanentHouseNumberEt.text.toString())
                intent.putExtra(MultiServiceConstants.perStreet, binding.dlParmanentVillaTownStreetEt.text.toString())
                intent.putExtra(
                        MultiServiceConstants.perLocation,
                    binding.dlParmanentVillaTownLandmarkEt.text.toString()
                )
                intent.putExtra(MultiServiceConstants.permVillageOrTown, permanentAdd.villageOrTown)
                intent.putExtra(MultiServiceConstants.perSubDistrict, permanentAdd.subDistrict)
                intent.putExtra(MultiServiceConstants.perDistrict, permanentAdd.district)
                intent.putExtra(MultiServiceConstants.perState, perStateCd)
                intent.putExtra(MultiServiceConstants.perPinCode, binding.dlSelectVillaTownPincodeEt.text.toString())
                intent.putExtra(MultiServiceConstants.permSelectedVillOrTown, permSelectedVillOrTown)
                intent.putExtra(MultiServiceConstants.permanentAdd, permanentAdd)
                intent.putExtra(MultiServiceConstants.year, binding.yearEt.text.toString())
                intent.putExtra(MultiServiceConstants.month, binding.monthsEt.text.toString())
				intent.putExtra("campDesc", cmCampDesc)
                intent.putExtra("cmType", cmType)

                if (haveAadhaarData) {
                    // new API changes
                    // intent.putExtra(MultiServiceConstants.aadharData, aadharData)
                    intent.putExtra(MultiServiceConstants.aadharData, adharData)
                    intent.putExtra(MultiServiceConstants.ekycId, ekycID)
                    intent.putExtra(MultiServiceConstants.dataFromAadhar, haveAadhaarData)
                }

                startActivity(intent)

            }
        }


    }

    @SuppressLint("InflateParams", "SetTextI18n")
    private fun initUI() {
        mContext = this@LearnerLicenceAddressScreen
        session = LanguageKeySession(mContext)
        sarathiSession = SarthiSession(mContext)
        binding.mHeader.serviceLabel.text = sarathiSession.getName()
        binding.mHeader.backIcon.setOnClickListener {
            onBackPressed()
        }
        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        mClInter = ClInter.getInstance(mContext)

        mClDlViewModel = ViewModelProvider(
            this,
            ClModeFactory(ClDlRepo(mClInter))
        )[ClDlViewModel::class.java]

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
            message.text = session.getPrefsData(
                LanguageConstants.BelowLinePrintOnDl,
                MultiServiceConstants.addres_3
            )
            popupWindow.showAsDropDown(binding.topHolder, 0, 10)
        }

        binding.back.setOnClickListener {
            startActivity(Intent(this@LearnerLicenceAddressScreen, LearnerLicenceAadharScreen::class.java))
            finish()
        }
    }

    private fun apiCallingFun() {
        viewModel = ViewModelProvider(this)[ChangeOfAddressVM::class.java]

        if (CheckConnection.checkForInternet(this)) {
            pDialog.show()
            viewModel.getState()
        } else {
            Toast.makeText(
                mContext,
                session.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.kindly_check_your_internet_connection)
                ),
                Toast.LENGTH_LONG
            ).show()
        }

    }

    private fun apiResponseFun() {

        viewModel.dlStateResponse.observe(this) {
            try {
                pDialog.dismiss()
                if (it.statusCode == MultiServiceConstants.DZ) {
                    if (it.stateMaster?.isNotEmpty() == true) {
                        mStateList = it.stateMaster

                        val states: ArrayList<String> = ArrayList()
                        mStateList?.forEach { states.add(it?.stateName.toString()) }

                        var currentStateNameValue = ""
                        for (i in mStateList!!.indices) {
                            if (stateCd == mStateList!![i]!!.stateCode) {
                                currStateCd = mStateList!![i]!!.stateCode!!
                                perStateCd = mStateList!![i]!!.stateCode!!
                                currentStateNameValue = mStateList!![i]!!.stateName!!
                                break
                            }
                        }
                        //currStateCd = mStateList?.get(which)?.stateCode!!

                        binding.dlCurrentAddressStateEt.setText(currentStateNameValue)
                        binding.dlCurrentAddressStateEt.contentDescription = currStateCd

                        clearCurrentDist()
                        currStateCd.let { it1 ->
                            pDialog.dismiss()
                            viewModel.getDistrict(it1)
                        }


                        binding.dlPermanentAddressStateEt.setText(currentStateNameValue)
                        binding.dlPermanentAddressStateEt.contentDescription = perStateCd

                        clearPermanentDist()
                        perStateCd.let { it1 ->
                            pDialog.dismiss()
                            viewModel.getDistrict(it1)
                        }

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

            // new API changes
/*
            try {
                pDialog.dismiss()
                if (it?.statusCode == MultiServiceConstants.DZ) {
                    mCurrDistList = it.distMaster
                    mPermDistList = it.distMaster
                    if (haveAadhaarData && Utility.isNotNullEmpty(aadharData.dist)) {
                        var currentDistNameValue = ""
                        var currentDistCd = ""
                        for (i in mCurrDistList!!.indices) {
                            if (aadharData.dist == mCurrDistList!![i]!!.distName) {
                                currentDistNameValue = mCurrDistList!![i]!!.distName!!
                                currentDistCd = mCurrDistList!![i]!!.distCode!!
                                break
                            }
                        }
                        binding.dlCurrentAddressDistEt.setText(currentDistNameValue)
                        binding.dlCurrentAddressDistEt.contentDescription = currentDistCd
                        presentAdd.district = currentDistCd
                        clearCurrentTaluka()
                        currentDistCd.let {
                            pDialog.dismiss()
                            viewModel.getTaluka(
                                binding.dlCurrentAddressStateEt.contentDescription.toString(),
                                it
                            )

                        }

                        var permanentDistNameValue = ""
                        var permanentDistCd = ""
                        for (i in mPermDistList!!.indices) {
                            if (aadharData.dist == mPermDistList!![i]!!.distName) {
                                permanentDistNameValue = mCurrDistList!![i]!!.distName!!
                                permanentDistCd = mCurrDistList!![i]!!.distCode!!
                                break
                            }
                        }

                        binding.dlPermanentAddressDistEt.setText(permanentDistNameValue)
                        binding.dlPermanentAddressDistEt.contentDescription = permanentDistCd
                        permanentAdd.district = permanentDistCd
                        clearPermanentTaluka()
                        permanentDistCd.let {
                            pDialog.dismiss()
                            viewModel.getTaluka(
                                binding.dlPermanentAddressStateEt.contentDescription.toString(),
                                it
                            )

                        }
                    }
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
*/

            try {
                pDialog.dismiss()
                if (it?.statusCode == MultiServiceConstants.DZ) {
                    mCurrDistList = it.distMaster
                    mPermDistList = it.distMaster
                    if (haveAadhaarData && Utility.isNotNullEmpty(adharData.dist)) {
                        var currentDistNameValue = ""
                        var currentDistCd = ""
                        for (i in mCurrDistList!!.indices) {
                            if (adharData.dist == mCurrDistList!![i]!!.distName) {
                                currentDistNameValue = mCurrDistList!![i]!!.distName!!
                                currentDistCd = mCurrDistList!![i]!!.distCode!!
                                break
                            }
                        }
                        binding.dlCurrentAddressDistEt.setText(currentDistNameValue)
                        binding.dlCurrentAddressDistEt.contentDescription = currentDistCd
                        presentAdd.district = currentDistCd
                        clearCurrentTaluka()
                        currentDistCd.let {
                            pDialog.dismiss()
                            viewModel.getTaluka(
                                binding.dlCurrentAddressStateEt.contentDescription.toString(),
                                it
                            )
                        }
                        var permanentDistNameValue = ""
                        var permanentDistCd = ""
                        for (i in mPermDistList!!.indices) {
                            if (adharData.dist == mPermDistList!![i]!!.distName) {
                                permanentDistNameValue = mCurrDistList!![i]!!.distName!!
                                permanentDistCd = mCurrDistList!![i]!!.distCode!!
                                break
                            }
                        }

                        binding.dlPermanentAddressDistEt.setText(permanentDistNameValue)
                        binding.dlPermanentAddressDistEt.contentDescription = permanentDistCd
                        permanentAdd.district = permanentDistCd
                        clearPermanentTaluka()
                        permanentDistCd.let {
                            pDialog.dismiss()
                            viewModel.getTaluka(
                                binding.dlPermanentAddressStateEt.contentDescription.toString(),
                                it
                            )

                        }
                    }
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
                // new API changes
/*
                if (it?.statusCode == MultiServiceConstants.DZ) {
                    if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS)
                        mCurrTalukaList = it.takulaMaster
                    else
                        mPermTalukaList = it.takulaMaster

                    if (haveAadhaarData && Utility.isNotNullEmpty(aadharData.subDist)){
                        var permanentSubDistCd = ""
                        var permanentSubDistNameValue = ""
                        for (i in mPermTalukaList!!.indices) {
                            if (aadharData.subDist == mPermTalukaList!![i]!!.subDistname) {
                                permanentSubDistNameValue = mPermTalukaList!![i]!!.subDistname!!
                                permanentSubDistCd = mPermTalukaList!![i]!!.subDistcode!!
                                break
                            }
                        }
                        binding.dlPermanentAddressCityEt.setText(permanentSubDistNameValue)
                        binding.dlPermanentAddressCityEt.contentDescription = permanentSubDistCd
                        permanentAdd.subDistrict = permanentSubDistCd
                        //getPermanentVillageOrTownList(villageOrTown)

                        var currentSubDistCd = ""
                        var currentSubDistNameValue = ""
                        for (i in mCurrTalukaList!!.indices) {
                            if (aadharData.subDist == mCurrTalukaList!![i]!!.subDistname) {
                                currentSubDistNameValue = mCurrTalukaList!![i]!!.subDistname!!
                                currentSubDistCd = mCurrTalukaList!![i]!!.subDistcode!!
                                break
                            }
                        }
                        binding.dlCurrentAddressCityEt.setText(currentSubDistNameValue)
                        binding.dlCurrentAddressCityEt.contentDescription = currentSubDistCd
                        presentAdd.subDistrict = currentSubDistCd
                    }

                } else if (it?.statusCode == "01") {
                    popUpMsg(
                        session.getPrefsData(
                            LanguageConstants.NO_TALUKA_FOUND,
                            MultiServiceConstants.NO_TALUKA_FOUND
                        )
                    )
                } else {
                    popUpMsg(
                        session.getPrefsData(
                            LanguageConstants.NO_DETAILS,
                            getString(R.string.unable_to_get_details)
                        )
                    )
                }
                Log.e("dl_taluka", it.toString())
*/

                if (it?.statusCode == MultiServiceConstants.DZ) {
                    if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS)
                        mCurrTalukaList = it.takulaMaster
                    else
                        mPermTalukaList = it.takulaMaster

                    if (haveAadhaarData && Utility.isNotNullEmpty(adharData.subDist)){
                        var permanentSubDistCd = ""
                        var permanentSubDistNameValue = ""
                        for (i in mPermTalukaList!!.indices) {
                            if (adharData.subDist == mPermTalukaList!![i]!!.subDistname) {
                                permanentSubDistNameValue = mPermTalukaList!![i]!!.subDistname!!
                                permanentSubDistCd = mPermTalukaList!![i]!!.subDistcode!!
                                break
                            }
                        }
                        binding.dlPermanentAddressCityEt.setText(permanentSubDistNameValue)
                        binding.dlPermanentAddressCityEt.contentDescription = permanentSubDistCd
                        permanentAdd.subDistrict = permanentSubDistCd
                        //getPermanentVillageOrTownList(villageOrTown)

                        var currentSubDistCd = ""
                        var currentSubDistNameValue = ""
                        for (i in mCurrTalukaList!!.indices) {
                            if (adharData.subDist == mCurrTalukaList!![i]!!.subDistname) {
                                currentSubDistNameValue = mCurrTalukaList!![i]!!.subDistname!!
                                currentSubDistCd = mCurrTalukaList!![i]!!.subDistcode!!
                                break
                            }
                        }
                        binding.dlCurrentAddressCityEt.setText(currentSubDistNameValue)
                        binding.dlCurrentAddressCityEt.contentDescription = currentSubDistCd
                        presentAdd.subDistrict = currentSubDistCd
                    }

                } else if (it?.statusCode == "01") {
                    popUpMsg(
                        session.getPrefsData(
                            LanguageConstants.NO_TALUKA_FOUND,
                            MultiServiceConstants.NO_TALUKA_FOUND
                        )
                    )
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
                if (it?.statusCode == MultiServiceConstants.DZ) {
                    if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS)
                        mCurrVillageOrTownList = it.villageMaster
                    else
                        mPermVillageOrTownList = it.villageMaster
                } else {
                    popUpMsg(
                        session.getPrefsData(
                            LanguageConstants.NO_VILL_FOUND, MultiServiceConstants.NO_VILL_FOUND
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

//    private fun openStatePicker(fromWhere: String) {
//        try {
//            isCurrentOrPermanentAddress = fromWhere
//
//            val states: ArrayList<String> = ArrayList()
//            mStateList?.forEach { states.add(it?.stateName.toString()) }
//
//            val stringPickerDialog = StringPickerDialog.newInstance("Select State", states)
//            stringPickerDialog.show(supportFragmentManager, "StatePicker")
//
//            stringPickerDialog.setOnSelectedListener(object :
//                StringPickerDialog.OnSelectedListener {
//                override fun onSelect(`val`: String?, which: Int) {
//                    when (isCurrentOrPermanentAddress) {
//                        DL_RENEWAL_CURRENT_ADDRESS -> {
//                            try {
//                                currStateCd = mStateList?.get(which)?.stateCode!!
//
//                                binding.dlCurrentAddressStateEt.setText(`val`)
//                                binding.dlCurrentAddressStateEt.contentDescription = currStateCd
//
//                                clearCurrentDist()
//                                currStateCd.let {
//                                    pDialog.dismiss()
//                                    viewModel.getDistrict(it)
//                                }
//                            } catch (e: Exception) {
//                                e.printStackTrace()
//                            }
//
//                        }
//                        DL_RENEWAL_PERMANENT_ADDRESS -> {
//                            try {
//                                perStateCd = mStateList?.get(which)?.stateCode!!
//
//                                binding.dlPermanentAddressStateEt.setText(`val`)
//                                binding.dlPermanentAddressStateEt.contentDescription = perStateCd
//
//                                clearPermanentDist()
//                                perStateCd.let {
//                                    pDialog.dismiss()
//                                    viewModel.getDistrict(it)
//                                }
//                            } catch (e: Exception) {
//                                e.printStackTrace()
//                            }
//                        }
//                    }
//
//                }
//            })
//        } catch (e: Exception) {
//            e.printStackTrace()
//        }
//    }

    private fun openDistPicker(fromWhere: String) {
        try {
            isCurrentOrPermanentAddress = fromWhere

            val dists: ArrayList<String> = ArrayList()
            if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS) {
                mCurrDistList?.forEach { dists.add(it?.distName.toString()) }
            } else {
                mPermDistList?.forEach { dists.add(it?.distName.toString()) }
            }

            val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_Districts, dists)
            stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.DistPicker)

            stringPickerDialog.setOnSelectedListener(object :
                StringPickerDialog.OnSelectedListener {
                override fun onSelect(`val`: String?, which: Int) {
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

            val villageOrTown: String

            val lists: ArrayList<String> = ArrayList()
            when (isCurrentOrPermanentAddress) {
                DL_RENEWAL_CURRENT_ADDRESS -> {
                    mCurrTalukaList?.forEach { lists.add(it?.subDistname.toString()) }
                    villageOrTown = if (binding.townRb.isChecked) "U" else "R"
                    presSelectedVillOrTown = villageOrTown
                }
                else -> {
                    mPermTalukaList?.forEach { lists.add(it?.subDistname.toString()) }
                    villageOrTown = if (binding.dlPermanentTownRb.isChecked) "U" else "R"
                    permSelectedVillOrTown = villageOrTown
                }
            }


            val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_Taluka, lists)
            stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.TalukaPicker)

            stringPickerDialog.setOnSelectedListener(object :
                StringPickerDialog.OnSelectedListener {
                @SuppressLint("SetTextI18n")
                override fun onSelect(`val`: String?, which: Int) {
                    when (isCurrentOrPermanentAddress) {
                        DL_RENEWAL_CURRENT_ADDRESS -> {
                            val code = mCurrTalukaList?.get(which)?.subDistcode
                            binding.dlCurrentAddressCityEt.setText(`val`)
                            binding.dlCurrentAddressCityEt.contentDescription = code
                            presentAdd.subDistrict = code
                            getCurrentVillageOrTownList(villageOrTown)

                            if (haveAadhaarData){
                                // new API changes
                                //if (Utility.isNotNullEmpty(aadharData.landMark)) {
                                if (Utility.isNotNullEmpty(adharData.landMark)) {
//                                    binding.dlSelectVillaTownLandmarkEt.setText(aadharData.landMark + ", " + binding.dlCurrentAddressCityEt.text.toString() + ", " +
//                                            binding.dlCurrentAddressDistEt.text.toString() + ", " +
//                                            binding.dlCurrentAddressStateEt.text.toString())
                                    binding.dlSelectVillaTownLandmarkEt.setText(adharData.landMark + ", " + binding.dlCurrentAddressCityEt.text.toString() + ", " +
                                            binding.dlCurrentAddressDistEt.text.toString() + ", " +
                                            binding.dlCurrentAddressStateEt.text.toString())
                                }else {
                                    //binding.dlSelectVillaTownLandmarkEt.setText(binding.dlCurrentAddressCityEt.text.toString() + ", " + aadharData.localityIfAny + ", " + aadharData.dist + ", " + aadharData.state)
                                    binding.dlSelectVillaTownLandmarkEt.setText(binding.dlCurrentAddressCityEt.text.toString() + ", " + adharData.localityIfAny + ", " + adharData.dist + ", " + adharData.state)
                                    /*binding.dlSelectVillaTownLandmarkEt.setText(
                                        binding.dlCurrentAddressCityEt.text.toString() + ", " +
                                                binding.dlCurrentAddressDistEt.text.toString() + ", " +
                                                binding.dlCurrentAddressStateEt.text.toString()
                                    )*/
                                }
                            }else {
                                binding.dlSelectVillaTownLandmarkEt.setText(
                                    binding.dlCurrentAddressCityEt.text.toString() + ", " +
                                            binding.dlCurrentAddressDistEt.text.toString() + ", " +
                                            binding.dlCurrentAddressStateEt.text.toString()
                                )
                            }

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

            val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.select_Village_Town, lists)
            stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.VillageTownPicker)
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

            if (binding.villageRb.isChecked) {
                binding.dlPermanentVillageRb.isChecked = true
            } else if (binding.townRb.isChecked) {
                binding.dlPermanentTownRb.isChecked = true
            }

            permSelectedVillOrTown = presSelectedVillOrTown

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
        } else if (binding.monthsEt.text!!.isNotEmpty() &&  binding.monthsEt.text.toString().toInt() > 11) {
            Toast.makeText(
                this,
                session.getPrefsData(
                    LanguageConstants.duration_month_0_12,
                        MultiServiceConstants.DURATION_MONTH_T
                ),
                Toast.LENGTH_SHORT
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
        } else if (!haveAadhaarData && binding.dlPermanentAddressDistEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PDISTRCIT,
                    getString(R.string.sel_p_dis)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (!haveAadhaarData && binding.dlPermanentAddressCityEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PTALUKA,
                    getString(R.string.sel_p_tal)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (!haveAadhaarData && binding.dlParmanentVillaTownLandmarkEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PMARK,
                    getString(R.string.sel_p_lm)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (!haveAadhaarData && binding.dlParmanentVillaTownPincodeEt.text.isEmpty()) {
            Toast.makeText(
                this, session.getPrefsData(
                    LanguageConstants.Select_PIN_CODE,
                    getString(R.string.enter_correct_pincode)
                ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (!haveAadhaarData && binding.dlParmanentVillaTownPincodeEt.text.length < 6) {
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