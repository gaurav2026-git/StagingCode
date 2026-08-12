package com.nic.mparivahan.LLMainScreen.LlAdharMobUpdate

import android.app.Dialog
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
import com.nic.mparivahan.Conts.Contstant.Companion.Nexgendebug
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.SarthiUtils.SContant
import com.nic.mparivahan.DLServicesAuth.eKyc.NewAdharApi.DOEkycX
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.LLMainScreen.UpdatedFetchDetails.FetchLlDetails
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanEkyc.Aadarkyc
import com.nic.mparivahan.databinding.ActivityLlConfirmMobNoBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.ui.mobileupdate.DlMobileUpdateVM
import java.text.SimpleDateFormat
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import java.util.Date

class LlConfirmMobNo : BaseActivity() {

    lateinit var binding: ActivityLlConfirmMobNoBinding
    lateinit var sarthiSession: SarthiSession
    lateinit var sessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession
    lateinit var mContext: Context

    private lateinit var aadharData: Aadarkyc.DOEkyc
    lateinit var llDetails: FetchLlDetails
    private lateinit var updateMobVm: DlMobileUpdateVM
    lateinit var retrofitService: DlServiceInt
    var aadhaarLastFourDigitMobileNo = ""

    private lateinit var adharData: DOEkycX

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_ll_confirm_mob_no)

        binding = ActivityLlConfirmMobNoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mContext = this@LlConfirmMobNo
        langSession = LanguageKeySession(this)
        sarthiSession = SarthiSession(mContext)

        binding.txtservicename.serviceLabel.text = langSession.getPrefsData(
            LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
            "Update Mobile Number"
        )
        binding.txtservicename.mvvmBack.setOnClickListener {
            finish()
        }

        try {
            llDetails =  intent.getSerializableExtra(MultiServiceConstants.LLDetails) as FetchLlDetails

            aadhaarLastFourDigitMobileNo = intent.getStringExtra(MultiServiceConstants.aadhaarLastFourDigitMobileNo).toString()

            // new API Changes
            adharData = intent.getSerializableExtra("aadharData") as DOEkycX
//          aadharData = intent.getParcelableExtra(MultiServiceConstants.aadharData)!!

        } catch (e: Exception) {
        }

        updateMobVm = ViewModelProvider(this)[DlMobileUpdateVM::class.java]

        updateMobVm.mobDlUpdateStatus.observe(this) {
            try {
                binding.nextRequest.setInProgress(false)
                if (it.errno == 1) {
                    SContant.llUpdateMobile = binding.editNewMobile.text.toString().trim()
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
                lastFourEnterNo = binding.editNewMobile.text.toString().substring(
                    binding.editNewMobile.text.toString().length - 4,
                    binding.editNewMobile.text.toString().length
                )
            }

            try {
                if (binding.editNewMobile.text!!.isEmpty()) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_MB,
                            MultiServiceConstants.enter_mobile_number
                        )
                    )
                } else if (binding.editNewMobile.text!!.length < 10) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_,
                            getString(R.string.enter_mobile_no)
                        )
                    )
                } else if (!UtilityUserAccout.isMobileValid(binding.editNewMobile.text.toString())) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_,
                            getString(R.string.enter_mobile_no)
                        )
                    )
                } else if (binding.confirmMob.text!!.isEmpty()) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_MB,
                            MultiServiceConstants.enter_mobile_number
                        )
                    )
                } else if (binding.confirmMob.text!!.length < 10) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_,
                            getString(R.string.enter_mobile_no)
                        )
                    )
                } else if (!UtilityUserAccout.isMobileValid(binding.confirmMob.text.toString())) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_,
                            getString(R.string.enter_mobile_no)
                        )
                    )
                } else if (binding.editNewMobile.text.toString()
                        .trim() != binding.confirmMob.text.toString().trim()
                ) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.same_mobile_number,
                            getString(R.string.same_mobile_number)
                        )
                    )
                }

                // new API Change
                if (adharData.phone == 0 && (lastFourEnterNo != aadhaarLastFourDigitMobileNo)) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.adhar_same_mobile_number,
                            getString(R.string.same_mobile_no)
                        )
                    )
                }
//                else if (aadharData.phone == 0 && (lastFourEnterNo != aadhaarLastFourDigitMobileNo)){
//                    pop_up_msg(mContext, langSession.getPrefsData(LanguageConstants.adhar_same_mobile_number, getString(R.string.same_mobile_no)))
//                }
                else if (binding.mobReasonEdit.text!!.isEmpty()) {
                    pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_DL_SERV_ENTER_REAS_MANUL,
                            getString(R.string.enter_Reason)
                        )
                    )
                } else {
                    binding.nextRequest.setInProgress(true)
                    var newMobileNumber = binding.editNewMobile.text.toString().trim()
                    updateMobVm.updateMobile(
                        formatdate(llDetails.DateOfBirth!!),
                        MultiServiceConstants.LL,
                        MultiServiceConstants.ZERO,
                        true,
                        llDetails.learningLicence.trim()!!,
                        newMobileNumber
                    )
                    //Log.d("updateMobile", llDetails.learningLicence.trim()!! + "\n" + llDetails.DateOfBirth!! + "\n" + newMobileNumber)
                }

            } catch (e: Exception) {

            }
        }

        binding.closeRequest.setOnClickListener {
            finish()
        }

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
                    langSession.getPrefsData(
                        LanguageConstants.APP_RED,
                        MultiServiceConstants.mob_updated
                    ),
                    Toast.LENGTH_LONG
                ).show()

                val intent = Intent(this, DashBoard::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            } else {
                finish()
            }
        }
        d.show()
    }

    fun formatdate(fdate: String): String {
        var datetime = ""
        val inputFormat: java.text.DateFormat = SimpleDateFormat(MultiServiceConstants.dd_MM_yyyy)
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
            LanguageConstants.BTN_OK,
            MultiServiceConstants.OK
        )

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun pop_up_msg2(message: String) {
        sarathiCustomDailog(
            langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                getString(R.string.app_name)
            )!!,
            message,
            1,
            langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
        ) {
            finish()
        }
    }

}