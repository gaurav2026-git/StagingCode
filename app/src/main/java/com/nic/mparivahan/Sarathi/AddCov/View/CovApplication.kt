package com.nic.mparivahan.Sarathi.AddCov.View

import android.annotation.SuppressLint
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
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.Sarathi.AddCov.AddCovFactory
import com.nic.mparivahan.Sarathi.AddCov.AddCovInterface
import com.nic.mparivahan.Sarathi.AddCov.AddCovModel
import com.nic.mparivahan.Sarathi.AddCov.AddCovRepo
import com.nic.mparivahan.Sarathi.AddCov.PojoClass.ApplStatusDetails
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Sarathithreeservices.network.NetworkStatus
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityCovApplicationBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

class CovApplication : BaseActivity() {


    private lateinit var mAddCovModel: AddCovModel
    private lateinit var mAddCovInterface: AddCovInterface
    lateinit var mApplicationNumber : String
    lateinit var stateCode : String
    private lateinit var dialog: ProgressDialog
    lateinit var langSession: LanguageKeySession
    lateinit var mContext: Context
    lateinit var sahi_session: SarthiSession
    lateinit var mBinding: ActivityCovApplicationBinding

    lateinit var dlServicesViewModel: DlServicesViewModel
    lateinit var retrofitService: DlServiceInt
    lateinit var sessionManager: UserSessionManager
    var record_id: String? = null
    var mobileNumber: String? = null
    lateinit var mApplStatusDetails : ApplStatusDetails
    lateinit var dlDetails: DldetobjX

    var cal: Calendar = Calendar.getInstance()
    private lateinit var dateformate: String
    private lateinit var appNo: String
    private lateinit var dob: String
    private lateinit var newdob: String


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        mBinding = ActivityCovApplicationBinding.inflate(layoutInflater)
        setContentView(mBinding.root)

        initView()
        LanguageChange.addCov(this, mBinding)
       //mAddCovModel.dataRequest("303723","06/01/1988","UP")
       //mAddCovModel.dataRequest("304023","06/01/1988","UP")

        Observers()

        mBinding.include3.serviceLabel.text = sahi_session.getName()
        mBinding.include3.backIcon.setOnClickListener {
            finish()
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
                    newdob = changeDate(dob)
                    mAddCovModel.dataRequest(this@CovApplication,
                        appNo,changeDate(dob), sahi_session.getStateCode())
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


        mBinding.datePikerCL.setOnClickListener {
            datePickerDialog()
        }


    }

    private fun initView() {
        mContext = this@CovApplication

        langSession = LanguageKeySession(this)
        sahi_session = SarthiSession(mContext)
        sessionManager = UserSessionManager(mContext)

        mAddCovInterface = AddCovInterface.getInstance(mContext)

        mAddCovModel = ViewModelProvider(
            this,
            AddCovFactory(AddCovRepo(mAddCovInterface))
        )[AddCovModel::class.java]

        retrofitService = DlServiceInt.getDlInstance(mContext)
        dlServicesViewModel = ViewModelProvider(
            this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        ).get(DlServicesViewModel::class.java)

        dialog = ProgressDialog(this)
        dialog.setMessage(
            langSession.getPrefsData(
                LanguageConstants.label_challan_please_wait,
                "Please wait..."
            )
        )
    }

