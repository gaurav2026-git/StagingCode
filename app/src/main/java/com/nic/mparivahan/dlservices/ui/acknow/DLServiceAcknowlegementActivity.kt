package com.nic.mparivahan.dlservices.ui.acknow

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.util.Base64
import android.view.Gravity
import android.view.View
import android.view.Window
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.FileProvider
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.Conts.LanguageChange.Companion.dlAcknowledgement
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Forms.FormRepo
import com.nic.mparivahan.DLServicesAuth.Forms.FormsInterface
import com.nic.mparivahan.DLServicesAuth.Forms.FormsModeFactory
import com.nic.mparivahan.DLServicesAuth.Forms.FormsVM
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathithreeservices.network.NetworkStatus
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityDlServiceAcknowBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.model.ApplFlowStatusListItem
import com.nic.mparivahan.dlservices.data.model.ResultItemSubmit
import com.nic.mparivahan.dlservices.lib.generatepdf.Generate_the_pdf
import com.nic.mparivahan.dlservices.ui.DLServiceFinalSubmitedActivity
import com.nic.mparivahan.dlservices.ui.dms.DlDocActivity
import com.nic.mparivahan.dlservices.ui.payment.DLRenewalFeePaymentActivity
import com.nic.mparivahan.dlservices.ui.photoandsign.DlPhotoAndSignatureActivity
import com.nic.mparivahan.dlservices.ui.slots.DlRenewalSlotsActivity
import com.nic.mparivahan.dlservices.utilities.*
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat

class DLServiceAcknowlegementActivity : BaseActivity() {

    private lateinit var mBinding: ActivityDlServiceAcknowBinding
    private lateinit var dlSuccessData: ResultItemSubmit
    //private lateinit var dlSuccessDataOne: ResultX

    private lateinit var viewModel: DlApplStatusVM

    lateinit var dlDetails: DldetobjX
    lateinit var sarthiSession: SarthiSession

    private lateinit var mApplNo: String
    private lateinit var mApplDob: String

    var dlNo: String? = null
    var dob: String? = null
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    var lastEndorseState: String = ""
    var lastEndorseRTOCode: String = ""
    var lastEndorseStateCode: String = ""
    var state_value: String = ""

    lateinit var mFormsVM: FormsVM
    lateinit var mFormsInterface: FormsInterface
    lateinit var langSession: LanguageKeySession

    lateinit var multiListName: java.util.ArrayList<String>
    lateinit var listHeaderSteps: ArrayList<String>

    companion object {
        private const val PERMISSION_CODE = 1002
    }

    /*
        fun start(
            context: Context, dlSuccessDetails: ResultItemSubmit, lRto: String?, dlDetails: DldetobjX,
            dl_number: String?, dob: String?, Mobile_no: String?, lastEndorseRto: String?,
            lastEndorseState: String?, lastEndorseStateCode: String?
        ) {
            try {
                val starter = Intent(context, DLServiceAcknowlegementActivity::class.java)
                starter.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

                starter.putExtra("dl_success_response", dlSuccessDetails)
                starter.putExtra("rto_code", lRto)
                starter.putExtra("DLDetails", dlDetails)
                starter.putExtra("DL", dl_number)
                starter.putExtra("dob", dob)
                starter.putExtra("Mobile_no", Mobile_no)
                starter.putExtra("lastEndorsedRTO", lastEndorseRto)
                starter.putExtra("lastEndorsedState", lastEndorseState)
                starter.putExtra("lastEndorsedRTOCode", lastEndorseRTOCode)
                starter.putExtra("lastEndorseStateCode", lastEndorseStateCode)

                context.startActivity(starter)

            } catch (e: Throwable) {
                Log.d("dup_dl_respo++", e.localizedMessage)
            }
        }
    */

