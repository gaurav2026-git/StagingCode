package com.nic.mparivahan.dlservices.ui.dlextract


import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.extractDl
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.View.DlServiceDetailsActivity
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityDlExtractBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.DlLog.DlLogCapture
import com.nic.mparivahan.dlservices.data.model.DlSubmitResult
import com.nic.mparivahan.dlservices.data.model.duplicatedl.ReasonsMasterItem
import com.nic.mparivahan.dlservices.ui.acknow.DLServiceAcknowlegementActivity
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.StringPickerDialog

class DLExtractActivity : BaseActivity() {

     private lateinit var mBinding: ActivityDlExtractBinding
    private lateinit var dlSuccessData: DlSubmitResult
    lateinit var dlDetails: DldetobjX

    var dlNo: String? = null
    var dob: String? = null
    var mobile_no: String? = null
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseStateCode: String = ""
    var purCode: String = MultiServiceConstants.ZERO

    var whatServiceRequired: java.util.HashMap<String?, String?> = java.util.HashMap()
    private var lastEndorseRTOCode: String? = ""

    private lateinit var viewModel: DlExtractVM
    private var mReasonList: List<ReasonsMasterItem?>? = null

    private var willingToRelocate: String? = MultiServiceConstants.N
    lateinit var sarthiSession: SarthiSession

    lateinit var mSessionmanger: UserSessionManager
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

    // Multi Service Changes
    lateinit var multiListName: java.util.ArrayList<String>

    lateinit var langSession: LanguageKeySession

