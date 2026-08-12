package com.nic.mparivahan.dlservices.ui.ViewDocs

import android.app.DatePickerDialog
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.text.format.DateFormat
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathithreeservices.network.GetApplStatusService
import com.nic.mparivahan.Sarathithreeservices.network.NetworkStatus
import com.nic.mparivahan.Sarathithreeservices.repository.GetApplInfoRepo
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVM
import com.nic.mparivahan.Sarathithreeservices.viewmodel.ApplicationStatusVMFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.databinding.ActivityAppNumberScreenBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.ui.ViewDocs.AppDetailsScreen
import com.nic.mparivahan.dlservices.ui.acknow.DlApplStatusVM
import java.util.*


class AppNumberScreen : BaseActivity() {

    lateinit var mBinding: ActivityAppNumberScreenBinding
    var cal: Calendar = Calendar.getInstance()
    private lateinit var dateformate: String
    private lateinit var appNo: String
    private lateinit var dob: String

    private lateinit var appStatusVM: ApplicationStatusVM
    lateinit var appInfoService: GetApplStatusService

    lateinit var sarthiSession: SarthiSession
    private lateinit var title_name: String

    lateinit var session: LanguageKeySession

    private lateinit var viewModel: DlApplStatusVM

    lateinit var mContext: Context
    lateinit var langSession: LanguageKeySession
    lateinit var sarathiSession: SarthiSession

    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt
    lateinit var sessionManager: UserSessionManager
    var record_id: String? = null
    lateinit var mobileNumber: String
    var stateCode: String? = null

    private lateinit var dialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mBinding = ActivityAppNumberScreenBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        mContext = this@AppNumberScreen
        sarathiSession = SarthiSession(mContext)
        sessionManager = UserSessionManager(mContext)
        LanguageChange.ViewDocAppScreen(this, mBinding)

        langSession = LanguageKeySession(this)

        appInfoService = GetApplStatusService.getlInstance(mContext)
        viewModel = ViewModelProvider(this).get(DlApplStatusVM::class.java)

        retrofitService = DlServiceInt.getDlInstance(mContext)
        dlServicesViewModel = ViewModelProvider(
            this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        ).get(DlServicesViewModel::class.java)


