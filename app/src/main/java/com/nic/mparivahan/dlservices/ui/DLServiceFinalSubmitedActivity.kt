package com.nic.mparivahan.dlservices.ui


import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ApplicationSubmittedBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.model.ResultItemSubmit
import com.nic.mparivahan.Sarathithreeservices.view.ApplicationStatusActivity
import com.nic.mparivahan.Session.LanguageKeySession

class DLServiceFinalSubmitedActivity : BaseActivity() {

    private lateinit var mBinding: ApplicationSubmittedBinding
    private lateinit var dlSuccessData: ResultItemSubmit

    private lateinit var mApplNo: String
    private lateinit var mApplDob: String
    private lateinit var languageSession :  LanguageKeySession
    lateinit var sarthiSession: SarthiSession

    fun start(context: Context) {
        val starter = Intent(context, DLServiceFinalSubmitedActivity::class.java)
        starter.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        context.startActivity(starter)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = DataBindingUtil.setContentView(this, R.layout.application_submitted)

        languageSession = LanguageKeySession(this@DLServiceFinalSubmitedActivity)
        sarthiSession = SarthiSession(this)

        mBinding.done.setOnClickListener {
            onBackPressed()
        }
        mBinding.mvvmHome.setOnClickListener {
            onBackPressed()
        }
        mBinding.applicationSarathiUrl.setOnClickListener {
            val challan = Intent(this, ApplicationStatusActivity::class.java)
            val sahi_session = SarthiSession(this)
            sahi_session.savePage(MultiServiceConstants.Application_Status, MultiServiceConstants.SEVEN)
            startActivity(challan)
        }

        mBinding.applicationNoTv.text = languageSession.getPrefsData(
            LanguageConstants.LABEL_APP_SUBMITTED_SUCCESSFULLY,
            MultiServiceConstants.app_sub_suc
        )
        mBinding.applicationSarathiUrl.text = languageSession.getPrefsData(
            LanguageConstants.REDIRECT_LINK_TO_APPLICATION_STATUS,
            MultiServiceConstants.click_app_Status
        )
        mBinding.done.text = languageSession.getPrefsData(
            LanguageConstants.LABEL_HOME,
            MultiServiceConstants.Home
        )

        mBinding.multiHead.mvvmHeaderInner.visibility = View.GONE
        mBinding.headerLayout.serviceLabel.text = sarthiSession.getName()

    }

    fun openWebPage(url: String) {
        val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(browserIntent)
    }

    override fun onBackPressed() {
        val dashboard = DashBoard()
        dashboard.start(this)
    }
}