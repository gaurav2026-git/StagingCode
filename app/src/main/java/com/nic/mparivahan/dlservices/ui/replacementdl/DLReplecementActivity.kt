package com.nic.mparivahan.dlservices.ui.replacementdl


import android.app.Dialog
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
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormFactory
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormRepo
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormVM
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitInterface
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitRequest
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.replaceDl
import com.nic.mparivahan.Conts.LanguageConstants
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
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityDlReplacementBinding
import com.nic.mparivahan.dlservices.AppCatAdapter
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.DlLog.DlLogCapture
import com.nic.mparivahan.dlservices.ReplacementCOA.RepCOAInterface
import com.nic.mparivahan.dlservices.ReplacementCOA.RepCOARepo
import com.nic.mparivahan.dlservices.ReplacementCOA.RepCOAVM
import com.nic.mparivahan.dlservices.ReplacementCOA.RepCoAFactory
import com.nic.mparivahan.dlservices.data.model.AppCatPojo
import com.nic.mparivahan.dlservices.data.model.ResultItemSubmit
import com.nic.mparivahan.dlservices.data.model.ServicesRequested
import com.nic.mparivahan.dlservices.ui.acknow.DLServiceAcknowlegementActivity
import com.nic.mparivahan.dlservices.ui.changeName.ChangeOfName
import com.nic.mparivahan.dlservices.ui.coa.ChangeOfAddressActivity
import com.nic.mparivahan.dlservices.ui.dlextract.DLExtractActivity
import com.nic.mparivahan.dlservices.ui.dobChange.DobChangeActivity
import com.nic.mparivahan.dlservices.ui.dublicatedl.DLDuplicateActivity
import com.nic.mparivahan.dlservices.ui.hillService.HillReligion
import com.nic.mparivahan.dlservices.ui.renewalofdl.RenewalOfDLActivity
import com.nic.mparivahan.dlservices.ui.sharedvm.DLSharedVM
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class DLReplecementActivity : BaseActivity() {

    private lateinit var mBinding: ActivityDlReplacementBinding
    private lateinit var viewModel: DLSharedVM

    var bioRecGenesis: String? = null
    var allowAddrChangeAtDlservReqst: String? = null
    var dlNo: String? = null
    var dob: String? = null
    var Mobile_no: String? = null
    var whatServiceRequired: HashMap<String?, String?> = HashMap()
    lateinit var dlDetails: DldetobjX
    private var lastEndorseRTOCode: String? = ""
    private var willingToRelocate: String? = MultiServiceConstants.Y
    lateinit var sarthiSession: SarthiSession

    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseStateCode: String = ""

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
    var state_value: String = ""
    var purCode: String = MultiServiceConstants.ZERO

    lateinit var mRepCOAVM: RepCOAVM
    lateinit var mRepCOAInterface: RepCOAInterface
    lateinit var mSessionmanger: UserSessionManager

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
    lateinit var multiListName: ArrayList<String>
    lateinit var listHeaderSteps: ArrayList<String>
    var COA: Boolean = false
    var metaflag: String = ""
    var widthPixels: Int = 0
    var serialNo: Int = 0
    private lateinit var mCombineViewModel: CombineViewModel
    lateinit var mCombineServiceInterface: CombineServiceInterface

    lateinit var eKYCId: String
    lateinit var eKYCOpted: String
    lateinit var eKYCGender: String
    lateinit var eKYCPhoto: String


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_dl_replacement)

        mContext = this@DLReplecementActivity
        sarthiSession = SarthiSession(this)
        langSession = LanguageKeySession(this)
        replaceDl(this, mBinding)


        mSessionmanger = UserSessionManager(this)
        mRepCOAInterface = RepCOAInterface.getInstance(this)

        initView()
        initViewModel()
        listener()

        mBinding.txtViewDetails.paintFlags = mBinding.txtViewDetails.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        mBinding.txtViewDetails.setOnClickListener {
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

        // Multi Service Changes
        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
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
                        val service_label_list = d.findViewById(R.id.service_label_list) as TextView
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

        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {

            try {
                serialNo = intent.getIntExtra(MultiServiceConstants.serialNo, 0)
                multiListName = intent.getSerializableExtra(MultiServiceConstants.multiList) as ArrayList<String>
                listHeaderSteps = intent.getSerializableExtra(MultiServiceConstants.listHeaderSteps) as ArrayList<String>

                COA = intent.getSerializableExtra(MultiServiceConstants.COA) as Boolean
                metaflag = intent.getStringExtra(MultiServiceConstants.metaflag) as String

                mCombineServiceInterface = CombineServiceInterface.getInstance(this)
                mCombineViewModel = ViewModelProvider(
                        this,
                        CombineServFactory(CombineRepo(mCombineServiceInterface))
                ).get(CombineViewModel::class.java)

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
                            mBinding.multiSteps.layoutManager = LinearLayoutManager(
                                    this, LinearLayoutManager.HORIZONTAL,
                                    false
                            )
                            val adapter = StepsAdapter(
                                    listHeaderSteps,
                                    this@DLReplecementActivity,
                                    serialNo,
                                    widthPixels,
                                    langSession.getPrefsData(
                                            LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                                            MultiServiceConstants.DL_REPLACEMENT_NEW
                                    )!!
                            )
                            mBinding.multiSteps.adapter = adapter

                        }

                    } catch (e: Exception) {
                    }
                }

                if (serialNo == multiListName.size) {
                    mBinding.idNextService.text = langSession.getPrefsData(
                            LanguageConstants.VAHAN_BTN_SUBMIT, MultiServiceConstants.Submit
                    )

                    mBinding.donateLayout.visibility = View.VISIBLE
                    willingToRelocate = "Y"
                } else {
                    mBinding.idNextService.text = langSession.getPrefsData(
                            LanguageConstants.BTN_DL_SERV_NEXT, MultiServiceConstants.Next
                    )

                    mBinding.donateLayout.visibility = View.GONE
                    willingToRelocate = MultiServiceConstants.N
                }

            } catch (e: Exception) {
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
                            mBinding.multiHead.serviceLabel.paintFlags or Paint.UNDERLINE_TEXT_FLAG
                }

            } catch (e: Exception) {
            }
        } else {
            mBinding.multiHead.serviceLabel.text = langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                    MultiServiceConstants.DL_REPLACEMENT_NEW
            )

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
            // mBinding.mHeader.headerFile.visibility = View.VISIBLE
            mBinding.multiHead.mvvmHeaderInner.visibility = View.GONE
            mBinding.mHeader.serviceLabel.text = sarthiSession.getName()
            mBinding.txtViewDetails.visibility = View.VISIBLE
            mBinding.dlNoTxt.visibility = View.VISIBLE
        }

    }

    private fun observers() {

        mCombineViewModel.submitCombineData.observe(this, androidx.lifecycle.Observer {
            mBinding.idNextService.setInProgress(false)
            try {
                if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.DZ)) {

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
                                codes = codes + MultiServiceConstants.FFE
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
                                        lastEndorseRTOCode!!,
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
                mBinding.idNextService.setInProgress(false)
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        })

        mCombineViewModel.mString.observe(this, androidx.lifecycle.Observer {
            mBinding.idNextService.setInProgress(false)
            pop_up_msg(
                    langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                    )
            )
        })

    }

    private fun appCategoryFun() {
        var mAppCatPojo = ArrayList<AppCatPojo>()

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

    private fun initView() {

        viewModel = ViewModelProvider(this)[DLSharedVM::class.java]

        if (intent != null) {

            try {
                bioRecGenesis = intent.getStringExtra(MultiServiceConstants.bioRecGenesis).toString()
                allowAddrChangeAtDlservReqst = intent.getStringExtra(MultiServiceConstants.allowAddrChangeAtDlservReqst).toString()
                //Log.d("values", "$bioRecGenesis-$allowAddrChangeAtDlservReqst")

                purCode = intent.getStringExtra(MultiServiceConstants.purCode) as String
                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
                state_value = intent.getStringExtra(MultiServiceConstants.state_value) as String
                lastEndorseRTOCode = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTOCode) as String
                whatServiceRequired = intent.getSerializableExtra(MultiServiceConstants.whatServiceRequired) as HashMap<String?, String?>
                lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
                lastEndorseState = intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
                lastEndorseStateCode = intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String

                mBinding.dlNoTxt.text =
                        langSession.getPrefsData(LanguageConstants.DL_NO, MultiServiceConstants.dlno) + " " + dlNo

                if (dlDetails.bioImgObj?.biPhoto.isNullOrEmpty()) {
                    mBinding.mHeader.roundCardView.visibility = View.INVISIBLE
                } else {
                    mBinding.mHeader.roundCardView.visibility = View.VISIBLE
                    mBinding.mHeader.ivReportTrafficViolationIcon.setImageBitmap(
                            Utility.decodeBase64Bitmap(
                                    dlDetails.bioImgObj?.biPhoto
                            )
                    )
                }


                if (state_value != MultiServiceConstants.same || bioRecGenesis.equals(MultiServiceConstants.S, true)) {
                    presHouseNo = intent.getStringExtra(MultiServiceConstants.presHouseNo).toString()
                    presStreet = intent.getStringExtra(MultiServiceConstants.presStreet).toString()
                    presLocation = intent.getStringExtra(MultiServiceConstants.presLocation).toString()
                    presVillageOrTown = intent.getStringExtra(MultiServiceConstants.presVillageOrTown).toString()
                    presSubDistrict = intent.getStringExtra(MultiServiceConstants.presSubDistrict).toString()
                    presDistrict = intent.getStringExtra(MultiServiceConstants.presDistrict).toString()
                    presState = intent.getStringExtra(MultiServiceConstants.presState).toString()
                    presPincode = intent.getStringExtra(MultiServiceConstants.presPincode).toString()
                    perHouseNo = intent.getStringExtra(MultiServiceConstants.perHouseNo).toString()
                    perStreet = intent.getStringExtra(MultiServiceConstants.perStreet).toString()
                    perLocation = intent.getStringExtra(MultiServiceConstants.perLocation).toString()
                    permVillageOrTown = intent.getStringExtra(MultiServiceConstants.permVillageOrTown).toString()
                    perSubDistrict = intent.getStringExtra(MultiServiceConstants.perSubDistrict).toString()
                    perDistrict = intent.getStringExtra(MultiServiceConstants.perDistrict).toString()
                    perState = intent.getStringExtra(MultiServiceConstants.perState).toString()
                    perPinCode = intent.getStringExtra(MultiServiceConstants.perPinCode).toString()
                }


            } catch (e: Exception) {
            }
        }

        mRepCOAVM = ViewModelProvider(
                this,
                RepCoAFactory(RepCOARepo(mRepCOAInterface))
        )[RepCOAVM::class.java]

    }

    private fun initViewModel() {

        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        //submit result:
        viewModel.getAckDetForReplacement.observe(this) {
            try {
                mBinding.idNextService.setInProgress(false)
                if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.DZ)) {
                    if (it?.dlSubmitresult?.Result?.isNotEmpty() == true) {

                        val dlAckno = DLServiceAcknowlegementActivity()

                        it.dlSubmitresult.Result[0]?.let { it1 ->

                            try {
                                DlLogCapture.DlLogService(
                                        this,
                                        MultiServiceConstants.OT_TF,
                                        "S",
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

                } else {
                    if (it.dlSubmitresult?.ReqStatus.isNullOrEmpty()) {
                        pop_up_msg(
                                langSession.getPrefsData(
                                        LanguageConstants.LABEL_WANT_TO_PROCEED,
                                        getString(R.string.unable_to_get_details)
                                )
                        )
                    } else {
                        pop_up_msg(it.dlSubmitresult?.ReqStatus!!)
                    }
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


    }


    private fun listener() {

        // Multi Service Changes
        mBinding.multiHead.serviceLabelDl.setOnClickListener {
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

        mBinding.reset.setOnClickListener {
            mBinding.willingToDonate.isChecked = true
            mBinding.noWillingToDonate.isChecked = false
            mBinding.decelerateCb.isChecked = false
            willingToRelocate = MultiServiceConstants.Y
            mBinding.orgMobNumber.visibility = View.VISIBLE
        }


        mBinding.willingToDonate.setOnClickListener {
            willingToRelocate = MultiServiceConstants.Y
            mBinding.noWillingToDonate.isChecked = false
            mBinding.orgMobNumber.visibility = View.VISIBLE
        }

        mBinding.noWillingToDonate.setOnClickListener {
            willingToRelocate = MultiServiceConstants.N
            mBinding.willingToDonate.isChecked = false
            mBinding.orgMobNumber.visibility = View.GONE
        }

        mBinding.idNextService.setOnClickListener {

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                proceedMultiFun()
            } else {

                if (mBinding.decelerateCb.isChecked) {

                    if (willingToRelocate == MultiServiceConstants.Y) {

                        if (appCategory == MultiServiceConstants.ZERO) {

                            pop_up_msg(
                                    langSession.getPrefsData(
                                            LanguageConstants.SEL_APP_CAT,
                                            getString(R.string.sel_app_category)
                                    )
                            )
                        } else if (mBinding.orgMobNumber.text!!.isEmpty()) {

                            pop_up_msg(
                                    langSession.getPrefsData(
                                            LanguageConstants.EDIT_DL_SERV_EMER_CONT_NO,
                                            getString(R.string.emergency_contact)
                                    )
                            )
                        } else if (mBinding.orgMobNumber.text!!.length < 10) {
                            pop_up_msg(
                                    langSession.getPrefsData(
                                            LanguageConstants.EDIT_DL_SERV_VALID_EMER_CONT_NO,
                                            getString(R.string.valid_emergency_con)
                                    )
                            )
                        } else if (!UtilityUserAccout.isMobileValid(mBinding.orgMobNumber.text.toString())) {

                            pop_up_msg(
                                    langSession.getPrefsData(
                                            LanguageConstants.EDIT_DL_SERV_VALID_EMER_CONT_NO,
                                            getString(R.string.valid_emergency_con)
                                    )
                            )
                        } else {
                            if (CheckConnection.checkForInternet(this)) {
                                pop_up_confirm(
                                        langSession.getPrefsData(
                                                LanguageConstants.LABEL_WANT_TO_PROCEED,
                                                getString(R.string.are_you_want_to_proceed)
                                        )!!
                                )
                            } else {
                                Toast.makeText(
                                        applicationContext,
                                        langSession.getPrefsData(
                                                LanguageConstants.LABEL_WANT_TO_PROCEED,
                                                getString(R.string.unable_to_get_details)
                                        ),
                                        Toast.LENGTH_SHORT
                                ).show()

                            }

                        }
                    } else {
                        if (CheckConnection.checkForInternet(this)) {
                            if (appCategory == MultiServiceConstants.ZERO) {
                                pop_up_msg(
                                        langSession.getPrefsData(
                                                LanguageConstants.SEL_APP_CAT,
                                                getString(R.string.sel_app_category)
                                        )
                                )
                            } else {
                                pop_up_confirm(
                                        langSession.getPrefsData(
                                                LanguageConstants.LABEL_WANT_TO_PROCEED,
                                                getString(R.string.are_you_want_to_proceed)
                                        )!!
                                )
                            }
                        } else {
                            Toast.makeText(
                                    applicationContext,
                                    langSession.getPrefsData(
                                            LanguageConstants.LABEL_WANT_TO_PROCEED,
                                            getString(R.string.unable_to_get_details)
                                    ),
                                    Toast.LENGTH_SHORT
                            ).show()
                        }

                    }
                } else {
                    pop_up_msg(
                            langSession.getPrefsData(
                                    LanguageConstants.CONFIRM_DECLARATION,
                                    getString(R.string.confirm_dec)
                            )
                    )
                }
            }
        }


        mRepCOAVM = ViewModelProvider(
                this,
                RepCoAFactory(RepCOARepo(mRepCOAInterface))
        )[RepCOAVM::class.java]

        //mRepCOAVM.mRepCOAPojo.observe(this) {
        viewModel.repCoa.observe(this) {

            try {
                mBinding.idNextService.setInProgress(false)

                if (it.dlSubmitresult?.statusCode.equals("00", true)) {

                    val dlAckno = DLServiceAcknowlegementActivity()

                    it.dlSubmitresult?.Result?.get(0)?.let { it1 ->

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
                                lastEndorseRTOCode!!,
                                lastEndorseStateCode
                        )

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
                    if (it.dlSubmitresult?.ReqStatus.isNullOrEmpty()) {
                        pop_up_msg(
                                langSession.getPrefsData(
                                        LanguageConstants.LABEL_WANT_TO_PROCEED,
                                        getString(R.string.unable_to_get_details)
                                )
                        )
                    } else {
                        pop_up_msg(it.dlSubmitresult?.ReqStatus)
                    }
                }
            } catch (e: Exception) {
                mBinding.idNextService.setInProgress(false)
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.LABEL_WANT_TO_PROCEED,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

        viewModel.repChangeAddGen.observe(this) {

            try {
                mBinding.idNextService.setInProgress(false)

                if (it.dlSubmitresult?.statusCode.equals("00", true)) {

                    val dlAckno = DLServiceAcknowlegementActivity()

                    it.dlSubmitresult?.Result?.get(0)?.let { it1 ->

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
                                lastEndorseRTOCode!!,
                                lastEndorseStateCode
                        )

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
                    if (it.dlSubmitresult?.ReqStatus.isNullOrEmpty()) {
                        pop_up_msg(
                                langSession.getPrefsData(
                                        LanguageConstants.LABEL_WANT_TO_PROCEED,
                                        getString(R.string.unable_to_get_details)
                                )
                        )
                    } else {
                        pop_up_msg(it.dlSubmitresult?.ReqStatus)
                    }
                }
            } catch (e: Exception) {
                mBinding.idNextService.setInProgress(false)
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.LABEL_WANT_TO_PROCEED,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

        mRepCOAVM.mRepCOAString.observe(this, androidx.lifecycle.Observer {
            mBinding.idNextService.setInProgress(false)
            pop_up_msg(
                    langSession.getPrefsData(
                            LanguageConstants.LABEL_WANT_TO_PROCEED,
                            getString(R.string.unable_to_get_details)
                    )
            )
        })
    }

    private fun generateData(rX: com.nic.mparivahan.dlservices.ReplacementCOA.RepCOAModel.ResultX): ResultItemSubmit {
        var arr = ServicesRequested(
                "", "",
                MultiServiceConstants.FO_FIVE, MultiServiceConstants.FOS,
                ""
        )

        var requestObj = ResultItemSubmit(
                rX.fatherName, rX.dateofBirth, rX.note2, rX.NTValidities,
                rX.note3, rX.note4, rX.applicationNo, rX.applicantAddress, rX.dlno,
                rX.referenceLink, rX.barCode, rX.applicantGender, arr, rX.dLCOVNames,
                rX.documentaryProofsRequired, rX.rtoLocation, rX.applicantname, rX.note1,
                "", "", rX.bloodGroup, rX.bloodGroup,
                "", rX.isFaceless, rX.llReqforRetestMsg
        )

//        var requestObj = ResultItemSubmit(
//            rX.fatherName, rX.dateofBirth, rX.note2, rX.NTValidities,
//            rX.note3, rX.applicationNo, rX.applicantAddress, rX.dlno,
//            rX.referenceLink, rX.barCode, rX.applicantGender, arr, rX.dLCOVNames,
//            rX.documentaryProofsRequired, rX.rtoLocation, rX.applicantname, rX.note1,
//            "", "", rX.bloodGroup, rX.bloodGroup,
//            "", rX.isFaceless
//        )

        return requestObj
    }


    private fun pop_up_confirm(message: String) {

        if (state_value == MultiServiceConstants.same && bioRecGenesis != MultiServiceConstants.S) {
            try {
                sarathiCustomDailog(
                        langSession.getPrefsData(
                                LanguageConstants.NEXTPARIVAHAN,
                                getString(R.string.app_name)
                        )!!,
                        message, 0
                ) {
                    if (it.equals(MultiServiceConstants.yes, true)) {

                        mBinding.idNextService.setInProgress(true)

                        if (willingToRelocate == MultiServiceConstants.Y) {
                            willingToRelocateFun()
                        } else {
                            noWillingToRelocateFun()
                        }
                    }
                }
            } catch (e: Exception) {

            }
        } else if (state_value == MultiServiceConstants.same && bioRecGenesis == MultiServiceConstants.S &&
                allowAddrChangeAtDlservReqst == MultiServiceConstants.Y) {

            mBinding.idNextService.setInProgress(true)

            var alterMob = ""
            when (willingToRelocate) {
                "Y" -> {
                    alterMob = mBinding.orgMobNumber.text.toString()
                }

                else -> {
                    alterMob = MultiServiceConstants.NA
                }
            }

            viewModel.repChangeAddGenFun(
                    dlNo.toString().trim()!!,
                    dob!!,
                    lastEndorseRTOCode!!,
                    alterMob,
                    willingToRelocate!!,
                    MultiServiceConstants.DIG99,
                    MultiServiceConstants.B,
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
                    MultiServiceConstants.G,
                    MultiServiceConstants.SarathiMobileService,
                    MultiServiceConstants.IDP_IP,
                    MultiServiceConstants.abc_DATA,
                    MultiServiceConstants.sakalaHR,
                    sarthiSession . getKycId (),
                    sarthiSession.getKycOpted(),
                    sarthiSession.getKycGen(),
                    sarthiSession.getKycPh()
            )

/*
            mRepCOAVM.repAddressVMGen(
                    dlNo.toString().trim()!!,
                    dob!!,
                    lastEndorseRTOCode!!,
                    alterMob,
                    willingToRelocate!!,
                    MultiServiceConstants.DIG99,
                    MultiServiceConstants.B,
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
                    sarthiSession.getKycId(),
                    sarthiSession.getKycOpted(),
                    sarthiSession.getKycGen(),
                    sarthiSession.getKycPh()
            )
*/

        } else if (state_value == MultiServiceConstants.same && bioRecGenesis == MultiServiceConstants.S
                && allowAddrChangeAtDlservReqst != MultiServiceConstants.Y) {
            sarathiCustomDailog(
                    langSession.getPrefsData(
                            LanguageConstants.NEXTPARIVAHAN,
                            getString(R.string.app_name)
                    )!!,
                    message, 0
            ) {

                if (it.equals(MultiServiceConstants.yes, true)) {

                    mBinding.idNextService.setInProgress(true)

                    if (willingToRelocate == MultiServiceConstants.Y) {

                        willingToRelocateFun()

                    } else {
                        noWillingToRelocateFun()
                    }
                }
            }
        } else {
            try {
                mBinding.idNextService.setInProgress(true)

                var alterMob = ""
                if (willingToRelocate == MultiServiceConstants.Y) {
                    alterMob = mBinding.orgMobNumber.text.toString()
                } else {
                    alterMob = MultiServiceConstants.NA
                }

                viewModel.repCoaFun(
                        dlNo.toString().trim()!!,
                        dob!!,
                        lastEndorseRTOCode!!,
                        alterMob,
                        willingToRelocate!!,
                        MultiServiceConstants.DIG99,
                        MultiServiceConstants.reason_not_define,
                        appCategory,
                        MultiServiceConstants.B,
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
                        MultiServiceConstants.SarathiMobileService,
                        MultiServiceConstants.IDP_IP,
                        MultiServiceConstants.abc_DATA,
                        MultiServiceConstants.sakalaHR,
                        sarthiSession.getKycId(),
                        sarthiSession.getKycOpted(),
                        sarthiSession.getKycGen(),
                        sarthiSession.getKycPh()
                )

/*
                mRepCOAVM.repAddressVM(
                        dlNo.toString().trim()!!,
                        dob!!,
                        lastEndorseRTOCode!!,
                        alterMob,
                        willingToRelocate!!,
                        MultiServiceConstants.DIG99,
                        MultiServiceConstants.reason_not_define,
                        appCategory,
                        MultiServiceConstants.B,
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
                        MultiServiceConstants.DelhTrans,
                        MultiServiceConstants.d9fe1613399b0883e4ecf3f710e18317,
                        MultiServiceConstants.four_zero,
                        MultiServiceConstants.sarathiservice,
                        Mobile_no!!,
                        sarthiSession.getKycId(),
                        sarthiSession.getKycOpted(),
                        sarthiSession.getKycGen(),
                        sarthiSession.getKycPh()
                )
*/
            } catch (e: Exception) {
            }
        }
    }

    private fun noWillingToRelocateFun() {
        viewModel.getAckDetForReplacement(
                dlNo,
                dob,
                lastEndorseRTOCode,
                MultiServiceConstants.DIG99,
                MultiServiceConstants.reason_not_define,
                willingToRelocate,
                " ",
                Mobile_no!!,
                sarthiSession.getKycId(),
                sarthiSession.getKycOpted(),
                sarthiSession.getKycGen(),
                sarthiSession.getKycPh()

        )
    }

    private fun willingToRelocateFun() {
        viewModel.getAckDetForReplacement(
                dlNo,
                dob,
                lastEndorseRTOCode,
                MultiServiceConstants.DIG99,
                MultiServiceConstants.reason_not_define,
                willingToRelocate,
                mBinding.orgMobNumber.text.toString(),
                Mobile_no!!,
                sarthiSession.getKycId(),
                sarthiSession.getKycOpted(),
                sarthiSession.getKycGen(),
                sarthiSession.getKycPh()

        )
    }


    fun pop_up_msg(message: String?) {
        message?.let {
            sarathiCustomDailog(
                    langSession.getPrefsData(
                            LanguageConstants.NEXTPARIVAHAN,
                            getString(R.string.app_name)
                    )!!, it, 1,
                    langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
            ) {}
        }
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

    // Multi Service Changes
    private fun proceedMultiFun() {
        if (mBinding.decelerateCb.isChecked) {
            if (willingToRelocate == MultiServiceConstants.Y) {
                if (mBinding.orgMobNumber.text!!.isEmpty()) {
                    pop_up_msg(
                            langSession.getPrefsData(
                                    LanguageConstants.EDIT_DL_SERV_EMER_CONT_NO,
                                    getString(R.string.emergency_contact)
                            )
                    )
                } else if (mBinding.orgMobNumber.text!!.length < 10) {
                    pop_up_msg(
                            langSession.getPrefsData(
                                    LanguageConstants.EDIT_DL_SERV_VALID_EMER_CONT_NO,
                                    getString(R.string.valid_emergency_con)
                            )
                    )
                } else if (!UtilityUserAccout.isMobileValid(mBinding.orgMobNumber.text.toString())) {
                    pop_up_msg(
                            langSession.getPrefsData(
                                    LanguageConstants.EDIT_DL_SERV_VALID_EMER_CONT_NO,
                                    getString(R.string.valid_emergency_con)
                            )
                    )
                } else {
                    if (CheckConnection.checkForInternet(this)) {
                        if (appCategory == MultiServiceConstants.ZERO) {
                            pop_up_msg(getString(R.string.sel_app_category))
                        } else {
                            multiFun()
                        }
                    } else {
                        Toast.makeText(
                                applicationContext,
                                langSession.getPrefsData(
                                        LanguageConstants.LABEL_WANT_TO_PROCEED,
                                        getString(R.string.unable_to_get_details)
                                ),
                                Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            } else {
                if (CheckConnection.checkForInternet(this)) {
                    if (appCategory == MultiServiceConstants.ZERO) {

                        pop_up_msg(getString(R.string.sel_app_category))
                    } else {
                        multiFun()
                    }
                } else {
                    Toast.makeText(
                            applicationContext,
                            langSession.getPrefsData(
                                    LanguageConstants.LABEL_WANT_TO_PROCEED,
                                    getString(R.string.unable_to_get_details)
                            ),
                            Toast.LENGTH_SHORT
                    ).show()
                }

            }
        } else {
            pop_up_msg(
                    langSession.getPrefsData(
                            LanguageConstants.CONFIRM_DECLARATION,
                            getString(R.string.confirm_dec)
                    )
            )
        }

    }

    // Multi Service Changes
    private fun multiFun() {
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

                obj.dupDlReasonName = MultiServiceConstants.NA
                obj.dupDlReasonCode = MultiServiceConstants.DIG99
                obj.applcatgDLserReq = getObj.applcatgDLserReq
                obj.dleDlReasonCode = getObj.dleDlReasonCode
                obj.dleDlReasonName = getObj.dleDlReasonName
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


                if (willingToRelocate == MultiServiceConstants.Y) {
                    obj.willtoDonateOrgans = MultiServiceConstants.Y
                    obj.dlHolderAltMobMum = mBinding.orgMobNumber.text.toString()
                } else {
                    obj.willtoDonateOrgans = MultiServiceConstants.N
                    obj.dlHolderAltMobMum = MultiServiceConstants.NA
                }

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
                                lastEndorseRTOCode!!,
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
                                lastEndorseRTOCode!!,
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
                                lastEndorseRTOCode!!,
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
                                lastEndorseRTOCode!!,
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
                                lastEndorseRTOCode!!,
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
                                lastEndorseRTOCode!!,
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
                                lastEndorseRTOCode!!,
                                lastEndorseState,
                                MultiServiceConstants.FTF,
                                multiListName
                        )
                    }

                    multiListName[serialNo] == langSession.getPrefsData(
                            LanguageConstants.change_name_dl, MultiServiceConstants.DL_CHANGE_NAME_NEW
                    ) -> {
                        intent = Intent(this, ChangeOfName::class.java)
                        intentValNew(
                                intent,
                                lastEndorseRTOCode!!,
                                lastEndorseState,
                                MultiServiceConstants.FT_SIX,
                                multiListName
                        )
                    }

                    multiListName[serialNo] == langSession.getPrefsData(
                            LanguageConstants.change_birth_dl, MultiServiceConstants.DL_CHANGE_DOB_NEW
                    ) -> {
                        intent = Intent(this, DobChangeActivity::class.java)
                        intentValNew(
                                intent,
                                lastEndorseRTOCode!!,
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
                    val appSharedPrefs =
                            PreferenceManager.getDefaultSharedPreferences(this.applicationContext)
                    val gson = Gson()
                    val json = appSharedPrefs.getString(MultiServiceConstants.MultiService, "")
                    val obj = gson.fromJson(json, CombineReq::class.java)

                    mBinding.idNextService.setInProgress(true)

                    var alterMobile = ""
                    when (willingToRelocate) {
                        "Y" -> {
                            alterMobile = mBinding.orgMobNumber.text.toString()
                        }

                        else -> {
                            alterMobile = ""
                        }
                    }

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
                            alterMobile,
                            dlNo!!,
                            dob!!,
                            lastEndorseRTOCode!!,
                            willingToRelocate!!,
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
                            MultiServiceConstants.NA,
                            MultiServiceConstants.DIG99,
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
            intent.putExtra(MultiServiceConstants.allowAddrChangeAtDlservReqst, MultiServiceConstants.N)
            intent.putExtra(MultiServiceConstants.metaflag, metaflag)
            intent.putExtra(MultiServiceConstants.multiList, multiList)
            intent.putExtra(MultiServiceConstants.listHeaderSteps, listHeaderSteps)
            intent.putExtra(MultiServiceConstants.serialNo, serialNo + 1)
            intent.putExtra(MultiServiceConstants.COA, COA)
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
                if (form1FlagDLserReq == MultiServiceConstants.cap_yes) {
                    mBinding.idNextService.text = langSession.getPrefsData(
                            LanguageConstants.BTN_DL_SERV_NEXT, MultiServiceConstants.Next
                    )
                } else {
                    mBinding.idNextService.text = langSession.getPrefsData(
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
                MultiServiceConstants.mobSARATHI,
                MultiServiceConstants.CON_PWD,
                MultiServiceConstants.CON_IP,
                MultiServiceConstants.sarathiservice,
                lastEndorseRTOCode!!.trim(),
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
                aString, bString, cString, dString, eString, fString, gString, "Y",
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