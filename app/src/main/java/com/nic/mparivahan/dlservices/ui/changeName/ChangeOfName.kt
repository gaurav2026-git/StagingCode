package com.nic.mparivahan.dlservices.ui.changeName

import android.annotation.SuppressLint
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
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.view.Gravity
import android.view.View
import android.view.Window
import android.view.WindowMetrics
import android.widget.*
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormFactory
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormRepo
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormVM
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitInterface
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitRequest
import com.nic.mparivahan.ClServices.Pojo.NewClPojo.SpinnerPojo
import com.nic.mparivahan.ClServices.View.NewCl.ClAdapters.NewClAdapter
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormElRepo
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligFactory
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligVM
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormOneRequest
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FromEligCheck
import com.nic.mparivahan.DLServicesAuth.View.DlServiceDetailsActivity
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.*
import com.nic.mparivahan.DlCombineServices.Adapters.StepsAdapter
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityChangeOfNameBinding
import com.nic.mparivahan.dlservices.AppCatAdapter
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.DlLog.DlLogCapture
import com.nic.mparivahan.dlservices.data.model.AppCatPojo
import com.nic.mparivahan.dlservices.data.model.duplicatedl.ReasonsMasterItem
import com.nic.mparivahan.dlservices.ui.acknow.DLServiceAcknowlegementActivity
import com.nic.mparivahan.dlservices.ui.coa.ChangeOfAddressActivity
import com.nic.mparivahan.dlservices.ui.dlextract.DLExtractActivity
import com.nic.mparivahan.dlservices.ui.dobChange.DobChangeActivity
import com.nic.mparivahan.dlservices.ui.dobChange.Repository.ChangeDobVM
import com.nic.mparivahan.dlservices.ui.dublicatedl.DLDuplicateActivity
import com.nic.mparivahan.dlservices.ui.hillService.HillReligion
import com.nic.mparivahan.dlservices.ui.renewalofdl.RenewalOfDLActivity
import com.nic.mparivahan.dlservices.ui.replacementdl.DLReplecementActivity
import com.nic.mparivahan.dlservices.ui.sharedvm.DLSharedVM
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import com.nic.mparivahan.dlservices.widget.StringPickerDialog
import java.text.SimpleDateFormat
import java.util.*

class ChangeOfName : BaseActivity() {

     private lateinit var binding: ActivityChangeOfNameBinding
    private lateinit var langSession: LanguageKeySession
    private lateinit var viewModel: DLSharedVM
    private lateinit var chnageDobViewModel: ChangeDobVM
    private var mReasonList: List<ReasonsMasterItem?>? = null
    var cal = Calendar.getInstance()
    private lateinit var formated_date: String
    private var willingToDonate: String? = "Y"
    lateinit var mSessionmanger: UserSessionManager
    var dlNo: String? = null
    var dob: String? = null
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseRTOCode: String = ""
    var lastEndorseStateCode: String = ""
    var state_value: String = ""
    lateinit var dlDetails: DldetobjX
    var whatServiceRequired: HashMap<String?, String?> = HashMap()
    lateinit var sarthiSession: SarthiSession
    lateinit var relationCode: String
    var code: Int = 0
    var reaonName: String = MultiServiceConstants.NA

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
    var appCategory: String = MultiServiceConstants.ZERO
    lateinit var multiListName: ArrayList<String>
    lateinit var listHeaderSteps: ArrayList<String>
    var COA: Boolean = false
    var widthPixels: Int = 0
    var serialNo: Int = 0
    var metaflag: String = ""
    var bioRecGenesis: String? = ""
    var allowAddrChangeAtDlservReqst: String? = ""
    private lateinit var mCombineViewModel: CombineViewModel
    lateinit var mCombineServiceInterface: CombineServiceInterface

