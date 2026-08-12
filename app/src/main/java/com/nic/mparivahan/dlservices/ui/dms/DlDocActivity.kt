package com.nic.mparivahan.dlservices.ui.dms

import android.Manifest
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.ImageDecoder
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.provider.MediaStore
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.github.dhaval2404.imagepicker.ImagePicker
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.documentUpload
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.View.DlServiceDetailsActivity
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlLog.DlLogUpdate
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.Echallan.ProgressApplication
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityDlStatusDocumentsBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.RealPathUtil
import com.nic.mparivahan.dlservices.data.model.ApplFlowStatusListItem
import com.nic.mparivahan.dlservices.data.model.temp.DocumentListItem
import com.nic.mparivahan.dlservices.data.model.temp.InsertedDocBeanItem
import com.nic.mparivahan.dlservices.ui.DLServiceFinalSubmitedActivity
import com.nic.mparivahan.dlservices.ui.payment.DLRenewalFeePaymentActivity
import com.nic.mparivahan.dlservices.ui.photoandsign.DlPhotoAndSignatureActivity
import com.nic.mparivahan.dlservices.ui.slots.DlExpireSlots
import com.nic.mparivahan.dlservices.ui.slots.DlRenewalSlotsActivity
import com.nic.mparivahan.dlservices.utilities.*
import java.io.ByteArrayOutputStream
import java.io.File
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class DlDocActivity : BaseActivity(), DocAdapter.ApplDocListItemListener {

    private lateinit var mBinding: ActivityDlStatusDocumentsBinding
    private lateinit var viewModel: DlDocVM
    private lateinit var adapter: DocAdapter
    private lateinit var mApplNo: String
    private lateinit var mApplDob: String
    private lateinit var mApplStateCd: String
    lateinit var dlDetails: DldetobjX

    private lateinit var lastEndorseRTOCode: String
    private lateinit var serviceCode: String

    lateinit var cameraPermission: Array<String>

    private var docItems: ArrayList<DocumentListItem?> = ArrayList()

    var dlNo: String? = ""
    var dob: String? = ""
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseStateCode: String = ""
    lateinit var uri: Uri

    lateinit var mSessionmanger: UserSessionManager

    private var progress: Progress? = null
    lateinit var apdApplicant: String

    private var dCodes: ArrayList<Int?> = ArrayList()
    lateinit var langSession: LanguageKeySession

    private var mProgressApplication: ProgressApplication? = null

    // Multi Service Changes
    lateinit var sarthiSession: SarthiSession
    lateinit var multiListName: ArrayList<String>
    var bioRecGenesis: String? = ""
    lateinit var listHeaderSteps: ArrayList<String>
    var allowAddrChangeAtDlservReqst: String? = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_dl_status_documents)

        documentUpload(this,mBinding)
        sarthiSession = SarthiSession(this)

        viewModel = ViewModelProvider(this).get(DlDocVM::class.java)
        mBinding.lifecycleOwner = this
        mSessionmanger = UserSessionManager(this)
        langSession = LanguageKeySession(this)

        cameraPermission = arrayOf(
                Manifest.permission.CAMERA,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
        )

        initView()
        initViewModel()
        listener()

        mBinding.txtViewDetails.paintFlags =  mBinding.txtViewDetails.paintFlags or Paint.UNDERLINE_TEXT_FLAG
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
            startActivity(intent)
        }

        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {

            try {
                multiListName = intent.getSerializableExtra(MultiServiceConstants.multiList) as ArrayList<String>
                listHeaderSteps =  intent.getSerializableExtra(MultiServiceConstants.listHeaderSteps) as ArrayList<String>

                if (listHeaderSteps.size == 1) {
                    mBinding.multiHead.serviceLabel.text = listHeaderSteps[0]
                    mBinding.multiHead.plusIcons.visibility = View.GONE
                } else {
                    mBinding.multiHead.serviceLabel.text = langSession.getPrefsData(
                            LanguageConstants.dl_services,  getString(R.string.dl_services))!!
                    mBinding.multiHead.plusIcons.visibility = View.GONE
                    mBinding.multiHead.serviceLabel.paintFlags =
                            mBinding.multiHead.serviceLabel.paintFlags or
                                    Paint.UNDERLINE_TEXT_FLAG
                }
            } catch (e: Exception) {
                //Log.e("click_error_getting", e.localizedMessage)
            }
        } else {
            mBinding.multiHead.serviceLabel.text = sarthiSession.getName()
        }

        mBinding.multiHead.serviceLabel.setOnClickListener {

            try {
                if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {

                    if(listHeaderSteps.size > 1){

                        val d = Dialog(this)
                        d.setContentView(R.layout.layout_multi)
                        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


                        val service_label_cross = d.findViewById(R.id.service_label_cross) as ImageView
                        val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
                        val service_label_list = d.findViewById(R.id.service_label_list) as TextView
                        val service_label_list_serial =
                                d.findViewById(R.id.service_label_list_serial) as TextView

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

                }
            } catch (e: Exception) {
                //Log.e("click_error", e.localizedMessage)
            }

        }

        // Multi Service Changes
        if (Contstant.Nexgendebug) {
            mBinding.headerLayout.llLl.visibility = View.GONE
            mBinding.multiHead.mvvmHeaderInner.visibility = View.VISIBLE
            mBinding.dlNoTxt.visibility = View.GONE
            mBinding.txtViewDetails.visibility = View.GONE
            mBinding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
            mBinding.multiHead.serviceLabelDl.paintFlags =  mBinding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        } else {
            // mBinding.headerLayout.headerFile.visibility = View.VISIBLE
            mBinding.multiHead.mvvmHeaderInner.visibility = View.GONE
            mBinding.dlNoTxt.visibility = View.VISIBLE
            mBinding.txtViewDetails.visibility = View.VISIBLE
            mBinding.headerLayout.serviceLabel.text = sarthiSession.getName()
        }
    }

    private fun initView() {
        var sarthiSession = SarthiSession(this)

        if (intent != null) {

            try {
                mApplNo = intent.extras?.get(EXTRA_ST_SIGN_APPNO).toString()
                mApplDob = intent.extras?.get(EXTRA_ST_SIGN_DOB).toString()
                lastEndorseRTOCode = intent.extras?.get(MultiServiceConstants.lastEndorseRTOCode).toString()

                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
                lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
                lastEndorseState = intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
                lastEndorseStateCode = intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String
                dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX

                dlDetails = intent.extras?.getSerializable(EXTRA_ST_DL_DETAILS) as DldetobjX

                if(dlDetails.bioObj.bioDlno.isNullOrEmpty()){
                    if(dlNo!= null){
                        mBinding.dlNoTxt.text = langSession.getPrefsData(LanguageConstants.DL_NO, MultiServiceConstants.dlno) + " " + dlNo
                    }
                }else{

                    mBinding.dlNoTxt.text = langSession.getPrefsData(LanguageConstants.DL_NO,MultiServiceConstants.dlno) + " " + dlDetails.bioObj.bioDlno
                }

                if (dlDetails.bioImgObj?.biPhoto.isNullOrEmpty()) {
                    mBinding.headerLayout.roundCardView.visibility = View.INVISIBLE
                } else {
                    mBinding.headerLayout.roundCardView.visibility = View.VISIBLE
                    mBinding.headerLayout.ivReportTrafficViolationIcon.setImageBitmap(Utility.decodeBase64Bitmap(dlDetails.bioImgObj?.biPhoto))
                }
            } catch (e: Exception) {

            }
        }
        if (CheckConnection.checkForInternet(this)) {
            viewModel.checkApplStatus(mApplNo, mApplDob)

        } else {
            Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                            getString(R.string.kindly_check_your_internet_connection)),
                    Toast.LENGTH_SHORT
            ).show()

        }

        viewModel.getApplStatus.observe(this) {
            try {
                if (it.responseMessage?.statusCode == 200) {

                    apdApplicant = it.responseBody?.apdApplicantCatg!!
                    serviceCode = it.responseBody?.transReq?.get(0)?.trTrCd.toString()

                    val olaMast = it.responseBody?.olaMast
                    lastEndorseRTOCode = olaMast?.omOfficecd.toString()
                    mApplStateCd = olaMast?.omStCode.toString()

                    mBinding.applicationNumberTextview.text = mApplNo
                    mBinding.docApplDob.text = mApplDob

                    val date_value =  SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy, Locale.getDefault()).format(Date())
                    mBinding.docApplDate.text = date_value

                    mBinding.docApplName.text = it.responseBody?.apdFullName.toString()
                    mBinding.docApplFname.text = it.responseBody?.apdSwdFullName.toString()

                    if (mApplNo.isNotEmpty() && mApplStateCd.isNotEmpty()) {
                        if (CheckConnection.checkForInternet(this)) {
                            viewModel.getDocument(mApplNo, mApplStateCd, serviceCode, apdApplicant)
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

            } catch (e: Exception) {
                //Log.d("dldoc", e.localizedMessage)
            }
        }

        mBinding.uploadListRv.layoutManager = LinearLayoutManager(this)
        mBinding.uploadListRv.setHasFixedSize(true)

        mBinding.appArrowDown.setOnClickListener {
            mBinding.appArrowDown.visibility = View.GONE
            mBinding.appArrowUp.visibility = View.VISIBLE
            mBinding.llAppLayout.visibility = View.VISIBLE
        }

        mBinding.appArrowUp.setOnClickListener {
            mBinding.appArrowUp.visibility = View.GONE
            mBinding.appArrowDown.visibility = View.VISIBLE
            mBinding.llAppLayout.visibility = View.GONE
        }
    }

    private fun listener() {
        mBinding.uploadDocuments.setOnClickListener {

            if (docItems.isNotEmpty() && isValidRequest()) {
                mBinding.uploadDocuments.setInProgress(true)
                if (CheckConnection.checkForInternet(this)) {
                    viewModel.uploadDocument(lastEndorseRTOCode, docItems)
                } else {
                    Toast.makeText(
                            applicationContext,
                            langSession.getPrefsData(LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                    getString(R.string.kindly_check_your_internet_connection)),
                            Toast.LENGTH_SHORT
                    ).show()

                }

            } else {
                showSnackBarQuick(langSession.getPrefsData(LanguageConstants.LABEL_ATTACH_DOCUMENT,
                        getString(R.string.attach_doc)), mBinding.root)
            }
        }
        mBinding.headerLayout.mvvmBack.setOnClickListener { onBackPressed() }

        mBinding.skippedUploadDoc.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                mBinding.skippedUploadDoc.setInProgress(true)
                viewModel.checkDlStatus(mApplNo, mApplDob)
            } else {
                Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)),
                        Toast.LENGTH_SHORT
                ).show()
            }

        }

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
                if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                    intent.putExtra(MultiServiceConstants.multiList, multiListName)
                    intent.putExtra(MultiServiceConstants.listHeaderSteps, listHeaderSteps)
                }

                startActivity(intent)

            } catch (e: Exception) {
            }
        }
    }

    private fun isValidRequest(): Boolean {
        docItems.forEach {
            if (it?.isBrowseStatus == true)
                return true
        }
        return false
    }

    private fun initViewModel() {
        mBinding.shimmerViewContainer.startShimmerAnimation()

        viewModel.dlDocStatus.observe(this) {
            try {
                if (it.responseBean?.statusCode == 200) {
                    if (it.documentList?.isNotEmpty() == true) {
                        updateList(it.documentList)
                    }
                } else {
                }

                viewModel.getCustomDocument(mApplNo, mApplStateCd, serviceCode)

            } catch (e: Exception) {
            }
        }

        viewModel.dlCustomDocStatus.observe(this) {
            try {
                if (it.responseBean?.statusCode == 200) {
                    if (it.documentList?.isNotEmpty() == true) {

                        if (it.dCodes.isNullOrEmpty()) {
                        } else {
                            for (d in it.dCodes) {
                                dCodes.add(d)
                            }
                        }

                        customizeList(it.documentList)
                    } else {
                        viewModel.getInsertedDocument(mApplNo, mApplStateCd)
                    }
                } else {
                    mBinding.uploadDocuments.visibility = View.GONE
                    showSnackBarQuick(it.responseBean?.developerMessage, mBinding.root)
                }

            } catch (e: Exception) {
            }
        }

        viewModel.dlInsertedDocStatus.observe(this) {
            try {
                if (it.responseMessage?.statusCode == 200) {
                    if (it.insertedDocBean?.isNotEmpty() == true) {
                        insertedList(it.insertedDocBean)
                    } else {
                        setUpList()
                    }
                } else {
                    showSnackBarQuick(it.responseMessage?.developerMessage, mBinding.root)
                }

            } catch (e: Exception) {

            }
        }

        viewModel.uploadDoc.observe(this) {
            try {
                mBinding.uploadDocuments.setInProgress(false)
                if (it?.statusCode == 200 && it?.responses?.get(0)!!.statusCode == 200) {
                    //    alertForProceed()
                    if (docItems.isNotEmpty())
                        docItems.clear()
                    viewModel.getDocument(mApplNo, mApplStateCd, serviceCode, apdApplicant)
                } else {
                    pop_up_msg(it?.responses?.get(0)!!.developerMessage)
                }
            } catch (e: Exception) {
            }
        }

        viewModel.getDlApplStatus.observe(this) {
            try {
                mBinding.skippedUploadDoc.setInProgress(false)
                if (it?.statusCode.equals("00")) {
                    if (it?.applStatusDetails?.isNotEmpty() == true) {
                        val applStatusDetails = it.applStatusDetails[0]
                        if (applStatusDetails?.applFlowStatusList?.isNotEmpty() == true) {
                         //   Log.e("before", applStatusDetails.applFlowStatusList.toString())
                            setUpFlowList(applStatusDetails.applFlowStatusList)
                        }
                    }
                }
            } catch (e: Exception) {
            }
        }

    }

    fun pop_up_msg_success(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.doc_uploading_diloge_ui)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.window?.attributes?.windowAnimations = R.style.PauseDialogAnimation

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK,
                context.getString(R.string.ok_txt))

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    private fun updateList(documentList: List<DocumentListItem?>) {
        documentList.forEach {
            it?.application_no = mApplNo
            it?.stateCode = mApplStateCd
            it?.transationCode = serviceCode

            docItems.add(it)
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

    private fun pop_up_move(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            val intent = Intent(this, DashBoard::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
        d.show()
    }

    private fun customizeList(documentList: List<DocumentListItem?>) {
        documentList.forEach {
            var flag = 0
            docItems.forEach { it2 ->
                if (it?.id == it2?.id) {
                    flag = 1
                }
            }
            if (flag == 0) {
                it?.application_no = mApplNo
                it?.stateCode = mApplStateCd
                it?.transationCode = serviceCode

                docItems.add(it)
            }

        }
        removeDCodes()
        if (CheckConnection.checkForInternet(this)) {
            viewModel.getInsertedDocument(mApplNo, mApplStateCd)
        } else {
            Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                            getString(R.string.kindly_check_your_internet_connection)),
                    Toast.LENGTH_SHORT
            ).show()
        }

    }

    private fun removeDCodes() {

    }

    private fun insertedList(documentList: List<InsertedDocBeanItem?>?) {
        try {
            if (documentList != null) {
                for (items in documentList) {

                    if (items?.remarks.isNullOrEmpty())
                    {

                        docItems.forEach {

                            if (it != null && items != null) {

                                try {
                                    if (it.id.equals(items.docCode.toString(), true)) {
                                        it.proofCode = items.proofCode.toString()
                                        it.docCode = items.docCode.toString()
                                        it.docName = items.docName
                                        it.proofName = items.proofName
                                        it.fileNmae = items.fileNmae
                                        it.docURL = items.docURL
                                        it.docNo = items.docNo
                                        it.issueAuthDesg = items.issueAuthDesg
                                        it.issueDate = items.issueDate
                                        it.contactNo = items.contactNo
                                        it.isDocInsertedStatus = true
                                        it.reuploaded = items.reuploaded
                                        it.verifyStatus = items.verifyStatus
                                        it.docStatus = items.docStatus
                                        // if (it?.putUpCase == null){
                                        it.isPutUpCase = items.putUpCase
                                        //}
                                        it.remarks = items.remarks
                                        it.docseqNo = items.docseqNo.toString()
                                    }
                                } catch (e: Exception) {
                                }
                            }
                        }
                    }
                }
            }

            ifAllDocUploadedSituation(docItems)
            setUpList()
        } catch (e: Exception) {
        }
    }

    private fun setUpList() {
        try {
            if (docItems.size > 0) {
                val newDocItemWithoutDublicate = docItems.toSet().toList()
                docItems.clear()
                docItems.addAll(newDocItemWithoutDublicate)
            }

            mBinding.shimmerViewContainer.stopShimmerAnimation()
            mBinding.shimmerViewContainer.visibility = View.GONE

            adapter = DocAdapter(this, application, docItems, this)
            mBinding.uploadListRv.adapter = adapter

            mBinding.buttonLayoutButton.visibility = View.VISIBLE


            if (dCodes != null) {

                if(dCodes.size>0){

                    for (i in 0 until dCodes.size) {

                        var idVal = dCodes[i]?.toString()

                        for (j in 0 until docItems.size) {
                            if(j < docItems.size) {
                                if (idVal == docItems[j]?.id.toString()) {
                                    adapter.removeItem(j)
                                }
                            }
                        }
                    }

                    if(docItems.size>0){
                        mBinding.buttonLayoutButton.visibility = View.VISIBLE
                    }else{
                        mBinding.buttonLayoutButton.visibility = View.GONE
                    }
                }
            }
        } catch (e: Exception) {
        }
    }

    private fun ifAllDocUploadedSituation(docItems: java.util.ArrayList<DocumentListItem?>) {
        var status = true
        docItems.forEach {
            if (it?.isDocInsertedStatus != true)
                status = false
            if (it?.remarks!= null)
                status = false
//            else if (it.reuploaded.equals("Y"))
//                status = false
        }
        if (status)
        {
            //pop_up_msg_success(this, "Documents has been uploaded successfully.")
            pop_up_msg_success(this, langSession.getPrefsData(LanguageConstants.LABEL_DOCUMENT_UPLOADED,
                    getString(R.string.doc_uploaded)))
            viewModel.uploadDocFlow(mApplNo, serviceCode, mApplStateCd, lastEndorseRTOCode)
            mBinding.uploadDocuments.visibility = View.GONE
            mBinding.skippedUploadDoc.visibility = View.VISIBLE
        }
    }

    var mPos: Int = -1
    override fun onCaptureDoc(pos: Int, item: DocumentListItem) {
        this.mPos = pos

        try {
            docItems[mPos]?.issueAuthDesg = item.issueAuthDesg
            docItems[mPos]?.issueDate = item.issueDate
            docItems[mPos]?.docNo = item.docNo
            docItems[mPos]?.contactNo = item.contactNo
        } catch (e: Exception) {
        }

        // Android 13 & Lower version
        if(!CheckPermission.checkCameraPerm(this))
        {
            if (checkCameraPermission(this))
            {
                ImagePicker.with(this)
                        .cameraOnly()
                        .compress(600)
                        .crop()
                        .createIntent { intent ->
                            startForProfileImageResult.launch(intent)
                            setProgressDialogVisibility(true)

                        }
            }
        }
        else
        {
            ImagePicker.with(this)
                    .cameraOnly()
                    .compress(600)
                    .crop()
                    .createIntent { intent ->
                        startForProfileImageResult.launch(intent)
                        setProgressDialogVisibility(true)

                    }
        }


        // TIll Android 12
//        if (checkCameraPermission(this)) {
//            ImagePicker.with(this)
//                    .cameraOnly()
//                    .compress(600)
//                    .crop()
//                    .createIntent { intent ->
//                        startForProfileImageResult.launch(intent)
//                        setProgressDialogVisibility(true)
//
//                    }
//        }
    }

    private val startForProfileImageResult =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result: ActivityResult ->
                try {
                    val resultCode = result.resultCode
                    val data = result.data

                    if (resultCode == Activity.RESULT_OK) {
                        val uri = data?.data!!
                        val bitmap: Bitmap
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                            bitmap =
                                    ImageDecoder.decodeBitmap(
                                            ImageDecoder.createSource(
                                                    contentResolver,
                                                    uri!!
                                            )
                                    )
                        } else {
                            bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri)
                        }
                        val f = File(RealPathUtil.getRealPath(this, uri))

                        docItems[mPos]?.isBrowseStatus = true
                        docItems[mPos]?.uRI = uri
                        docItems[mPos]?.fileNmae = f.name

                        val imgBase64 = bitmap?.let {
                            comp(it)
                        }
                        if (imgBase64 != null) {
                            docItems[mPos]?.fileToUpload = imgBase64
                        }
                        adapter.notifyItemChanged(mPos)
                        setProgressDialogVisibility(false)
                    } else if (resultCode == ImagePicker.RESULT_ERROR) {
                        setProgressDialogVisibility(false)

                        Toast.makeText(this, ImagePicker.getError(data), Toast.LENGTH_SHORT).show()
                    } else {
                        setProgressDialogVisibility(false)

                        //Toast.makeText(this, "Task Cancelled", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {

                }
            }

    /* var captureDocLauncher =
         registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
             try {
                 if (result.resultCode == RESULT_OK) {
                     val data: Intent? = result.data
                     val bitmap = data?.extras?.get("data") as Bitmap?
                     uri = getImageUri(applicationContext, bitmap)
                     //  CropImage.activity(uri).start(this@DlDocActivity)
                     // cropActivityResultlauncher.launch(null)
                     *//* val filename: String = getfileName(this, uri)
                     //val extension: String = getfileType(this, uri)
                     //if (fileExtension().contains(extension.trim())) {
                     docItems[mPos]?.isBrowseStatus = true
                     docItems[mPos]?.uRI = uri
                     docItems[mPos]?.fileNmae = filename

                     val imgBase64 = bitmap?.let {
                         comp(it)
                     }
                     if (imgBase64 != null) {
                         docItems[mPos]?.fileToUpload = imgBase64
                     }
                     adapter.notifyItemChanged(mPos)*//*
                }

            } catch (e: Exception) {

            }
        }*/

    fun getImageUri(inContext: Context, inImage: Bitmap?): Uri {
        val bytes = ByteArrayOutputStream()
        //inImage?.compress(Bitmap.CompressFormat.JPEG, 100, bytes)
        val title = MultiServiceConstants.img_ + System.currentTimeMillis()
        val path: String =
                MediaStore.Images.Media.insertImage(inContext.contentResolver, inImage, title, null)
        return Uri.parse(path)
    }

    override fun onBrowseDoc(pos: Int, item: DocumentListItem) {
        this.mPos = pos

        try {
            docItems[mPos]?.issueAuthDesg = item.issueAuthDesg
            docItems[mPos]?.issueDate = item.issueDate
            docItems[mPos]?.docNo = item.docNo
            docItems[mPos]?.contactNo = item.contactNo
        } catch (e: Exception) {
        }

        if (checkStoragePermission(this)) {
            getDocLauncher.launch("*/*")
        }
    }


    var getDocLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let { uri ->
            try {
                val filename: String =
                        getfileName(this, uri)
                val extension: String =
                        getfileType(this, uri)

                if (fileExtension().contains(extension.trim())) {
                    docItems[mPos]?.isBrowseStatus = true
                    docItems[mPos]?.uRI = uri
                    docItems[mPos]?.fileNmae = filename

                    if (extension.trim().equals(MultiServiceConstants.pdf, true)) {
                        val pdfBase64 = ConvertPdfToString(this, uri)
                  //      Log.e("log", pdfBase64)
                        docItems[mPos]?.fileToUpload = pdfBase64
                        Log.e("log2", docItems[mPos]?.fileToUpload.toString())
                    } else {
                        val bitmap = MediaStore.Images.Media.getBitmap(this.contentResolver, uri)
                        val imgBase64 = comp(bitmap)
                        docItems[mPos]?.fileToUpload = imgBase64
                    }

                    adapter.notifyItemChanged(mPos)
                } else {
                    showSnackBarQuick(langSession.getPrefsData(LanguageConstants.UPLOAD_FILE_TYPES,
                            getString(R.string.you_can_upload)), mBinding.root )
                }

            } catch (e: Exception) {

            }
        }
    }


    override fun onDelete(pos: Int) {

        docItems[pos]?.isBrowseStatus = false
        docItems[pos]?.uRI = null
        docItems[pos]?.fileNmae = ""
        /* docItems[pos]?.issueAuthDesg = ""
         docItems[pos]?.issueDate = ""
         docItems[pos]?.docNo = ""*/
        adapter.notifyItemChanged(pos)
    }

    fun fileExtension(): ArrayList<String> {
        val fileExtension: ArrayList<String> = ArrayList()

        fileExtension.add(MultiServiceConstants.JPEG)
        fileExtension.add(MultiServiceConstants.JPG)
        fileExtension.add(MultiServiceConstants.PDF)
        fileExtension.add(MultiServiceConstants.jpeg)
        fileExtension.add(MultiServiceConstants.jpg_)
        fileExtension.add(MultiServiceConstants.pdf)
        fileExtension.add(MultiServiceConstants.PNG)
        fileExtension.add(MultiServiceConstants.png)

        return fileExtension
    }

    private fun setUpFlowList(applFlowStatusList: List<ApplFlowStatusListItem?>) {
        //val flowActionList = applFlowStatusList.sortedBy { it?.flowSlno }
        val flowActionList = applFlowStatusList

        var nextScreen: Int? = null
        for (i in applFlowStatusList.indices) {
            if (applFlowStatusList[i]!!.status == MultiServiceConstants.Pending) {
                nextScreen = applFlowStatusList[i]!!.acCd
                break
            }
        }

        if (nextScreen == null) {
            val goToFinalStep = DLServiceFinalSubmitedActivity()
            goToFinalStep.start(this)
        } else {
            try {
                DlLogUpdate.DlLogUpdateService(
                        this,
                        mApplDob,
                        mApplNo.toLong(),
                        Integer.parseInt(mSessionmanger.getID()),
                        dob!!,
                        dlNo!!,
                        lastEndorseRTOCode
                )
            } catch (e: Exception) {

            }
            onAppFlowAction(nextScreen)
        }
    }

    fun onAppFlowAction(acCd: Int?) {
        when (acCd) {
            135 -> {
                startPhotoActivity()
            }
            134 -> {
                startFeeActivity()
            }
            123 -> {
                startDocActivity()
            }
            371 -> {
                startSlotsActivity()
            }
            133 -> {
                startSlotsActivity()
            }
            455 -> {
                //pop_up_move("Next process is E-Sign Document")
                pop_up_move(langSession.getPrefsData(LanguageConstants.LABEL_E_SIGN,
                        getString(R.string.esign)))
            }
        }
    }

    /*
        fun onAppFlowAction(item: ApplFlowStatusListItem) {
            when (item.acCd) {
                135 -> {
                    startPhotoActivity()
                }
                134 -> {
                    startFeeActivity()
                }
                123 -> {
                    startDocActivity()
                }
                371 -> {
                    startSlotsActivity()
                }
            	133 -> {
                	startSlotsActivity()
            	}
                455 -> {
                    pop_up_move("Next process is E-Sign Document")
                }
            }
        }
    */

    private fun startPhotoActivity() {
        try {
            val intent = Intent(this, DlPhotoAndSignatureActivity::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)

            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                intent.putExtra(MultiServiceConstants.multiList, multiListName)
                intent.putExtra(MultiServiceConstants.listHeaderSteps, listHeaderSteps)
            }

            startActivity(intent)
            finish()

        } catch (e: Exception) {

        }
    }

    private fun startDocActivity() {
        try {
            val intent = Intent(this, DlDocActivity::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)

            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                intent.putExtra(MultiServiceConstants.multiList, multiListName)
                intent.putExtra(MultiServiceConstants.listHeaderSteps, listHeaderSteps)
            }
            startActivity(intent)
            finish()

        } catch (e: Exception) {

        }
    }

    private fun startFeeActivity() {
        try {
            val intent = Intent(this, DLRenewalFeePaymentActivity::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)

            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                intent.putExtra(MultiServiceConstants.multiList, multiListName)
                intent.putExtra(MultiServiceConstants.listHeaderSteps, listHeaderSteps)
            }

            startActivity(intent)
            finish()

        } catch (e: Exception) {

        }
    }

    private fun startSlotsActivity() {
        if(sarthiSession.getCode() == MultiServiceConstants.FT_SEVEN){
            try {
                val intent = Intent(this, DlExpireSlots::class.java)
                intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
                intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
                intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)

                intent.putExtra(MultiServiceConstants.DL, dlNo)
                intent.putExtra(MultiServiceConstants.dob, dob)
                intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
                intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
                intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
                intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
                intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
                intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)

                if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                    intent.putExtra(MultiServiceConstants.multiList, multiListName)
                    intent.putExtra(MultiServiceConstants.listHeaderSteps, listHeaderSteps)
                }

                startActivity(intent)
                finish()

            } catch (e: Exception) {
            }
        }else{
            try {
                val intent = Intent(this, DlRenewalSlotsActivity::class.java)
                intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
                intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
                intent.putExtra(EXTRA_ST_DL_DETAILS, dlDetails)

                intent.putExtra(MultiServiceConstants.DL, dlNo)
                intent.putExtra(MultiServiceConstants.dob, dob)
                intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
                intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
                intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
                intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
                intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
                intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)

                if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                    intent.putExtra(MultiServiceConstants.multiList, multiListName)
                    intent.putExtra(MultiServiceConstants.listHeaderSteps, listHeaderSteps)
                }

                startActivity(intent)
                finish()

            } catch (e: Exception) {
            }
        }
    }

    fun formtDate(fdate: String?): String? {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat(MultiServiceConstants.YMD_HMS)
        val d = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }

    /*
        private fun setProgressDialogVisibility(visible: Boolean) {
            try {
                if (visible) progress = Progress(this, R.string.please_wait, cancelable = true)
                progress?.apply { if (visible) show() else dismiss() }
            } catch (e: WindowManager.BadTokenException) {
                e.printStackTrace()
            }
        }
    */

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) mProgressApplication = ProgressApplication(this, R.string.please_wait_2, cancelable = true)
            mProgressApplication?.apply { if (visible) show() else dismiss() }
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        }
    }}