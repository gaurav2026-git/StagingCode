package com.nic.mparivahan.DLServicesAuth.View

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.CountDownTimer
import android.preference.PreferenceManager
import android.text.Editable
import android.text.TextWatcher
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.webkit.WebView
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.nic.mparivahan.Account.Utility.UtilityUserAccout
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.LanguageChange.Companion.dlOtpMobile
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormElRepo
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligFactory
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FormEligVM
import com.nic.mparivahan.DLServicesAuth.CheckEligibility.FromEligCheck
import com.nic.mparivahan.DLServicesAuth.Repository.DlServicesRepository
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServiceViewModelFactory
import com.nic.mparivahan.DLServicesAuth.ViewModel.DlServicesViewModel
import com.nic.mparivahan.Dl.Model.DldetobjX
import com.nic.mparivahan.DlCombineServices.CombineReq
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.Sarathi.ChangePhotoSignature.PhotoSign
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.Screen7MainBinding
import com.nic.mparivahan.dlservices.BaseActivity
import com.nic.mparivahan.dlservices.data.network.DlServiceInt
import com.nic.mparivahan.dlservices.ui.changeName.ChangeOfName
import com.nic.mparivahan.dlservices.ui.coa.ChangeOfAddressActivity
import com.nic.mparivahan.dlservices.ui.dlextract.DLExtractActivity
import com.nic.mparivahan.dlservices.ui.dobChange.DobChangeActivity
import com.nic.mparivahan.dlservices.ui.dublicatedl.DLDuplicateActivity
import com.nic.mparivahan.dlservices.ui.hillService.HillReligion
import com.nic.mparivahan.dlservices.ui.idp.DLIdpActivity
import com.nic.mparivahan.dlservices.ui.mobileupdate.SarathiMobileUpdateActivity
import com.nic.mparivahan.dlservices.ui.renewalofdl.RenewalOfDLActivity
import com.nic.mparivahan.dlservices.ui.replacementdl.DLReplecementActivity
import com.nic.mparivahan.dlservices.utilities.DOB_CHANGE_DL
import com.nic.mparivahan.dlservices.utilities.DOB_CHANGE_Name
import com.nic.mparivahan.dlservices.utilities.CHANGE_PHOTO_SIGNATURE
import com.nic.mparivahan.dlservices.utilities.HILL_REGION_DL
import com.nic.mparivahan.dlservices.utilities.RE_VALIDATION_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_ABS_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_CHANGE_OF_ADDRESS_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_DUBLICATE_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_IDP_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_RENEWAL_OF_DL
import com.nic.mparivahan.dlservices.utilities.SERVICE_REPLACE_OF_DL
import com.nic.mparivahan.dlservices.widget.CustomWegetLayout
import com.nic.mparivahan.sarathithreeservices.adharmobile.MobUpdateAdhar
import java.text.SimpleDateFormat
import java.util.Date

class SarthiProcessWithMobile : BaseActivity() {

    lateinit var binding: Screen7MainBinding
    lateinit var databaseHelper: DatabaseHelper
    lateinit var arrayList: ArrayList<Document>

    lateinit var dlServicesViewModel: DlServicesViewModel

    lateinit var retrofitService: DlServiceInt
    var dlNo: String? = null;
    var dob: String? = null;
    var otp_values: String? = null;
    var record_id: String? = null;

    lateinit var mob_number: EditText
    lateinit var reset_button: Button

    lateinit var dlDetails: DldetobjX

    lateinit var pDialog: ProgressDialog
    lateinit var ll_home: LinearLayout

    lateinit var sessionManager: UserSessionManager
    var whatServiceRequired: HashMap<String?, String?> = HashMap()
    lateinit var sarthiSession: SarthiSession

    var bioRecGenesis: String = ""
    var lastEndorseRtoCode: String = ""
    var lastEndorseStateCode: String = ""
    var lastEndorsedState: String = ""
    var lastEndorsedRTO: String = ""
    var state_value: String = ""
    var mobNo: String = ""
    lateinit var pb_pwm: ProgressBar

    lateinit var pr_pwm: ProgressBar
    lateinit var txt_reset: TextView
    lateinit var submitOtp: TextView

    var allowAddrChangeAtDlservReqst: String = MultiServiceConstants.allowAddrChange
    lateinit var langSession: LanguageKeySession

    // Multi service changes
    lateinit var multiList: ArrayList<String>
    lateinit var multiListName: ArrayList<String>
    lateinit var multiListCode: ArrayList<String>
    var serviceSelect = ""
    var COA = false
    lateinit var mFormEligVM: FormEligVM
    lateinit var mFormsInterface: FromEligCheck
    lateinit var mContext: Context
    lateinit var Proceed: CustomWegetLayout
    lateinit var sahi_session: SarthiSession
    var multiCheck = MultiServiceConstants.valid
    var flag = ""
    lateinit var listHeaderSteps: ArrayList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = Screen7MainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dlOtpMobile(this, binding)

        mContext = this@SarthiProcessWithMobile
        retrofitService = DlServiceInt.getDlInstance(this@SarthiProcessWithMobile)
        sarthiSession = SarthiSession(this)
        sessionManager = UserSessionManager(this)
        langSession = LanguageKeySession(this)

        // Multi Service Changes
        multiListName = ArrayList<String>()
        listHeaderSteps = ArrayList<String>()
        multiListCode = ArrayList<String>()

        mFormsInterface = FromEligCheck.instServiceCheck(this@SarthiProcessWithMobile)

        mFormEligVM = ViewModelProvider(
            this,
            FormEligFactory(FormElRepo(mFormsInterface))
        )[FormEligVM::class.java]

        sarthiSession.saveKyc(
            MultiServiceConstants.NA, MultiServiceConstants.N, MultiServiceConstants.NA,
            MultiServiceConstants.NA
        )

        if (intent != null) {
            bioRecGenesis = intent.getStringExtra(MultiServiceConstants.bioRecGenesis).toString()
            lastEndorseRtoCode =
                intent.getStringExtra(MultiServiceConstants.lastEndorsedRTOCode).toString()
            lastEndorseStateCode =
                intent.getStringExtra(MultiServiceConstants.lastEndorseStateCode).toString()
            lastEndorsedState =
                intent.getStringExtra(MultiServiceConstants.lastEndorsedState).toString()
            lastEndorsedRTO =
                intent.getStringExtra(MultiServiceConstants.lastEndorsedRTO).toString()
            state_value = intent.getStringExtra(MultiServiceConstants.state_value).toString()

            dob = intent.getStringExtra(MultiServiceConstants.dob).toString()
            dlNo = intent.getStringExtra(MultiServiceConstants.DL).toString()
            dlDetails = intent.getSerializableExtra(MultiServiceConstants.DLDetails) as DldetobjX
            whatServiceRequired =
                intent.getSerializableExtra(MultiServiceConstants.whatServiceRequired) as HashMap<String?, String?>

            // Multi service changes
            multiList =
                intent.getSerializableExtra(MultiServiceConstants.multiList) as ArrayList<String>
            multiCheck = intent.getStringExtra(MultiServiceConstants.multiCheck).toString()

        }

        mob_number = findViewById(R.id.mob_number)
        reset_button = findViewById(R.id.reset_button)
        pb_pwm = findViewById(R.id.pb_pwm)