    lateinit var eKYCId: String
    lateinit var eKYCOpted: String
    lateinit var eKYCGender: String
    lateinit var eKYCPhoto: String


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_dl_extract)

        sarthiSession = SarthiSession(this)
        mSessionmanger = UserSessionManager(this)
        langSession = LanguageKeySession(this)

        extractDl(this, mBinding)
        initView()
        initViewModel()
        listener()

        // Multi Service Changes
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

                startActivity(intent)

            } catch (e: Exception) {

            }
        }

        // Multi Service Changes
        mBinding.multiHead.serviceLabel.setOnClickListener {
            // No need because DL Extract always come alone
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

            mBinding.multiHead.serviceLabel.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_DL_EXTRACT,
                    MultiServiceConstants.DL_EXTRACT_NEW
            )
        } else {
            // mBinding.mHeader.headerFile.visibility = View.VISIBLE
            mBinding.multiHead.mvvmHeaderInner.visibility = View.GONE
            mBinding.mHeader.serviceLabel.text = sarthiSession.getName()
            mBinding.txtViewDetails.visibility = View.VISIBLE
            mBinding.dlNoTxt.visibility = View.VISIBLE
        }

    }

    private fun initView() {
        if (intent != null) {

            try {
                bioRecGenesis = intent.getStringExtra(MultiServiceConstants.bioRecGenesis).toString()
                allowAddrChangeAtDlservReqst =
                        intent.getStringExtra(MultiServiceConstants.allowAddrChangeAtDlservReqst).toString()

                //Log.d("values", "$bioRecGenesis-$allowAddrChangeAtDlservReqst")

                state_value = intent.getStringExtra(MultiServiceConstants.state_value) as String

                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
                lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
                lastEndorseState = intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
                lastEndorseStateCode = intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String
                lastEndorseRTOCode = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTOCode) as String
                mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                purCode = intent.getStringExtra(MultiServiceConstants.purCode) as String
                whatServiceRequired =  intent.getSerializableExtra(MultiServiceConstants.whatServiceRequired) as HashMap<String?, String?>

                mBinding.dlNoTxt.text = langSession.getPrefsData(LanguageConstants.DL_NO, MultiServiceConstants.dlno) + " " + dlNo

//                eKYCId = intent.getStringExtra("eKYCId") as String
//                eKYCOpted = intent.getStringExtra("eKYCOpted") as String
//                eKYCGender = intent.getStringExtra("eKYCGender") as String
//                eKYCPhoto = intent.getStringExtra("eKYCapplicantPhoto") as String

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

                // Multi Service Changes
                // multiListName = intent.getSerializableExtra("multiList") as java.util.ArrayList<String>

            } catch (e: Exception) {
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )!!
                )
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
    }


    private fun initViewModel() {

        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }
        mBinding.mHeader.llHome.setOnClickListener {
//            val intent = Intent(this, DashBoard::class.java)
//            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
//            startActivity(intent)
//            finish()

        }

        viewModel = ViewModelProvider(this).get(DlExtractVM::class.java)
        if (CheckConnection.checkForInternet(this)) {
            viewModel.getReasonsTransWise()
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


        viewModel.getReasonsTransWise.observe(this) {
            try {
                //Log.d("reason_res", it.toString())
                if (it.statusCode.equals(MultiServiceConstants.DZ)) {
                    mReasonList = it.reasonsMaster
                } else {
                    Toast.makeText(
                            this@DLExtractActivity,
                            MultiServiceConstants.went_wrong,
                            Toast.LENGTH_LONG
                    ).show()

                    it.statusDesc?.let { it1 -> pop_up_msg(it1) }
                }
            } catch (e: Exception) {
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )!!
                )

            }
        }

        viewModel.mGetAckDetResponse.observe(this) {
            try {
                //Log.d("extract_res", it.toString())

                mBinding.idNextService.setInProgress(false)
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
                                        //Integer.valueOf(it1.applicationNo),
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
                                    mobile_no,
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
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)
                                )!!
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
                        )!!
                )

            }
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

    private fun listener() {
        mBinding.reset.setOnClickListener {
            try {
                mBinding.willingToDonate.isChecked = true
                mBinding.notWillingToDonate.isChecked = false

                mBinding.idExtractDl.text = null
                mBinding.idDupdlReason.text = null
                mBinding.idDupdlReason.contentDescription = null
                mBinding.extractReason.visibility = View.GONE

//                willingToRelocate = "Y"
//                mBinding.orgMobNumber.text = null
//                mBinding.orgMobNumber.visibility = View.VISIBLE

            } catch (e: Exception) {
            }
        }

        mBinding.willingToDonate.setOnClickListener {
            try {
                willingToRelocate = MultiServiceConstants.Y
                mBinding.notWillingToDonate.isChecked = false
                mBinding.willingToDonate.isChecked = true

                mBinding.orgMobNumber.text = null
                mBinding.orgMobNumber.visibility = View.VISIBLE

            } catch (e: Exception) {
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )!!
                )

            }
        }

        mBinding.notWillingToDonate.setOnClickListener {
            try {
                willingToRelocate = MultiServiceConstants.N
                mBinding.willingToDonate.isChecked = false
                mBinding.notWillingToDonate.isChecked = true

                mBinding.orgMobNumber.text = null
                mBinding.orgMobNumber.visibility = View.GONE

            } catch (e: Exception) {
                pop_up_msg(
                        langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                getString(R.string.unable_to_get_details)
                        )!!
                )

            }
        }

        mBinding.idDupdlReason.setOnClickListener {
            openReasonPicker()
        }

        mBinding.idNextService.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                try {
                    if (mBinding.idDupdlReason.text.isEmpty()) {

                        pop_up_msg(
                                langSession.getPrefsData(
                                        LanguageConstants.LABEL_SELECT_REASON,
                                        getString(R.string.sel_rsn)
                                )!!
                        )
                    } else {
                        if (mBinding.extractReason.visibility == View.VISIBLE) {
                            if (mBinding.idExtractDl.text.isEmpty()) {
                                pop_up_msg(
                                        langSession.getPrefsData(
                                                LanguageConstants.EDIT_DL_SERV_SEL_REASON,
                                                ""
                                        )!!
                                )
                            } else {
                                if (willingToRelocate == MultiServiceConstants.Y) {
                                    if (mBinding.orgMobNumber.text!!.isEmpty()) {
                                        pop_up_msg(
                                                langSession.getPrefsData(
                                                        LanguageConstants.LABEL_MB,
                                                        ""
                                                )!!
                                        )
                                    } else if (mBinding.orgMobNumber.text!!.length < 10) {
                                        pop_up_msg(
                                                langSession.getPrefsData(
                                                        LanguageConstants.LABEL_,
                                                        ""
                                                )!!
                                        )
                                    } else if (!UtilityUserAccout.isMobileValid(mBinding.orgMobNumber.text.toString())) {
                                        pop_up_msg(
                                                langSession.getPrefsData(
                                                        LanguageConstants.LABEL_,
                                                        ""
                                                )!!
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
                                    pop_up_confirm(
                                            langSession.getPrefsData(
                                                    LanguageConstants.LABEL_WANT_TO_PROCEED,
                                                    getString(R.string.are_you_want_to_proceed)
                                            )!!
                                    )
                                }
                            }
                        } else {
                            if (willingToRelocate == MultiServiceConstants.Y) {
                                if (mBinding.orgMobNumber.text!!.isEmpty()) {
                                    pop_up_msg(
                                            langSession.getPrefsData(
                                                    LanguageConstants.LABEL_MB,
                                                    ""
                                            )!!
                                    )
                                } else if (mBinding.orgMobNumber.text!!.length < 10) {
                                    pop_up_msg(
                                            langSession.getPrefsData(
                                                    LanguageConstants.LABEL_,
                                                    ""
                                            )!!
                                    )
                                } else if (!UtilityUserAccout.isMobileValid(mBinding.orgMobNumber.text.toString())) {
                                    pop_up_msg(
                                            langSession.getPrefsData(
                                                    LanguageConstants.LABEL_,
                                                    ""
                                            )!!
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
                                pop_up_confirm(
                                        langSession.getPrefsData(
                                                LanguageConstants.LABEL_WANT_TO_PROCEED,
                                                getString(R.string.are_you_want_to_proceed)
                                        )!!
                                )
                            }
                        }
                    }
                } catch (e: Exception) {
                    pop_up_msg(
                            langSession.getPrefsData(
                                    LanguageConstants.SERVICE_NOT_AVAIL,
                                    getString(R.string.are_you_want_to_proceed)
                            )!!
                    )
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

    private fun pop_up_confirm(message: String) {
        val code = mBinding.idDupdlReason.contentDescription.toString()

        if (state_value == MultiServiceConstants.same && bioRecGenesis == MultiServiceConstants.S &&
                allowAddrChangeAtDlservReqst == MultiServiceConstants.Y) {
            //Log.d("normal", "normal not")
            mBinding.idNextService.setInProgress(true)
            viewModel.getExtractDlGen(
                    dlNo,
                    dob,
                    lastEndorseRTOCode,
                    code,
                    mBinding.idDupdlReason.text.toString(),
                    MultiServiceConstants.N,
                    " ",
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

        } else if (state_value == MultiServiceConstants.same && bioRecGenesis == MultiServiceConstants.S &&
                allowAddrChangeAtDlservReqst != MultiServiceConstants.Y) {
            //Log.d("normal", "normal")
            mBinding.idNextService.setInProgress(true)
            viewModel.getExtractDl(
                    dlNo,
                    dob,
                    lastEndorseRTOCode,
                    code,
                    mBinding.idDupdlReason.text.toString(),
                    MultiServiceConstants.N,
                    " ",
                    mobile_no!!,
                    sarthiSession.getKycId(),
                    sarthiSession.getKycOpted(),
                    sarthiSession.getKycGen(),
                    sarthiSession.getKycPh()
            )


        } else {
            //Log.d("normal", "normal")
            mBinding.idNextService.setInProgress(true)
            viewModel.getExtractDl(
                    dlNo, dob, lastEndorseRTOCode,
                    code, mBinding.idDupdlReason.text.toString(),
                    MultiServiceConstants.N,
                    " ", mobile_no!!,
                    sarthiSession.getKycId(),
                    sarthiSession.getKycOpted(),
                    sarthiSession.getKycGen(),
                    sarthiSession.getKycPh()
            )
        }
    }

    fun pop_up_msg(message: String) {
        sarathiCustomDailog(
                langSession.getPrefsData(
                        LanguageConstants.NEXTPARIVAHAN,
                        getString(R.string.app_name)
                )!!, message, 1,
                langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
        ) {}
    }

    private fun openReasonPicker() {
        val reasons: ArrayList<String> = ArrayList()
        val reasonsCode: ArrayList<Int> = ArrayList()
        mReasonList?.forEach {
            if(it!!.reasonName == "NULL" || it!!.reasonCode == 0){

            }else{
                reasons.add(it?.reasonName.toString())
                reasonsCode.add(it?.reasonCode!!)
            }

        }

        val stringPickerDialog = StringPickerDialog.newInstance(MultiServiceConstants.Select_Reason, reasons)
        stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.ReasonPicker)

        stringPickerDialog.setOnSelectedListener(object : StringPickerDialog.OnSelectedListener {
            override fun onSelect(`val`: String?, which: Int) {

                //val code = mReasonList?.get(which)?.reasonCode
                val code = reasonsCode.get(which)
                mBinding.idDupdlReason.setText(`val`)
                mBinding.idDupdlReason.contentDescription = "" + code

                if (mBinding.idDupdlReason.text.toString() == MultiServiceConstants.Miscellaneous) {
                    mBinding.extractReason.visibility = View.VISIBLE
                } else {
                    mBinding.extractReason.visibility = View.GONE
                }
            }
        })
    }

}