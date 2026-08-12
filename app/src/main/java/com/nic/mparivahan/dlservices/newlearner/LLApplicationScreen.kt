package com.nic.mparivahan.dlservices.newlearner

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.NewDlScreen.Modal.LLDetailsResultModal
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityDlApplicationScreenBinding
import com.nic.mparivahan.dlservices.data.model.ApplFlowStatusListItem
import com.nic.mparivahan.dlservices.ui.DLServiceFinalSubmitedActivity
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusVM
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_APPNO
import com.nic.mparivahan.dlservices.utilities.EXTRA_ST_SIGN_DOB
import com.nic.mparivahan.dlservices.utilities.checkStoragePermission
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat

class LLApplicationScreen : AppCompatActivity() {

    lateinit var mBinding: ActivityDlApplicationScreenBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    lateinit var sarathiSession: SarthiSession
    var applicationNumber = ""
    //lateinit var dlValue: String
    lateinit var dobValue: String
    private lateinit var viewModel: DlApplStatusVM
    lateinit var sarthiSession: SarthiSession

    private var rtoCode: String = ""
    private var stateCode: String = ""
    private var rtoName: String = ""
    private var Mobile_no: String = ""
    private var aadharPhoto : String = ""
    //private var llDetails: ArrayList<LLDetailsResultModal> = ArrayList()

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_dl_application_screen)

        mBinding = ActivityDlApplicationScreenBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        initFun()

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
            applicationNumber.let {
                mBinding.saveContinueToNext.setInProgress(true)
                viewModel.checkDlApplStatus(it, dobValue)
            }
        }

    }


    private fun initFun() {
        mContext = this@LLApplicationScreen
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
            applicationNumber = intent.getStringExtra(MultiServiceConstants.appNumber).toString()
            dobValue = intent.getStringExtra(MultiServiceConstants.dobValue).toString()
            Mobile_no = intent.getStringExtra(MultiServiceConstants.mobileNo)!!
            rtoName = intent.getStringExtra(MultiServiceConstants.rtoName)!!
            rtoCode = intent.getStringExtra(MultiServiceConstants.rtoCd)!!
            stateCode = intent.getStringExtra(MultiServiceConstants.stateCd)!!
            aadharPhoto = intent.getStringExtra(MultiServiceConstants.aadharPhoto)!!
            mBinding.serviceLabel.text = sarthiSession.getName()


        } catch (e: Exception) {
            e.printStackTrace()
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
            }
        }

//        mBinding.downloadAcknow.setOnClickListener {
//            if (checkStoragePermission(this)) {
//                downloadPDF(llDetails)
//            }
//        }

        mBinding.mvvmBack.setOnClickListener {
            val intent = Intent(this, DashBoard::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    private fun downloadPDF(result: LLDetailsResultModal) {
        //Generate_the_pdf(this).execute(result)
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
            bitmap.compress(Bitmap.CompressFormat.PNG, 70, fileOutputStream)
            fileOutputStream.flush()
            fileOutputStream.close()

            shareScreenShot(newFileValue)
        } catch (e: Throwable) {
            e.printStackTrace()
        }
    }

    private fun shareScreenShot(file: File) {

        val path = FileProvider.getUriForFile(this, BuildConfig.APPLICATION_ID + MultiServiceConstants.provider, file)
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.setDataAndType(path, MultiServiceConstants.image)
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

    private fun setUpFlowList(applFlowStatusList: List<ApplFlowStatusListItem?>) {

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
            371,132 -> {
                startSlotsActivity()
            }
            455 -> {
                pop_up_move(session.getPrefsData(LanguageConstants.LABEL_E_SIGN, getString(R.string.esign)))
            }
        }
    }

    private fun startPhotoActivity() {
        try{
            val intent = Intent(this, LLPhotoSign::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, applicationNumber)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dobValue)
            //intent.putExtra("DL", dlValue)
            intent.putExtra(MultiServiceConstants.dob, dobValue)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, rtoName)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, rtoCode)
            intent.putExtra(MultiServiceConstants.aadharPhoto, aadharPhoto)
            startActivity(intent)

        }catch (e : Exception){

        }
    }

    private fun startDocActivity() {
        try{
            val intent = Intent(this, LLDocUpload::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, applicationNumber)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dobValue)
            //intent.putExtra("DL", dlValue)
            intent.putExtra(MultiServiceConstants.dob, dobValue)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, rtoName)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, rtoCode)
            intent.putExtra(MultiServiceConstants.aadharPhoto, aadharPhoto)
            startActivity(intent)

        }catch (e : Exception){}
    }

    private fun startFeeActivity() {
        try{
            val intent = Intent(this, LLFeePayment::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, applicationNumber)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dobValue)
            //intent.putExtra("DL", dlValue)
            intent.putExtra(MultiServiceConstants.dob, dobValue)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, rtoName)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, rtoCode)
            intent.putExtra(MultiServiceConstants.aadharPhoto, aadharPhoto)
            startActivity(intent)

        }catch (e : Exception){}
    }

    private fun startSlotsActivity() {
        try{
            val intent = Intent(this, LLSlots::class.java)
            intent.putExtra(EXTRA_ST_SIGN_APPNO, applicationNumber)
            intent.putExtra(EXTRA_ST_SIGN_DOB, dobValue)
            //intent.putExtra("DL", dlValue)
            intent.putExtra(MultiServiceConstants.dob, dobValue)
            intent.putExtra(MultiServiceConstants.Mobile_no, Mobile_no)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, rtoName)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, rtoCode)
            intent.putExtra(MultiServiceConstants.aadharPhoto, aadharPhoto)
            startActivity(intent)

        }catch (e : Exception){}
    }

//    @SuppressLint("SimpleDateFormat")
//    fun changeDlDateFun(date: String): String {
//        return try {
//            val inputFormat = SimpleDateFormat("yyyy-MM-dd")
//            val outFormat = SimpleDateFormat("dd-MM-yyyy")
//            outFormat.format(inputFormat.parse(date)!!)
//        } catch (e: Exception) {
//            e.printStackTrace()
//            changeDlDateFun(date)
//        }
//    }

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
}