        ll_home = findViewById(R.id.ll_home)

        binding.agreeTermCond.paintFlags =
            binding.agreeTermCond.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        //Aadhar Mobile Changes

        //sarthiSession.saveMobileFlow("N")

        try {
            binding.mobNumber.setText(
                MultiServiceConstants.XX_XX + dlDetails.bioObj.bioMobileNo.substring(
                    6,
                    10
                )
            )
            mobNo = dlDetails.bioObj.bioMobileNo
            binding.generateOtp.alpha = 1f
        } catch (e: Exception) {
            binding.mobNumber.text = null
        }

        dlServicesViewModel = ViewModelProvider(
            this, DlServiceViewModelFactory(DlServicesRepository(retrofitService, this))
        )[DlServicesViewModel::class.java]

        try {
            binding.dlNumber.setText(dlNo)
            binding.dlNoTxt.text = langSession.getPrefsData(
                LanguageConstants.DL_NO,
                "DL No."
            ) + dlNo
        } catch (e: Exception) {

        }
        dlServicesViewModel.getCustomStateVM(this@SarthiProcessWithMobile, lastEndorseStateCode)
        dlServicesViewModel.mmState.observe(this, androidx.lifecycle.Observer {
            try {
                if (it.status_code.equals(MultiServiceConstants.DZ, ignoreCase = true)) {
                    allowAddrChangeAtDlservReqst = it.customSt[0].allowAddrChangeAtDlservReqst
                }
            } catch (e: Exception) {
                pop_up_msg(getString(R.string.something_please_try_after_some_time))
            }
        })


