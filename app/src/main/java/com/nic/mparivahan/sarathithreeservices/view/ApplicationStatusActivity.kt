package com.nic.mparivahan.Sarathithreeservices.view

import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.text.format.DateFormat
import android.util.Base64
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.Conts.LanguageChange.Companion.applicationStatus
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Forms.FormRepo
import com.nic.mparivahan.DLServicesAuth.Forms.FormsInterface
import com.nic.mparivahan.DLServicesAuth.Forms.FormsModeFactory
import com.nic.mparivahan.DLServicesAuth.Forms.FormsVM
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.Echallan.ProgressApplication
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathithreeservices.model.ResponseBody
import com.nic.mparivahan.Sarathithreeservices.network.GetApplStatusService
import com.nic.mparivahan.Sarathithreeservices.network.NetworkStatus
import com.nic.mparivahan.Sarathithreeservices.repository.GetApplInfoRepo
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVM
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVMFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.databinding.ActivityApplicationStatusBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusVM
import com.nic.mparivahan.dlservices.utilities.checkStoragePermission
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*


class ApplicationStatusActivity : BaseActivity() {

    lateinit var mBinding: ActivityApplicationStatusBinding
    var cal: Calendar = Calendar.getInstance()
    private lateinit var dateformate: String
    private lateinit var appNo: String
    private lateinit var dob: String

    private lateinit var appStatusVM: ApplicationStatusVM
    lateinit var appInfoService: GetApplStatusService

    private var progress: Progress? = null
    lateinit var sarthiSession: SarthiSession
    private lateinit var title_name: String

    lateinit var session: LanguageKeySession

    lateinit var mFormsVM: FormsVM
    lateinit var mFormsInterface: FormsInterface
    private lateinit var viewModel: DlApplStatusVM

    lateinit var mContext: Context
    lateinit var langSession: LanguageKeySession
    private var mProgressApplication: ProgressApplication? = null
    lateinit var sarathiSession: SarthiSession

    lateinit var respBody: ResponseBody

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = ActivityApplicationStatusBinding.inflate(layoutInflater)
        setContentView(mBinding.root)
        applicationStatus(this, mBinding)

        mContext = this@ApplicationStatusActivity
        sarathiSession = SarthiSession(mContext)
        langSession = LanguageKeySession(this)

        appInfoService = GetApplStatusService.getlInstance(mContext)

        mFormsInterface = FormsInterface.getInstance(mContext)
        mFormsVM = ViewModelProvider(
                this,
                FormsModeFactory(FormRepo(mFormsInterface))
        ).get(FormsVM::class.java)

        viewModel = ViewModelProvider(this).get(DlApplStatusVM::class.java)

