package com.nic.mparivahan.dlservices.ui.idp

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.Window
import android.view.WindowMetrics
import android.widget.AdapterView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitFormVM
import com.nic.mparivahan.CheckFormOne.SubmitFormOne.Other.SubmitInterface
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.idpDl
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligVM
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FromEligCheck
import com.nic.mparivahan.DLServicesAuth.View.DlServiceDetailsActivity
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.Adapters.StepsAdapter
import com.nic.mparivahan.DlCombineServices.CombineRepo
import com.nic.mparivahan.DlCombineServices.CombineServFactory
import com.nic.mparivahan.DlCombineServices.CombineServiceInterface
import com.nic.mparivahan.DlCombineServices.CombineViewModel
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityIssueInternationalPermitBinding
import com.nic.mparivahan.dlservices.AppCatAdapter
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.DlLog.DlLogCapture
import com.nic.mparivahan.dlservices.data.model.AppCatPojo
import com.nic.mparivahan.dlservices.data.model.idp.*
import com.nic.mparivahan.dlservices.ui.acknow.DLServiceAcknowlegementActivity
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.StringPickerDialog
import org.json.JSONArray
import java.util.*

class DLIdpActivity : BaseActivity(), CovAdapter.OnCheckBoxListner {

    private lateinit var mBinding: ActivityIssueInternationalPermitBinding
    private lateinit var viewModel: DLIdpVM
    lateinit var sarthiSession: SarthiSession

    lateinit var dlDetails: DldetobjX
    var dlNo: String? = null
    var dob: String? = null
    var mobile_no: String? = null
    var whatServiceRequired: HashMap<String?, String?> = HashMap()

    private var lastEndorseRTOCode: String? = ""
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseStateCode: String = ""

    private var mAllNationalList: ArrayList<GetNationsCodeItem?>? = arrayListOf()
    private var mValidNationalList: ArrayList<GetNationsCodeItem?>? = arrayListOf()
    private var mRestrictedNationalList: ArrayList<GetNationsCodeItem?>? = arrayListOf()
    private var mCovList: List<IdpcovgradesItem?>? = null

    val listsName: ArrayList<String> = ArrayList()
    val listCode: ArrayList<String> = ArrayList()
    val alllistName: ArrayList<String> = ArrayList()
    val alllistCode: ArrayList<String> = ArrayList()
    val restrictList: ArrayList<String> = ArrayList()

    private var brithCountryCd: String = ""
    private var selectedCountryCd: String = ""
    private var covsCd = ArrayList<String>()

    private var idpAppliedFromCd: String = ""

    private var mNatVisaIssbleForNatCode: String = ""

    var date: DatePickerDialog.OnDateSetListener? = null
    var myCalendar = Calendar.getInstance()
    var appliedIdpFromIndianEmb = ""

    var anyDisqualified = MultiServiceConstants.N
    var purCode: String = MultiServiceConstants.ZERO
    var anyBarred = MultiServiceConstants.N
    lateinit var mSessionmanger: UserSessionManager

    var selectedCov: BooleanArray? = null
    var covList = java.util.ArrayList<String>()
    lateinit var covCustomArray: Array<String?>

    var bioRecGenesis: String? = null
    var allowAddrChangeAtDlservReqst: String? = null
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

    var mIdpcovgradesItem: ArrayList<IdpcovgradesItem?>? = null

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
    lateinit var listHeaderSteps: java.util.ArrayList<String>
    var COA: Boolean = false
    var widthPixels: Int = 0
    var serialNo: Int = 0
    private lateinit var mCombineViewModel: CombineViewModel
    lateinit var mCombineServiceInterface: CombineServiceInterface

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding =
                DataBindingUtil.setContentView(this, R.layout.activity_issue_international_permit)

        sarthiSession = SarthiSession(this)
        langSession = LanguageKeySession(this)

        idpDl(this, mBinding)
        mSessionmanger = UserSessionManager(this)

        if (sarthiSession.getIdpValue() == MultiServiceConstants.true_flag) {
            mBinding.formIndianEmbassyLayout.visibility = View.VISIBLE
        } else {
            mBinding.formIndianEmbassyLayout.visibility = View.GONE
        }

        initView()
        initViewModel()
        listener()

        // Multi Service Changes

        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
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
                if(sarthiSession.getCode() == MultiServiceConstants.NFZ){
                    intent.putExtra(MultiServiceConstants.multiList, multiListName)
                }