        initView()
        listener()
        Observers()
    }

    private fun Observers() {
        dlServicesViewModel.getSendOtpResponse.observe(this) {

            dialog.dismiss()
            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {

                    record_id = it.recordId.toString()
                    validate_otp(this, mobileNumber.trim())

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
                pop_up_msg(
                        mContext,
                        langSession.getPrefsData(
                                LanguageConstants.LABEL_WENT_WRONG,
                                getString(R.string.something_please_try_after_some_time)
                        )!!
                )
            }
        }

        dlServicesViewModel.errorMessage.observe(this, androidx.lifecycle.Observer {
            dialog.dismiss()
            pop_up_msg(
                mContext,
                langSession.getPrefsData(
                    LanguageConstants.LABEL_WENT_WRONG,
                    getString(R.string.something_please_try_after_some_time)
                )!!
            )
        })

        dlServicesViewModel.otpverifyResult.observe(this, androidx.lifecycle.Observer {
            dialog.dismiss()

            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {
                    val intent = Intent(this, AppDetailsScreen::class.java)
                    intent.putExtra(MultiServiceConstants.app_no, appNo)
                    intent.putExtra(MultiServiceConstants.dob, dob)
                    intent.putExtra(MultiServiceConstants.stateCode, stateCode)
                    startActivity(intent)
                    finish()
                } else {
                    pop_up_msg(mContext, it.statusDesc)
                }

            } catch (e: Exception) {
                dialog.dismiss()
                pop_up_msg(
                    mContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.something_please_try_after_some_time)
                    )!!
                )
            }

        })

        dlServicesViewModel.getresendotpResponse.observe(this, androidx.lifecycle.Observer {
            dialog.dismiss()
            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {
                    //sarathiCustomDailog(MPARIVHAN, "OTP has been resent successfully.", 1, OKAY) {}
                    sarathiCustomDailog(
                        langSession.getPrefsData(
                            LanguageConstants.NEXTPARIVAHAN,
                            getString(R.string.app_name)
                        )!!,
                        langSession.getPrefsData(
                            LanguageConstants.OTP_RESENT,
                            getString(R.string.otp_resent)
                        )!!,
                        1,
                        langSession.getPrefsData(
                            LanguageConstants.BTN_OK,
                            getString(R.string.ok_txt)
                        )!!
                    ) {}
                } else if (it.statusCode.equals(MultiServiceConstants.AL002, ignoreCase = true)) {
                    sarathiCustomDailog(
                        langSession.getPrefsData(
                            LanguageConstants.NEXTPARIVAHAN,
                            getString(R.string.app_name)
                        )!!,
                        it.statusDesc, 1,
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
                        )!!,
                        it.statusDesc, 1,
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
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        getString(R.string.unable_verifiy_otp)
                    )!!,
                    1,
                    langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
                ) {}
            }
        })

        dlServicesViewModel.getresendotpError.observe(this, androidx.lifecycle.Observer {
            dialog.dismiss()

            sarathiCustomDailog(
                langSession.getPrefsData(
                    LanguageConstants.NEXTPARIVAHAN,
                    getString(R.string.app_name)
                )!!,
                langSession.getPrefsData(
                    LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                    getString(R.string.unable_verifiy_otp)
                )!!,
                1,
                langSession.getPrefsData(LanguageConstants.BTN_OK, getString(R.string.ok_txt))!!
            ) {}
        })
    }

    private fun initView() {

        dialog = ProgressDialog(this)
        dialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                 MultiServiceConstants.pls_wait
            )
        )
        dialog.setCanceledOnTouchOutside(false)
        dialog.setCancelable(false)
        mBinding.include3.serviceLabel.text = sarathiSession.getName()

        mBinding.include3.backIcon.setOnClickListener(View.OnClickListener {

            finish()
//            VUtility.exitAppPopUp(
//                this,
//                langSession.getPrefsData(
//                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
//                    this.getString(R.string.are_you_sure_you_want_to_leave)
//                )
//            )
        })


        appStatusVM = ViewModelProvider(
            this,
            ApplicationStatusVMFactory(GetApplInfoRepo(appInfoService))
        ).get(ApplicationStatusVM::class.java)

        sarthiSession = SarthiSession(this)
        title_name = sarthiSession.getName()


        getAppStatusResponse()

    }

    private fun listener() {

        mBinding.datePikerCL.setOnClickListener {
            datePickerDialog()
        }

        mBinding.submitTv.setOnClickListener {

            appNo = mBinding.applicationNoEt.text.toString()
            dob = mBinding.applicantDate.text.toString()

            if (appNo == "") {
                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.lbl_vahan_enter_application_number,
                        getString(R.string.enter_application_no)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            } else if (dob == "") {
                Toast.makeText(
                    this,
                    langSession.getPrefsData(
                        LanguageConstants.EDIT_DL_SERV_DOB,
                        getString(R.string.enter_dob)
                    ),
                    Toast.LENGTH_LONG
                ).show()
            } else {
                if (NetworkStatus.networkAvailable(this)) {
                    dialog.show()
                    appStatusVM.getAppInfoData(this@AppNumberScreen, appNo, dob)
                } else {
                    Toast.makeText(
                        this, langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                            getString(R.string.kindly_check_your_internet_connection)
                        ), Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        mBinding.cancelTv.setOnClickListener {
            finish()
        }
    }

    private fun getAppStatusResponse() {

        appStatusVM.getAppInfo.observe(this) {

            dialog.dismiss()

            try {

                if (it.responseMessage?.statusCode == 200) {

                    stateCode = it.responseBody!!.apdStateCd


                    when {
                        it.responseBody!!.apdMobileNo == null -> {
                            mobileNumber = MultiServiceConstants.NA
                        }

                        else -> {
                            mobileNumber = it.responseBody!!.apdMobileNo.toString()
                        }
                    }

                    if (Contstant.Nexgendebug && mobileNumber == MultiServiceConstants.NA) {
                        val intent = Intent(this, AppDetailsScreen::class.java)
                        intent.putExtra(MultiServiceConstants.app_no, appNo)
                        intent.putExtra(MultiServiceConstants.dob, dob)
                        intent.putExtra(MultiServiceConstants.stateCode, stateCode)
                        startActivity(intent)
                        finish()
                    } else {
                        dlServicesViewModel.getSendOtpResult(this@AppNumberScreen,
                                mobileNumber,
                                sessionManager.getID()
                        )
                    }

                } else {
                    pop_up_msg(mContext, it.responseMessage?.developerMessage)
                }
            } catch (e: Exception) {
                pop_up_msg(
                        mContext, langSession.getPrefsData(
                        LanguageConstants.SERVICE_NOT_AVAIL,
                        getString(R.string.unable_to_get_details)
                )
                )
            }

        }

        appStatusVM.errorMessage.observe(this, androidx.lifecycle.Observer {
            dialog.dismiss()
            pop_up_msg(
                mContext, langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )

        })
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

    override fun onBackPressed() {
        finish()
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView
        tv_title.text =
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, MultiServiceConstants.NextGen_Par)
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, MultiServiceConstants.OK)

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun validate_otp(context: Context, mobile_no: String) {
        val d = Dialog(context)
        d.setContentView(R.layout.validateotp)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val ok_button = d.findViewById(R.id.pop_up_close) as ImageView
        var resendOtp = d.findViewById(R.id.resendOtp) as TextView
        val shownPin = d.findViewById(R.id.showmpin) as ImageView
        var submitOtp = d.findViewById(R.id.submitOtp) as TextView
        val enterOtp = d.findViewById(R.id.enterOtp) as EditText
        val time_text = d.findViewById(R.id.time_text) as TextView
        var txt_reset = d.findViewById(R.id.txt_reset) as TextView
        val disPlay_mobile = d.findViewById(R.id.disPlay_mobile) as TextView

        val disPlay = d.findViewById(R.id.disPlay) as TextView
        val enter_otp_txt = d.findViewById(R.id.enter_otp_txt) as TextView

        disPlay.text = langSession.getPrefsData(
            LanguageConstants.OTP_VERIFICATION,
            getString(R.string.otp_verification)
        )
        submitOtp.text =
            langSession.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT, getString(R.string.submit))
        txt_reset.text =
            langSession.getPrefsData(LanguageConstants.BTN_RESET, getString(R.string.reset))
        resendOtp.text = langSession.getPrefsData(
            LanguageConstants.LABEL_RESEND_OTP,
            getString(R.string.resend_otp)
        )
        enterOtp.hint = langSession.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            getString(R.string.enter_otp)
        )
        enter_otp_txt.text = langSession.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            getString(R.string.enter_otp)
        )
        try {

            if (mobile_no.length == 10) {
                disPlay_mobile.setText(
                    langSession.getPrefsData(
                        LanguageConstants.label_otp_sent_to_mobile,
                        getString(R.string.otp_sent)
                    ) + "\n" + MultiServiceConstants.n_XX + mobile_no.substring(6, 10)
                )
            } else {
                disPlay_mobile.text = langSession.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    getString(R.string.otp_sent)
                )
            }

        } catch (e: Exception) {
            disPlay_mobile.text = langSession.getPrefsData(
                LanguageConstants.label_otp_sent_to_mobile,
                getString(R.string.otp_sent)
            )

        }

        object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                Log.e("calling", "321")
                //time_text.text = "Time remaining : " + millisUntilFinished / 1000
                time_text.text = langSession.getPrefsData(
                    LanguageConstants.TIME_REMAIN,
                    getString(R.string.time_remaining)
                ) + " : " + millisUntilFinished / 1000
                resendOtp.visibility = View.GONE
                time_text.visibility = View.VISIBLE
            }

            override fun onFinish() {
                resendOtp.visibility = View.VISIBLE
                time_text.text = MultiServiceConstants.ZERO
                time_text.visibility = View.GONE
            }
        }.start()


        shownPin.setOnClickListener {
            if (enterOtp.transformationMethod.equals(PasswordTransformationMethod.getInstance())
            ) {
                shownPin.setImageResource(R.drawable.pass_visible)
                enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                shownPin.setImageResource(R.drawable.mvvm_visibility)
                enterOtp.transformationMethod = PasswordTransformationMethod.getInstance()

            }
        }



        resendOtp.setOnClickListener {

            dialog.show()

            dlServicesViewModel.getOtpResend(this@AppNumberScreen, record_id.toString())

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    time_text.text = langSession.getPrefsData(
                        LanguageConstants.TIME_REMAIN,
                        getString(R.string.time_remaining)
                    ) + " : " + millisUntilFinished / 1000
                    resendOtp.visibility = View.GONE
                    time_text.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    resendOtp.visibility = View.VISIBLE
                    time_text.text = "0"
                    time_text.visibility = View.GONE
                }
            }.start()
        }



        submitOtp.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {

                if (enterOtp.text!!.isEmpty()) {
                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP, getString(R.string.pls_enter_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (enterOtp.text!!.length < 6) {
                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_VAL_OTP,
                            getString(R.string.pls_enter_valid_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {

                    dialog.show()
                    dlServicesViewModel.otpVerfication(this@AppNumberScreen, enterOtp.text.toString(), record_id!!)
                }

            } else {
                Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_LONG
                ).show()

            }
        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }
}