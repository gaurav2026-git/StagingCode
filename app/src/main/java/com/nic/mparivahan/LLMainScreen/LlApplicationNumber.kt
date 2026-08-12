package com.nic.mparivahan.LLMainScreen

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Environment
import android.view.View
import android.widget.TextView
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.ClServices.View.ClDocumentsUpload
import com.nic.mparivahan.ClServices.View.ClFeePayment
import com.nic.mparivahan.ClServices.View.ClPhotoSignature
import com.nic.mparivahan.ClServices.View.ClSots
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.LLServices.UI.LlDocumentUpload
import com.nic.mparivahan.LLServices.UI.LlPayment
import com.nic.mparivahan.LLServices.UI.LlPhotoSignature
import com.nic.mparivahan.LLServices.UI.LlSlots
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityClSubmitScreenBinding
import com.nic.mparivahan.databinding.ActivityLlApplicationNumberBinding
import com.nic.mparivahan.dlservices.data.model.ApplFlowStatusListItem
import com.nic.mparivahan.dlservices.ui.DLServiceFinalSubmitedActivity
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusVM
import com.nic.mparivahan.dlservices.utilities.*
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat

class LlApplicationNumber : AppCompatActivity() {

   lateinit var mBinding: ActivityLlApplicationNumberBinding
    lateinit var session: LanguageKeySession
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    var applicationNumber = ""
    private lateinit var viewModel: DlApplStatusVM

    lateinit var dlValue: String
    lateinit var dobValue: String
    lateinit var fatherName: String
    lateinit var clName: String
    lateinit var clPhoto: String
    lateinit var rtoCode: String
    lateinit var stateCode: String
    lateinit var rtoName: String
    lateinit var Mobile_no: String

