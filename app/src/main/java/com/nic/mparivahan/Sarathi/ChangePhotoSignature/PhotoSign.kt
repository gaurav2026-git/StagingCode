package com.nic.mparivahan.Sarathi.ChangePhotoSignature

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.View.DlServiceDetailsActivity
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityPhotoSignBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.DlLog.DlLogCapture
import com.nic.mparivahan.dlservices.data.model.duplicatedl.ReasonsMasterItem
import com.nic.mparivahan.dlservices.ui.acknow.DLServiceAcknowlegementActivity
import com.nic.mparivahan.dlservices.ui.sharedvm.DLSharedVM
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.widget.StringPickerDialog

class PhotoSign : BaseActivity() {

    private lateinit var mBinding: ActivityPhotoSignBinding
    private lateinit var viewModel: DLSharedVM
    lateinit var dlDetails: DldetobjX
    var whatServiceRequired: HashMap<String?, String?> = HashMap()
    private var mReasonList: List<ReasonsMasterItem?>? = null
    lateinit var sarthiSession: SarthiSession
    lateinit var mSessionmanger: UserSessionManager
    lateinit var langSession: LanguageKeySession
    lateinit var mContext: Context

    var bioRecGenesis: String? = null
    var allowAddrChangeAtDlservReqst: String? = null
    var dlNo: String? = null
    var dob: String? = null
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseRTOCode: String = ""
    var lastEndorseStateCode: String = ""
    var state_value: String = ""
    var purCode: String = MultiServiceConstants.ZERO

    lateinit var multiListName: java.util.ArrayList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_photo_sign)

        mBinding = ActivityPhotoSignBinding.inflate(layoutInflater)
        setContentView(mBinding.root)
