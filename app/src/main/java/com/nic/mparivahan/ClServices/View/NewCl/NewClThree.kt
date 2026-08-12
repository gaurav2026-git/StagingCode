package com.nic.mparivahan.ClServices.View.NewCl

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
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityNewClThreeBinding
import com.nic.mparivahan.dlservices.data.model.*
import java.util.*

class NewClThree : AppCompatActivity() {

     lateinit var mBinding: ActivityNewClThreeBinding
    lateinit var mContext: Context
    lateinit var pDialog: ProgressDialog
    lateinit var session: LanguageKeySession
    lateinit var sarathiSession: SarthiSession

    lateinit var clFirstName: String
    var clMiddleName: String = ""
    lateinit var clLastName: String
    lateinit var clRelation: String
    lateinit var relFirstName: String
    lateinit var relMiddleName: String
    lateinit var relLastName: String
    lateinit var appGender: String
    lateinit var appDob: String
    lateinit var clEdu: String
    lateinit var clBlood: String
    lateinit var clPhone: String
    lateinit var clEmail: String
    lateinit var clMobile: String
    lateinit var clAlterMobile: String
    lateinit var mark1: String
    lateinit var mark2: String
    lateinit var state_code: String
    lateinit var rto_code: String
    lateinit var rto_name: String

    var perHouseNo: String? = ""
    var perStreet: String? = ""
    var perLocation: String? = ""
    var permVillageOrTown: String? = ""
    var perSubDistrict: String? = ""
    var perDistrict: String? = ""
    var perState: String? = ""
    var perPinCode: String? = ""
    var presHouseNo: String? = ""
    var presStreet: String? = ""
    var presLocation: String? = ""
    var presVillageOrTown: String? = ""
    var presSubDistrict: String? = ""
    var presDistrict: String? = ""
    var presState: String? = ""
    var presPincode: String? = ""

    var presVillageOrTownName: String? = ""
    var permVillageOrTownName: String? = ""

    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter

