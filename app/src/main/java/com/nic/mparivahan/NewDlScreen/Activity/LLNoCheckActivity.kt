package com.nic.mparivahan.NewDlScreen.Activity

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.format.DateFormat
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.LLServices.GetLlPojo.LlstoDisplayMap
import com.nic.mparivahan.NewDlScreen.Modal.LLDetailsResultModal
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityDlAppBinding
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.NewDlRepository
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Repository.NewDlViewModal
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.NewDLService
import com.nic.mparivahan.dlservices.ui.editlearnerlicence.Service.NewDlFactory
import com.nic.mparivahan.dlservices.utilities.Utility
import org.bouncycastle.jcajce.provider.symmetric.TEA
import java.util.*
import kotlin.collections.ArrayList

class LLNoCheckActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDlAppBinding
    var cal = Calendar.getInstance()
    lateinit var pDialog: ProgressDialog
    lateinit var langSession: LanguageKeySession
    lateinit var sarthiSession: SarthiSession
    private lateinit var mContext: Context
    private lateinit var viewModal: NewDlViewModal
    private lateinit var service: NewDLService
    private lateinit var pref : SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDlAppBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LanguageChange.LLNoCheck(this, binding)
        pref = getSharedPreferences(MultiServiceConstants.AddVehicleClass, MODE_PRIVATE)
        pref.edit().clear().apply()
        initUI()
        listener()

        viewModal.checkLLEligibility.observe(this) {
            try {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
                if (it.statusDesc == MultiServiceConstants.success) {
                    if (it.LLDetails!!.size > 0)
                        showPopUp(it.LLDetails[0].llstoDisplayMap, it.LLDetails)
                } else if (Utility.isNotNullEmpty(it.LLDetails!![0].error)){
                    Toast.makeText(
                        this@LLNoCheckActivity,
                        it.LLDetails[0].error,
                        Toast.LENGTH_SHORT
                    ).show()
                }else if (Utility.isNotNullEmpty(it.LLDetails[0].dobError)){
                    Toast.makeText(
                        this@LLNoCheckActivity,
                        it.LLDetails[0].dobError,
                        Toast.LENGTH_SHORT
                    ).show()
                }else if (Utility.isNotNullEmpty(it.LLDetails[0].dateNotMatchError)){
                    Toast.makeText(
                        this@LLNoCheckActivity,
                        it.LLDetails[0].dateNotMatchError,
                        Toast.LENGTH_SHORT
                    ).show()
                }else if (Utility.isNotNullEmpty(it.LLDetails[0].invalidLLNo)){
                    Toast.makeText(
                        this@LLNoCheckActivity,
                        it.LLDetails[0].invalidLLNo,
                        Toast.LENGTH_SHORT
                    ).show()
                }else if (Utility.isNotNullEmpty(it.LLDetails[0].alreadyApplied)){
                    Toast.makeText(
                        this@LLNoCheckActivity,
                        it.LLDetails[0].alreadyApplied,
                        Toast.LENGTH_SHORT
                    ).show()
                }else if (Utility.isNotNullEmpty(it.LLDetails[0].alreadyHavingDL)){
                    Toast.makeText(
                        this@LLNoCheckActivity,
                        it.LLDetails[0].alreadyHavingDL,
                        Toast.LENGTH_SHORT
                    ).show()
                }else if (Utility.isNotNullEmpty(it.LLDetails[0].dlAppliedAfterFewDays)){
                    Toast.makeText(
                        this@LLNoCheckActivity,
                        it.LLDetails[0].dlAppliedAfterFewDays,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }
            }
        }

        viewModal.errorM.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun showPopUp(
        llstoDisplayMap: ArrayList<LlstoDisplayMap>,
        llDetailsResultModal: ArrayList<LLDetailsResultModal>?
    ) {
        val d = Dialog(this)
        d.setContentView(R.layout.confirm_new_dl_popup)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val llNoValue = d.findViewById(R.id.llNoValue) as TextView
        val oldLlNoValue = d.findViewById(R.id.oldLlNoValue) as TextView
        val covsValue = d.findViewById(R.id.covsValue) as TextView
        val equCovsValue = d.findViewById(R.id.equCovsValue) as TextView
        val issueDateValue = d.findViewById(R.id.issueDateValue) as TextView
        val expireOnValue = d.findViewById(R.id.expireOnValue) as TextView
        val llNoTv = d.findViewById(R.id.llNoTv) as TextView
        val covs = d.findViewById(R.id.covs) as TextView
        val equCovs = d.findViewById(R.id.equCovs) as TextView
        val issueDate = d.findViewById(R.id.issueDate) as TextView
        val expireOn = d.findViewById(R.id.expireOn) as TextView
        expireOn.text = langSession.getPrefsData(LanguageConstants.dl_expire_on , getString(R.string.expire_on))
        issueDate.text = langSession.getPrefsData(LanguageConstants.issue_date, getString(R.string.issue_date_sarthi)) + " :"
        llNoTv.text = langSession.getPrefsData(LanguageConstants.ll_number, getString(R.string.ll_no))
        covs.text = langSession.getPrefsData(LanguageConstants.dl_covs, getString(R.string.covs))
        equCovs.text = langSession.getPrefsData(LanguageConstants.dl_equ_covs, getString(R.string.equ_covs))
        if (Utility.isNotNullEmpty(llstoDisplayMap[0].llNumber))
            llNoValue.text = llstoDisplayMap[0].llNumber
        else
            llNoValue.text = ""

        if (Utility.isNotNullEmpty(llstoDisplayMap[0].oldLLNumber))
            oldLlNoValue.text = llstoDisplayMap[0].oldLLNumber
        else
            oldLlNoValue.text = ""

        if (Utility.isNotNullEmpty(llstoDisplayMap[0].covs))
            covsValue.text = llstoDisplayMap[0].covs
        else
            covsValue.text = ""

        if (Utility.isNotNullEmpty(llstoDisplayMap[0].equivalentCovs))
            equCovsValue.text = llstoDisplayMap[0].equivalentCovs
        else
            equCovsValue.text = ""

        if (Utility.isNotNullEmpty(llstoDisplayMap[0].issueDate))
            issueDateValue.text = llstoDisplayMap[0].issueDate
        else
            issueDateValue.text = ""

        if (Utility.isNotNullEmpty(llstoDisplayMap[0].expiresOn))
            expireOnValue.text = llstoDisplayMap[0].expiresOn
        else
            expireOnValue.text = ""
        val onBtn = d.findViewById(R.id.confirmTv) as TextView
        val cancelBtn = d.findViewById(R.id.cancelTv) as TextView
        cancelBtn.text = langSession.getPrefsData(LanguageConstants.BUTTON_CANCEL, getString(R.string.cancel))
        onBtn.text =
            langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        onBtn.text = langSession.getPrefsData(LanguageConstants.BUTTON_PROCEED, MultiServiceConstants.Proceed)
        cancelBtn.setOnClickListener {
            d.dismiss()
        }
        onBtn.setOnClickListener {
            d.dismiss()
            val intent = Intent(this@LLNoCheckActivity, NewDLPersonalDetailsActivity::class.java)
            intent.putParcelableArrayListExtra(MultiServiceConstants.LLDetails, llDetailsResultModal)
            intent.putExtra(MultiServiceConstants.llNo, binding.clNumber.text.toString())
            intent.putExtra(MultiServiceConstants.dob, binding.dlDob.text.toString())
            startActivity(intent)
        }
        d.show()
    }

    @SuppressLint("SetTextI18n")
    private fun listener() {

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


        binding.btnReset.setOnClickListener {
            binding.clNumber.setText("")
            binding.dlDob.text = ""
        }

        binding.btnSubmit.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {

                if (binding.clNumber.text.isEmpty()) {
                    Toast.makeText(
                        mContext,
                        langSession.getPrefsData(LanguageConstants.pls_enter_lln, getString(R.string.pls_enter_learner_driving_license_number)),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.clNumber.text.length < 10) {
                    Toast.makeText(
                        mContext,
                        langSession.getPrefsData(LanguageConstants.DL_VALID_MSG, getString(R.string.validate_message_dl)),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (binding.dlDob.text.isEmpty()) {
                    Toast.makeText(
                        mContext,
                        langSession.getPrefsData(LanguageConstants.KINDLY_ENTER_BD, getString(R.string.please_enter_bd)),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {

                    pDialog.show()
                    viewModal.checkLLExitOrNot(
                        binding.clNumber.text.toString(),
                        binding.dlDob.text.toString()
                    )

                }
            } else {
                Toast.makeText(
                    mContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            }
        }

    }

    private fun initUI() {
        mContext = this@LLNoCheckActivity
        sarthiSession = SarthiSession(mContext)
        langSession = LanguageKeySession(mContext)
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

        service = NewDLService.getOtpInstance(mContext)

        viewModal = ViewModelProvider(
            this,
            NewDlFactory(NewDlRepository(service))
        )[NewDlViewModal::class.java]
    }
}