//        mBinding == DataBindingUtil.setContentView(this, R.layout.activity_photo_sign)
//        mContext = this@PhotoSign

        sarthiSession = SarthiSession(this)
        mSessionmanger = UserSessionManager(this)
        langSession = LanguageKeySession(this)

        initView()
        initViewModel()
        listener()
    }

    private fun initView() {
        if (intent != null) {

            try {
                bioRecGenesis =
                    intent.getStringExtra(MultiServiceConstants.bioRecGenesis).toString()
                allowAddrChangeAtDlservReqst =
                    intent.getStringExtra(MultiServiceConstants.allowAddrChangeAtDlservReqst)
                        .toString()
                Log.d("valuesDup", "$bioRecGenesis-$allowAddrChangeAtDlservReqst")

                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                dlDetails =
                    intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
                lastEndorseRto =
                    intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
                lastEndorseRTOCode =
                    intent.getStringExtra(MultiServiceConstants.lastEndorsedRTOCode) as String
                lastEndorseState =
                    intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
                lastEndorseStateCode =
                    intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String
                purCode = intent.getStringExtra(MultiServiceConstants.purCode) as String

                state_value = intent.getStringExtra(MultiServiceConstants.state_value) as String

                whatServiceRequired = intent.getSerializableExtra(MultiServiceConstants.whatServiceRequired) as HashMap<String?, String?>
                mBinding.dlNoTxt.text = langSession.getPrefsData(
                    LanguageConstants.DL_NO,
                    MultiServiceConstants.dlno
                ) + " " + dlNo

                if (dlDetails.bioImgObj.biPhoto == null) {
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


            } catch (e: Exception) {
                Log.d("error", "1 " + e.localizedMessage)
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
                intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
                intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
                intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
                intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
                intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
                intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)
                startActivity(intent)

            } catch (e: Exception) {
            }
        }

        viewModel = ViewModelProvider(this)[DLSharedVM::class.java]

        if (Contstant.Nexgendebug) {
            mBinding.mHeader.llLl.visibility = View.GONE
            mBinding.multiHead.mvvmHeaderInner.visibility = View.VISIBLE
            mBinding.txtViewDetails.visibility = View.GONE
            mBinding.dlNoTxt.visibility = View.GONE
            mBinding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
            mBinding.multiHead.serviceLabelDl.paintFlags =
                mBinding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        } else {
            mBinding.multiHead.mvvmHeaderInner.visibility = View.GONE
            mBinding.mHeader.serviceLabel.text = sarthiSession.getName()
            mBinding.txtViewDetails.visibility = View.VISIBLE
            mBinding.dlNoTxt.visibility = View.VISIBLE
        }
    }

    private fun initViewModel() {


        //initial call
        if (CheckConnection.checkForInternet(this)) {
            viewModel.getReasonsTransWise("528")
        } else {
            Toast.makeText(
                applicationContext, langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                ), Toast.LENGTH_SHORT
            ).show()
        }

        viewModel.getReasonsTransWise.observe(this) {

            try {
                if (it.statusCode.equals(MultiServiceConstants.DZ)) {
                    mReasonList = it.reasonsMaster
                } else {
                    pop_up_msg(it.statusDesc)
                }
            } catch (e: Exception) {
            }

        }

        viewModel.photoSign.observe(this) {
            Log.d("photoSign_res", it.toString())
            try {
                mBinding.idNextService.setInProgress(false)
                if (it.dlSubmitresult?.statusCode.equals(MultiServiceConstants.DZ)) {

                    if (it?.dlSubmitresult?.Result?.isNotEmpty() == true) {
                        val dlAckno = DLServiceAcknowlegementActivity()

                        it.dlSubmitresult.Result[0]?.let { it1 ->

                            try {
                                DlLogCapture.DlLogService(
                                    this,
                                    MultiServiceConstants.OT_TF, "S",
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
                                    MultiServiceConstants.FTE,
                                    lastEndorseRTOCode,
                                    lastEndorseStateCode
                                )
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
                            } catch (e: Exception) {
                                Log.d("valiii", e.localizedMessage)
                            }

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
        }

        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

    }

    private fun listener() {

        mBinding.reset.setOnClickListener {

            mBinding.dupdlOptional.text = null
            mBinding.idDupdlReason.text = null
            mBinding.idDupdlReason.contentDescription = null
            mBinding.idDupdl.visibility = View.GONE

        }



        mBinding.idDupdlReason.setOnClickListener {
            openReasonPicker()
        }

        mBinding.idNextService.setOnClickListener {

            if (mBinding.idDupdlReason.text.isEmpty()) {
                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_SELECT_REASON,
                        getString(R.string.sel_rsn)
                    ),
                    Toast.LENGTH_LONG
                ).show()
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

    private fun openReasonPicker() {

        val reasons: ArrayList<String> = ArrayList()
        mReasonList?.forEach { reasons.add(it?.reasonName.toString()) }

        val stringPickerDialog =
            StringPickerDialog.newInstance(MultiServiceConstants.Select_Reason, reasons)
        stringPickerDialog.show(supportFragmentManager, MultiServiceConstants.ReasonPicker)

        stringPickerDialog.setOnSelectedListener(object : StringPickerDialog.OnSelectedListener {
            override fun onSelect(`val`: String?, which: Int) {
                val code = mReasonList?.get(which)?.reasonCode
                mBinding.idDupdlReason.setText(`val`)
                mBinding.idDupdlReason.contentDescription = "" + code

                if (mBinding.idDupdlReason.text.toString()
                        .equals(MultiServiceConstants.Miscellaneous, true)
                ) {
                    mBinding.idDupdl.visibility = View.VISIBLE
                } else {
                    mBinding.idDupdl.visibility = View.GONE
                }
            }
        })
    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            MultiServiceConstants.NextGen_Par
        )
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun pop_up_confirm(message: String) {

        executeFunction(message)

    }

    private fun executeFunction(message: String) {
        sarathiCustomDailog(
            langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                getString(R.string.app_name)
            )!!, message, 0
        ) {
            if (it.equals(MultiServiceConstants.yes, true)) {

                mBinding.idNextService.setInProgress(true)

                val code = mBinding.idDupdlReason.contentDescription.toString()
                mBinding.idNextService.setInProgress(true)
                viewModel.photoSignFn(
                    dlNo,
                    dob,
                    lastEndorseRTOCode,
                    code,
                    mBinding.idDupdlReason.text.toString()
                )
            }
        }
    }
}