    var cal = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_new_cl_three)

        mBinding = ActivityNewClThreeBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        initFun()
        listner()
        LanguageChange.newClThree(this, mBinding)
        mClDlViewModel.mNewClPojo.observe(this) {
            pDialog.dismiss()
            try {
                when {
                    it.status_code.equals(MultiServiceConstants.DZ, true) -> {

                        if (it.NewCLAcknowledgement[0].applicationNo.isNullOrEmpty()) {
                            pop_up_msg(
                                    session.getPrefsData(
                                            LanguageConstants.SERVICE_NOT_AVAIL,
                                            MultiServiceConstants.went_wrong
                                    )
                            )
                        } else {
                            try {
                                val intent = Intent(this, NewClSubmitScreen::class.java)
                                intent.putExtra(MultiServiceConstants.appNumber, it.NewCLAcknowledgement[0].applicationNo)
                                intent.putExtra(MultiServiceConstants.dlValue, it.NewCLAcknowledgement[0].applicationNo)
                                intent.putExtra(MultiServiceConstants.dobValue, appDob)
                                intent.putExtra(MultiServiceConstants.fatherName, it.NewCLAcknowledgement[0].fatherName)
                                intent.putExtra(MultiServiceConstants.clName, "$clFirstName $clMiddleName $clLastName")
//                              intent.putExtra("clPhoto", clPhoto)
                                intent.putExtra(MultiServiceConstants.stateCode, state_code)
                                intent.putExtra(MultiServiceConstants.rtoCode, rto_code)
                                intent.putExtra(MultiServiceConstants.rtoName, rto_name)
                                intent.putExtra(MultiServiceConstants.Mobile_no, clMobile)
                                startActivity(intent)

                            } catch (e: Exception) {
                            }
                        }
                    }

                    it.status_code.equals(MultiServiceConstants.ZERO_ONE, true) -> {
                        pop_up_msg(it.status_desc)
                    }

                    else -> {
                        pop_up_msg(
                                session.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        MultiServiceConstants.went_wrong
                                )
                        )
                    }
                }
            } catch (e: Exception) {
                pop_up_msg(
                        session.getPrefsData(
                                LanguageConstants.SERVICE_NOT_AVAIL,
                                MultiServiceConstants.went_wrong
                        )
                )
            }
        }

        mBinding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

    }

    private fun listner() {

        val dateSetListener = DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
            cal.set(Calendar.YEAR, year)
            cal.set(Calendar.MONTH, monthOfYear)
            cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

            val day = DateFormat.format(MultiServiceConstants.dd, cal.time) as String
            val month = DateFormat.format(MultiServiceConstants.MM, cal.time) as String
            val year = DateFormat.format(MultiServiceConstants.yyyy, cal.time) as String

            mBinding.issueDate.text = "$day-$month-$year"
        }

        mBinding.issueDate.setOnClickListener {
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


        mBinding.btnSubmit.setOnClickListener {
            if (isValidFormData()) {
                try {
                    pDialog.show()
                    mClDlViewModel.newClModel(this@NewClThree,
                            state_code,
                            rto_code,
                            presState!!,
                            perState!!,
                            presDistrict!!,
                            perDistrict!!,
                            presSubDistrict!!,
                            perSubDistrict!!,
                            presHouseNo!!,
                            perHouseNo!!,
                            presStreet!!,
                            perStreet!!,
                            presPincode!!,
                            perPinCode!!,
                            presVillageOrTown!!,
                            permVillageOrTown!!,
                            presVillageOrTownName!!,
                            permVillageOrTownName!!,
                            clFirstName,
                            clMiddleName,
                            clLastName,
                            clRelation,
                            relFirstName,
                            relMiddleName,
                            relLastName,
                            appGender,
                            appDob,
                            clEdu,
                            clBlood,
                            clMobile
                    )
                } catch (e: Exception) {
                }
            }
        }

    }

    private fun initFun() {

        mContext = this@NewClThree
        session = LanguageKeySession(mContext)
        sarathiSession = SarthiSession(mContext)

        pDialog = ProgressDialog(mContext)
        pDialog.setMessage(
                session.getPrefsData(
                        LanguageConstants.label_challan_please_wait,
                        getString(R.string.please_wait)
                )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        mBinding.mHeader.serviceLabel.text = sarathiSession.getName()

        mClInter = ClInter.getInstance(mContext)

        mClDlViewModel = ViewModelProvider(
                this,
                ClModeFactory(ClDlRepo(mClInter))
        )[ClDlViewModel::class.java]

        state_code = intent.getStringExtra(MultiServiceConstants.state_code).toString()
        rto_code = intent.getStringExtra(MultiServiceConstants.rto_code).toString()
        rto_name = intent.getStringExtra(MultiServiceConstants.rto_name).toString()

        clFirstName = intent.getStringExtra(MultiServiceConstants.clFirstName).toString()

        if (intent.getStringExtra(MultiServiceConstants.clMiddleName).equals("")) {
            clMiddleName = ""
        } else {
            clMiddleName = intent.getStringExtra(MultiServiceConstants.clMiddleName).toString()
        }

        clLastName = intent.getStringExtra(MultiServiceConstants.clLastName).toString()
        clRelation = intent.getStringExtra(MultiServiceConstants.clRelation).toString()
        relFirstName = intent.getStringExtra(MultiServiceConstants.relFirstName).toString()
        relMiddleName = intent.getStringExtra(MultiServiceConstants.relMiddleName).toString()
        relLastName = intent.getStringExtra(MultiServiceConstants.relLastName).toString()
        appDob = intent.getStringExtra(MultiServiceConstants.appDob).toString()
        clEdu = intent.getStringExtra(MultiServiceConstants.clEdu).toString()
        clBlood = intent.getStringExtra(MultiServiceConstants.clBlood).toString()
        clPhone = intent.getStringExtra(MultiServiceConstants.clPhone).toString()
        clEmail = intent.getStringExtra(MultiServiceConstants.clEmail).toString()
        clMobile = intent.getStringExtra(MultiServiceConstants.clMobile).toString()
        clAlterMobile = intent.getStringExtra(MultiServiceConstants.clAlterMobile).toString()
        mark1 = intent.getStringExtra(MultiServiceConstants.mark1).toString()
        mark2 = intent.getStringExtra(MultiServiceConstants.mark2).toString()
        appGender = intent.getStringExtra(MultiServiceConstants.appGender).toString()

        presHouseNo = intent.getStringExtra(MultiServiceConstants.presHouseNo).toString()
        presStreet = intent.getStringExtra(MultiServiceConstants.presStreet).toString()
        presLocation = intent.getStringExtra(MultiServiceConstants.presLocation).toString()
        presVillageOrTown = intent.getStringExtra(MultiServiceConstants.presVillageOrTown).toString()
        presSubDistrict = intent.getStringExtra(MultiServiceConstants.presSubDistrict).toString()
        presDistrict = intent.getStringExtra(MultiServiceConstants.presDistrict).toString()
        presState = intent.getStringExtra(MultiServiceConstants.presState).toString()
        presPincode = intent.getStringExtra(MultiServiceConstants.presPincode).toString()
        perHouseNo = intent.getStringExtra(MultiServiceConstants.perHouseNo).toString()
        perStreet = intent.getStringExtra(MultiServiceConstants.perStreet).toString()
        perLocation = intent.getStringExtra(MultiServiceConstants.perLocation).toString()
        permVillageOrTown = intent.getStringExtra(MultiServiceConstants.permVillageOrTown).toString()
        perSubDistrict = intent.getStringExtra(MultiServiceConstants.perSubDistrict).toString()
        perDistrict = intent.getStringExtra(MultiServiceConstants.perDistrict).toString()
        perState = intent.getStringExtra(MultiServiceConstants.perState).toString()
        perPinCode = intent.getStringExtra(MultiServiceConstants.perPinCode).toString()

        presVillageOrTownName = intent.getStringExtra(MultiServiceConstants.presVillageOrTownName).toString()
        permVillageOrTownName = intent.getStringExtra(MultiServiceConstants.permVillageOrTownName).toString()

    }

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.setCanceledOnTouchOutside(false)
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = session.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = session.getPrefsData(
                LanguageConstants.BTN_OK, MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }

        d.show()
    }

    private fun isValidFormData(): Boolean {

        if (mBinding.etFaIssuingInstName.text.isEmpty()) {

            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.enter_institute_name,
                    getString(R.string.enter_institute_name)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etFaIssuingInstName.text.length < 3) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.enter_valid_institute_name,
                    getString(R.string.enter_valid_institute_name)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etCertificationNo.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.enter_certificate_number,
                    getString(R.string.enter_certificate_number)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etCertificationNo.text.length < 3) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.enter_valid_certificate_name,
                    getString(R.string.enter_valid_certificate_name)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etIssuedPlace.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.place_of_issue,
                    getString(R.string.place_of_issue)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etIssuedPlace.text.length < 3) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.valid_place_of_issue,
                    getString(R.string.valid_place_of_issue)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.issueDate.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.enter_issue_date,
                    getString(R.string.enter_issue_date)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etFitnessCertNo.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.enter_certification_no,
                    getString(R.string.enter_certification_no)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etFitnessCertNo.text.length < 3) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.valid_cert_number,
                    getString(R.string.valid_cert_number)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etDoctorName.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.enter_doctor_name,
                    getString(R.string.enter_doctor_name)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etDoctorName.text.length < 3) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.valid_enter_doctor_name,
                    getString(R.string.valid_enter_doctor_name)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etClinicName.text.isEmpty()) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.clinic_name,
                    getString(R.string.clinic_name)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (mBinding.etClinicName.text.length < 3) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.valid_clinic_name,
                    getString(R.string.valid_clinic_name)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        } else if (!mBinding.declare.isChecked) {
            Toast.makeText(
                    this, session.getPrefsData(LanguageConstants.confirm_declaration,
                    getString(R.string.confirm_declaration)),
                    Toast.LENGTH_SHORT
            ).show()
            return false
        }
        return true
    }
}