    lateinit var eKYCId: String
    lateinit var eKYCOpted: String
    lateinit var eKYCGender: String
    lateinit var eKYCPhoto: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_change_of_name)

        binding = ActivityChangeOfNameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@ChangeOfName

        langSession = LanguageKeySession(this@ChangeOfName)
        sarthiSession = SarthiSession(this@ChangeOfName)
        mSessionmanger = UserSessionManager(this)
        binding.idChangeDobReason.text = null
        binding.idChangeDobReason.contentDescription = null
        LanguageChange.changeNameInDl(this, binding)

        initUI()
        observeFun()

        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
            multiObserver()
        }

        binding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        appCategoryFun()


        binding.fnameVal.addTextChangedListener(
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
                            if (binding.mNameVal.text.toString().isNotEmpty()) {
                                binding.txtFullNameVal.setText(s.toString() + " " + binding.mNameVal.text.toString() + " " + binding.lNameVal.text.toString())
                            } else
                                binding.txtFullNameVal.setText(s.toString() + " " + binding.mNameVal.text.toString() + binding.lNameVal.text.toString())
                        }
                    }

                    override fun afterTextChanged(s: Editable?) {

                    }

                }
        )

        binding.mNameVal.addTextChangedListener(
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
                                    binding.fnameVal.text.toString() + " " + s.toString() + " " + binding.lNameVal.text.toString()
                            )
                        }
                    }

                    override fun afterTextChanged(s: Editable?) {

                    }

                }
        )

        binding.lNameVal.addTextChangedListener(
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
                            if (binding.mNameVal.text.toString().isNotEmpty()) {
                                binding.txtFullNameVal.setText(
                                        binding.fnameVal.text.toString() + " " + binding.mNameVal.text.toString() + " " + s.toString()
                                )
                            } else {
                                binding.txtFullNameVal.setText(
                                        binding.fnameVal.text.toString() + " " + binding.mNameVal.text.toString() + s.toString()
                                )
                            }
                        }
                    }

                    override fun afterTextChanged(s: Editable?) {

                    }

                }
        )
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
            binding.spnAppCat.setEnabled(true)
        } else {
            if (appCategory == MultiServiceConstants.ZERO) {
                binding.spnAppCat.setEnabled(true)
            } else {
                binding.spnAppCat.setEnabled(false)
            }
        }

    }

    private fun multiObserver() {
        mCombineViewModel.submitCombineData.observe(this, androidx.lifecycle.Observer {
            binding.idNextService.setInProgress(false)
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
                binding.idNextService.setInProgress(false)
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        })

        mCombineViewModel.mString.observe(this, androidx.lifecycle.Observer {
            binding.idNextService.setInProgress(false)
            pop_up_msg(
                    langSession.getPrefsData(
                            LanguageConstants.SERVICE_NOT_AVAIL,
                            getString(R.string.unable_to_get_details)
                    )
            )
        })

    }

    private fun observeFun() {
        viewModel.getReasonsTransWise.observe(this) {

            try {
                if (it.statusCode.equals(MultiServiceConstants.DZ)) {
                    mReasonList = it.reasonsMaster
                } else {
                    pop_up_msg(it.statusDesc)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        viewModel.changeNameVal.observe(this) {

            binding.idNextService.setInProgress(false)
            try {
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
                                        MultiServiceConstants.FT_SIX,
                                        lastEndorseRTOCode,
                                        lastEndorseStateCode
                                )

                            } catch (e: Exception) {
                                //Log.d("valiii", e.localizedMessage)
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
                        //pop_up_msg("Service is temporary unavailable.\n" + " Try After some time")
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
                binding.idNextService.setInProgress(false)
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }

    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        viewModel = ViewModelProvider(this)[DLSharedVM::class.java]

        if (intent != null) {
            try {

                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
                lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
                lastEndorseRTOCode = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTOCode) as String
                lastEndorseState = intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
                lastEndorseStateCode = intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String
                state_value = intent.getStringExtra(MultiServiceConstants.state_value) as String

                whatServiceRequired =
                        intent.getSerializableExtra(MultiServiceConstants.whatServiceRequired) as HashMap<String?, String?>

                binding.dlNoTxt.text = MultiServiceConstants.dlno + dlNo

//                eKYCId = intent.getStringExtra("eKYCId") as String
//                eKYCOpted = intent.getStringExtra("eKYCOpted") as String
//                eKYCGender = intent.getStringExtra("eKYCGender") as String
//                eKYCPhoto = intent.getStringExtra("eKYCapplicantPhoto") as String


            } catch (e: Exception) {
            }

            // Multi Service Changes

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {

                try {
                    serialNo = intent.getIntExtra(MultiServiceConstants.serialNo, 0)
                    multiListName = intent.getSerializableExtra(MultiServiceConstants.multiList) as ArrayList<String>
                    listHeaderSteps =
                            intent.getSerializableExtra(MultiServiceConstants.listHeaderSteps) as ArrayList<String>
                    COA = intent.getSerializableExtra(MultiServiceConstants.COA) as Boolean
                    metaflag = intent.getStringExtra(MultiServiceConstants.metaflag) as String
                    bioRecGenesis = intent.getStringExtra(MultiServiceConstants.bioRecGenesis).toString()
                    allowAddrChangeAtDlservReqst =  intent.getStringExtra(MultiServiceConstants.allowAddrChangeAtDlservReqst).toString()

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

                    if (serialNo == multiListName.size) {
                        binding.txtAppCategory.visibility = View.VISIBLE
                        binding.appCatLayout.visibility = View.VISIBLE
                        binding.idNextService.text = langSession.getPrefsData(
                                LanguageConstants.VAHAN_BTN_SUBMIT, MultiServiceConstants.Submit
                        )
                    } else {
                        binding.txtAppCategory.visibility = View.GONE
                        binding.appCatLayout.visibility = View.GONE
                        binding.idNextService.text = langSession.getPrefsData(
                                LanguageConstants.BTN_DL_SERV_NEXT, MultiServiceConstants.Next
                        )
                    }

                    if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                        try {
                            if (listHeaderSteps.size > 1) {
                                binding.multiSteps.layoutManager = LinearLayoutManager(
                                        this, LinearLayoutManager.HORIZONTAL,
                                        false
                                )
                                val adapter =
                                        StepsAdapter(
                                                listHeaderSteps, this@ChangeOfName, serialNo, widthPixels,
                                                langSession.getPrefsData(
                                                        LanguageConstants.change_name_dl,
                                                        MultiServiceConstants.DL_CHANGE_NAME_NEW
                                                )!!
                                        )
                                binding.multiSteps.adapter = adapter
                            }
                        } catch (e: Exception) {

                        }

                    }

                } catch (e: Exception) {
                }

            }

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                try {
                    if (listHeaderSteps.size == 1) {
                        binding.multiHead.serviceLabel.text = listHeaderSteps[0]
                        binding.multiHead.plusIcons.visibility = View.GONE
                    } else {
                        binding.multiHead.serviceLabel.text = langSession.getPrefsData(
                                LanguageConstants.dl_services,
                                getString(R.string.dl_services)
                        )!!

                        binding.multiHead.plusIcons.visibility = View.GONE
                        binding.multiHead.serviceLabel.paintFlags =
                                binding.multiHead.serviceLabel.paintFlags or
                                        Paint.UNDERLINE_TEXT_FLAG
                    }

                } catch (e: Exception) {
                }
            } else {
                binding.multiHead.serviceLabel.text = sarthiSession.getName()
                binding.multiHead.plusIcons.visibility = View.GONE
            }

        }

        chnageDobViewModel = ViewModelProvider(this)[ChangeDobVM::class.java]

        if (CheckConnection.checkForInternet(this)) {
            viewModel.getReasonsTransWise(MultiServiceConstants.FT_SIX)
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

        binding.idChangeDobReason.setOnClickListener {
            openReasonPicker()
        }


        binding.idNextService.setOnClickListener {

            if (isValidFormData()) {


                if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {

                    proceedMultiFun()

                } else {
                    binding.idNextService.setInProgress(true)

                    val dateValue: String =
                            SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy, Locale.getDefault()).format(Date())


                    viewModel.changeNameRepo(
                            appCategory, "",
                            dlNo, dob, lastEndorseRTOCode,
                            MultiServiceConstants.N, relationCode, code,
                            reaonName,
                            binding.txtFullNameVal.text.toString(), dateValue,
                            binding.fnameVal.text.toString(),
                            binding.lNameVal.text.toString(),
                            binding.rfnameVal.text.toString(),
                            binding.rlNameVal.text.toString(),
                            Mobile_no!!,
                            MultiServiceConstants.mobSARATHI,
                            MultiServiceConstants.CON_PWD,
                            MultiServiceConstants.CON_IP, MultiServiceConstants.sarathiservice,
                            sarthiSession.getKycId(),
                            sarthiSession.getKycOpted(),
                            sarthiSession.getKycGen(),
                            sarthiSession.getKycPh()

                    )
                }
            }
        }


        binding.reset.setOnClickListener {
            finish()
        }

        var mRelationPojo = ArrayList<SpinnerPojo>()

        mRelationPojo.add(0, SpinnerPojo(MultiServiceConstants.ZERO, MultiServiceConstants.select_relation))
        mRelationPojo.add(1, SpinnerPojo(MultiServiceConstants.F, MultiServiceConstants.Father_name))
        mRelationPojo.add(2, SpinnerPojo(MultiServiceConstants.M, MultiServiceConstants.Mother_name))
        mRelationPojo.add(3, SpinnerPojo(MultiServiceConstants.H, MultiServiceConstants.Husband_Name))
        mRelationPojo.add(3, SpinnerPojo(MultiServiceConstants.G, MultiServiceConstants.Guardian_Name))

        val relationAdapter = NewClAdapter(this, mRelationPojo as ArrayList<SpinnerPojo?>?)
        binding.spnRelStatus.adapter = relationAdapter

        binding.spnRelStatus.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                    adapterView: AdapterView<*>?,
                    view: View,
                    i: Int,
                    l: Long
            ) {
                relationCode = mRelationPojo[i].code
            }

            override fun onNothingSelected(adapterView: AdapterView<*>?) {}
        }

        binding.txtViewDetails.setOnClickListener {
//            try {
//                val intent = Intent(this, DlServiceDetailsActivity::class.java)
//                intent.putExtra("DL", dlNo)
//                intent.putExtra("dob", dob)
//                intent.putExtra("DLDetails", dlDetails)
//                intent.putExtra("Mobile_no", Mobile_no)
//                intent.putExtra("lastEndorsedRTO", lastEndorseRto)
//                intent.putExtra("lastEndorsedState", lastEndorseState)
//                intent.putExtra("lastEndorsedRTOCode", lastEndorseRTOCode)
//                intent.putExtra("lastEndorseStateCode", lastEndorseStateCode)
//                intent.putExtra("whatServiceRequired", whatServiceRequired)
//                startActivity(intent)
//
//            } catch (e: Exception) {
//
//            }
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
            binding.multiHead.mvvmHeaderInner.visibility = View.GONE
            binding.mHeader.serviceLabel.text = sarthiSession.getName()
            binding.txtViewDetails.visibility = View.VISIBLE
            binding.dlNoTxt.visibility = View.VISIBLE
        }
    }

    private fun openReasonPicker() {

        val reasons: ArrayList<String> = ArrayList()
        mReasonList?.forEach { reasons.add(it?.reasonName.toString()) }

        val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_Reason, reasons)
        stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.ReasonPicker)

        stringPickerDialog.setOnSelectedListener(object : StringPickerDialog.OnSelectedListener {
            override fun onSelect(`val`: String?, which: Int) {
                code = mReasonList?.get(which)?.reasonCode!!
                reaonName = mReasonList?.get(which)?.reasonName!!

                binding.idChangeDobReason.setText(`val`)
                binding.idChangeDobReason.contentDescription = "" + code

                if (binding.idChangeDobReason.text.toString().equals(MultiServiceConstants.Miscellaneous, true)) {
                    binding.idDupdl.visibility = View.VISIBLE
                } else {
                    binding.idDupdl.visibility = View.GONE
                }
            }
        })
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

    private fun isValidFormData(): Boolean {

        when {

            binding.txtAppCategory.isVisible && appCategory == MultiServiceConstants.DZ -> {

                pop_up_msg(getString(R.string.sel_app_category))

                return false
            }

            code == 0 -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.LABEL_SELECT_REASON,
                        getString(R.string.sel_rsn)
                ), Toast.LENGTH_LONG
                ).show()
                return false
            }

            binding.idDupdl.isVisible && binding.dupdlOptional.text.length < 3 -> {

                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.LABEL_DL_SERV_ENTER_REAS_MANUL,
                        getString(R.string.enter_Reason)
                ), Toast.LENGTH_SHORT
                ).show()
                return false
            }

            binding.fnameVal.text.isEmpty() -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_FIRST_NAME,
                        getString(R.string.enter_first_name)
                ), Toast.LENGTH_SHORT
                ).show()
                return false
            }

            binding.fnameVal.text.length < 3 -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.enter_valid_3_first_name,
                        getString(R.string.enter_valid_3_first_name)
                ), Toast.LENGTH_SHORT
                ).show()
                return false
            }

            binding.lNameVal.text.isEmpty() -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_LAST_NAME,
                        getString(R.string.enter_last_name)
                ), Toast.LENGTH_SHORT
                ).show()
                return false
            }

            binding.lNameVal.text.length < 3 -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.enter_valid_3_last_name,
                        getString(R.string.enter_valid_3_last_name)
                ), Toast.LENGTH_SHORT
                ).show()
                return false
            }

            binding.txtFullNameVal.text.isEmpty() -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_FULL_NAME,
                        getString(R.string.enter_full_name)
                ), Toast.LENGTH_SHORT
                ).show()
                return false
            }

            binding.txtFullNameVal.text.length < 3 -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.enter_valid_3_full_name,
                        getString(R.string.enter_valid_3_full_name)
                ), Toast.LENGTH_SHORT
                ).show()
                return false
            }

            relationCode == "0" -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.PLEASE_SELECT_RELATION,
                        getString(R.string.select_relation)
                ), Toast.LENGTH_LONG
                ).show()
                return false
            }

            binding.rfnameVal.text.isEmpty() -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_REL_FIRST_NAME,
                        getString(R.string.rel_first_name)
                ), Toast.LENGTH_SHORT
                ).show()
                return false
            }

            binding.rfnameVal.text.length < 3 -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.enter_valid_rel_3_first_name,
                        getString(R.string.enter_valid_rel_3_first_name)
                ), Toast.LENGTH_SHORT
                ).show()
                return false
            }

            binding.rlNameVal.text.isEmpty() -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_REL_LAST_NAME,
                        getString(R.string.rel_last_name)
                ), Toast.LENGTH_SHORT
                ).show()
                return false
            }

            binding.rlNameVal.text.length < 3 -> {
                Toast.makeText(
                        this, langSession.getPrefsData(
                        LanguageConstants.enter_valid_rel_3_last_name,
                        getString(R.string.enter_valid_rel_3_last_name)
                ), Toast.LENGTH_SHORT
                ).show()
                return false
            }
        }
        return true
    }

    // Multi Service Changes
    private fun proceedMultiFun() {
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
                obj.dleDlReasonName = getObj.dleDlReasonName
                obj.dleDlReasonCode = getObj.dleDlReasonCode
                obj.applcatgDLserReq = getObj.applcatgDLserReq
                obj.dlHolderAltMobMum = getObj.dlHolderAltMobMum
                obj.willtoDonateOrgans = getObj.willtoDonateOrgans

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
                obj.codobDlReasonCode = getObj.codobDlReasonCode
                obj.codobDlReasonName = getObj.codobDlReasonName
                obj.declaringcheck = getObj.declaringcheck
                obj.hillcertificate = getObj.hillcertificate
                obj.hillissueDate = getObj.hillissueDate
                obj.hillvalidFrom = getObj.hillvalidFrom
                obj.hillvalidTo = getObj.hillvalidTo
                obj.hilldrivingschool = getObj.hilldrivingschool
                obj.hillissby = getObj.hillissby

                obj.applFirstName = binding.fnameVal.text.toString()
                obj.applLastName = binding.lNameVal.text.toString()
                obj.relFirstName = binding.rfnameVal.text.toString()
                obj.relLastName = binding.rlNameVal.text.toString()
                obj.conEffdate =
                        SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy, Locale.getDefault()).format(Date())
                obj.conDlReasonCode = code
                obj.relationType = relationCode
                obj.dlHolderNaturalName = binding.txtFullNameVal.text.toString()
                obj.conDlReasonName = reaonName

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
                            LanguageConstants.change_name_dl, MultiServiceConstants.DL_CHANGE_NAME_NEW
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
                            LanguageConstants.change_birth_dl, MultiServiceConstants.DL_CHANGE_DOB_NEW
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

            binding.idNextService.setInProgress(true)

            try {
                val submitSharedPrefs =
                        PreferenceManager.getDefaultSharedPreferences(this.applicationContext)
                val submitGson = Gson()
                val submitJson = submitSharedPrefs.getString(MultiServiceConstants.MultiService, "")
                val submitObj = submitGson.fromJson(submitJson, CombineReq::class.java)

                if (CheckConnection.checkForInternet(this)) {

                    binding.idNextService.setInProgress(true)

                    var covsArrayList = java.util.ArrayList<String>()

                    for (i in dlDetails.dlcovs.indices) {
                        covsArrayList.add(dlDetails.dlcovs[i].dcCovcd.toString())
                    }


                    mCombineViewModel.combineServiceVM(
                            COA,
                            covsArrayList,
                            bioRecGenesis!!,
                            allowAddrChangeAtDlservReqst!!,
                            multiListName,
                            MultiServiceConstants.mobSARATHI,
                            MultiServiceConstants.CON_PWD,
                            MultiServiceConstants.CON_IP,
                            MultiServiceConstants.sarathiservice,
                            submitObj.applcatgDLserReq!!,
                            submitObj.dlHolderAltMobMum!!,
                            dlNo!!,
                            dob!!,
                            lastEndorseRTOCode,
                            submitObj.willtoDonateOrgans!!,
                            relationCode, code.toString(),
                            reaonName,
                            binding.txtFullNameVal.text.toString(),
                            SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy, Locale.getDefault()).format(Date()),
                            binding.fnameVal.text.toString(),
                            binding.lNameVal.text.toString(),
                            binding.rfnameVal.text.toString(),
                            binding.rlNameVal.text.toString(),
                            Mobile_no!!,

                            submitObj.changeOfAddReq!!,
                            submitObj.perHouseNo!!,
                            submitObj.perStreet!!,
                            submitObj.perLocation!!,
                            submitObj.permVillageOrTown!!,
                            submitObj.perSubDistrict!!,
                            submitObj.perDistrict!!,
                            submitObj.perState!!,
                            submitObj.perPinCode!!,
                            submitObj.presHouseNo!!,
                            submitObj.presStreet!!,
                            submitObj.presLocation!!,
                            submitObj.presVillageOrTown!!,
                            submitObj.presSubDistrict!!,
                            submitObj.presDistrict!!,
                            submitObj.presState!!,
                            submitObj.presPincode!!,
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
                if (form1FlagDLserReq == "YES") {
                    binding.idNextService.text = langSession.getPrefsData(
                            LanguageConstants.BTN_DL_SERV_NEXT, MultiServiceConstants.Next
                    )
                } else {
                    binding.idNextService.text = langSession.getPrefsData(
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

        var requestValue = ArrayList<Int>()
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

        var requestValue = ArrayList<String>()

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