package com.nic.mparivahan.Sarathithreeservices.view

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.util.Base64
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.ClServices.Adapters.AppStatusClAdapter
import com.nic.mparivahan.ClServices.Pojo.ClApplFlowStatus
import com.nic.mparivahan.ClServices.View.ClDocumentsUpload
import com.nic.mparivahan.ClServices.View.ClFeePayment
import com.nic.mparivahan.ClServices.View.ClPhotoSignature
import com.nic.mparivahan.ClServices.View.ClSots
import com.nic.mparivahan.Conts.LanguageChange.Companion.applicationDetails
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Forms.FormRepo
import com.nic.mparivahan.DLServicesAuth.Forms.FormsInterface
import com.nic.mparivahan.DLServicesAuth.Forms.FormsModeFactory
import com.nic.mparivahan.DLServicesAuth.Forms.FormsVM
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.Echallan.ProgressApplication
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.LLServices.LlInterface
import com.nic.mparivahan.LLServices.LlModelFactory
import com.nic.mparivahan.LLServices.LlRepo
import com.nic.mparivahan.LLServices.LlViewModel
import com.nic.mparivahan.LLServices.UI.LlDocumentUpload
import com.nic.mparivahan.LLServices.UI.LlPayment
import com.nic.mparivahan.LLServices.UI.LlPhotoSignature
import com.nic.mparivahan.LLServices.UI.LlSlots
import com.nic.mparivahan.NewDlScreen.DlAcknow.DlDocUpload
import com.nic.mparivahan.NewDlScreen.DlAcknow.DlFeePayment
import com.nic.mparivahan.NewDlScreen.DlAcknow.DlPhotoSign
import com.nic.mparivahan.NewDlScreen.DlAcknow.DlSlots
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathithreeservices.model.ResponseBody
import com.nic.mparivahan.Sarathithreeservices.model.app_status.ApplFlowStatus
import com.nic.mparivahan.Sarathithreeservices.network.GetApplStatusService
import com.nic.mparivahan.Sarathithreeservices.network.NetworkStatus
import com.nic.mparivahan.Sarathithreeservices.network.OpenScreen
import com.nic.mparivahan.Sarathithreeservices.repository.GetApplInfoRepo
import com.nic.mparivahan.Sarathithreeservices.utilities.fileNameWithMillisec
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVM
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVMFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityApplicationDetailsBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.newlearner.LLDocUpload
import com.nic.mparivahan.dlservices.newlearner.LLFeePayment
import com.nic.mparivahan.dlservices.newlearner.LLPhotoSign
import com.nic.mparivahan.dlservices.newlearner.LLSlots
import com.nic.mparivahan.dlservices.ui.dms.DlDocActivity
import com.nic.mparivahan.dlservices.ui.payment.DLRenewalFeePaymentActivity
import com.nic.mparivahan.dlservices.ui.photoandsign.DlPhotoAndSignatureActivity
import com.nic.mparivahan.dlservices.ui.slots.DlExpireSlots
import com.nic.mparivahan.dlservices.ui.slots.DlRenewalSlotsActivity
import com.nic.mparivahan.dlservices.utilities.*
import java.io.File
import java.io.FileOutputStream
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*


@Suppress("NULLABILITY_MISMATCH_BASED_ON_JAVA_ANNOTATIONS", "DEPRECATION")
class ApplicationDetailsActivity : BaseActivity(), OpenScreen {

    private lateinit var dlNo: String
    private lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var mBinding: ActivityApplicationDetailsBinding
    private lateinit var app_no: String
    private var dob: String = ""
    private lateinit var appStatusVM: ApplicationStatusVM

    lateinit var appInfoService: GetApplStatusService

    private var progress: Progress? = null

    private var mProgressApplication: ProgressApplication? = null
    lateinit var sarthiSession: SarthiSession
    private lateinit var title_name: String
    private lateinit var format_date: String
    private var check_status: Boolean = true
    private lateinit var app_sub: String

    private var fee_payment: String = "1"
    private var slot_book: String = "1"
    private lateinit var dir_path: String

    //private lateinit var app_flow:String
    private val PERMISSION_CODE_READ_EXTERNAL_STORAGE = 5001

    private lateinit var lastEndorseRtoCode: String
    private lateinit var lastEndorseStateCode: String
    private lateinit var lastEndRTO: String
    private lateinit var lastEndState: String

    lateinit var session: LanguageKeySession
    lateinit var retrofitService: DlServiceInt

    lateinit var mListVal: java.util.ArrayList<ApplFlowStatus>

    lateinit var mFormsVM: FormsVM
    lateinit var mFormsInterface: FormsInterface
    var statusAdapter: String = "0"
    lateinit var langSession: LanguageKeySession
    lateinit var sarathiSession: SarthiSession
    var appliedService = ""

    lateinit var respBody: ResponseBody

    lateinit var mLlViewModel: LlViewModel
    lateinit var mLlInterface: LlInterface
    lateinit var llDetails: FetchLlDetails
    lateinit var multiList: ArrayList<String>
    lateinit var listHeaderSteps: ArrayList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = ActivityApplicationDetailsBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        applicationDetails(this, mBinding)

        langSession = LanguageKeySession(this)

        retrofitService = DlServiceInt.getDlInstance(this@ApplicationDetailsActivity)
        appInfoService = GetApplStatusService.getlInstance(this@ApplicationDetailsActivity)

        mFormsInterface = FormsInterface.getInstance(this@ApplicationDetailsActivity)
        mLlInterface = LlInterface.getInstance(this@ApplicationDetailsActivity)

        mFormsVM = ViewModelProvider(
            this,
            FormsModeFactory(FormRepo(mFormsInterface))
        ).get(FormsVM::class.java)

        mLlViewModel = ViewModelProvider(
            this,
            LlModelFactory(LlRepo(mLlInterface))
        )[LlViewModel::class.java]

        initView()
        listener()

