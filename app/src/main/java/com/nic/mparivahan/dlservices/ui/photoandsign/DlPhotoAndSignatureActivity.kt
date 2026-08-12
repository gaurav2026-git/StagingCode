package com.nic.mparivahan.dlservices.ui.photoandsign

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
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.Gravity
import android.view.View
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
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
import com.github.dhaval2404.imagepicker.ImagePicker
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.photoSignature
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
import com.nic.mparivahan.databinding.ActivityDlStatusPhotoSignBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.model.ApplFlowStatusListItem
import com.nic.mparivahan.dlservices.ui.DLServiceFinalSubmitedActivity
import com.nic.mparivahan.dlservices.ui.dms.DlDocActivity
import com.nic.mparivahan.dlservices.ui.payment.DLRenewalFeePaymentActivity
import com.nic.mparivahan.dlservices.ui.slots.DlExpireSlots
import com.nic.mparivahan.dlservices.ui.slots.DlRenewalSlotsActivity
import com.nic.mparivahan.dlservices.utilities.*
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class DlPhotoAndSignatureActivity : BaseActivity() {

   private lateinit var mBinding: ActivityDlStatusPhotoSignBinding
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
    lateinit var dlDetails: DldetobjX

    private lateinit var serviceCode: String

    private var mApplPhoto: String = ""
    private var mApplSign: String = ""

    var dlNo: String? = ""
    var dob: String? = ""
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseStateCode: String = ""
    lateinit var app_date: String
    private var progress: Progress? = null

    lateinit var mSessionmanger: UserSessionManager
    lateinit var langSession: LanguageKeySession

    private var mProgressApplication: ProgressApplication? = null

    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter
    var imageVerify: String = MultiServiceConstants.true_flag

    // Multi Service Changes
    lateinit var multiListName: ArrayList<String>
    lateinit var listHeaderSteps: ArrayList<String>
    lateinit var sarthiSession: SarthiSession

    companion object {
        private const val IMAGE_CHOOSE = 1000;
        private const val PERMISSION_CODE = 1001;
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_dl_status_photo_sign)
        mSessionmanger = UserSessionManager(this)
        langSession = LanguageKeySession(this)
        photoSignature(this, mBinding)

        sarthiSession = SarthiSession(this@DlPhotoAndSignatureActivity)
        initView()
        initViewModel()
        listener()


        // Multi Service Changes
        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {

            try {
                multiListName = intent.getSerializableExtra(MultiServiceConstants.multiList) as ArrayList<String>
                listHeaderSteps =
                    intent.getSerializableExtra(MultiServiceConstants.listHeaderSteps) as ArrayList<String>

                if (listHeaderSteps.size == 1) {
                    mBinding.multiHead.serviceLabel.text = listHeaderSteps[0]
                    mBinding.multiHead.plusIcons.visibility = View.GONE
                } else {
                    mBinding.multiHead.serviceLabel.text = langSession.getPrefsData(
                        LanguageConstants.dl_services,
                        getString(R.string.dl_services)
                    )!!
                    mBinding.multiHead.plusIcons.visibility = View.GONE
                    mBinding.multiHead.serviceLabel.paintFlags =
                        mBinding.multiHead.serviceLabel.paintFlags or
                                Paint.UNDERLINE_TEXT_FLAG
                }

            } catch (e: Exception) {
            }
        } else {
            mBinding.multiHead.serviceLabel.text = sarthiSession.getName()
        }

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

        mBinding.multiHead.serviceLabel.setOnClickListener {

            try {
                if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {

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

        viewModel = ViewModelProvider(this).get(DlPhotoAndSignVM::class.java)
        mBinding.lifecycleOwner = this

        if (intent != null) {

            try {
                mApplNo = intent.extras?.get(EXTRA_ST_SIGN_APPNO).toString()
                mApplDob = intent.extras?.get(EXTRA_ST_SIGN_DOB).toString()

                dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
                dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
                Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
                dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
                lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
                lastEndorseState = intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
                lastEndorseStateCode = intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String

                dlDetails = intent.extras?.getSerializable(EXTRA_ST_DL_DETAILS) as DldetobjX

                if (dlDetails.bioObj.bioDlno.isNullOrEmpty()) {
                    if (dlNo != null) {
                        mBinding.dlNoTxt.text =
                            langSession.getPrefsData(
                                LanguageConstants.DL_NO,
                                MultiServiceConstants.dlno
                            ) + " : " + dlNo
                    }
                } else {
                    mBinding.dlNoTxt.text = langSession.getPrefsData(
                        LanguageConstants.DL_NO,
                        MultiServiceConstants.dlno
                    ) + " : " + dlDetails.bioObj.bioDlno
                }

                if (dlDetails.bioImgObj?.biPhoto.isNullOrEmpty()) {
                    mBinding.headerLayout.roundCardView.visibility = View.INVISIBLE
                } else {
                    mBinding.headerLayout.roundCardView.visibility = View.VISIBLE
                    mBinding.headerLayout.ivReportTrafficViolationIcon.setImageBitmap(
                        Utility.decodeBase64Bitmap(
                            dlDetails.bioImgObj?.biPhoto
                        )
                    )
                }
            } catch (e: Exception) {

            }
        }

        app_date = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy, Locale.getDefault()).format(Date())

        mBinding.applicationDate.text = app_date
        if (CheckConnection.checkForInternet(this)) {
            viewModel.checkApplStatus(mApplNo, mApplDob)
        } else {
            /*Toast.makeText(
                applicationContext,
                "Please Check Your Internet connection",
                Toast.LENGTH_LONG
            ).show()*/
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

                        /*Toast.makeText(
                            applicationContext,
                            "Please Check Your Internet connection",
                            Toast.LENGTH_LONG
                        ).show()*/
                    }

                }

            } catch (e: Exception) {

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
                startActivity(intent)
            } catch (e: Exception) {

            }

        }

        mClInter = ClInter.getInstance(this@DlPhotoAndSignatureActivity)

        mClDlViewModel = ViewModelProvider(
            this,
            ClModeFactory(ClDlRepo(mClInter))
        )[ClDlViewModel::class.java]

    }


    private fun initViewModel() {

        /*if (mApplStatus.equals("Pending", true)) {
            mStatus = 0
            viewModel.getApplPhotoSignDetails(mApplNo, mApplDob, lastEndorseRTOCode)
        } else if (mApplStatus.equals("Completed", true)) {
            mStatus = 1
            viewModel.getApplPhotoSignDetails(mApplNo)
        }*/

        viewModel.dlApplPhotoSignDetails.observe(this) {
            try {
                if (it.responseMsg?.statusCode == 200) {
                    val bitmapPhoto = bitmap(it.photoDto?.photo.toString())
                    mBinding.uploadImage.setImageBitmap(bitmapPhoto)

                    val bitmapSign = bitmap(it.photoDto?.signature.toString())
                    mBinding.signatureImage.setImageBitmap(bitmapSign)

                }
            } catch (e: Exception) {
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
                    showSnackBarQuick(it?.statusDesc, mBinding.root)
                }
            } catch (e: Exception) {

            }
        }

        viewModel.getDlApplStatus.observe(this) {
            try {
                mBinding.skipped.setInProgress(false)
                if (it?.statusCode.equals("00")) {
                    if (it?.applStatusDetails?.isNotEmpty() == true) {
                        val applStatusDetails = it.applStatusDetails[0]
                        if (applStatusDetails?.applFlowStatusList?.isNotEmpty() == true) {
                            //Log.e("before", applStatusDetails.applFlowStatusList.toString())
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

        if (sarthiSession.getKycOpted().trim() == "Y" && sarthiSession.getKycPh().isNotEmpty()) {

            mBinding.photoCaptureButton.isClickable = false
            mBinding.photoGalleryButton.isClickable = false
            mBinding.photoCaptureButton.isEnabled = false
            mBinding.photoGalleryButton.isEnabled = false
            mBinding.photoGalleryButton.setBackgroundResource(R.drawable.unselected_button_grey)
            mBinding.photoCaptureButton.setBackgroundResource(R.drawable.unselected_button_grey)
            mBinding.uploadImage.setImageBitmap(
                Utility.decodeBase64Bitmap(
                    sarthiSession.getKycPh()
                )
            )
        }else {
            mBinding.photoCaptureButton.isClickable = true
            mBinding.photoGalleryButton.isClickable = true
            mBinding.photoCaptureButton.isEnabled = true
            mBinding.photoGalleryButton.isEnabled = true
            mBinding.photoGalleryButton.setBackgroundResource(R.drawable.blue_drawable)
            mBinding.photoCaptureButton.setBackgroundResource(R.drawable.blue_drawable)

        }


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

                if(mStatus != -1 && sarthiSession.getKycOpted() == MultiServiceConstants.Y && sarthiSession.getKycPh().isNotEmpty()){
                    mBinding.uploadPhotosAndSign.setInProgress(true)
                    viewModel.uploadApplPhotoSign(
                        mApplNo,
                        mApplDob,
                        stateCode,
                        sarthiSession.getKycPh(),
                        mApplSign,
                        mStatus
                    )
                }else if (mStatus != -1 && mApplPhoto.isNotEmpty() && mApplSign.isNotEmpty()) {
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
                    showSnackBar(
                        langSession.getPrefsData(LanguageConstants.PHOTO_SIGNATURE, ""),
                        mBinding.root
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

            /*
                        if (dlDetails.bioImgObj?.biPhoto.toString().isNullOrEmpty()) {

                        } else {
                            mClDlViewModel.verifyImageModel(mApplPhoto, dlDetails.bioImgObj?.biPhoto.toString())
                        }
            */
        }

        mClDlViewModel.verifyImage.observe(this) {
            try {
                imageVerify = it.toString()
                if (imageVerify.equals(MultiServiceConstants.false_flag, true)) {
                    pop_up_msg_success(this, MultiServiceConstants.upload_photo)
                } else {
                    if (CheckConnection.checkForInternet(this)) {

                        if(mStatus != -1 && sarthiSession.getKycOpted() == MultiServiceConstants.Y && sarthiSession.getKycPh().isNotEmpty()){
                            mBinding.uploadPhotosAndSign.setInProgress(true)
                            viewModel.uploadApplPhotoSign(
                                mApplNo,
                                mApplDob,
                                stateCode,
                                sarthiSession.getKycPh(),
                                mApplSign,
                                mStatus
                            )
                        }else if (mStatus != -1 && mApplPhoto.isNotEmpty() && mApplSign.isNotEmpty()) {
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
                            showSnackBar(
                                langSession.getPrefsData(LanguageConstants.PHOTO_SIGNATURE, ""),
                                mBinding.root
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
            } catch (e: Exception) {
                imageVerify = "true"
                pop_up_msg_success(this, MultiServiceConstants.went_wrong)
            }
        }

        mBinding.headerLayout.mvvmBack.setOnClickListener {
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
//            /*intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
//            getProfileLauncher.launch(intent)*/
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
                    //  val f = File(RealPathUtil.getRealPath(this, uri))
                    when (imgType) {
                        MultiServiceConstants.ZERO -> {
                            mBinding.uploadImage.setImageBitmap(bitmap)
                            mApplPhoto = base64(bitmap)
                        }

                        MultiServiceConstants.ONE -> {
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

            }
        }

    /* var getProfileLauncher =
         registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
             if (result.resultCode == RESULT_OK) {
                 val data: Intent? = result.data
                 val bundle = data?.extras
                 when (imgType) {
                     "0" -> bundle?.let {
                         setupPhoto(it)
                     }
                     "1" -> bundle?.let {
                         setSignature(it)
                     }
                 }
             }
         }*/
    /*
        @SuppressLint("SetTextI18n")
        private fun setSignature(bundle: Bundle) {
            val bitmap = bundle.get("data") as Bitmap?
            //mBinding.signatureName.text = "img_" + System.currentTimeMillis()
            mBinding.signatureImage.setImageBitmap(bitmap)
            mApplSign = base64(bitmap)
        }

        private fun setupPhoto(bundle: Bundle) {
            val bitmap = bundle.get("data") as Bitmap?
            //mBinding.imageName.text = "img_" + System.currentTimeMillis()
            mBinding.uploadImage.setImageBitmap(bitmap)
            mApplPhoto = base64(bitmap)
        }*/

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
                    //  val f = File(RealPathUtil.getRealPath(this, uri))
                    when (imgType) {
                        MultiServiceConstants.ZERO -> {
                            mBinding.uploadImage.setImageBitmap(bitmap)
                            mApplPhoto = base64(bitmap)
                        }

                        MultiServiceConstants.ONE -> {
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
                //chooseImageGallery()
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
                //imageSelectionIntent()
            } else {
                Toast.makeText(
                    this,
                    langSession.getPrefsData(LanguageConstants.GO_SETTINGS, ""),
                    Toast.LENGTH_SHORT
                )
                    .show()
            }
        }
    }


    fun formtDate(fdate: String): String {
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat(MultiServiceConstants.YMD_HMS)
        val d = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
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

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) mProgressApplication =
                ProgressApplication(this, R.string.please_wait_2, cancelable = true)
            mProgressApplication?.apply { if (visible) show() else dismiss() }
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        }
    }
}