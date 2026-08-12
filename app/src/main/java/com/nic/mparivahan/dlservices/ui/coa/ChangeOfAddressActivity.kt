package com.nic.mparivahan.dlservices.ui.coa

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.preference.PreferenceManager
import android.util.Log
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.view.Gravity
import android.view.View
import android.view.Window
import android.view.WindowMetrics
import android.widget.AdapterView
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormFactory
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormRepo
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormVM
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitInterface
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitRequest
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.addressChangeDl
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormElRepo
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligFactory
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligVM
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormOneRequest
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FromEligCheck
import com.nic.mparivahan.DLServicesAuth.View.DlServiceDetailsActivity
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.DOEkycX
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.Adapters.StepsAdapter
import com.nic.mparivahan.DlCombineServices.CombineRepo
import com.nic.mparivahan.DlCombineServices.CombineReq
import com.nic.mparivahan.DlCombineServices.CombineServFactory
import com.nic.mparivahan.DlCombineServices.CombineServiceInterface
import com.nic.mparivahan.DlCombineServices.CombineViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.databinding.ActivityChangeOfAddressBinding
import com.nic.mparivahan.dlservices.AppCatAdapter
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.DlLog.DlLogCapture
import com.nic.mparivahan.dlservices.data.model.*
import com.nic.mparivahan.dlservices.ui.acknow.DLServiceAcknowlegementActivity
import com.nic.mparivahan.dlservices.ui.changeName.ChangeOfName
import com.nic.mparivahan.dlservices.ui.dlextract.DLExtractActivity
import com.nic.mparivahan.dlservices.ui.dobChange.DobChangeActivity
import com.nic.mparivahan.dlservices.ui.dublicatedl.DLDuplicateActivity
import com.nic.mparivahan.dlservices.ui.hillService.HillReligion
import com.nic.mparivahan.dlservices.ui.idp.DLIdpActivity
import com.nic.mparivahan.dlservices.ui.renewalofdl.RenewalOfDLActivity
import com.nic.mparivahan.dlservices.ui.replacementdl.DLReplecementActivity
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_CURRENT_ADDRESS
import com.nic.mparivahan.dlservices.utilities.DL_RENEWAL_PERMANENT_ADDRESS
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import com.nic.mparivahan.dlservices.widget.StringPickerDialog
import java.util.*

class ChangeOfAddressActivity : BaseActivity() {

     private lateinit var viewModel: ChangeOfAddressVM

    private var mStateList: List<StateMasterItem?>? = null

    private var mCurrDistList: List<DistrictsMasterItem?>? = null
    private var mPermDistList: List<DistrictsMasterItem?>? = null
    private var mCurrTalukaList: List<TalukaMasterItem?>? = null
    private var mPermTalukaList: List<TalukaMasterItem?>? = null
    private var mCurrVillageOrTownList: List<VillageOrTownMasterItem?>? = null
    private var mPermVillageOrTownList: List<VillageOrTownMasterItem?>? = null

    private lateinit var mBinding: ActivityChangeOfAddressBinding

    private var isCurrentOrPermanentAddress: String = ""

    var presentAdd = DlAddress("", "", "", "", "", "", "", "")
    var permanentAdd = DlAddress("", "", "", "", "", "", "", "")

    lateinit var bioRecGenesis: String
    lateinit var allowAddrChangeAtDlservReqst: String
    var dlNo: String? = null
    var dob: String? = null
    var mobile_no: String? = null
    var rto_cd: String = ""
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseStateCode: String = ""
    var lastEndorseRTOCode: String = ""
    var state_value: String = ""
    var purCode: String = MultiServiceConstants.ZERO
    var whatServiceRequired: HashMap<String?, String?> = HashMap()

    lateinit var dlDetails: DldetobjX
    lateinit var sarthiSession: SarthiSession

    lateinit var mProgressBar: ProgressBar

    lateinit var mSessionmanger: UserSessionManager

    lateinit var currStateCd: String
    lateinit var perStateCd: String

    var appCategory: String = MultiServiceConstants.ZERO

    lateinit var langSession: LanguageKeySession

    // Form Changes
    var form1FlagDLserReq: String = MultiServiceConstants.N
    var submitFormOne: String = MultiServiceConstants.N
    var aString: String = ""
    var bString: String = ""
    var cString: String = ""
    var dString: String = ""
    var eString: String = ""
    var fString: String = ""
    var gString: String = MultiServiceConstants.N

    lateinit var mFormEligVM: FormEligVM
    lateinit var mFormsInterface: FromEligCheck
    lateinit var mSubmitFormVM: SubmitFormVM
    lateinit var mSubmitInterface: SubmitInterface
    lateinit var mContext: Context

    // Multi Service Changes
    lateinit var multiListName: java.util.ArrayList<String>
    lateinit var listHeaderSteps: ArrayList<String>
    var COA: Boolean = false
    var widthPixels: Int = 0
    var serialNo: Int = 0
    var metaflag: String = ""
    private lateinit var mCombineViewModel: CombineViewModel
    lateinit var mCombineServiceInterface: CombineServiceInterface

    lateinit var eKYCId: String
    lateinit var eKYCOpted: String
    lateinit var eKYCGender: String
    lateinit var eKYCPhoto: String

