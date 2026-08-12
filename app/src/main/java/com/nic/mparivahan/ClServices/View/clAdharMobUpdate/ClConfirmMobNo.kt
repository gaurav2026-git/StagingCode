package com.nic.mparivahan.ClServices.View.clAdharMobUpdate

import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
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
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.ClServices.ClInterface.ClInter
import com.nic.mparivahan.ClServices.Factory.ClModeFactory
import com.nic.mparivahan.ClServices.Repository.ClDlRepo
import com.nic.mparivahan.ClServices.ViewModel.ClDlViewModel
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.DOEkycX
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.databinding.ActivityClConfirmMobNoBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.ui.mobileupdate.DlMobileUpdateVM
import com.nic.mparivahan.dlservices.utilities.Utility
import java.text.SimpleDateFormat
import java.util.Date

class ClConfirmMobNo : BaseActivity() {
    lateinit var binding: ActivityClConfirmMobNoBinding
    lateinit var sarthiSession: SarthiSession
    lateinit var sessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession
    lateinit var mContext: Context

    var dlNo: String? = null
    var dob: String? = null
    private lateinit var aadharData: Aadarkyc.DOEkyc
    private lateinit var updateMobVm: DlMobileUpdateVM
    lateinit var retrofitService: DlServiceInt
    var aadhaarLastFourDigitMobileNo = ""
    lateinit var pDialog: ProgressDialog

    lateinit var mClDlViewModel: ClDlViewModel
    lateinit var mClInter: ClInter
    private lateinit var adharData: DOEkycX

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cl_confirm_mob_no)

        binding = ActivityClConfirmMobNoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@ClConfirmMobNo
        langSession = LanguageKeySession(this)
        sarthiSession = SarthiSession(mContext)

        mClInter = ClInter.getInstance(mContext)

        mClDlViewModel = ViewModelProvider(
                this,
                ClModeFactory(ClDlRepo(mClInter))
        )[ClDlViewModel::class.java]


        pDialog = ProgressDialog(this)
        pDialog.setMessage(
                langSession.getPrefsData(
                        LanguageConstants.label_challan_please_wait,
                        getString(R.string.please_wait)
                )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        binding.txtservicename.serviceLabel.text = langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_UPDATE_MOB, "Update Mobile Number")
        binding.txtservicename.mvvmBack.setOnClickListener {
            finish()
        }

        try {
            // new API changes
            //aadharData = intent.getParcelableExtra(MultiServiceConstants.aadharData)!!
            adharData = intent.getSerializableExtra("aadharData") as DOEkycX
            dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
            dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
            aadhaarLastFourDigitMobileNo = intent.getStringExtra(MultiServiceConstants.aadhaarLastFourDigitMobileNo).toString()

        } catch (e: Exception) {
        }

        updateMobVm = ViewModelProvider(this)[DlMobileUpdateVM::class.java]

        updateMobVm.mobDlUpdateStatus.observe(this) {
            try {
                binding.nextRequest.setInProgress(false)
                if (it.errno == 1) {
                    pop_up_msg3(this, it.errmsg.toString())
                } else {
                    it.errmsg?.let { it1 -> pop_up_msg2(it1) }
                }

            } catch (e: Exception) {
            }
        }


        binding.nextRequest.setOnClickListener {

            var lastFourEnterNo = ""
            if (binding.editNewMobile.text.toString().length > 8) {
                lastFourEnterNo = binding.editNewMobile.text.toString().substring(binding.editNewMobile.text.toString().length - 4, binding.editNewMobile.text.toString().length)
            }

            try {
                if (binding.editNewMobile.text!!.isEmpty()) {
                    pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.LABEL_MB, MultiServiceConstants.enter_mobile_number))
                } else if (binding.editNewMobile.text!!.length < 10) {
                    pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.LABEL_, getString(R.string.enter_mobile_no)))
                } else if (!UtilityUserAccout.isMobileValid(binding.editNewMobile.text.toString())) {
                    pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.LABEL_, getString(R.string.enter_mobile_no)))
                } else if (binding.confirmMob.text!!.isEmpty()) {
                    pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.LABEL_MB, MultiServiceConstants.enter_mobile_number))
                } else if (binding.confirmMob.text!!.length < 10) {
                    pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.LABEL_, getString(R.string.enter_mobile_no)))
                } else if (!UtilityUserAccout.isMobileValid(binding.confirmMob.text.toString())) {
                    pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.LABEL_, getString(R.string.enter_mobile_no)))
                } else if (binding.editNewMobile.text.toString().trim() != binding.confirmMob.text.toString().trim()) {
                    pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.same_mobile_number, getString(R.string.same_mobile_number)))
                }
                // new API changes
                else if (adharData.phone == 0 && (lastFourEnterNo != aadhaarLastFourDigitMobileNo)) {
                    pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.adhar_same_mobile_number, getString(R.string.same_mobile_no)))
                }