        mBinding.include3.backIcon.setOnClickListener {
            finish()
        }
    }

    @SuppressLint("SimpleDateFormat")
    private fun initView() {
        sarathiSession = SarthiSession(this@ApplicationDetailsActivity)
        mBinding.include3.serviceLabel.text =
            langSession.getPrefsData(
                LanguageConstants.LABEL_APPLICATION_STATUS,
                MultiServiceConstants.Application_Status
            )

        var intent = intent

        if (intent != null) {
            try {

                app_no = intent.getStringExtra(MultiServiceConstants.app_no) as String
                if (intent.getStringExtra(MultiServiceConstants.statusAdapter) != null) {
                    statusAdapter =
                        intent.getStringExtra(MultiServiceConstants.statusAdapter) as String
                }

                if (statusAdapter.equals(MultiServiceConstants.ONE)) {
                    dob = intent.getStringExtra(MultiServiceConstants.dob) as String
                    val parser = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
                    val formatter = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
                    dob = formatter.format(parser.parse(dob))
                } else {
                    respBody =
                        intent.getSerializableExtra(MultiServiceConstants.respBody) as ResponseBody
                    dob = intent.getStringExtra(MultiServiceConstants.dob) as String
                }

            } catch (error: Exception) {
                Log.d("errors", error.localizedMessage)
            }
        }

        try {
            appStatusVM = ViewModelProvider(
                this, ApplicationStatusVMFactory(GetApplInfoRepo(appInfoService))
            ).get(ApplicationStatusVM::class.java)

            sarthiSession = SarthiSession(this)
            title_name = sarthiSession.getName()
            mBinding.topTitleTv.text = title_name

            if (title_name == MultiServiceConstants.dis_app) {
                //mBinding.floatBtn.visibility = View.GONE
                mBinding.checkBox.visibility = View.VISIBLE
                mBinding.disposeTv.visibility = View.VISIBLE
                mBinding.cancelTv.visibility = View.VISIBLE
            } else {
                //mBinding.floatBtn.visibility = View.VISIBLE
                mBinding.checkBox.visibility = View.GONE
                mBinding.disposeTv.visibility = View.GONE
                mBinding.cancelTv.visibility = View.GONE
            }

            if (app_no.isNotEmpty() || dob.isNotEmpty()) {
                val parser = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
                val formatter = SimpleDateFormat(MultiServiceConstants.dd_slash)
                format_date = formatter.format(parser.parse(dob))
                getAppStatusDetails()
            }

        } catch (e: Exception) {
            Log.d("errors1", e.localizedMessage)
        }

        getSlotPdfDownload()
    }


    private fun listener() {

        mBinding.cancelTv.setOnClickListener {
            finish()
        }

        mBinding.floatBtn.setOnClickListener {
            downloadPDFDialog(this)
//            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//                if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
//                    val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
//                    requestPermissions(permissions, PERMISSION_CODE_READ_EXTERNAL_STORAGE)
//                } else {
//                    downloadPDFDialog(this)
//                }
//            } else {
//                downloadPDFDialog(this)
//            }
        }

        mBinding.disposeTv.setOnClickListener {
            proceedDialog(this)
        }

    }

    private fun getAppStatusDetails() {
        if (NetworkStatus.networkAvailable(this)) {

            setProgressDialogVisibility(true)

            appStatusVM.getAppStatusData(this@ApplicationDetailsActivity, app_no, format_date)

            appStatusVM.getAppStatusData.observe(this) {
                //pdialog.dismiss()
                setProgressDialogVisibility(false)

                try {
                    if (it.status_code == MultiServiceConstants.DZ && it.status_desc == MultiServiceConstants.Success) {
                        mBinding.linearParent.visibility = View.VISIBLE
                        mBinding.floatBtn.visibility = View.VISIBLE
                        val details = it.ApplStatus_Details
                        mBinding.applicationNo.text = details.get(0).applno
                        mBinding.applicantName.text = details.get(0).applName
                        mBinding.applicationDate.text = details.get(0).dob
                        mBinding.stateName.text = details.get(0).rtoCd
                        mBinding.rtoName.text = details.get(0).rtoName

                        val dlDetails = details[0].reqObjlst

                        if (details.get(0).eKYCOpted.equals("YES", true)) {
                            var ekycID = ""
                            var applicantPhoto = ""
                            if (details[0].eKYCId.isNotEmpty()) {
                                ekycID = details[0].eKYCId
                            }

                            if (!details.isNullOrEmpty()) {
                                val base64Photo = details[0].appPhotoBase64
                                if (!base64Photo.isNullOrEmpty()) {
                                    applicantPhoto = base64Photo
                                }
                            }
                            sarthiSession.saveKyc(ekycID, "Y", "NA", applicantPhoto)
                        } else {
                            sarthiSession.saveKyc("NA", "N", "NA", "NA")
                        }


                        var headerName = ""
                        multiList = ArrayList<String>()
                        listHeaderSteps = ArrayList<String>()

                        for (item in dlDetails) {

                            headerName = item[1]

                            mBinding.renewalDLTl.visibility = View.GONE
                            if (item.size >= 3)
                                dlNo = item[3]
                            break
                        }

                        if (dlDetails.size > 1) {
                            sarathiSession.savePage(
                                MultiServiceConstants.DL_Services,
                                MultiServiceConstants.NFZ
                            )
                            for (item in dlDetails) {
                                multiList.add(item[1])
                                listHeaderSteps.add(item[1])
                            }

                        } else {
                            sarathiSession.savePage(headerName, MultiServiceConstants.four_ze)

/*
                            sarathiSession.savePage(
                                details[0].applFlowStatusList[0].trName,
                                details[0].applFlowStatusList[0].trCd.toString()
                            )
*/
                        }

                        for (item in details[0].reqObjlst.indices) {
                            for (item1 in dlDetails[item].indices) {
                                appliedService += dlDetails[item][0] + " . " + dlDetails[item][1] + "\n"
                                break
                            }
                        }

                        mBinding.duplicateDLTl.text = appliedService

                        if (it.toString().contains(MultiServiceConstants.pendingAt, true)) {
                            val pList: ArrayList<String> = ArrayList()

                            var pendingList = it.ApplStatus_Details[0].pendingAt

                            if (pendingList.isNullOrEmpty()) {
                                mBinding.presentStatusVal.text = MultiServiceConstants.lic_approved
                            } else {
                                mBinding.rvAppStatusTwo.visibility = View.VISIBLE
                                mBinding.rvAppStatusTwo.layoutManager =
                                    LinearLayoutManager(this)
                                mBinding.rvAppStatusTwo.adapter = null

                                for (i in 0 until pendingList.size) {
                                    if (!pList.contains(pendingList[i].pending_at)) {
                                        pList.add(pendingList[i].pending_at)
                                    }
                                }

                                val mPendingAdapter = PendingAdapter(mList = pList)
                                mBinding.rvAppStatusTwo.adapter = mPendingAdapter

                                mBinding.presentStatusVal.text = MultiServiceConstants.app_pending_rto

                            }

                        } else {
                            mBinding.rvAppStatusTwo.visibility = View.GONE
                            mBinding.presentStatusVal.text = MultiServiceConstants.lic_approved
                        }

                        if (details[0].applFlowStatusList.size > 0 && details[0].applFlowStatusList.isNotEmpty()) {

                            if (details[0].applFlowStatusList[0].trCd == 552 || details[0].applFlowStatusList[0].trCd == 553 ||
                                details[0].applFlowStatusList[0].trCd == 554 || details[0].applFlowStatusList[0].trCd == 559 ||
                                details[0].applFlowStatusList[0].trCd == 551 || details[0].applFlowStatusList[0].trCd == 502 ||
                                details[0].applFlowStatusList[0].trCd == 504 || details[0].applFlowStatusList[0].trCd == 574 ||
                                details[0].applFlowStatusList[0].trCd == 511 || details[0].applFlowStatusList[0].trCd == 501 ||
                                details[0].applFlowStatusList[0].trCd == 509
                            ) {

                                val dlFlowDetails = details[0].applFlowStatusList
                                checkAllDocsAreUploaded(dlFlowDetails)

                                mBinding.rvAppStatus.layoutManager = LinearLayoutManager(this)
                                mBinding.rvAppStatus.adapter = null

                                mListVal = it.ApplStatus_Details[0].applFlowStatusList
                                val mClListVal = ArrayList<ClApplFlowStatus>()

                                for (i in 0 until mListVal.size) {

                                    if (mListVal[i].acCd != 455) {

                                        val mp = ClApplFlowStatus()

                                        mp.acCd = mListVal[i].acCd
                                        mp.acDesc = mListVal[i].acDesc
                                        mp.flowSlno = mListVal[i].flowSlno
                                        mp.status = mListVal[i].status
                                        mp.trCd = mListVal[i].trCd
                                        mp.trName = mListVal[i].trName

                                        mClListVal.add(mp)

                                    }
                                }

                                val adapter = AppStatusClAdapter(mList = mClListVal, this, this)
                                mBinding.rvAppStatus.adapter = adapter

                                mBinding.floatBtn.visibility = View.GONE


                                if (details[0].applFlowStatusList[0].trCd == 502 ||
                                    details[0].applFlowStatusList[0].trCd == 504 ||
                                    details[0].applFlowStatusList[0].trCd == 574
                                ) {
                                    beforeLlProceed()
                                }
                            } else {
                                beforeProceed()

                                val dlFlowDetails = details[0].applFlowStatusList
                                checkAllDocsAreUploaded(dlFlowDetails)
                                //val flowActionList = dlFlowDetails.sortedBy { it.flowSlno }

                                mBinding.rvAppStatus.layoutManager = LinearLayoutManager(this)
                                mBinding.rvAppStatus.adapter = null

                                mListVal = it.ApplStatus_Details[0].applFlowStatusList

                                val adapter = AppStatusAdapter(mList = mListVal, this, this)
                                mBinding.rvAppStatus.adapter = adapter


                                for (i in 0 until mListVal.size) {
                                    if (details[0].applFlowStatusList[i].acCd == 371 && details[0].applFlowStatusList[i].status.equals(
                                            MultiServiceConstants.Completed,
                                            true
                                        )
                                    ) {
                                        slot_book = "0"
                                    }
                                    if (details[0].applFlowStatusList[i].acCd == 134 && details[0].applFlowStatusList[i].status.equals(
                                            MultiServiceConstants.Completed,
                                            true
                                        )
                                    ) {
                                        fee_payment = MultiServiceConstants.ZERO
                                    }
                                }


                                /*
                                                            if (it.toString().contains(MultiServiceConstants.pendingAt, true)) {
                                                                val pList: ArrayList<String> = ArrayList()

                                                                var pendingList = it.ApplStatus_Details[0].pendingAt

                                                                if (pendingList.isNullOrEmpty()) {

                                                                } else {
                                                                    mBinding.rvAppStatusTwo.visibility = View.VISIBLE
                                                                    mBinding.rvAppStatusTwo.layoutManager =
                                                                            LinearLayoutManager(this)
                                                                    mBinding.rvAppStatusTwo.adapter = null

                                                                    for (i in 0 until pendingList.size) {
                                                                        if (!pList.contains(pendingList[i].pending_at)) {
                                                                            pList.add(pendingList[i].pending_at)
                                                                        }
                                                                    }

                                                                    val mPendingAdapter = PendingAdapter(mList = pList)
                                                                    mBinding.rvAppStatusTwo.adapter = mPendingAdapter

                                                                    if(it.ApplStatus_Details[0].applpendStatus.isNullOrEmpty()){

                                                                    }else{
                                                                        mBinding.presentStatusVal.text = it.ApplStatus_Details[0].applpendStatus
                                                                    }
                                                                }

                                                            } else {
                                                                mBinding.rvAppStatusTwo.visibility = View.GONE
                                                                mBinding.presentStatusVal.text = MultiServiceConstants.app_pending_rto
                                                            }
                                */
                            }
                        }
                    } else {
                        mBinding.linearParent.visibility = View.GONE
                        mBinding.floatBtn.visibility = View.GONE
                        pop_up_msg_close(this@ApplicationDetailsActivity, it.status_desc)
                    }
                } catch (e: Exception) {
                    mBinding.linearParent.visibility = View.GONE
                    mBinding.floatBtn.visibility = View.GONE
                    pop_up_msg_close(this@ApplicationDetailsActivity, MultiServiceConstants.Record_not_found)
                }
            }
        } else {
            pop_up_msg_close(this@ApplicationDetailsActivity, LanguageConstants.LABEL_LOG_CHECK_INTERNET)
        }

        mFormsVM.mForms1.observe(this) {
            mBinding.appProg.visibility = View.GONE
            try {
                if (it.status_code.equals(MultiServiceConstants.ELEVEN, true)) {
                    pop_up_pdf_1(
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_FORM_DOWNLOAD,
                            getString(R.string.form1_download)
                        ), it.form_report
                    )
                } else {
                    Toast.makeText(
                        this@ApplicationDetailsActivity,
                        it.status_desc,
                        Toast.LENGTH_LONG
                    )
                        .show()
                }

            } catch (e: Exception) {
                pop_up_msg(MultiServiceConstants.Record_not_found)
            }
        }

        mFormsVM.mFormsVMM.observe(this) {
            mBinding.appProg.visibility = View.GONE
            try {
                if (it.status_code.equals(MultiServiceConstants.ELEVEN, true)) {
                    //pop_up_pdf2("Form 2 is saved successfully in storage", it.form_report)
                    pop_up_pdf2(
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_FORM2_DOWNLOAD,
                            getString(R.string.form2_download)
                        ), it.form_report
                    )
                } else {
                    Toast.makeText(
                        this@ApplicationDetailsActivity,
                        it.status_desc,
                        Toast.LENGTH_LONG
                    )
                        .show()
                }
            } catch (e: Exception) {
                pop_up_msg(MultiServiceConstants.Record_not_found)
            }
        }


        mFormsVM.mFormsVM1.observe(this) {
            mBinding.appProg.visibility = View.GONE
            try {
                if (it.status_code.equals(MultiServiceConstants.ELEVEN, true)) {
                    //pop_up_pdf("Form 1-A is saved successfully in storage", it.form_report)
                    pop_up_pdf(
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_FORM1_DOWNLOAD,
                            getString(R.string.form1a_download)
                        ), it.form_report
                    )
                } else {
                    Toast.makeText(
                        this@ApplicationDetailsActivity,
                        it.status_desc,
                        Toast.LENGTH_LONG
                    )
                        .show()
                }
            } catch (e: Exception) {
                pop_up_msg(MultiServiceConstants.Record_not_found)
            }
        }

        mFormsVM.errorMessage.observe(this) {
            mBinding.appProg.visibility = View.GONE
            pop_up_msg(MultiServiceConstants.Record_not_found)
        }

    }

    private fun beforeLlProceed() {
        setProgressDialogVisibility(true)
        mLlViewModel.getLlDetails(
            this@ApplicationDetailsActivity,
            respBody.transReq!![0]!!.trRefLicno.toString().trim(),
            dob,
            MultiServiceConstants.mobSARATHI,
            MultiServiceConstants.CON_PWD,
            MultiServiceConstants.CON_IP,
            MultiServiceConstants.sarathiservice
        )

        mLlViewModel.mGetllData.observe(this) {
            setProgressDialogVisibility(false)
            try {
                //Log.d("ll_response", it.toString())

                if (it.LLDetails[0].status_code.equals(MultiServiceConstants.DZ, true)) {
                    llDetails = it
                }
            } catch (e: Exception) {
                //Log.d("ll_response_err", e.toString())
            }
        }

        mLlViewModel.errorM.observe(this) {
            setProgressDialogVisibility(false)
            pop_up_msg(MultiServiceConstants.Record_not_found)
        }

    }

    private fun checkAllDocsAreUploaded(dlFlowDetails: List<ApplFlowStatus>) {
        var completedFlag = true
        dlFlowDetails.forEach {
            if (it.status.equals(MultiServiceConstants.pending, true)) {
                completedFlag = false
            }
        }

        if (completedFlag) {
            mBinding.floatBtn.visibility = View.VISIBLE
            mBinding.submittedTv.visibility = View.GONE
        } else {
            mBinding.presentStatus.visibility = View.GONE
            mBinding.presentStatusVal.visibility = View.GONE
        }

    }

    private fun getSlotPdfDownload() {

        appStatusVM.getSlotPDF.observe(this, Observer {
            //pdialog.dismiss()
            setProgressDialogVisibility(false)
            if (it.status_code == "00") {
                dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                        .toString() + "/" + MultiServiceConstants.m_doc + "/"
                } else {
                    Environment.getExternalStorageDirectory()
                        .toString() + "/" + MultiServiceConstants.m_doc + "/"
                }

                val pdfFile = File(dir_path)
                if (!pdfFile.exists()) {
                    pdfFile.mkdirs()
                }

                val fName = fileNameWithMillisec() + app_no + ".pdf"
                val newFileValue = File(dir_path + fName)

                if (!newFileValue.exists()) {
                    val pdfAsBytes: ByteArray = Base64.decode(it.Reportdets, Base64.DEFAULT)
                    Log.v("apppl_Decode", pdfAsBytes.toString())
                    val os = FileOutputStream(newFileValue)
                    os.write(pdfAsBytes)
                    os.flush()
                    os.close()
                }

                openPdf(fName)
            } else {
                pop_up_msg(it.status_desc)
                //Toast.makeText(this, it.status_desc, Toast.LENGTH_LONG).show()
            }
        })
    }

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) mProgressApplication =
                ProgressApplication(this, R.string.please_wait_2, cancelable = true)
            mProgressApplication?.apply { if (visible) show() else dismiss() }
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        }
    }


    /*    private fun setProgressDialogVisibility(visible: Boolean) {
            try {
                if (visible) progress = Progress(this, R.string.please_wait, cancelable = false)
                progress?.apply { if (visible) show() else dismiss() }
            } catch (e: WindowManager.BadTokenException) {
                e.printStackTrace()
            }
        }*/

    override fun onBackPressed() {
        finish()
    }

    private fun downloadPDFDialog(context: Context) {
        val d = Dialog(context)
        d.setContentView(R.layout.dialog_app_status)
        d.setCancelable(false)
        d.window!!.setLayout(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.MATCH_PARENT
        )
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


        val fee_title = d.findViewById(R.id.fee_receipt_title) as TextView
        val fee_download = d.findViewById(R.id.fee_receipt) as TextView
        val slot_title = d.findViewById(R.id.slot_acknol_slip_title) as TextView
        val slot_download = d.findViewById(R.id.slot_acknol_slip) as TextView
        val cancel = d.findViewById(R.id.floatBtn) as TextView

        val form1Txt = d.findViewById(R.id.form_one_a_title) as TextView
        val form1Image = d.findViewById(R.id.form_one_a) as TextView

        val form2Txt = d.findViewById(R.id.form_one_title) as TextView
        val form2Image = d.findViewById(R.id.form_one) as TextView

        val decForm = d.findViewById(R.id.dec_form) as TextView
        val decFormText = d.findViewById(R.id.dec_form_txt) as TextView

//        if(Contstant.Nexgendebug){
//            decForm.visibility = View.VISIBLE
//            decFormText.visibility = View.VISIBLE
//        }else{
//            decForm.visibility = View.GONE
//            decFormText.visibility = View.GONE
//        }

        fee_title.text = langSession.getPrefsData(
            LanguageConstants.LABEL_FEE_RECEIPT,
            MultiServiceConstants.fee_rec
        )
        slot_title.text = langSession.getPrefsData(
            LanguageConstants.LABEL_SLOT_ACKNO_SLIP,
            MultiServiceConstants.slot_slip
        )
        form1Txt.text = langSession.getPrefsData(
            LanguageConstants.LABEL_VIEW_FORM_1,
            MultiServiceConstants.form_one
        )
        form2Txt.text = langSession.getPrefsData(
            LanguageConstants.LABEL_VIEW_FORM_2,
            MultiServiceConstants.form_two
        )

        d.show()

        try {
            if (fee_payment == MultiServiceConstants.ZERO) {
                fee_download.visibility = View.VISIBLE
                fee_title.visibility = View.VISIBLE
            } else {
                fee_download.visibility = View.GONE
                fee_title.visibility = View.GONE
            }
            Log.d("slot_book", slot_book)
            if (slot_book == "0") {
                slot_download.visibility = View.VISIBLE
                slot_title.visibility = View.VISIBLE
            } else {
                slot_download.visibility = View.GONE
                slot_title.visibility = View.GONE
            }

            if (mBinding.duplicateDLTl.text.contains(MultiServiceConstants.renewal_one, true) ||
                mBinding.duplicateDLTl.text.contains(MultiServiceConstants.renewal_two, true) ||
                mBinding.duplicateDLTl.text.contains(MultiServiceConstants.renewal_three, true)
            ) {
                form1Txt.visibility = View.VISIBLE
                form1Image.visibility = View.VISIBLE
                form2Image.visibility = View.VISIBLE
                form2Txt.visibility = View.VISIBLE
            } else {
                form1Txt.visibility = View.GONE
                form1Image.visibility = View.GONE
            }

            form1Image.setOnClickListener {
                if (checkStoragePermission(this)) {
                    d.dismiss()
                    if (NetworkStatus.networkAvailable(this)) {

                        try {
                            var dobnew = changeDate(mBinding.applicationDate.text.toString())
                            val applNumber =
                                mBinding.applicationNo.text.toString()
                                    .toByteArray(charset(MultiServiceConstants.UTF8))
                            val applNumber_base64 = android.util.Base64.encodeToString(
                                applNumber,
                                android.util.Base64.DEFAULT
                            )
                            val dob_data = dobnew.toByteArray(charset(MultiServiceConstants.UTF8))
                            val dob_base64 = android.util.Base64.encodeToString(
                                dob_data,
                                android.util.Base64.DEFAULT
                            )
                            mBinding.appProg.visibility = View.VISIBLE
                            mFormsVM.form1AVM(applNumber_base64, dob_base64)
                        } catch (e: Exception) {

                        }

                    } else {
                        Toast.makeText(
                            this@ApplicationDetailsActivity,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                }
            }

            form2Image.setOnClickListener {
                if (checkStoragePermission(this)) {
                    d.dismiss()
                    if (NetworkStatus.networkAvailable(this)) {
                        try {
                            var dobnew = changeDate(mBinding.applicationDate.text.toString())

                            val applNumber =
                                mBinding.applicationNo.text.toString()
                                    .toByteArray(charset(MultiServiceConstants.UTF8))
                            val applNumber_base64 = android.util.Base64.encodeToString(
                                applNumber,
                                android.util.Base64.DEFAULT
                            )

                            val dob_data = dobnew.toByteArray(charset(MultiServiceConstants.UTF8))
                            val dob_base64 = android.util.Base64.encodeToString(
                                dob_data,
                                android.util.Base64.DEFAULT
                            )
                            mBinding.appProg.visibility = View.VISIBLE
                            mFormsVM.form2VM(applNumber_base64, dob_base64)

                        } catch (e: Exception) {
                        }
                    } else {
                        Toast.makeText(
                            this@ApplicationDetailsActivity,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }

            decForm.setOnClickListener {
                if (checkStoragePermission(this)) {
                    d.dismiss()
                    if (NetworkStatus.networkAvailable(this)) {
                        try {
                            var dobnew = changeDate(mBinding.applicationDate.text.toString())

                            val applNumber =
                                mBinding.applicationNo.text.toString()
                                    .toByteArray(charset(MultiServiceConstants.UTF8))
                            val applNumber_base64 = android.util.Base64.encodeToString(
                                applNumber,
                                android.util.Base64.DEFAULT
                            )

                            val dob_data = dobnew.toByteArray(charset(MultiServiceConstants.UTF8))
                            val dob_base64 = android.util.Base64.encodeToString(
                                dob_data,
                                android.util.Base64.DEFAULT
                            )
                            mBinding.appProg.visibility = View.VISIBLE
                            mFormsVM.form1VM(applNumber_base64, dob_base64)

                        } catch (e: Exception) {
                        }
                    } else {
                        Toast.makeText(
                            this@ApplicationDetailsActivity,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }

        } catch (e: Exception) {

        }

        cancel.setOnClickListener {
            d.dismiss()
        }

        fee_download.setOnClickListener {
            val intent = Intent()
            intent.setClass(this, DownloadApplicationActivity::class.java)
            intent.putExtra(MultiServiceConstants.app_no, app_no)
            intent.putExtra(MultiServiceConstants.dob, dob)
            startActivity(intent)

            d.dismiss()
        }

        slot_download.setOnClickListener {
            if (checkStoragePermission(this)) {
                if (NetworkStatus.networkAvailable(this)) {
                    //callProgress()
                    setProgressDialogVisibility(true)
                    appStatusVM.getSlotPdfDownload(
                        this@ApplicationDetailsActivity,
                        app_no,
                        format_date
                    )

                } else {
                    Toast.makeText(
                        this, langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                            getString(R.string.kindly_check_your_internet_connection)
                        ), Toast.LENGTH_LONG
                    ).show()
                }
                d.dismiss()
            }
        }
    }

    private fun proceedDialog(context: Context) {
        val d = Dialog(context)
        d.setContentView(R.layout.confirm_dialog)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val title = d.findViewById(R.id.msg_title) as TextView
        //val process = d.findViewById(R.id.pop_up_proceed) as TextView
        val cancel = d.findViewById(R.id.pop_up_cancel) as TextView

        d.show()

        title.text = getString(R.string.dispose_pop_msg)
        cancel.setOnClickListener {
            d.dismiss()
        }
    }

    private fun openPdf(fileName: String) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        //ok_button.text = getString(R.string.open_pdf)
        ok_button.text =
            langSession.getPrefsData(LanguageConstants.BUTTON_OPEN_PD, getString(R.string.open_pdf))
        //txt_dialog.text = getString(R.string.pdf_description)
        txt_dialog.text = langSession.getPrefsData(
            LanguageConstants.POPUP_PDF_DESC,
            getString(R.string.pdf_description)
        )

        ok_button.setOnClickListener {
            functionOpenFile(fileName)
            d.dismiss()
        }
        d.show()

    }

    private fun functionOpenFile(fileName: String) {
        val path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            .toString() + "/" + MultiServiceConstants.m_doc + "/" + fileName

        val pdfFile = File(path)
        val path1 =
            FileProvider.getUriForFile(this, "com.nic.mparivahan.debug" + ".provider", pdfFile)
        Log.e("create pdf uri path==>", "" + path1)
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.setDataAndType(path1, MultiServiceConstants.application_pdf)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            startActivity(intent)
            //finish();
        } catch (e: java.lang.Exception) {
            Toast.makeText(
                this,
                langSession.getPrefsData(LanguageConstants.POPUP_PDF_ERROR, ""),
                Toast.LENGTH_LONG
            )
                .show()
        }
    }

    lateinit var dlDetails: DldetobjX

    private fun beforeProceed() {
        dlServicesViewModel = ViewModelProvider(
            this,
            DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        ).get(DlServicesViewModel::class.java)

        val randam_key2: Int =
            DlServicesUtilFields.getRandomIntegerBetweenRange(9999.0, 99999.0)
        val random_key: String =
            DlServicesUtilFields.generate_random_key(randam_key2).toString().trim()

        setProgressDialogVisibility(true)

        dlServicesViewModel.getDlDetailsServiceV1(
            this@ApplicationDetailsActivity,
            dlNo, formatdate(dob)
        )

        dlServicesViewModel.dlService_Livedata.observe(this) {
            setProgressDialogVisibility(false)
            try {
                if (it.dldetobj[0].errorcd == 0 || it.dldetobj[0].errorcd == 1) {
                    dlDetails = it.dldetobj[0]
                } else if (!DashUtils.is_Null(it.statusDesc)) {
                    pop_up_msg(it.statusDesc.toString())
                } else {
                    pop_up_msg("Something went wrong.")
                }
            } catch (e: Exception) {
                    pop_up_msg(MultiServiceConstants.Record_not_found)
                e.message?.let { it1 -> Log.d("DlServicesMainScreen_L", it1) }
                e.printStackTrace()
            }
        }

        dlServicesViewModel.getLastEndorsedRTO(this@ApplicationDetailsActivity, dlNo, dob)

        dlServicesViewModel.dlRto.observe(this) {
            try{
                if (it.status_code.equals(MultiServiceConstants.DZ) && it.status_desc.equals(
                        MultiServiceConstants.success
                    )
                ) {
                    var result = it.Result
                    if (result != null) {
                        lastEndorseRtoCode = result.get(0).rtoCode!!
                        lastEndorseStateCode = result.get(0).stCode!!
                        lastEndRTO = result[0].lastEndRTO.toString()
                        lastEndState = result[0].lastEndState.toString()

                    }
                }
            }catch (e : Exception){
                pop_up_msg(MultiServiceConstants.Service_temporarily_unavailable)
            }
        }

    }

    fun pop_up_msg(message: String) {
        sarathiCustomDailog(MPARIVHAN, message, 1, OKAY) {}
    }

    fun formatdate(fdate: String): String {
        var datetime: String = ""
        val inputFormat: java.text.DateFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
        val d = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }

    fun pop_up_msg_close(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK, MultiServiceConstants.OK
        )

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }


    private fun startPhotoActivity() {
        try {
            val intent = Intent(this, DlPhotoAndSignatureActivity::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, dlDetails.bioObj.bioMobileNo)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndRTO)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRtoCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)

            startActivity(intent)
            finish()
        } catch (e: Exception) {
        }

    }

    private fun startDocActivity() {
        try {
            val intent = Intent(this, DlDocActivity::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, dlDetails.bioObj.bioMobileNo)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndRTO)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRtoCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
            startActivity(intent)
            finish()
        } catch (e: Exception) {
        }
    }

    private fun startFeeActivity() {
        try {
            val intent = Intent(this, DLRenewalFeePaymentActivity::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, dlDetails.bioObj.bioMobileNo)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndRTO)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRtoCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
            startActivity(intent)
            finish()
        } catch (e: Exception) {
        }
    }

    private fun startSlotsActivity() {
        try {
            val intent = Intent(this, DlRenewalSlotsActivity::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, dlDetails.bioObj.bioMobileNo)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndRTO)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRtoCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
            startActivity(intent)
            finish()
        } catch (e: Exception) {
        }
    }

    private fun dlExpiredSlots() {
        try {
            val intent = Intent(this, DlExpireSlots::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, dlDetails.bioObj.bioMobileNo)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndRTO)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRtoCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
            startActivity(intent)
            finish()
        } catch (e: Exception) {
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE_READ_EXTERNAL_STORAGE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                downloadPDFDialog(this)
            }
        }
    }

    override fun onScreen(mCode: Int?, position: Int, trCode: Int) {

        when (mCode) {
            135 -> {
                when (trCode) {
                    551, 552, 553, 554, 559 -> {
                        startClPhotoActivity()
                    }

                    502, 504, 574 -> {
                        startLlPhotoActivity()
                    }

                    511 -> {
                        startDlPhotoActivity()
                    }

                    501, 509 -> {
                        startNewLLPhotoActivity()
                    }

                    else -> {
                        startPhotoActivity()
                    }
                }
            }

            123 -> {
                when (trCode) {
                    551, 552, 553, 554, 559 -> {
                        startClDocActivity()
                    }

                    502, 504, 574 -> {
                        startLlDocActivity()
                    }

                    511 -> {
                        startDlDocActivity()
                    }

                    501, 509 -> {
                        startNewLLDocActivity()
                    }

                    else -> {
                        startDocActivity()
                    }
                }
            }

            134 -> {
                when (trCode) {
                    551, 552, 553, 554, 559 -> {
                        startClFeeActivity()
                    }

                    502, 504, 574 -> {
                        startLlFeeActivity()
                    }

                    511 -> {
                        startDlFeeActivity()
                    }

                    501, 509 -> {
                        startNewLLFeeActivity()
                    }

                    else -> {
                        startFeeActivity()
                    }
                }

            }

            371 -> {
                when (trCode) {
                    551, 552, 553, 554, 559 -> {
                        startClSlotActivity()
                    }

                    502, 504, 574 -> {
                        startLlSlotActivity()
                    }

                    511 -> {
                        startDlSlotsActivity()
                    }

                    501, 509 -> {
                        startNewLLSlotActivity()
                    }
                    537->{
                        dlExpiredSlots()
                    }

                    else -> {
                        startSlotsActivity()
                    }
                }
            }

            133 -> {
                when (trCode) {
                    551, 552, 553, 554, 559 -> {
                        startClSlotActivity()
                    }

                    502, 504, 574 -> {
                        startLlSlotActivity()
                    }

                    511 -> {
                        startDlSlotsActivity()
                    }

                    501, 509 -> {
                        startNewLLSlotActivity()
                    }
                    537->{
                        dlExpiredSlots()
                    }
                    else -> {
                        startSlotsActivity()
                    }
                }
            }

            132 -> {
                when (trCode) {
                    551, 552, 553, 554, 559 -> {
                        startClSlotActivity()
                    }

                    502, 504, 574 -> {
                        startLlSlotActivity()
                    }

                    511 -> {
                        startDlSlotsActivity()
                    }

                    501, 509 -> {
                        startNewLLSlotActivity()
                    }
                    537->{
                        dlExpiredSlots()
                    }
                    else -> {
                        startSlotsActivity()
                    }
                }
            }

        }
    }

    private fun startNewLLSlotActivity() {

        try {
            val intent = Intent(this, LLSlots::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            //intent.putExtra("DL", dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, "NA")
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            intent.putExtra(MultiServiceConstants.aadharPhoto, "")
            startActivity(intent)
            finish()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun startNewLLFeeActivity() {
        try {
            val intent = Intent(this, LLFeePayment::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            //intent.putExtra("DL", dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, MultiServiceConstants.NA)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            intent.putExtra(MultiServiceConstants.aadharPhoto, "")
            startActivity(intent)
            finish()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun startNewLLDocActivity() {
        try {
            val intent = Intent(this, LLDocUpload::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            //intent.putExtra("DL", dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, "NA")
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            intent.putExtra(MultiServiceConstants.aadharPhoto, "")
            startActivity(intent)
            finish()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun startNewLLPhotoActivity() {
        try {
            val intent = Intent(this, LLPhotoSign::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            //intent.putExtra("DL", dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, MultiServiceConstants.NA)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            intent.putExtra(MultiServiceConstants.aadharPhoto, "")
            startActivity(intent)
            finish()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    @SuppressLint("SimpleDateFormat")
    fun changeDate(date: String): String {
        return try {
            val inputFormat = SimpleDateFormat(MultiServiceConstants.dd_slash)
            val outFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
            outFormat.format(inputFormat.parse(date))
        } catch (e: Exception) {
            e.printStackTrace()
            date
        }
    }

    private fun pop_up_pdf(message: String?, pdfUrl: String) {

        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            MultiServiceConstants.OK
        )


        ok_button.setOnClickListener {
            d.dismiss()
            try {
                var dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                        .toString() + "/" + MultiServiceConstants.m_doc + "/"
                } else {
                    Environment.getExternalStorageDirectory()
                        .toString() + "/" + MultiServiceConstants.m_doc + "/"
                }

                var pdfFile = File(dir_path)
                if (!pdfFile.exists()) {
                    pdfFile.mkdirs()
                }

                val numPdf: Long = System.currentTimeMillis()

                val fName = mBinding.applicationNo.text.toString()
                    .trim() + "_" + numPdf.toString() + MultiServiceConstants.pdf_dot
                val newFileValue = File(dir_path + fName)

                if (!newFileValue.exists()) {
                    val pdfAsBytes: ByteArray =
                        Base64.decode(pdfUrl, Base64.DEFAULT)
                    val os = FileOutputStream(newFileValue)
                    os.write(pdfAsBytes)
                    os.flush()
                    os.close()
                }

                val path =
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                        .toString() + "/" + MultiServiceConstants.m_doc + mBinding.applicationNo.text.toString()
                        .trim() + "_" + numPdf.toString() + MultiServiceConstants.pdf_dot

                pdfFile = File(path)
                val path1 = FileProvider.getUriForFile(
                    this@ApplicationDetailsActivity,
                    BuildConfig.APPLICATION_ID + MultiServiceConstants.provider,
                    pdfFile
                )
                Log.e("create pdf uri path==>", "" + path1)
                try {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.setDataAndType(path1, MultiServiceConstants.application_pdf)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    startActivity(intent)
                    //finish();
                } catch (e: Exception) {
                }

            } catch (e: Exception) {
                pop_up_msg(MultiServiceConstants.Record_not_found)
            }
        }
        d.show()
    }

    private fun pop_up_pdf_1(message: String?, pdfUrl: String) {

        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            MultiServiceConstants.OK
        )


        ok_button.setOnClickListener {
            d.dismiss()
            try {
                var dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                        .toString() + "/" + MultiServiceConstants.m_doc + "/"
                } else {
                    Environment.getExternalStorageDirectory()
                        .toString() + "/" + MultiServiceConstants.m_doc + "/"
                }

                var pdfFile = File(dir_path)
                if (!pdfFile.exists()) {
                    pdfFile.mkdirs()
                }

                val numOne: Long = System.currentTimeMillis()

                val fName = mBinding.applicationNo.text.toString()
                    .trim() + "_" + numOne.toString() + MultiServiceConstants.pdf_dot
                val newFileValue = File(dir_path + fName)

                if (!newFileValue.exists()) {
                    val pdfAsBytes: ByteArray =
                        Base64.decode(pdfUrl, Base64.DEFAULT)
                    val os = FileOutputStream(newFileValue)
                    os.write(pdfAsBytes)
                    os.flush()
                    os.close()
                }

                val path =
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                        .toString() + "/" + MultiServiceConstants.m_doc + "/" + mBinding.applicationNo.text.toString()
                        .trim() + "_" + numOne.toString() + MultiServiceConstants.pdf_dot

                pdfFile = File(path)
                val path1 = FileProvider.getUriForFile(
                    this@ApplicationDetailsActivity,
                    BuildConfig.APPLICATION_ID + MultiServiceConstants.provider,
                    pdfFile
                )
                //Log.e("create pdf uri path==>", "" + path1)
                try {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.setDataAndType(path1, MultiServiceConstants.application_pdf)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    startActivity(intent)
                    //finish();
                } catch (e: Exception) {
                }

            } catch (e: Exception) {
                pop_up_msg(MultiServiceConstants.Record_not_found)
            }
        }
        d.show()
    }

    private fun pop_up_pdf2(message: String?, pdfUrl: String) {

        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            MultiServiceConstants.OK
        )


        ok_button.setOnClickListener {
            d.dismiss()
            try {
                var dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                        .toString() + "/" + MultiServiceConstants.m_doc + "/"
                } else {
                    Environment.getExternalStorageDirectory()
                        .toString() + "/" + MultiServiceConstants.m_doc + "/"
                }

                var pdfFile = File(dir_path)
                if (!pdfFile.exists()) {
                    pdfFile.mkdirs()
                }

                val num: Long = System.currentTimeMillis()

                val fName = mBinding.applicationNo.text.toString()
                    .trim() + "_" + num.toString() + MultiServiceConstants.pdf_dot
                val newFileValue = File(dir_path + fName)

                if (!newFileValue.exists()) {
                    val pdfAsBytes: ByteArray =
                        Base64.decode(pdfUrl, Base64.DEFAULT)
                    val os = FileOutputStream(newFileValue)
                    os.write(pdfAsBytes)
                    os.flush()
                    os.close()
                }

                val path =
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                        .toString() + "/" + MultiServiceConstants.m_doc + "/" + /*"my_pdf_file.pdf"*/mBinding.applicationNo.text.toString()
                        .trim() + "_" + num.toString() + MultiServiceConstants.pdf_dot

                pdfFile = File(path)
                val path1 = FileProvider.getUriForFile(
                    this@ApplicationDetailsActivity,
                    BuildConfig.APPLICATION_ID + MultiServiceConstants.provider,
                    pdfFile
                )
                Log.e("create pdf uri path==>", "" + path1)
                try {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.setDataAndType(path1, MultiServiceConstants.application_pdf)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    startActivity(intent)
                    //finish();
                } catch (e: Exception) {
                }

            } catch (e: Exception) {
                pop_up_msg(MultiServiceConstants.Record_not_found)
            }
        }
        d.show()
    }

    private fun startClDocActivity() {

        try {

            val intent = Intent(this, ClDocumentsUpload::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )


            intent.putExtra(
                MultiServiceConstants.clName,
                respBody.apdFirstName + " " + respBody.apdLastName
            )
            intent.putExtra(MultiServiceConstants.clPhoto, "")
            if (respBody.apdSwdFullName.isNullOrEmpty()) {
                intent.putExtra(MultiServiceConstants.fatherName, MultiServiceConstants.NA)
            } else {
                intent.putExtra(MultiServiceConstants.fatherName, respBody.apdSwdFullName)
            }

//            intent.putExtra(
//                "address",
//                respBody.apdPermAdd1 + " " + respBody.apdPermAdd2 + " " + respBody.apdPermAdd3
//            )
            intent.putExtra(
                MultiServiceConstants.address,
                respBody.apdPermAdd1 + " " + respBody.apdPermAdd2
            )
            intent.putExtra(
                MultiServiceConstants.issuing_authority,
                mBinding.rtoName.text.toString()
            )

            if (respBody.transReq!![0]!!.trRefLicvalidDt.isNullOrEmpty()) {
                intent.putExtra(MultiServiceConstants.validity, MultiServiceConstants.NA)
            } else {
                intent.putExtra(
                    MultiServiceConstants.validity,
                    respBody.transReq!![0]!!.trRefLicvalidDt!!.substring(0, 10)
                )
            }

            intent.putExtra(MultiServiceConstants.cl_Status, MultiServiceConstants.Active)

            startActivity(intent)
            finish()


        } catch (e: Exception) {
            //Log.d("errors_cl", e.localizedMessage)
        }
    }

    private fun startClPhotoActivity() {
        try {

            val intent = Intent(this, ClPhotoSignature::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )

            intent.putExtra(
                MultiServiceConstants.clName,
                respBody.apdFirstName + " " + respBody.apdLastName
            )
            intent.putExtra(MultiServiceConstants.clPhoto, "")
            if (respBody.apdSwdFullName.isNullOrEmpty()) {
                intent.putExtra(MultiServiceConstants.fatherName, MultiServiceConstants.NA)
            } else {
                intent.putExtra(MultiServiceConstants.fatherName, respBody.apdSwdFullName)
            }
            intent.putExtra(
                MultiServiceConstants.address,
                respBody.apdPermAdd1 + " " + respBody.apdPermAdd2
            )

//            intent.putExtra(
//                "address",
//                respBody.apdPermAdd1 + " " + respBody.apdPermAdd2 + " " + respBody.apdPermAdd3
//            )

            intent.putExtra(
                MultiServiceConstants.issuing_authority,
                mBinding.rtoName.text.toString()
            )

            if (respBody.transReq!![0]!!.trRefLicvalidDt.isNullOrEmpty()) {
                intent.putExtra(MultiServiceConstants.validity, MultiServiceConstants.NA)
            } else {
                intent.putExtra(
                    MultiServiceConstants.validity,
                    respBody.transReq!![0]!!.trRefLicvalidDt!!.substring(0, 10)
                )
            }

            intent.putExtra(MultiServiceConstants.cl_Status, MultiServiceConstants.Active)

            startActivity(intent)
            finish()

        } catch (e: Exception) {
        }
    }

    private fun startClFeeActivity() {
        try {

            val intent = Intent(this, ClFeePayment::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )

            intent.putExtra(
                MultiServiceConstants.clName,
                respBody.apdFirstName + " " + respBody.apdLastName
            )
            intent.putExtra(MultiServiceConstants.clPhoto, "")

            if (respBody.apdSwdFullName.isNullOrEmpty()) {
                intent.putExtra(MultiServiceConstants.fatherName, MultiServiceConstants.NA)
            } else {
                intent.putExtra(MultiServiceConstants.fatherName, respBody.apdSwdFullName)
            }

            intent.putExtra(
                MultiServiceConstants.address,
                respBody.apdPermAdd1 + " " + respBody.apdPermAdd2
            )
//            intent.putExtra(
//                "address",
//                respBody.apdPermAdd1 + " " + respBody.apdPermAdd2 + " " + respBody.apdPermAdd3
//            )
            intent.putExtra(
                MultiServiceConstants.issuing_authority,
                mBinding.rtoName.text.toString()
            )

            if (respBody.transReq!![0]!!.trRefLicvalidDt.isNullOrEmpty()) {
                intent.putExtra(MultiServiceConstants.validity, MultiServiceConstants.NA)
            } else {
                intent.putExtra(
                    MultiServiceConstants.validity,
                    respBody.transReq!![0]!!.trRefLicvalidDt!!.substring(0, 10)
                )
            }

            intent.putExtra(MultiServiceConstants.cl_Status, MultiServiceConstants.Active)
            startActivity(intent)
            finish()
        } catch (e: Exception) {
        }
    }

    private fun startClSlotActivity() {
        try {

            val intent = Intent(this, ClSots::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )

            intent.putExtra(
                MultiServiceConstants.clName,
                respBody.apdFirstName + " " + respBody.apdLastName
            )
            intent.putExtra(MultiServiceConstants.clPhoto, "")

            if (respBody.apdSwdFullName.isNullOrEmpty()) {
                intent.putExtra(MultiServiceConstants.fatherName, MultiServiceConstants.NA)
            } else {
                intent.putExtra(MultiServiceConstants.fatherName, respBody.apdSwdFullName)
            }


            //intent.putExtra("address",respBody.apdPermAdd1 + " " + respBody.apdPermAdd2 + " " + respBody.apdPermAdd3)
            intent.putExtra(
                MultiServiceConstants.address,
                respBody.apdPermAdd1 + " " + respBody.apdPermAdd2
            )
            intent.putExtra(
                MultiServiceConstants.issuing_authority,
                mBinding.rtoName.text.toString()
            )

            if (respBody.transReq!![0]!!.trRefLicvalidDt.isNullOrEmpty()) {
                intent.putExtra(MultiServiceConstants.validity, MultiServiceConstants.NA)
            } else {
                intent.putExtra(
                    MultiServiceConstants.validity,
                    respBody.transReq!![0]!!.trRefLicvalidDt!!.substring(0, 10)
                )
            }

            intent.putExtra(MultiServiceConstants.cl_Status, MultiServiceConstants.Active)

            startActivity(intent)
            finish()


        } catch (e: Exception) {
        }
    }

    private fun startLlDocActivity() {
        try {
            val intent = Intent(this, LlDocumentUpload::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)

            startActivity(intent)
            finish()

        } catch (e: Exception) {
        }
    }

    private fun startLlPhotoActivity() {
        try {
            val intent = Intent(this, LlPhotoSignature::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
            startActivity(intent)
            finish()

        } catch (e: Exception) {
        }
    }

    private fun startLlFeeActivity() {
        try {

            val intent = Intent(this, LlPayment::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
            startActivity(intent)
            finish()
        } catch (e: Exception) {
        }

    }

    private fun startLlSlotActivity() {
        try {

            val intent = Intent(this, LlSlots::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
            startActivity(intent)
            finish()


        } catch (e: Exception) {
        }

    }


    private fun startDlPhotoActivity() {
        try {
            val intent = Intent(this, DlPhotoSign::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, MultiServiceConstants.NA)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            startActivity(intent)
            finish()

        } catch (e: Exception) {
        }
    }

    private fun startDlDocActivity() {
        try {
            val intent = Intent(this, DlDocUpload::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, "NA")
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            startActivity(intent)
            finish()

        } catch (e: Exception) {
        }
    }

    private fun startDlFeeActivity() {
        try {
            val intent = Intent(this, DlFeePayment::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, MultiServiceConstants.NA)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            startActivity(intent)
            finish()

        } catch (e: Exception) {
        }
    }

    private fun startDlSlotsActivity() {
        try {
            val intent = Intent(this, DlSlots::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, app_no)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, MultiServiceConstants.NA)
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTO,
                mBinding.rtoName.text.toString().trim()
            )
            intent.putExtra(
                MultiServiceConstants.lastEndorsedRTOCode,
                mBinding.stateName.text.toString().trim()
            )
            startActivity(intent)
            finish()

        } catch (e: Exception) {
        }
    }


}