    private lateinit var aadharData: Aadarkyc.DOEkyc
    private var presSelectedVillOrTown = ""
    private var permSelectedVillOrTown = ""
    lateinit var pDialog: ProgressDialog
    private lateinit var adharData: DOEkycX

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_change_of_address)
        sarthiSession = SarthiSession(this)
        mSessionmanger = UserSessionManager(this)
        langSession = LanguageKeySession(this)

        mContext = this@ChangeOfAddressActivity
        addressChangeDl(this, mBinding)

        mProgressBar = findViewById(R.id.pb_coa)

        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
                langSession.getPrefsData(
                        LanguageConstants.label_challan_please_wait,
                        getString(R.string.please_wait)
                )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        initSetup()
        initViewModel()
        listener()
        appCategoryFun()

        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {

            mCombineServiceInterface = CombineServiceInterface.getInstance(this)
            mCombineViewModel = ViewModelProvider(
                this,
                CombineServFactory(CombineRepo(mCombineServiceInterface))
            )[CombineViewModel::class.java]

            observers()
        }
        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        // Multi Service Changes
        if (Contstant.Nexgendebug) {
            mBinding.mHeader.llLl.visibility = View.GONE
            mBinding.multiHead.mvvmHeaderInner.visibility = View.VISIBLE
            mBinding.txtViewDetails.visibility = View.GONE
            mBinding.dlNoTxt.visibility = View.GONE
            mBinding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
            mBinding.multiHead.serviceLabelDl.paintFlags =
                    mBinding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        } else {
            //   mBinding.mHeader.headerFile.visibility = View.VISIBLE
            mBinding.multiHead.mvvmHeaderInner.visibility = View.GONE
            mBinding.mHeader.serviceLabel.text = sarthiSession.getName()
            mBinding.txtViewDetails.visibility = View.VISIBLE
            mBinding.dlNoTxt.visibility = View.VISIBLE
        }

        setUpData()
    }

    @SuppressLint("SetTextI18n")
    private fun setUpData() {
        if (sarthiSession.getKycOpted() == MultiServiceConstants.Y ) {
            mBinding.sameAsCurrentAddressCb.isEnabled = false
            mBinding.sameAsCurrentAddressCb.isClickable = false
            mBinding.sameAsCurrentAddressCb.isChecked = false
            mBinding.dlParmanentHouseNumberEt.isFocusable = false
            mBinding.dlParmanentVillaTownLandmarkEt.isFocusable = false
            mBinding.dlParmanentVillaTownStreetEt.isFocusable = false
            mBinding.dlParmanentVillaTownPincodeEt.isFocusable = false
            mBinding.dlPermanentAddressDistEt.isFocusable = false
            mBinding.dlPermanentAddressDistEt.isEnabled = false
            mBinding.dlPermanentAddressCityEt.isFocusable = false
            mBinding.dlPermanentAddressCityEt.isEnabled = false
            mBinding.dlPermanentSelectVillaTownEt.isEnabled = false
            mBinding.dlPermanentVillageRb.isClickable = false
            mBinding.dlPermanentVillageRb.isEnabled = false
            mBinding.dlPermanentTownRb.isEnabled = false
            mBinding.dlPermanentTownRb.isClickable = false
            mBinding.dlPermanentSelectVillaTownEt.isFocusable = false

/*
            if (Utility.isNotNullEmpty(aadharData.house)) {
                mBinding.dlParmanentHouseNumberEt.setText(aadharData.house)
                mBinding.dlSelectHouseNumberEt.setText(aadharData.house)
            }

            if (Utility.isNotNullEmpty(aadharData.localityIfAny)) {
                mBinding.dlParmanentVillaTownStreetEt.setText(aadharData.localityIfAny)
                mBinding.dlSelectVillaTownStreetEt.setText(aadharData.localityIfAny)
            }

            if (Utility.isNotNullEmpty(aadharData.landMark)) {
                mBinding.dlParmanentVillaTownLandmarkEt.setText(aadharData.landMark)
                mBinding.dlSelectVillaTownLandmarkEt.setText(aadharData.landMark)
            }else {
                mBinding.dlParmanentVillaTownLandmarkEt.setText(aadharData.localityIfAny + ", " + aadharData.dist + ", " + aadharData.state)
                mBinding.dlSelectVillaTownLandmarkEt.setText(aadharData.localityIfAny + ", " + aadharData.dist + ", " + aadharData.state)
            }
            if (Utility.isNotNullEmpty(aadharData.pincode)) {
                mBinding.dlParmanentVillaTownPincodeEt.setText(aadharData.pincode)
                mBinding.dlSelectVillaTownPincodeEt.setText(aadharData.pincode)
            }
*/

            // new API changes
            if (Utility.isNotNullEmpty(adharData.house)) {
                mBinding.dlParmanentHouseNumberEt.setText(adharData.house)
                mBinding.dlSelectHouseNumberEt.setText(adharData.house)
            }

            if (Utility.isNotNullEmpty(adharData.localityIfAny)) {
                mBinding.dlParmanentVillaTownStreetEt.setText(adharData.localityIfAny)
                mBinding.dlSelectVillaTownStreetEt.setText(adharData.localityIfAny)
            }

            if (Utility.isNotNullEmpty(adharData.landMark)) {
                mBinding.dlParmanentVillaTownLandmarkEt.setText(adharData.landMark)
                mBinding.dlSelectVillaTownLandmarkEt.setText(adharData.landMark)
            }else {
                mBinding.dlParmanentVillaTownLandmarkEt.setText(adharData.localityIfAny + ", " + adharData.dist + ", " + adharData.state)
                mBinding.dlSelectVillaTownLandmarkEt.setText(adharData.localityIfAny + ", " + adharData.dist + ", " + adharData.state)
            }
            if (Utility.isNotNullEmpty(adharData.pincode)) {
                mBinding.dlParmanentVillaTownPincodeEt.setText(adharData.pincode)
                mBinding.dlSelectVillaTownPincodeEt.setText(adharData.pincode)
            }


            isCurrentOrPermanentAddress = DL_RENEWAL_CURRENT_ADDRESS

        } else {
            mBinding.sameAsCurrentAddressCb.isEnabled = true
            mBinding.sameAsCurrentAddressCb.isClickable = true
            mBinding.dlParmanentHouseNumberEt.isFocusable = true
            mBinding.dlParmanentVillaTownLandmarkEt.isFocusable = true
            mBinding.dlParmanentVillaTownStreetEt.isFocusable = true
            mBinding.dlParmanentVillaTownPincodeEt.isFocusable = true
            mBinding.dlPermanentAddressDistEt.isFocusable = true
            mBinding.dlPermanentAddressDistEt.isEnabled = true
            mBinding.dlPermanentAddressCityEt.isFocusable = false
            mBinding.dlPermanentAddressCityEt.isEnabled = true
            mBinding.dlPermanentVillageRb.isClickable = true
            mBinding.dlPermanentVillageRb.isEnabled = true
            mBinding.dlPermanentTownRb.isEnabled = true
            mBinding.dlPermanentTownRb.isClickable = true
            mBinding.dlPermanentSelectVillaTownEt.isFocusable = true
            mBinding.dlPermanentSelectVillaTownEt.isEnabled = true
        }
    }


    @SuppressLint("SuspiciousIndentation")
    private fun observers() {


        mCombineViewModel.submitCombineData.observe(this, androidx.lifecycle.Observer {
            mBinding.submitRequest.setInProgress(false)
            try {
                if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.DZ)) {

                    if (it?.dlSubmitresult?.Result?.isNotEmpty() == true) {
                        val dlAckno = DLServiceAcknowlegementActivity()

                        it.dlSubmitresult.Result[0]?.let { it1 ->

                            try {
                                var codes = ""


                                if (multiListName.contains(
                                                langSession.getPrefsData(
                                                        LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                                                        MultiServiceConstants.DL_DUPLICATE_NEW
                                                )
                                        )
                                ) {
                                    codes = codes +MultiServiceConstants.FOT + ","
                                }

                                if (multiListName.contains(
                                                langSession.getPrefsData(
                                                        LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                                        MultiServiceConstants.DL_RENEWAL_NEW
                                                )
                                        )
                                ) {
                                    codes = codes +MultiServiceConstants.FOF + ","
                                }

                                if (multiListName.contains(
                                                langSession.getPrefsData(
                                                        LanguageConstants.revalidtion_expired_dl,
                                                        MultiServiceConstants.DL_RENEWAL_EXPIRED
                                                )
                                        )
                                ) {
                                    codes = codes + MultiServiceConstants.FT_SEVEN + ","
                                }

                                if (multiListName.contains(
                                                langSession.getPrefsData(
                                                        LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                                        MultiServiceConstants.DL_COA_NEW
                                                )
                                        )
                                ) {
                                    codes = codes + MultiServiceConstants.FO_FIVE + ","
                                }

                                if (multiListName.contains(
                                                langSession.getPrefsData(
                                                        LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                                                        MultiServiceConstants.DL_REPLACEMENT_NEW
                                                )
                                        )
                                ) {
                                    codes = codes + MultiServiceConstants.FOS + ","
                                }

                                if (multiListName.contains(
                                                langSession.getPrefsData(
                                                        LanguageConstants.CHECK_DL_SERV_EXTRACT_DL,
                                                        MultiServiceConstants.DL_EXTRACT_NEW
                                                )
                                        )
                                ) {
                                    codes = codes + MultiServiceConstants.FTT + ","
                                }

                                if (multiListName.contains(
                                                langSession.getPrefsData(
                                                        LanguageConstants.hill_region_title,
                                                        MultiServiceConstants.DL_HILL_REGION_NEW
                                                )
                                        )
                                ) {
                                    codes = codes + MultiServiceConstants.FTF + ","
                                }

                                if (multiListName.contains(
                                                langSession.getPrefsData(
                                                        LanguageConstants.change_name_dl,
                                                        MultiServiceConstants.DL_CHANGE_NAME_NEW
                                                )
                                        )
                                ) {
                                    codes = codes + MultiServiceConstants.FT_SIX + ","
                                }

                                if (multiListName.contains(
                                                langSession.getPrefsData(
                                                        LanguageConstants.change_birth_dl,
                                                        MultiServiceConstants.DL_CHANGE_DOB_NEW
                                                )
                                        )
                                ) {
                                    codes = codes + MultiServiceConstants.FFE
                                }


                                DlLogCapture.DlLogService(
                                        this,
                                        MultiServiceConstants.OT_TF,
                                        MultiServiceConstants.S,
                                        it1.applicationDate,
                                        //Integer.valueOf(it1.applicationNo),
                                        it1.applicationNo!!.toLong(),
                                        Integer.parseInt(mSessionmanger.getID()),
                                        it1.dateofBirth,
                                        it1.dlno!!,
                                        MultiServiceConstants.N,
                                        MultiServiceConstants.N,
                                        it1.applicantGender,
                                        mobile_no!!,
                                        false,
                                        codes,
                                        lastEndorseRTOCode,
                                        lastEndorseStateCode
                                )

                            } catch (e: Exception) {
                                //Log.d("valiii", e.localizedMessage)
                            }

                            dlAckno.start(
                                    this,
                                    it1,
                                    lastEndorseRTOCode,
                                    dlDetails,
                                    dlNo,
                                    dob,
                                    mobile_no,
                                    lastEndorseRto,
                                    lastEndorseState,
                                    lastEndorseStateCode,
                                    listHeaderSteps
                            )
                        }
                    }

                } else {
                    if (it.dlSubmitresult?.ReqStatus.isNullOrEmpty()) {
                        pop_up_msg(
                                langSession.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)
                                )
                        )
                    } else {
                        pop_up_msg(it.dlSubmitresult?.ReqStatus!!)
                    }
                }

            } catch (e: Exception) {
                mBinding.submitRequest.setInProgress(false)
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        })

        mCombineViewModel.mString.observe(this, androidx.lifecycle.Observer {
            mBinding.submitRequest.setInProgress(false)
            pop_up_msg(
                    langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                    )
            )
        })

    }

    private fun appCategoryFun() {
        var mAppCatPojo = java.util.ArrayList<AppCatPojo>()
        if (mBinding.submitRequest.text.equals(
                        langSession.getPrefsData(
                                LanguageConstants.BTN_DL_SERV_NEXT,
                                MultiServiceConstants.Next
                        )
                )
        ) {
            mBinding.llCat.visibility = View.GONE
        } else {
            mBinding.llCat.visibility = View.VISIBLE

            mAppCatPojo.add(0, AppCatPojo(MultiServiceConstants.ZERO, MultiServiceConstants.APP_CATEGORY))
            mAppCatPojo.add(1, AppCatPojo(MultiServiceConstants.G, MultiServiceConstants.General))
            mAppCatPojo.add(2, AppCatPojo(MultiServiceConstants.R, MultiServiceConstants.Repatriate))
            mAppCatPojo.add(3, AppCatPojo(MultiServiceConstants.T, MultiServiceConstants.Refugees))
            mAppCatPojo.add(4, AppCatPojo(MultiServiceConstants.X, MultiServiceConstants.Ex_Servicemen))
            mAppCatPojo.add(5, AppCatPojo(MultiServiceConstants.F, MultiServiceConstants.for_dip))
            mAppCatPojo.add(6, AppCatPojo(MultiServiceConstants.D, MultiServiceConstants.for_for))
            mAppCatPojo.add(7, AppCatPojo(MultiServiceConstants.O, MultiServiceConstants.OCI))
            mAppCatPojo.add(8, AppCatPojo(MultiServiceConstants.P, MultiServiceConstants.Differently_Abled))



            val catAdapter = AppCatAdapter(this, mAppCatPojo as ArrayList<AppCatPojo?>?)
            mBinding.spnAppCat.adapter = catAdapter

            for (counter in 0 until mAppCatPojo.size) {
                if (sarthiSession.getAppCatValue().trim() == mAppCatPojo[counter].appCode.trim()) {
                    mBinding.spnAppCat.setSelection(counter)
                    break
                }
            }
        }

        mBinding.spnAppCat.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                appCategory = mAppCatPojo[i].appCode
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        })

        if (bioRecGenesis.equals(MultiServiceConstants.S)) {
            mBinding.spnAppCat.setEnabled(true)
        } else {
            if (appCategory.equals(MultiServiceConstants.ZERO)) {
                mBinding.spnAppCat.setEnabled(true)
            } else {
                mBinding.spnAppCat.setEnabled(false)
            }
        }

    }

    private fun initSetup() {

        try {
            bioRecGenesis = intent.getStringExtra(MultiServiceConstants.bioRecGenesis).toString()
            allowAddrChangeAtDlservReqst =  intent.getStringExtra(MultiServiceConstants.allowAddrChangeAtDlservReqst).toString()
            /*Log.d("valueCoa", bioRecGenesis+"-"+allowAddrChangeAtDlservReqst)*/

            dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
            dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
            mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
            rto_cd = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTOCode) as String
            state_value = intent.getStringExtra(MultiServiceConstants.state_value) as String
            purCode = intent.getStringExtra(MultiServiceConstants.purCode) as String

            lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
            lastEndorseState = intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
            lastEndorseStateCode = intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String

            lastEndorseRTOCode = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTOCode) as String
            whatServiceRequired =   intent.getSerializableExtra(MultiServiceConstants.whatServiceRequired) as HashMap<String?, String?>
            dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX

