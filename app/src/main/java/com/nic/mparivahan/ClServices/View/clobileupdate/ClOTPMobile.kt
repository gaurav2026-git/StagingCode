package com.nic.mparivahan.ClServices.View.clobileupdate

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityClOtpmobileBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.dlservices.ui.mobileupdate.DlMobileUpdateVM

class ClOTPMobile : BaseActivity() {

    lateinit var binding: ActivityClOtpmobileBinding

    lateinit var dlServicesViewModel: DlServicesViewModel
    private lateinit var updateMobVm: DlMobileUpdateVM

    lateinit var retrofitService: DlServiceInt
    var clNo: String? = null
    var dob: String? = null
    var mobile: String? = null
    var oldMobile: String? = null
    var otp_values: String? = null

    var record_id: String? = null
    lateinit var sessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession

    lateinit var pDialog: ProgressDialog

    fun startClOtp(context: Context, mobile: String, oldMobile: String, clNo: String, dob: String) {

        val starter = Intent(context, ClOTPMobile::class.java)
        starter.putExtra(MultiServiceConstants.mobileNumber, mobile)
        starter.putExtra(MultiServiceConstants.old_mobile, oldMobile)
        starter.putExtra(MultiServiceConstants.dlValue, clNo)
        starter.putExtra(MultiServiceConstants.dobValue, dob)

        context.startActivity(starter)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cl_otpmobile)

        binding = DataBindingUtil.setContentView(this, R.layout.activity_cl_otpmobile)

        retrofitService = DlServiceInt.getDlInstance(this@ClOTPMobile)
        langSession = LanguageKeySession(this)

