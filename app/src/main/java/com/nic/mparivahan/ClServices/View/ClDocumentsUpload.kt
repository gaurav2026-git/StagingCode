package com.nic.mparivahan.ClServices.View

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
import android.provider.MediaStore
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.github.dhaval2404.imagepicker.ImagePicker
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServicesMainScreens.ClDetailsTop
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlLog.DlLogUpdate
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityClDocumentsUploadBinding
import com.nic.mparivahan.dlservices.data.model.ApplFlowStatusListItem
import com.nic.mparivahan.dlservices.data.model.temp.DocumentListItem
import com.nic.mparivahan.dlservices.data.model.temp.InsertedDocBeanItem
import com.nic.mparivahan.dlservices.ui.DLServiceFinalSubmitedActivity
import com.nic.mparivahan.dlservices.ui.dms.DlDocVM
import com.nic.mparivahan.dlservices.utilities.*
import com.nic.mparivahan.Echallan.ProgressApplication
import com.nic.mparivahan.dlservices.RealPathUtil
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class ClDocumentsUpload : AppCompatActivity(), ClDocAdapter.ApplDocListItemListener {

    private lateinit var mBinding : ActivityClDocumentsUploadBinding
    private lateinit var viewModel: DlDocVM
    private lateinit var adapter: ClDocAdapter
    private lateinit var mApplNo: String
    private lateinit var mApplDob: String
    private lateinit var mApplStateCd: String

    private lateinit var lastEndorseRTOCode: String
    private lateinit var serviceCode: String

    lateinit var cameraPermission: Array<String>

    private var docItems: ArrayList<DocumentListItem?> = ArrayList()

    var dlNo: String? = ""
    var dob: String? = ""
    var Mobile_no: String? = ""
    var clPhoto: String? = ""
    var lastEndorseRto: String = ""
    var clName: String = ""
    var fatherName: String = ""
    var address: String = ""
    var cl_Status: String = ""
    var issuing_authority: String = ""
    var validity: String = ""

    lateinit var uri: Uri
    lateinit var mSessionmanger: UserSessionManager
    private var progress: Progress? = null
    private var mProgressApplication: ProgressApplication? = null

    private var dCodes: ArrayList<Int?> = ArrayList()
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession : SarthiSession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_cl_documents_upload)
        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_cl_documents_upload)

        viewModel = ViewModelProvider(this).get(DlDocVM::class.java)
        mBinding.lifecycleOwner = this
        mSessionmanger = UserSessionManager(this)
        langSession = LanguageKeySession(this)
        sarthiSession = SarthiSession(this@ClDocumentsUpload)
        cameraPermission = arrayOf(
            Manifest.permission.CAMERA,
            Manifest.permission.WRITE_EXTERNAL_STORAGE
        )

        initView()
        initViewModel()
        listener()
        multiService()

        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.headerLayout.mvvmBack.setOnClickListener {
            finish()
        }
    }

    private fun multiService() {
        try{
            mBinding.multiHead.serviceLabel.text = sarthiSession.getName()

            mBinding.multiHead.serviceLabelDl.paintFlags = mBinding.multiHead.serviceLabelDl.paintFlags or
                    Paint.UNDERLINE_TEXT_FLAG

            if(sarthiSession.getCode() == MultiServiceConstants.FFO){
                mBinding.multiHead.serviceLabelDl.visibility  = View.GONE
            }else{
                mBinding.multiHead.serviceLabelDl.visibility  = View.VISIBLE
            }

            mBinding.multiHead.serviceLabelDl.text = dlNo.toString().trim()

            mBinding.multiHead.serviceLabelDl.setOnClickListener {

                if(sarthiSession.getCode() != MultiServiceConstants.FFO){
                    try{
                        val intent = Intent(this, ClDetailsTop::class.java)
                        intent.putExtra(MultiServiceConstants.dlValue, dlNo)
                        intent.putExtra(MultiServiceConstants.dobValue, dob)
                        intent.putExtra(MultiServiceConstants.fatherName, fatherName)
                        intent.putExtra(MultiServiceConstants.clName, clName)
                        intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
                        intent.putExtra(MultiServiceConstants.address, address).toString()
                        intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
                        intent.putExtra(MultiServiceConstants.validity, validity).toString()
                        intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

                        startActivity(intent)

                    }catch (e : Exception){

                    }

                }
            }

        }catch (e : Exception){

        }

    }

    private fun initView() {

        if (intent != null) {
            try
            {
                mApplNo = intent.extras?.get(EXTRA_ST_SIGN_APPNO).toString()
                mApplDob = intent.extras?.get(EXTRA_ST_SIGN_DOB).toString()
                lastEndorseRTOCode = intent.extras?.get(MultiServiceConstants.lastEndorseRTOCode).toString()

                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
                clName = intent.getStringExtra(MultiServiceConstants.clName) as String
                fatherName = intent.getStringExtra(MultiServiceConstants.fatherName) as String
                address = intent.getStringExtra(MultiServiceConstants.address).toString()
                issuing_authority = intent.getStringExtra(MultiServiceConstants.issuing_authority).toString()
                validity = intent.getStringExtra(MultiServiceConstants.validity).toString()
                cl_Status = intent.getStringExtra(MultiServiceConstants.cl_Status).toString()
                clPhoto = intent.getStringExtra(MultiServiceConstants.clPhoto) as String

                mBinding.headerLayout.serviceLabel.text = sarthiSession.getName()
                mBinding.dlNoTxt.text = "CL No. : $dlNo"

                /*

                                if (clPhoto.isNullOrEmpty()) {
                                    mBinding.headerLayout.roundCardView.visibility = View.GONE
                                } else {
                                    mBinding.headerLayout.roundCardView.visibility = View.VISIBLE
                                    mBinding.headerLayout.ivReportTrafficViolationIcon.setImageBitmap(Utility.decodeBase64Bitmap(clPhoto))
                                }
                */

            } catch (e: Exception) {

            }
        }
        if (CheckConnection.checkForInternet(this)) {
            viewModel.checkApplStatus(mApplNo, mApplDob)

        } else {
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.kindly_check_your_internet_connection)),
                Toast.LENGTH_SHORT
            ).show()

        }

        viewModel.getApplStatus.observe(this) {
            try {
                if (it.responseMessage?.statusCode == 200) {

                    serviceCode = it.responseBody?.transReq?.get(0)?.trTrCd.toString()

                    val olaMast = it.responseBody?.olaMast
                    lastEndorseRTOCode = olaMast?.omOfficecd.toString()
                    mApplStateCd = olaMast?.omStCode.toString()

                    mBinding.applicationNumberTextview.text = mApplNo
                    mBinding.docApplDob.text = mApplDob

                    val date_value =
                        SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy, Locale.getDefault()).format(Date())
                    mBinding.docApplDate.text = date_value

                    mBinding.docApplName.text = it.responseBody?.apdFullName.toString()
                    mBinding.docApplFname.text = it.responseBody?.apdSwdFullName.toString()

                    if (mApplNo.isNotEmpty() && mApplStateCd.isNotEmpty()) {
                        if (CheckConnection.checkForInternet(this)) {
                            viewModel.getDocument(mApplNo, mApplStateCd, serviceCode, MultiServiceConstants.A)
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
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                            getString(R.string.kindly_check_your_internet_connection)),
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } else {
                pop_up_msg(langSession.getPrefsData(
                    LanguageConstants.LABEL_ATTACH_DOCUMENT,
                    getString(R.string.attach_doc)))
            }
        }

        mBinding.headerLayout.mvvmBack.setOnClickListener { onBackPressed() }

        mBinding.headerLayout.llHome.setOnClickListener {
//            val intent = Intent(this, DashBoard::class.java)
//            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
//            startActivity(intent)
//            finish()
        }

        mBinding.skippedUploadDoc.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                mBinding.skippedUploadDoc.setInProgress(true)
                viewModel.checkDlStatus(mApplNo, mApplDob)
            } else {
                Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)),
                    Toast.LENGTH_SHORT
                ).show()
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
                    pop_up_msg(it.responseBean?.developerMessage)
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
                    pop_up_msg(it.responseMessage?.developerMessage)
                }

            } catch (e: Exception) {

            }
        }

        viewModel.uploadDoc.observe(this) {
            try {
                mBinding.uploadDocuments.setInProgress(false)
                if (it?.statusCode == 200 && it?.responses?.get(0)!!.statusCode == 200) {

                    if (docItems.isNotEmpty())
                        docItems.clear()
                    viewModel.getDocument(mApplNo, mApplStateCd, serviceCode, "A")
                } else {
                    pop_up_msg(it?.responses?.get(0)!!.developerMessage)
                }
            } catch (e: Exception) {
            }
        }

        viewModel.getDlApplStatus.observe(this) {
            try {
                mBinding.skippedUploadDoc.setInProgress(false)
                if (it?.statusCode.equals(MultiServiceConstants.DZ)) {
                    if (it?.applStatusDetails?.isNotEmpty() == true) {
                        val applStatusDetails = it.applStatusDetails[0]
                        if (applStatusDetails?.applFlowStatusList?.isNotEmpty() == true) {
                            Log.e("before", applStatusDetails.applFlowStatusList.toString())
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
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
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
        if (CheckConnection.checkForInternet(this)) {
            viewModel.getInsertedDocument(mApplNo, mApplStateCd)
        } else {
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.kindly_check_your_internet_connection)),
                Toast.LENGTH_SHORT
            ).show()
        }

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

            adapter = ClDocAdapter(this, application, docItems, this)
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
        }

        if (status)
        {
            pop_up_msg_success(this, langSession.getPrefsData(
                LanguageConstants.LABEL_DOCUMENT_UPLOADED,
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


//        if (checkCameraPermission(this)) {
//            ImagePicker.with(this)
//                .cameraOnly()
//                .compress(600)
//                .crop()
//                .createIntent { intent ->
//                    startForProfileImageResult.launch(intent)
//                    setProgressDialogVisibility(true)
//
//                }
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
                }
            } catch (e: Exception) {

            }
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
                        Log.e("log", pdfBase64)
                        docItems[mPos]?.fileToUpload = pdfBase64
                        Log.e("log2", docItems[mPos]?.fileToUpload.toString())
                    } else {
                        val bitmap = MediaStore.Images.Media.getBitmap(this.contentResolver, uri)
                        val imgBase64 = comp(bitmap)
                        docItems[mPos]?.fileToUpload = imgBase64
                    }

                    adapter.notifyItemChanged(mPos)
                } else {
                    pop_up_msg(langSession.getPrefsData(
                        LanguageConstants.UPLOAD_FILE_TYPES,
                        getString(R.string.you_can_upload)))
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
            if (applFlowStatusList[i]!!.status == "Pending" && applFlowStatusList[i]!!.acCd != 455) {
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
            455 -> {
                pop_up_move(langSession.getPrefsData(
                    LanguageConstants.LABEL_E_SIGN,
                    getString(R.string.esign)))
            }
        }
    }

    private fun startPhotoActivity() {
        try {
            val intent = Intent(this, ClPhotoSignature::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)

            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)

            intent.putExtra(MultiServiceConstants.fatherName, fatherName)
            intent.putExtra(MultiServiceConstants.clName, clName)
            intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
            intent.putExtra(MultiServiceConstants.address, address).toString()
            intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
            intent.putExtra(MultiServiceConstants.validity, validity).toString()
            intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

            startActivity(intent)
            finish()

        } catch (e: Exception) {

        }
    }

    private fun startDocActivity() {
        try {
            val intent = Intent(this, ClDocumentsUpload::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)

            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)

            intent.putExtra(MultiServiceConstants.fatherName, fatherName)
            intent.putExtra(MultiServiceConstants.clName, clName)
            intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
            intent.putExtra(MultiServiceConstants.address, address).toString()
            intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
            intent.putExtra(MultiServiceConstants.validity, validity).toString()
            intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

            startActivity(intent)
            finish()

        } catch (e: Exception) {

        }
    }

    private fun startFeeActivity() {
        try {
            val intent = Intent(this, ClFeePayment::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)

            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)

            intent.putExtra(MultiServiceConstants.fatherName, fatherName)
            intent.putExtra(MultiServiceConstants.clName, clName)
            intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
            intent.putExtra(MultiServiceConstants.address, address).toString()
            intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
            intent.putExtra(MultiServiceConstants.validity, validity).toString()
            intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

            startActivity(intent)
            finish()

        } catch (e: Exception) {

        }
    }

    private fun startSlotsActivity() {
        try {
            val intent = Intent(this, ClSots::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)

            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)

            intent.putExtra(MultiServiceConstants.fatherName, fatherName)
            intent.putExtra(MultiServiceConstants.clName, clName)
            intent.putExtra(MultiServiceConstants.clPhoto, clPhoto)
            intent.putExtra(MultiServiceConstants.address, address).toString()
            intent.putExtra(MultiServiceConstants.issuing_authority, issuing_authority).toString()
            intent.putExtra(MultiServiceConstants.validity, validity).toString()
            intent.putExtra(MultiServiceConstants.cl_Status, cl_Status).toString()

            startActivity(intent)
            finish()

        } catch (e: Exception) {
        }
    }

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) mProgressApplication = ProgressApplication(this, R.string.please_wait_2, cancelable = true)
            mProgressApplication?.apply { if (visible) show() else dismiss() }
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        }
    }
}