    private fun Observers() {

        mAddCovModel.errorRequest.observe(this) {
            dialog.dismiss()
            try {
                if (it.toString().contains("status_code")) {
                    val json = JSONObject(it.toString())
                    var str = json.getString("status_desc")
                    pop_up_msg(mContext, str)
                } else {
                    pop_up_msg(
                        mContext, langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                            "Record not found"
                        )
                    )
                }
            } catch (e: Exception) {
                pop_up_msg(
                    mContext, langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                        "Record not found"
                    )
                )
            }
        }

        mAddCovModel.error.observe(this) {
            dialog.dismiss()
            pop_up_msg(mContext, "Something went wrong, Try after some time")
        }

        mAddCovModel.dataRequestM.observe(this) {
            dialog.dismiss()
            try {
                if (it.status_code == "00") {
                    mApplStatusDetails = it.ApplStatus_Details

                    if (it.ApplStatus_Details!!.MobileNO.isNullOrEmpty()) {
                        val intent = Intent(this, CovDetails::class.java)
                        intent.putExtra("ApplStatusDetails", mApplStatusDetails)
                        intent.putExtra("app_number", appNo)
                        intent.putExtra("newdob", newdob)
                        startActivity(intent)
                        finish()
                    } else {
                        mobileNumber = it.ApplStatus_Details!!.MobileNO
                        dlServicesViewModel.getSendOtpResult(
                            this@CovApplication,
                            mobileNumber!!,
                            sessionManager.getID()
                        )
                    }

                } else {
                    if(it.status_desc.isNullOrEmpty()){
                        pop_up_msg(
                            mContext, langSession.getPrefsData(
                                EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                                "Record not found"
                            )
                        )
                    }else{
                        pop_up_msg(mContext, it.status_desc)
                    }
                }

            } catch (e: Exception) {
                e.printStackTrace()
                pop_up_msg(
                    mContext, langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                        "Record not found"
                    )
                )
            }
        }


        dlServicesViewModel.getSendOtpResponse.observe(this) {

            dialog.dismiss()
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {

                    record_id = it.recordId.toString()
                    validate_otp(this, mobileNumber!!.trim())

                } else if (it.statusCode.equals("AL099", ignoreCase = true)) {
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

        dlServicesViewModel.errorMessage.observe(this) {
            dialog.dismiss()
            pop_up_msg(
                mContext,
                langSession.getPrefsData(
                    LanguageConstants.record_error_msg,
                    mContext.getString(R.string.service_unavable_please_try)
                )!!
            )
        }

        dlServicesViewModel.otpverifyResult.observe(this) {
            Log.e("sub", it.toString())
            dialog.dismiss()

            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    val intent = Intent(this, CovDetails::class.java)
                    intent.putExtra("ApplStatusDetails", mApplStatusDetails)
                    intent.putExtra("app_number", appNo)
                    intent.putExtra("newdob", newdob)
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

        }

        dlServicesViewModel.getresendotpResponse.observe(this) {
            dialog.dismiss()
            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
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
                } else if (it.statusCode.equals("AL002", ignoreCase = true)) {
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
        }

        dlServicesViewModel.getresendotpError.observe(this) {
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
        }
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
            langSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN, "NextGen mParivahan")
        ok_button.text = langSession.getPrefsData(LanguageConstants.BTN_OK, "OK")

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    @SuppressLint("SetTextI18n")
    fun validate_otp(context: Context, mobile_no: String) {
        val d = Dialog(context)
        d.setContentView(R.layout.validateotp)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val ok_button = d.findViewById(R.id.pop_up_close) as ImageView
        val resendOtp = d.findViewById(R.id.resendOtp) as TextView
        val shownPin = d.findViewById(R.id.showmpin) as ImageView
        val submitOtp = d.findViewById(R.id.submitOtp) as TextView
        val enterOtp = d.findViewById(R.id.enterOtp) as EditText
        val time_text = d.findViewById(R.id.time_text) as TextView
        val txt_reset = d.findViewById(R.id.txt_reset) as TextView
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
                disPlay_mobile.text = langSession.getPrefsData(
                    LanguageConstants.label_otp_sent_to_mobile,
                    getString(R.string.otp_sent)
                ) + "\n+91 - XXXXXX" + mobile_no.substring(6, 10)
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
                time_text.text = "0"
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

            dlServicesViewModel.getOtpResend(this@CovApplication, record_id.toString())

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
                    dlServicesViewModel.otpVerfication(this@CovApplication,enterOtp.text.toString(), record_id!!)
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

    @Suppress("NAME_SHADOWING")
    private fun datePickerDialog() {

        val dateSetListener =
            DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                cal.set(Calendar.YEAR, year)
                cal.set(Calendar.MONTH, monthOfYear)
                cal.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val day = DateFormat.format("dd", cal.time) as String
                val month = DateFormat.format("MM", cal.time) as String
                val year = DateFormat.format("yyyy", cal.time) as String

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

    @SuppressLint("SimpleDateFormat")
    fun changeDate(date: String): String {
        return try {
            val inputFormat = SimpleDateFormat("dd-MM-yyyy")
            val outFormat = SimpleDateFormat("dd/MM/yyyy")
            outFormat.format(inputFormat.parse(date))
        } catch (e: Exception) {
            e.printStackTrace()
            date
        }
    }

}