                startActivity(intent)

            } catch (e: Exception) {
            }
        }

        // Multi Service Changes
        mBinding.multiHead.serviceLabel.setOnClickListener {

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                try{
                    if (listHeaderSteps.size > 1) {
                        val d = Dialog(this)
                        d.setContentView(R.layout.layout_multi)
                        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


                        val service_label_cross = d.findViewById(R.id.service_label_cross) as ImageView
                        val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
                        val service_label_list = d.findViewById(R.id.service_label_list) as TextView
                        val service_label_list_serial =
                                d.findViewById(R.id.service_label_list_serial) as TextView

                        val dl_services = d.findViewById(R.id.dl_services) as TextView

                        pop_up_close.text = langSession.getPrefsData(
                                LanguageConstants.BTN_OK, "OK")

                        dl_services.text = langSession.getPrefsData(
                                LanguageConstants.TITLE_DL_SERVICES, MultiServiceConstants.Driving_Licence_Services)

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
                }catch(e : Exception){}

            }
        }

        mBinding.txtViewDetails.paintFlags =  mBinding.txtViewDetails.paintFlags or Paint.UNDERLINE_TEXT_FLAG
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

        appCategoryFun()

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

        // Multi Service Changes
        if (Contstant.Nexgendebug) {
            mBinding.mHeader.llLl.visibility = View.GONE
            mBinding.multiHead.mvvmHeaderInner.visibility = View.VISIBLE
            mBinding.txtViewDetails.visibility = View.GONE
            mBinding.dlNoTxt.visibility = View.GONE
            mBinding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
            mBinding.multiHead.serviceLabelDl.paintFlags =     mBinding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        } else {
            mBinding.multiHead.mvvmHeaderInner.visibility = View.GONE
            mBinding.mHeader.serviceLabel.text = sarthiSession.getName()
            mBinding.txtViewDetails.visibility = View.VISIBLE
            mBinding.dlNoTxt.visibility = View.VISIBLE
        }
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
            if(sarthiSession.getAppCatValue().trim() == mAppCatPojo[counter].appCode.trim()){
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
            if(appCategory.equals(MultiServiceConstants.ZERO)){
                mBinding.spnAppCat.setEnabled(true)
            }else{
                mBinding.spnAppCat.setEnabled(false)
            }
        }
    }

    private fun initView() {

        if (intent != null) {

            try {
                bioRecGenesis = intent.getStringExtra(MultiServiceConstants.bioRecGenesis).toString()
                allowAddrChangeAtDlservReqst =  intent.getStringExtra(MultiServiceConstants.allowAddrChangeAtDlservReqst).toString()

                state_value = intent.getStringExtra(MultiServiceConstants.state_value) as String

                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
                mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                lastEndorseRTOCode = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTOCode) as String
                whatServiceRequired =  intent.getSerializableExtra(MultiServiceConstants.whatServiceRequired) as HashMap<String?, String?>
                lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
                lastEndorseState = intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
                lastEndorseStateCode = intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String
                purCode = intent.getStringExtra(MultiServiceConstants.purCode) as String

                whatServiceRequired =  intent.getSerializableExtra(MultiServiceConstants.whatServiceRequired) as HashMap<String?, String?>

                mBinding.dlNoTxt.text = langSession.getPrefsData(LanguageConstants.DL_NO,MultiServiceConstants.dlno) + " " + dlNo
                //mBinding.dlNoTxt.setPaintFlags(mBinding.dlNoTxt.getPaintFlags() or Paint.UNDERLINE_TEXT_FLAG)

                if (dlDetails.bioImgObj?.biPhoto == null) {
                    mBinding.roundCardView.visibility = View.GONE
                    mBinding.iconImage.visibility = View.VISIBLE
                } else {
                    mBinding.roundCardView.visibility = View.VISIBLE
                    mBinding.iconImage.visibility = View.GONE
                    mBinding.ivReportTrafficViolationIcon.setImageBitmap(
                            Utility.decodeBase64Bitmap(
                                    dlDetails.bioImgObj.biPhoto
                            )
                    )
                }

                if(lastEndorseRto.isNullOrEmpty()){
                    mBinding.idRto.text = MultiServiceConstants.dlno
                }else{
                    mBinding.idRto.text = lastEndorseRto
                }


            } catch (e: Exception) {

            }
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


        // Multi Service Changes
        mBinding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
        mBinding.multiHead.serviceLabelDl.paintFlags = mBinding.multiHead.serviceLabelDl.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG

        if(sarthiSession.getCode() == MultiServiceConstants.NFZ){


            serialNo = intent.getIntExtra(MultiServiceConstants.serialNo, 0)
            multiListName = intent.getSerializableExtra(MultiServiceConstants.multiList) as ArrayList<String>
            listHeaderSteps =   intent.getSerializableExtra(MultiServiceConstants.listHeaderSteps) as ArrayList<String>

            COA = intent.getSerializableExtra(MultiServiceConstants.COA) as Boolean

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

            }else {
                widthPixels = resources.displayMetrics.widthPixels
                //Log.d("Width 1", widthPixels.toString())
            }

            if (listHeaderSteps.size > 1) {
                mBinding.multiSteps.layoutManager = LinearLayoutManager(
                        this, LinearLayoutManager.HORIZONTAL,
                        false
                )

                val adapter = StepsAdapter(
                        listHeaderSteps,
                        this@DLIdpActivity,
                        serialNo,
                        widthPixels,
                        langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                                MultiServiceConstants.DL_REPLACEMENT_NEW
                        )!!
                )
                mBinding.multiSteps.adapter = adapter
            }

            if (listHeaderSteps.size == 1) {
                mBinding.multiHead.serviceLabel.text = listHeaderSteps[0]
                mBinding.multiHead.plusIcons.visibility = View.GONE
            } else {
                mBinding.multiHead.serviceLabel.text =  langSession.getPrefsData(
                        LanguageConstants.dl_services,
                        getString(R.string.dl_services)
                )!!

                mBinding.multiHead.plusIcons.visibility = View.GONE
                mBinding.multiHead.serviceLabel.paintFlags =
                        mBinding.multiHead.serviceLabel.paintFlags or
                                Paint.UNDERLINE_TEXT_FLAG
            }


            if(serialNo == multiListName.size){
                mBinding.idSubmit.text = langSession.getPrefsData(
                        LanguageConstants.VAHAN_BTN_SUBMIT, MultiServiceConstants.Submit)
            }else{
                mBinding.idSubmit.text = langSession.getPrefsData(
                        LanguageConstants.BTN_DL_SERV_NEXT, MultiServiceConstants.Next)
            }
        }else{
            mBinding.multiHead.serviceLabel.text =  langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_INTERN_DL_PERM,
                    MultiServiceConstants.DL_IDP_NEW
            )
        }


    }

    private fun initViewModel() {
        viewModel = ViewModelProvider(this).get(DLIdpVM::class.java)

        //initial call
        viewModel.getNationsToApplyFor()
        viewModel.getNationsToApplyFor.observe(this) {
            try {
                if (it.statusCode.equals(MultiServiceConstants.DZ)) {

                    var mList: List<GetNationsCodeItem> = it.nationsMaster as List<GetNationsCodeItem>
                    Collections.sort(mList)
                    prepareNationList(mList)
                } else {
                    pop_up_msg(
                            this,
                            langSession.getPrefsData(
                                    LanguageConstants.NO_DETAILS,
                                    getString(R.string.no_Details_are_avail)
                            )
                    )
                }

            } catch (e: Exception) {
                pop_up_msg(
                        this,
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.no_Details_are_avail)
                        )
                )
            }
        }

        viewModel.getIdpCovGrades()
        viewModel.getIdpCovGrades()
        viewModel.getIdpCovGrades.observe(this) {
            try {
                if (it.statusCode.equals(MultiServiceConstants.DZ)) {
                    /*
                                        mCovList = it.idpcovgrades
                                        val sz = mCovList?.size

                                        covCustomArray = arrayOfNulls(sz!!)

                                        mCovList?.forEachIndexed { index, idpcovgradesItem ->
                                            covCustomArray.set(index, idpcovgradesItem?.idpcovgrdDesc.toString())
                                        }

                                        selectedCov = BooleanArray(covCustomArray.size)
                    */
                    mIdpcovgradesItem = it.idpcovgrades as ArrayList<IdpcovgradesItem?>?
                } else {
                    showSnackBarQuick(it.statusDesc, mBinding.root)
                }
            } catch (e: Exception) {
                pop_up_msg(
                        this,
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )
                )
            }
        }
        /*
                Do not delete this code
                only comment because mNatVisaIssbleForNatCode is not using
                viewModel.getNatVisaIssbleForNatCodeRepository.observe(this, {
                    try {
                        if (it.statusCode.equals("00")) {
                            val nationData = it.nationsMaster?.get(0)
                            if (nationData?.nationCode.equals("Y", true)) {
                                mNatVisaIssbleForNatCode = "Yes"
                            } else {
                                mNatVisaIssbleForNatCode = "No"
                            }
                        } else {
                            showSnackBarQuick(it.statusDesc, mBinding.root)
                        }
                    } catch (e: Exception) {
                        pop_up_msg(this, getString(R.string.service_unavable_please_try))

                    }
                })
        */

        //submit result:
        viewModel.getAckDetForGivenDLNumber.observe(this) {
            try {
                mBinding.idSubmit.setInProgress(false)
                if (it.dlSubmitresult?.statusCode.equals("00")) {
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
                                        mobile_no!!,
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
                                    mobile_no,
                                    lastEndorseRto,
                                    lastEndorseState,
                                    lastEndorseStateCode,
                                    multiListName
                            )

                        }
                    }

                } else if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.ZERO_ONE)) {
                    pop_up_msg(this, MultiServiceConstants.proper_data)
                    mBinding.idSubmit.setInProgress(false)
                } else {
                    mBinding.idSubmit.setInProgress(false)
                    showSnackBarQuick(it.dlSubmitresult?.statusDesc, mBinding.root)
                }
            } catch (e: Exception) {
                mBinding.idSubmit.setInProgress(false)
                pop_up_msg(
                        this, langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_SIGNUP,
                        getString(R.string.unable_to_get_details)
                )
                )
            }
        }

        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.mHeader.llHome.setOnClickListener {
//            val intent = Intent(this, DashBoard::class.java)
//            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
//            startActivity(intent)
//            finish()

        }

    }

    private fun prepareNationList(nationsMaster: List<GetNationsCodeItem?>?) {

//      nationsMaster?.let { mAllNationalList?.addAll(it) }
        if(nationsMaster!!.isNotEmpty() && nationsMaster!!.size > 0){
            for(item in nationsMaster?.indices!!)
            {
                try{
                    alllistName.add(nationsMaster[item]!!.nationName!!)
                    alllistCode.add(nationsMaster[item]!!.nationCode!!)

                    if(nationsMaster[item]!!.natIdpIssuable.equals("Y")){
                        listsName.add(nationsMaster[item]!!.nationName!!)
                        listCode.add(nationsMaster[item]!!.nationCode!!)
                    }else{
                        restrictList.add(nationsMaster[item]!!.nationName!!)
                    }
                }catch (e : Exception){}
            }
        }

//        Collections.sort(restrictList)

//        nationsMaster?.forEach {
//            mValidNationalList?.add(it)
//            if (it?.natIdpIssuable.equals("Y")) {
//                mValidNationalList?.add(it)
//            } else if (it?.natIdpIssuable.equals("N")) {
//                mRestrictedNationalList?.add(it)
//            }
//        }
    }

    private fun listener() {
        mBinding.reset.setOnClickListener {
            mBinding.data = true
            mBinding.executePendingBindings()
        }
        mBinding.idIidpBirthCountry.setOnClickListener {
            openNationPicker(1) //1 for choose birth country
        }

        mBinding.idIidpVisaCountry.setOnClickListener {
            openValidNationPicker()
        }

        mBinding.idIidpAppliedForm.setOnClickListener {
            openNationPicker(2) //2 for choose cov country
        }
        mBinding.idIidpCovGrades.setOnClickListener {
            //openCovPicker()
            cov_dialog(mIdpcovgradesItem)
        }
        mBinding.idIidpRestricteCountry.setOnClickListener {
            openRestrictNationPicker()
        }

        mBinding.iidpYesNoType.setOnCheckedChangeListener { group, checkedId ->
            when (checkedId) {
                R.id.iidp_yes -> {
                    anyDisqualified = MultiServiceConstants.Y
                    haveYouDisqualifyIfAny(true)
                }
                R.id.iidp_no -> {
                    anyDisqualified = MultiServiceConstants.N
                    haveYouDisqualifyIfAny(false)
                }
            }
        }
        mBinding.iidpYesNoTypeSecond.setOnCheckedChangeListener { group, checkedId ->
            when (checkedId) {
                R.id.iidp_yes_second -> {
                    anyBarred = MultiServiceConstants.Y
                    haveYouBarredIfAny(true)
                }
                R.id.iidp_no_second -> {
                    anyBarred = MultiServiceConstants.N
                    haveYouBarredIfAny(false)
                }
            }
        }

        mBinding.possportValidDate.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                    this,
                    { view, year, monthOfYear, dayOfMonth ->
                        mBinding.possportValidDate.setText(dayOfMonth.toString() + "-" + (monthOfYear + 1) + "-" + year)
                    },
                    myCalendar.get(Calendar.YEAR),
                    myCalendar.get(Calendar.MONTH),
                    myCalendar.get(Calendar.DAY_OF_MONTH)
            )
            datePickerDialog.datePicker.minDate = System.currentTimeMillis()
            datePickerDialog.show()
        }

        mBinding.idIndEmbassyDateOfVerification.isFocusable = false

        mBinding.idIndEmbassyDateOfVerification.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                    this,
                    { view, year, monthOfYear, dayOfMonth ->
                        mBinding.idIndEmbassyDateOfVerification.setText(dayOfMonth.toString() + "-" + (monthOfYear + 1) + "-" + year)
                    },
                    myCalendar.get(Calendar.YEAR),
                    myCalendar.get(Calendar.MONTH),
                    myCalendar.get(Calendar.DAY_OF_MONTH)
            )
            datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
            datePickerDialog.show()
        }



        mBinding.visaValidateDate.setOnClickListener {
            val datePickerDialog = DatePickerDialog(
                    this,
                    { view, year, monthOfYear, dayOfMonth ->
                        mBinding.visaValidateDate.setText(dayOfMonth.toString() + "-" + (monthOfYear + 1) + "-" + year)
                    },
                    myCalendar.get(Calendar.YEAR),
                    myCalendar.get(Calendar.MONTH),
                    myCalendar.get(Calendar.DAY_OF_MONTH)
            )
            datePickerDialog.datePicker.minDate = System.currentTimeMillis()
            datePickerDialog.show()
        }
        mBinding.idSubmit.setOnClickListener {
            if (isValideForm()) {
                pop_up_confirm(this, langSession.getPrefsData(LanguageConstants.LABEL_WANT_TO_PROCEED,
                        getString(R.string.are_you_want_to_proceed)))
            }
        }

        /*        mBinding.formIndianEmbassy.setOnCheckedChangeListener { buttonView, isChecked ->
                    if (isChecked) {
                        mBinding.formIndianEmbassyLayout.visibility = View.VISIBLE
                    } else {
                        mBinding.formIndianEmbassyLayout.visibility = View.GONE
                    }
                }*/
    }

    private fun prepareRequestObjStaging(): IdpSubmitRequestStaging {

        var selectService = selectDLlist(MultiServiceConstants.IDP_DATA)
        val covs = JSONArray()

        var covsArrayList = ArrayList<String>()
        getCovsIdList()
        covsCd.forEach {
            //    covs.put(it)
            covsArrayList.add(it)
        }

        return IdpSubmitRequestStaging(
                dlNo.toString().trim(),
                dob.toString(),
                lastEndorseRTOCode.toString().trim(),
                selectService,
                brithCountryCd,
                selectedCountryCd,

                mBinding.passportEt.text.toString(),
                mBinding.possportValidDate.text.toString(),
                mBinding.visaEt.text.toString(),
                mBinding.visaValidateDate.text.toString(),
                covsArrayList,
                selectedCountryCd,
                anyBarred,
                mBinding.idIidpBarred.text.toString(),
                anyDisqualified,
                mBinding.idDisqualifyEt.text.toString(),

                mBinding.idIndEmbassyAddress1.text.toString(),
                mBinding.idIndEmbassyAddress2.text.toString(),
                mBinding.idIndEmbassyAddress3.text.toString(),
                mBinding.idIndEmbassyPincode.text.toString(),
                mBinding.idIndEmbassyMobile.text.toString(),
                mBinding.idIndEmbassyEmail.text.toString(),
                appliedIdpFromIndianEmb,
                mBinding.idIndianEmbassyName.text.toString(),
                mBinding.idIndianEmbassyPlace.text.toString(),
                mBinding.idIndEmbassyDateOfVerification.text.toString(),
                mBinding.idIndEmbassyEndoNum.text.toString(),
                idpAppliedFromCd,
                MultiServiceConstants.sakalaHR,
                MultiServiceConstants.abc_DATA,
                MultiServiceConstants.IDP_IP,
                MultiServiceConstants.SarathiMobileService,
                mobile_no!!,
                sarthiSession.getKycId(),
                sarthiSession.getKycOpted(),
                sarthiSession.getKycGen(),
                sarthiSession.getKycPh()
        )
    }

    private fun prepareRequestObj(): IdpSubmitRequest {

        var selectService = selectDLlist(MultiServiceConstants.IDP_DATA)
        val covs = JSONArray()

        var covsArrayList = ArrayList<String>()
        getCovsIdList()
        covsCd.forEach {
            //    covs.put(it)
            covsArrayList.add(it)
        }

        return IdpSubmitRequest(
                dlNo.toString().trim(),
                dob.toString(),
                lastEndorseRTOCode.toString().trim(),
                selectService,
                brithCountryCd,
                selectedCountryCd,
                mBinding.passportEt.text.toString(),
                mBinding.possportValidDate.text.toString(),
                mBinding.visaEt.text.toString(),
                mBinding.visaValidateDate.text.toString(),
                covsArrayList,
                selectedCountryCd,
                anyBarred,
                mBinding.idIidpBarred.text.toString(),
                anyDisqualified,
                mBinding.idDisqualifyEt.text.toString(),

                mBinding.idIndEmbassyAddress1.text.toString(),
                mBinding.idIndEmbassyAddress2.text.toString(),
                mBinding.idIndEmbassyAddress3.text.toString(),
                mBinding.idIndEmbassyPincode.text.toString(),
                mBinding.idIndEmbassyMobile.text.toString(),
                mBinding.idIndEmbassyEmail.text.toString(),
                appliedIdpFromIndianEmb,
                mBinding.idIndianEmbassyName.text.toString(),
                mBinding.idIndianEmbassyPlace.text.toString(),
                mBinding.idIndEmbassyDateOfVerification.text.toString(),
                mBinding.idIndEmbassyEndoNum.text.toString(),
                idpAppliedFromCd,
                MultiServiceConstants.sakalaHR,
                MultiServiceConstants.abc_DATA,
                MultiServiceConstants.IDP_IP,
                MultiServiceConstants.SarathiMobileService,
                mobile_no!!,
                MultiServiceConstants.NA,
                MultiServiceConstants.N,
                MultiServiceConstants.NA,
                MultiServiceConstants.NA
        )
    }

    private fun prepareRequestObjGen(): IdpGenSubmit {

        var selectService = selectDLlist(MultiServiceConstants.IDP_DATA)
        val covs = JSONArray()

        var covsArrayList = ArrayList<String>()
        getCovsIdList()
        covsCd.forEach {
            //    covs.put(it)
            covsArrayList.add(it)
        }

        return IdpGenSubmit(
                dlNo.toString().trim(),
                dob.toString(),
                lastEndorseRTOCode.toString().trim(),
                selectService,
                brithCountryCd,
                selectedCountryCd,

                mBinding.passportEt.text.toString(),
                mBinding.possportValidDate.text.toString(),
                mBinding.visaEt.text.toString(),
                mBinding.visaValidateDate.text.toString(),
                covsArrayList,
                selectedCountryCd,
                anyBarred,
                mBinding.idIidpBarred.text.toString(),
                anyDisqualified,
                mBinding.idDisqualifyEt.text.toString(),

                mBinding.idIndEmbassyAddress1.text.toString(),
                mBinding.idIndEmbassyAddress2.text.toString(),
                mBinding.idIndEmbassyAddress3.text.toString(),
                mBinding.idIndEmbassyPincode.text.toString(),
                mBinding.idIndEmbassyMobile.text.toString(),
                mBinding.idIndEmbassyEmail.text.toString(),
                appliedIdpFromIndianEmb,
                mBinding.idIndianEmbassyName.text.toString(),
                mBinding.idIndianEmbassyPlace.text.toString(),
                mBinding.idIndEmbassyDateOfVerification.text.toString(),
                mBinding.idIndEmbassyEndoNum.text.toString(),
                idpAppliedFromCd,
                MultiServiceConstants.sakalaHR,
                MultiServiceConstants.abc_DATA,
                MultiServiceConstants.IDP_IP,
                MultiServiceConstants.SarathiMobileService,
                presHouseNo!!,
                presStreet!!,
                presLocation!!,
                presVillageOrTown!!,
                presSubDistrict!!,
                presDistrict!!,
                presState!!,
                presPincode!!,
                perHouseNo!!,
                perStreet!!,
                perLocation!!,
                permVillageOrTown!!,
                perSubDistrict!!,
                perDistrict!!,
                perState!!,
                perPinCode!!,
                mobile_no!!,
                MultiServiceConstants.NA,
                MultiServiceConstants.N,
                MultiServiceConstants.NA,
                MultiServiceConstants.NA
        )
    }

    private fun prepareRequestObjGenStaging(): IdpGenSubmitStaging {

        var selectService = selectDLlist(MultiServiceConstants.IDP_DATA)
        val covs = JSONArray()

        var covsArrayList = ArrayList<String>()
        getCovsIdList()
        covsCd.forEach {
            //    covs.put(it)
            covsArrayList.add(it)
        }

        return IdpGenSubmitStaging(
                dlNo.toString().trim(),
                dob.toString(),
                lastEndorseRTOCode.toString().trim(),
                selectService,
                brithCountryCd,
                selectedCountryCd,

                mBinding.passportEt.text.toString(),
                mBinding.possportValidDate.text.toString(),
                mBinding.visaEt.text.toString(),
                mBinding.visaValidateDate.text.toString(),
                covsArrayList,
                selectedCountryCd,
                anyBarred,
                mBinding.idIidpBarred.text.toString(),
                anyDisqualified,
                mBinding.idDisqualifyEt.text.toString(),

                mBinding.idIndEmbassyAddress1.text.toString(),
                mBinding.idIndEmbassyAddress2.text.toString(),
                mBinding.idIndEmbassyAddress3.text.toString(),
                mBinding.idIndEmbassyPincode.text.toString(),
                mBinding.idIndEmbassyMobile.text.toString(),
                mBinding.idIndEmbassyEmail.text.toString(),
                appliedIdpFromIndianEmb,
                mBinding.idIndianEmbassyName.text.toString(),
                mBinding.idIndianEmbassyPlace.text.toString(),
                mBinding.idIndEmbassyDateOfVerification.text.toString(),
                mBinding.idIndEmbassyEndoNum.text.toString(),
                idpAppliedFromCd,
                MultiServiceConstants.sakalaHR,
                MultiServiceConstants.abc_DATA,
                MultiServiceConstants.IDP_IP,
                MultiServiceConstants.SarathiMobileService,
                presHouseNo!!,
                presStreet!!,
                presLocation!!,
                presVillageOrTown!!,
                presSubDistrict!!,
                presDistrict!!,
                presState!!,
                presPincode!!,
                perHouseNo!!,
                perStreet!!,
                perLocation!!,
                permVillageOrTown!!,
                perSubDistrict!!,
                perDistrict!!,
                perState!!,
                perPinCode!!,
                mobile_no!!,
                sarthiSession.getKycId(),
                sarthiSession.getKycOpted(),
                sarthiSession.getKycGen(),
                sarthiSession.getKycPh()
        )
    }

    /*
        private fun prepareRequestObj(): IdpSubmitRequest {

            val selectService = JSONObject()
            selectService.put("525", "Issue International Driving Permit")

            val covs = JSONArray()
            getCovsIdList()

            covsCd.forEach {
                covs.put(it)
            }

            return IdpSubmitRequest(
                dlNo.toString().trim(),
                dob.toString(),
                lastEndorseRTOCode.toString().trim(),
                selectService,
                brithCountryCd,
                selectedCountryCd,

                mBinding.passportEt.text.toString(),
                mBinding.possportValidDate.text.toString(),
                mBinding.visaEt.text.toString(),
                mBinding.visaValidateDate.text.toString(),
                covs,
                selectedCountryCd,
                anyBarred,
                */
    /*mBinding.idIidpBarred.text.toString(),*//*
"Reason",
            */
    /*anyDisqualified,*//*
"Reason2",
            //mBinding.idDisqualifyEt.text.toString(),

            mBinding.idIndEmbassyAddress1.text.toString(),
            mBinding.idIndEmbassyAddress2.text.toString(),
            mBinding.idIndEmbassyAddress3.text.toString(),

            mBinding.idIndEmbassyPincode.text.toString(),
            mBinding.idIndEmbassyMobile.text.toString(),
            mBinding.idIndEmbassyEmail.text.toString(),
            //appliedIdpFromIndianEmb,
            mBinding.idIndianEmbassyName.text.toString(),
            mBinding.idIndianEmbassyPlace.text.toString(),
            mBinding.idIndEmbassyDateOfVerification.text.toString(),
            mBinding.idIndEmbassyEndoNum.text.toString(),
            idpAppliedFromCd,
            "sakalaHR",
            "975867c068a4e3e043058b5aaeebbeb5",
            "10.248.213.244",
            "SarathiMobileService"
        )
    }
*/

    private fun getCovsIdList() {
        mCovList?.forEach {
            if (covList.contains(it?.idpcovgrdDesc)) {
                covsCd.add("" + it?.idpCovgrdCd.toString().trim())
            }
        }
    }


    private fun isValideForm(): Boolean {

        if(appCategory.equals(MultiServiceConstants.ZERO)){
            showSnackBarQuick(langSession.getPrefsData(LanguageConstants.LABEL_APP_CATEGORY,
                    getString(R.string.sel_app_category)), mBinding.root)
            return false
        }else if (mBinding.idpBirthPlace.text.isEmpty()) {
            showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_ENTER_BIRTH_PLAC,
                    getString(R.string.enter_birth_place)), mBinding.root)
            return false
        } else if (mBinding.idIidpBirthCountry.text.isEmpty()) {
            showSnackBarQuick(langSession.getPrefsData(LanguageConstants.BIRTH_COUNTRY,
                    getString(R.string.sel_birth_con)), mBinding.root)
            return false
        } else if (mBinding.passportEt.text.isEmpty()) {
            showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_ENTER_PASS_NO,
                    getString(R.string.enter_passport)), mBinding.root)
            return false
        } else if (mBinding.possportValidDate.text.isEmpty()) {
            showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_SELC_PASS_VALID,
                    getString(R.string.enter_passport_val)), mBinding.root)
            return false
        }

        /*        else if (mBinding.visaEt.text.isEmpty()) {
                    showSnackBarQuick("Enter your Visa No.", mBinding.root)
                    return false
                } else if (mBinding.visaValidateDate.text.isEmpty()) {
                    showSnackBarQuick("Enter your Visa Validity", mBinding.root)
                    return false

                }*/
        else if (mBinding.idIidpVisaCountry.text.isEmpty()) {
            showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_SELC_COUNTRY,
                    getString(R.string.select_country)), mBinding.root)
            return false
        } else if (mBinding.idIidpCovGrades.text.isEmpty() ||
                mBinding.idIidpCovGrades.text.toString().trim().equals(MultiServiceConstants.Select_Cov, ignoreCase = true)
        ) {
            showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_SELC_COV_GRADE,
                    getString(R.string.select_cov_val)), mBinding.root)
            return false
        }

        if (sarthiSession.getIdpValue().equals(MultiServiceConstants.true_flag, ignoreCase = true)) {
            appliedIdpFromIndianEmb = MultiServiceConstants.Y
        } else {
            appliedIdpFromIndianEmb = MultiServiceConstants.N
        }

        if (appliedIdpFromIndianEmb.equals(MultiServiceConstants.Y, ignoreCase = true)) {

            if (mBinding.idIndianEmbassyName.text.isEmpty()) {
                showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_ENTER_IND_EMBAS_NAME,
                        getString(R.string.enter_indian_amb)), mBinding.root)
                return false
            } else if (mBinding.idIndianEmbassyPlace.text.isEmpty()) {
                showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_ENTER_EMBAS_PLACE,
                        getString(R.string.enter_indian_amb_place)), mBinding.root)
                return false
            } else if (mBinding.idIndEmbassyMobile.text.isEmpty()) {
                showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_ENTER_FORE_MOB_NO,
                        getString(R.string.enter_indian_amb_number)), mBinding.root)
                return false
            } else if (mBinding.idIndEmbassyEmail.text.isEmpty()) {
                showSnackBarQuick(langSession.getPrefsData(LanguageConstants.ENTER_EMAIL,
                        getString(R.string.enter_email)), mBinding.root)
                return false
            } else if (mBinding.idIndEmbassyDateOfVerification.text.isEmpty()) {
                showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_DATE_VERIF_EMBASS,
                        getString(R.string.enter_ver_date)), mBinding.root)
                return false
            } else if (mBinding.idIndEmbassyEndoNum.text.isEmpty()) {
                showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_EMBSY_ENDOR_NO,
                        getString(R.string.enter_ver_end)), mBinding.root)
                return false
            } else if (mBinding.idIidpAppliedForm.text.isEmpty()) {
                showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_IDP_APPLIED_FROM,
                        getString(R.string.applied_from)), mBinding.root)
                return false
            } else if (mBinding.idIndEmbassyAddress1.text.isEmpty()) {
                showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_ENTER_ADDR,
                        getString(R.string.enter_address)), mBinding.root)
                return false
            } else if (mBinding.idIndEmbassyPincode.text.isEmpty()) {
                showSnackBarQuick(langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_ENTER_PINCODE,
                        getString(R.string.enter_pincode)), mBinding.root)
                return false
            }
        }

        if (anyDisqualified.equals(MultiServiceConstants.Y) && mBinding.idDisqualifyEt.text.toString().isEmpty()) {
            showSnackBarQuick(langSession.getPrefsData(LanguageConstants.D_REASON,""), mBinding.root)
            return false
        }

        if (anyBarred.equals(MultiServiceConstants.Y) && mBinding.idIidpBarred.text.toString().isEmpty()) {
            showSnackBarQuick(langSession.getPrefsData(LanguageConstants.B_REASON,getString(R.string.barr_reason)), mBinding.root)
            return false
        }

        return true
    }

    private fun haveYouDisqualifyIfAny(isDisq: Boolean) {
        if (isDisq) {
            mBinding.idDisqualifyEt.visibility = View.VISIBLE
        } else {
            mBinding.idDisqualifyEt.visibility = View.GONE
            mBinding.idDisqualifyEt.setText("")
        }
    }

    private fun haveYouBarredIfAny(isBarred: Boolean) {
        if (isBarred) {
            mBinding.idIidpBarred.visibility = View.VISIBLE
        } else {
            mBinding.idIidpBarred.visibility = View.GONE
            mBinding.idIidpBarred.setText("")
        }
    }

    private fun openValidNationPicker() {
//        val reasons: ArrayList<String> = ArrayList()
//        mValidNationalList?.forEach { reasons.add(it?.nationName.toString()) }

        val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_Nation, listsName)
        stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.NationPicker)

        stringPickerDialog.setOnSelectedListener(object : StringPickerDialog.OnSelectedListener {
            override fun onSelect(`val`: String?, which: Int) {
                try{
//                  val code = mAllNationalList?.get(which)?.nationCode
                    val code = listCode.get(which)
                    mBinding.idIidpVisaCountry.setText(`val`)
                    selectedCountryCd = "" + code
                    Log.d("country for visa granted", "$`val`-$code")
                }catch (e : Exception){}
            }
        })
