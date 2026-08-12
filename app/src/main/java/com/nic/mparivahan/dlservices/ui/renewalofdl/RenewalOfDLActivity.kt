package com.nic.mparivahan.dlservices.ui.renewalofdl

import android.annotation.SuppressLint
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
import android.view.Gravity
import android.view.View
import android.view.Window
import android.view.WindowMetrics
import android.widget.AdapterView
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.isVisible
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
import com.nic.mparivahan.Conts.LanguageChange.Companion.renewalDl
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormElRepo
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligFactory
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligVM
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormOneRequest
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FromEligCheck
import com.nic.mparivahan.DLServicesAuth.View.DlServiceDetailsActivity
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.Adapters.StepsAdapter
import com.nic.mparivahan.DlCombineServices.CombineRepo
import com.nic.mparivahan.DlCombineServices.CombineReq
import com.nic.mparivahan.DlCombineServices.CombineServFactory
import com.nic.mparivahan.DlCombineServices.CombineServiceInterface
import com.nic.mparivahan.DlCombineServices.CombineViewModel
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanVirtualRcAdapter
import com.nic.mparivahan.databinding.ActivityDlRenewalBinding
import com.nic.mparivahan.dlservices.AppCatAdapter
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.DlLog.DlLogCapture
import com.nic.mparivahan.dlservices.DupChangeAdd.DupChangeAddModel.ResultX
import com.nic.mparivahan.dlservices.RenewalCOA.RenCOAFactory
import com.nic.mparivahan.dlservices.RenewalCOA.RenCOAInterface
import com.nic.mparivahan.dlservices.RenewalCOA.RenCOARepo
import com.nic.mparivahan.dlservices.RenewalCOA.RenCOAVM
import com.nic.mparivahan.dlservices.data.model.AppCatPojo
import com.nic.mparivahan.dlservices.data.model.DlAddress
import com.nic.mparivahan.dlservices.data.model.ResultItemSubmit
import com.nic.mparivahan.dlservices.data.model.ServicesRequested
import com.nic.mparivahan.dlservices.ui.acknow.DLServiceAcknowlegementActivity
import com.nic.mparivahan.dlservices.ui.changeName.ChangeOfName
import com.nic.mparivahan.dlservices.ui.coa.ChangeOfAddressActivity
import com.nic.mparivahan.dlservices.ui.dlextract.DLExtractActivity
import com.nic.mparivahan.dlservices.ui.dobChange.DobChangeActivity
import com.nic.mparivahan.dlservices.ui.dublicatedl.DLDuplicateActivity
import com.nic.mparivahan.dlservices.ui.hillService.HillReligion
import com.nic.mparivahan.dlservices.ui.renewalofdl.Revalidation.RenewalCoaValidation
import com.nic.mparivahan.dlservices.ui.renewalofdl.Revalidation.RenewalGenY
import com.nic.mparivahan.dlservices.ui.renewalofdl.Revalidation.SelectRenewalCoalist
import com.nic.mparivahan.dlservices.ui.replacementdl.DLReplecementActivity
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class RenewalOfDLActivity : BaseActivity() {
    lateinit var binding: ActivityDlRenewalBinding
    lateinit var databaseHelper: DatabaseHelper
    lateinit var arrayList: ArrayList<Document>
    lateinit var myRcAdapter: VahanVirtualRcAdapter
    lateinit var isChecked: String

    var dlNo: String? = null
    var dob: String? = null
    var rto_cd: String = ""
    lateinit var dlDetails: DldetobjX
    lateinit var pDialog: ProgressDialog
    lateinit var ll_home: LinearLayout

    var Mobile_no: String? = null
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseStateCode: String = ""
    var lastEndorseRTOCode: String = ""
    var state_value: String = ""
    var purCode: String = MultiServiceConstants.ZERO

    private lateinit var viewModel: DlRenewalDetailsVM

    var presentAdd = DlAddress("", "", "", "", "", "", "", "")
    var permanentAdd = DlAddress("", "", "", "", "", "", "", "")

    var whatServiceRequired: HashMap<String?, String?> = HashMap()
    lateinit var sarthiSession: SarthiSession

    lateinit var mRenCOAVM: RenCOAVM
    lateinit var mRenCOAInterface: RenCOAInterface

    var perHouseNo: String? = ""
    var perStreet: String? = ""
    var perLocation: String? = ""
    var permVillageOrTown: String? = ""
    var perSubDistrict: String? = ""
    var perDistrict: String? = ""
    var perState: String? = ""
    var perPinCode: String? = ""
    var presHouseNo: String? = ""
    var presStreet: String? = ""
    var presLocation: String? = ""
    var presVillageOrTown: String? = ""
    var presSubDistrict: String? = ""
    var presDistrict: String? = ""
    var presState: String? = ""
    var presPincode: String? = ""

    var bioRecGenesis: String? = null
    var allowAddrChangeAtDlservReqst: String? = null

    lateinit var mSessionmanger: UserSessionManager

    var appCategory: String = MultiServiceConstants.ZERO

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
    lateinit var multiListName: ArrayList<String>
    lateinit var listHeaderSteps: ArrayList<String>
    var COA: Boolean = false
    var widthPixels: Int = 0
    var serialNo: Int = 0
    var metaflag: String = ""
    private lateinit var mCombineViewModel: CombineViewModel
    lateinit var mCombineServiceInterface: CombineServiceInterface

    lateinit var langSession: LanguageKeySession

    lateinit var eKYCId: String
    lateinit var eKYCOpted: String
    lateinit var eKYCGender: String
    lateinit var eKYCPhoto: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_dl_renewal)

        mContext = this@RenewalOfDLActivity

        mSessionmanger = UserSessionManager(this)
        langSession = LanguageKeySession(this)
        renewalDl(this, binding)


        initView()
        listener()

        binding.txtViewDetails.paintFlags =
            binding.txtViewDetails.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        binding.txtViewDetails.setOnClickListener {
            val intent = Intent(this, DlServiceDetailsActivity::class.java)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
            intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)
            startActivity(intent)
        }

        appCategoryFun()

        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
            observers()
        }

        binding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }


        // Multi Service Changes
        if (Contstant.Nexgendebug) {
            binding.mHeader.llLl.visibility = View.GONE
            binding.multiHead.mvvmHeaderInner.visibility = View.VISIBLE
            binding.txtViewDetails.visibility = View.GONE
            binding.dlNoTxt.visibility = View.GONE
            binding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
            binding.multiHead.serviceLabelDl.paintFlags =
                binding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        } else {
            //  binding.mHeader.headerFile.visibility = View.VISIBLE
            binding.multiHead.mvvmHeaderInner.visibility = View.GONE
            binding.mHeader.serviceLabel.text = sarthiSession.getName()
            binding.txtViewDetails.visibility = View.VISIBLE
            binding.dlNoTxt.visibility = View.VISIBLE
        }
    }

    private fun observers() {

        mCombineViewModel.submitCombineData.observe(this, androidx.lifecycle.Observer {
            binding.submit.setInProgress(false)
            try {
                if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.NFZ)) {

                    if (it?.dlSubmitresult?.Result?.isNotEmpty() == true) {
                        val dlAckno = DLServiceAcknowlegementActivity()

                        it.dlSubmitresult.Result[0]?.let { it1 ->


                            var codes = ""

                            if (multiListName.contains(
                                    langSession.getPrefsData(
                                        LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                                        MultiServiceConstants.DL_DUPLICATE_NEW
                                    )
                                )
                            ) {
                                codes = codes + MultiServiceConstants.FOT + ","
                            }

                            if (multiListName.contains(
                                    langSession.getPrefsData(
                                        LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                        MultiServiceConstants.DL_RENEWAL_NEW
                                    )
                                )
                            ) {
                                codes = codes + MultiServiceConstants.FOF + ","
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
                                codes += MultiServiceConstants.FFE
                            }


                            try {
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
                                    Mobile_no!!,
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
                                Mobile_no,
                                lastEndorseRto,
                                lastEndorseState,
                                lastEndorseStateCode,
                                listHeaderSteps
                            )
                        }
                    }

                } else {
                    if (it.dlSubmitresult?.ReqStatus.isNullOrEmpty()) {
                        pop_up_bug(
                            langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                            )
                        )
                    } else {
                        pop_up_bug(it.dlSubmitresult?.ReqStatus!!)
                    }
                }

            } catch (e: Exception) {
                binding.submit.setInProgress(false)
                pop_up_bug(
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )

            }
        })

        mCombineViewModel.mString.observe(this, androidx.lifecycle.Observer {
            binding.submit.setInProgress(false)
            pop_up_bug(
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        })

    }

    private fun appCategoryFun() {
        var mAppCatPojo = ArrayList<AppCatPojo>()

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

        binding.spnAppCat.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(adapterView: AdapterView<*>?, view: View, i: Int, l: Long) {
                (adapterView?.getChildAt(0) as TextView).setTextColor(Color.BLACK)
                appCategory = mAppCatPojo[i].appCode
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        })

        if (bioRecGenesis.equals(MultiServiceConstants.S)) {
            binding.spnAppCat.isEnabled = true
        } else {
            binding.spnAppCat.isEnabled = appCategory == MultiServiceConstants.ZERO
        }

    }

    private fun listener() {

        binding.submit.setOnClickListener {

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                proceedMultiFun()
            } else {
                if (appCategory == MultiServiceConstants.ZERO) {
                    pop_up_bug(
                        langSession.getPrefsData(
                            LanguageConstants.SEL_APP_CAT,
                            getString(R.string.sel_app_category)
                        )
                    )
                } else {
                    pop_up_msg()
                }
            }
        }

        viewModel.dlSubmitResponse.observe(this) {

            try {
                binding.submit.setInProgress(false)

                if (it.result!!.statusCode.equals(MultiServiceConstants.DZ)) {

                    val dlAckno = DLServiceAcknowlegementActivity()

                    it.result!!.Result?.get(0)?.let { it1 ->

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
                                Mobile_no!!,
                                false,
                                purCode,
                                lastEndorseRTOCode,
                                lastEndorseStateCode
                            )

                        } catch (E: Exception) {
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
                            Mobile_no,
                            lastEndorseRto,
                            lastEndorseState,
                            lastEndorseStateCode,
                            multiListName
                        )
                    }
                } else {
                    if (it.result!!.ReqStatus.isNullOrEmpty()) {
                        pop_up_bug(
                            langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                            )
                        )
                    } else {
                        pop_up_move(it.result!!.ReqStatus)
                    }
                }

            } catch (e: Exception) {
                binding.submit.setInProgress(false)
                pop_up_bug(
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }
    }

    private fun initView() {

        mRenCOAInterface = RenCOAInterface.getInstance(this@RenewalOfDLActivity)
        sarthiSession = SarthiSession(this)
        ll_home = findViewById(R.id.ll_home)

        viewModel = ViewModelProvider(this).get(DlRenewalDetailsVM::class.java)

        if (intent != null) {
            try {
                bioRecGenesis =
                    intent.getStringExtra(MultiServiceConstants.bioRecGenesis).toString()
                allowAddrChangeAtDlservReqst =
                    intent.getStringExtra(MultiServiceConstants.allowAddrChangeAtDlservReqst)
                        .toString()
                //Log.d("values", "$bioRecGenesis-$allowAddrChangeAtDlservReqst")

                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                dlDetails =
                    intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
                purCode = intent.getStringExtra(MultiServiceConstants.purCode) as String
                lastEndorseRto =
                    intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
                lastEndorseState =
                    intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
                lastEndorseStateCode =
                    intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String
                lastEndorseRTOCode =
                    intent.getStringExtra(MultiServiceConstants.lastEndorsedRTOCode) as String
                state_value = intent.getStringExtra(MultiServiceConstants.state_value) as String

//                eKYCId = intent.getStringExtra("eKYCId") as String
//                eKYCOpted = intent.getStringExtra("eKYCOpted") as String
//                eKYCGender = intent.getStringExtra("eKYCGender") as String
//                eKYCPhoto = intent.getStringExtra("eKYCapplicantPhoto") as String


                if (lastEndorseState.isNullOrEmpty() || lastEndorseState == "") {
                    binding.state.text = sarthiSession.getStateCode()
                } else {
                    binding.state.text = lastEndorseState
                }

                if (lastEndorseRto.isNullOrEmpty() || lastEndorseRto == "") {
                    binding.rto.text = MultiServiceConstants.NA
                } else {
                    binding.rto.text = lastEndorseRto
                }


                rto_cd = lastEndorseRTOCode

                whatServiceRequired =
                    intent.getSerializableExtra(MultiServiceConstants.whatServiceRequired) as HashMap<String?, String?>

                binding.dlNoTxt.text = langSession.getPrefsData(
                    LanguageConstants.DL_NO,
                    MultiServiceConstants.dlno
                ) + " " + dlNo

                if (state_value != "same" || bioRecGenesis.equals(MultiServiceConstants.S, true)) {
                    presHouseNo =
                        intent.getStringExtra(MultiServiceConstants.presHouseNo).toString()
                    presStreet = intent.getStringExtra(MultiServiceConstants.presStreet).toString()
                    presLocation =
                        intent.getStringExtra(MultiServiceConstants.presLocation).toString()
                    presVillageOrTown =
                        intent.getStringExtra(MultiServiceConstants.presVillageOrTown).toString()
                    presSubDistrict =
                        intent.getStringExtra(MultiServiceConstants.presSubDistrict).toString()
                    presDistrict =
                        intent.getStringExtra(MultiServiceConstants.presDistrict).toString()
                    presState = intent.getStringExtra(MultiServiceConstants.presState).toString()
                    presPincode =
                        intent.getStringExtra(MultiServiceConstants.presPincode).toString()
                    perHouseNo = intent.getStringExtra(MultiServiceConstants.perHouseNo).toString()
                    perStreet = intent.getStringExtra(MultiServiceConstants.perStreet).toString()
                    perLocation =
                        intent.getStringExtra(MultiServiceConstants.perLocation).toString()
                    permVillageOrTown =
                        intent.getStringExtra(MultiServiceConstants.permVillageOrTown).toString()
                    perSubDistrict =
                        intent.getStringExtra(MultiServiceConstants.perSubDistrict).toString()
                    perDistrict =
                        intent.getStringExtra(MultiServiceConstants.perDistrict).toString()
                    perState = intent.getStringExtra(MultiServiceConstants.perState).toString()
                    perPinCode = intent.getStringExtra(MultiServiceConstants.perPinCode).toString()
                }


                if (dlDetails.bioImgObj?.biPhoto.isNullOrEmpty()) {
                    binding.mHeader.roundCardView.visibility = View.INVISIBLE
                } else {
                    binding.mHeader.roundCardView.visibility = View.VISIBLE
                    binding.mHeader.ivReportTrafficViolationIcon.setImageBitmap(
                        Utility.decodeBase64Bitmap(
                            dlDetails.bioImgObj?.biPhoto
                        )
                    )
                }

            } catch (e: Exception) {
            }
        }

        // Multi Service Changes

        binding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
        binding.multiHead.serviceLabelDl.paintFlags = binding.multiHead.serviceLabelDl.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG

        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {

            try {
                serialNo = intent.getIntExtra(MultiServiceConstants.serialNo, 0)
                multiListName =
                    intent.getSerializableExtra(MultiServiceConstants.multiList) as ArrayList<String>
                listHeaderSteps =
                    intent.getSerializableExtra(MultiServiceConstants.listHeaderSteps) as ArrayList<String>

                COA = intent.getSerializableExtra(MultiServiceConstants.COA) as Boolean
                metaflag = intent.getStringExtra(MultiServiceConstants.metaflag) as String

                mCombineServiceInterface = CombineServiceInterface.getInstance(this)
                mCombineViewModel = ViewModelProvider(
                    this,
                    CombineServFactory(CombineRepo(mCombineServiceInterface))
                )[CombineViewModel::class.java]


                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    val windowMetrics: WindowMetrics = windowManager.maximumWindowMetrics
                    val bounds: Rect = windowMetrics.bounds
                    widthPixels = bounds.right
                    //Log.d("Width", widthPixels.toString())

                } else {
                    widthPixels = resources.displayMetrics.widthPixels
                    //Log.d("Width 1", widthPixels.toString())
                }

                if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {

                    try {
                        if (listHeaderSteps.size > 1) {

                            binding.multiSteps.layoutManager = LinearLayoutManager(
                                this, LinearLayoutManager.HORIZONTAL,
                                false
                            )

                            if (listHeaderSteps.contains(MultiServiceConstants.DL_RENEWAL_EXPIRED)) {
                                val adapter = StepsAdapter(
                                    listHeaderSteps,
                                    this@RenewalOfDLActivity,
                                    serialNo,
                                    widthPixels,
                                    langSession.getPrefsData(
                                        LanguageConstants.revalidtion_expired_dl,
                                        MultiServiceConstants.DL_RENEWAL_EXPIRED
                                    )!!
                                )
                                binding.multiSteps.adapter = adapter
                            } else {
                                val adapter = StepsAdapter(
                                    listHeaderSteps,
                                    this@RenewalOfDLActivity,
                                    serialNo,
                                    widthPixels,
                                    MultiServiceConstants.DL_RENEWAL_NEW
                                )
                                binding.multiSteps.adapter = adapter
                            }

                        } else {
                        }
                    } catch (e: Exception) {
                    }


                }

                if (serialNo == multiListName.size) {
                    binding.submit.text =
                        langSession.getPrefsData(
                            LanguageConstants.VAHAN_BTN_SUBMIT,
                            MultiServiceConstants.Submit
                        )
                    binding.txtAppCategory.visibility = View.VISIBLE
                    binding.appCatLayout.visibility = View.VISIBLE
                } else {
                    binding.txtAppCategory.visibility = View.GONE
                    binding.appCatLayout.visibility = View.GONE
                    binding.submit.text =
                        langSession.getPrefsData(
                            LanguageConstants.BTN_DL_SERV_NEXT,
                            MultiServiceConstants.Next
                        )
                }

            } catch (e: Exception) {

            }
        }

        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
            try {
                if (listHeaderSteps.size == 1) {
                    binding.multiHead.serviceLabel.text = listHeaderSteps[0]
                } else {
                    binding.multiHead.serviceLabel.text = langSession.getPrefsData(
                        LanguageConstants.dl_services,
                        getString(R.string.dl_services)
                    )!!

                    binding.multiHead.plusIcons.visibility = View.GONE
                    binding.multiHead.serviceLabel.paintFlags =
                        binding.multiHead.serviceLabel.paintFlags or Paint.UNDERLINE_TEXT_FLAG
                }

            } catch (e: Exception) {
            }
        } else {
            if (whatServiceRequired.toString().contains(MultiServiceConstants.FT_SEVEN)) {
                binding.multiHead.serviceLabel.text = langSession.getPrefsData(
                    LanguageConstants.revalidtion_expired_dl,
                    MultiServiceConstants.DL_RENEWAL_EXPIRED
                )
            } else {
                binding.multiHead.serviceLabel.text = langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                    MultiServiceConstants.DL_RENEWAL_NEW
                )
            }
        }

        mRenCOAVM = ViewModelProvider(
            this,
            RenCOAFactory(RenCOARepo(mRenCOAInterface))
        )[RenCOAVM::class.java]

        /*

                mRenCOAVM.mDupChangeAddResponse.observe(this) {

                    try {
                        binding.submit.setInProgress(false)

                        if (it.result.status_code.equals(MultiServiceConstants.DZ, true)) {

                            val dlAckno = DLServiceAcknowlegementActivity()

                            it.result.Result[0].let { it1 ->

                                DlLogCapture.DlLogService(
                                        this,
                                        MultiServiceConstants.OT_TF,
                                        MultiServiceConstants.S,
                                        getCurrenTime(),
                                        it1.applicationNo!!.toLong(),
                                        Integer.parseInt(mSessionmanger.getID()),
                                        it1.dateofBirth,
                                        it1.dlno!!,
                                        MultiServiceConstants.N,
                                        MultiServiceConstants.N,
                                        it1.applicantGender,
                                        Mobile_no!!,
                                        false,
                                        purCode,
                                        lastEndorseRTOCode,
                                        lastEndorseStateCode
                                )

                                // Multi Service Changes
                                if (sarthiSession.getCode() != MultiServiceConstants.NFZ) {
                                    multiListName = java.util.ArrayList<String>()
                                    multiListName.add(sarthiSession.getName())
                                }

                                dlAckno.start(
                                        this,
                                        generateData(it1),
                                        lastEndorseRTOCode,
                                        dlDetails,
                                        dlNo,
                                        dob,
                                        Mobile_no,
                                        lastEndorseRto,
                                        lastEndorseState,
                                        lastEndorseStateCode,
                                        multiListName
                                )
                            }
                        } else {
                            if (it.result.ReqStatus.isNullOrEmpty()) {
                                pop_up_bug(
                                        langSession.getPrefsData(
                                                LanguageConstants.SERVICE_NOT_AVAIL,
                                                getString(R.string.unable_to_get_details)
                                        )
                                )
                            } else {
                                pop_up_bug(it.result.ReqStatus)
                            }
                        }
                    } catch (e: Exception) {
                        binding.submit.setInProgress(false)
                        pop_up_bug(
                                langSession.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)
                                )
                        )
                        //pop_up_bug("Service is temporary unavailable.\n" + " Try After some time")
                    }
                }

        */

        viewModel.reValidationDl.observe(this) {
            //Log.d("reValidationDl", it.toString())
            try {
                binding.submit.setInProgress(false)
                if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.DZ)) {
                    if (it?.dlSubmitresult?.Result?.isNotEmpty() == true) {
                        val dlAckno = DLServiceAcknowlegementActivity()
                        it.dlSubmitresult.Result[0]?.let { it1 ->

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
                                    Mobile_no!!,
                                    false,
                                    purCode,
                                    lastEndorseRTOCode!!,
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
                                Mobile_no,
                                lastEndorseRto,
                                lastEndorseState,
                                lastEndorseStateCode,
                                multiListName
                            )
                        }
                    }

                } else if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.ZERO_ONE)) {
                    binding.submit.setInProgress(false)
                    if (it.dlSubmitresult!!.ReqStatus.isNullOrEmpty()) {
                        pop_up_bug(
                            langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                MultiServiceConstants.went_wrong
                            )
                        )
                    } else {
                        pop_up_bug(it.dlSubmitresult!!.ReqStatus)
                    }
                } else if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.zero_five)) {
                    binding.submit.setInProgress(false)
                    pop_up_bug(
                        langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL, MultiServiceConstants.went_wrong
                        )
                    )
                } else {
                    binding.submit.setInProgress(false)
                    showSnackBarQuick(it.dlSubmitresult?.statusDesc, binding.root)
                }
            } catch (e: Exception) {
                binding.submit.setInProgress(false)
                pop_up_bug(
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }

        viewModel.reValidationY.observe(this) {
            try {
                binding.submit.setInProgress(false)
                if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.DZ)) {
                    if (it?.dlSubmitresult?.Result?.isNotEmpty() == true) {
                        val dlAckno = DLServiceAcknowlegementActivity()
                        it.dlSubmitresult.Result[0]?.let { it1 ->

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
                                    Mobile_no!!,
                                    false,
                                    purCode,
                                    lastEndorseRTOCode!!,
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
                                Mobile_no,
                                lastEndorseRto,
                                lastEndorseState,
                                lastEndorseStateCode,
                                multiListName
                            )
                        }
                    }

                } else if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.ZERO_ONE)) {
                    binding.submit.setInProgress(false)
                    if (it.dlSubmitresult!!.ReqStatus.isNullOrEmpty()) {
                        pop_up_bug(
                            langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                MultiServiceConstants.went_wrong
                            )
                        )
                    } else {
                        pop_up_bug(it.dlSubmitresult!!.ReqStatus)
                    }
                } else if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.zero_five)) {
                    binding.submit.setInProgress(false)
                    pop_up_bug(
                        langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL, MultiServiceConstants.went_wrong
                        )
                    )
                } else {
                    binding.submit.setInProgress(false)
                    showSnackBarQuick(it.dlSubmitresult?.statusDesc, binding.root)
                }
            } catch (e: Exception) {
                binding.submit.setInProgress(false)
                pop_up_bug(
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }

        viewModel.reValidationDlCoa.observe(this) {
            try {
                binding.submit.setInProgress(false)
                if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.DZ)) {
                    if (it?.dlSubmitresult?.Result?.isNotEmpty() == true) {
                        val dlAckno = DLServiceAcknowlegementActivity()
                        it.dlSubmitresult.Result[0]?.let { it1 ->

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
                                    Mobile_no!!,
                                    false,
                                    purCode,
                                    lastEndorseRTOCode!!,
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
                                Mobile_no,
                                lastEndorseRto,
                                lastEndorseState,
                                lastEndorseStateCode,
                                multiListName
                            )
                        }
                    }

                } else if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.ZERO_ONE)) {
                    binding.submit.setInProgress(false)
                    if (it.dlSubmitresult!!.ReqStatus.isNullOrEmpty()) {
                        pop_up_bug(
                            langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                MultiServiceConstants.went_wrong
                            )
                        )
                    } else {
                        pop_up_bug(it.dlSubmitresult!!.ReqStatus)
                    }
                } else if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.zero_five)) {
                    binding.submit.setInProgress(false)
                    pop_up_bug(
                        langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL, MultiServiceConstants.went_wrong
                        )
                    )
                } else {
                    binding.submit.setInProgress(false)
                    showSnackBarQuick(it.dlSubmitresult?.statusDesc, binding.root)
                }
            } catch (e: Exception) {
                binding.submit.setInProgress(false)
                pop_up_bug(
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }

        viewModel.renewalCOAGenNew.observe(this) {
            try {
                binding.submit.setInProgress(false)
                if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.DZ)) {
                    if (it?.dlSubmitresult?.Result?.isNotEmpty() == true) {
                        val dlAckno = DLServiceAcknowlegementActivity()
                        it.dlSubmitresult.Result[0]?.let { it1 ->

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
                                    Mobile_no!!,
                                    false,
                                    purCode,
                                    lastEndorseRTOCode!!,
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
                                Mobile_no,
                                lastEndorseRto,
                                lastEndorseState,
                                lastEndorseStateCode,
                                multiListName
                            )
                        }
                    }

                } else if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.ZERO_ONE)) {
                    binding.submit.setInProgress(false)
                    if (it.dlSubmitresult!!.ReqStatus.isNullOrEmpty()) {
                        pop_up_bug(
                            langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                MultiServiceConstants.went_wrong
                            )
                        )
                    } else {
                        pop_up_bug(it.dlSubmitresult!!.ReqStatus)
                    }
                } else if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.zero_five)) {
                    binding.submit.setInProgress(false)
                    pop_up_bug(
                        langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL, MultiServiceConstants.went_wrong
                        )
                    )
                } else {
                    binding.submit.setInProgress(false)
                    showSnackBarQuick(it.dlSubmitresult?.statusDesc, binding.root)
                }
            } catch (e: Exception) {
                binding.submit.setInProgress(false)
                pop_up_bug(
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }

        viewModel.renewalCOANew.observe(this) {
            try {
                binding.submit.setInProgress(false)
                if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.DZ)) {
                    if (it?.dlSubmitresult?.Result?.isNotEmpty() == true) {
                        val dlAckno = DLServiceAcknowlegementActivity()
                        it.dlSubmitresult.Result[0]?.let { it1 ->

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
                                    Mobile_no!!,
                                    false,
                                    purCode,
                                    lastEndorseRTOCode!!,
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
                                Mobile_no,
                                lastEndorseRto,
                                lastEndorseState,
                                lastEndorseStateCode,
                                multiListName
                            )
                        }
                    }

                } else if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.ZERO_ONE)) {
                    binding.submit.setInProgress(false)
                    if (it.dlSubmitresult!!.ReqStatus.isNullOrEmpty()) {
                        pop_up_bug(
                            langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                MultiServiceConstants.went_wrong
                            )
                        )
                    } else {
                        pop_up_bug(it.dlSubmitresult!!.ReqStatus)
                    }
                } else if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.zero_five)) {
                    binding.submit.setInProgress(false)
                    pop_up_bug(
                        langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL, MultiServiceConstants.went_wrong
                        )
                    )
                } else {
                    binding.submit.setInProgress(false)
                    showSnackBarQuick(it.dlSubmitresult?.statusDesc, binding.root)
                }
            } catch (e: Exception) {
                binding.submit.setInProgress(false)
                pop_up_bug(
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }

        // Multi Service Changes
        binding.multiHead.serviceLabel.setOnClickListener {

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                try {
                    if (listHeaderSteps.size > 1) {

                        val d = Dialog(this)
                        d.setContentView(R.layout.layout_multi)
                        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


                        val service_label_cross =
                            d.findViewById(R.id.service_label_cross) as ImageView
                        val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
                        val service_label_list = d.findViewById(R.id.service_label_list) as TextView
                        val service_label_list_serial =
                            d.findViewById(R.id.service_label_list_serial) as TextView

                        val dl_services = d.findViewById(R.id.dl_services) as TextView

                        pop_up_close.text = langSession.getPrefsData(
                            LanguageConstants.BTN_OK, "OK"
                        )

                        dl_services.text = langSession.getPrefsData(
                            LanguageConstants.TITLE_DL_SERVICES,
                            MultiServiceConstants.Driving_Licence_Services
                        )

                        service_label_cross.setOnClickListener {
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

                        pop_up_close.setOnClickListener {
                            d.dismiss()
                        }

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

        // Multi Service Changes
        binding.multiHead.serviceLabelDl.setOnClickListener {
            try {
                val intent = Intent(this, DlServiceDetailsActivity::class.java)
                intent.putExtra(MultiServiceConstants.DL, dlNo)
                intent.putExtra(MultiServiceConstants.dob, dob)
                intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
                intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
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
    }

    private fun generateData(rX: ResultX): ResultItemSubmit {

        var arr = ServicesRequested(
            MultiServiceConstants.FOF, "", MultiServiceConstants.FO_FIVE,
            "", ""
        )

        var requestObj = ResultItemSubmit(
            rX.fatherName, rX.dateofBirth, rX.note2, rX.NTValidities,
            rX.note3, rX.note4, rX.applicationNo, rX.applicantAddress, rX.dlno,
            rX.referenceLink, rX.barCode, rX.applicantGender, arr, rX.dLCOVNames,
            rX.documentaryProofsRequired, rX.rtoLocation, rX.applicantname, rX.note1,
            "", "", rX.bloodGroup, rX.bloodGroup,
            "", rX.isFaceless, rX.llReqforRetestMsg
        )


        /*
                var requestObj = ResultItemSubmit(
                    rX.fatherName, rX.dateofBirth, rX.note2, rX.NTValidities,
                    rX.note3, rX.applicationNo, rX.applicantAddress, rX.dlno,
                    rX.referenceLink, rX.barCode, rX.applicantGender, arr, rX.dLCOVNames,
                    rX.documentaryProofsRequired, rX.rtoLocation, rX.applicantname, rX.note1,
                    "", "", rX.bloodGroup, rX.bloodGroup,
                    "", rX.isFaceless
                )
        */

        return requestObj
    }

    @SuppressLint("SetTextI18n")
    fun pop_up_msg() {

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


            if (state_value == MultiServiceConstants.same && bioRecGenesis != MultiServiceConstants.S) {

                try {
                    if (it.equals(MultiServiceConstants.yes, true)) {

                        binding.submit.setInProgress(true)

                        var dlNumber = dlDetails.dlobj.dlLicno.toString()
                        val re = Regex("[^A-Za-z0-9 ]")
                        dlNumber = re.replace(dlNumber, "").trim()

                        if (whatServiceRequired.toString()
                                .contains(MultiServiceConstants.FT_SEVEN)
                        ) {
                            val requestData = prepareRequestObj()
                            viewModel.reValidationDlFun(requestData)
                        } else {
                            viewModel.submitDlDetails(
                                dlNumber,
                                dlDetails.bioObj.bioDob,
                                lastEndorseRTOCode,
                                whatServiceRequired,
                                appCategory,
                                Mobile_no!!,
                                sarthiSession.getKycId(),
                                sarthiSession.getKycOpted(),
                                sarthiSession.getKycGen(),
                                sarthiSession.getKycPh()

                            )
                        }
                    }
                } catch (e: Exception) {
                }
            } else if (state_value == MultiServiceConstants.same && bioRecGenesis == "S" &&
                allowAddrChangeAtDlservReqst == MultiServiceConstants.Y
            ) {
                binding.submit.setInProgress(true)

                if (whatServiceRequired.toString().contains(MultiServiceConstants.FT_SEVEN)) {
                    val requestData = prepReqY()
                    viewModel.reValY(requestData)
                } else {
                    viewModel.renewalCOAGenNewFun(
                        dlNo.toString().trim(),
                        dob!!,
                        lastEndorseRTOCode,
                        MultiServiceConstants.NA,
                        MultiServiceConstants.N,
                        perHouseNo!!,
                        perStreet!!,
                        perLocation!!,
                        permVillageOrTown!!,
                        perDistrict!!,
                        perSubDistrict!!,
                        perState!!,
                        perPinCode!!,
                        presHouseNo!!,
                        presStreet!!,
                        presLocation!!,
                        presVillageOrTown!!,
                        presSubDistrict!!,
                        presDistrict!!,
                        presState!!,
                        presPincode!!,
                        Mobile_no!!,
                        MultiServiceConstants.sarathiservice,
                        MultiServiceConstants.four_zero,
                        MultiServiceConstants.d9fe1613399b0883e4ecf3f710e18317,
                        MultiServiceConstants.DelhTrans,
                        MultiServiceConstants.G,
                        sarthiSession.getKycId(),
                        sarthiSession.getKycGen(),
                        sarthiSession.getKycOpted(),
                        sarthiSession.getKycPh()
                    )
                }
            } else if (state_value == MultiServiceConstants.same && bioRecGenesis == MultiServiceConstants.S &&
                allowAddrChangeAtDlservReqst != MultiServiceConstants.Y
            ) {
                try {
                    if (it.equals(MultiServiceConstants.yes, true)) {

                        binding.submit.setInProgress(true)

                        var dlNumber = dlDetails.dlobj.dlLicno.toString()
                        val re = Regex("[^A-Za-z0-9 ]")
                        dlNumber = re.replace(dlNumber, "").trim()

                        if (whatServiceRequired.toString()
                                .contains(MultiServiceConstants.FT_SEVEN)
                        ) {

                            val requestData = prepareRequestObj()
                            viewModel.reValidationDlFun(requestData)
                        } else {

                            viewModel.submitDlDetails(
                                dlNumber,
                                dlDetails.bioObj.bioDob,
                                lastEndorseRTOCode,
                                whatServiceRequired,
                                appCategory,
                                Mobile_no!!,
                                sarthiSession.getKycId(),
                                sarthiSession.getKycOpted(),
                                sarthiSession.getKycGen(),
                                sarthiSession.getKycPh()
                            )
                        }
                    }
                } catch (e: Exception) {
                }
            } else {
                try {

                    binding.submit.setInProgress(true)

                    if (whatServiceRequired.toString().contains(MultiServiceConstants.FT_SEVEN)) {
                        val requestData = prepareCoaRequestObj()
                        viewModel.reValidationDlCoaFun(requestData)
                    } else {

                        viewModel.renewalCOANewFun(
                            dlNo.toString().trim(),
                            dob!!,
                            lastEndorseRTOCode,
                            MultiServiceConstants.NA,
                            MultiServiceConstants.N,
                            perHouseNo!!,
                            perStreet!!,
                            perLocation!!,
                            permVillageOrTown!!,
                            perDistrict!!,
                            perSubDistrict!!,
                            perState!!,
                            perPinCode!!,
                            presHouseNo!!,
                            presStreet!!,
                            presLocation!!,
                            presVillageOrTown!!,
                            presSubDistrict!!,
                            presDistrict!!,
                            presState!!,
                            presPincode!!,
                            Mobile_no!!,
                            MultiServiceConstants.sarathiservice,
                            MultiServiceConstants.four_zero,
                            MultiServiceConstants.d9fe1613399b0883e4ecf3f710e18317,
                            MultiServiceConstants.DelhTrans,
                            MultiServiceConstants.G,
                            sarthiSession.getKycId(),
                            sarthiSession.getKycGen(),
                            sarthiSession.getKycOpted(),
                            sarthiSession.getKycPh()
                        )
                    }
                } catch (e: Exception) {

                }
            }
        }
    }

    private fun prepareRequestObj(): RenewalValidation {

        var selectService = SelectRenewalDLlist(MultiServiceConstants.DL_RENEWAL_EXPIRED)

        var covsArrayList = ArrayList<String>()

        for (i in dlDetails.dlcovs.indices) {
            covsArrayList.add(dlDetails.dlcovs[i].dcCovcd.toString())
        }

        return RenewalValidation(
            dlDetails.dlobj.dlLicno.trim(),
            dlDetails.bioObj.bioDob,
            lastEndorseRTOCode.toString().trim(),
            MultiServiceConstants.G,
            Mobile_no!!,
            selectService,
            covsArrayList
        )
    }

    private fun prepReqY(): RenewalGenY {

        var selectService = SelectRenewalDLlist(MultiServiceConstants.DL_RENEWAL_EXPIRED)

        var covsArrayList = ArrayList<String>()

        for (i in dlDetails.dlcovs.indices) {
            covsArrayList.add(dlDetails.dlcovs[i].dcCovcd.toString())
        }

        return RenewalGenY(
            dlDetails.dlobj.dlLicno.trim(),
            dlDetails.bioObj.bioDob,
            lastEndorseRTOCode.trim(),
            MultiServiceConstants.G,
            Mobile_no!!,
            selectService,
            covsArrayList,
            MultiServiceConstants.NA,
            MultiServiceConstants.N,
            MultiServiceConstants.B,
            perHouseNo!!,
            perStreet!!,
            perLocation!!,
            permVillageOrTown!!,
            perSubDistrict!!,
            perDistrict!!,
            perState!!,
            perPinCode!!,
            presHouseNo!!,
            presStreet!!,
            presLocation!!,
            presVillageOrTown!!,
            presSubDistrict!!,
            presDistrict!!,
            presState!!,
            presPincode!!

        )
    }


    private fun prepareCoaRequestObj(): RenewalCoaValidation {

        var selectService = SelectRenewalCoalist(
            MultiServiceConstants.DL_RENEWAL_EXPIRED,
            MultiServiceConstants.DL_COA_NEW_
        )

        var covsArrayList = ArrayList<String>()

        for (i in dlDetails.dlcovs.indices) {
            covsArrayList.add(dlDetails.dlcovs[i].dcCovcd.toString())
        }

        return RenewalCoaValidation(
            dlDetails.dlobj.dlLicno.trim(),
            dlDetails.bioObj.bioDob,
            lastEndorseRTOCode.toString().trim(),
            MultiServiceConstants.G,
            Mobile_no!!,
            selectService,
            covsArrayList,
            MultiServiceConstants.NA,
            MultiServiceConstants.N,
            MultiServiceConstants.B,
            perHouseNo!!,
            perStreet!!,
            perLocation!!,
            permVillageOrTown!!,
            perSubDistrict!!,
            perDistrict!!,
            perState!!,
            perPinCode!!,
            presHouseNo!!,
            presStreet!!,
            presLocation!!,
            presVillageOrTown!!,
            presSubDistrict!!,
            presDistrict!!,
            presState!!,
            presPincode!!

        )
    }

    // Multi Service Changes
    private fun proceedMultiFun() {
        if (appCategory == "0" && binding.txtAppCategory.isVisible) {
            pop_up_bug(getString(R.string.sel_app_category))
        } else {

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

                    obj.applcatgDLserReq = getObj.applcatgDLserReq
                    obj.dleDlReasonCode = getObj.dleDlReasonCode
                    obj.dleDlReasonName = getObj.dleDlReasonName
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
                    obj.perHouseNo = getObj.perHouseNo
                    obj.perStreet = getObj.perStreet
                    obj.perLocation = getObj.perLocation
                    obj.permVillageOrTown = getObj.permVillageOrTown
                    obj.perSubDistrict = getObj.perSubDistrict
                    obj.perDistrict = getObj.perDistrict
                    obj.perState = getObj.perState
                    obj.perPinCode = getObj.perPinCode
                    obj.presHouseNo = getObj.presHouseNo
                    obj.presStreet = getObj.presStreet
                    obj.presLocation = getObj.presLocation
                    obj.presVillageOrTown = getObj.presVillageOrTown
                    obj.presSubDistrict = getObj.presSubDistrict
                    obj.presDistrict = getObj.presDistrict
                    obj.presState = getObj.presState
                    obj.presPincode = getObj.presPincode
                    obj.applDateOfBirth = getObj.applDateOfBirth
                    obj.codobDlReasonName = getObj.codobDlReasonName
                    obj.codobDlReasonCode = getObj.codobDlReasonCode
                    obj.declaringcheck = getObj.declaringcheck
                    obj.hillcertificate = getObj.hillcertificate
                    obj.hillissueDate = getObj.hillissueDate
                    obj.hillvalidFrom = getObj.hillvalidFrom
                    obj.hillvalidTo = getObj.hillvalidTo
                    obj.hilldrivingschool = getObj.hilldrivingschool
                    obj.hillissby = getObj.hillissby
                    obj.dupDlReasonName = getObj.dupDlReasonName
                    obj.dupDlReasonCode = getObj.dupDlReasonCode
                    obj.willtoDonateOrgans = getObj.willtoDonateOrgans
                    obj.dlHolderAltMobMum = getObj.dlHolderAltMobMum

                    val saveSharedPrefs =
                        PreferenceManager.getDefaultSharedPreferences(this.applicationContext)

                    val prefsEditor = saveSharedPrefs.edit()
                    val saveGson = Gson()
                    val saveJson = saveGson.toJson(obj)
                    prefsEditor.putString(MultiServiceConstants.MultiService, saveJson)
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

                if (CheckConnection.checkForInternet(this)) {

                    try {
                        var dlNumber = dlDetails.dlobj.dlLicno
                        val re = Regex("[^A-Za-z0-9 ]")
                        dlNumber = re.replace(dlNumber, "").trim()

                        val appSharedPrefs =
                            PreferenceManager.getDefaultSharedPreferences(this.applicationContext)
                        val gson = Gson()
                        val json = appSharedPrefs.getString(MultiServiceConstants.MultiService, "")
                        val obj = gson.fromJson(json, CombineReq::class.java)

                        binding.submit.setInProgress(true)

                        var covsArrayList = ArrayList<String>()

                        for (i in dlDetails.dlcovs.indices) {
                            covsArrayList.add(dlDetails.dlcovs[i].dcCovcd.toString())
                        }

                        mCombineViewModel.combineServiceVM(
                            COA,
                            covsArrayList,
                            bioRecGenesis!!,
                            allowAddrChangeAtDlservReqst!!,
                            multiListName,
                            MultiServiceConstants.mob_SAR,
                            MultiServiceConstants.CON_PWD,
                            MultiServiceConstants.CON_IP,
                            MultiServiceConstants.sarathiservice,
                            appCategory,
                            obj.dlHolderAltMobMum!!,
                            dlNumber!!,
                            dlDetails.bioObj.bioDob!!,
                            lastEndorseRTOCode,
                            obj.willtoDonateOrgans!!,
                            obj.relationType!!,
                            obj.conDlReasonCode.toString()!!,
                            obj.conDlReasonName!!,
                            obj.dlHolderNaturalName!!,
                            obj.conEffdate!!,
                            obj.applFirstName!!,
                            obj.applLastName!!,
                            obj.relFirstName!!,
                            obj.relLastName!!,
                            Mobile_no!!,
                            obj.changeOfAddReq!!,
                            obj.perHouseNo!!,
                            obj.perStreet!!,
                            obj.perLocation!!,
                            obj.permVillageOrTown!!,
                            obj.perSubDistrict!!,
                            obj.perDistrict!!,
                            obj.perState!!,
                            obj.perPinCode!!,
                            obj.presHouseNo!!,
                            obj.presStreet!!,
                            obj.presLocation!!,
                            obj.presVillageOrTown!!,
                            obj.presSubDistrict!!,
                            obj.presDistrict!!,
                            obj.presState!!,
                            obj.presPincode!!,
                            obj.dleDlReasonCode!!,
                            obj.dleDlReasonName!!,
                            obj.dupDlReasonName!!,
                            obj.dupDlReasonCode!!,
                            obj.applDateOfBirth!!,
                            obj.codobDlReasonName!!,
                            obj.codobDlReasonCode!!,
                            obj.declaringcheck!!,
                            obj.hillcertificate!!,
                            obj.hillissueDate!!,
                            obj.hillvalidFrom!!,
                            obj.hillvalidTo!!,
                            obj.hilldrivingschool!!,
                            obj.hillissby!!,

                            obj.pofbirth!!,
                            obj.country!!,
                            obj.passno!!,
                            obj.passvaltill!!,
                            obj.visano!!,
                            obj.visavaltill!!,
                            obj.tovisit!!,
                            obj.iscountryrestricted!!,
                            obj.countryRestrictedReason!!,
                            obj.isDlSerdisqualified!!,
                            obj.dlSerdisqualifiedReason!!,
                            obj.forAdd1!!,
                            obj.forAdd2!!,
                            obj.forAdd3!!,
                            obj.forAddPinCode!!,
                            obj.forNationMobNum!!,
                            obj.emailID!!,
                            obj.appliedIdpfromIndEmb!!,
                            obj.indEmbName!!,
                            obj.embPlace!!,
                            obj.dateOfVerifEmb!!,
                            obj.embEndorseNo!!,
                            obj.idpcountryapplyfrom!!,
                            sarthiSession.getKycId(),
                            sarthiSession.getKycOpted(),
                            sarthiSession.getKycGen(),
                            sarthiSession.getKycPh()
                        )


                    } catch (e: Exception) {
                    }
                } else {
                    Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                            getString(R.string.kindly_check_your_internet_connection)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()

                }

            }
        }
    }

    // Multi Service Changes
    private fun intentValNew(
        intent: Intent,
        lastEndRTO: String,
        lastEndState: String,
        purCode: String,
        multiList: ArrayList<String>
    ) {
        try {
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndRTO)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
            intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)
            intent.putExtra(MultiServiceConstants.state_value, state_value)
            intent.putExtra(MultiServiceConstants.purCode, purCode)
            intent.putExtra(MultiServiceConstants.bioRecGenesis, MultiServiceConstants.S)
            intent.putExtra(
                MultiServiceConstants.allowAddrChangeAtDlservReqst,
                MultiServiceConstants.N
            )
            intent.putExtra(MultiServiceConstants.metaflag, metaflag)
            intent.putExtra(MultiServiceConstants.multiList, multiList)
            intent.putExtra(MultiServiceConstants.listHeaderSteps, listHeaderSteps)
            intent.putExtra(MultiServiceConstants.serialNo, serialNo + 1)
            intent.putExtra(MultiServiceConstants.COA, COA)
            startActivity(intent)

        } catch (e: Exception) {

        }
    }

    private fun pop_up_move(message: String?) {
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

    fun getCurrenTime(): String {

        try {
            val current = LocalDateTime.now()
            val formatter = DateTimeFormatter.ofPattern(MultiServiceConstants.yyyyMMdd)
            val formatted: String = current.format(formatter)

            return formatted
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return " "
    }

    fun pop_up_bug(message: String?) {

        try {
            val d = Dialog(this@RenewalOfDLActivity)
            d.setContentView(R.layout.msg_dialog)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

            val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
            val ok_button = d.findViewById(R.id.pop_up_close) as TextView
            txt_dialog.text = message

            ok_button.setOnClickListener { d.dismiss() }
            d.show()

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
                if (form1FlagDLserReq == MultiServiceConstants.cap_yes) {
                    binding.submit.text = langSession.getPrefsData(
                        LanguageConstants.BTN_DL_SERV_NEXT, MultiServiceConstants.Next
                    )
                } else {
                    binding.submit.text = langSession.getPrefsData(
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
                    mContext,
                    MultiServiceConstants.Point_A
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
            LanguageConstants.BTN_OK,
            MultiServiceConstants.OK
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