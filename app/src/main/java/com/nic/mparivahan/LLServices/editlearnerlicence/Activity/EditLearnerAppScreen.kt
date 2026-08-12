package com.nic.mparivahan.LLServices.editlearnerlicence.Activity

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.format.DateFormat
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.LLServices.editlearnerlicence.Repository.EditLLRepository
import com.nic.mparivahan.LLServices.editlearnerlicence.Repository.EditLearnerViewModal
import com.nic.mparivahan.LLServices.editlearnerlicence.Service.EditLearnerServices
import com.nic.mparivahan.LLServices.editlearnerlicence.Service.EditLlServiceFactory
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityEditLearnerApplBinding
import java.util.Calendar

class EditLearnerAppScreen : AppCompatActivity() {

    private lateinit var binding: ActivityEditLearnerApplBinding
    private lateinit var pDialog: ProgressDialog
    private lateinit var session: LanguageKeySession
    private lateinit var editLearnerVM: EditLearnerViewModal
    private lateinit var service: EditLearnerServices
    private var fatherName: String = ""
    private var mobileNo: String = ""
    private var fullName: String = ""
    private var transactionCode: String = ""
    private var reference : String = ""
    private var rtoCode : String = ""
    private var cal = Calendar.getInstance()
    private lateinit var formattedDate: String
    private lateinit var sarthiSession : SarthiSession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditLearnerApplBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initUI()
        LanguageChange.elApp(this, binding)

        editLearnerVM.editInfoSuccessModal.observe(this) {
            try {
                if (pDialog.isShowing)
                    pDialog.dismiss()

                if (it.statusCode.equals("00", true)) {
                    fullName = it.result!![0].fullName
                    fatherName = it.result[0].fatherFullName
                    transactionCode = it.result[0].transactionCode
                    mobileNo = it.result[0].mobileNumber
                    reference = it.result[0].reference
                    rtoCode = it.result[0].rtoCode
                    showConfirmationPopup()
                }else {
                    Toast.makeText(this@EditLearnerAppScreen, it.result!![0].errorMsg, Toast.LENGTH_SHORT).show()
                }
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        editLearnerVM.errorM.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()
        }
    }

    private fun showConfirmationPopup() {
        val d = Dialog(this)
        d.setContentView(R.layout.confirm_diloge_choose_sarthi)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val fullN = d.findViewById(R.id.fullNameTv) as TextView
        val fullNameTv = d.findViewById(R.id.fullNameValueTv) as TextView
        val fatherNameTv = d.findViewById(R.id.fatherNameValueTv) as TextView
        val onBtn = d.findViewById(R.id.pop_up_close) as TextView
        val cancelBtn = d.findViewById(R.id.cancle) as TextView
        onBtn.text =
            session.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        fullNameTv.text = ": $fullName"
        fatherNameTv.text = ": $fatherName"
        fullN.text = session.getPrefsData(LanguageConstants.FULL_NAME_SARTHI, getString(R.string.full_name_cancel))
        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
            session.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        onBtn.text = session.getPrefsData(LanguageConstants.BUTTON_PROCEED, "Proceed")
        cancelBtn.text = session.getPrefsData(LanguageConstants.BUTTON_CANCEL, getString(R.string.cancel))
        cancelBtn.setOnClickListener {
            d.dismiss()
        }
        onBtn.setOnClickListener {
            d.dismiss()
            val intent = Intent(this@EditLearnerAppScreen, EditApplOTPScreen::class.java)
            intent.putExtra("applNo", binding.applNoEt.text.toString().trim())
            intent.putExtra("fullName", fullName)
            intent.putExtra("fatherName", fatherName)
            intent.putExtra("transCode", transactionCode)
            intent.putExtra("mobileNo", mobileNo)
            intent.putExtra("reference", reference)
            intent.putExtra("rtoCd", rtoCode)
            startActivity(intent)

        }
        d.show()
    }

    private fun initUI() {
        sarthiSession = SarthiSession(this@EditLearnerAppScreen)
        binding.mHeader.serviceLabel.text = sarthiSession.getName()
        binding.mHeader.backIcon.setOnClickListener {
            finish()
        }
        session = LanguageKeySession(this@EditLearnerAppScreen)
        pDialog = ProgressDialog(this@EditLearnerAppScreen)
        pDialog.setMessage(
            session.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                getString(R.string.please_wait)
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        service = EditLearnerServices.getInstance(this@EditLearnerAppScreen)

        editLearnerVM = ViewModelProvider(
            this,
            EditLlServiceFactory(EditLLRepository(service))
        )[EditLearnerViewModal::class.java]

        binding.resetTv.setOnClickListener {
            binding.applNoEt.setText("")
            binding.txtDobVal.text = ""
        }

        binding.submitTv.setOnClickListener {
            if (binding.applNoEt.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    session.getPrefsData(
                        LanguageConstants.lbl_vahan_enter_application_number,
                        getString(R.string.enter_application_no)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            } else if (binding.txtDobVal.text.toString().isEmpty()) {
                Toast.makeText(
                    this,
                    session.getPrefsData(
                        LanguageConstants.EDIT_DL_SERV_DOB,
                        getString(R.string.enter_dob)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            } else {
                pDialog.show()
                editLearnerVM.getLearnerInfo(
                    binding.applNoEt.text.toString(),
                    binding.txtDobVal.text.toString()
                )
            }
        }

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format("dd", cal.time) as String
                val month = DateFormat.format("MM", cal.time) as String
                val yearValue = DateFormat.format("yyyy", cal.time) as String

                formattedDate = "$day-$month-$yearValue"
                binding.txtDobVal.text = "$day-$month-$yearValue"
            }

        binding.txtDobVal.setOnClickListener {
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
    }
}