//               if (selectedCountryCd.isNotEmpty())
//               viewModel.getNatVisaIssbleForNatCode(selectedCountryCd)
    }

    private fun openNationPicker(forBirthOrChooseNation: Int) {
//      val reasons: ArrayList<String> = ArrayList()
//      mAllNationalList?.forEach { reasons.add(it?.nationName.toString()) }
        val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_Nation, alllistName)
        stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.NationPicker)

        stringPickerDialog.setOnSelectedListener(object : StringPickerDialog.OnSelectedListener {
            override fun onSelect(`val`: String?, which: Int) {
                try{
                    if (forBirthOrChooseNation == 1) {
//                      val code =  mValidNationalList?.get(which)?.nationCode
                        val code =  alllistCode.get(which)
                        mBinding.idIidpBirthCountry.setText(`val`)
                        brithCountryCd = "" + code
                        Log.d("country of birth", "$`val`-$code")
                    } else if (forBirthOrChooseNation == 2) {
//                      val code = mAllNationalList?.get(which)?.nationCode
                        val code =  alllistCode.get(which)
                        mBinding.idIidpAppliedForm.setText(`val`)
                        idpAppliedFromCd = "" + code
                    }
                }catch (e : Exception){}
            }
        })
    }

    private fun openRestrictNationPicker() {
//      val reasons: ArrayList<String> = ArrayList()
//      mRestrictedNationalList?.forEach { reasons.add(it?.nationName.toString()) }

        val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Restricted_Nation, restrictList)
        stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.RestrictedNationPicker)

        stringPickerDialog.setOnSelectedListener(object : StringPickerDialog.OnSelectedListener {
            override fun onSelect(`val`: String?, which: Int) {
            }
        })
    }

    private fun openCovPicker() {
        try {
            if (covCustomArray.isEmpty()) return

            val builder = AlertDialog.Builder(this)
            builder.setTitle(MultiServiceConstants.Select_Cov)
            builder.setCancelable(false)
            builder.setMultiChoiceItems(
                    covCustomArray,
                    selectedCov
            )
            { dialogInterface: DialogInterface?, i: Int, b: Boolean ->
                if (b) {
                    covCustomArray[i]?.let {
                        covList.add(it)
                    }
                } else {
                    covList.remove(covCustomArray[i])
                }
            }
            builder.setPositiveButton(MultiServiceConstants.OK) { dialogInterface: DialogInterface?, i: Int ->
                val sb = StringBuilder()
                for (j in covList) {
                    sb.append(j)
                    if (j != covList.get(covList.size - 1)) {
                        sb.append(",")
                    }
                }
                if (covList.size > 0) mBinding.idIidpCovGrades.setText(sb.toString()) else mBinding.idIidpCovGrades.setText(
                        "Select Cov"
                )
            }

            builder.setNeutralButton(MultiServiceConstants.Clear_All) { dialogInterface: DialogInterface?, i: Int ->
                selectedCov = BooleanArray(covCustomArray.size)
                covList.clear()
                mBinding.idIidpCovGrades.setText(MultiServiceConstants.Select_Cov)
            }
            builder.show()

        } catch (e: Exception) {

        }
    }

    private fun pop_up_confirm(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.confirmation_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_msg = d.findViewById(R.id.pop_up_msg) as TextView
        val pop_up_proceed = d.findViewById(R.id.pop_up_proceed) as TextView
        val pop_up_cancel = d.findViewById(R.id.pop_up_cancel) as TextView
        pop_up_msg.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,
                MultiServiceConstants.NextGen_Par)


        pop_up_proceed.text = langSession.getPrefsData(LanguageConstants.RADIO_DL_SERV_YES, MultiServiceConstants.Yes)
        pop_up_cancel.text = langSession.getPrefsData(LanguageConstants.RADIO_DL_SERV_NO, MultiServiceConstants.No)

        pop_up_cancel.setOnClickListener {
            d.dismiss()
        }

        pop_up_proceed.setOnClickListener {
            mBinding.idSubmit.setInProgress(true)
            if (bioRecGenesis.equals(MultiServiceConstants.S) && allowAddrChangeAtDlservReqst.equals(MultiServiceConstants.Y)) {

                if(sarthiSession.getKycOpted() == MultiServiceConstants.Y && Contstant.Nexgendebug){
                    val requestDataStaging = prepareRequestObjGenStaging()
                    viewModel.getAckDetForGivenDLNumberGenStaging(requestDataStaging)
                }else{
                    val requestData = prepareRequestObjGen()
                    viewModel.getAckDetForGivenDLNumberGen(requestData)
                }

            } else {
                if(sarthiSession.getKycOpted() == MultiServiceConstants.Y && Contstant.Nexgendebug){
                    val requestDataStaging = prepareRequestObjStaging()
                    viewModel.getAckDetForGivenDLNumberStaging(requestDataStaging)
                }else{
                    val requestData = prepareRequestObj()
                    viewModel.getAckDetForGivenDLNumber(requestData)
                }

            }
            d.dismiss()
        }
        d.show()
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK, MultiServiceConstants.OK
        )

        d.show()
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun cov_dialog(idpcovgradesItems: ArrayList<IdpcovgradesItem?>?) {
        try {
            val d = Dialog(this@DLIdpActivity)
            d.setContentView(R.layout.cov_dialog)
            d.window!!.setBackgroundDrawable(ColorDrawable(Color.WHITE))

            val covRecyclerView = d.findViewById(R.id.cov_recycler) as RecyclerView
            val cov_ok = d.findViewById(R.id.cov_ok) as TextView
            val cov_cancel = d.findViewById(R.id.cov_cancel) as TextView

            covRecyclerView.layoutManager = LinearLayoutManager(this@DLIdpActivity)
            covRecyclerView.adapter = null

            var adapter =
                    CovAdapter(mList = idpcovgradesItems, this@DLIdpActivity, this@DLIdpActivity)
            covRecyclerView.adapter = adapter

            cov_ok.setOnClickListener {
                d.dismiss()
                val sb = StringBuilder()
                for (j in covList) {
                    sb.append(j)
                    if (j != covList.get(covList.size - 1)) {
                        sb.append(",")
                    }
                }
                if (covList.size > 0) mBinding.idIidpCovGrades.setText(sb.toString()) else mBinding.idIidpCovGrades.setText(
                        MultiServiceConstants.Select_Cov
                )
            }

            cov_cancel.setOnClickListener {
                covList.clear()
                covsCd.clear()
                for (item in mIdpcovgradesItem!!.indices) {
                    if (mIdpcovgradesItem!![item]!!.status) {
                        mIdpcovgradesItem?.set(
                                item, IdpcovgradesItem(
                                mIdpcovgradesItem!![item]?.idpCovgrdCd,
                                mIdpcovgradesItem!![item]?.idpcovgrdDesc, false
                        )
                        )
                    }
                }
                mBinding.idIidpCovGrades.setText(MultiServiceConstants.Select_Cov)
                adapter.updata(mIdpcovgradesItem)
                d.dismiss()
                cov_dialog(mIdpcovgradesItem)

            }

            d.show()

        } catch (e: Exception) {
        }

    }

    override fun onCheckBoxSelected(position: Int, clickAble: Boolean) {
        try {
            if (covsCd.contains(mIdpcovgradesItem!![position]!!.idpCovgrdCd!!.trim())) {
                covsCd.remove(mIdpcovgradesItem!![position]!!.idpCovgrdCd!!.trim())
            } else {
                covsCd.add(mIdpcovgradesItem!![position]!!.idpCovgrdCd!!.trim())
            }

            if (covList.contains(mIdpcovgradesItem!![position]!!.idpcovgrdDesc!!.trim())) {
                covList.remove(mIdpcovgradesItem!![position]!!.idpcovgrdDesc!!.trim())
            } else {
                covList.add(mIdpcovgradesItem!![position]!!.idpcovgrdDesc!!.trim())
            }

        } catch (e: Exception) {
        }
    }

}