//            eKYCId = intent.getStringExtra("eKYCId") as String
//            eKYCOpted = intent.getStringExtra("eKYCOpted") as String
//            eKYCGender = intent.getStringExtra("eKYCGender") as String
//            eKYCPhoto = intent.getStringExtra("eKYCapplicantPhoto") as String


            mBinding.dlNoTxt.text =  langSession.getPrefsData(LanguageConstants.DL_NO, MultiServiceConstants.dlno) + " " + dlNo
            //mBinding.dlNoTxt.setPaintFlags(mBinding.dlNoTxt.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)

            if (dlDetails.bioImgObj?.biPhoto == null) {
                mBinding.roundCardView.visibility = View.GONE
                mBinding.iconImage.visibility = View.VISIBLE
            } else {
                mBinding.roundCardView.visibility = View.VISIBLE
                mBinding.iconImage.visibility = View.GONE
                mBinding.ivReportTrafficViolationIcon.setImageBitmap(
                        Utility.decodeBase64Bitmap(
                                dlDetails.bioImgObj?.biPhoto
                        )
                )
            }

            if (sarthiSession.getKycOpted() == MultiServiceConstants.Y) {
                // new API changes
                adharData = intent.getSerializableExtra(MultiServiceConstants.aadharData)  as DOEkycX
//              aadharData = intent.getParcelableExtra(MultiServiceConstants.aadharData)!!
            }


            // Multi Service Changes

            if (sarthiSession.getCode() ==  MultiServiceConstants.NFZ) {

                serialNo = intent.getIntExtra(MultiServiceConstants.serialNo, 0)
                multiListName = intent.getSerializableExtra(MultiServiceConstants.multiList) as java.util.ArrayList<String>
                listHeaderSteps =  intent.getSerializableExtra(MultiServiceConstants.listHeaderSteps) as ArrayList<String>
                metaflag = intent.getStringExtra(MultiServiceConstants.metaflag) as String
                COA = intent.getSerializableExtra(MultiServiceConstants.COA) as Boolean

                try {

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                        val windowMetrics: WindowMetrics =
                                getWindowManager().getMaximumWindowMetrics()
                        val bounds: Rect = windowMetrics.bounds
                        widthPixels = bounds.right
                        //Log.d("Width", widthPixels.toString())

                    } else {
                        widthPixels = resources.displayMetrics.widthPixels
                        //Log.d("Width 1", widthPixels.toString())
                    }

                    mBinding.multiHead.serviceLabelDl.paintFlags =
                            mBinding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG


                    if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                        try {
                            if (listHeaderSteps.size > 1) {
                                mBinding.multiSteps.layoutManager = LinearLayoutManager(
                                        this, LinearLayoutManager.HORIZONTAL,
                                        false
                                )
                                val adapter = StepsAdapter(
                                        listHeaderSteps,
                                        this@ChangeOfAddressActivity,
                                        serialNo,
                                        widthPixels,
                                        langSession.getPrefsData(
                                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                                MultiServiceConstants.DL_COA_NEW
                                        )!!
                                )
                                mBinding.multiSteps.adapter = adapter

                            }
                        } catch (e: Exception) {
                        }

                    }

                    if (serialNo == multiListName.size) {
                        mBinding.submitRequest.text =
                                langSession.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT, MultiServiceConstants.Submit)
                    } else {
                        mBinding.submitRequest.text =
                                langSession.getPrefsData(LanguageConstants.BTN_DL_SERV_NEXT, MultiServiceConstants.Next)
                    }

                } catch (e: Exception) {
                }
            } else {
            }


            mBinding.multiHead.serviceLabelDl.setOnClickListener {
                try {
                    val intent = Intent(this, DlServiceDetailsActivity::class.java)
                    intent.putExtra(MultiServiceConstants.DL, dlNo)
                    intent.putExtra(MultiServiceConstants.dob, dob)
                    intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
                    intent.putExtra(MultiServiceConstants.Mobile_no, mobile_no)
                    intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
                    intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
                    intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
                    intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
                    intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)
                    if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                        intent.putExtra(MultiServiceConstants.multiList, multiListName)
                    }

                    startActivity(intent)

                } catch (e: Exception) {

                }
            }

            mBinding.multiHead.serviceLabel.setOnClickListener {

                if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                    try {
                        if (listHeaderSteps.size > 1) {
                            val d = Dialog(this)
                            d.setContentView(R.layout.layout_multi)
                            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

                            val service_label_cross =
                                    d.findViewById(R.id.service_label_cross) as ImageView
                            val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
                            val service_label_list =
                                    d.findViewById(R.id.service_label_list) as TextView
                            val service_label_list_serial =
                                    d.findViewById(R.id.service_label_list_serial) as TextView

                            val dl_services = d.findViewById(R.id.dl_services) as TextView

                            pop_up_close.text = langSession.getPrefsData(
                                    LanguageConstants.BTN_OK, MultiServiceConstants.OK
                            )

                            dl_services.text = langSession.getPrefsData(
                                    LanguageConstants.TITLE_DL_SERVICES, MultiServiceConstants.Driving_Licence_Services
                            )

                            service_label_cross.setOnClickListener {
                                d.dismiss()
                            }

                            pop_up_close.setOnClickListener {
                                d.dismiss()
                            }

                            var servicesName = ""
                            var servicesSerial = ""

                            for (item in listHeaderSteps.indices) {
                                servicesName += listHeaderSteps[item] + "\n"
                                servicesSerial += (item + 1).toString() + "." + "\n"

                            }

                            service_label_list.text = servicesName
                            service_label_list_serial.text = servicesSerial

                            val window: Window = d.window!!
                            window.setGravity(Gravity.TOP)

                            window.setLayout(
                                    LinearLayout.LayoutParams.WRAP_CONTENT,
                                    LinearLayout.LayoutParams.WRAP_CONTENT
                            )
                            d.show()

                        }
                    } catch (e: Exception) {
                    }

                }
            }

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                try {
                    if (listHeaderSteps.size == 1) {
                        mBinding.multiHead.serviceLabel.text = listHeaderSteps[0]
                    } else {
                        mBinding.multiHead.serviceLabel.text = langSession.getPrefsData(
                                LanguageConstants.dl_services,
                                getString(R.string.dl_services)
                        )!!
                        mBinding.multiHead.serviceLabel.paintFlags =
                                mBinding.multiHead.serviceLabel.paintFlags or
                                        Paint.UNDERLINE_TEXT_FLAG
                    }
                } catch (e: Exception) {
                }
            } else {
/*
                mBinding.multiHead.serviceLabel.text = langSession.getPrefsData(
                        LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                        MultiServiceConstants.DL_COA_NEW
                )
*/
                mBinding.multiHead.serviceLabel.text = sarthiSession.getName()
            }
        } catch (e: Exception) {

        }

        prepareAddress()
    }

    private fun prepareAddress() {
        try {
            val per1 = dlDetails.bioObj.bioPermAdd1
            val per2 = dlDetails.bioObj.bioPermAdd2
            val per3 = dlDetails.bioObj.bioPermAdd3
            val per4 = dlDetails.bioObj.bioPermPin

            val pre1 = dlDetails.bioObj.bioTempAdd1
            val pre2 = dlDetails.bioObj.bioTempAdd2
            val pre3 = dlDetails.bioObj.bioTempAdd3
            val pre4 = dlDetails.bioObj.bioTempPin

            mBinding.permanentAddressTxt.text = "$per1 $per2 $per3 $per4"
            mBinding.presentAddressTxt.text = "$pre1 $pre2 $pre3 $pre4"


            if (bioRecGenesis.equals(MultiServiceConstants.S, true) && sarthiSession.getCode() != MultiServiceConstants.THREE) {

                mBinding.tvNewCurrAddrDetail.text = langSession.getPrefsData(
                        LanguageConstants.CURRENT_ADD_DETAILS,
                        getString(R.string.current_address_details)
                )
                mBinding.tvNewPermAddrDetail.text = langSession.getPrefsData(
                        LanguageConstants.PERMANENT_ADD_DETAILS,
                        getString(R.string.perm_add_det)
                )


                if (pre1 != null) {
                    mBinding.dlSelectHouseNumberEt.setText(pre1)
                }
                if (pre2 != null) {
                    mBinding.dlSelectVillaTownStreetEt.setText(pre2)
                }
                if (pre3 != null) {
                    mBinding.dlSelectVillaTownLandmarkEt.setText(pre3)
                }

                if (per1 != null) {
                    mBinding.dlParmanentHouseNumberEt.setText(pre1)
                }
                if (per2 != null) {
                    mBinding.dlParmanentVillaTownStreetEt.setText(pre2)
                }
                if (per3 != null) {
                    mBinding.dlParmanentVillaTownLandmarkEt.setText(pre3)
                }
            }

        } catch (e: Exception) {
            Toast.makeText(this, e.localizedMessage, Toast.LENGTH_LONG).show()
        }
    }

    private fun initViewModel() {
        viewModel = ViewModelProvider(this).get(ChangeOfAddressVM::class.java)
        mBinding.lifecycleOwner = this

        mBinding.presentAddress = presentAdd
        mBinding.permanentAddress = permanentAdd

        try {
//            mBinding.dlCurrentAddressStateEt.setText(lastEndorseState)
//            mBinding.dlPermanentAddressStateEt.setText(lastEndorseState)

            if (CheckConnection.checkForInternet(this)) {
                pDialog.show()
                viewModel.getState()

            } else {
                Toast.makeText(
                        applicationContext, langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
            }

        } catch (e: Exception) {
        }


        viewModel.dlStateResponse.observe(this) {
            pDialog.dismiss()
            try {
                mProgressBar.visibility = View.GONE
                if (it.statusCode == MultiServiceConstants.DZ) {
                    if (it.stateMaster?.isNotEmpty() == true) {
                        mStateList = it.stateMaster

                        // Adhar Changes
                        try{

                        }catch (e : Exception){}
                        val states: ArrayList<String> = ArrayList()
                        mStateList?.forEach { states.add(it?.stateName.toString()) }

                        var currentStateNameValue = ""
                        for (i in mStateList!!.indices) {
                            if (lastEndorseStateCode == mStateList!![i]!!.stateCode) {
                                currStateCd = mStateList!![i]!!.stateCode!!
                                perStateCd = mStateList!![i]!!.stateCode!!
                                currentStateNameValue = mStateList!![i]!!.stateName!!
                                break
                            }
                        }
                        //currStateCd = mStateList?.get(which)?.stateCode!!

                        mBinding.dlCurrentAddressStateEt.setText(currentStateNameValue)
                        mBinding.dlCurrentAddressStateEt.contentDescription = currStateCd

                        clearCurrentDist()
                        currStateCd.let { it1 ->
                            pDialog.dismiss()
                            viewModel.getDistrict(it1)
                        }

                        mBinding.dlPermanentAddressStateEt.setText(currentStateNameValue)
                        mBinding.dlPermanentAddressStateEt.contentDescription = perStateCd

                        clearPermanentDist()
                        perStateCd.let { it1 ->
                            pDialog.dismiss()
                            viewModel.getDistrict(it1)
                        }

                    }
                } else {
                    pop_up_msg(
                            langSession.getPrefsData(
                                    LanguageConstants.NO_DETAILS,
                                    getString(R.string.no_Details_are_avail)
                            )
                    )
                }
            } catch (e: Exception) {
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

        viewModel.dlDistResponse.observe(this) {
            pDialog.dismiss()
            try {
                mProgressBar.visibility = View.GONE

                if (it?.statusCode == MultiServiceConstants.DZ) {

                    mCurrDistList = it.distMaster
                    mPermDistList = it.distMaster

                    // Adhar Changes
                    // new API changes
                    if (sarthiSession.getKycOpted() == MultiServiceConstants.Y && Utility.isNotNullEmpty(adharData.dist)){
                        //&& Utility.isNotNullEmpty(aadharData.dist)) {
                        var currentDistNameValue = ""
                        var currentDistCd = ""
                        for (i in mCurrDistList!!.indices) {
                            //if (aadharData.dist == mCurrDistList!![i]!!.distName) {
                            if (adharData.dist == mCurrDistList!![i]!!.distName) {
                                currentDistNameValue = mCurrDistList!![i]!!.distName!!
                                currentDistCd = mCurrDistList!![i]!!.distCode!!
                                break
                            }
                        }

                        mBinding.dlCurrentAddressDistEt.setText(currentDistNameValue)
                        mBinding.dlCurrentAddressDistEt.contentDescription = currentDistCd
                        presentAdd.district = currentDistCd
                        clearCurrentTaluka()
                        viewModel.getTaluka(
                                lastEndorseStateCode,
                                currentDistCd
                        )

//                        currentDistCd.let {
//                            //pDialog.dismiss()
//                            viewModel.getTaluka(
//                                mBinding.dlCurrentAddressStateEt.contentDescription.toString(),
//                                it
//                            )
//
//                        }

                        var permanentDistNameValue = ""
                        var permanentDistCd = ""
                        for (i in mPermDistList!!.indices) {
                            //if (aadharData.dist == mPermDistList!![i]!!.distName) {
                            if (adharData.dist == mPermDistList!![i]!!.distName) {
                                permanentDistNameValue = mCurrDistList!![i]!!.distName!!
                                permanentDistCd = mCurrDistList!![i]!!.distCode!!
                                break
                            }
                        }

                        //Log.d("permanentDistNameValue", permanentDistNameValue)
                        mBinding.dlPermanentAddressDistEt.setText(permanentDistNameValue)
                        mBinding.dlPermanentAddressDistEt.contentDescription = permanentDistCd
                        permanentAdd.district = permanentDistCd
                        clearPermanentTaluka()

                        viewModel.getTaluka(
                                lastEndorseStateCode,
                                permanentDistCd
                        )

//                        permanentDistCd.let {
//                            //pDialog.dismiss()
//                            viewModel.getTaluka(
//                                mBinding.dlPermanentAddressStateEt.contentDescription.toString(),
//                                it
//                            )
//                        }
                    }

                } else {
                    pop_up_msg(
                            langSession.getPrefsData(
                                    LanguageConstants.NO_DETAILS,
                                    getString(R.string.unable_to_get_details)
                            )
                    )
                }
                //   Log.e("dl_dist", it.toString())

            } catch (e: Exception) {
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

        viewModel.dlTalukaResponse.observe(this) {
            pDialog.dismiss()
            try {
                mProgressBar.visibility = View.GONE
                if (it?.statusCode == MultiServiceConstants.DZ) {

                    if(sarthiSession.getKycOpted() == MultiServiceConstants.Y){
                        mCurrTalukaList = it.takulaMaster
                        mPermTalukaList = it.takulaMaster
                    }else{
                        if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS) {
                            mCurrTalukaList = it.takulaMaster
                        }else {
                            mPermTalukaList = it.takulaMaster
                        }
                    }

                    // Adhar Changes
                    // new API changes
                    //if (sarthiSession.getKycOpted() == MultiServiceConstants.Y && Utility.isNotNullEmpty(aadharData.subDist)){
                    if (sarthiSession.getKycOpted() == MultiServiceConstants.Y && Utility.isNotNullEmpty(adharData.subDist)){

                        var permanentSubDistCd = ""
                        var permanentSubDistNameValue = ""
                        for (i in mPermTalukaList!!.indices) {
                            //if (aadharData.subDist == mPermTalukaList!![i]!!.subDistname) {
                            if (adharData.subDist == mPermTalukaList!![i]!!.subDistname) {
                                permanentSubDistNameValue = mPermTalukaList!![i]!!.subDistname!!
                                permanentSubDistCd = mPermTalukaList!![i]!!.subDistcode!!
                                break
                            }
                        }
                        mBinding.dlPermanentAddressCityEt.setText(permanentSubDistNameValue)
                        mBinding.dlPermanentAddressCityEt.contentDescription = permanentSubDistCd
                        permanentAdd.subDistrict = permanentSubDistCd

                        var currentSubDistCd = ""
                        var currentSubDistNameValue = ""
                        for (i in mCurrTalukaList!!.indices) {
                            //if (aadharData.subDist == mCurrTalukaList!![i]!!.subDistname) {
                            if (adharData.subDist == mCurrTalukaList!![i]!!.subDistname) {
                                currentSubDistNameValue = mCurrTalukaList!![i]!!.subDistname!!
                                currentSubDistCd = mCurrTalukaList!![i]!!.subDistcode!!
                                break
                            }
                        }
                        mBinding.dlCurrentAddressCityEt.setText(currentSubDistNameValue)
                        mBinding.dlCurrentAddressCityEt.contentDescription = currentSubDistCd
                        presentAdd.subDistrict = currentSubDistCd
                    }else{
                        mBinding.dlPermanentAddressCityEt.isFocusable = true
                        mBinding.dlPermanentAddressCityEt.isEnabled = true
                    }

                } else if (it?.statusCode == MultiServiceConstants.ZERO_ONE) {
                    pop_up_msg(langSession.getPrefsData(LanguageConstants.NO_TALUKA_FOUND,
                            MultiServiceConstants.NO_TALUKA_FOUND))
                } else {
                    pop_up_msg(
                            langSession.getPrefsData(
                                    LanguageConstants.NO_DETAILS,
                                    getString(R.string.unable_to_get_details)
                            )
                    )
                }
            } catch (e: Exception) {
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

        viewModel.dlVillageOrTownResponse.observe(this) {
            pDialog.dismiss()
            try {
                mProgressBar.visibility = View.GONE
                if (it?.statusCode == MultiServiceConstants.DZ) {
                    if (isCurrentOrPermanentAddress == DL_RENEWAL_CURRENT_ADDRESS)
                        mCurrVillageOrTownList = it.villageMaster
                    else
                        mPermVillageOrTownList = it.villageMaster
                } else {
                    pop_up_msg(langSession.getPrefsData(LanguageConstants.NO_VILL_FOUND,
                            MultiServiceConstants.NO_VILL_FOUND))
                }
                Log.e("dl_village", it.toString())

            } catch (e: Exception) {
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

        viewModel.dlSubmitResponse.observe(this) {
            try {
                mProgressBar.visibility = View.GONE
                mBinding.submitRequest.setInProgress(false)

                if (it.result!!.statusCode.equals(MultiServiceConstants.DZ)) {

                    if (it?.result!!.Result?.isNotEmpty() == true) {

                        val dlAckno = DLServiceAcknowlegementActivity()

                        it.result.Result?.get(0)?.let { it1 ->
                            Log.d("date_", it1.applicationDate)

                            try {
                                DlLogCapture.DlLogService(
                                        this,
                                        MultiServiceConstants.OT_TF,
                                        MultiServiceConstants.S,
                                        it1.applicationDate,
                                        it1.applicationNo!!.toLong(),
                                        Integer.parseInt(mSessionmanger.getID()),
                                        it1.dateofBirth,
                                        it1.dlno!!,
                                        MultiServiceConstants.N,
                                        MultiServiceConstants.N,
                                        it1.applicantGender,
                                        mobile_no!!,
                                        false,
                                        purCode,
                                        lastEndorseRTOCode,
                                        lastEndorseStateCode
                                )
                            } catch (e: Exception) {

                            }

                            // Multi Service Changes
                            if (sarthiSession.getCode() != MultiServiceConstants.NFZ) {
                                multiListName = java.util.ArrayList<String>()
                                multiListName.add(sarthiSession.getName())
                            }

                            dlAckno.start(
                                    this,
                                    it1,
                                    lastEndorseRTOCode,
                                    dlDetails,
                                    dlNo,
                                    dob,
                                    mobile_no,
                                    lastEndorseRto,
                                    lastEndorseState,
                                    lastEndorseStateCode,
                                    multiListName
                            )
                        }
                    }

                } else {
                    if (it.result!!.ReqStatus.isNullOrEmpty()) {
                        pop_up_msg(
                                langSession.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)
                                )
                        )

                    } else {
                        pop_up_msg(it.result!!.ReqStatus!!)
                    }
                }
            } catch (e: Exception) {
                mBinding.submitRequest.setInProgress(false)
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

    }

    private fun listener() {
        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        //for change present address
        mBinding.dlCurrentAddressStateEt.setOnClickListener {
/*
            if (CheckConnection.checkForInternet(this)) {
                openStatePicker(
                    DL_RENEWAL_CURRENT_ADDRESS
                )
            } else {
                Toast.makeText(
                    applicationContext,
                    "Please Check Your Internet connection",
                    Toast.LENGTH_LONG
                ).show()
            }
*/
        }

        mBinding.dlCurrentAddressDistEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openDistPicker(
                        DL_RENEWAL_CURRENT_ADDRESS
                )
            } else {
                Toast.makeText(
                        applicationContext, langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
            }

        }

        mBinding.dlCurrentAddressCityEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openTalukaPicker(
                        DL_RENEWAL_CURRENT_ADDRESS
                )
            } else {
                Toast.makeText(
                        applicationContext, langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
            }

        }

        mBinding.dlSelectVillaTownEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openVillageOrTownPicker(
                        DL_RENEWAL_CURRENT_ADDRESS
                )
            } else {
                Toast.makeText(
                        applicationContext, langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
                /*Toast.makeText(
                        applicationContext,
                        "Please Check Your Internet connection",
                        Toast.LENGTH_LONG
                ).show()*/
            }

        }

        mBinding.villageTownRg.setOnCheckedChangeListener { group, checkedId ->
            if (mCurrTalukaList?.isNotEmpty() == true) {
                when (checkedId) {
                    R.id.village_rb -> {
                        // Adhar Changes
                        presSelectedVillOrTown = MultiServiceConstants.R
                        getCurrentVillageOrTownList(MultiServiceConstants.R)
                    }
                    R.id.town_rb -> {
                        // Adhar Changes
                        presSelectedVillOrTown = MultiServiceConstants.U
                        getCurrentVillageOrTownList(MultiServiceConstants.U)
                    }
                }
            }

        }

        mBinding.dlPermanentAddressStateEt.setOnClickListener {
/*
            if (CheckConnection.checkForInternet(this)) {
                openStatePicker(
                    DL_RENEWAL_PERMANENT_ADDRESS
                )

            } else {
                Toast.makeText(
                    applicationContext,
                    "Please Check Your Internet connection",
                    Toast.LENGTH_LONG
                ).show()
            }
*/
        }

        mBinding.dlPermanentAddressDistEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openDistPicker(
                        DL_RENEWAL_PERMANENT_ADDRESS
                )
            } else {
                Toast.makeText(
                        applicationContext, langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
            }

        }

        mBinding.dlPermanentAddressCityEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {

                if (mBinding.dlPermanentSelectVillaTownEt.text.isEmpty()) {
                    mBinding.dlPermanentSelectVillaTownEt.isFocusable = true
                    mBinding.dlPermanentSelectVillaTownEt.isEnabled = true
                }

                openTalukaPicker(
                        DL_RENEWAL_PERMANENT_ADDRESS
                )

            } else {
                Toast.makeText(
                        applicationContext, langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
            }
        }

        mBinding.dlPermanentSelectVillaTownEt.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                openVillageOrTownPicker(
                        DL_RENEWAL_PERMANENT_ADDRESS
                )
            } else {
                Toast.makeText(
                        applicationContext, langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                ), Toast.LENGTH_LONG
                ).show()
            }

        }

        mBinding.dlPermanentVillageTownRg.setOnCheckedChangeListener { group, checkedId ->
            if (mPermTalukaList?.isNotEmpty() == true) {
                when (checkedId) {
                    R.id.dl_permanent_village_rb -> {
                        // Adhar Changes
                        permSelectedVillOrTown = MultiServiceConstants.R
                        getPermanentVillageOrTownList(MultiServiceConstants.R)
                    }
                    R.id.dl_permanent_town_rb -> {
                        // Adhar Changes
                        permSelectedVillOrTown = MultiServiceConstants.U
                        getPermanentVillageOrTownList(MultiServiceConstants.U)
                    }
                }
            }
        }

        mBinding.sameAsCurrentAddressCb.setOnCheckedChangeListener { buttonView, isChecked ->
            try {
                if (isChecked) {

                    sameAsCurrentAddress()

                    mBinding.dlPermanentAddressStateEt.isEnabled = false
                    mBinding.dlPermanentAddressDistEt.isEnabled = false
                    mBinding.dlPermanentAddressCityEt.isEnabled = false
                    mBinding.dlPermanentSelectVillaTownEt.isEnabled = false
                    mBinding.dlParmanentVillaTownLandmarkEt.isEnabled = false
                    mBinding.dlParmanentHouseNumberEt.isEnabled = false
                    mBinding.dlParmanentVillaTownStreetEt.isEnabled = false
                    mBinding.dlParmanentVillaTownPincodeEt.isEnabled = false


                } else {

                    mBinding.dlPermanentAddressStateEt.isEnabled = true
                    mBinding.dlPermanentAddressDistEt.isEnabled = true
                    mBinding.dlPermanentAddressCityEt.isEnabled = true
                    mBinding.dlPermanentSelectVillaTownEt.isEnabled = true
                    mBinding.dlParmanentVillaTownLandmarkEt.isEnabled = true
                    mBinding.dlParmanentHouseNumberEt.isEnabled = true
                    mBinding.dlParmanentVillaTownStreetEt.isEnabled = true
                    mBinding.dlParmanentVillaTownPincodeEt.isEnabled = true


                    permanentAdd = DlAddress("", "", "", "", "", "", "", "")

                    mBinding.dlPermanentAddressDistEt.setText("")
                    mBinding.dlPermanentAddressCityEt.setText("")
                    mBinding.dlPermanentSelectVillaTownEt.setText("")
                    mBinding.dlParmanentVillaTownLandmarkEt.setText("")
                    mBinding.dlParmanentHouseNumberEt.setText("")
                    mBinding.dlParmanentVillaTownStreetEt.setText("")
                    mBinding.dlParmanentVillaTownPincodeEt.setText("")


                }

                mBinding.permanentAddress = permanentAdd
                mBinding.notifyChange()

            } catch (e: Exception) {

            }
        }

        if (sarthiSession.getCode() == MultiServiceConstants.THREE) {
            mBinding.submitRequest.text =
                    langSession.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT, MultiServiceConstants.Submit)
        } else {
            if (state_value.equals(MultiServiceConstants.differ, true) || bioRecGenesis.equals(MultiServiceConstants.S, true)) {
                mBinding.submitRequest.text =
                        langSession.getPrefsData(LanguageConstants.BTN_DL_SERV_NEXT, "Next")
            }
        }


        mBinding.submitRequest.setOnClickListener {

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                proceedMultiCode()
            } else {
                try {
                    if (isValidFormData()) {

                        if (state_value == MultiServiceConstants.differ) {

                            if (sarthiSession.getCode() == MultiServiceConstants.ONE ||
                                    sarthiSession.getCode() == MultiServiceConstants.FT_SEVEN) {

                                var intent = Intent(this, RenewalOfDLActivity::class.java)
                                intentVal(intent)

                            } else if (sarthiSession.getCode() == MultiServiceConstants.TWO) {

                                var intent = Intent(this, DLDuplicateActivity::class.java)
                                intentVal(intent)

                            } else if (sarthiSession.getCode() == MultiServiceConstants.SIX) {

                                var intent = Intent(this, DLReplecementActivity::class.java)
                                intentVal(intent)

                            } else if (sarthiSession.getCode() == MultiServiceConstants.THREE) {

                                sarathiCustomDailog(
                                        langSession.getPrefsData(
                                                LanguageConstants.NEXTPARIVAHAN,
                                                getString(R.string.app_name)
                                        )!!,
                                        langSession.getPrefsData(
                                                LanguageConstants.LABEL_WANT_TO_PROCEED,
                                                getString(R.string.are_you_want_to_proceed)
                                        )!!,
                                        0
                                ) {
                                    if (it.equals(MultiServiceConstants.yes, true)) {

                                        mBinding.submitRequest.setInProgress(true)
                                        viewModel.submitDlDetails(
                                                dlNo.toString().trim(),
                                                dob!!,
                                                lastEndorseRTOCode,
                                                appCategory,
                                                MultiServiceConstants.B,
                                                mBinding.dlParmanentHouseNumberEt.text.toString(),
                                                mBinding.dlParmanentVillaTownStreetEt.text.toString(),
                                                mBinding.dlParmanentVillaTownLandmarkEt.text.toString(),
                                                permanentAdd.villageOrTown!!,
                                                permanentAdd.subDistrict!!,
                                                permanentAdd.district!!,
                                                perStateCd,
                                                //mBinding.dlPermanentAddressStateEt.text.toString(),
                                                mBinding.dlSelectVillaTownPincodeEt.text.toString(),
                                                mBinding.dlSelectHouseNumberEt.text.toString(),
                                                mBinding.dlSelectVillaTownStreetEt.text.toString(),
                                                mBinding.dlSelectVillaTownLandmarkEt.text.toString(),
                                                presentAdd.villageOrTown!!,
                                                presentAdd.subDistrict!!,
                                                presentAdd.district!!,
                                                currStateCd,
                                                //mBinding.dlCurrentAddressStateEt.text.toString()!!,
                                                mBinding.dlSelectVillaTownPincodeEt.text.toString(),
                                                MultiServiceConstants.DelhTrans,
                                                MultiServiceConstants.four_zero,
                                                MultiServiceConstants.d9fe1613399b0883e4ecf3f710e18317,
                                                MultiServiceConstants.sarathiservice,
                                                mobile_no!!,
                                                sarthiSession.getKycId(),
                                                sarthiSession.getKycOpted(),
                                                sarthiSession.getKycGen(),
                                                sarthiSession.getKycPh()
                                        )
                                    }
                                }

                            }
                        } else if (bioRecGenesis.equals(MultiServiceConstants.S, true) &&
                                state_value == MultiServiceConstants.same) {
                            if (sarthiSession.getCode() == MultiServiceConstants.TWO) {
                                var intent = Intent(this, DLDuplicateActivity::class.java)
                                intentVal(intent)
                            } else if (sarthiSession.getCode() == MultiServiceConstants.SIX) {
                                var intent = Intent(this, DLReplecementActivity::class.java)
                                intentVal(intent)
                            } else if (sarthiSession.getCode() == MultiServiceConstants.ONE ||
                                    sarthiSession.getCode() == MultiServiceConstants.FT_SEVEN) {
                                var intent = Intent(this, RenewalOfDLActivity::class.java)
                                intentVal(intent)
                            } else if (sarthiSession.getCode() == MultiServiceConstants.FIVE) {
                                var intent = Intent(this, DLExtractActivity::class.java)
                                intentVal(intent)
                            } else if (sarthiSession.getCode() == MultiServiceConstants.FOUR) {
                                var intent = Intent(this, DLIdpActivity::class.java)
                                intentVal(intent)
                            } else if (sarthiSession.getCode() == MultiServiceConstants.THREE) {
                                sarathiCustomDailog(
                                        langSession.getPrefsData(
                                                LanguageConstants.NEXTPARIVAHAN,
                                                getString(R.string.app_name)
                                        )!!,
                                        langSession.getPrefsData(
                                                LanguageConstants.LABEL_WANT_TO_PROCEED,
                                                getString(R.string.are_you_want_to_proceed)
                                        )!!, 0
                                ) {

                                    if (it.equals(MultiServiceConstants.yes, true)) {

                                        mBinding.submitRequest.setInProgress(true)
                                        viewModel.submitDlDetails(
                                                dlNo.toString().trim(),
                                                dob!!,
                                                lastEndorseRTOCode,
                                                appCategory,
                                                MultiServiceConstants.B,
                                                mBinding.dlParmanentHouseNumberEt.text.toString(),
                                                mBinding.dlParmanentVillaTownStreetEt.text.toString(),
                                                mBinding.dlParmanentVillaTownLandmarkEt.text.toString(),
                                                permanentAdd.villageOrTown!!,
                                                permanentAdd.subDistrict!!,
                                                permanentAdd.district!!,
                                                perStateCd,
                                                //mBinding.dlPermanentAddressStateEt.text.toString(),
                                                mBinding.dlSelectVillaTownPincodeEt.text.toString(),
                                                mBinding.dlSelectHouseNumberEt.text.toString(),
                                                mBinding.dlSelectVillaTownStreetEt.text.toString(),
                                                mBinding.dlSelectVillaTownLandmarkEt.text.toString(),
                                                presentAdd.villageOrTown!!,
                                                presentAdd.subDistrict!!,
                                                presentAdd.district!!,
                                                currStateCd,
                                                //mBinding.dlCurrentAddressStateEt.text.toString()!!,
                                                mBinding.dlSelectVillaTownPincodeEt.text.toString(),
                                                MultiServiceConstants.DelhTrans,
                                                MultiServiceConstants.four_zero,
                                                MultiServiceConstants.d9fe1613399b0883e4ecf3f710e18317,
                                                MultiServiceConstants.sarathiservice,
                                                mobile_no!!,
                                                sarthiSession.getKycId(),
                                                sarthiSession.getKycOpted(),
                                                sarthiSession.getKycGen(),
                                                sarthiSession.getKycPh()
                                        )
                                    }
                                }

                            }
                        } else {
                            sarathiCustomDailog(
                                    langSession.getPrefsData(
                                            LanguageConstants.NEXTPARIVAHAN,
                                            getString(R.string.app_name)
                                    )!!, langSession.getPrefsData(
                                    LanguageConstants.LABEL_WANT_TO_PROCEED,
                                    getString(R.string.are_you_want_to_proceed)
                            )!!, 0
                            ) {
                                if (it.equals(MultiServiceConstants.yes, true)) {

                                    mBinding.submitRequest.setInProgress(true)
                                    viewModel.submitDlDetails(
                                            dlNo.toString().trim(),
                                            dob!!,
                                            lastEndorseRTOCode,
                                            appCategory,
                                            MultiServiceConstants.B,
                                            mBinding.dlParmanentHouseNumberEt.text.toString(),
                                            mBinding.dlParmanentVillaTownStreetEt.text.toString(),
                                            mBinding.dlParmanentVillaTownLandmarkEt.text.toString(),
                                            permanentAdd.villageOrTown!!,
                                            permanentAdd.subDistrict!!,
                                            permanentAdd.district!!,
                                            perStateCd,
                                            //mBinding.dlPermanentAddressStateEt.text.toString(),
                                            mBinding.dlSelectVillaTownPincodeEt.text.toString(),

                                            mBinding.dlSelectHouseNumberEt.text.toString(),
                                            mBinding.dlSelectVillaTownStreetEt.text.toString(),
                                            mBinding.dlSelectVillaTownLandmarkEt.text.toString(),
                                            presentAdd.villageOrTown!!,
                                            presentAdd.subDistrict!!,
                                            presentAdd.district!!,
                                            currStateCd,
                                            //mBinding.dlCurrentAddressStateEt.text.toString()!!,
                                            mBinding.dlSelectVillaTownPincodeEt.text.toString(),
                                            MultiServiceConstants.DelhTrans,
                                            MultiServiceConstants.four_zero,
                                            MultiServiceConstants.d9fe1613399b0883e4ecf3f710e18317,
                                            MultiServiceConstants.sarathiservice,
                                            mobile_no!!,
                                            sarthiSession.getKycId(),
                                            sarthiSession.getKycOpted(),
                                            sarthiSession.getKycGen(),
                                            sarthiSession.getKycPh()

                                    )
                                }
                            }

                        }
                    }

                } catch (e: Exception) {

                }
            }

        }

        mBinding.exstingArrowUp.setOnClickListener {
            mBinding.exstingArrowUp.visibility = View.GONE
            mBinding.existingArrowDown.visibility = View.VISIBLE
            mBinding.llExistingCurrPerrAddress.visibility = View.GONE
        }

        mBinding.existingArrowDown.setOnClickListener {
            mBinding.exstingArrowUp.visibility = View.VISIBLE
            mBinding.existingArrowDown.visibility = View.GONE
            mBinding.llExistingCurrPerrAddress.visibility = View.VISIBLE
        }

        mBinding.newCurrentArrowUp.setOnClickListener {
            mBinding.newCurrentArrowUp.visibility = View.GONE
            mBinding.newCurrentArrowDown.visibility = View.VISIBLE
            mBinding.llNewCurrExisting.visibility = View.GONE
        }

        mBinding.newCurrentArrowDown.setOnClickListener {
            mBinding.newCurrentArrowUp.visibility = View.VISIBLE
            mBinding.newCurrentArrowDown.visibility = View.GONE
            mBinding.llNewCurrExisting.visibility = View.VISIBLE
        }

        mBinding.newAppArrowDown.setOnClickListener {
            mBinding.newAppArrowDown.visibility = View.GONE
            mBinding.newAppArrowUp.visibility = View.VISIBLE
            mBinding.editTextLayoutPaDetails.visibility = View.VISIBLE
        }

        mBinding.newAppArrowUp.setOnClickListener {
            mBinding.newAppArrowDown.visibility = View.VISIBLE
            mBinding.newAppArrowUp.visibility = View.GONE
            mBinding.editTextLayoutPaDetails.visibility = View.GONE
        }

        mBinding.txtViewDetails.paintFlags =
                mBinding.txtViewDetails.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        mBinding.txtViewDetails.setOnClickListener {
            try {
                val intent = Intent(this, DlServiceDetailsActivity::class.java)
                intent.putExtra(MultiServiceConstants.DL, dlNo)
                intent.putExtra(MultiServiceConstants.dob, dob)
                intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
                intent.putExtra(MultiServiceConstants.Mobile_no, mobile_no)
                intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
                intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
                intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
                intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
                intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)
                startActivity(intent)

            } catch (e: Exception) {

            }
        }

    }

    private fun proceedMultiCode() {
        if (isValidFormData()) {
            if (multiListName.size > serialNo) {

                try {
                    val appSharedPrefs =
                            PreferenceManager.getDefaultSharedPreferences(this.applicationContext)
                    val gson = Gson()
                    val json = appSharedPrefs.getString(MultiServiceConstants.MultiService, "")
                    val getObj = gson.fromJson(json, CombineReq::class.java)

                    var obj = CombineReq()

                    obj.pofbirth = getObj.pofbirth
                    obj.country = getObj.country
                    obj.passno = getObj.passno
                    obj.passvaltill = getObj.passvaltill
                    obj.visano = getObj.visano
                    obj.visavaltill = getObj.visavaltill
                    obj.tovisit = getObj.tovisit
                    obj.iscountryrestricted = getObj.iscountryrestricted
                    obj.countryRestrictedReason = getObj.countryRestrictedReason
                    obj.isDlSerdisqualified = getObj.isDlSerdisqualified
                    obj.dlSerdisqualifiedReason = getObj.dlSerdisqualifiedReason
                    obj.forAdd1 = getObj.forAdd1
                    obj.forAdd2 = getObj.forAdd2
                    obj.forAdd3 = getObj.forAdd3
                    obj.forAddPinCode = getObj.forAddPinCode
                    obj.forNationMobNum = getObj.forNationMobNum
                    obj.emailID = getObj.emailID
                    obj.appliedIdpfromIndEmb = getObj.appliedIdpfromIndEmb
                    obj.indEmbName = getObj.indEmbName
                    obj.embPlace = getObj.embPlace
                    obj.dateOfVerifEmb = getObj.dateOfVerifEmb
                    obj.embEndorseNo = getObj.embEndorseNo
                    obj.idpcountryapplyfrom = getObj.idpcountryapplyfrom

                    obj.dupDlReasonName = getObj.dupDlReasonName
                    obj.dupDlReasonCode = getObj.dupDlReasonCode
                    obj.dleDlReasonCode = getObj.dleDlReasonCode
                    obj.dleDlReasonName = getObj.dleDlReasonName
                    obj.applcatgDLserReq = getObj.applcatgDLserReq
                    obj.dlHolderAltMobMum = getObj.dlHolderAltMobMum
                    obj.willtoDonateOrgans = getObj.willtoDonateOrgans
                    obj.relationType = getObj.relationType
                    obj.conDlReasonCode = getObj.conDlReasonCode
                    obj.conDlReasonName = getObj.conDlReasonName
                    obj.dlHolderNaturalName = getObj.dlHolderNaturalName
                    obj.conEffdate = getObj.conEffdate
                    obj.applFirstName = getObj.applFirstName
                    obj.applLastName = getObj.applLastName
                    obj.relFirstName = getObj.relFirstName
                    obj.relLastName = getObj.relLastName
                    obj.mobileNumber = getObj.mobileNumber
                    obj.changeOfAddReq = getObj.changeOfAddReq
                    obj.applDateOfBirth = getObj.applDateOfBirth
                    obj.codobDlReasonName = getObj.codobDlReasonName
                    obj.codobDlReasonCode = getObj.codobDlReasonCode
                    obj.declaringcheck = "Y"
                    obj.hillcertificate = getObj.hillcertificate
                    obj.hillissueDate = getObj.hillissueDate
                    obj.hillvalidFrom = getObj.hillvalidFrom
                    obj.hillvalidTo = getObj.hillvalidTo
                    obj.hilldrivingschool = getObj.hilldrivingschool
                    obj.hillissby = getObj.hillissby
                    obj.perHouseNo = mBinding.dlParmanentHouseNumberEt.text.toString()
                    obj.perStreet = mBinding.dlParmanentVillaTownStreetEt.text.toString()
                    obj.perLocation = mBinding.dlParmanentVillaTownLandmarkEt.text.toString()
                    obj.permVillageOrTown = permanentAdd.villageOrTown!!
                    obj.perSubDistrict = permanentAdd.subDistrict!!
                    obj.perDistrict = permanentAdd.district!!
                    obj.perState = perStateCd
                    obj.perPinCode = mBinding.dlSelectVillaTownPincodeEt.text.toString()
                    obj.presHouseNo = mBinding.dlSelectHouseNumberEt.text.toString()
                    obj.presStreet = mBinding.dlSelectVillaTownStreetEt.text.toString()
                    obj.presLocation = mBinding.dlSelectVillaTownLandmarkEt.text.toString()
                    obj.presVillageOrTown = presentAdd.villageOrTown!!
                    obj.presSubDistrict = presentAdd.subDistrict!!
                    obj.presDistrict = presentAdd.district!!
                    obj.presState = currStateCd
                    obj.presPincode = mBinding.dlSelectVillaTownPincodeEt.text.toString()

                    val prefsEditor = appSharedPrefs.edit()
                    val savejson = gson.toJson(obj)
                    prefsEditor.putString(MultiServiceConstants.MultiService, savejson)
                    prefsEditor.commit()

                    when {
                        multiListName[serialNo] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                                MultiServiceConstants.DL_DUPLICATE_NEW
                        ) -> {
                            intent = Intent(this, DLDuplicateActivity::class.java)
                            intentValNew(
                                    intent,
                                    lastEndorseRTOCode,
                                    lastEndorseState,
                                    MultiServiceConstants.FOT,
                                    multiListName
                            )
                        }

                        multiListName[serialNo] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                        ) -> {
                            intent = Intent(this, RenewalOfDLActivity::class.java)
                            intentValNew(
                                    intent,
                                    lastEndorseRTOCode,
                                    lastEndorseState,
                                    MultiServiceConstants.FOF,
                                    multiListName
                            )
                        }

                        multiListName[serialNo] == langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                MultiServiceConstants.DL_RENEWAL_EXPIRED
                        ) -> {
                            intent = Intent(this, RenewalOfDLActivity::class.java)
                            intentValNew(
                                    intent,
                                    lastEndorseRTOCode,
                                    lastEndorseState,
                                    MultiServiceConstants.FT_SEVEN,
                                    multiListName
                            )
                        }

                        multiListName[serialNo] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                        ) -> {
                            intent = Intent(this, ChangeOfAddressActivity::class.java)
                            intentValNew(
                                    intent,
                                    lastEndorseRTOCode,
                                    lastEndorseState,
                                    MultiServiceConstants.FO_FIVE,
                                    multiListName
                            )
                        }

                        multiListName[serialNo] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                                MultiServiceConstants.DL_REPLACEMENT_NEW
                        ) -> {
                            intent = Intent(this, DLReplecementActivity::class.java)
                            intentValNew(
                                    intent,
                                    lastEndorseRTOCode,
                                    lastEndorseState,
                                    MultiServiceConstants.FOS,
                                    multiListName
                            )
                        }

                        multiListName[serialNo] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_EXTRACT_DL,
                                MultiServiceConstants.DL_EXTRACT_NEW
                        ) -> {
                            intent = Intent(this, DLExtractActivity::class.java)
                            intentValNew(
                                    intent,
                                    lastEndorseRTOCode,
                                    lastEndorseState,
                                    MultiServiceConstants.FTT,
                                    multiListName
                            )
                        }

                        multiListName[serialNo] == langSession.getPrefsData(
                                LanguageConstants.hill_region_title,
                                MultiServiceConstants.DL_HILL_REGION_NEW
                        ) -> {
                            intent = Intent(this, HillReligion::class.java)
                            intentValNew(
                                    intent,
                                    lastEndorseRTOCode,
                                    lastEndorseState,
                                    MultiServiceConstants.FTF,
                                    multiListName
                            )
                        }

                        multiListName[serialNo] == langSession.getPrefsData(
                                LanguageConstants.change_name_dl,
                                MultiServiceConstants.DL_CHANGE_NAME_NEW
                        ) -> {
                            intent = Intent(this, ChangeOfName::class.java)
                            intentValNew(
                                    intent,
                                    lastEndorseRTOCode,
                                    lastEndorseState,
                                    MultiServiceConstants.FT_SIX,
                                    multiListName
                            )
                        }

                        multiListName[serialNo] == langSession.getPrefsData(
                                LanguageConstants.change_birth_dl,
                                MultiServiceConstants.DL_CHANGE_DOB_NEW
                        ) -> {
                            intent = Intent(this, DobChangeActivity::class.java)
                            intentValNew(
                                    intent,
                                    lastEndorseRTOCode,
                                    lastEndorseState,
                                    MultiServiceConstants.FFE,
                                    multiListName
                            )
                        }

                        else -> {

                        }
                    }

                } catch (e: Exception) {
                }

            } else {

                try {
                    val submitSharedPrefs =
                            PreferenceManager.getDefaultSharedPreferences(this.applicationContext)
                    val submitGson = Gson()
                    val submitJson = submitSharedPrefs.getString(MultiServiceConstants.MultiService, "")
                    val submitObj = submitGson.fromJson(submitJson, CombineReq::class.java)

                    if (CheckConnection.checkForInternet(this)) {

                        mBinding.submitRequest.setInProgress(true)

                        var covsArrayList = java.util.ArrayList<String>()

                        for (i in dlDetails.dlcovs.indices) {
                            covsArrayList.add(dlDetails.dlcovs[i].dcCovcd.toString())
                        }


                        mCombineViewModel.combineServiceVM(
                                COA,
                                covsArrayList,
                                bioRecGenesis,
                                allowAddrChangeAtDlservReqst,
                                multiListName,
                                MultiServiceConstants.mob_SAR,
                                MultiServiceConstants.CON_PWD,
                                MultiServiceConstants.CON_IP,
                                MultiServiceConstants.sarathiservice,
                                appCategory,
                                submitObj.dlHolderAltMobMum!!,
                                dlNo.toString().trim(),
                                dob!!,
                                lastEndorseRTOCode,
                                submitObj.willtoDonateOrgans!!,
                                submitObj.relationType!!,
                                submitObj.conDlReasonCode.toString()!!,
                                submitObj.conDlReasonName!!,
                                submitObj.dlHolderNaturalName!!,
                                submitObj.conEffdate!!,
                                submitObj.applFirstName!!,
                                submitObj.applLastName!!,
                                submitObj.relFirstName!!,
                                submitObj.relLastName!!,
                                mobile_no!!,
                                submitObj.changeOfAddReq!!,
                                mBinding.dlParmanentHouseNumberEt.text.toString(),
                                mBinding.dlParmanentVillaTownStreetEt.text.toString(),
                                mBinding.dlParmanentVillaTownLandmarkEt.text.toString(),
                                permanentAdd.villageOrTown!!,
                                permanentAdd.subDistrict!!,
                                permanentAdd.district!!,
                                perStateCd,
                                mBinding.dlSelectVillaTownPincodeEt.text.toString(),
                                mBinding.dlSelectHouseNumberEt.text.toString(),
                                mBinding.dlSelectVillaTownStreetEt.text.toString(),
                                mBinding.dlSelectVillaTownLandmarkEt.text.toString(),
                                presentAdd.villageOrTown!!,
                                presentAdd.subDistrict!!,
                                presentAdd.district!!,
                                currStateCd,
                                mBinding.dlSelectVillaTownPincodeEt.text.toString(),
                                submitObj.dleDlReasonCode!!,
                                submitObj.dleDlReasonName!!,
                                submitObj.dupDlReasonName!!,
                                submitObj.dupDlReasonCode!!,
                                submitObj.applDateOfBirth!!,
                                submitObj.codobDlReasonName!!,
                                submitObj.codobDlReasonCode!!,
                                submitObj.declaringcheck!!,
                                submitObj.hillcertificate!!,
                                submitObj.hillissueDate!!,
                                submitObj.hillvalidFrom!!,
                                submitObj.hillvalidTo!!,
                                submitObj.hilldrivingschool!!,
                                submitObj.hillissby!!,

                                submitObj.pofbirth!!,
                                submitObj.country!!,
                                submitObj.passno!!,
                                submitObj.passvaltill!!,
                                submitObj.visano!!,
                                submitObj.visavaltill!!,
                                submitObj.tovisit!!,
                                submitObj.iscountryrestricted!!,
                                submitObj.countryRestrictedReason!!,
                                submitObj.isDlSerdisqualified!!,
                                submitObj.dlSerdisqualifiedReason!!,
                                submitObj.forAdd1!!,
                                submitObj.forAdd2!!,
                                submitObj.forAdd3!!,
                                submitObj.forAddPinCode!!,
                                submitObj.forNationMobNum!!,
                                submitObj.emailID!!,
                                submitObj.appliedIdpfromIndEmb!!,
                                submitObj.indEmbName!!,
                                submitObj.embPlace!!,
                                submitObj.dateOfVerifEmb!!,
                                submitObj.embEndorseNo!!,
                                submitObj.idpcountryapplyfrom!!,
                                sarthiSession.getKycId(),
                                sarthiSession.getKycOpted(),
                                sarthiSession.getKycGen(),
                                sarthiSession.getKycPh()
                        )

                    } else {
                        Toast.makeText(
                                applicationContext,
                                langSession.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)
                                ),
                                Toast.LENGTH_SHORT
                        ).show()
                    }
                } catch (e: Exception) {
                }

            }
        }
    }

    private fun returnDataToMainActivity() {
        val returnIntent = Intent()
        returnIntent.putExtra(MultiServiceConstants.presentAdd, presentAdd)
        returnIntent.putExtra(MultiServiceConstants.permanentAdd, permanentAdd)
        setResult(Activity.RESULT_OK, returnIntent)
        finish()
    }

    private fun isValidFormData(): Boolean {

        if (mBinding.submitRequest.text.equals(
                        langSession.getPrefsData(
                                LanguageConstants.VAHAN_BTN_SUBMIT,
                                MultiServiceConstants.Submit
                        )
                )
        ) {
            if (appCategory.equals(MultiServiceConstants.ZERO)) {
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SEL_APP_CAT,
                                getString(R.string.sel_app_category)
                        )
                )
                return false
            }
        } else if (mBinding.dlCurrentAddressStateEt.text.isEmpty()) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_STATE,
                    getString(R.string.select_state)
            ),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlCurrentAddressDistEt.text.isEmpty()) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_DISTRCIT,
                    getString(R.string.select_district)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlCurrentAddressCityEt.text.isEmpty()) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_TALUKA,
                    getString(R.string.select_taluka)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlSelectVillaTownLandmarkEt.text.isEmpty()) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_MARK,
                    getString(R.string.sel_landmark)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlSelectVillaTownPincodeEt.text.isEmpty()) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_PINCODE,
                    getString(R.string.enter_pincode)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.dlSelectVillaTownPincodeEt.text.length < 6) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_PIN_CODE,
                    getString(R.string.enter_correct_pincode)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        }

        if (mBinding.dlPermanentAddressStateEt.text.isEmpty()) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_PSTATE,
                    getString(R.string.sel_p_state)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (sarthiSession.getKycOpted()==MultiServiceConstants.N && mBinding.dlPermanentAddressDistEt.text.isEmpty()) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_PDISTRCIT,
                    getString(R.string.sel_p_dis)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (sarthiSession.getKycOpted() == MultiServiceConstants.N && mBinding.dlPermanentAddressCityEt.text.isEmpty()) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_PTALUKA,
                    getString(R.string.sel_p_tal)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (sarthiSession.getKycOpted() == MultiServiceConstants.N && mBinding.dlParmanentVillaTownLandmarkEt.text.isEmpty()) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_PMARK,
                    getString(R.string.sel_p_lm)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (sarthiSession.getKycOpted()== MultiServiceConstants.N && mBinding.dlParmanentVillaTownPincodeEt.text.isEmpty()) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_PIN_CODE,
                    getString(R.string.enter_correct_pincode)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (sarthiSession.getKycOpted()== MultiServiceConstants.N && mBinding.dlParmanentVillaTownPincodeEt.text.length < 6) {
            Toast.makeText(
                    this, langSession.getPrefsData(
                    LanguageConstants.Select_PPIN_CODE,
                    getString(R.string.sel_pc_pin)
            ), Toast.LENGTH_SHORT
            ).show()
            return false
        }

        return true
    }

    private fun sameAsCurrentAddress() {
        try {
            permanentAdd = presentAdd
            perStateCd = lastEndorseStateCode
            currStateCd = lastEndorseStateCode

            mBinding.dlPermanentAddressDistEt.text = mBinding.dlCurrentAddressDistEt.text
            mBinding.dlPermanentAddressCityEt.text = mBinding.dlCurrentAddressCityEt.text
            mBinding.dlPermanentSelectVillaTownEt.text = mBinding.dlSelectVillaTownEt.text

            mBinding.dlParmanentHouseNumberEt.text = mBinding.dlSelectHouseNumberEt.text
            mBinding.dlParmanentVillaTownStreetEt.text = mBinding.dlSelectVillaTownStreetEt.text
            mBinding.dlParmanentVillaTownLandmarkEt.text = mBinding.dlSelectVillaTownLandmarkEt.text
            mBinding.dlParmanentVillaTownPincodeEt.setText(mBinding.dlSelectVillaTownPincodeEt.text)

            // Adhar Changes
            if (mBinding.villageRb.isChecked) {
                mBinding.dlPermanentVillageRb.isChecked = true
            } else if (mBinding.townRb.isChecked) {
                mBinding.dlPermanentTownRb.isChecked = true
            }

            permSelectedVillOrTown = presSelectedVillOrTown

        } catch (e: Exception) {

        }
    }

    private fun openStatePicker(fromWhere: String) {
        try {
            isCurrentOrPermanentAddress = fromWhere

            val states: ArrayList<String> = ArrayList()
            mStateList?.forEach { states.add(it?.stateName.toString()) }

            val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_State, states)
            stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.StatePicker)

            stringPickerDialog.setOnSelectedListener(object :
                    StringPickerDialog.OnSelectedListener {
                override fun onSelect(`val`: String?, which: Int) {
                    when (isCurrentOrPermanentAddress) {
                        DL_RENEWAL_CURRENT_ADDRESS -> {
                            try {
                                currStateCd = mStateList?.get(which)?.stateCode!!

                                mBinding.dlCurrentAddressStateEt.setText(`val`)
                                mBinding.dlCurrentAddressStateEt.contentDescription = currStateCd

                                clearCurrentDist()
                                currStateCd?.let {
                                    mProgressBar.visibility = View.VISIBLE
                                    viewModel.getDistrict(it)
                                }
                            } catch (e: Exception) {
                            }

                        }

                        DL_RENEWAL_PERMANENT_ADDRESS -> {
                            try {
                                perStateCd = mStateList?.get(which)?.stateCode!!

                                mBinding.dlPermanentAddressStateEt.setText(`val`)
                                mBinding.dlPermanentAddressStateEt.contentDescription = perStateCd

                                clearPermanentDist()
                                perStateCd?.let {
                                    mProgressBar.visibility = View.VISIBLE
                                    viewModel.getDistrict(it)
                                }
                            } catch (e: Exception) {
                            }
                        }
                    }

                }
            })
        } catch (e: Exception) {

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

            val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_Districts, dists)
            stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.DistPicker)

            stringPickerDialog.setOnSelectedListener(object :
                    StringPickerDialog.OnSelectedListener {
                override fun onSelect(`val`: String?, which: Int) {
                    when (isCurrentOrPermanentAddress) {
                        DL_RENEWAL_CURRENT_ADDRESS -> {
                            val code = mCurrDistList?.get(which)?.distCode
                            mBinding.dlCurrentAddressDistEt.setText(`val`)
                            mBinding.dlCurrentAddressDistEt.contentDescription = code
                            presentAdd.district = code
                            clearCurrentTaluka()
                            code?.let {
                                mProgressBar.visibility = View.VISIBLE
                                /*viewModel.getTaluka(mBinding.dlCurrentAddressStateEt.contentDescription.toString(),   it )*/
                                viewModel.getTaluka(lastEndorseStateCode.trim(), it)
                            }
                        }

                        DL_RENEWAL_PERMANENT_ADDRESS -> {
                            val code = mPermDistList?.get(which)?.distCode
                            mBinding.dlPermanentAddressDistEt.setText(`val`)
                            mBinding.dlPermanentAddressDistEt.contentDescription = code
                            permanentAdd.district = code
                            clearPermanentTaluka()
                            code?.let {
                                mProgressBar.visibility = View.VISIBLE
                                /*viewModel.getTaluka( mBinding.dlPermanentAddressStateEt.contentDescription.toString(),  it )*/
                                viewModel.getTaluka(lastEndorseStateCode.trim(), it)
                            }
                        }
                    }
                }
            })

        } catch (e: Exception) {

        }

    }

    private fun openTalukaPicker(fromWhere: String) {

        try {
            isCurrentOrPermanentAddress = fromWhere

            var villageOrTown = ""

            val lists: ArrayList<String> = ArrayList()
            when (isCurrentOrPermanentAddress) {
                DL_RENEWAL_CURRENT_ADDRESS -> {
                    mCurrTalukaList?.forEach { lists.add(it?.subDistname.toString()) }
                    villageOrTown = if (mBinding.townRb.isChecked) MultiServiceConstants.U else MultiServiceConstants.R

                    //Adhar Changes
                    presSelectedVillOrTown = villageOrTown
                }

                else -> {
                    mPermTalukaList?.forEach { lists.add(it?.subDistname.toString()) }
                    villageOrTown = if (mBinding.dlPermanentTownRb.isChecked) MultiServiceConstants.U else MultiServiceConstants.R

                    //Adhar Changes
                    permSelectedVillOrTown = villageOrTown
                }
            }

            val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_Taluka, lists)
            stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.TalukaPicker)

            stringPickerDialog.setOnSelectedListener(object :
                    StringPickerDialog.OnSelectedListener {
                override fun onSelect(`val`: String?, which: Int) {
                    when (isCurrentOrPermanentAddress) {
                        DL_RENEWAL_CURRENT_ADDRESS -> {
                            val code = mCurrTalukaList?.get(which)?.subDistcode
                            mBinding.dlCurrentAddressCityEt.setText(`val`)
                            mBinding.dlCurrentAddressCityEt.contentDescription = code
                            presentAdd.subDistrict = code
                            getCurrentVillageOrTownList(villageOrTown)

                            // new API changes
                            if (sarthiSession.getKycOpted() == MultiServiceConstants.Y){
                                if (Utility.isNotNullEmpty(adharData.landMark)) {
//                                    mBinding.dlSelectVillaTownLandmarkEt.setText(adharData.landMark + ", " + mBinding.dlCurrentAddressCityEt.text.toString() + ", " +
//                                            mBinding.dlCurrentAddressDistEt.text.toString() + ", " +
//                                            mBinding.dlCurrentAddressStateEt.text.toString())
                                    mBinding.dlSelectVillaTownLandmarkEt.setText(adharData.landMark)
                                }else {
                                    mBinding.dlSelectVillaTownLandmarkEt.setText(mBinding.dlCurrentAddressCityEt.text.toString() + ", " + adharData.localityIfAny + ", " + adharData.dist + ", " + adharData.state)
                                }
                            }else {
                                mBinding.dlSelectVillaTownLandmarkEt.setText(
                                    mBinding.dlCurrentAddressCityEt.text.toString() + ", " +
                                            mBinding.dlCurrentAddressDistEt.text.toString() + ", " +
                                            mBinding.dlCurrentAddressStateEt.text.toString()
                                )
                            }

/*
                            if (sarthiSession.getKycOpted() == MultiServiceConstants.Y){
                                if (Utility.isNotNullEmpty(aadharData.landMark)) {
//                                    mBinding.dlSelectVillaTownLandmarkEt.setText(aadharData.landMark + ", " + mBinding.dlCurrentAddressCityEt.text.toString() + ", " +
//                                            mBinding.dlCurrentAddressDistEt.text.toString() + ", " +
//                                            mBinding.dlCurrentAddressStateEt.text.toString())
                                    mBinding.dlSelectVillaTownLandmarkEt.setText(aadharData.landMark)
                                }else {
                                    mBinding.dlSelectVillaTownLandmarkEt.setText(mBinding.dlCurrentAddressCityEt.text.toString() + ", " + aadharData.localityIfAny + ", " + aadharData.dist + ", " + aadharData.state)
                                }
                            }else {
                                mBinding.dlSelectVillaTownLandmarkEt.setText(
                                        mBinding.dlCurrentAddressCityEt.text.toString() + ", " +
                                                mBinding.dlCurrentAddressDistEt.text.toString() + ", " +
                                                mBinding.dlCurrentAddressStateEt.text.toString()
                                )
                            }
*/

//                            mBinding.dlSelectVillaTownLandmarkEt.setText(
//                                mBinding.dlCurrentAddressCityEt.text.toString() + ", " +
//                                        mBinding.dlCurrentAddressDistEt.text.toString() + ", " +
//                                        mBinding.dlCurrentAddressStateEt.text.toString()
//                            )

                        }

                        else -> {
                            val code = mPermTalukaList?.get(which)?.subDistcode
                            mBinding.dlPermanentAddressCityEt.setText(`val`)
                            mBinding.dlPermanentAddressCityEt.contentDescription = code
                            permanentAdd.subDistrict = code
                            getPermanentVillageOrTownList(villageOrTown)

                            mBinding.dlParmanentVillaTownLandmarkEt.setText(
                                    mBinding.dlPermanentAddressCityEt.text.toString() + ", " +
                                            mBinding.dlPermanentAddressDistEt.text.toString() + ", " +
                                            mBinding.dlPermanentAddressStateEt.text.toString()
                            )


                        }
                    }
                }
            })

        } catch (e: Exception) {

        }

    }


    private fun getCurrentVillageOrTownList(villaOrTown: String) {
        try {
            val code = mBinding.dlCurrentAddressCityEt.contentDescription.toString()
            clearCurrentVillage()
            code.let {
                mProgressBar.visibility = View.VISIBLE
                /*                viewModel.getVillageOrTown(
                                    mBinding.dlCurrentAddressStateEt.contentDescription.toString(),
                                    mBinding.dlCurrentAddressDistEt.contentDescription.toString(), it, villaOrTown
                                )*/
                viewModel.getVillageOrTown(
                        lastEndorseStateCode.trim(),
                        mBinding.dlCurrentAddressDistEt.contentDescription.toString(), it, villaOrTown
                )
            }

        } catch (e: Exception) {

        }

    }

    private fun getPermanentVillageOrTownList(villaOrTown: String) {
        try {
            val code = mBinding.dlPermanentAddressCityEt.contentDescription.toString()

            clearPermanentVillage()
            code.let {
                mProgressBar.visibility = View.VISIBLE
                /*                viewModel.getVillageOrTown(
                                    mBinding.dlPermanentAddressStateEt.contentDescription.toString(),
                                    mBinding.dlPermanentAddressDistEt.contentDescription.toString(), it, villaOrTown
                                )*/
                viewModel.getVillageOrTown(
                        lastEndorseStateCode.trim(),
                        mBinding.dlPermanentAddressDistEt.contentDescription.toString(), it, villaOrTown
                )
            }

        } catch (e: Exception) {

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
                        mBinding.dlSelectVillaTownEt.setText(`val`)
                        mBinding.dlSelectVillaTownEt.contentDescription = code
                        presentAdd.villageOrTown = code
                    } else {
                        val code = mPermVillageOrTownList?.get(which)?.villageCode
                        mBinding.dlPermanentSelectVillaTownEt.setText(`val`)
                        mBinding.dlPermanentSelectVillaTownEt.contentDescription = code
                        permanentAdd.villageOrTown = code
                    }
                }
            })

        } catch (e: Exception) {

        }
    }

    private fun clearCurrentDist() {
        mBinding.dlCurrentAddressDistEt.setText("")
        mBinding.dlCurrentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                getString(R.string.select_district)
        )
        mCurrTalukaList = emptyList()
        clearCurrentTaluka()
    }

    private fun clearCurrentTaluka() {
        mBinding.dlCurrentAddressCityEt.setText("")
        mBinding.dlCurrentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                getString(R.string.select_taluka)
        )
        mCurrTalukaList = emptyList()
        clearCurrentVillage()
        clearCurrentVillage()
    }

    private fun clearCurrentVillage() {
        mBinding.dlSelectVillaTownEt.setText("")
        mBinding.dlSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                getString(R.string.sel_vt)
        )
        mCurrVillageOrTownList = emptyList()
    }

    private fun clearPermanentDist() {
        mBinding.dlPermanentAddressDistEt.setText("")
        mBinding.dlPermanentAddressDistEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_DISTRICT,
                getString(R.string.select_district)
        )
        mPermDistList = emptyList()
        clearPermanentTaluka()
    }

    private fun clearPermanentTaluka() {
        mBinding.dlPermanentAddressCityEt.setText("")
        mBinding.dlPermanentAddressCityEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_BLOCK,
                getString(R.string.select_taluka)
        )
        mPermTalukaList = emptyList()
        clearPermanentVillage()

    }

    private fun clearPermanentVillage() {
        mBinding.dlPermanentSelectVillaTownEt.setText("")
        mBinding.dlPermanentSelectVillaTownEt.hint = langSession.getPrefsData(
                LanguageConstants.EDIT_DL_SERV_SELC_TOWN,
                getString(R.string.sel_vt)
        )
        mPermVillageOrTownList = emptyList()
    }

    private fun intentVal(intent: Intent) {
        try {
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
            intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)

            intent.putExtra(MultiServiceConstants.presHouseNo, mBinding.dlSelectHouseNumberEt.text.toString())
            intent.putExtra(MultiServiceConstants.presStreet, mBinding.dlSelectVillaTownStreetEt.text.toString())
            intent.putExtra(MultiServiceConstants.presLocation, mBinding.dlSelectVillaTownLandmarkEt.text.toString())
            intent.putExtra(MultiServiceConstants.presVillageOrTown, presentAdd.villageOrTown)
            intent.putExtra(MultiServiceConstants.presSubDistrict, presentAdd.subDistrict)
            intent.putExtra(MultiServiceConstants.presDistrict, presentAdd.district)

            intent.putExtra(MultiServiceConstants.presState, currStateCd)
            intent.putExtra(MultiServiceConstants.presPincode, mBinding.dlSelectVillaTownPincodeEt.text.toString())

            intent.putExtra(MultiServiceConstants.perHouseNo, mBinding.dlParmanentHouseNumberEt.text.toString())
            intent.putExtra(MultiServiceConstants.perStreet, mBinding.dlParmanentVillaTownStreetEt.text.toString())
            intent.putExtra(MultiServiceConstants.perLocation, mBinding.dlParmanentVillaTownLandmarkEt.text.toString())
            intent.putExtra(MultiServiceConstants.permVillageOrTown, permanentAdd.villageOrTown)
            intent.putExtra(MultiServiceConstants.perSubDistrict, permanentAdd.subDistrict)
            intent.putExtra(MultiServiceConstants.perDistrict, permanentAdd.district)
            //intent.putExtra("perState", perStateCd)
            intent.putExtra(MultiServiceConstants.perState, perStateCd)
            intent.putExtra(MultiServiceConstants.perPinCode, mBinding.dlSelectVillaTownPincodeEt.text.toString())

            intent.putExtra(MultiServiceConstants.permanentAdd, permanentAdd)
            intent.putExtra(MultiServiceConstants.state_value, state_value)
            intent.putExtra(MultiServiceConstants.purCode, purCode)
            intent.putExtra(MultiServiceConstants.bioRecGenesis, bioRecGenesis)
            intent.putExtra(MultiServiceConstants.allowAddrChangeAtDlservReqst, allowAddrChangeAtDlservReqst)

            // Adhar Changes
//            intent.putExtra("permSelectedVillOrTown", permSelectedVillOrTown)
//            intent.putExtra("preSelectedVillOrTown", presSelectedVillOrTown)

            startActivity(intent)

        } catch (e: Exception) {

        }
    }

    private fun pop_up_msg(message: String?) {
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


    // Multi Service Changes
    private fun intentValNew(
            intent: Intent,
            lastEndRTO: String,
            lastEndState: String,
            purCode: String,
            multiList: java.util.ArrayList<String>
    ) {
        try {
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndRTO)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
            intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)
            intent.putExtra(MultiServiceConstants.state_value, state_value)
            intent.putExtra(MultiServiceConstants.purCode, purCode)
            intent.putExtra(MultiServiceConstants.bioRecGenesis, bioRecGenesis)
            intent.putExtra(MultiServiceConstants.allowAddrChangeAtDlservReqst, allowAddrChangeAtDlservReqst)
            intent.putExtra(MultiServiceConstants.metaflag, metaflag)
            intent.putExtra(MultiServiceConstants.multiList, multiList)
            intent.putExtra(MultiServiceConstants.serialNo, serialNo + 1)
            intent.putExtra(MultiServiceConstants.COA, COA)
            intent.putExtra(MultiServiceConstants.listHeaderSteps, listHeaderSteps)
            startActivity(intent)

        } catch (e: Exception) {

        }
    }

    private fun formInstance() {
        mFormsInterface = FromEligCheck.getInstanceFormOne(mContext)

        mFormEligVM = ViewModelProvider(
                this,
                FormEligFactory(FormElRepo(mFormsInterface))
        ).get(FormEligVM::class.java)

        mSubmitInterface = SubmitInterface.submitFormInstance(mContext)

        mSubmitFormVM = ViewModelProvider(
                this,
                SubmitFormFactory(SubmitFormRepo(mSubmitInterface))
        ).get(SubmitFormVM::class.java)

        var request = checkFormData()
        mFormEligVM.formOneVM(request)

        mFormEligVM.mFormOnePojo.observe(this) {
            try {
                form1FlagDLserReq = it.form1FlagDLserReq
                if (form1FlagDLserReq == MultiServiceConstants.YES) {
                    mBinding.submitRequest.text = langSession.getPrefsData(
                            LanguageConstants.BTN_DL_SERV_NEXT, MultiServiceConstants.Next
                    )
                } else {
                    mBinding.submitRequest.text = langSession.getPrefsData(
                            LanguageConstants.VAHAN_BTN_SUBMIT, MultiServiceConstants.Submit
                    )
                }
            } catch (e: Exception) {
            }
        }
    }

    private fun pop_up_form() {
        val d = Dialog(this)
        d.setContentView(R.layout.declaration_form)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        var nextRequest = d.findViewById(R.id.next_request) as CustomWegetLayout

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

        nextRequest.setOnClickListener {

            if (aString == "") {
                pop_up_form_valid(
                        mContext, MultiServiceConstants.Point_A
                )
            } else if (bString == "") {
                pop_up_form_valid(
                        mContext,
                        MultiServiceConstants.Point_B
                )
            } else if (cString == "") {
                pop_up_form_valid(
                        mContext,
                        MultiServiceConstants.Point_C
                )
            } else if (dString == "") {
                pop_up_form_valid(
                        mContext,
                        MultiServiceConstants.Point_D
                )
            } else if (eString == "") {
                pop_up_form_valid(
                        mContext,
                        MultiServiceConstants.Point_E
                )
            } else if (fString == "") {
                pop_up_form_valid(
                        mContext,
                        MultiServiceConstants.Point_F
                )
            } else if (!form_dec_check.isChecked) {
                pop_up_form_valid(
                        mContext,
                        MultiServiceConstants.declaration_confirmation
                )
            } else {
                d.dismiss()
                //pDialog.show()
                var req = generateFormData()
                mSubmitFormVM.formViewModel(req)
            }
        }
        d.show()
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

    private fun checkFormData(): FormOneRequest {

        var requestValue = java.util.ArrayList<Int>()
        requestValue.add(574)

        return FormOneRequest(
                MultiServiceConstants.mob_SAR,
                MultiServiceConstants.CON_PWD,
                MultiServiceConstants.CON_IP,
                MultiServiceConstants.sarathiservice,
                lastEndorseRTOCode.trim(),
                requestValue
        )
    }

    private fun generateFormData(): SubmitRequest {

        var requestValue = java.util.ArrayList<String>()

        for (c in dlDetails.dlcovs.indices) {
            requestValue.add(dlDetails.dlcovs[c].covabbrv.trim())
        }

        return SubmitRequest(
                MultiServiceConstants.CON_ID_,
                MultiServiceConstants.CON_PWD_,
                MultiServiceConstants.CON_IP_,
                MultiServiceConstants.CON_NAME,
                sarthiSession.getStateCode(),
                MultiServiceConstants.G, "", dlNo!!.trim(),
                aString, bString, cString, dString, eString, fString, gString, MultiServiceConstants.Y,
                requestValue
        )
    }

    fun pop_up_finish(message: String?) {
        val d = Dialog(mContext)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK, MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()
            val intent = Intent(this, DashBoard::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()

        }
        d.show()
    }

}