    lateinit var sarthiSession: SarthiSession
    lateinit var llDetails: FetchLlDetails
    lateinit var selectedRtoCd: String
    lateinit var selectedRtoName: String


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_ll_application_number)

        mBinding = ActivityLlApplicationNumberBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        initFun()
        LanguageChange.llsubmitscreen(this, mBinding)

        if(applicationNumber.equals("",true)){
            mBinding.applicationNoTv.text =
                session.getPrefsData(
                    LanguageConstants.LABEL_APP_FOR_FOUR,
                    getString(R.string.lbl4))
        }else{
            val msg = session.getPrefsData(
                LanguageConstants.LABEL_APP_FOR_FOUR,
                getString(R.string.lbl4)
            ) + "\n" +  session.getPrefsData(
                LanguageConstants.LABEL_APP_FOR_THREE,
                getString(R.string.lbl3))

            mBinding.applicationNoTv.text = "$msg $applicationNumber"
        }

        mBinding.saveScreen.setOnClickListener {
            if (checkStoragePermission(this)) {
                loadBitmapFromView(mBinding.containerCl)
            }
        }

        mBinding.saveContinueToNext.setOnClickListener {
            applicationNumber?.let {
                formatdate(dobValue, "dd-MM-yyyy", "dd-MM-yyyy")?.let { it1 ->
                    mBinding.saveContinueToNext.setInProgress(true)
                    viewModel.checkDlApplStatus(it, it1)
                }
            }

        }

        multiService()

        mBinding.multiHead.mvvmBack.setOnClickListener {
            val intent = Intent(this, DashBoard::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }
    }

    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    private fun multiService() {
        var sarathiSession = SarthiSession(this@LlApplicationNumber)

        mBinding.multiHead.serviceLabel.text = sarathiSession.getName()
        mBinding.multiHead.serviceLabelDl.paintFlags = mBinding.multiHead.serviceLabelDl.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG
        mBinding.multiHead.serviceLabelDl.text = llDetails.learningLicence.trim()

        mBinding.multiHead.serviceLabelDl.setOnClickListener {

            try{
                val intent = Intent(this, LlDetails::class.java)
                intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
                startActivity(intent)
            }catch (e : Exception){

            }
        }

    }


    private fun initFun() {
        mContext = this@LlApplicationNumber
        session = LanguageKeySession(mContext)
        sarthiSession = SarthiSession(mContext)

        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        viewModel = ViewModelProvider(this).get(DlApplStatusVM::class.java)

        try {
            llDetails = intent.getSerializableExtra(MultiServiceConstants.LLDetails) as FetchLlDetails
            applicationNumber = intent.getStringExtra(MultiServiceConstants.appNumber).toString()
            Mobile_no = intent.getStringExtra(MultiServiceConstants.Mobile_no).toString()
            selectedRtoCd = intent.getStringExtra(MultiServiceConstants.selectedRtoCd).toString()
            selectedRtoName = intent.getStringExtra(MultiServiceConstants.selectedRtoName).toString()

            dobValue = llDetails.DateOfBirth.trim()
            dlValue = llDetails.learningLicence.trim()
            fatherName = llDetails.ApplicantAddress.swdFullName.trim()
            clName = llDetails.FullName.trim()

            rtoCode = selectedRtoCd
            rtoName = selectedRtoName
            stateCode = llDetails.State.stCd

            mBinding.serviceLabel.text = sarthiSession.getName()

            /*
                        clPhoto = intent.getStringExtra("clPhoto").toString()
                        if (clPhoto.isNullOrEmpty()) {
                            mBinding.roundCardView.visibility = View.GONE
                        } else {
                            mBinding.roundCardView.visibility = View.VISIBLE
                            mBinding.ivReportTrafficViolationIcon.setImageBitmap(Utility.decodeBase64Bitmap(clPhoto))
                        }
            */

        } catch (e: Exception) {
        }

        viewModel.getDlApplStatus.observe(this) {
            mBinding.saveContinueToNext.setInProgress(false)
            if (it.statusCode.equals("00")) {
                if (it?.applStatusDetails?.isNotEmpty() == true) {
                    val applStatusDetails = it.applStatusDetails[0]
                    if (applStatusDetails?.applFlowStatusList?.isNotEmpty() == true) {
                        setUpFlowList(applStatusDetails.applFlowStatusList)
                    }
                }
            }else{
                Toast.makeText(this@LlApplicationNumber, it.statusDesc, Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun setUpFlowList(applFlowStatusList: List<ApplFlowStatusListItem?>) {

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
                pop_up_move(session.getPrefsData(LanguageConstants.LABEL_E_SIGN, getString(R.string.esign)))
            }
        }
    }

    private fun startPhotoActivity() {
        try{
            val intent = Intent(this, LlPhotoSignature::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, applicationNumber)
            intent.putExtra(EXTRA_ST_SIGN_DOB, llDetails.DateOfBirth.trim())
            intent.putExtra(MultiServiceConstants.DL, llDetails.learningLicence.trim())
            intent.putExtra(MultiServiceConstants.dob, llDetails.DateOfBirth.trim())
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, selectedRtoName)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, selectedRtoCd)
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
            startActivity(intent)
        }catch (e : Exception){}

    }

    private fun startDocActivity() {
        try{
            val intent = Intent(this, LlDocumentUpload::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, applicationNumber)
            intent.putExtra(EXTRA_ST_SIGN_DOB, llDetails.DateOfBirth.trim())
            intent.putExtra(MultiServiceConstants.DL, llDetails.learningLicence.trim())
            intent.putExtra(MultiServiceConstants.dob, llDetails.DateOfBirth.trim())
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, selectedRtoName)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, selectedRtoCd)
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
            startActivity(intent)
        }catch (e : Exception){}
    }

    private fun startFeeActivity() {
        try{
            val intent = Intent(this, LlPayment::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, applicationNumber)
            intent.putExtra(EXTRA_ST_SIGN_DOB, llDetails.DateOfBirth.trim())
            intent.putExtra(MultiServiceConstants.DL, llDetails.learningLicence.trim())
            intent.putExtra(MultiServiceConstants.dob, llDetails.DateOfBirth.trim())
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, selectedRtoName)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, selectedRtoCd)
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
            startActivity(intent)
        }catch (e : Exception){}
    }

    private fun startSlotsActivity() {
        try{
            val intent = Intent(this, LlSlots::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, applicationNumber)
            intent.putExtra(EXTRA_ST_SIGN_DOB, llDetails.DateOfBirth.trim())
            intent.putExtra(MultiServiceConstants.DL, llDetails.learningLicence.trim())
            intent.putExtra(MultiServiceConstants.dob, llDetails.DateOfBirth.trim())
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, selectedRtoName)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, selectedRtoCd)
            intent.putExtra(MultiServiceConstants.LLDetails, llDetails)
            startActivity(intent)
        }catch (e : Exception){}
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

            val newFileValue = File(path + MultiServiceConstants.screenshot + applicationNumber + MultiServiceConstants.png)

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

        val path = FileProvider.getUriForFile(this, BuildConfig.APPLICATION_ID + ".provider", file)
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.setDataAndType(path, "image/*")
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            startActivity(intent)
        } catch (e: java.lang.Exception) {
            Toast.makeText(
                this,
                session.getPrefsData(LanguageConstants.POPUP_PDF_ERROR, getString(R.string.pdf_error)),
                Toast.LENGTH_LONG
            ).show()
        }
    }
}