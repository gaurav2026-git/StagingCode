package com.nic.mparivahan.ClServices.View

import android.Manifest
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Paint
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.util.Base64
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.ClServicesMainScreens.ClDetailsTop
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityClSlotsAcknowBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.model.ApplFlowStatusListItem
import com.nic.mparivahan.dlservices.ui.DLServiceFinalSubmitedActivity
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusVM
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_APPNO
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_DOB
import java.io.File
import java.io.FileOutputStream
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class ClSlotsAcknow : BaseActivity() {

   private lateinit var cBinding: ActivityClSlotsAcknowBinding

    private lateinit var viewModel: DlApplStatusVM

    private lateinit var mApplNo: String
    private lateinit var mApplDob: String
    var lastEndorseRTOCode: String? = null
    var clName: String = ""
    var fatherName: String = ""
    var address: String = ""
    var cl_Status: String = ""
    var clPhoto: String = ""

    var issuing_authority: String = ""
    var validity: String = ""

    private lateinit var pDialog: ProgressDialog
    private val PERMISSION_CODE_READ_EXTERNAL_STORAGE = 5001

    var dlNo: String? = ""
    var dob: String? = ""
    var Mobile_no: String? = ""
    var lastEndorseRto: String = ""
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        cBinding = ActivityClSlotsAcknowBinding.inflate(layoutInflater)
        setContentView(cBinding.root)
        sarthiSession = SarthiSession(this@ClSlotsAcknow)
        langSession = LanguageKeySession(this)
        initView()
        initViewModel()
        listener()
        multiService()

        cBinding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }
    }

    private fun multiService() {
        cBinding.multiHead.serviceLabel.text = sarthiSession.getName()
        cBinding.multiHead.serviceLabelDl.paintFlags = cBinding.multiHead.serviceLabelDl.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG
        cBinding.multiHead.serviceLabelDl.text = dlNo!!.trim()

        cBinding.multiHead.serviceLabelDl.setOnClickListener {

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

    private fun initView() {
        try{
            sarthiSession = SarthiSession(this@ClSlotsAcknow)

            if (intent != null) {

                try{
                    mApplNo = intent.extras?.get(EXTRA_ST_SIGN_APPNO).toString()
                    mApplDob = intent.extras?.get(EXTRA_ST_SIGN_DOB).toString()

                    val date = intent.extras?.get(MultiServiceConstants.slot_date) as String
                    val time = intent.extras?.get(MultiServiceConstants.slot_time) as String
                    cBinding.appointmentDate.text = date
                    cBinding.appointmentTime.text = time

                    clName = intent.getStringExtra(MultiServiceConstants.clName) as String
                    fatherName = intent.getStringExtra(MultiServiceConstants.fatherName) as String
                    address = intent.getStringExtra(MultiServiceConstants.address).toString()
                    issuing_authority = intent.getStringExtra(MultiServiceConstants.issuing_authority).toString()
                    validity = intent.getStringExtra(MultiServiceConstants.validity).toString()
                    cl_Status = intent.getStringExtra(MultiServiceConstants.cl_Status).toString()
                    clPhoto = intent.getStringExtra(MultiServiceConstants.clPhoto) as String
                }catch (e : Exception){

                }
            }

        }catch (e : Exception){}
    }

    private fun initViewModel() {
        viewModel = ViewModelProvider(this).get(DlApplStatusVM::class.java)

        viewModel.getDlApplStatus.observe(this) {
            cBinding.saveContinueToNext.setInProgress(false)
            if (it?.statusCode.equals(MultiServiceConstants.DZ)) {
                if (it?.applStatusDetails?.isNotEmpty() == true) {
                    val applStatusDetails = it.applStatusDetails[0]
                    if (applStatusDetails?.applFlowStatusList?.isNotEmpty() == true) {
                        Log.e("before", applStatusDetails.applFlowStatusList.toString())
                        setUpFlowList(applStatusDetails.applFlowStatusList)
                    }
                }
            }
        }
    }

    private fun listener() {
        cBinding.downloadAcknow.setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                    val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                    requestPermissions(permissions, PERMISSION_CODE_READ_EXTERNAL_STORAGE)
                } else {
                    saveSlotsPdfAPI()
                }
            } else {
                saveSlotsPdfAPI()
            }
        }

        cBinding.saveContinueToNext.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                val dob = formatdate(mApplDob)
                dob?.let { it1 ->
                    cBinding.saveContinueToNext.setInProgress(true)
                    viewModel.checkDlApplStatus(mApplNo, it1)
                }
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

        cBinding.headerLayout.mvvmBack.setOnClickListener { onBackPressed() }

        viewModel.getAcknoSlotsStatus.observe(this) {
            pDialog.dismiss()

            if (it != null) {
                try {
                    Log.e("save_slot_pdf_res", it.toString())
                    pDialog.dismiss()
                    if (it.has(MultiServiceConstants.Reportdets)) {

                        Log.v("Insode", "true")

                        var path: String = ""

                        path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                                .toString() + "/" + MultiServiceConstants.m_doc + "/"
                        } else {
                            Environment.getExternalStorageDirectory()
                                .toString() + "/" + MultiServiceConstants.m_doc + "/"
                        }

                        val pdfFile = File(path)
                        if (!pdfFile.exists()) {
                            pdfFile.mkdirs()
                        }

                        val newFileValue = File("$path$mApplNo.pdf")
                        val pdfAsBytes: ByteArray =
                            Base64.decode(it.getString(MultiServiceConstants.Reportdets), Base64.DEFAULT)
                        Log.v("Decode", pdfAsBytes.toString())
                        val os = FileOutputStream(newFileValue) as FileOutputStream
                        os.write(pdfAsBytes)
                        os.flush()
                        os.close()

                        openPdf(this)

                    }
                } catch (Eoor: Exception) {
                    Eoor.printStackTrace()
                }
            }
        }
    }

    fun formatdate(fdate: String?): String? {
        Log.e("slot-dob", fdate.toString())
        var datetime: String? = null
        val inputFormat: DateFormat = SimpleDateFormat(MultiServiceConstants.dd_slash)
        val d = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }

    fun saveSlotsPdfAPI() {

        try {
            pDialog = ProgressDialog(this)
            pDialog.setMessage(resources.getString(R.string.loading_msg))
            pDialog.show()
            pDialog.setCancelable(false)
            pDialog.setCanceledOnTouchOutside(false)

            viewModel.checkAcknoSlotsStatus(mApplDob, mApplNo)

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun functionOpenFile(context: Context) {

        val path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            .toString() + MultiServiceConstants.mParivahan_doc + mApplNo + MultiServiceConstants.pdf_dot

        val pdfFile = File(path)
        val path1 =
            FileProvider.getUriForFile(context, BuildConfig.APPLICATION_ID + MultiServiceConstants.provider, pdfFile)
        Log.e("create pdf uri path==>", "" + path1)
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.setDataAndType(path1, MultiServiceConstants.application_pdf)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            context.startActivity(intent)
            //finish();
        } catch (e: java.lang.Exception) {
            Toast.makeText(context, langSession.getPrefsData(LanguageConstants.LABEL_NO_APP_AVL_PDF,""), Toast.LENGTH_LONG)
                .show()
        }
    }

    private fun openPdf(context: Context) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text = langSession.getPrefsData(LanguageConstants.button_open_pdf,MultiServiceConstants.Open_PDF)
        /*
                txt_dialog.text =
                    "Your PDF file is saved in\n Download -> mParivahan folder\n\nAdobe Reader should be installed in your phone to view PDF file"
        */
        txt_dialog.text = langSession.getPrefsData(
            LanguageConstants.LABEL_PDF_SAVED,
            getString(R.string.pdf_file_Save))
//            "Your PDF file is saved in\n Download -> mParivahan folder\n\nAdobe Reader should be installed in your phone to view PDF file"

        ok_button.setOnClickListener {
            d.dismiss()
            functionOpenFile(this)
        }
        d.show()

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

    private fun pop_up_move(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_DL_SERV_NEXT, MultiServiceConstants.Next
        )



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

        }catch (e : Exception){

        }
    }

    private fun startDocActivity() {
        try{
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

        }catch (e : Exception){

        }
    }

    private fun startFeeActivity() {
        try{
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

        }catch (e : Exception){

        }
    }

    private fun startSlotsActivity() {
        try{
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

        }catch (e : Exception){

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
                saveSlotsPdfAPI()
            }
        }
    }

}