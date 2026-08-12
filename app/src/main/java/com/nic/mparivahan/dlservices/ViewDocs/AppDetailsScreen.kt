package com.nic.mparivahan.dlservices.ui.ViewDocs

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathithreeservices.model.app_status.ApplFlowStatus
import com.nic.mparivahan.Sarathithreeservices.network.GetApplStatusService
import com.nic.mparivahan.Sarathithreeservices.network.NetworkStatus
import com.nic.mparivahan.Sarathithreeservices.repository.GetApplInfoRepo
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVM
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVMFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.databinding.ActivityAppDetailsScreenBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.utilities.*
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class AppDetailsScreen : BaseActivity() {

    private lateinit var dlNo: String
    lateinit var mBinding: ActivityAppDetailsScreenBinding
    private lateinit var app_no: String
    private lateinit var stateCode: String
    private var dob: String = ""
    private lateinit var appStatusVM: ApplicationStatusVM

    lateinit var appInfoService: GetApplStatusService

    lateinit var sarthiSession: SarthiSession
    private lateinit var title_name: String
    private lateinit var format_date: String

    lateinit var session: LanguageKeySession
    lateinit var retrofitService: DlServiceInt

    lateinit var mListVal: java.util.ArrayList<ApplFlowStatus>

    var statusAdapter: String = "0"
    lateinit var langSession: LanguageKeySession
    lateinit var sarathiSession: SarthiSession
    private lateinit var dialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = ActivityAppDetailsScreenBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        langSession = LanguageKeySession(this)

        retrofitService = DlServiceInt.getDlInstance(this@AppDetailsScreen)
        appInfoService = GetApplStatusService.getlInstance(this@AppDetailsScreen)

        initView()
        listener()
        LanguageChange.ViewDocAppDetails(this, mBinding)

    }

    @SuppressLint("SimpleDateFormat")
    private fun initView() {

        dialog = ProgressDialog(this)
        dialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                MultiServiceConstants.pls_wait
            )
        )

        sarathiSession = SarthiSession(this@AppDetailsScreen)

        mBinding.include3.serviceLabel.text = sarathiSession.getName()

        var intent = intent

        if (intent != null) {
            try {

                app_no = intent.getStringExtra(MultiServiceConstants.app_no) as String
                stateCode = intent.getStringExtra(MultiServiceConstants.stateCode) as String

                if (intent.getStringExtra(MultiServiceConstants.statusAdapter) != null) {
                    statusAdapter = intent.getStringExtra(MultiServiceConstants.statusAdapter) as String
                }

                if (statusAdapter == "1") {
                    dob = intent.getStringExtra(MultiServiceConstants.dob) as String
                    val parser = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
                    val formatter = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
                    dob = formatter.format(parser.parse(dob))
                } else {
                    dob = intent.getStringExtra(MultiServiceConstants.dob) as String
                }

            } catch (error: Exception) {
                Log.d("errors", error.localizedMessage)
            }
        }

        try {
            appStatusVM = ViewModelProvider(
                this, ApplicationStatusVMFactory(GetApplInfoRepo(appInfoService))
            ).get(ApplicationStatusVM::class.java)

            sarthiSession = SarthiSession(this)
            title_name = sarthiSession.getName()
            mBinding.topTitleTv.text = title_name

            if (app_no.isNotEmpty() || dob.isNotEmpty()) {
                val parser = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
                val formatter = SimpleDateFormat(MultiServiceConstants.dd_slash)
                format_date = formatter.format(parser.parse(dob))
                getAppStatusDetails()
            }

        } catch (e: Exception) {
            Log.d("errors1", e.localizedMessage)
        }
    }

    private fun listener() {
        mBinding.btnConfirm.setOnClickListener {
            val intent = Intent(this, ViewDocScreen::class.java)
            intent.putExtra(MultiServiceConstants.app_no, app_no)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.stateCode, stateCode)
            startActivity(intent)

        }

        mBinding.btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun getAppStatusDetails() {

        if (NetworkStatus.networkAvailable(this)) {

            dialog.show()
            appStatusVM.getAppStatusData(this@AppDetailsScreen, app_no, format_date)
        } else {
            pop_up_msg_close(
                this, langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                    getString(R.string.kindly_check_your_internet_connection)
                )
            )
        }

        appStatusVM.getAppStatusData.observe(this) {
            dialog.dismiss()

            try {
                if (it.status_code == MultiServiceConstants.DZ && it.status_desc == MultiServiceConstants.Success) {

                    mBinding.layout.visibility = View.VISIBLE
                    mBinding.layoutbottom.visibility = View.VISIBLE

                    val details = it.ApplStatus_Details
                    mBinding.applicationNo.text = details.get(0).applno
                    mBinding.applicantName.text = details.get(0).applName
                    mBinding.applicationDate.text = details.get(0).dob
                    mBinding.stateName.text = details.get(0).rtoCd
                    mBinding.rtoName.text = details.get(0).rtoName

                    val dlDetails = details.get(0).reqObjlst
                    for (item in dlDetails) {
                        mBinding.duplicateDLTl.text = item[0].plus(".  ").plus(item[1])
                        sarathiSession.savePage(item[1], MultiServiceConstants.four_ze)

                        mBinding.renewalDLTl.visibility = View.GONE
                        if (item.size >= 3)
                            dlNo = item[3]
                        break

                    }
                } else {
                    mBinding.layout.visibility = View.VISIBLE
                    mBinding.layoutbottom.visibility = View.VISIBLE
                    pop_up_msg_close(this@AppDetailsScreen, it.status_desc)
                }
            } catch (e: Exception) {
                mBinding.layout.visibility = View.GONE
                mBinding.layoutbottom.visibility = View.GONE
                pop_up_msg_close(
                    this, langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                    )
                )
            }
        }
    }

    override fun onBackPressed() {
        finish()
    }

    fun formatdate(fdate: String): String {
        var datetime: String = ""
        val inputFormat: java.text.DateFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
        val d = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: ParseException) {
        }
        return datetime
    }

    fun pop_up_msg_close(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            MultiServiceConstants.OK
        )

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }
        d.show()
    }


}