        binding.generateOtp.setOnClickListener {

            if (CheckConnection.checkForInternet(this)) {
                if (binding.generateOtp.alpha == 1f) {

                    if (binding.iHaveTerms.isChecked) {
                        if (mobNo.length < 10) {
                            sarathiCustomDailog(
                                langSession.getPrefsData(
                                    LanguageConstants.NEXTPARIVAHAN,
                                    getString(R.string.app_name)
                                )!!,
                                langSession.getPrefsData(
                                    LanguageConstants.LABEL_,
                                    getString(R.string.enter_mobile_no)
                                )!!,
                                1,
                                langSession.getPrefsData(
                                    LanguageConstants.BTN_OK,
                                    getString(R.string.ok_txt)
                                )!!
                            ) {}

                        } else if (!UtilityUserAccout.isMobileValid(mobNo)) {
                            sarathiCustomDailog(
                                langSession.getPrefsData(
                                    LanguageConstants.NEXTPARIVAHAN,
                                    getString(R.string.app_name)
                                )!!,
                                langSession.getPrefsData(
                                    LanguageConstants.LABEL_,
                                    getString(R.string.enter_mobile_no)
                                )!!,
                                1,
                                langSession.getPrefsData(
                                    LanguageConstants.BTN_OK,
                                    getString(R.string.ok_txt)
                                )!!
                            ) {}

                        } else {
                            binding.resetButton.alpha = 0.5f
                            binding.generateOtp.alpha = 0.5f
                            binding.generateOtp.isClickable = false
                            binding.resetButton.isClickable = false
                            pb_pwm.visibility = View.VISIBLE
                            dlServicesViewModel.getSendOtpResult(
                                this@SarthiProcessWithMobile,
                                mobNo,
                                sessionManager.getID().toString()
                            )

                        }
                    } else {
                        Toast.makeText(
                            this@SarthiProcessWithMobile, langSession.getPrefsData(
                                LanguageConstants.PLZ_ACCEPT_TERM_CONDITIONS,
                                getString(R.string.pls_enter_term_conditions)
                            ), Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            } else {
                Toast.makeText(
                    applicationContext,
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_CHECK_INTERNET,
                        getString(R.string.kindly_check_your_internet_connection)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
            }

        }

        binding.agreeTermCond.setOnClickListener {
            val dialog = Dialog(this@SarthiProcessWithMobile)
            dialog.setContentView(R.layout.term_cond_dialog)
            dialog.let {
                val width = ViewGroup.LayoutParams.MATCH_PARENT
                val height = ViewGroup.LayoutParams.MATCH_PARENT
                it.window?.setLayout(width, height)
            }

            dialog.setCanceledOnTouchOutside(true)
            dialog.setCancelable(true)
            val aboutUsUrl: String =
                NapixCons.getNapixPages() + langSession.getlangCode() + "/mparivahan-info-terms-of-use.html"

            val cancelIv: ImageView = dialog.findViewById(R.id.cancelIv)
            val termConditionWv: WebView = dialog.findViewById(R.id.termConditionWv)

            cancelIv.setOnClickListener {
                dialog.dismiss()
            }

            termConditionWv.loadUrl(aboutUsUrl)
            dialog.show()
        }


        dlServicesViewModel.getSendOtpResponse.observe(this) {
            //pDialog.dismiss()
            pb_pwm.visibility = View.GONE
            binding.resetButton.alpha = 1.0f
            binding.generateOtp.alpha = 1.0f
            binding.generateOtp.isClickable = true
            binding.resetButton.isClickable = true
            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {

                    record_id = it.recordId.toString()
                    validate_otp(this, binding.mobNumber.text.toString())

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
                pb_pwm.visibility = View.GONE
                binding.resetButton.alpha = 1.0f
                binding.generateOtp.alpha = 1.0f
                binding.generateOtp.isClickable = true
                binding.resetButton.isClickable = true
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.something_please_try_after_some_time)
                    )!!
                )
            }
        }

        dlServicesViewModel.errorMessage.observe(this, androidx.lifecycle.Observer {
            pb_pwm.visibility = View.GONE
            binding.resetButton.alpha = 1.0f
            binding.generateOtp.alpha = 1.0f
            binding.generateOtp.isClickable = true
            binding.resetButton.isClickable = true

            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.LABEL_WENT_WRONG,
                    getString(R.string.something_please_try_after_some_time)
                )!!
            )
        })

        binding.resendOtp.setOnClickListener {
            pr_pwm.visibility = View.VISIBLE

            dlServicesViewModel.getOtpResend(this@SarthiProcessWithMobile, record_id.toString())

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    binding.otpTime.text = langSession.getPrefsData(
                        LanguageConstants.TIME_REMAIN,
                        getString(R.string.time_remaining)
                    ) + " : " + millisUntilFinished / 1000
                    binding.resendOtp.visibility = View.GONE
                    binding.otpTime.visibility = View.VISIBLE
                }

                override fun onFinish() {
                    binding.resendOtp.visibility = View.VISIBLE
                    binding.otpTime.text = MultiServiceConstants.ZERO
                    binding.otpTime.visibility = View.GONE
                }
            }.start()
        }


        binding.resetButton.setOnClickListener {
            // binding.mobNumber.getText()?.clear()
            //binding.etOtp.getText()?.clear()
            binding.iHaveTerms.isChecked = false
        }

        dlServicesViewModel.otpverifyResult.observe(this, androidx.lifecycle.Observer {
            //pDialog.dismiss()

            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {
                    dlServicesViewModel.getLastEndorsedRTO(
                        this@SarthiProcessWithMobile,
                        dlNo!!,
                        dlDetails.bioObj.bioDob
                    )
                } else {
                    funButton()
                    pop_up_msg(it.statusDesc)
                }

            } catch (e: Exception) {
                funButton()
                pop_up_msg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_WENT_WRONG,
                        getString(R.string.something_please_try_after_some_time)
                    )!!
                )
            }

        })

        dlServicesViewModel.getresendotpResponse.observe(this, androidx.lifecycle.Observer {
            //pDialog.dismiss()
            funButton()
            try {
                if (it.statusCode.equals(MultiServiceConstants.AL001, ignoreCase = true)) {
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
                funButton()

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
            funButton()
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


        dlServicesViewModel.dlRto.observe(this, androidx.lifecycle.Observer {

            funButton()

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                serviceSelectionDialog()
            } else {
                try {
                    if (it.status_code.equals(MultiServiceConstants.DZ) && it.status_desc.equals(
                            MultiServiceConstants.success
                        )
                    ) {
                        var result = it.Result

                        if (result != null) {


                            if (whatServiceRequired[MultiServiceConstants.FT_SEVEN].equals(
                                    RE_VALIDATION_OF_DL
                                )
                            ) {


                                if (state_value.equals(MultiServiceConstants.same, true)) {

                                    if (bioRecGenesis.equals(
                                            "S",
                                            true
                                        ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                    ) {
                                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                                        intentVal(
                                            intent,
                                            lastEndorsedRTO,
                                            lastEndorsedState,
                                            MultiServiceConstants.FT_SEVEN
                                        )
                                        finish()
                                    } else {
                                        intent = Intent(this, RenewalOfDLActivity::class.java)
                                        intentVal(
                                            intent,
                                            lastEndorsedRTO,
                                            lastEndorsedState,
                                            MultiServiceConstants.FT_SEVEN
                                        )
                                        finish()
                                    }
                                } else {
                                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                                    intentVal(
                                        intent,
                                        lastEndorsedRTO,
                                        lastEndorsedState,
                                        MultiServiceConstants.FT_SEVEN
                                    )
                                    finish()
                                }
                            }
                            else if (whatServiceRequired[MultiServiceConstants.FT_SIX].equals(
                                    DOB_CHANGE_Name
                                )
                            ) {

                                intent = Intent(this, ChangeOfName::class.java)
                                intentVal(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    MultiServiceConstants.FT_SIX
                                )
                                finish()
                            }
                            else if (whatServiceRequired[MultiServiceConstants.FTE].equals(
                                    CHANGE_PHOTO_SIGNATURE
                                )
                            ) {
                                intent = Intent(this, PhotoSign::class.java)
                                intentVal(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    MultiServiceConstants.FTE
                                )
                                finish()


                            } else if (whatServiceRequired[MultiServiceConstants.FFE].equals(
                                    DOB_CHANGE_DL
                                )
                            ) {

                                intent = Intent(this, DobChangeActivity::class.java)
                                intentVal(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    MultiServiceConstants.FFE
                                )
                                finish()


                            } else if (whatServiceRequired[MultiServiceConstants.FTF].equals(
                                    HILL_REGION_DL
                                )
                            ) {

                                intent = Intent(this, HillReligion::class.java)
                                intentVal(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    MultiServiceConstants.FTF
                                )
                                finish()


                            } else if (whatServiceRequired[MultiServiceConstants.FOF].equals(
                                    SERVICE_RENEWAL_OF_DL
                                )
                            ) {

                                if (state_value.equals(MultiServiceConstants.same, true)) {

                                    if (bioRecGenesis.equals(
                                            "S",
                                            true
                                        ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                    ) {
                                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                                        intentVal(
                                            intent,
                                            lastEndorsedRTO,
                                            lastEndorsedState,
                                            MultiServiceConstants.FOF
                                        )
                                        finish()
                                    } else {
                                        intent = Intent(this, RenewalOfDLActivity::class.java)
                                        intentVal(
                                            intent,
                                            lastEndorsedRTO,
                                            lastEndorsedState,
                                            MultiServiceConstants.FOF
                                        )
                                        finish()
                                    }
                                } else {
                                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                                    intentVal(
                                        intent,
                                        lastEndorsedRTO,
                                        lastEndorsedState,
                                        MultiServiceConstants.FOF
                                    )
                                    finish()
                                }

                            } else if (whatServiceRequired["515"].equals(
                                    SERVICE_CHANGE_OF_ADDRESS_DL
                                )
                            ) {

                                intent = Intent(this, ChangeOfAddressActivity::class.java)
                                intentVal(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    MultiServiceConstants.FO_FIVE
                                )
                                finish()


                            } else if (whatServiceRequired[MultiServiceConstants.FOT].equals(
                                    SERVICE_DUBLICATE_OF_DL
                                )
                            ) {

                                if (state_value.equals(MultiServiceConstants.same, true)) {

                                    if (bioRecGenesis.equals(
                                            "S",
                                            true
                                        ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                    ) {
                                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                                        intentVal(
                                            intent,
                                            lastEndorsedRTO,
                                            lastEndorsedState,
                                            MultiServiceConstants.FOT
                                        )
                                        finish()
                                    } else {
                                        intent = Intent(this, DLDuplicateActivity::class.java)
                                        intentVal(
                                            intent,
                                            lastEndorsedRTO,
                                            lastEndorsedState,
                                            MultiServiceConstants.FOT
                                        )
                                        finish()
                                    }

                                } else {
                                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                                    intentVal(
                                        intent,
                                        lastEndorsedRTO,
                                        lastEndorsedState,
                                        MultiServiceConstants.FOT
                                    )
                                    finish()

                                }

                            } else if (whatServiceRequired[MultiServiceConstants.FOS].equals(
                                    SERVICE_REPLACE_OF_DL
                                )
                            ) {

                                if (state_value.equals(MultiServiceConstants.same, true)) {

                                    if (bioRecGenesis.equals(
                                            "S",
                                            true
                                        ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                    ) {
                                        intent = Intent(this, ChangeOfAddressActivity::class.java)
                                        intentVal(
                                            intent,
                                            lastEndorsedRTO,
                                            lastEndorsedState,
                                            MultiServiceConstants.FOS
                                        )
                                        finish()
                                    } else {
                                        intent = Intent(this, DLReplecementActivity::class.java)
                                        intentVal(
                                            intent,
                                            lastEndorsedRTO,
                                            lastEndorsedState,
                                            MultiServiceConstants.FOS
                                        )
                                        finish()
                                    }
                                } else {
                                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                                    intentVal(
                                        intent,
                                        lastEndorsedRTO,
                                        lastEndorsedState,
                                        MultiServiceConstants.FOS
                                    )
                                    finish()
                                }

                            } else if (whatServiceRequired[MultiServiceConstants.FTT].equals(
                                    SERVICE_ABS_OF_DL
                                )
                            ) {

                                if (bioRecGenesis.equals(
                                        "S",
                                        true
                                    ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                ) {
                                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                                    intentVal(
                                        intent,
                                        lastEndorsedRTO,
                                        lastEndorsedState,
                                        MultiServiceConstants.FTT
                                    )
                                    finish()
                                } else {
                                    intent = Intent(this, DLExtractActivity::class.java)
                                    intentVal(
                                        intent,
                                        lastEndorsedRTO,
                                        lastEndorsedState,
                                        MultiServiceConstants.FTT
                                    )
                                    finish()
                                }


                            } else if (whatServiceRequired[MultiServiceConstants.FT_FIVE].equals(
                                    SERVICE_IDP_OF_DL
                                )
                            ) {

                                if (bioRecGenesis.equals(
                                        "S",
                                        true
                                    ) && allowAddrChangeAtDlservReqst.equals("Y", true)
                                ) {
                                    intent = Intent(this, ChangeOfAddressActivity::class.java)
                                    intentVal(
                                        intent,
                                        lastEndorsedRTO,
                                        lastEndorsedState,
                                        MultiServiceConstants.FT_FIVE
                                    )
                                    finish()
                                } else {
                                    intent = Intent(this, DLIdpActivity::class.java)
                                    intentVal(
                                        intent,
                                        lastEndorsedRTO,
                                        lastEndorsedState,
                                        MultiServiceConstants.FT_FIVE
                                    )
                                    finish()
                                }
                            } else {
                                showSnackBar(
                                    langSession.getPrefsData(
                                        LanguageConstants.SERVICE_NOT_AVAIL,
                                        getString(R.string.unable_to_get_details)
                                    ), binding.root
                                )
                            }
                        }
                    }

                } catch (e: Exception) {
                    funButton()
                    pop_up_msg(
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_WENT_WRONG,
                            getString(R.string.something_please_try_after_some_time)
                        )!!
                    )
                }
            }

        })
        dlServicesViewModel.dlRtoerror.observe(this, androidx.lifecycle.Observer {
            funButton()
            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.LABEL_WENT_WRONG,
                    getString(R.string.something_please_try_after_some_time)
                )!!
            )
        })

        binding.mobNumber.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
            }

            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                if (s.length >= 10) {
                    mobNo = binding.mobNumber.text.toString()
                    binding.generateOtp.alpha = 1f
                } else {
                    binding.generateOtp.alpha = .6f
                }
            }
        })

        /*
                if (sarthiSession.getStateCode() == MultiServiceConstants.MH) {
                    binding.updateMob.visibility = View.GONE
                } else {
                    binding.updateMob.visibility = View.VISIBLE
                }
        */

        binding.updateMob.setOnClickListener {
            if (CheckConnection.checkForInternet(this)) {
                val dlMobileUpdate = SarathiMobileUpdateActivity()
//                dlDetails.bioObj.bioDob = formatdate(dlDetails.bioObj.bioDob)
//                dlMobileUpdate.start(this, dlDetails)

                // Aadhar Mobile Changes
                try {
                    val intent = Intent(this, MobUpdateAdhar::class.java)
                    intent.putExtra("DLDetails", dlDetails)
                    intent.putExtra("DL", dlNo)
                    intent.putExtra("dob", formatdate(dlDetails.bioObj.bioDob))
                    startActivity(intent)

                } catch (e: Exception) {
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

        // binding.mobNumber.isFocusable = binding.mobNumber.text.toString().length <= 5

        //Multi Service Change
        binding.multiHead.serviceLabelDl.visibility = View.GONE
        if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
            binding.multiHead.serviceLabel.text = langSession.getPrefsData(
                LanguageConstants.dl_services,
                getString(R.string.dl_services)
            )!!
            binding.multiHead.plusIcons.visibility = View.GONE
            binding.multiHead.serviceLabel.paintFlags = binding.multiHead.serviceLabel.paintFlags or
                    Paint.UNDERLINE_TEXT_FLAG
        } else {
            binding.multiHead.serviceLabel.text = sarthiSession.getName()
            binding.multiHead.plusIcons.visibility = View.GONE
        }

        binding.multiHead.serviceLabel.setOnClickListener {

            if (sarthiSession.getCode() == MultiServiceConstants.NFZ) {
                try {
                    val d = Dialog(this)
                    d.setContentView(R.layout.layout_multi)
                    d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


                    val service_label_cross = d.findViewById(R.id.service_label_cross) as ImageView
                    val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
                    val service_label_list = d.findViewById(R.id.service_label_list) as TextView
                    val service_label_list_serial =
                        d.findViewById(R.id.service_label_list_serial) as TextView

                    val dl_services = d.findViewById(R.id.dl_services) as TextView

                    pop_up_close.text = langSession.getPrefsData(
                        LanguageConstants.BTN_OK, "OK"
                    )

                    dl_services.text = langSession.getPrefsData(
                        LanguageConstants.TITLE_DL_SERVICES, "Driving Licence Services"
                    )

                    service_label_cross.setOnClickListener {
                        d.dismiss()
                    }

                    service_label_list_serial.setText(R.string.multi_string_serial)

                    var str = langSession.getPrefsData(

                        LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                        MultiServiceConstants.DL_DUPLICATE_NEW
                    ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                                MultiServiceConstants.DL_REPLACEMENT_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.hill_region_title,
                                MultiServiceConstants.DL_HILL_REGION_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.change_name_dl,
                                MultiServiceConstants.DL_CHANGE_NAME_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.change_birth_dl,
                                MultiServiceConstants.DL_CHANGE_DOB_NEW
                            ) + "\n" +
                            langSession.getPrefsData(
                                LanguageConstants.LABEL_INTERNATIONAL_DRIV_PERMIT,
                                MultiServiceConstants.DL_IDP_NEW
                            )

                    //service_label_list.setText(R.string.multi_string)
                    service_label_list.text = str
                    pop_up_close.setOnClickListener {
                        d.dismiss()
                    }

                    val window: Window = d.window!!
                    window.setGravity(Gravity.TOP)

                    window.setLayout(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    )
                    d.show()

                } catch (e: Exception) {
                }
            }
        }

        mFormEligVM.mServiceCheckPojo.observe(this, androidx.lifecycle.Observer {
            Proceed.setInProgress(false)
            try {
                if (it.status_code == MultiServiceConstants.DZ) {
                    if (multiListName.isNullOrEmpty() || multiListName.size == 0) {
                        Toast.makeText(
                            this@SarthiProcessWithMobile, "Please select at least one service",
                            Toast.LENGTH_LONG
                        ).show()
                    } else {
                        when {
                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                                MultiServiceConstants.DL_DUPLICATE_NEW
                            ) -> {
                                intent = Intent(this, DLDuplicateActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "513",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            ) -> {
                                intent = Intent(this, RenewalOfDLActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "514",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                MultiServiceConstants.DL_RENEWAL_EXPIRED
                            ) -> {
                                intent = Intent(this, RenewalOfDLActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "537",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            ) -> {

                                if (flag == MultiServiceConstants.ZERO) {
                                    listHeaderSteps.remove(
                                        langSession.getPrefsData(
                                            LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                            MultiServiceConstants.DL_COA_NEW
                                        )
                                    )
                                }

                                intent = Intent(this, ChangeOfAddressActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "515",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                                MultiServiceConstants.DL_REPLACEMENT_NEW
                            ) -> {

                                intent = Intent(this, DLReplecementActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "516",
                                    multiListName,
                                    1
                                )
                                finish()
                            }


                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.hill_region_title,
                                MultiServiceConstants.DL_HILL_REGION_NEW
                            ) -> {

                                intent = Intent(this, HillReligion::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "524",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.change_name_dl,
                                MultiServiceConstants.DL_CHANGE_NAME_NEW
                            ) -> {

                                intent = Intent(this, ChangeOfName::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "526",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.PHOTO_SIGNATURE,
                                MultiServiceConstants.CHANGE_PHOTO_SIGNATURE
                            ) -> {
                                intent = Intent(this, PhotoSign::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "528",
                                    multiListName,
                                    1
                                )
                                finish()
                            }


                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.change_birth_dl,
                                MultiServiceConstants.DL_CHANGE_DOB_NEW
                            ) -> {
                                intent = Intent(this, DobChangeActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "548",
                                    multiListName,
                                    1
                                )
                                finish()
                            }

                            multiListName[0] == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_EXTRACT_DL,
                                MultiServiceConstants.DL_EXTRACT_NEW
                            ) -> {
                                intent = Intent(this, DLExtractActivity::class.java)
                                intentValNew(
                                    intent,
                                    lastEndorsedRTO,
                                    lastEndorsedState,
                                    "523",
                                    multiListName,
                                    1
                                )
                            }


                            else -> {

                            }
                        }
                    }
                } else {
                    pop_up_msg(it.Result)
                }
            } catch (e: Exception) {
            }
        })

        mFormEligVM.errorMessage.observe(this, androidx.lifecycle.Observer {
            Toast.makeText(this@SarthiProcessWithMobile, "hello", Toast.LENGTH_SHORT).show()
            Proceed.setInProgress(false)
            pop_up_msg(
                langSession.getPrefsData(
                    LanguageConstants.SERVICE_NOT_AVAIL,
                    getString(R.string.unable_to_get_details)
                )
            )
        })

        binding.multiHead.mvvmBack.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()

        // Aadhar Mobile Changes

        try {
            if (sarthiSession.getMobileFLow() == MultiServiceConstants.U) {
                if (sarthiSession.getMobileNo().isNotEmpty()) {
                    binding.mobNumber.setText(
                        MultiServiceConstants.XX_XX + sarthiSession.getMobileNo().substring(6, 10)
                    )
                    mobNo = sarthiSession.getMobileNo().trim()
                }
            }
        } catch (e: Exception) {

        }

        binding.mobNumber.isFocusable = binding.mobNumber.text.toString().length <= 5


        val appSharedPrefs = PreferenceManager.getDefaultSharedPreferences(this.applicationContext)
        val gson = Gson()
        val json = appSharedPrefs.getString(MultiServiceConstants.MultiService, "")
        val getObj = gson.fromJson(json, CombineReq::class.java)

        var obj = CombineReq()

        val prefsEditor = appSharedPrefs.edit()
        val savejson = gson.toJson(obj)
        prefsEditor.putString(MultiServiceConstants.MultiService, savejson)
        prefsEditor.commit()

        val preferences = getSharedPreferences(MultiServiceConstants.MultiService, MODE_PRIVATE)
        val editor = preferences.edit()
        editor.clear()
        editor.apply()

        /*
                obj.dupDlReasonName = ""
                obj.dupDlReasonCode = ""
                obj.dleDlReasonCode = ""
                obj.dleDlReasonName = ""
                obj.applcatgDLserReq = ""
                obj.dlHolderAltMobMum = ""
                obj.willtoDonateOrgans = ""
                obj.relationType = ""
                obj.conDlReasonCode = -1
                obj.conDlReasonName = ""
                obj.dlHolderNaturalName = ""
                obj.conEffdate = ""
                obj.applFirstName = ""
                obj.applLastName = ""
                obj.relFirstName = ""
                obj.relLastName = ""
                obj.mobileNumber = ""
                obj.changeOfAddReq = ""
                obj.applDateOfBirth = ""
                obj.codobDlReasonName = ""
                obj.codobDlReasonCode =  ""
                obj.declaringcheck = ""
                obj.hillcertificate =  ""
                obj.hillissueDate = ""
                obj.hillvalidFrom = ""
                obj.hillvalidTo = ""
                obj.hilldrivingschool = ""
                obj.hillissby = ""
                obj.perHouseNo =  ""
                obj.perStreet =  ""
                obj.perLocation = ""
                obj.permVillageOrTown = ""
                obj.perSubDistrict = ""
                obj.perDistrict = ""
                obj.perState = ""
                obj.perPinCode = ""
                obj.presHouseNo = ""
                obj.presStreet = ""
                obj.presLocation = ""
                obj.presVillageOrTown = ""
                obj.presSubDistrict = ""
                obj.presDistrict = ""
                obj.presState = ""
                obj.presPincode =  ""
        */

    }

    private fun intentVal(
        intent: Intent,
        lastEndRTO: String,
        lastEndState: String,
        purCode: String
    ) {
        sarthiSession.saveKyc(
            MultiServiceConstants.NA, MultiServiceConstants.N, MultiServiceConstants.NA,
            MultiServiceConstants.NA
        )
        try {
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, mobNo)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndRTO)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRtoCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
            intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)
            intent.putExtra(MultiServiceConstants.state_value, state_value)
            intent.putExtra(MultiServiceConstants.purCode, purCode)
            intent.putExtra(MultiServiceConstants.bioRecGenesis, bioRecGenesis)
            intent.putExtra(
                MultiServiceConstants.allowAddrChangeAtDlservReqst,
                allowAddrChangeAtDlservReqst
            )

            intent.putExtra(MultiServiceConstants.eKYCId, MultiServiceConstants.NA)
            intent.putExtra(MultiServiceConstants.eKYCOpted, MultiServiceConstants.N)
            intent.putExtra(MultiServiceConstants.eKYCGender, MultiServiceConstants.NA)
            intent.putExtra(MultiServiceConstants.eKYCapplicantPhoto, MultiServiceConstants.NA)

            startActivity(intent)

        } catch (e: Exception) {

        }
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

    private fun pop_up_msg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.setCanceledOnTouchOutside(false)
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        val tv_title = d.findViewById(R.id.tv_title) as TextView

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            "NextGen mParivahan"
        )
        ok_button.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK,
            "OK"
        )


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

        pr_pwm = d.findViewById(R.id.pr_pwm)

        val ok_button = d.findViewById(R.id.pop_up_close) as ImageView
        var resendOtp = d.findViewById(R.id.resendOtp) as TextView
        val shownPin = d.findViewById(R.id.showmpin) as ImageView
        submitOtp = d.findViewById(R.id.submitOtp) as TextView
        val enterOtp = d.findViewById(R.id.enterOtp) as EditText
        val time_text = d.findViewById(R.id.time_text) as TextView
        txt_reset = d.findViewById(R.id.txt_reset) as TextView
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
                    ) + "\n+91 - XXXXXX" + mobile_no.substring(6, 10)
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
            pDialog = ProgressDialog(this)
            pDialog.setMessage(
                langSession.getPrefsData(
                    LanguageConstants.label_challan_please_wait,
                    getString(R.string.please_wait)
                )
            )
            pDialog.setCancelable(false)
            pDialog.setCanceledOnTouchOutside(false)

            dlServicesViewModel.getOtpResend(this@SarthiProcessWithMobile, record_id.toString())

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
                    time_text.text = MultiServiceConstants.ZERO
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
                    /*
                                        pDialog = ProgressDialog(context)
                                        pDialog.setMessage("Please wait...")
                                        pDialog.setCancelable(false)
                                        pDialog.setCanceledOnTouchOutside(false)
                    */
                    submitOtp.alpha = .5f
                    txt_reset.alpha = .5f
                    submitOtp.isClickable = false
                    txt_reset.isClickable = false
                    pr_pwm.visibility = View.VISIBLE

                    dlServicesViewModel.otpVerfication(
                        this@SarthiProcessWithMobile,
                        enterOtp.text.toString(),
                        record_id!!
                    )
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
            // finish()
        }
        d.show()
    }

    // Multi service changes
    private fun serviceSelectionDialog() {

        val d =
            Dialog(this@SarthiProcessWithMobile, android.R.style.Theme_Black_NoTitleBar_Fullscreen)

        d.setContentView(R.layout.service_selection)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.WHITE))
        d.setCanceledOnTouchOutside(false)

        val serviceSelection = d.findViewById(R.id.service_selection) as RecyclerView
        Proceed = d.findViewById(R.id.pop_up_proceed) as CustomWegetLayout

        Proceed.text =
            langSession.getPrefsData(LanguageConstants.BUTTON_PROCEED, getString(R.string.proceed))

        val dlNumber = d.findViewById(R.id.dl_number_new) as TextView
        val cancelIv = d.findViewById(R.id.cancelIv) as ImageView

        val pop_up_reset = d.findViewById(R.id.pop_up_reset) as CustomWegetLayout
        pop_up_reset.text =
            langSession.getPrefsData(LanguageConstants.BUTTON_CANCEL, getString(R.string.cancel))

        pop_up_reset.setOnClickListener {
            d.dismiss()
        }


        val select_Service_apply = d.findViewById(R.id.select_Service_apply) as TextView
        select_Service_apply.text = langSession.getPrefsData(
            LanguageConstants.select_service_to_apply,
            "Select the service to apply"
        )

        val service_label = d.findViewById(R.id.service_label) as TextView
        val service_label_dl = d.findViewById(R.id.service_label_dl) as TextView
        service_label_dl.paintFlags = service_label_dl.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG


        service_label_dl.text = dlNo.toString().trim()
        service_label.paintFlags = service_label.paintFlags or
                Paint.UNDERLINE_TEXT_FLAG

        service_label.setOnClickListener {

            pop_up_dialog()
        }

        service_label_dl.setOnClickListener {
            try {
                val intent = Intent(this, DlServiceDetailsActivity::class.java)
                intent.putExtra(MultiServiceConstants.DL, dlNo)
                intent.putExtra(MultiServiceConstants.dob, dob)
                intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
                intent.putExtra(MultiServiceConstants.Mobile_no, sessionManager.getMobileNo())
                intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndorsedRTO)
                intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndorsedState)
                intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorsedRTO)
                intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
                intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)
                intent.putExtra(MultiServiceConstants.multiList, multiListName)
                startActivity(intent)

            } catch (e: Exception) {
            }
        }
        cancelIv.setOnClickListener {
            d.dismiss()
            finish()
        }

        dlNumber.text =
            langSession.getPrefsData(LanguageConstants.DL_NO, MultiServiceConstants.dlno) + " " +
                    dlNo!!.trim()

        Proceed.setOnClickListener {

            Proceed.setInProgress(true)

            mFormEligVM.serviceCheckPojo(multiListCode, sarthiSession.getStateCode())

        }

        serviceSelection.layoutManager = GridLayoutManager(this@SarthiProcessWithMobile, 3)
        serviceSelection.adapter = null

        multiList.sort()

        var adapter = ServiceListAdapter(mList = multiList)
        serviceSelection.adapter = adapter

        d.show()

    }

    // Multi service changes
    private fun intentValNew(
        intent: Intent,
        lastEndRTO: String,
        lastEndState: String,
        purCode: String,
        multiList: ArrayList<String>, serialNo: Int

    ) {
        if (multiListCode.size > 1) {
            sarthiSession.savePage(
                langSession.getPrefsData(
                    LanguageConstants.dl_services,
                    getString(R.string.dl_services)
                )!!, "950"
            )
        }

        sarthiSession.saveKyc(
            MultiServiceConstants.NA, MultiServiceConstants.N, MultiServiceConstants.NA,
            MultiServiceConstants.NA
        )
        try {
            intent.putExtra(MultiServiceConstants.DL, dlNo)
            intent.putExtra(MultiServiceConstants.dob, dob)
            intent.putExtra(MultiServiceConstants.DLDetails, dlDetails)
            intent.putExtra(MultiServiceConstants.Mobile_no, mobNo)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTO, lastEndRTO)
            intent.putExtra(MultiServiceConstants.lastEndorsedState, lastEndState)
            intent.putExtra(MultiServiceConstants.lastEndorsedRTOCode, lastEndorseRtoCode)
            intent.putExtra(MultiServiceConstants.lastEndorseStateCode, lastEndorseStateCode)
            intent.putExtra(MultiServiceConstants.whatServiceRequired, whatServiceRequired)
            intent.putExtra(MultiServiceConstants.state_value, state_value)
            intent.putExtra(MultiServiceConstants.purCode, purCode)
            intent.putExtra(MultiServiceConstants.bioRecGenesis, bioRecGenesis)
            intent.putExtra(
                MultiServiceConstants.allowAddrChangeAtDlservReqst,
                allowAddrChangeAtDlservReqst
            )

            intent.putExtra(MultiServiceConstants.multiList, multiList)
            intent.putExtra(MultiServiceConstants.serialNo, serialNo)
            intent.putExtra(MultiServiceConstants.COA, COA)
            intent.putExtra(MultiServiceConstants.metaflag, flag)
            intent.putExtra(MultiServiceConstants.listHeaderSteps, listHeaderSteps)


            intent.putExtra(MultiServiceConstants.eKYCId, MultiServiceConstants.NA)
            intent.putExtra(MultiServiceConstants.eKYCOpted, MultiServiceConstants.N)
            intent.putExtra(MultiServiceConstants.eKYCGender, MultiServiceConstants.NA)
            intent.putExtra(MultiServiceConstants.eKYCapplicantPhoto, MultiServiceConstants.NA)

            startActivity(intent)

        } catch (e: Exception) {

        }
    }

    // Multi service changes
    private fun pop_up_dialog() {
        val d = Dialog(this)
        d.setContentView(R.layout.layout_multi)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


        val service_label_cross = d.findViewById(R.id.service_label_cross) as ImageView
        val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
        val service_label_list = d.findViewById(R.id.service_label_list) as TextView
        val service_label_list_serial = d.findViewById(R.id.service_label_list_serial) as TextView

        val dl_services = d.findViewById(R.id.dl_services) as TextView

        pop_up_close.text = langSession.getPrefsData(
            LanguageConstants.BTN_OK, "OK"
        )

        dl_services.text = langSession.getPrefsData(
            LanguageConstants.TITLE_DL_SERVICES, "Driving Licence Services"
        )

        service_label_cross.setOnClickListener {
            d.dismiss()
        }

        //service_label_list.setText(R.string.multi_string)

        var str = langSession.getPrefsData(
            LanguageConstants.CHECK_DL_SERV_DUPL_DL, MultiServiceConstants.DL_DUPLICATE_NEW
        ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_RENEWAL_DL, MultiServiceConstants.DL_RENEWAL_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR, MultiServiceConstants.DL_COA_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                    MultiServiceConstants.DL_REPLACEMENT_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.hill_region_title, MultiServiceConstants.DL_HILL_REGION_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.change_name_dl, MultiServiceConstants.DL_CHANGE_NAME_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.change_birth_dl, MultiServiceConstants.DL_CHANGE_DOB_NEW
                ) + "\n" +
                langSession.getPrefsData(
                    LanguageConstants.LABEL_INTERNATIONAL_DRIV_PERMIT,
                    MultiServiceConstants.DL_IDP_NEW
                )

        service_label_list.text = str

        service_label_list_serial.setText(R.string.multi_string_serial)

        pop_up_close.setOnClickListener {
            d.dismiss()
        }

        val window: Window = d.window!!
        window.setGravity(Gravity.TOP)

        window.setLayout(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        d.show()
    }

    // Multi service changes
    inner class ServiceListAdapter(
        private var mList: ArrayList<String>
    ) : RecyclerView.Adapter<ServiceListAdapter.ViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.multi_service, parent, false)

            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val mModel = mList.get(position)

            seticon(mModel, holder)

            if (mModel != null) {
                holder.service.text = mModel
            }


            if (multiCheck == holder.service.text) {

                holder.multi_layout.setBackgroundResource(R.drawable.sign_in_new)
                holder.service.setTextColor(Color.WHITE)
                holder.rightStatePin.setImageDrawable(null)

                if (multiCheck == langSession.getPrefsData(
                        LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                        MultiServiceConstants.DL_RENEWAL_NEW
                    )
                ) {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.renmulti))

                    if (!multiListCode.contains(
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            )
                        )
                    ) {
                        multiListCode.add(MultiServiceConstants.FOF)
                    }

                    if (!multiListName.contains(
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            )
                        )
                    ) {
                        multiListName.add(
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            )!!
                        )
                        listHeaderSteps.add(
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            )!!
                        )
                    }

                }

                if (multiCheck == langSession.getPrefsData(
                        LanguageConstants.revalidtion_expired_dl,
                        MultiServiceConstants.DL_RENEWAL_EXPIRED
                    )
                ) {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.iclearnermulti))
                    if (!multiListCode.contains(
                            langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                MultiServiceConstants.DL_RENEWAL_EXPIRED
                            )
                        )
                    ) {
                        multiListCode.add(MultiServiceConstants.FT_SEVEN)
                    }

                    if (!multiListName.contains(
                            langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                MultiServiceConstants.DL_RENEWAL_EXPIRED
                            )
                        )
                    ) {
                        multiListName.add(
                            langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                MultiServiceConstants.DL_RENEWAL_EXPIRED
                            )!!
                        )
                        listHeaderSteps.add(
                            langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                MultiServiceConstants.DL_RENEWAL_EXPIRED
                            )!!
                        )
                    }
                }
            }

            if (state_value == MultiServiceConstants.differ) {
                if (holder.service.text == langSession.getPrefsData(
                        LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                        MultiServiceConstants.DL_COA_NEW
                    )
                ) {
                    COA = true
                    /*holder.checkBox.isChecked = true*/
                    multiListName.add(mModel)
                    listHeaderSteps.add(mModel)

                    holder.multi_layout.setBackgroundResource(R.drawable.sign_in_new)
                    holder.service.setTextColor(Color.WHITE)
                    holder.rightStatePin.setImageDrawable(null)

                    if (!multiListCode.contains(
                            langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            )
                        )!!
                    ) {
                        multiListCode.add(MultiServiceConstants.FO_FIVE)
                    }

                    setSelectedIcon(mModel, holder)
                }
            }



            if (bioRecGenesis == "S" && allowAddrChangeAtDlservReqst == "Y" &&
                holder.service.text == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR, MultiServiceConstants.DL_COA_NEW
                )
            ) {
                if (!COA) {
                    multiListName.add(
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                            MultiServiceConstants.DL_COA_NEW
                        )!!
                    )
                    listHeaderSteps.add(
                        langSession.getPrefsData(
                            LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                            MultiServiceConstants.DL_COA_NEW
                        )!!
                    )
                    flag = MultiServiceConstants.ZERO
                }
            }

            // Check service by default which is selected by user
            /*
                        if (sarthiSession.getName() == holder.service.text) {
                            holder.checkBox.isChecked = true
                            serviceSelect = sarthiSession.getName()
                            multiListName.add(mModel)
                            holder.checkBox.buttonTintList = ColorStateList.valueOf(Color.GRAY)
                        }
            */

            holder.multi_layout.setOnClickListener {
                /*
                                if (mModel == MultiServiceConstants.DL_COA_NEW && state_value == "same") {
                                    if (holder.checkBox.isChecked) {
                                        COA = true
                                    } else {
                                        COA = false
                                    }
                                }
                */
                if (multiCheck == holder.service.text) {
                    Toast.makeText(
                        this@SarthiProcessWithMobile, "You can not deselect the "
                                + holder.service.text.toString() + " Service", Toast.LENGTH_LONG
                    ).show()
                } else if (state_value == "differ" && holder.service.text == langSession.getPrefsData(
                        LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                        MultiServiceConstants.DL_COA_NEW
                    )
                ) {

                    COA = true
                    Toast.makeText(
                        this@SarthiProcessWithMobile, "You can not deselect the "
                                + holder.service.text.toString() + " Service", Toast.LENGTH_LONG
                    ).show()
                } else {

                    if (!listHeaderSteps.contains(holder.service.text.toString())) {
                        listHeaderSteps.add(holder.service.text.toString())
                    } else {
                        if (bioRecGenesis == "S" && allowAddrChangeAtDlservReqst == "Y" &&
                            holder.service.text == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            )
                        ) {
                            if (holder.service.currentTextColor == Color.WHITE) {
                                flag = MultiServiceConstants.ZERO
                            } else {
                                flag = MultiServiceConstants.ONE
                            }
                        } else {
                            listHeaderSteps.remove(holder.service.text.toString())
                        }
                    }

                    if (!multiListName.contains(holder.service.text.toString())) {

                        holder.multi_layout.setBackgroundResource(R.drawable.sign_in_new)
                        holder.service.setTextColor(Color.WHITE)
                        holder.rightStatePin.setImageDrawable(null)

                        setSelectedIcon(mModel, holder)

                        multiListName.add(holder.service.text.toString())

                        when {
                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                                MultiServiceConstants.DL_DUPLICATE_NEW
                            ) -> {
                                multiListCode.add(MultiServiceConstants.FOT)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            ) -> {
                                multiListCode.add(MultiServiceConstants.FOF)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                MultiServiceConstants.DL_RENEWAL_EXPIRED
                            ) -> {
                                multiListCode.add(MultiServiceConstants.FT_SEVEN)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            ) -> {
                                multiListCode.add(MultiServiceConstants.FO_FIVE)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                                MultiServiceConstants.DL_REPLACEMENT_NEW
                            ) -> {
                                multiListCode.add(MultiServiceConstants.FOS)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_EXTRACT_DL,
                                MultiServiceConstants.DL_EXTRACT_NEW
                            ) -> {
                                multiListCode.add(MultiServiceConstants.FTT)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.hill_region_title,
                                MultiServiceConstants.DL_HILL_REGION_NEW
                            ) -> {
                                multiListCode.add(MultiServiceConstants.FTF)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.change_name_dl,
                                MultiServiceConstants.DL_CHANGE_NAME_NEW
                            ) -> {
                                multiListCode.add(MultiServiceConstants.FT_SIX)
                            }
                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.PHOTO_SIGNATURE,
                                MultiServiceConstants.CHANGE_PHOTO_SIGNATURE
                            ) -> {
                                multiListCode.add(MultiServiceConstants.FTE)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.change_birth_dl,
                                MultiServiceConstants.DL_CHANGE_DOB_NEW
                            ) -> {
                                multiListCode.add(MultiServiceConstants.FFE)
                            }
                        }
                    } else {

                        when {
                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_DUPL_DL,
                                MultiServiceConstants.DL_DUPLICATE_NEW
                            ) -> {
                                multiListCode.remove(MultiServiceConstants.FOT)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_RENEWAL_DL,
                                MultiServiceConstants.DL_RENEWAL_NEW
                            ) -> {
                                multiListCode.remove(MultiServiceConstants.FOF)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.revalidtion_expired_dl,
                                MultiServiceConstants.DL_RENEWAL_EXPIRED
                            ) -> {
                                multiListCode.remove(MultiServiceConstants.FT_SEVEN)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            ) -> {
                                multiListCode.remove(MultiServiceConstants.FO_FIVE)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                MultiServiceConstants.DL_COA_NEW
                            ) -> {
                                multiListCode.remove(MultiServiceConstants.FOS)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.CHECK_DL_SERV_EXTRACT_DL,
                                MultiServiceConstants.DL_EXTRACT_NEW
                            ) -> {
                                multiListCode.remove(MultiServiceConstants.FTT)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.hill_region_title,
                                MultiServiceConstants.DL_HILL_REGION_NEW
                            ) -> {
                                multiListCode.remove(MultiServiceConstants.FTF)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.change_name_dl,
                                MultiServiceConstants.DL_CHANGE_NAME_NEW
                            ) -> {
                                multiListCode.remove(MultiServiceConstants.FT_SIX)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.PHOTO_SIGNATURE,
                                MultiServiceConstants.CHANGE_PHOTO_SIGNATURE
                            ) -> {
                                multiListCode.remove(MultiServiceConstants.FTE)
                            }

                            holder.service.text.toString() == langSession.getPrefsData(
                                LanguageConstants.change_birth_dl,
                                MultiServiceConstants.DL_CHANGE_DOB_NEW
                            ) -> {
                                multiListCode.remove(MultiServiceConstants.FFE)
                            }
                        }

                        if (bioRecGenesis == "S" && allowAddrChangeAtDlservReqst == "Y" &&
                            multiListName.contains(
                                langSession.getPrefsData(
                                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                    MultiServiceConstants.DL_COA_NEW
                                )
                            )
                        ) {

                            if (holder.service.text.toString() == langSession.getPrefsData(
                                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                                    MultiServiceConstants.DL_COA_NEW
                                )
                            ) {
                                if (holder.service.currentTextColor == Color.WHITE) {
                                    holder.multi_layout.setBackgroundResource(R.drawable.multi_serv_background)
                                    holder.service.setTextColor(Color.BLACK)
                                    holder.rightStatePin.setImageDrawable(null)
                                    seticon(mModel, holder)
                                    MultiServiceConstants.bioGenSelcectChangeAddress = false
                                    multiListCode.remove(MultiServiceConstants.FO_FIVE)
                                } else {
                                    holder.multi_layout.setBackgroundResource(R.drawable.sign_in_new)
                                    holder.service.setTextColor(Color.WHITE)
                                    holder.rightStatePin.setImageDrawable(null)
                                    setSelectedIcon(mModel, holder)
                                    multiListCode.add(MultiServiceConstants.FO_FIVE)
                                    MultiServiceConstants.bioGenSelcectChangeAddress = true
                                }

                            } else {
                                multiListName.remove(holder.service.text.toString())
                                holder.multi_layout.setBackgroundResource(R.drawable.multi_serv_background)
                                holder.service.setTextColor(Color.BLACK)
                                holder.rightStatePin.setImageDrawable(null)
                                seticon(mModel, holder)
                            }
                        } else {
                            multiListName.remove(holder.service.text.toString())
                            holder.multi_layout.setBackgroundResource(R.drawable.multi_serv_background)
                            holder.service.setTextColor(Color.BLACK)
                            holder.rightStatePin.setImageDrawable(null)
                            seticon(mModel, holder)
                        }
                    }

                }
            }

        }

        private fun setSelectedIcon(mModel: String, holder: ViewHolder) {

            when {
                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR,
                    MultiServiceConstants.DL_DUPLICATE_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.icdlmulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_RENEWAL_DL, MultiServiceConstants.DL_RENEWAL_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.renmulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.revalidtion_expired_dl,
                    MultiServiceConstants.DL_RENEWAL_EXPIRED
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.iclearnermulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR, MultiServiceConstants.DL_COA_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.coamulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                    MultiServiceConstants.DL_REPLACEMENT_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.icrepmulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_EXTRACT_DL, MultiServiceConstants.DL_EXTRACT_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.icrepmulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.hill_region_title, MultiServiceConstants.DL_HILL_REGION_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.endormulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.change_name_dl, MultiServiceConstants.DL_CHANGE_NAME_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.iclearnermulti))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.change_birth_dl, MultiServiceConstants.DL_CHANGE_DOB_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.dobmulti))
                }
            }

        }

        private fun seticon(mModel: String, holder: ViewHolder) {

            when {
                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_DUPL_DL, MultiServiceConstants.DL_DUPLICATE_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_newdriving))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_RENEWAL_DL, MultiServiceConstants.DL_RENEWAL_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_learnerr))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.revalidtion_expired_dl,
                    MultiServiceConstants.DL_RENEWAL_EXPIRED
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_learnerr))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_CHANGE_ADDR, MultiServiceConstants.DL_COA_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.mvvm_ic_addres))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_REPLACEMENT_DL,
                    MultiServiceConstants.DL_REPLACEMENT_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.ic_exxtract))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.CHECK_DL_SERV_EXTRACT_DL, MultiServiceConstants.DL_EXTRACT_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.mvvm_ic_addres))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.hill_region_title, MultiServiceConstants.DL_HILL_REGION_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.endorsedl))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.change_name_dl, MultiServiceConstants.DL_CHANGE_NAME_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.coname))
                }

                mModel == langSession.getPrefsData(
                    LanguageConstants.change_birth_dl, MultiServiceConstants.DL_CHANGE_DOB_NEW
                ) -> {
                    holder.rightStatePin.setImageDrawable(mContext.resources.getDrawable(R.drawable.codob))
                }
            }
        }

        override fun getItemCount(): Int {
            return mList.size
        }

        inner class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
            val checkBox: CheckBox = itemView.findViewById(R.id.service_check_box)
            val service: TextView = itemView.findViewById(R.id.service_txt)
            val rightStatePin: ImageView = itemView.findViewById(R.id.rightStatePin)
            val multi_layout: LinearLayout = itemView.findViewById(R.id.multi_layout)

        }
    }

    private fun funButton() {
        submitOtp.alpha = 1.0f
        txt_reset.alpha = 1.0f
        pr_pwm.visibility = View.INVISIBLE

        submitOtp.isClickable = true
        txt_reset.isClickable = true

    }

}
