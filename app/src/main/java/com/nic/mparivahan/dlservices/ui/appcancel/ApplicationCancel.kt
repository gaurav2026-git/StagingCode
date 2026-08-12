package com.nic.mparivahan.dlservices.ui.appcancel

import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.format.DateFormat
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityApplicationCancelBinding
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import java.util.*

class ApplicationCancel : AppCompatActivity() {

   lateinit var mBinding: ActivityApplicationCancelBinding
    var cal: Calendar = Calendar.getInstance()
    private lateinit var dateformate: String
    private lateinit var appNo: String
    private lateinit var dob: String
    private lateinit var mContext: Context

    lateinit var sarathiSession: SarthiSession
    lateinit var langSession: LanguageKeySession

    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter
    lateinit var sessionManager: UserSessionManager

    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt

    lateinit var txt_reset: TextView
    lateinit var submitOtp: TextView
    var record_id: String? = null

    private lateinit var dialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = ActivityApplicationCancelBinding.inflate(layoutInflater)
        setContentView(mBinding.root)
        langSession = LanguageKeySession(this)
        dialog = ProgressDialog(this)
        dialog.setMessage(langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_GETTING_DETAILS, MultiServiceConstants.pls_wait))
        dialog.setCanceledOnTouchOutside(false)
        dialog.setCancelable(false)
        initFun()
        LanguageChange.appCancel(this, mBinding)

        mClDlViewModel.mDlDetailsForCancelAppPojo.observe(this){
            try {
                if (dialog.isShowing)
                    dialog.dismiss()
                if (it.status_code.equals(MultiServiceConstants.DZ, true)){
                    val intent = Intent(this, ApplicantDetails::class.java)
                    intent.putParcelableArrayListExtra(MultiServiceConstants.slotData, it.Slot_Details)
                    intent.putExtra(MultiServiceConstants.applNo, mBinding.applicationNoEt.text.toString())
                    startActivity(intent)
                }
            }catch (e: Exception){
                e.printStackTrace()
                if (dialog.isShowing)
                    dialog.dismiss()
            }
        }

        mClDlViewModel.errorM.observe(this) {
            if (dialog.isShowing)
                dialog.dismiss()
        }

    }

    private fun initFun() {
        mContext = this@ApplicationCancel

        sarathiSession = SarthiSession(mContext)
        langSession = LanguageKeySession(mContext)
        sessionManager = UserSessionManager(mContext)

        retrofitService = DlServiceInt.getDlInstance(mContext)

        mBinding.include3.serviceLabel.text = sarathiSession.getName()

        mBinding.datePikerCL.setOnClickListener {
            datePickerDialog()
        }
        dlServicesViewModel = ViewModelProvider(
            this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        )[DlServicesViewModel::class.java]


        mClInter = ClInter.getInstance(this@ApplicationCancel)

        mClDlViewModel = ViewModelProvider(
            this,
            ClModeFactory(ClDlRepo(mClInter))
        )[ClDlViewModel::class.java]


        mBinding.submitTv.setOnClickListener{
            try {
                if (mBinding.applicationNoEt.text.toString().isEmpty()){
                    Toast.makeText(this,
                        langSession.getPrefsData(LanguageConstants.lbl_vahan_enter_application_number,
                            getString(R.string.enter_application_no)),
                        Toast.LENGTH_LONG
                    ).show()
                }else if (mBinding.applicantDate.text.toString().isEmpty() || mBinding.applicantDate.text.toString() == ""){
                    Toast.makeText(this,
                        langSession.getPrefsData(LanguageConstants.EDIT_DL_SERV_DOB,
                            getString(R.string.enter_dob)),
                        Toast.LENGTH_LONG).show()
                }else {
                    if (dialog.isShowing)
                        dialog.dismiss()
                    dialog.show()
                    mClDlViewModel.getDlDetailsForCancelAppl(this@ApplicationCancel, mBinding.applicationNoEt.text.toString(), dateformate)
                }
            }catch (e: Exception){
                e.printStackTrace()
                if (dialog.isShowing)
                    dialog.dismiss()
            }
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

                dateformate = "$day/$month/$year"
                //Log.e("Date-", dateformate)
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

}