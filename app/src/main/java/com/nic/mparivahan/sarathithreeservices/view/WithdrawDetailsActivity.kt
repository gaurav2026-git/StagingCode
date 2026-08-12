package com.nic.mparivahan.Sarathithreeservices.view

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.WindowManager
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.Progress
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityWithdrawDetailsBinding
import com.nic.mparivahan.Sarathithreeservices.network.NetworkStatus
import com.nic.mparivahan.Sarathithreeservices.repository.GetApplInfoRepo
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVM
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVMFactory
import java.text.SimpleDateFormat
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Language.LanguageConst.LanguageKey
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.Sarathithreeservices.network.GetApplStatusService


@Suppress("NULLABILITY_MISMATCH_BASED_ON_JAVA_ANNOTATIONS")
class WithdrawDetailsActivity: BaseActivity() {

    private lateinit var mBinding: ActivityWithdrawDetailsBinding
    private lateinit var appStatusVM: ApplicationStatusVM

    lateinit var appInfoService : GetApplStatusService

    //private lateinit var pdialog: ProgressDialog
    private var progress: Progress? = null
    lateinit var sarthiSession: SarthiSession
    private lateinit var appNo: String
    private lateinit var dob: String
    private lateinit var format_date: String
	
	 lateinit var session: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = ActivityWithdrawDetailsBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        appInfoService = GetApplStatusService.getlInstance(this@WithdrawDetailsActivity)

        initView()
        listener()
    }

    @SuppressLint("SimpleDateFormat")
    private fun initView(){

        appNo = intent.getStringExtra(MultiServiceConstants.app_no) as String
        dob = intent.getStringExtra(MultiServiceConstants.dob) as String

        appStatusVM = ViewModelProvider(this, ApplicationStatusVMFactory(GetApplInfoRepo(appInfoService))
        ).get(ApplicationStatusVM::class.java)

        sarthiSession = SarthiSession(this)

        if(appNo.isNotEmpty() || dob.isNotEmpty()) {
            val parser = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
            val formatter = SimpleDateFormat(MultiServiceConstants.dd_slash)
            format_date = formatter.format(parser.parse(dob))
             getAppStatusDetails()
        }
    }

     private fun languageData(){
/*
        session = LanguageKeySession(this)
        mBinding.topTitleTv.text = session.getPrefsData( LanguageKey.label_withdraw_services,"Withdraw Services")
        mBinding.myApplicationNoTl.text = session.getPrefsData( LanguageKey.label_app_no,"Application No")
        mBinding.applicantName.text = session.getPrefsData( LanguageKey.label_applicant_name,"Applicant Name")
        mBinding.applicationDate.text = session.getPrefsData(LanguageKey.label_dob,"Date of Birth")
        mBinding.stateNameTl.text = session.getPrefsData(LanguageKey.label_appl_status_rto_code,"RTO Code")
        mBinding.rtoNameTl.text = session.getPrefsData(LanguageKey.label_appl_status_rto_name,"RTO Name")
        mBinding.transAppliedTitleTv.text = session.getPrefsData( LanguageKey.label_transaction_s_applied,"Transaction(s) Applied")
        mBinding.transNameTl.text = session.getPrefsData( LanguageKey.label_transaction_name,"Transaction Name")
        mBinding.reasonRemarkTl.text = session.getPrefsData( LanguageKey.label_reason_remarks,"Reason/Remarks")
        mBinding.checkBox.text = session.getPrefsData( LanguageKey.label_term_condt,"I agree to the Terms and Conditions")
        mBinding.withDrawTv.text = session.getPrefsData(LanguageKey.button_withdraw,"Withdraw")
        mBinding.cancelTv.text = session.getPrefsData(LanguageKey.button_cancel,"Cancel")
*/
    }

    private fun listener(){
        mBinding.include3.backIcon.setOnClickListener {
            finish()
        }

        mBinding.cancelTv.setOnClickListener {
            finish()
        }

        mBinding.withDrawTv.setOnClickListener {
            proceedDialog(this)
        }
    }

    private fun getAppStatusDetails(){
        if (NetworkStatus.networkAvailable(this)) {
            //callProgress()
                setProgressDialogVisibility(true)
           // val random_key2: Int = GetAppliStatusRequest.getRandomIntegerBetweenRange(9999.0, 99999.0)
           // val random_key: String = GetAppliStatusRequest.generate_random_key(random_key2).toString().trim()
            appStatusVM.getAppStatusData(this@WithdrawDetailsActivity, appNo, format_date)
            appStatusVM.getAppStatusData.observe(this) {
                //pdialog.dismiss()
                setProgressDialogVisibility(false)
                if (it.status_code == MultiServiceConstants.DZ && it.status_desc == MultiServiceConstants.Success) {
                    val details = it.ApplStatus_Details
                    mBinding.applicationNo.text = details[0].applno
                    mBinding.applicantName.text = details[0].applName
                    mBinding.applicationDate.text = details[0].dob
                    mBinding.stateName.text = details[0].rtoCd
                    mBinding.rtoName.text = details[0].rtoName
                } else {
                    Toast.makeText(this, it.status_desc, Toast.LENGTH_LONG).show()
                }
            }
        }else{
            Toast.makeText(this,getString(R.string.no_internet), Toast.LENGTH_LONG).show()
        }
    }

    private fun proceedDialog(context: Context) {
        val d = Dialog(context)
        d.setContentView(R.layout.confirm_dialog)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val title = d.findViewById(R.id.msg_title) as TextView
        //val process = d.findViewById(R.id.pop_up_proceed) as TextView
        val cancel = d.findViewById(R.id.pop_up_cancel) as TextView

        d.show()

        title.text = getString(R.string.withdraw_pop_msg)
        cancel.setOnClickListener {
            d.dismiss()
        }
    }

    /*private fun callProgress(){
        pdialog = ProgressDialog(this)
        pdialog.setMessage("Please wait...")
        pdialog.setCancelable(false)
        pdialog.setCanceledOnTouchOutside(false)
        pdialog.show()
    }*/

    private fun setProgressDialogVisibility(visible: Boolean) {
        try {
            if (visible) progress = Progress(this, R.string.please_wait, cancelable = true)
            progress?.apply { if (visible) show() else dismiss() }
        } catch (e: WindowManager.BadTokenException) {
            e.printStackTrace()
        }
    }

    override fun onBackPressed() {
       /* val intent = Intent()
        intent.setClass(this, DashBoard::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent)*/
        finish()
    }

}