        initView()
        initViewModel()
        initViewModel2()
        listener()
    }

    private fun initView() {

        pDialog = ProgressDialog(this)
        pDialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait, MultiServiceConstants.pls_wait
            )
        )
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        try {
            dob = intent.getStringExtra(MultiServiceConstants.dobValue).toString()
            clNo = intent.getStringExtra(MultiServiceConstants.dlValue).toString()
            mobile = intent.getStringExtra(MultiServiceConstants.mobileNumber).toString()
            oldMobile = intent.getStringExtra(MultiServiceConstants.old_mobile).toString()
            binding.mobNumber.setText(mobile)

            sessionManager = UserSessionManager(this)

            binding.selectService.text =  langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_UPDATE_MOB,
                    MultiServiceConstants.Update_Mobile_Number)
            binding.dlNumber.text = clNo
            binding.dlNoTxt.text =
                langSession.getPrefsData(LanguageConstants.CL_NO, MultiServiceConstants.CL_No) + " : " + clNo

            binding.layout.serviceLabel.text =
                langSession.getPrefsData(LanguageConstants.LABEL_DL_SERV_UPDATE_MOB, MultiServiceConstants.Update_Mobile_Number)


        } catch (e: Exception) {

        }
    }

    private fun initViewModel() {
        dlServicesViewModel = ViewModelProvider(
            this,
            DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        ).get(DlServicesViewModel::class.java)

        mobile?.let {
            dlServicesViewModel.getSendOtpResult(
                this@ClOTPMobile,
                it,
                sessionManager.getID()
            )
        }
        dlServicesViewModel.getSendOtpResponse.observe(this) {

            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {

                    record_id = it.recordId.toString()
                } else if (it.statusCode.equals(MultiServiceConstants.AL099, ignoreCase = true)) {
                    UtilityUserAccout.ValidationDiloge(this, it.statusDesc)
                } else {
                    sarathiCustomDailog(
                        langSession.getPrefsData(
                            LanguageConstants.NEXTPARIVAHAN,
                            getString(R.string.app_name)
                        )!!, it.statusDesc, 1,
                        langSession.getPrefsData(
                            LanguageConstants.BTN_OK,
                            getString(R.string.ok_txt)
                        )!!
                    ) {}
                }

            } catch (e: Exception) {
            }
        }

        dlServicesViewModel.otpverifyResult.observe(this) {
            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {
                    popupConfirm(
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_WANT_TO_PROCEED,
                            MultiServiceConstants.sure_to_proceed
                        )!!
                    )
                } else {
                    sarathiCustomDailog(
                        langSession.getPrefsData(
                            LanguageConstants.NEXTPARIVAHAN,
                            getString(R.string.app_name)
                        )!!,
                        it.statusDesc!!, 1,
                        langSession.getPrefsData(
                            LanguageConstants.BTN_OK,
                            getString(R.string.ok_txt)
                        )!!
                    ) {}
                }

            } catch (e: Exception) {
            }
        }

        dlServicesViewModel.getresendotpError.observe(this) {
            pDialog.dismiss()
            sarathiCustomDailog(
                langSession.getPrefsData(
                    LanguageConstants.NEXTPARIVAHAN,
                    getString(R.string.app_name)
                )!!,
                langSession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL, getString(R.string.unable_to_get_details))!!,
                1,
                langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
            ) {}

        }

        dlServicesViewModel.getresendotpResponse.observe(this) {
            pDialog.dismiss()
            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {
                    sarathiCustomDailog(
                        langSession.getPrefsData(
                            LanguageConstants.NEXTPARIVAHAN,
                            getString(R.string.app_name)
                        )!!,
                        MultiServiceConstants.otp_sent, 1,
                        langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")!!
                    ) {}
                } else if (it.statusCode.equals(MultiServiceConstants.AL002, ignoreCase = true)) {
                    sarathiCustomDailog(
                        langSession.getPrefsData(
                            LanguageConstants.NEXTPARIVAHAN,
                            getString(R.string.app_name)
                        )!!, it.statusDesc, 1,
                        langSession.getPrefsData(
                            LanguageConstants.BTN_OK,
                            getString(R.string.ok_txt)
                        )!!
                    ) {}
                } else {
                    sarathiCustomDailog(
                        langSession.getPrefsData(
                            LanguageConstants.NEXTPARIVAHAN,
                            getString(R.string.app_name)
                        )!!, it.statusDesc, 1,
                        langSession.getPrefsData(
                            LanguageConstants.BTN_OK,
                            getString(R.string.ok_txt)
                        )!!
                    ) {}
                }
            } catch (error: Exception) {
                sarathiCustomDailog(
                    langSession.getPrefsData(
                        LanguageConstants.NEXTPARIVAHAN,
                        getString(R.string.app_name)
                    )!!,
                    langSession.getPrefsData(LanguageConstants.SERVICE_NOT_AVAIL, getString(R.string.unable_to_get_details))!!,
                    1,
                    langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
                ) {}
            }
        }
    }

    private fun initViewModel2() {
        updateMobVm = ViewModelProvider(this).get(DlMobileUpdateVM::class.java)

        updateMobVm.mobDlUpdateStatus.observe(this) {
            try {
                binding.submit.setInProgress(false)
                if (it.errno == 1) {
                    pop_up_msg(this, it.errmsg.toString())
                } else {
                    it.errmsg?.let { it1 -> pop_up_msg2(it1) }
                }

            } catch (e: Exception) {
            }
        }

    }

    private fun listener() {


        binding.layout.mvvmBack.setOnClickListener {
            finish()
        }

        binding.resendOtp.setOnClickListener {
            pDialog.show()
            dlServicesViewModel.getOtpResend(this@ClOTPMobile, record_id.toString())

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    //time_text.text = "Time Remaining : " + millisUntilFinished / 1000
                    binding.timeText.text = langSession.getPrefsData(
                        LanguageConstants.TIME_REMAIN,
                        getString(R.string.time_remaining)
                    ) + " : " + millisUntilFinished / 1000
                    binding.resendOtp.visibility = View.GONE
                    binding.timeText.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    binding.resendOtp.visibility = View.VISIBLE
                    binding.timeText.text = "0"
                    binding.timeText.visibility = View.GONE
                }
            }.start()
        }

        binding.submit.setOnClickListener {
            if (binding.etOtp.text!!.isEmpty()) {
                sarathiCustomDailog(
                    langSession.getPrefsData(
                        LanguageConstants.NEXTPARIVAHAN,
                        getString(R.string.app_name)
                    )!!,
                    langSession.getPrefsData(LanguageConstants.ENTER_OTP, MultiServiceConstants.pls_enter_otp)!!, 1,
                    langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
                ) {}

            } else if (binding.etOtp.text!!.length < 6) {
                sarathiCustomDailog(
                    langSession.getPrefsData(
                        LanguageConstants.NEXTPARIVAHAN,
                        getString(R.string.app_name)
                    )!!,
                    langSession.getPrefsData(LanguageConstants.ENTER_VALID_OTP, MultiServiceConstants.pls_enter_valid_otp)!!, 1,
                    langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
                ) {}
            } else {
                dlServicesViewModel.otpVerfication(
                    this@ClOTPMobile,
                    binding.etOtp.text.toString(),
                    record_id!!
                )
            }
        }

        binding.resetButton.setOnClickListener {
            finish()
        }

    }

    private fun popupConfirm(message: String) {
        sarathiCustomDailog(
            langSession.getPrefsData(
                LanguageConstants.NEXTPARIVAHAN,
                getString(R.string.app_name)
            )!!,
            message, 0
        ) {
            if (it.equals(MultiServiceConstants.yes, true)) {
                binding.submit.setInProgress(true)

                if (oldMobile?.isEmpty() == true) {
                    oldMobile = MultiServiceConstants.ZERO
                }
                //updateMobVm.updateMobile("25-07-1983", "DL", "0", true, "UP41 /2002/0012195", "9310176736")
                updateMobVm.updateMobile(dob!!, MultiServiceConstants.CL, oldMobile!!, true, clNo!!, mobile!!)
            }
        }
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

    fun pop_up_msg(context: Context, message: String?) {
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
            //d.dismiss()
            Toast.makeText(
                applicationContext,
                langSession.getPrefsData(LanguageConstants.APP_RED, MultiServiceConstants.mob_updated),
                Toast.LENGTH_LONG
            ).show()

            val intent = Intent(this, DashBoard::class.java)

            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or  Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()

        }
        d.show()
    }
}