/*
                else if (aadharData.phone == 0 && (lastFourEnterNo != aadhaarLastFourDigitMobileNo)) {
                    pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.adhar_same_mobile_number, getString(R.string.same_mobile_no)))
                }
*/
                else if (binding.mobReasonEdit.text!!.isEmpty()) {
                    pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_ENTER_REAS_MANUL, getString(R.string.enter_Reason)))
                } else {
                    binding.nextRequest.setInProgress(true)
                    var newMobileNumber = binding.editNewMobile.text.toString().trim()
                    updateMobVm.updateMobile(formatdate(dob!!), "CL", "0", true, dlNo!!, newMobileNumber)

                    Log.d("updateMobile", dob + "\n" + dlNo!! + "\n" + newMobileNumber)
                }

            } catch (e: Exception) {

            }
        }

        binding.closeRequest.setOnClickListener {
            finish()
        }

        observerValues()
    }

    fun pop_up_msg3(context: Context, message: String?) {

        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_otp_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val pb_otp = d.findViewById(R.id.pb_otp) as ProgressBar
        pb_otp.visibility = View.GONE
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK, MultiServiceConstants.OK
        )


        ok_button.setOnClickListener {
            pb_otp.visibility = View.VISIBLE


            if (sarthiSession.getCode() == MultiServiceConstants.TZF) {
                Toast.makeText(
                        applicationContext,
                        langSession.getPrefsData(LanguageConstants.APP_RED, MultiServiceConstants.mob_updated
                        ),
                        Toast.LENGTH_LONG
                ).show()

                val intent = Intent(this, DashBoard::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            } else {
                d.dismiss()
                pDialog.show()
                Log.d("dob_Call", dob!!)
                val clNumber = dlNo!!.trim().toByteArray(charset(MultiServiceConstants.UTF8))
                val clNumber_base64 = android.util.Base64.encodeToString(clNumber, android.util.Base64.DEFAULT)

                val dob_data = formatdates(dob!!).toByteArray(charset(MultiServiceConstants.UTF8))
                val dob_base64 = android.util.Base64.encodeToString(dob_data, android.util.Base64.DEFAULT)

                mClDlViewModel.clVM(mContext, clNumber_base64, dob_base64)

            }
        }
        d.show()
    }

    fun formatdate(fdate: String): String {
        var datetime = ""
        val inputFormat: java.text.DateFormat = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
        val d = SimpleDateFormat(MultiServiceConstants.DD_MMM_YYYY)
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: Exception) {
            return fdate

        }
        return datetime
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par
        )
        ok_button.text = langSession.getPrefsData(
                LanguageConstants.BTN_OK, MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun pop_up_msg2(message: String) {
        sarathiCustomDailog(langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, getString(R.string.app_name))!!,
                message, 1, langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
        ) {
            finish()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun observerValues() {

        mClDlViewModel.mGetClPojo.observe(this) {

            pDialog.dismiss()
            try {
                if (it.cl_No.isNotEmpty()) {

                    var mobNo = it.mobile_No.toString().trim()
                    SContant.clUpdateMobile = mobNo.trim()
                    Log.d("dob_Call_000---", SContant.clUpdateMobile)
                    finish()
                }
            } catch (e: Exception) {
                finish()
            }
        }

        mClDlViewModel.errorM.observe(this) {
            pDialog.dismiss()
            finish()
        }
    }

    private fun formatdates(fdate: String): String {
        var datetime = ""
        val inputFormat: java.text.DateFormat = SimpleDateFormat(MultiServiceConstants.DD_MMM_YYYY)
        val d = SimpleDateFormat(MultiServiceConstants.yyyyMMdd)
        try {
            val convertedDate: Date = inputFormat.parse(fdate)
            datetime = d.format(convertedDate)
        } catch (e: Exception) {
            return fdate

        }
        return datetime
    }
}