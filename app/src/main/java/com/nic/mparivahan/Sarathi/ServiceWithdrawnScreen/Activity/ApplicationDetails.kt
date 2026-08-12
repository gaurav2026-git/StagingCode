package com.nic.mparivahan.Sarathi.ServiceWithdrawnScreen.Activity

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.format.DateFormat
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ServiceWithdrawnApplDetailsBinding
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.ServiceWithdrawnRepository
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.ServiceWithdrawnViewModal
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.ServiceWithdrawn
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.ServiceWithdrawnFactory
import com.nic.mparivahan.dlservices.utilities.Utility
import java.util.*

class ApplicationDetails : AppCompatActivity() {

    private lateinit var binding: ServiceWithdrawnApplDetailsBinding
    private lateinit var dialog: ProgressDialog
    private lateinit var mContext: Context
    lateinit var sarathiSession: SarthiSession
    lateinit var langSession: LanguageKeySession
    private lateinit var viewModal: com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.ServiceWithdrawnViewModal
    private lateinit var service: com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.ServiceWithdrawn
    var cal: Calendar = Calendar.getInstance()
    private lateinit var dateformate: String
    private var fatherName: String = ""
    private var fullName: String = ""
    private var relationType: String = ""
    private var mobileNo : String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ServiceWithdrawnApplDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this)
        dialog = ProgressDialog(this)
        dialog.setMessage(langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_GETTING_DETAILS, "Getting details..."))
        dialog.setCanceledOnTouchOutside(false)
        dialog.setCancelable(false)
        initFun()
        LanguageChange.WithdrawnAppDetails(this, binding)

        viewModal.checkEligibility.observe(this){
            try {
                if (dialog.isShowing)
                    dialog.dismiss()
                if (it.statusCd.equals("00", true)) {
                    fullName = it.result!![0].fName + " " + it.result[0].MName + " " + it.result[0].LName
                    fatherName = it.result[0].relativeFName + " " + it.result[0].relativeMName + " " + it.result[0].relativeLName
                    relationType = it.result[0].relationType
                    mobileNo = it.result[0].mobileNo
                    showConfirmationPopup()
                }else {
                    Toast.makeText(this, it.result!![0].errorMsg, Toast.LENGTH_SHORT).show()
                }

            }catch (e: java.lang.Exception){
                if (dialog.isShowing)
                    dialog.dismiss()
            }
        }
    }

    private fun initFun() {
        mContext = this@ApplicationDetails
        sarathiSession = SarthiSession(mContext)
        binding.include3.serviceLabel.text = sarathiSession.getName()
        binding.include3.backIcon.setOnClickListener {
            finish()
        }


        langSession = LanguageKeySession(mContext)
        service = ServiceWithdrawn.getInstance(mContext)

        viewModal = ViewModelProvider(
            this,
            ServiceWithdrawnFactory(
                ServiceWithdrawnRepository(
                    service
                )
            )
        )[ServiceWithdrawnViewModal::class.java]

        binding.datePikerCL.setOnClickListener {
            datePickerDialog()
        }

        binding.submitTv.setOnClickListener{
            try {
                if (binding.applicationNoEt.text.toString().isEmpty()){
                    Toast.makeText(this,
                        langSession.getPrefsData(
                            LanguageConstants.lbl_vahan_enter_application_number,
                            getString(R.string.enter_application_no)),
                        Toast.LENGTH_LONG
                    ).show()
                }else if (binding.applicantDate.text.toString().isEmpty() || binding.applicantDate.text.toString() == ""){
                    Toast.makeText(this,
                        langSession.getPrefsData(
                            LanguageConstants.EDIT_DL_SERV_DOB,
                            getString(R.string.enter_dob)),
                        Toast.LENGTH_LONG).show()
                }else {
                    if (dialog.isShowing)
                        dialog.dismiss()
                    dialog.show()
                    viewModal.getApplicationDetails(binding.applicationNoEt.text.toString(), dateformate)
                }
            }catch (e: Exception){
                e.printStackTrace()
                if (dialog.isShowing)
                    dialog.dismiss()
            }
        }

        binding.cancelTv.setOnClickListener {
            onBackPressed()
        }
    }

    @Suppress("NAME_SHADOWING")
    private fun datePickerDialog() {

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format(MultiServiceConstants.dd, cal.time) as String
                val month = DateFormat.format(MultiServiceConstants.MM, cal.time) as String
                val year = DateFormat.format(MultiServiceConstants.yyyy, cal.time) as String

                dateformate = "$day-$month-$year"
                Log.e("Date-", dateformate)
                binding.applicantDate.text = dateformate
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

    @SuppressLint("SetTextI18n")
    private fun showConfirmationPopup() {
        val d = Dialog(this)
        d.setContentView(R.layout.confirm_diloge_choose_sarthi)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val fullN = d.findViewById(R.id.fullNameTv) as TextView
        val fullNameTv = d.findViewById(R.id.fullNameValueTv) as TextView
        val fatherNameTv = d.findViewById(R.id.fatherNameValueTv) as TextView
        val guardianName = d.findViewById(R.id.fatherNameTv) as TextView
        val onBtn = d.findViewById(R.id.pop_up_close) as TextView
        val cancelBtn = d.findViewById(R.id.cancle) as TextView
        onBtn.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))
        if (Utility.isNotNullEmpty(relationType)){
            guardianName.text = "$relationType Name"
        }
        fullN.text = langSession.getPrefsData(LanguageConstants.FULL_NAME_SARTHI, getString(R.string.full_name_cancel))
        fullNameTv.text = ": $fullName"
        fatherNameTv.text = ": $fatherName"

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        onBtn.text = langSession.getPrefsData(LanguageConstants.BUTTON_PROCEED, MultiServiceConstants.Proceed)
        cancelBtn.text = langSession.getPrefsData(LanguageConstants.BUTTON_CANCEL, getString(R.string.cancel))
        cancelBtn.setOnClickListener {
            d.dismiss()
        }
        onBtn.setOnClickListener {
            d.dismiss()
            val intent = Intent(this@ApplicationDetails, OtpVerification::class.java)
            intent.putExtra(MultiServiceConstants.applNo, binding.applicationNoEt.text.toString().trim())
            intent.putExtra(MultiServiceConstants.fullName, fullName)
            intent.putExtra(MultiServiceConstants.fatherName, fatherName)
            intent.putExtra(MultiServiceConstants.mobileNo, mobileNo)
            intent.putExtra(MultiServiceConstants.dob, dateformate)
            startActivity(intent)

        }
        d.show()
    }
}