    fun start(
        context: Context, dlSuccessDetails: ResultItemSubmit, lRto: String?, dlDetails: DldetobjX,
        dl_number: String?, dob: String?, Mobile_no: String?, lastEndorseRto: String?,
        lastEndorseState: String?, lastEndorseStateCode: String?, multiListName: ArrayList<String>
    ) {
        try {
            val starter = Intent(context, DLServiceAcknowlegementActivity::class.java)
            starter.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

            starter.putExtra(MultiServiceConstants.dl_success_response, dlSuccessDetails)
            starter.putExtra(MultiServiceConstants.rto_code, lRto)
            starter.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            starter.putExtra(MultiServiceConstants.DL, dl_number)
            starter.putExtra(MultiServiceConstants.dob, dob)
            starter.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            starter.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorseRto)
            starter.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorseState)
            starter.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRTOCode)
            starter.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
            starter.putExtra(MultiServiceConstants.multiList, multiListName)

            context.startActivity(starter)

        } catch (e: Throwable) {
            //Log.d("dup_dl_respo++", e.localizedMessage)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mBinding = DataBindingUtil.setContentView(this, R.layout.activity_dl_service_acknow)
        sarthiSession = SarthiSession(this)
        langSession = LanguageKeySession(this)

        dlAcknowledgement(this, mBinding)

        viewModel = ViewModelProvider(this).get(DlApplStatusVM::class.java)

        mFormsInterface = FormsInterface.getInstance(this@DLServiceAcknowlegementActivity)

        mFormsVM = ViewModelProvider(
            this,
            FormsModeFactory(FormRepo(mFormsInterface))
        )[FormsVM::class.java]

        initView()
        initViewModel()
        listener()

        mBinding.serviceLabelAck.text = sarthiSession.getName()

        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
            mBinding.multiHeadLayout.visibility = View.GONE
            mBinding.multiHead.mvvmHeaderInner.visibility = View.VISIBLE

            mBinding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
            mBinding.multiHead.serviceLabelDl.paintFlags =
                mBinding.multiHead.serviceLabelDl.paintFlags or Paint.UNDERLINE_TEXT_FLAG
        } else {
            mBinding.multiHead.mvvmHeaderInner.visibility = View.GONE
            mBinding.multiHeadLayout.visibility = View.VISIBLE
        }

        /*
                if (dlDetails.bioImgObj?.biPhoto.isNullOrEmpty()) {
                    mBinding.roundCardView.visibility = View.INVISIBLE
                } else {
                    mBinding.roundCardView.visibility = View.VISIBLE
                    mBinding.ivReportTrafficViolationIcon.setImageBitmap(Utility.decodeBase64Bitmap(dlDetails.bioImgObj?.biPhoto))
                }
        */
    }

    private fun initViewModel() {

        viewModel.getDlApplStatus.observe(this) {
            mBinding.saveContinueToNext.setInProgress(false)
            try {
                if (it.statusCode.equals(MultiServiceConstants.DZ)) {
                    if (it?.applStatusDetails?.isNotEmpty() == true) {
                        val applStatusDetails = it.applStatusDetails[0]
                        if (applStatusDetails?.applFlowStatusList?.isNotEmpty() == true) {
                            setUpFlowList(applStatusDetails.applFlowStatusList)
                        }
                    }
                } else {
                    Toast.makeText(
                        this@DLServiceAcknowlegementActivity,
                        it.statusDesc,
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                pop_up_msg(this@DLServiceAcknowlegementActivity, MultiServiceConstants.Record_not_found)
            }
        }
    }

    private fun initView() {
        if (intent != null) {

            dlSuccessData =
                intent.extras?.get(MultiServiceConstants.dl_success_response) as ResultItemSubmit
            mApplNo = dlSuccessData.applicationNo.toString()

            /* state_value = intent.getStringExtra("state_value") as String
             if(state_value == "same"){
                 dlSuccessData = intent.extras?.get("dl_success_response") as ResultItemSubmit
                 mApplNo = dlSuccessData.applicationNo.toString()

             }else{
                 dlSuccessDataOne = intent.extras?.get("dl_success_response") as ResultX
                 mApplNo = dlSuccessDataOne.applicationNo.toString()

             }*/

            lastEndorseRTOCode = intent.extras?.getString(MultiServiceConstants.rto_code) as String
            dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX

            dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
            dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
            Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
            dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
            lastEndorseRto = intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO) as String
            lastEndorseState =
                intent.getStringExtra(MultiServiceConstants.lastEndorsedState) as String
            lastEndorseStateCode =
                intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode) as String


            mApplDob = formatdate(dlDetails.bioObj.bioDob).toString()

            if (sarthiSession.getCode().equals(MultiServiceConstants.ONE, true)) {
                mBinding.tvSaveForms.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_VIEW_FORMS,
                    getString(R.string.view_forms)
                )
            } else if (sarthiSession.getCode().equals(MultiServiceConstants.FOUR, true)) {
                mBinding.tvSaveForms.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_FORM_4,
                    SContant.VIEW_FORM_4
                )
            } else {
                mBinding.tvSaveForms.text = langSession.getPrefsData(
                    LanguageConstants.LABEL_VIEW_FORM_2,
                    SContant.VIEW_FORM_2
                )
            }
        }

        try {
            mBinding.multiHead.serviceLabelDl.text = dlNo.toString().trim()
            multiListName =
                intent.getSerializableExtra(MultiServiceConstants.multiList) as java.util.ArrayList<String>
            listHeaderSteps =
                intent.getSerializableExtra(MultiServiceConstants.multiList) as java.util.ArrayList<String>
        } catch (e: Exception) {

        }

        if (dlSuccessData.applicationNo!!.isNotEmpty()) {
            /*

                        if (sarthiSession.getName() == "0") {
                            val msg = langSession.getPrefsData(LanguageConstants.LABEL_APP_FOR_FOUR,  getString(R.string.lbl4)) + " " +
                                    langSession.getPrefsData(LanguageConstants.LABEL_APP_FOR_THREE, getString(R.string.lbl3))

                            mBinding.applicationNoTv.text = msg + "\n" +
                                    langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_APPL_NO, getString(R.string.app_number)) +
                                    " " + dlSuccessData.applicationNo

                        } else {
                            val msg = langSession.getPrefsData(LanguageConstants.LABEL_APP_FOR,  getString(R.string.lbl1)) + " " +
                                    sarthiSession.getName() + " " +
                                    langSession.getPrefsData(LanguageConstants.LABEL_APP_FOR_TWO, getString(R.string.lbl2)) + " "
                            langSession.getPrefsData(LanguageConstants.LABEL_APP_FOR_THREE, getString(R.string.lbl3))
                            mBinding.applicationNoTv.text = msg + "\n" +
                                    langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_APPL_NO, getString(R.string.app_number)) +
                                    " " + dlSuccessData.applicationNo

                        }
            */

            if (sarthiSession.getName() == MultiServiceConstants.ZERO) {
                val msg = langSession.getPrefsData(
                    LanguageConstants.LABEL_APP_FOR_FOUR,
                    getString(R.string.lbl4)
                ) + "\n" +
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_APP_FOR_THREE,
                            getString(R.string.lbl3)
                        )

                mBinding.applicationNoTv.text = msg + " " + dlSuccessData.applicationNo
            } else {

                // Multi Service Changes
                try {
                    var servicesName = ""
                    for (item in listHeaderSteps.indices) {
                        servicesName += listHeaderSteps[item] + ", "
                    }

                    servicesName = servicesName.substring(0, servicesName.length - 1)

                    val msg = langSession.getPrefsData(
                        LanguageConstants.LABEL_APP_FOR,
                        getString(R.string.lbl1)
                    ) + " " +
                            servicesName + " " + langSession.getPrefsData(
                        LanguageConstants.LABEL_APP_FOR_TWO,
                        getString(R.string.lbl2)
                    ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_APP_FOR_THREE,
                                getString(R.string.lbl3)
                            )

                    mBinding.applicationNoTv.text = msg + " " + dlSuccessData.applicationNo

                } catch (e: Exception) {
                    mBinding.applicationNoTv.text =
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_APP_FOR_FOUR,
                            getString(R.string.lbl4)
                        )
                }
            }
        } else {
            mBinding.applicationNoTv.text =
                langSession.getPrefsData(
                    LanguageConstants.LABEL_APP_FOR_FOUR,
                    getString(R.string.lbl4)
                )

        }
    }

    private fun listener() {

        mBinding.multiHead.serviceLabel.setOnClickListener {

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {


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

                pop_up_close.setOnClickListener {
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

                val window: Window = d.window!!
                window.setGravity(Gravity.TOP)

                window.setLayout(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                d.show()

            }
        }

        mBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }

        mBinding.downloadAcknow.setOnClickListener {
            if (checkStoragePermission(this)) {
                downloadPDF(dlSuccessData)
            }

        }

        mBinding.saveContinueToNext.setOnClickListener {
            dlSuccessData.applicationNo?.let {
                formatdate(
                    dlSuccessData.dateofBirth, MultiServiceConstants.yyyyMMdd,
                    MultiServiceConstants.dd_MM_yyyy
                )?.let { it1 ->
                    mBinding.saveContinueToNext.setInProgress(true)
                    viewModel.checkDlApplStatus(it, it1)
                }
            }
        }
        mBinding.mvvmBack.setOnClickListener {
            val intent = Intent(this, DashBoard::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }

        mBinding.screenshotFb.setOnClickListener {
            if (checkStoragePermission(this)) {
                loadBitmapFromView(mBinding.containerCl)
            }
        }

        mBinding.tvSaveForms.setOnClickListener {
            var dobnew = changeDate(dob!!)
            if (sarthiSession.getCode().equals(MultiServiceConstants.ONE, true)) {
                pop_up_forms()
            } else {
                if (checkStoragePermission(this)) {

                    try {
                        val applNumber = mApplNo.toByteArray(charset(MultiServiceConstants.UTF8))
                        val applNumber_base64 = android.util.Base64.encodeToString(
                            applNumber,
                            android.util.Base64.DEFAULT
                        )

                        val dob_data = dobnew.toByteArray(charset(MultiServiceConstants.UTF8))
                        val dob_base64 = android.util.Base64.encodeToString(
                            dob_data,
                            android.util.Base64.DEFAULT
                        )

                        if (NetworkStatus.networkAvailable(this)) {
                            mBinding.tvSaveForms.setInProgress(true)
                            mFormsVM.form2VM(applNumber_base64, dob_base64)
                        } else {
                            Toast.makeText(this, getString(R.string.no_internet), Toast.LENGTH_LONG)
                                .show()
                        }

                    } catch (e: Exception) {

                    }
                }
            }
        }

        mFormsVM.mFormsVMM.observe(this) {

            mBinding.tvSaveForms.setInProgress(false)
            try {
                if (it.status_code.equals(MultiServiceConstants.ELEVEN, true)) {
                    if (sarthiSession.getCode().equals("4", true)) {
                        pop_up_pdf_2(
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_FORM4_DOWNLOAD,
                                getString(R.string.form4_download)
                            ), it.form_report
                        )
                    } else {
                        pop_up_pdf_2(
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_FORM2_DOWNLOAD,
                                getString(R.string.form2_download)
                            ), it.form_report
                        )
                    }

                } else {
                    Toast.makeText(
                        this@DLServiceAcknowlegementActivity,
                        it.status_desc,
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                pop_up_msg(this@DLServiceAcknowlegementActivity, MultiServiceConstants.Record_not_found)
            }

        }

        mFormsVM.errorMessage.observe(this) {
            mBinding.tvSaveForms.setInProgress(false)
            Toast.makeText(
                this@DLServiceAcknowlegementActivity,
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                ),
                Toast.LENGTH_LONG
            ).show()
        }

        mFormsVM.mFormsVM1.observe(this) {

            mBinding.tvSaveForms.setInProgress(false)
            try {
                if (it.status_code.equals("11", true)) {
                    pop_up_pdf_1A(
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_FORM1_DOWNLOAD,
                            getString(R.string.form1a_download)
                        ),
                        it.form_report
                    )
                } else {
                    Toast.makeText(
                        this@DLServiceAcknowlegementActivity,
                        it.status_desc,
                        Toast.LENGTH_LONG
                    ).show()
                }

            } catch (e: Exception) {
                pop_up_msg(this@DLServiceAcknowlegementActivity, MultiServiceConstants.Record_not_found)
            }
        }

    }

    private fun loadBitmapFromView(containerView: ConstraintLayout) {
        try {
            val bitmap = Bitmap.createBitmap(
                containerView.width,
                containerView.height, Bitmap.Config.ARGB_8888
            )

            val canvas = Canvas(bitmap)
            containerView.draw(canvas)

            val path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                    .toString() + "/" + "/"
            } else {
                Environment.getExternalStorageDirectory()
                    .toString() + "/" + "/"
            }

            val pdfFile = File(path)
            if (!pdfFile.exists()) {
                pdfFile.mkdirs()
            }

            val newFileValue =
                File(path + MultiServiceConstants.screenshot + mApplNo + MultiServiceConstants.png)

            val fileOutputStream = FileOutputStream(newFileValue)
            bitmap?.compress(Bitmap.CompressFormat.PNG, 70, fileOutputStream)
            fileOutputStream.flush()
            fileOutputStream.close()

            shareScreenShot(newFileValue)
        } catch (e: Throwable) {
            e.printStackTrace()
        }
    }

    private fun shareScreenShot(file: File) {

        val path = FileProvider.getUriForFile(
            this,
            BuildConfig.APPLICATION_ID + MultiServiceConstants.provider,
            file
        )
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.setDataAndType(path, MultiServiceConstants.image)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            startActivity(intent)
        } catch (e: java.lang.Exception) {
            Toast.makeText(
                this,
                langSession.getPrefsData(
                    LanguageConstants.POPUP_PDF_ERROR,
                    getString(R.string.pdf_error)
                ),
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun downloadPDF(result: ResultItemSubmit) {
        Generate_the_pdf(this).execute(result)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //downloadPDF(dlSuccessData)
            } else {
                Toast.makeText(this, MultiServiceConstants.Permission_denied, Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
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
                //pop_up_move("Next process is E-Sign Document")
                pop_up_move(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_E_SIGN,
                        getString(R.string.esign)
                    )
                )
            }
        }
    }


    /*
        private fun setUpFlowList(applFlowStatusList: List<ApplFlowStatusListItem?>) {
            val flowActionList = applFlowStatusList.sortedBy { it?.flowSlno }

            var actionActivity: ApplFlowStatusListItem? = null
            val counter: Int = 0
            flowActionList.forEach {
                if (it?.status.equals("pending", true)) {
                    if (it != null && actionActivity == null) {
                        actionActivity = it
                    }
                }
            }

            if (actionActivity == null) {
                val goToFinalStep = DLServiceFinalSubmitedActivity()
                goToFinalStep.start(this)
            } else {
                actionActivity?.let { onAppFlowAction(it) }
            }

        }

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
                455 -> {
                    pop_up_move("Next process is E-Sign Document")
                }

            }
        }
    */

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

    private fun pop_up_pdf_1A(message: String?, pdfUrl: String) {

        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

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

                val fName = "$mApplNo.pdf"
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
                        .toString() + "/" + MultiServiceConstants.m_doc + "/" + /*"my_pdf_file.pdf"*/mApplNo + MultiServiceConstants.pdf_dot

                pdfFile = File(path)
                val path1 = FileProvider.getUriForFile(
                    this@DLServiceAcknowlegementActivity,
                    BuildConfig.APPLICATION_ID + MultiServiceConstants.provider,
                    pdfFile
                )
                //    Log.e("create pdf uri path==>", "" + path1)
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
            }
        }
        d.show()
    }

    private fun pop_up_pdf_2(message: String?, pdfUrl: String) {

        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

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

                val fName = mApplNo + MultiServiceConstants.form + MultiServiceConstants.pdf_dot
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
                        .toString() + "/" + MultiServiceConstants.m_doc + "/" + /*"my_pdf_file.pdf"*/mApplNo +
                            MultiServiceConstants.form + MultiServiceConstants.pdf_dot

                pdfFile = File(path)
                val path1 = FileProvider.getUriForFile(
                    this@DLServiceAcknowlegementActivity,
                    BuildConfig.APPLICATION_ID + MultiServiceConstants.provider,
                    pdfFile
                )
                //            Log.e("create pdf uri path==>", "" + path1)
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
            }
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

        } catch (e: Exception) {
        }
    }

    private fun startSlotsActivity() {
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

        } catch (e: Exception) {
        }
    }

    private fun pop_up_forms() {

        val d = Dialog(this)
        d.setContentView(R.layout.download_forms)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val cancelIv = d.findViewById(R.id.cancelIv) as ImageView
        val form_one = d.findViewById(R.id.form_one) as TextView
        val form_two = d.findViewById(R.id.form_two) as TextView

        cancelIv.setOnClickListener {
            d.dismiss()
        }


        form_one.setOnClickListener {

            if (checkStoragePermission(this)) {

                try {
                    d.dismiss()

                    var dobnew = changeDate(dob!!)

                    val applNumber = mApplNo.toByteArray(charset(MultiServiceConstants.UTF8))
                    val applNumber_base64 =
                        android.util.Base64.encodeToString(applNumber, android.util.Base64.DEFAULT)

                    val dob_data = dobnew.toByteArray(charset(MultiServiceConstants.UTF8))
                    val dob_base64 =
                        android.util.Base64.encodeToString(dob_data, android.util.Base64.DEFAULT)

                    if (NetworkStatus.networkAvailable(this)) {
                        mBinding.tvSaveForms.setInProgress(true)
                        mFormsVM.form1AVM(applNumber_base64, dob_base64)
                    } else {
                        //Toast.makeText(this, getString(R.string.no_internet), Toast.LENGTH_LONG).show()
                        Toast.makeText(
                            this,
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } catch (e: Exception) {

                }
            }
        }

        form_two.setOnClickListener {

            if (checkStoragePermission(this)) {

                try {
                    d.dismiss()

                    var dobnew = changeDate(dob!!)
                    val applNumber = mApplNo.toByteArray(charset(MultiServiceConstants.UTF8))
                    val applNumber_base64 =
                        android.util.Base64.encodeToString(applNumber, android.util.Base64.DEFAULT)

                    val dob_data = dobnew.toByteArray(charset(MultiServiceConstants.UTF8))
                    val dob_base64 =
                        android.util.Base64.encodeToString(dob_data, android.util.Base64.DEFAULT)

                    if (NetworkStatus.networkAvailable(this)) {
                        mBinding.tvSaveForms.setInProgress(true)
                        mFormsVM.form2VM(applNumber_base64, dob_base64)
                    } else {
                        Toast.makeText(this, getString(R.string.no_internet), Toast.LENGTH_LONG)
                            .show()
                    }

                } catch (e: Exception) {
                }
            }
        }

        d.show()
    }

    @SuppressLint("SimpleDateFormat")
    fun changeDate(date: String): String {
        return try {
            val inputFormat = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
            val outFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
            outFormat.format(inputFormat.parse(date))
        } catch (e: Exception) {
            e.printStackTrace()
            date
        }
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }
}