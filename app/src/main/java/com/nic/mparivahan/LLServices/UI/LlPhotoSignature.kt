package com.nic.mparivahan.LLServices.UI

import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.ImageDecoder
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.github.dhaval2404.imagepicker.ImagePicker
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServices.View.ClDocumentsUpload
import com.nic.mparivahan.ClServices.View.ClFeePayment
import com.nic.mparivahan.ClServices.View.ClPhotoSignature
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlLog.DlLogUpdate
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityClPhotoSignatureBinding
import com.nic.mparivahan.databinding.ActivityLlPhotoSignatureBinding
import com.nic.mparivahan.dlservices.data.model.ApplFlowStatusListItem
import com.nic.mparivahan.dlservices.ui.DLServiceFinalSubmitedActivity
import com.nic.mparivahan.dlservices.ui.photoandsign.DlPhotoAndSignVM
import com.nic.mparivahan.dlservices.ui.slots.DlRenewalSlotsActivity
import com.nic.mparivahan.dlservices.utilities.*
import com.nic.mparivahan.Echallan.ProgressApplication
import com.nic.mparivahan.LLMainScreen.LlDetails
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class LlPhotoSignature : AppCompatActivity() {

    private lateinit var cBinding: ActivityLlPhotoSignatureBinding
    private lateinit var viewModel: DlPhotoAndSignVM

    private lateinit var imgType: String
    private var mStatus: Int = -1

    private lateinit var mApplNo: String
    private lateinit var mApplDob: String
    private lateinit var mApplName: String
    private lateinit var mApplFather: String
    private lateinit var mApplRtoName: String
    private lateinit var lastEndorseRTOCode: String
    private lateinit var stateCode: String
    private lateinit var mApplStatus: String
    private lateinit var mAppdate: String

    private lateinit var serviceCode: String

    private var mApplPhoto: String = ""
    private var mApplSign: String = ""

    var dlNo: String? = ""
    var dob: String? = ""
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    var clPhoto: String = ""

    lateinit var app_date: String
    private var progress: Progress? = null

    lateinit var mSessionmanger: UserSessionManager
    lateinit var langSession: LanguageKeySession
    lateinit var sarathiSession: SarthiSession
    private var mProgressApplication: ProgressApplication? = null

    lateinit var llDetails: FetchLlDetails

    companion object {
        private const val IMAGE_CHOOSE = 1000;
        private const val PERMISSION_CODE = 1001;
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_ll_photo_signature)

        cBinding = DataBindingUtil.setContentView(this, R.layout.activity_ll_photo_signature)

        mSessionmanger = UserSessionManager(this)
        langSession = LanguageKeySession(this)
        sarathiSession = SarthiSession(this)

        LanguageChange.llPhotoSignature(this, cBinding)

        initView()
        initViewModel()
        listener()
        multiService()

        cBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }
    }

    private fun multiService() {
        cBinding.multiHead.serviceLabel.text = sarathiSession.getName()
        cBinding.multiHead.serviceLabelDl.paintFlags = cBinding.multiHead.serviceLabelDl.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG
        cBinding.multiHead.serviceLabelDl.text = dlNo!!.trim()

        cBinding.multiHead.serviceLabelDl.setOnClickListener {

            try{
                val intent = Intent(this, LlDetails::class.java)
                intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                startActivity(intent)
            }catch (e : Exception){

            }
        }

    }

    private fun initView() {

        viewModel = ViewModelProvider(this).get(DlPhotoAndSignVM::class.java)
        cBinding.lifecycleOwner = this

        if (intent != null) {

            try {
                mApplNo = intent.extras?.get(EXTRA_ST_SIGN_APPNO).toString()
                mApplDob = intent.extras?.get(EXTRA_ST_SIGN_DOB).toString()

                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String

                cBinding.headerLayout.serviceLabel.text = sarathiSession.getName()
                cBinding.dlNoTxt.text = "CL No. : $dlNo"

                /*
                                if (clPhoto.isNullOrEmpty()) {
                                    cBinding.headerLayout.roundCardView.visibility = View.GONE
                                } else {
                                    cBinding.headerLayout.roundCardView.visibility = View.VISIBLE
                                    cBinding.headerLayout.ivReportTrafficViolationIcon.setImageBitmap(Utility.decodeBase64Bitmap(clPhoto))
                                }
                */

                llDetails = intent.getSerializableExtra(MultiServiceConstants.LLDetails) as FetchLlDetails
            } catch (e: Exception) {

            }
        }

        app_date = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date())

        cBinding.applicationDate.text = app_date
        if (CheckConnection.checkForInternet(this)) {
            viewModel.checkApplStatus(mApplNo, mApplDob)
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


        viewModel.getApplStatus.observe(this) {
            try {
                if (it.responseMessage?.statusCode == 200) {

                    mApplName = it.responseBody?.apdFullName.toString()
                    mApplFather = it.responseBody?.apdSwdFullName.toString()

                    mAppdate =
                            if (formtDate(it.responseBody?.apdAppldt.toString()).isNotEmpty()) formtDate(
                                    it.responseBody?.apdAppldt.toString()
                            ) else it.responseBody?.apdAppldt.toString()
                    serviceCode = it.responseBody?.transReq?.get(0)?.trTrCd.toString()

                    val olaMast = it.responseBody?.olaMast

                    mApplRtoName =
                            olaMast?.omPostaladd1.toString() + " " + olaMast?.omPostaladd2.toString() + " " +
                                    olaMast?.omPostaladd3.toString()

                    lastEndorseRTOCode = olaMast?.omOfficecd.toString()

                    stateCode = olaMast?.omStCode.toString()

                    cBinding.applicationNumber.text = mApplNo
                    cBinding.dateOfBirth.text = mApplDob
                    cBinding.applicatnName.text = mApplName
                    cBinding.fathersName.text = mApplFather
                    cBinding.rtoName.text = mApplRtoName
                    mStatus = 0
                    if (CheckConnection.checkForInternet(this)) {
                        viewModel.getApplPhotoSignDetails(mApplNo, mApplDob, lastEndorseRTOCode)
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
            } catch (e: Exception) {

            }
        }

    }

    private fun initViewModel() {

        viewModel.dlApplPhotoSignDetails.observe(this) {
            try {
                if (it.responseMsg?.statusCode == 200) {
                    val bitmapPhoto = bitmap(it.photoDto?.photo.toString())
                    cBinding.uploadImage.setImageBitmap(bitmapPhoto)

                    val bitmapSign = bitmap(it.photoDto?.signature.toString())
                    cBinding.signatureImage.setImageBitmap(bitmapSign)

                }
            } catch (e: Exception) {
            }
        }

        viewModel.uploadApplPhotoSign.observe(this) {
            try {
                cBinding.uploadPhotosAndSign.setInProgress(false)
                if (it.statusCode?.equals(MultiServiceConstants.DZ) == true) {
                    pop_up_msg_success(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_PHOTO_SIGN_UPLOADED,
                            getString(R.string.photo_uploaded)
                        )
                    )
                    cBinding.skipped.visibility = View.VISIBLE
                    cBinding.uploadPhotosAndSign.visibility = View.GONE

                } else {

                    pop_up_msg(it?.statusDesc)
                }
            } catch (e: Exception) {

            }
        }

        viewModel.getDlApplStatus.observe(this) {
            try {
                cBinding.skipped.setInProgress(false)
                if (it?.statusCode.equals("00")) {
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
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")

        txt_dialog.text = message

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }

    private fun listener() {
        cBinding.photoCaptureButton.setOnClickListener {
            imgType = MultiServiceConstants.ZERO
            imageSelectionCamera()
        }
        cBinding.photoGalleryButton.setOnClickListener {
            imgType = MultiServiceConstants.ZERO
            chooseImageGallery()
        }
        cBinding.signCaptureButton.setOnClickListener {
            imgType = MultiServiceConstants.ONE
            imageSelectionCamera()
        }
        cBinding.signGalleryButton.setOnClickListener {
            imgType = MultiServiceConstants.ONE
            chooseImageGallery()
        }

        cBinding.uploadPhotosAndSign.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                if (mStatus != -1 && mApplPhoto.isNotEmpty() && mApplSign.isNotEmpty()) {
                    cBinding.uploadPhotosAndSign.setInProgress(true)
                    viewModel.uploadApplPhotoSign(
                        mApplNo,
                        mApplDob,
                        stateCode,
                        mApplPhoto,
                        mApplSign,
                        mStatus
                    )
                } else {
                    pop_up_msg(langSession.getPrefsData(LanguageConstants.PHOTO_SIGNATURE, ""))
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

        cBinding.headerLayout.mvvmBack.setOnClickListener {
            finish()
        }

        cBinding.headerLayout.llHome.setOnClickListener {
            val intent = Intent(this, DashBoard::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }


        cBinding.skipped.setOnClickListener {
            cBinding.skipped.setInProgress(true)
            viewModel.checkDlStatus(mApplNo, mApplDob)
        }

        cBinding.appArrowDown.setOnClickListener {
            cBinding.appArrowDown.visibility = View.GONE
            cBinding.appArrowUp.visibility = View.VISIBLE
            cBinding.llBottomDesign.visibility = View.VISIBLE
        }

        cBinding.appArrowUp.setOnClickListener {
            cBinding.appArrowUp.visibility = View.GONE
            cBinding.appArrowDown.visibility = View.VISIBLE
            cBinding.llBottomDesign.visibility = View.GONE
        }

        cBinding.appInsArrowDown.setOnClickListener {
            cBinding.appInsArrowDown.visibility = View.GONE
            cBinding.appInsArrowUp.visibility = View.VISIBLE
            cBinding.llInstructions.visibility = View.VISIBLE
        }

        cBinding.appInsArrowUp.setOnClickListener {
            cBinding.appInsArrowUp.visibility = View.GONE
            cBinding.appInsArrowDown.visibility = View.VISIBLE
            cBinding.llInstructions.visibility = View.GONE
        }

        cBinding.appPhotoArrowUp.setOnClickListener {
            cBinding.appPhotoArrowUp.visibility = View.GONE
            cBinding.appPhotoArrowDown.visibility = View.VISIBLE
            cBinding.llPhoto.visibility = View.GONE
        }

        cBinding.appPhotoArrowDown.setOnClickListener {
            cBinding.appPhotoArrowDown.visibility = View.GONE
            cBinding.appPhotoArrowUp.visibility = View.VISIBLE
            cBinding.llPhoto.visibility = View.VISIBLE
        }

        cBinding.specArrowDown.setOnClickListener {
            cBinding.specArrowDown.visibility = View.GONE
            cBinding.specArrowUp.visibility = View.VISIBLE
            cBinding.llSpecifications.visibility = View.VISIBLE
        }

        cBinding.specArrowUp.setOnClickListener {
            cBinding.specArrowUp.visibility = View.GONE
            cBinding.specArrowDown.visibility = View.VISIBLE
            cBinding.llSpecifications.visibility = View.GONE
        }
    }

    private fun imageSelectionCamera() {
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

                    when (imgType) {
                        "0" -> {
                            cBinding.uploadImage.setImageBitmap(bitmap)
                            mApplPhoto = base64(bitmap)
                        }
                        "1" -> {
                            cBinding.signatureImage.setImageBitmap(bitmap)
                            mApplSign = base64(bitmap)
                        }
                    }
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

    private fun chooseImageGallery() {
        if (checkStoragePermission(this)) {
            //  getDocLauncher.launch("image/*")
            ImagePicker.with(this)
                .galleryOnly()
                .compress(600)
                .crop()
                .createIntent { intent ->
                    getDocLauncher.launch(intent)
                    setProgressDialogVisibility(true)

                }
        }
    }

    var getDocLauncher =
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

                    when (imgType) {
                        MultiServiceConstants.ZERO -> {
                            cBinding.uploadImage.setImageBitmap(bitmap)
                            mApplPhoto = base64(bitmap)
                        }
                        MultiServiceConstants.ONE -> {
                            cBinding.signatureImage.setImageBitmap(bitmap)
                            mApplSign = base64(bitmap)
                        }
                    }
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

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            } else {
                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.PER_DENIED,
                        getString(R.string.permission)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            }
        } else if (requestCode == CheckPermission.RC_CAMERA_PERMISSION) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            } else {
                Toast.makeText(
                    this,
                    langSession.getPrefsData(LanguageConstants.GO_SETTINGS, ""),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun formtDate(fdate: String): String {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS+ZZ:ZZ")
        val d = SimpleDateFormat("dd-MM-yyyy")
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime.toString()
    }

    private fun setUpFlowList(applFlowStatusList: List<ApplFlowStatusListItem?>) {
        //val flowActionList = applFlowStatusList.sortedBy { it?.flowSlno }
        val flowActionList = applFlowStatusList

        var nextScreen: Int? = null
        for (i in applFlowStatusList.indices) {
            if (applFlowStatusList[i]!!.status == MultiServiceConstants.Pending && applFlowStatusList[i]!!.acCd != 455) {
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
                pop_up_move(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_E_SIGN,
                        getString(R.string.esign)
                    )
                )
            }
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
            val intent = Intent(this, DashBoard::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
        d.show()
    }

    private fun startPhotoActivity() {
        try {
            val intent = Intent(this, LlPhotoSignature::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)

            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)

            startActivity(intent)
            finish()

        } catch (e: Exception) {

        }
    }

    private fun startDocActivity() {
        try {
            val intent = Intent(this, LlDocumentUpload::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)

            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)

            startActivity(intent)
            finish()
        } catch (e: Exception) {
        }
    }

    private fun startFeeActivity() {
        try {
            val intent = Intent(this, LlPayment::class.java)

            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)

            startActivity(intent)
            finish()

        } catch (e: Exception) {
        }
    }

    private fun startSlotsActivity() {
        try {
            val intent = Intent(this, LlSlots::class.java)

            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)

            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)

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

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }
}