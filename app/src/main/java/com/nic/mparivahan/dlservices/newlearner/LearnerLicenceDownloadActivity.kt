package com.nic.mparivahan.dlservices.newlearner

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.text.format.DateFormat
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.BuildConfig
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityLearnerDownloadBinding
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLLRepository
import com.nic.mparivahan.dlservices.ui.newlearner.Repository.NewLearnerLicenceViewModal
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLLServices
import com.nic.mparivahan.dlservices.ui.newlearner.Service.NewLlServiceFactory
import com.nic.mparivahan.dlservices.utilities.Utility
import com.nic.mparivahan.dlservices.utilities.checkStoragePermission
import java.io.File
import java.io.FileOutputStream
import java.util.*

class LearnerLicenceDownloadActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLearnerDownloadBinding
    lateinit var langSession: LanguageKeySession
    var cal = Calendar.getInstance()
    private lateinit var learnerLicenceVM: NewLearnerLicenceViewModal
    private lateinit var service: NewLLServices
    lateinit var sarthiSession: SarthiSession
    lateinit var pDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLearnerDownloadBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initUI()

        learnerLicenceVM.downloadLLResponseModal.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                if (it.status_code.equals(MultiServiceConstants.DZ, true) && it.status_desc.equals(MultiServiceConstants.Success, true) && Utility.isNotNullEmpty(it.LLPrintStatus)) {
                    convertStringIntoPDf(it.LLPrintStatus)
                } else {
                    if (Utility.isNotNullEmpty(it.status_desc)) {
                        Toast.makeText(
                            this@LearnerLicenceDownloadActivity,
                            it.status_desc,
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(
                            this@LearnerLicenceDownloadActivity,
                            langSession.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                MultiServiceConstants.went_wrong
                            ),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (pDialog.isShowing)
                    pDialog.dismiss()

                Toast.makeText(
                    this@LearnerLicenceDownloadActivity,
                    langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                            MultiServiceConstants.went_wrong
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        learnerLicenceVM.errorM.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
            Toast.makeText(
                this@LearnerLicenceDownloadActivity,
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                        MultiServiceConstants.went_wrong
                ),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun convertStringIntoPDf(llPrintStatus: String) {
        try {
            val dir_path = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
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

            //val fName = "my_pdf_file" + ".pdf"
            val fName = binding.applNoEt.text.toString() + System.currentTimeMillis()
            val newFileValue = File(dir_path + fName)

            if (!newFileValue.exists()) {
                val pdfAsBytes: ByteArray =
                    android.util.Base64.decode(llPrintStatus, android.util.Base64.DEFAULT)
                val os = FileOutputStream(newFileValue)
                os.write(pdfAsBytes)
                os.flush()
                os.close()
            }

            val path =
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                    .toString() + "/" + MultiServiceConstants.m_doc + "/" + /*"my_pdf_file.pdf"*/fName

            pdfFile = File(path)
            val path1 = FileProvider.getUriForFile(
                this@LearnerLicenceDownloadActivity,
                BuildConfig.APPLICATION_ID + MultiServiceConstants.provider,
                pdfFile
            )
            Log.e("create pdf uri path==>", "" + path1)
            try {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.setDataAndType(path1, MultiServiceConstants.application_pdf)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                startActivity(intent)
                //finish();
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }catch (e: Exception){
            e.printStackTrace()
        }
    }

    @SuppressLint("SetTextI18n", "NewApi")
    private fun initUI() {
        langSession = LanguageKeySession(this@LearnerLicenceDownloadActivity)
        sarthiSession = SarthiSession(this@LearnerLicenceDownloadActivity)
        binding.mHeader.serviceLabel.text = sarthiSession.getName()
        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )

        pDialog.setCancelable(true)
        pDialog.setCanceledOnTouchOutside(true)

        service = NewLLServices.getInstance(this@LearnerLicenceDownloadActivity)

        learnerLicenceVM = ViewModelProvider(
            this,
            NewLlServiceFactory(NewLLRepository(service))
        )[NewLearnerLicenceViewModal::class.java]

        binding.btnCancel.setOnClickListener {
            onBackPressed()
        }

        binding.mHeader.backIcon.setOnClickListener { onBackPressed() }

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format(MultiServiceConstants.dd, cal.time) as String
                val month = DateFormat.format(MultiServiceConstants.MM, cal.time) as String
                val yearValue = DateFormat.format(MultiServiceConstants.yyyy, cal.time) as String

                binding.dlDob.text = "$day-$month-$yearValue"
            }


        binding.dlDob.setOnClickListener {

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

        binding.btnSubmit.setOnClickListener {
            if (binding.applNoEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this@LearnerLicenceDownloadActivity, langSession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_APPLICATION,
                        this.getString(R.string.please_enter_valid_app_no)
                    ), Toast.LENGTH_SHORT
                ).show()
            } else if (binding.dlDob.text.isEmpty()) {
                Toast.makeText(
                    this@LearnerLicenceDownloadActivity,
                    langSession.getPrefsData(
                        LanguageConstants.KINDLY_ENTER_BD,
                        getString(R.string.please_enter_bd)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                try {
                    if (checkStoragePermission(this)) {
                        pDialog.show()
                        /*val applicationNoEncoded: String = Base64.getEncoder()
                            .encodeToString(binding.applNoEt.text.toString().toByteArray())
                        val dobEncoded: String = Base64.getEncoder()
                            .encodeToString(binding.dlDob.text.toString().toByteArray())*/

                        learnerLicenceVM.checkLLDownloadStatus(
                            binding.applNoEt.text.toString(),
                            binding.dlDob.text.toString()
                        )
                    }
                } catch (e: java.lang.Exception) {
                    e.printStackTrace()
                    if (pDialog.isShowing)
                        pDialog.dismiss()
                }
            }
        }
    }
}