package com.nic.mparivahan.NewDlScreen.DlAcknow

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.ImageDecoder
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.github.dhaval2404.imagepicker.ImagePicker
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServices.View.ClPhotoSignature
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.DlLog.DlLogUpdate
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.Echallan.ProgressApplication
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityDlPhotoSignBinding
import com.nic.mparivahan.dlservices.data.model.ApplFlowStatusListItem
import com.nic.mparivahan.dlservices.ui.DLServiceFinalSubmitedActivity
import com.nic.mparivahan.dlservices.ui.photoandsign.DlPhotoAndSignVM
import com.nic.mparivahan.dlservices.utilities.*
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class DlPhotoSign : AppCompatActivity() {

    private lateinit var mBinding: ActivityDlPhotoSignBinding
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
    private var mProgressApplication: ProgressApplication? = null

    companion object {
        private const val IMAGE_CHOOSE = 1000;
        private const val PERMISSION_CODE = 1001;
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dl_photo_sign)

        mBinding = ActivityDlPhotoSignBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        mSessionmanger = UserSessionManager(this)
        langSession = LanguageKeySession(this)

        initView()
        initViewModel()
        listener()

    }

    @SuppressLint("SetTextI18n")
    private fun initView() {
        var sarthiSession = SarthiSession(this)

        viewModel = ViewModelProvider(this).get(DlPhotoAndSignVM::class.java)
        mBinding.lifecycleOwner = this

        if (intent != null) {

            try {
                mApplNo = intent.extras?.get(EXTRA_ST_SIGN_APPNO).toString()
                mApplDob = intent.extras?.get(EXTRA_ST_SIGN_DOB).toString()

                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String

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
                e.printStackTrace()
            }
        }

        app_date = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy, Locale.getDefault()).format(Date())

        mBinding.applicationDate.text = app_date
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

                    mBinding.applicationNumber.text = mApplNo
                    mBinding.dateOfBirth.text = mApplDob
                    mBinding.applicatnName.text = mApplName
                    mBinding.fathersName.text = mApplFather
                    mBinding.rtoName.text = mApplRtoName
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
                e.printStackTrace()
            }
        }

    }

    private fun initViewModel() {

        viewModel.dlApplPhotoSignDetails.observe(this) {
            try {
                if (it.responseMsg?.statusCode == 200) {
                    val bitmapPhoto = bitmap(it.photoDto?.photo.toString())
                    mBinding.uploadImage.setImageBitmap(bitmapPhoto)

                    val bitmapSign = bitmap(it.photoDto?.signature.toString())
                    mBinding.signatureImage.setImageBitmap(bitmapSign)

                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.uploadApplPhotoSign.observe(this) {
            try {
                mBinding.uploadPhotosAndSign.setInProgress(false)
                if (it.statusCode?.equals("00") == true) {
                    pop_up_msg_success(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_PHOTO_SIGN_UPLOADED,
                            getString(R.string.photo_uploaded)
                        )
                    )
                    mBinding.skipped.visibility = View.VISIBLE
                    mBinding.uploadPhotosAndSign.visibility = View.GONE

                } else {

                    pop_up_msg(it?.statusDesc)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        viewModel.getDlApplStatus.observe(this) {
            try {
                mBinding.skipped.setInProgress(false)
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
                e.printStackTrace()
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
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)

        txt_dialog.text = message

        ok_button.setOnClickListener {

            d.dismiss()
        }
        d.show()
    }

    private fun listener() {
        mBinding.photoCaptureButton.setOnClickListener {
            imgType = MultiServiceConstants.ZERO
            imageSelectionCamera()
        }
        mBinding.photoGalleryButton.setOnClickListener {
            imgType = MultiServiceConstants.ZERO
            chooseImageGallery()
        }
        mBinding.signCaptureButton.setOnClickListener {
            imgType = MultiServiceConstants.ONE
            imageSelectionCamera()
        }
        mBinding.signGalleryButton.setOnClickListener {
            imgType = MultiServiceConstants.ONE
            chooseImageGallery()
        }

        mBinding.uploadPhotosAndSign.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                if (mStatus != -1 && mApplPhoto.isNotEmpty() && mApplSign.isNotEmpty()) {
                    mBinding.uploadPhotosAndSign.setInProgress(true)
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

        mBinding.headerLayout.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.headerLayout.llHome.setOnClickListener {
            val intent = Intent(this, DashBoard::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }


        mBinding.skipped.setOnClickListener {
            mBinding.skipped.setInProgress(true)
            viewModel.checkDlStatus(mApplNo, mApplDob)
        }

        mBinding.appArrowDown.setOnClickListener {
            mBinding.appArrowDown.visibility = View.GONE
            mBinding.appArrowUp.visibility = View.VISIBLE
            mBinding.llBottomDesign.visibility = View.VISIBLE
        }

        mBinding.appArrowUp.setOnClickListener {
            mBinding.appArrowUp.visibility = View.GONE
            mBinding.appArrowDown.visibility = View.VISIBLE
            mBinding.llBottomDesign.visibility = View.GONE
        }

        mBinding.appInsArrowDown.setOnClickListener {
            mBinding.appInsArrowDown.visibility = View.GONE
            mBinding.appInsArrowUp.visibility = View.VISIBLE
            mBinding.llInstructions.visibility = View.VISIBLE
        }

        mBinding.appInsArrowUp.setOnClickListener {
            mBinding.appInsArrowUp.visibility = View.GONE
            mBinding.appInsArrowDown.visibility = View.VISIBLE
            mBinding.llInstructions.visibility = View.GONE
        }

        mBinding.appPhotoArrowUp.setOnClickListener {
            mBinding.appPhotoArrowUp.visibility = View.GONE
            mBinding.appPhotoArrowDown.visibility = View.VISIBLE
            mBinding.llPhoto.visibility = View.GONE
        }

        mBinding.appPhotoArrowDown.setOnClickListener {
            mBinding.appPhotoArrowDown.visibility = View.GONE
            mBinding.appPhotoArrowUp.visibility = View.VISIBLE
            mBinding.llPhoto.visibility = View.VISIBLE
        }

        mBinding.specArrowDown.setOnClickListener {
            mBinding.specArrowDown.visibility = View.GONE
            mBinding.specArrowUp.visibility = View.VISIBLE
            mBinding.llSpecifications.visibility = View.VISIBLE
        }

        mBinding.specArrowUp.setOnClickListener {
            mBinding.specArrowUp.visibility = View.GONE
            mBinding.specArrowDown.visibility = View.VISIBLE
            mBinding.llSpecifications.visibility = View.GONE
        }
    }

    private fun imageSelectionCamera() {
        if (checkCameraPermission(this)) {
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
                                    uri
                                )
                            )
                    } else {
                        bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri)
                    }

                    when (imgType) {
                        "0" -> {
                            mBinding.uploadImage.setImageBitmap(bitmap)
                            mApplPhoto = base64(bitmap)
                        }
                        "1" -> {
                            mBinding.signatureImage.setImageBitmap(bitmap)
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
                e.printStackTrace()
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

                when (resultCode) {
                    Activity.RESULT_OK -> {
                        val uri = data?.data!!
                        val bitmap: Bitmap
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                            bitmap =
                                ImageDecoder.decodeBitmap(
                                    ImageDecoder.createSource(
                                        contentResolver,
                                        uri
                                    )
                                )
                        } else {
                            bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri)
                        }

                        when (imgType) {
                            "0" -> {
                                mBinding.uploadImage.setImageBitmap(bitmap)
                                mApplPhoto = base64(bitmap)
                            }
                            "1" -> {
                                mBinding.signatureImage.setImageBitmap(bitmap)
                                mApplSign = base64(bitmap)
                            }
                        }
                        setProgressDialogVisibility(false)

                    }
                    ImagePicker.RESULT_ERROR -> {
                        setProgressDialogVisibility(false)

                        Toast.makeText(this, ImagePicker.getError(data), Toast.LENGTH_SHORT).show()
                    }
                    else -> {
                        setProgressDialogVisibility(false)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == DlPhotoSign.PERMISSION_CODE) {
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

    @SuppressLint("SimpleDateFormat")
    fun formtDate(fdate: String): String {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat(MultiServiceConstants.YMD_HMS)
        val d = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
        try {
            val convertedDate: Date = inputFormat.parse(fdate)!!
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return datetime.toString()
    }

    private fun setUpFlowList(applFlowStatusList: List<ApplFlowStatusListItem?>) {
        //val flowActionList = applFlowStatusList.sortedBy { it?.flowSlno }
        //val flowActionList = applFlowStatusList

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
                e.printStackTrace()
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
        try{
            val intent = Intent(this, DlPhotoSign::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            startActivity(intent)
            finish()

        }catch (e : Exception){}
    }

    private fun startDocActivity() {
        try {
            val intent = Intent(this, DlDocUpload::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            startActivity(intent)
            finish()

        }catch (e : Exception){}
    }

    private fun startFeeActivity() {
        try{
            val intent = Intent(this, DlFeePayment::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            startActivity(intent)
            finish()

        }catch (e : Exception){}
    }

    private fun startSlotsActivity() {
        try{
            val intent = Intent(this, DlSlots::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, mApplNo)
            intent.putExtra(EXTRA_ST_SIGN_DOB, mApplDob)
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            startActivity(intent)
            finish()

        }catch (e : Exception){}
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
        tv_title.text = langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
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