        //languageData()
        initView()
        listener()
    }

    private fun initView() {


        mBinding.include3.backIcon.setOnClickListener(View.OnClickListener {

            finish()
//            VUtility.exitAppPopUp(
//                    this,
//                    langSession.getPrefsData(
//                            LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
//                            this.getString(R.string.are_you_sure_you_want_to_leave)
//                    )
//            )

        })


        appStatusVM = ViewModelProvider(
                this,
                ApplicationStatusVMFactory(GetApplInfoRepo(appInfoService))
        ).get(ApplicationStatusVM::class.java)

        sarthiSession = SarthiSession(this)
        title_name = sarthiSession.getName()

        mBinding.topTitleTv.text = title_name
        mBinding.include3.serviceLabel.text = sarthiSession.getName()

        if (title_name == "Dispose Application") {
            mBinding.noteTitleTv.visibility = View.VISIBLE
            mBinding.noteInfo.visibility = View.VISIBLE
            mBinding.applicationNoEt.hint =
                    langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_APPL_NO, "")
            mBinding.applicantDate.hint = getString(R.string.enter_date)
        } else {
            mBinding.noteTitleTv.visibility = View.GONE
            mBinding.noteInfo.visibility = View.GONE
        }


        getAppStatusResponse()

        mFormsVM.mForms1.observe(this) {

            if (it.status_code.equals("11", true)) {
                pop_up_pdf_1(
                        langSession.getPrefsData(
                                LanguageConstants.LABEL_FORM_DOWNLOAD,
                                getString(R.string.form1_download)
                        ), it.form_report
                )
            } else {
                pop_up_msg(mContext, it.status_desc)
            }
        }

        mFormsVM.mFormsVMM.observe(this) {

            if (it.status_code.equals("11", true)) {
                pop_up_pdf_2(
                        langSession.getPrefsData(
                                LanguageConstants.LABEL_FORM2_DOWNLOAD,
                                getString(R.string.form2_download)
                        ), it.form_report
                )
            } else {
                pop_up_msg(mContext, it.status_desc)
            }
        }


        mFormsVM.mFormsVM1.observe(this) {

            if (it.status_code.equals("11", true)) {
                pop_up_pdf_1A(
                        langSession.getPrefsData(
                                LanguageConstants.LABEL_FORM1_DOWNLOAD,
                                getString(R.string.form1a_download)
                        ), it.form_report
                )
            } else {
                pop_up_msg(mContext, it.status_desc)
            }
        }

        viewModel.getAcknoSlotsStatus.observe(this) {

            if (it != null) {
                try {

                    if (it.has("Reportdets")) {

                        var Reportdets = it.getString("Reportdets")
                        pop_up_slot(
                                langSession.getPrefsData(
                                        LanguageConstants.APP_SLIP_SAVED,
                                        "Appointment Receipt is saved successfully in storage"
                                ), Reportdets
                        )

                    }
                } catch (Eoor: Exception) {
                    pop_up_msg(
                            mContext,
                            langSession.getPrefsData(
                                    LanguageConstants.record_error_msg,
                                    getString(R.string.unable_to_get_details)
                            )
                    )
                    Eoor.printStackTrace()
                }
            } else {

            }

        }
    }


    private fun listener() {

        mBinding.datePikerCL.setOnClickListener {
            datePickerDialog()
        }

        mBinding.submitTv.setOnClickListener {

            if (sarthiSession.getCode().equals("901", true)) {
                if (mBinding.applicationNoEt.text.toString() == "") {
                    Toast.makeText(
                            this,
                            langSession.getPrefsData(
                                    LanguageConstants.lbl_vahan_enter_application_number,
                                    getString(R.string.enter_application_no)
                            ),
                            Toast.LENGTH_LONG
                    ).show()
                } else if (mBinding.applicantDate.text.toString() == "") {
                    Toast.makeText(
                            this,
                            langSession.getPrefsData(
                                    LanguageConstants.EDIT_DL_SERV_DOB,
                                    getString(R.string.enter_dob)
                            ),
                            Toast.LENGTH_LONG
                    ).show()
                } else {
                    if (NetworkStatus.networkAvailable(this)) {
                        val c = Intent(this, ReprintReceipt::class.java)
                        c.putExtra("app_no", mBinding.applicationNoEt.text.toString())
                        c.putExtra("app_dob", mBinding.applicantDate.text.toString())
                        startActivity(c)
                    } else {
                        Toast.makeText(
                                this,
                                langSession.getPrefsData(
                                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                        getString(R.string.kindly_check_your_internet_connection)
                                ),
                                Toast.LENGTH_LONG
                        ).show()
                    }
                }
            } else {
                appNo = mBinding.applicationNoEt.text.toString()
                dob = mBinding.applicantDate.text.toString()

                if (appNo == "") {
                    Toast.makeText(
                            this,
                            langSession.getPrefsData(
                                    LanguageConstants.lbl_vahan_enter_application_number,
                                    getString(R.string.enter_application_no)
                            ),
                            Toast.LENGTH_LONG
                    ).show()
                } else if (dob == "") {
                    Toast.makeText(
                            this,
                            langSession.getPrefsData(
                                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                    getString(R.string.kindly_check_your_internet_connection)
                            ),
                            Toast.LENGTH_LONG
                    ).show()
                } else {
                    if (checkStoragePermission(this)) {
                        if (NetworkStatus.networkAvailable(this)) {
                            setProgressDialogVisibility(true)
                            appStatusVM.getAppInfoData(this@ApplicationStatusActivity, appNo, dob)
                        } else {
                            Toast.makeText(
                                    this, langSession.getPrefsData(
                                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                    getString(R.string.kindly_check_your_internet_connection)
                            ), Toast.LENGTH_LONG
                            )
                                    .show()
                        }

                    }
                }
            }
        }

        /*
                mBinding.include3.backIcon.setOnClickListener {
                    finish()
                }
        */

        mBinding.cancelTv.setOnClickListener {
            finish()
        }
    }

    private fun getAppStatusResponse() {

        appStatusVM.getAppInfo.observe(this) {

            setProgressDialogVisibility(false)

            try {

                respBody = it.responseBody!!

                if (it.responseMessage?.statusCode == 200) {

                    if (title_name == "Withdraw Services") {
                        val intent = Intent()
                        intent.setClass(this, WithdrawDetailsActivity::class.java)
                        intent.putExtra("app_no", appNo)
                        intent.putExtra("dob", dob)
                        //intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                        startActivity(intent)

                    }
                    //else if (title_name.equals(getString(R.string.view_from_2), ignoreCase = true)) {
                    else if (sarthiSession.getCode().equals("1002", ignoreCase = true)) {
                        try {
                            Log.d("android.util.Base64", "$appNo-$dob")
                            val applNumber = appNo.toByteArray(charset("UTF-8"))
                            val applNumber_base64 = android.util.Base64.encodeToString(
                                    applNumber,
                                    android.util.Base64.DEFAULT
                            )

                            val dob_data = dob.toByteArray(charset("UTF-8"))
                            val dob_base64 = android.util.Base64.encodeToString(
                                    dob_data, android.util.Base64.DEFAULT
                            )

                            if (NetworkStatus.networkAvailable(this)) {
                                mFormsVM.form2VM(applNumber_base64, dob_base64)
                            } else {
                                Toast.makeText(
                                        this,
                                        langSession.getPrefsData(
                                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                                getString(R.string.kindly_check_your_internet_connection)
                                        ), Toast.LENGTH_LONG
                                )
                                        .show()
                            }

                        } catch (e: Exception) {

                            pop_up_msg(
                                    mContext, langSession.getPrefsData(
                                    LanguageConstants.record_error_msg,
                                    "Record not found"
                            )
                            )
                        }

                    } else if (sarthiSession.getCode().equals("1001", ignoreCase = true)) {
                        try {
                            val applNumber = appNo.toByteArray(charset("UTF-8"))
                            val applNumber_base64 = android.util.Base64.encodeToString(
                                    applNumber,
                                    android.util.Base64.DEFAULT
                            )

                            val dob_data = dob.toByteArray(charset("UTF-8"))
                            val dob_base64 = android.util.Base64.encodeToString(
                                    dob_data, android.util.Base64.DEFAULT
                            )

                            if (NetworkStatus.networkAvailable(this)) {
                                mFormsVM.form1VM(applNumber_base64, dob_base64)
                            } else {
                                Toast.makeText(
                                        this,
                                        langSession.getPrefsData(
                                                LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                                                getString(R.string.kindly_check_your_internet_connection)
                                        ), Toast.LENGTH_LONG
                                ).show()
                            }

                        } catch (e: Exception) {
                            pop_up_msg(
                                    mContext, langSession.getPrefsData(
                                    LanguageConstants.record_error_msg,
                                    "Record not found"
                            )
                            )
                        }

                    }
                    //else if (title_name.equals(getString(R.string.view_form_one_a), ignoreCase = true)) {
                    else if (sarthiSession.getCode().equals("1000", ignoreCase = true)) {

                        try {
                            Log.d("android.util.Base64", "$appNo-$dob")
                            val applNumber = appNo.toByteArray(charset("UTF-8"))
                            val applNumber_base64 = android.util.Base64.encodeToString(
                                    applNumber,
                                    android.util.Base64.DEFAULT
                            )

                            val dob_data = dob.toByteArray(charset("UTF-8"))
                            val dob_base64 = android.util.Base64.encodeToString(
                                    dob_data,
                                    android.util.Base64.DEFAULT
                            )

                            if (NetworkStatus.networkAvailable(this)) {
                                mFormsVM.form1AVM(applNumber_base64, dob_base64)
                            } else {
                                Toast.makeText(
                                        this,
                                        getString(R.string.no_internet),
                                        Toast.LENGTH_LONG
                                )
                                        .show()
                            }
                        } catch (e: Exception) {
                            pop_up_msg(
                                    mContext,
                                    langSession.getPrefsData(
                                            LanguageConstants.record_error_msg,
                                            "Record not found"
                                    )
                            )
                        }
                    } else if (sarthiSession.getCode().equals("902", ignoreCase = true)) {
                        try {
                            if (NetworkStatus.networkAvailable(this)) {
                                viewModel.checkAcknoSlotsStatus(appNo, dob)
                            } else {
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
                            pop_up_msg(
                                    mContext, langSession.getPrefsData(
                                    LanguageConstants.record_error_msg,
                                    "Record not found"
                            )
                            )
                        }
                    } else {
                        val intent = Intent()
                        intent.setClass(this, ApplicationDetailsActivity::class.java)
                        intent.putExtra("app_no", appNo)
                        intent.putExtra("dob", dob)
                        intent.putExtra("respBody", respBody)
                        startActivity(intent)

                    }
                } else {
                    pop_up_msg(mContext, it.responseMessage?.developerMessage)
                }
            } catch (e: Exception) {
                pop_up_msg(
                        mContext, langSession.getPrefsData(
                        LanguageConstants.record_error_msg,
                        "Record not found"
                )
                )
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

    @Suppress("NAME_SHADOWING")
    private fun datePickerDialog() {

        val dateSetListener =
                DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                    cal.set(Calendar.YEAR, year)
                    cal.set(Calendar.MONTH, monthOfYear)
                    cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                    val day = DateFormat.format("dd", cal.time) as String
                    val month = DateFormat.format("MM", cal.time) as String
                    val year = DateFormat.format("yyyy", cal.time) as String

                    dateformate = "$day-$month-$year"
                    Log.e("Date-", dateformate)
                    mBinding.applicantDate.text = dateformate
                }

        val datePickerDialog = DatePickerDialog(
                this,
                dateSetListener,
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
        )

        datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
        datePickerDialog.show()
        datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(Color.BLACK)
        datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(Color.RED)
    }

    override fun onBackPressed() {
        finish()
    }

    private fun pop_up_pdf_1(message: String?, pdfUrl: String) {

        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
                langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener {
            d.dismiss()
            try {
                var dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                            .toString() + "/" + "mParivahan_doc" + "/"
                } else {
                    Environment.getExternalStorageDirectory()
                            .toString() + "/" + "mParivahan_doc" + "/"
                }

                var pdfFile = File(dir_path)
                if (!pdfFile.exists()) {
                    pdfFile.mkdirs()
                }

                val numOne: Long = System.currentTimeMillis()

                val fName = appNo + "_" + numOne.toString() + ".pdf"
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
                                .toString() + "/" + "mParivahan_doc" + "/" + /*"my_pdf_file.pdf"*/appNo + "_" + numOne.toString() + ".pdf"

                pdfFile = File(path)
                val path1 = FileProvider.getUriForFile(
                        mContext,
                        BuildConfig.APPLICATION_ID + ".provider",
                        pdfFile)
                Log.e("create pdf uri path==>", "" + path1)
                try {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.setDataAndType(path1, "application/pdf")
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    startActivity(intent)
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

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
                langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener {
            d.dismiss()
            try {
                var dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                            .toString() + "/" + "mParivahan_doc" + "/"
                } else {
                    Environment.getExternalStorageDirectory()
                            .toString() + "/" + "mParivahan_doc" + "/"
                }

                var pdfFile = File(dir_path)
                if (!pdfFile.exists()) {
                    pdfFile.mkdirs()
                }

                val numTwo: Long = System.currentTimeMillis()

                val fName = appNo + "_" + numTwo.toString() + ".pdf"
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
                                .toString() + "/" + "mParivahan_doc" + "/" + /*"my_pdf_file.pdf"*/appNo + "_" + numTwo.toString() + ".pdf"

                pdfFile = File(path)
                val path1 = FileProvider.getUriForFile(
                        mContext,
                        BuildConfig.APPLICATION_ID + ".provider",
                        pdfFile
                )
                Log.e("create pdf uri path==>", "" + path1)
                try {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.setDataAndType(path1, "application/pdf")
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    startActivity(intent)
                } catch (e: Exception) {
                }

            } catch (e: Exception) {
            }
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

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
                langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener {
            d.dismiss()
            try {
                var dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                            .toString() + "/" + "mParivahan_doc" + "/"
                } else {
                    Environment.getExternalStorageDirectory()
                            .toString() + "/" + "mParivahan_doc" + "/"
                }

                var pdfFile = File(dir_path)
                if (!pdfFile.exists()) {
                    pdfFile.mkdirs()
                }

                val number: Long = System.currentTimeMillis()

                val fName = appNo + "_" + number.toString() + ".pdf"
                val newFileValue = File(dir_path + fName)

                if (!newFileValue.exists()) {
                    val pdfAsBytes: ByteArray =
                            Base64.decode(pdfUrl, Base64.DEFAULT)
                    val os = FileOutputStream(newFileValue)
                    os.write(pdfAsBytes)
                    os.flush()
                    os.close()
                }

                val path =  Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                           .toString() + "/" + "mParivahan_doc" + "/" + /*"my_pdf_file.pdf"*/appNo + "_" + number.toString() + ".pdf"

                pdfFile = File(path)
                val path1 = FileProvider.getUriForFile(
                        mContext,
                        BuildConfig.APPLICATION_ID + ".provider",
                        pdfFile
                )
                Log.e("create pdf uri path==>", "" + path1)
                try {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.setDataAndType(path1, "application/pdf")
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

    private fun pop_up_slot(message: String?, pdfUrl: String) {

        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
                langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener {
            d.dismiss()
            try {
                var dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                            .toString() + "/" + "mParivahan_doc" + "/"
                } else {
                    Environment.getExternalStorageDirectory()
                            .toString() + "/" + "mParivahan_doc" + "/"
                }

                var pdfFile = File(dir_path)
                if (!pdfFile.exists()) {
                    pdfFile.mkdirs()
                }

                val numSlot: Long = System.currentTimeMillis()
                //val fName = appNo + "_slot"
                val fName = appNo + "_" + numSlot.toString() + ".pdf"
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
                                .toString() + "/" + "mParivahan_doc" + "/" + /*"my_pdf_file.pdf"*/appNo + "_" + numSlot.toString() + ".pdf"

                pdfFile = File(path)
                val path1 = FileProvider.getUriForFile(
                        mContext,
                        BuildConfig.APPLICATION_ID + ".provider",
                        pdfFile
                )
                Log.e("create pdf uri path==>", "" + path1)
                try {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.setDataAndType(path1, "application/pdf")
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

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
                langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

}