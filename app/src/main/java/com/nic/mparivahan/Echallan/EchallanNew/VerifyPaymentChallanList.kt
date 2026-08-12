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
import android.text.Editable
import android.text.InputFilter
import android.text.InputType
import android.text.TextWatcher
import android.text.method.DigitsKeyListener
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.EchallanNew.Adapter.VerifyPaymentChallanAdapter
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageChange.Companion.verifyPaymentChallanList
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.Model.ChallanListResultModal
import com.nic.mparivahan.Echallan.EchallanNew.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanRepository
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewFactory
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityVerifyPaymentChallanListBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class VerifyPaymentChallanList : AppCompatActivity() {

    private lateinit var adapter: VerifyPaymentChallanAdapter
    lateinit var langSession: LanguageKeySession
    var inputValue: String = ""
    var inputType: String = ""
    var engineNo: String = ""
    var chassisNo: String = ""

    //Variable declaration
    var pendingsearchList: ArrayList<ChallanListResultModal> = ArrayList()

    //var filteredList: ArrayList<SearchChallanResultModel> = ArrayList()
    var tabClicked: Int = 1
    var pendingTotalChallan: Int = 0
    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"

    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel

    private lateinit var binding: ActivityVerifyPaymentChallanListBinding
    //lateinit var session: LanguageKeySession

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVerifyPaymentChallanListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@VerifyPaymentChallanList)

        verifyPaymentChallanList(this, binding)

        inputValue = intent.getStringExtra(EchallanConstant.INPUT_VALUE)!!
        inputType = intent.getStringExtra(EchallanConstant.INPUT_TYPE)!!
        if (Utility.isNotNullEmpty(inputType) && inputType.equals("RC", true)) {
            if (intent.hasExtra(EchallanConstant.INPUT_ENGINE_NO))
                engineNo = intent.getStringExtra(EchallanConstant.INPUT_ENGINE_NO)!!

            if (intent.hasExtra(EchallanConstant.INPUT_CHASSIS_NO))
                chassisNo = intent.getStringExtra(EchallanConstant.INPUT_CHASSIS_NO)!!
        }
        retrofitService = SearchChallanService.getInstanceForEchallan(this)

        initUI()
        callApi()

        viewModel.allChallanListSuccessModal.observe(this) {
            try {
                if (it!!.statusCode == "MPR001") {
                    //pendingsearchList = it.result

                    val challanList = it.result
                    for (i in challanList.indices) {
                        if (challanList[i].status.equals("Pending", true)) {
                            pendingsearchList.add(challanList[i])
                        }
                    }

                    /*if (filteredList.size > 0) {
                        for (i in filteredList.indices) {
                            if (filteredList[i].paymentEligible == 0) {
                                pendingsearchList.add(filteredList[i])
                            }
                        }

                    }*/
                    pendingTotalChallan = pendingsearchList.size
                    retrieveList(pendingsearchList)

                    checkAllListSize()

                    if (tabClicked == 1) {
                        when {
                            pendingsearchList.size > 1 -> {
                                binding.totalChallanCountTv.text =
                                    langSession.getPrefsData(
                                        EchallanLanguageConstants.LABEL_CHALLAN_TOTALS,
                                        getString(R.string.total_challans)
                                    ) + " " + pendingsearchList.size
                            }

                            pendingsearchList.size == 0 -> {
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
                                    ) + " " + pendingsearchList.size
                            }
                        }

                    }
                    if (binding.progressBar.isVisible) {
                        binding.progressBar.visibility = View.GONE
                    }
                } else if (it.statusCode == "MPR002" || it.statusCode == "MPR006") {
                    if (binding.progressBar.isVisible) {
                        binding.progressBar.visibility = View.GONE
                    }
                    pendingsearchList.clear()
                    checkAllListSize()
                    validate(this, it.statusDesc)
                } else {
                    if (binding.progressBar.isVisible)
                        binding.progressBar.visibility = View.GONE
                    pendingsearchList.clear()
                    checkAllListSize()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE
                pendingsearchList.clear()
                checkAllListSize()
            }
        }

        viewModel.allChallanListErrorModal.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE
            pendingsearchList.clear()
            checkAllListSize()
        }

    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }


    private fun getPendingSearchChallan() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getChallanListForAll(
                this@VerifyPaymentChallanList,
                inputType,
                inputValue,
                1,
                engineNo,
                chassisNo
            )
        } catch (e: Exception) {
            e.printStackTrace()
            if (binding.progressBar.isVisible) {
                binding.progressBar.visibility = View.GONE
            }
            pendingsearchList.clear()
            checkAllListSize()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        )[EchallanViewModel::class.java]

        binding.numberEt.keyListener = DigitsKeyListener.getInstance(digit)
        binding.numberEt.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        binding.challanListRv.isNestedScrollingEnabled = false

        binding.titleTv.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_VERIFY_PAYMENT_STATUS,
            "Verify Payment Status"
        )
        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        if (inputType.isNotEmpty()) {
            when (inputType) {
                EchallanConstant.CHALLAN -> {
                    /*binding.numberEt.hint = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_ENTER_CHALLAN_NO,
                        getString(R.string.enter_challan_no)
                    )*/
                    binding.numberEt.hint = getString(R.string.enter_challan_notice_no)
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(30))
                    binding.totalChallanCountTv.visibility = View.GONE
                }

                EchallanConstant.RC -> {
                    binding.numberEt.hint = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_ENTER_VEHICLE_NO,
                        getString(R.string.enter_vehicle_number)
                    )
                    ////binding.numberEt.hint = session.getPrefsData(LanguageKey.edit_enter_rc_no,"Enter Vehicle No.")
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(10))
                    binding.numberEt.inputType = InputType.TYPE_NULL
                    binding.totalChallanCountTv.visibility = View.VISIBLE
                }

                else -> {
                    binding.numberEt.hint = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_ENTER_DL_NO,
                        getString(R.string.enter_dl_number)
                    )
                    ////binding.numberEt.hint = session.getPrefsData(LanguageKey.edit_enter_dl_no,"Enter Driving Licence Number")
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(16))
                    binding.totalChallanCountTv.visibility = View.VISIBLE
                }
            }
        }

        if (inputValue.isNotEmpty()) {
            binding.numberEt.setText(inputValue)
        }

        binding.challanListRv.layoutManager = LinearLayoutManager(this)
        adapter =
            VerifyPaymentChallanAdapter(
                this@VerifyPaymentChallanList,
                arrayListOf(),
                0,
                inputType,
                langSession, chassisNo
            )

        binding.challanListRv.adapter = adapter

        binding.topHolder.mvvmBack.setOnClickListener { onBackPressed() }


        binding.searchTv.setOnClickListener {
            val searchEtValue = binding.numberEt.text.toString().trim()
            if (!validateData()) {
                if (inputType == EchallanConstant.RC) {
                    onBackPressed()
                } else {
                    inputValue = searchEtValue
                    pendingsearchList.clear()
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
                        binding.numberEt.requestFocus()
                    }

                    else -> {
                        binding.numberEt.error = langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_VALID_DL_NO,
                            getString(R.string.please_enter_valid_dl_number)
                        )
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
                        pendingsearchList.clear()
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
                            binding.numberEt.requestFocus()
                        }

                        else -> {
                            binding.numberEt.error = langSession.getPrefsData(
                                EchallanLanguageConstants.LABEL_CHALLAN_VALID_DL_NO,
                                getString(R.string.please_enter_valid_dl_number)
                            )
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
                getPendingSearchChallan()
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
            getPendingSearchChallan()
        }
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
            /*when {
                inputValue.isEmpty() -> {
                    binding.numberEt.error = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_CHALLAN_NO,
                        getString(R.string.please_enter_challan_no)
                    )
                    binding.numberEt.requestFocus()
                    return true
                }

                !isLetters(firstTwoDigit) -> {
                    binding.numberEt.error = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_ENTER_FIRST_TWO_CHAR_AS_STATE,
                        getString(R.string.please_enter_correct_challan_no)
                    )
                    binding.numberEt.requestFocus()
                    return true
                }

                inputValue.length < 12 -> {
                    binding.numberEt.error = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_MIN_LENGTH_VALIDATION,
                        getString(R.string.min_length_challan_no)
                    )
                    binding.numberEt.requestFocus()
                    return true
                }

                inputValue.length > 30 -> {
                    binding.numberEt.error = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_MAX_LENGTH_VALIDATION,
                        getString(R.string.max_length_challan_no)
                    )
                    binding.numberEt.requestFocus()
                    return true
                }
            }*/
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
                //inputEt.error = getString(R.string.rc_text)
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

    private fun checkAllListSize() {
        if (pendingsearchList.size == 0) {
            binding.noChallanFoundTv.visibility = View.VISIBLE
            binding.challanListRv.visibility = View.GONE
            binding.totalChallanCountTv.visibility = View.GONE
        } else {
            binding.noChallanFoundTv.visibility = View.GONE
            binding.challanListRv.visibility = View.VISIBLE
            binding.totalChallanCountTv.visibility = View.VISIBLE
        }
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_OK_DIALOG_TEXT,
            getString(R.string.ok_txt)
        )
        val titleTv = d.findViewById(R.id.tv_title) as TextView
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
}