package com.nic.mparivahan.Echallan.EchallanNew

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import android.os.Bundle
import android.os.CountDownTimer
import android.provider.Settings
import android.text.Editable
import android.text.InputFilter
import android.text.InputType
import android.text.TextWatcher
import android.text.method.DigitsKeyListener
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.CheckConnection
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.EchallanNew.Adapter.SearchReceiptPrintAdapter
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageChange.Companion.searchPrintList
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.Model.ChallanListResultModal
import com.nic.mparivahan.Echallan.EchallanNew.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanRepository
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewFactory
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanModel.GenerateUserVerify
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.updateMobileNo.UpdateMobileNumber.VahanUpdateMobiActivity
import com.nic.mparivahan.databinding.ActivitySearchPrintChallanListBinding
import com.nic.mparivahan.dlservices.lib.AES
import com.nic.mparivahan.dlservices.utilities.Utility

class SearchPrintReceiptListActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchPrintChallanListBinding
    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"
    var inputValue: String = ""
    var inputType: String = ""
    var engineNo: String = ""
    var chassisNo: String = ""
    var selectedChallanNo: String = ""
    var disposeChallanList: ArrayList<ChallanListResultModal> = ArrayList()

    private lateinit var adapter: SearchReceiptPrintAdapter
    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel
    lateinit var viewModelAddMob: VahanProViewModle
    lateinit var retrofitServiceAddMob: VahanProService

    lateinit var sessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession
    var name: String = " "
    var recordId: String = ""
    var mobileNo: String = ""
    private var challanNo = ""
    //var stateCodeValue = ""
    private var challanStateCdValue = ""
    var rcNo = ""
    var d: Dialog? = null
    lateinit var viewModelv1: VahanProViewModle
    lateinit var proservice: VahanProService

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchPrintChallanListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        sessionManager = UserSessionManager(this@SearchPrintReceiptListActivity)
        langSession = LanguageKeySession(this@SearchPrintReceiptListActivity)
        searchPrintList(this, binding)
        d = Dialog(this)
        inputValue = intent.getStringExtra(EchallanConstant.INPUT_VALUE)!!
        inputType = intent.getStringExtra(EchallanConstant.INPUT_TYPE)!!
        if (intent.hasExtra(EchallanConstant.INPUT_ENGINE_NO)) {
            engineNo = intent.getStringExtra(EchallanConstant.INPUT_ENGINE_NO)!!
        }
        if (intent.hasExtra(EchallanConstant.INPUT_CHASSIS_NO)) {
            chassisNo = intent.getStringExtra(EchallanConstant.INPUT_CHASSIS_NO)!!
        }
        name = intent.getStringExtra(EchallanConstant.SERVICE_NAME)!!

        retrofitService = SearchChallanService.getInstanceForEchallan(this)
        retrofitServiceAddMob = VahanProService.getInstance(this)
        proservice = VahanProService.getInstance(this)
        initUI()

        viewModel.allChallanListSuccessModal.observe(this) {
            try {
                if (it!!.statusCode == "MPR001") {
                    val challanList = it.result
                    for (i in challanList.indices) {
                        if (challanList[i].status.equals("Disposed", true) || challanList[i].status.equals("Cash", true)) {
                            disposeChallanList.add(challanList[i])
                        }
                    }
                    retrieveList(disposeChallanList)

                    checkAllListSize()

                    when {
                        disposeChallanList.size > 1 -> {
                            binding.totalChallanCountTv.text =
                                langSession.getPrefsData(
                                    EchallanLanguageConstants.LABEL_CHALLAN_TOTALS,
                                    getString(R.string.total_challans)
                                ) + " " + disposeChallanList.size
                        }

                        disposeChallanList.size == 0 -> {
                            binding.totalChallanCountTv.text =
                                langSession.getPrefsData(
                                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                                    getString(R.string.total_challan)
                                ) + " 0"
                        }

                        else -> {
                            binding.totalChallanCountTv.text =
                                langSession.getPrefsData(
                                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                                    getString(R.string.total_challan)
                                ) + " " + disposeChallanList.size
                        }
                    }
                    if (binding.progressBar.isVisible) {
                        binding.progressBar.visibility = View.GONE
                    }
                } else if (it.statusCode == "MPR002" || it.statusCode == "MPR006") {
                    if (binding.progressBar.isVisible) {
                        binding.progressBar.visibility = View.GONE
                    }
                    disposeChallanList.clear()
                    checkAllListSize()
                    validate(this, it.statusDesc)
                } else {
                    if (binding.progressBar.isVisible)
                        binding.progressBar.visibility = View.GONE
                    disposeChallanList.clear()
                    checkAllListSize()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE
                disposeChallanList.clear()
                checkAllListSize()
            }
        }

        viewModel.allChallanListErrorModal.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE
            disposeChallanList.clear()
            checkAllListSize()
        }

        viewModel.challanPdfData.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE

            if (it.statusCode == "EPAY001") {
                val receiptUrl = it.receiptPrintUrl
                if (Utility.isNotNullEmpty(receiptUrl)) {
                    //val decryptValue = AES.decrypt(receiptUrl, EchallanConstant.DECRYPT)
                    val intent =
                        Intent(this@SearchPrintReceiptListActivity, PrintChallanWebView::class.java)
                    intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, "")
                    intent.putExtra(EchallanConstant.CHALLAN_RECEIPT_URL, receiptUrl)
                    intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallanNo)
                    intent.putExtra(EchallanConstant.FROM_ACTIVITY, "printReceiptActivity")
                    startActivity(intent)
                } else {
                    Toast.makeText(
                        this@SearchPrintReceiptListActivity,
                        "Payment is pending so can't view payment receipt",
                        Toast.LENGTH_SHORT
                    )
                        .show()
                }
            } else {
                if (Utility.isNotNullEmpty(it.statusDesc)) {
                    popUpMsg(it.statusDesc)
                } else {
                    popUpMsg(
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_WENT_WRONG,
                            getString(R.string.something_please_try_after_some_time)
                        )!!
                    )
                }
            }
        }

        viewModel.error.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE
        }

        /*
        For generateNewOtp api call using chassis no
         */
        viewModelv1.vahanotpstatus.observe(this) {
            try {
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE

                if (it.apiMessage.statusCode == 200) {
                    if (Contstant.Nexgendebug) {
                        if (Utility.isNotNullEmpty(it.data.otp)) {
                            validateOtpForVehicleNo(
                                this,
                                it.apiMessage.developerMessage.toString() + " otp :" + it.data.otp.toString()
                            )
                        } else {
                            validateOtpForVehicleNo(
                                this,
                                it.apiMessage.developerMessage.toString()
                            )
                        }
                    } else {
                        validateOtpForVehicleNo(
                            this,
                            it.apiMessage.developerMessage.toString()
                        )
                    }
                } else {
                    val toast = Toast.makeText(
                        applicationContext,
                        it.apiMessage.developerMessage,
                        Toast.LENGTH_LONG
                    )
                    toast.show()
                }

            } catch (error: Exception) {
                error.printStackTrace()
                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to send the OTP, Please try after some times",
                    Toast.LENGTH_LONG
                )

                toast.show()

            }

        }

        viewModelv1.vahanotpstatusError.observe(this) {
            try {
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE
            } catch (error: Exception) {
                error.printStackTrace()
                val toast = Toast.makeText(
                    applicationContext,
                    "Unable to send the OTP, Please try after some times",
                    Toast.LENGTH_LONG
                )
                toast.show()
            }
        }

        viewModelv1.vahanReSendOTPstatus.observe(this) {
            try {
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE
                if (it.apiMessage.statusCode == 200) {
                    popUpMsg(
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_RESEND_OTP,
                            "We have resent the OTP Verification to your mobile number"
                        )
                    )
                } else {
                    popUpMsg("Unable to send the OTP, Please try after some time")
                }

            } catch (error: Exception) {
                error.printStackTrace()
                popUpMsg("Unable to send the OTP, Please try after some time")
            }

        }

        viewModelv1.vahanReSendOTPstatusError.observe(this) {
            try {
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE
            } catch (error: Exception) {
                error.printStackTrace()
            }
        }

        viewModelv1.vahanOtpVerResult.observe(this) {
            try {
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE
                if (d != null) {
                    d!!.dismiss()
                }
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
                callChallanPdfAPI(challanNo, "", "")

            } catch (error: Exception) {
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE
                error.printStackTrace()
                popUpMsg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time."
                    )
                )
            }
        }

        viewModelv1.vahanOtpVerResultError.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE
            if (it.equals("ERROR", true)) {
                popUpMsg(
                    langSession.getPrefsData(
                        LanguageConstants.LABEL_LOG_UNBL_VERI_OTP,
                        "Unable to Verify the OTP, Please try after some time."
                    )
                )
            } else {
                popUpMsg(it)
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        )[EchallanViewModel::class.java]
        viewModelAddMob = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitServiceAddMob))
        )[VahanProViewModle::class.java]
        viewModelv1 =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(proservice))
            )[VahanProViewModle::class.java]
        binding.topHolder.mvvmBack.setOnClickListener { onBackPressed() }

        if (!DashUtils.is_Null(name)) {
            binding.titleTv.text = langSession.getPrefsData(
                LanguageConstants.View_Payment_Receipt,
                name
            )

        } else {
            binding.titleTv.text = langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_PRINT_RECEIPT,
                getString(R.string.print_receipt)
            )

        }
        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.numberEt.keyListener = DigitsKeyListener.getInstance(digit)
        binding.numberEt.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        binding.challanListRv.isNestedScrollingEnabled = false

        getDisposeSearchChallan()

        if (inputValue.isNotEmpty()) {
            binding.numberEt.setText(inputValue)
            when (inputType) {
                EchallanConstant.CHALLAN -> {
                    binding.numberEt.hint = getString(R.string.enter_challan_notice_no)
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(30))
                    binding.totalChallanCountTv.visibility = View.GONE
                }

                EchallanConstant.RC -> {
                    binding.numberEt.hint = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_ENTER_VEHICLE_NO,
                        getString(R.string.enter_vehicle_number)
                    )
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(10))
                    binding.numberEt.inputType = InputType.TYPE_NULL
                    binding.totalChallanCountTv.visibility = View.VISIBLE
                }

                else -> {
                    binding.numberEt.hint = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_ENTER_DL_NO,
                        getString(R.string.enter_dl_number)
                    )
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(16))
                    binding.totalChallanCountTv.visibility = View.VISIBLE
                }
            }
        }
        binding.challanListRv.layoutManager = LinearLayoutManager(this)
        adapter = SearchReceiptPrintAdapter(
            this,
            arrayListOf(),
            0,
            name,
            langSession,
            this@SearchPrintReceiptListActivity
        )

        binding.challanListRv.adapter = adapter

        binding.searchTv.setOnClickListener {
            val searchEtValue = binding.numberEt.text.toString().trim()
            if (!validateData()) {
                if (inputType == EchallanConstant.RC) {
                    onBackPressed()
                } else {
                    inputValue = searchEtValue
                    disposeChallanList.clear()
                    callApi()
                }
            } else {
                when (inputType) {
                    EchallanConstant.CHALLAN -> {
                        binding.numberEt.error = langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_CHALLAN_NO,
                            getString(R.string.please_enter_challan_no)
                        )
                        binding.numberEt.requestFocus()
                    }

                    EchallanConstant.RC -> {
                        binding.numberEt.error = langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_VEHICLE_NO,
                            getString(R.string.please_enter_vehicle_no)
                        )
                        //binding.numberEt.error = getString(R.string.please_enter_vehicle_no)
                        binding.numberEt.requestFocus()
                    }

                    else -> {
                        binding.numberEt.error = langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_VALID_DL_NO,
                            getString(R.string.please_enter_valid_dl_number)
                        )
                        //binding.numberEt.error = getString(R.string.please_enter_valid_dl_number)
                        binding.numberEt.requestFocus()
                    }
                }
                return@setOnClickListener
            }
        }


        binding.numberEt.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val searchEtValue = binding.numberEt.text.toString().trim()
                if (!validateData()) {
                    if (inputType == EchallanConstant.RC) {
                        onBackPressed()
                    } else {
                        inputValue = searchEtValue
                        disposeChallanList.clear()
                        callApi()
                    }
                } else {
                    when (inputType) {
                        EchallanConstant.CHALLAN -> {
                            binding.numberEt.error = langSession.getPrefsData(
                                EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_CHALLAN_NO,
                                getString(R.string.please_enter_challan_no)
                            )
                            //binding.numberEt.error = getString(R.string.please_enter_challan_no)
                            binding.numberEt.requestFocus()
                        }

                        EchallanConstant.RC -> {
                            binding.numberEt.error = langSession.getPrefsData(
                                EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_VEHICLE_NO,
                                getString(R.string.please_enter_vehicle_no)
                            )
                            //binding.numberEt.error = getString(R.string.please_enter_vehicle_no)
                            binding.numberEt.requestFocus()
                        }

                        else -> {
                            binding.numberEt.error = langSession.getPrefsData(
                                EchallanLanguageConstants.LABEL_CHALLAN_VALID_DL_NO,
                                getString(R.string.please_enter_valid_dl_number)
                            )
                            //binding.numberEt.error = getString(R.string.please_enter_valid_dl_number)
                            binding.numberEt.requestFocus()
                        }
                    }

                    return@setOnEditorActionListener true
                }
                return@setOnEditorActionListener true
            }
            false
        }

        binding.numberEt.addTextChangedListener(inputTextWatcher)
    }

    private fun getDisposeSearchChallan() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getChallanListForAll(
                this@SearchPrintReceiptListActivity,
                inputType,
                inputValue,
                1,
                engineNo, chassisNo
            )
        } catch (e: Exception) {
            e.printStackTrace()
            if (binding.progressBar.isVisible) {
                binding.progressBar.visibility = View.GONE
            }
            checkAllListSize()
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    private fun checkAllListSize() {
        if (disposeChallanList.size == 0) {
            binding.noChallanFoundTv.visibility = View.VISIBLE
            binding.challanListRv.visibility = View.GONE
            binding.totalChallanCountTv.visibility = View.GONE
        } else {
            binding.noChallanFoundTv.visibility = View.GONE
            binding.challanListRv.visibility = View.VISIBLE
            binding.totalChallanCountTv.visibility = View.VISIBLE
        }
    }

    private fun validateData(): Boolean {
        var firstTwoDigit = ""
        val inputValue: String = binding.numberEt.text.toString().trim()
        val charValue = inputValue.toCharArray()
        if (inputValue.isNotEmpty() && inputValue.length > 2) {
            firstTwoDigit = binding.numberEt.text.toString().trim().substring(0, 2)
        }

        if (inputType == EchallanConstant.CHALLAN) {
            if (inputValue.isEmpty()) {
                /*binding.inputEt.error = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_CHALLAN_NO,
                    getString(R.string.please_enter_challan_no)
                )*/
                binding.numberEt.error = getString(R.string.please_enter_challan_notice_no)
                binding.numberEt.requestFocus()
                return true
            } else {
                val inputChallanNumber = inputValue.toIntOrNull()
                if (inputChallanNumber !== null) {
                    if (inputChallanNumber < 5) {
                        binding.numberEt.error = getString(R.string.enter_min_notice_no)
                        binding.numberEt.requestFocus()
                        return true
                    }
                } else {
                    if (!isLetters(firstTwoDigit)) {
                        binding.numberEt.error = langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_ENTER_FIRST_TWO_CHAR_AS_STATE,
                            getString(R.string.please_enter_correct_challan_no)
                        )
                        binding.numberEt.requestFocus()
                        return true
                    } else if (inputValue.length < 12) {
                        binding.numberEt.error = langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_MIN_LENGTH_VALIDATION,
                            getString(R.string.min_length_challan_no)
                        )
                        binding.numberEt.requestFocus()
                        return true
                    } else if (inputValue.length > 30) {
                        binding.numberEt.error = langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_MAX_LENGTH_VALIDATION,
                            getString(R.string.max_length_challan_no)
                        )
                        binding.numberEt.requestFocus()
                        return true
                    }
                }
            }
        } else if (inputType == EchallanConstant.RC) {
            if (inputValue.isEmpty()) {
                binding.numberEt.error = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_VEHICLE_NO,
                    getString(R.string.please_enter_vehicle_no)
                )
                binding.numberEt.requestFocus()
                return true
            } else if (charValue.size in 0..6) {
                binding.numberEt.error = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_MIN_CHAR_VEHICLE_NO,
                    getString(R.string.rc_min_valid)
                )
                binding.numberEt.requestFocus()
                return true
            } else if (inputValue.length > 10) {
                binding.numberEt.error = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_RC_VALIDATION,
                    getString(R.string.rc_text)
                )
                binding.numberEt.requestFocus()
                return true
            } else if (!inputValue.matches(Regex("[a-zA-Z0-9]*"))) {
                binding.numberEt.error = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_INVALID_VEHICLE_NO,
                    getString(R.string.invalid_rc_no)
                )
                binding.numberEt.requestFocus()
                return true
            }
        } else if (inputType == EchallanConstant.DL) {
            when {
                inputValue.isEmpty() -> {
                    binding.numberEt.error = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_VALID_DL_NO,
                        getString(R.string.please_enter_valid_dl_number)
                    )
                    binding.numberEt.requestFocus()
                    return true
                }

                inputValue.length < 10 -> {
                    binding.numberEt.error = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_MIN_CHAR_DL_VALIDATION,
                        "Please enter minimum 10 characters of DL number"
                    )
                    binding.numberEt.requestFocus()
                    return true
                }
            }
        }

        return false
    }

    fun isLetters(string: String): Boolean {
        for (c in string) {
            if (c !in 'A'..'Z' && c !in 'a'..'z') {
                return false
            }
        }
        return true
    }

    private val inputTextWatcher: TextWatcher = object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

        }

        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            if (s?.isNotEmpty() == true) {
                binding.numberEt.error = null
            }
        }

        override fun afterTextChanged(s: Editable?) {

        }

    }

    @SuppressLint("NotifyDataSetChanged")
    private fun retrieveList(searchList: List<ChallanListResultModal>) {
        adapter.apply {
            addList(searchList)
            notifyDataSetChanged()
        }
    }

    private fun isNetworkConnected(): Boolean {
        val connectivityManager =
            getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val activeNetwork = connectivityManager.activeNetwork
        val networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
        return networkCapabilities != null &&
                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    private fun callApi() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (isNetworkConnected()) {
                getDisposeSearchChallan()
            } else {
                validate(
                    this,
                    langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                        getString(R.string.service_unavable_please_try)
                    )
                )
            }
        } else {
            getDisposeSearchChallan()
        }
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)

        ok_button.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_OK_DIALOG_TEXT,
            getString(R.string.ok_txt)
        )
        val titleTv: TextView = d.findViewById(R.id.tv_title)
        titleTv.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_DIALOG_MPARIVAHAN,
            getString(R.string.app_name)
        )
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    fun callChallanPdfAPI(challanNo: String, otp: String, otpId: String) {
        try {
            selectedChallanNo = challanNo
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getChallanPdfData(
                this@SearchPrintReceiptListActivity,
                challanNo, otp, otpId, challanStateCdValue, rcNo, "62", chassisNo
            )
        } catch (e: Exception) {
            e.printStackTrace()
            binding.progressBar.visibility = View.GONE
        }
    }

    @SuppressLint("SetTextI18n")
    fun validate_otp(context: Context, mobile_no: String) {
        val d = Dialog(context)
        d.setContentView(R.layout.validateotp_echallan)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))


        val ok_button: ImageView = d.findViewById(R.id.pop_up_close)
        val resendOtp: TextView = d.findViewById(R.id.resendOtp)
        val shownPin: ImageView = d.findViewById(R.id.showmpin)
        val submitOtp: TextView = d.findViewById(R.id.submitOtp)
        val enterOtp: EditText = d.findViewById(R.id.enterOtp)
        val time_text: TextView = d.findViewById(R.id.time_text)
        val txt_reset: TextView = d.findViewById(R.id.txt_reset)
        val disPlay_mobile: TextView = d.findViewById(R.id.disPlay_mobile)

        val disPlay: TextView = d.findViewById(R.id.disPlay)
        val enter_otp_txt: TextView = d.findViewById(R.id.enter_otp_txt)
        val update_mob: TextView = d.findViewById(R.id.update_mob)
        val note_text: TextView = d.findViewById(R.id.note_text)
        update_mob.text = langSession.getPrefsData(
            LanguageConstants.update_Mobile_No,
            context.getString(R.string.update2)
        )
        note_text.text = langSession.getPrefsData(
            LanguageConstants.mobile_number_is_added,
            context.getString(R.string.mobile_correct_added)
        )

        disPlay.text = langSession.getPrefsData(
            LanguageConstants.OTP_VERIFICATION,
            getString(R.string.otp_verification)
        )
        submitOtp.text =
            langSession.getPrefsData(LanguageConstants.VAHAN_BTN_SUBMIT, getString(R.string.submit))
        txt_reset.text =
            langSession.getPrefsData(LanguageConstants.BTN_RESET, getString(R.string.reset))
        resendOtp.text =
            langSession.getPrefsData(
                LanguageConstants.LABEL_RESEND_OTP,
                getString(R.string.resend_otp)
            )
        enterOtp.hint =
            langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                getString(R.string.enter_otp)
            )
        enter_otp_txt.text =
            langSession.getPrefsData(
                LanguageConstants.EDIT_ENTER_OTP,
                getString(R.string.enter_otp)
            )
        try {

            if (mobile_no.length == 10) {
                //disPlay_mobile.setText("OTP has been sent to your Mobile\n+91 - XXXXXX" + mobile_no.substring(6, 10))
                disPlay_mobile.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_OTP_MSG,
                    getString(R.string.echallan_otp_msg)
                ) + " " + MultiServiceConstants.n_XX + mobile_no.substring(6, 10)
            } else {
                //disPlay_mobile.text = "OTP has been sent to your Mobile"
                disPlay_mobile.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_OTP_MSG,
                    getString(R.string.echallan_otp_msg)
                )
            }

        } catch (e: Exception) {
            //disPlay_mobile.text = "OTP has been sent to your Mobile"
            disPlay_mobile.text = langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_ECHALLAN_OTP_MSG,
                getString(R.string.echallan_otp_msg)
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

            viewModel.getOtpResend(this@SearchPrintReceiptListActivity, recordId)

            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    //time_text.text = "Time Remaining : " + millisUntilFinished / 1000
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

                    //Toast.makeText(this, "Please enter the OTP", Toast.LENGTH_SHORT).show()
                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP, getString(R.string.pls_enter_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (enterOtp.text!!.length < 6) {
                    //Toast.makeText(this, "Please enter the valid OTP", Toast.LENGTH_SHORT).show()
                    Toast.makeText(
                        this,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_VAL_OTP,
                            getString(R.string.pls_enter_valid_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    d.dismiss()
                    callChallanPdfAPI(challanNo, enterOtp.text.toString(), recordId)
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
        update_mob.setOnClickListener {
            d.dismiss()
            val intent = Intent(context, VahanUpdateMobiActivity::class.java)
            context.startActivity(intent)
        }
        d.show()
    }

    private fun popUpMsg(message: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.setCanceledOnTouchOutside(false)
        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        txt_dialog.text = message

        val tv_title: TextView = d.findViewById(R.id.tv_title)

        tv_title.text = langSession.getPrefsData(
            LanguageConstants.NEXTPARIVAHAN,
            MultiServiceConstants.NextGen_Par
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

    @SuppressLint("HardwareIds")
    fun fetchMobileNo(vehicleNo: String, challanNoValue: String, challanStateCd: String) {
        try {
            challanNo = challanNoValue
            val stateCodeValue = vehicleNo.trim().substring(0, 2)
            rcNo = vehicleNo
            challanStateCdValue = challanStateCd
            binding.progressBar.visibility = View.VISIBLE
            if (stateCodeValue.equals("AP", true)) {
                callChallanPdfAPI(challanNoValue, "", "")
            } else {
                if (Utility.isNotNullEmpty(inputType) && inputType != EchallanConstant.RC) {
                    popUpForEnterChassisNo()
                } else {
                    val purCd = ArrayList<String>()
                    purCd.add("62")
                    val mId =
                        Settings.Secure.getString(
                            this.contentResolver,
                            Settings.Secure.ANDROID_ID
                        )
                    val generateOtp = GenerateUserVerify(
                        " ",
                        "",
                        chassisNo,
                        mId,
                        "No",
                        " ",
                        "", "",
                        " ",
                        true,
                        purCd,
                        vehicleNo,
                        challanStateCdValue,
                        sessionManager.getCitizenToken(),
                        "",
                        sessionManager.getID()
                    )
                    binding.progressBar.visibility = View.VISIBLE
                    viewModelv1.vahanUserVerifyRequest(this, generateOtp)
                }

            }
        } catch (e: Exception) {
            e.printStackTrace()
            if (binding.progressBar.isVisible) {
                binding.progressBar.visibility = View.GONE
            }
        }

    }

    /*
    PopUp for entering chassis no
     */
    @SuppressLint("SetTextI18n", "HardwareIds")
    fun popUpForEnterChassisNo() {
        val d = Dialog(this@SearchPrintReceiptListActivity)
        d.setContentView(R.layout.dialog_enter_chassis_no_new)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        d.window!!.setLayout(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        val chassisNoTv: TextView = d.findViewById(R.id.tv_chassi_no)
        val enteredChassisNo: EditText = d.findViewById(R.id.chassis_no_et)
        val proceedBtn: TextView = d.findViewById(R.id.proceedBtn)
        val closeBtn: TextView = d.findViewById(R.id.closeBtn)

        proceedBtn.setOnClickListener {
            if (enteredChassisNo.text.toString().length < 5) {
                Toast.makeText(
                    applicationContext,

                    langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_VALID_CHASSIS_NO,
                        "Please enter the valid last 5 digit of chassis no."
                    ),
                    Toast.LENGTH_LONG
                ).show()
            } else {
                d.dismiss()
                chassisNo = enteredChassisNo.text.toString()
                val purCd = ArrayList<String>()
                purCd.add("62")
                val mId =
                    Settings.Secure.getString(this.contentResolver, Settings.Secure.ANDROID_ID)
                val generateOtp = GenerateUserVerify(
                    " ",
                    "",
                    enteredChassisNo.text.toString(),
                    mId,
                    "No",
                    " ",
                    "", "",
                    " ",
                    true,
                    purCd,
                    rcNo,
                    challanStateCdValue,
                    sessionManager.getCitizenToken(),
                    "",
                    sessionManager.getID()
                )
                binding.progressBar.visibility = View.VISIBLE
                viewModelv1.vahanUserVerifyRequest(this, generateOtp)
            }
        }

        closeBtn.setOnClickListener {
            d.dismiss()
        }

        d.show()
    }

    /*
    Validate OTP popup for new generate OTP
     */
    @SuppressLint("SetTextI18n", "HardwareIds")
    fun validateOtpForVehicleNo(context: Context, developermess: String) {
        d?.setContentView(R.layout.validateotp)
        d?.setCanceledOnTouchOutside(false)
        d?.setCancelable(false)
        d?.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val ok_button: ImageView = d?.findViewById(R.id.pop_up_close)!!
        val resendOtp: TextView = d?.findViewById(R.id.resendOtp)!!
        val shownPin: ImageView = d?.findViewById(R.id.showmpin)!!
        val submitOtp: TextView = d?.findViewById(R.id.submitOtp)!!
        val enterOtp: EditText = d?.findViewById(R.id.enterOtp)!!
        val time_text: TextView = d?.findViewById(R.id.time_text)!!
        val txt_reset: TextView = d?.findViewById(R.id.txt_reset)!!
        val disPlay_mobile: TextView = d?.findViewById(R.id.disPlay_mobile)!!
        val enter_otp_txt: TextView = d?.findViewById(R.id.enter_otp_txt)!!
        val disPlay: TextView = d?.findViewById(R.id.disPlay)!!
        val otpdisplay: TextView = d?.findViewById(R.id.otpdisplay)!!
        if (Contstant.Nexgendebug) {
            Log.e("OTP:", developermess)
            otpdisplay.text = developermess
        }
        val langSession = LanguageKeySession(context)
        enter_otp_txt.text = langSession.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            context.getString(R.string.enter_otp)
        )
        disPlay.text = langSession.getPrefsData(
            LanguageConstants.OTP_VERIFICATION,
            context.getString(R.string.otp_verification)
        )
        submitOtp.text = langSession.getPrefsData(
            LanguageConstants.VAHAN_BTN_SUBMIT,
            context.getString(R.string.submit)
        )
        txt_reset.text =
            langSession.getPrefsData(LanguageConstants.BTN_RESET, context.getString(R.string.reset))
        resendOtp.text = langSession.getPrefsData(
            LanguageConstants.LABEL_RESEND_OTP,
            context.getString(R.string.resend_otp)
        )
        enterOtp.hint = langSession.getPrefsData(
            LanguageConstants.EDIT_ENTER_OTP,
            context.getString(R.string.enter_otp)
        )

        // disPlay_mobile.text = "OTP has been sent to your mobile \n+91 $mobile_Sec"
        disPlay_mobile.text =
            langSession.getPrefsData(
                LanguageConstants.label_otp_sent_to_mobile,
                context.getString(R.string.otp_sent)
            )



        object : CountDownTimer(30000, 1000) {
            @SuppressLint("SetTextI18n")
            override fun onTick(millisUntilFinished: Long) {

                time_text.text = langSession.getPrefsData(
                    LanguageConstants.TIME_REMAIN,
                    context.getString(R.string.time_remaining)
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

            if (enterOtp.transformationMethod
                    .equals(PasswordTransformationMethod.getInstance())
            ) {
                shownPin.setImageResource(R.drawable.pass_visible)
                enterOtp.transformationMethod = HideReturnsTransformationMethod.getInstance()
            } else {
                shownPin.setImageResource(R.drawable.mvvm_visibility)
                enterOtp.transformationMethod = PasswordTransformationMethod.getInstance()

            }
        }



        resendOtp.setOnClickListener {
            object : CountDownTimer(30000, 1000) {
                override fun onTick(millisUntilFinished: Long) {

                    time_text.text = langSession.getPrefsData(
                        LanguageConstants.TIME_REMAIN,
                        context.getString(R.string.time_remaining)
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

            binding.progressBar.visibility = View.VISIBLE
            val purList = ArrayList<String>()
            purList.clear()
            purList.add("62")
            val mId = Settings.Secure.getString(this.contentResolver, Settings.Secure.ANDROID_ID)
            val generateOtp = GenerateUserVerify(
                " ",
                "",
                chassisNo,
                mId,
                "No",
                " ",
                "",
                "",
                " ",
                true,
                purList,
                rcNo,
                challanStateCdValue,
                sessionManager.getCitizenToken(),
                "",
                sessionManager.getID()
            )
            viewModelv1.vahanResendOtp(this, generateOtp)
        }



        submitOtp.setOnClickListener {
            val otp = enterOtp.text.toString()
            when {
                otp.isEmpty() -> {

                    Toast.makeText(
                        context,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_OTP,
                            context.getString(R.string.pls_enter_otp)
                        ),
                        Toast.LENGTH_SHORT
                    ).show()
                }

                otp.length < 4 -> {
                    Toast.makeText(
                        context,
                        langSession.getPrefsData(
                            LanguageConstants.LABEL_LOG_ENTR_VAL_OTP, "Please enter the valid OTP"
                        ),
                        Toast.LENGTH_SHORT
                    ).show()

                }

                else -> {
                    binding.progressBar.visibility = View.VISIBLE
                    val session = UserSessionManager(this)
                    viewModelv1.vahanVerifyOtp(
                        this,
                        "",
                        rcNo,
                        challanStateCdValue,
                        "M",
                        "62",
                        otp,
                        "",
                        session.getID(),
                        chassisNo
                    )
                }
            }

        }

        txt_reset.setOnClickListener {
            enterOtp.setText("")
        }

        ok_button.setOnClickListener {
            d?.dismiss()
        }
        d?.show()
    }
}