package com.nic.mparivahan.Echallan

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
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Adapter.NewChallanSearchAdapter
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageChange.Companion.paymentSearchChallan
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Echallan.Model.ChallanListResultModal
import com.nic.mparivahan.Echallan.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.Repository.EchallanRepository
import com.nic.mparivahan.Echallan.Repository.EchallanViewFactory
import com.nic.mparivahan.Echallan.Repository.EchallanViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivitySearchChallanListBinding

class PaymentSearchChallanList : AppCompatActivity() {

    private lateinit var adapter: NewChallanSearchAdapter
    private lateinit var nexGenHolder: RelativeLayout

    var inputValue: String = ""
    var inputType: String = ""
    var engineNo: String = ""
    var chassisNo: String = ""

    //Variable declaration

    var pendingsearchList: ArrayList<ChallanListResultModal> = ArrayList()
    var disposeChallanList: ArrayList<ChallanListResultModal> = ArrayList()
    var challanList: ArrayList<ChallanListResultModal> = ArrayList()
    var tabClicked: Int = 1
    var allTotalChallan: Int = 0
    var pendingTotalChallan: Int = 0
    var disposeTotalChallan: Int = 0
    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"

    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel

    private lateinit var binding: ActivitySearchChallanListBinding

    lateinit var langSession: LanguageKeySession
    private var serviceCode: String = ""

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchChallanListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        paymentSearchChallan(this, binding)
        langSession = LanguageKeySession(this@PaymentSearchChallanList)
        inputValue = intent.getStringExtra(EchallanConstant.INPUT_VALUE)!!
        inputType = intent.getStringExtra(EchallanConstant.INPUT_TYPE)!!
        if (intent.hasExtra(EchallanConstant.INPUT_ENGINE_NO)) {
            engineNo = intent.getStringExtra(EchallanConstant.INPUT_ENGINE_NO)!!
        }
        if (intent.hasExtra(EchallanConstant.INPUT_CHASSIS_NO)) {
            chassisNo = intent.getStringExtra(EchallanConstant.INPUT_CHASSIS_NO)!!
        }
        if (intent.hasExtra(EchallanConstant.SERVICE_CODE)) {
            serviceCode = intent.getStringExtra(EchallanConstant.SERVICE_CODE)!!
        }
        retrofitService = SearchChallanService.getInstanceForEchallan(this)
        binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_SEARCH,
            "Challan Details"
        )

        initUI()
        callApi()

        viewModel.allChallanListSuccessModal.observe(this){
            try {
                when (it.status) {
                    200 -> {
                        //allTotalChallan = it!!.totalChallan
                        challanList = it.result

                        for (i in challanList.indices) {
                            if (challanList[i].status.equals("Pending", true)) {
                                pendingsearchList.add(challanList[i])
                            }
                            /*else if (challanList[i].status.equals("Disposed", true)) {
                                disposeChallanList.add(challanList[i])
                            }*/
                        }

                        //allTotalChallan = challanList.size

                        if (pendingsearchList.size > 0) {
                            pendingTotalChallan = pendingsearchList.size
                        }

                        /*if (disposeChallanList.size > 0) {
                            disposeTotalChallan = disposeChallanList.size
                        }*/

                        if (tabClicked == 1) {
                            checkAllListSize()
                            retrieveList(pendingsearchList)
                        }

                        if (binding.progressBar.isVisible) {
                            binding.progressBar.visibility = View.GONE
                        }
                    }
                    404 -> {
                        if (binding.progressBar.isVisible) {
                            binding.progressBar.visibility = View.GONE
                        }
                        challanList.clear()
                        if (tabClicked == 1) {
                            checkAllListSize()
                            validate(this, it.message)
                        }
                    }
                    else -> {
                        if (binding.progressBar.isVisible) {
                            binding.progressBar.visibility = View.GONE
                        }
                        challanList.clear()
                        if (tabClicked == 1) {
                            checkAllListSize()
                            validate(this, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE, getString(R.string.service_unavable_please_try)))
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()

                if (binding.progressBar.isVisible) {
                    binding.progressBar.visibility = View.GONE
                }
                challanList.clear()
                if (tabClicked == 1) {
                    checkAllListSize()
                    validate(this, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE, getString(R.string.service_unavable_please_try)))
                }

            }
        }

        viewModel.allChallanListErrorModal.observe(this) {
            if (binding.progressBar.isVisible) {
                binding.progressBar.visibility = View.GONE
            }
            challanList.clear()
            disposeChallanList.clear()
            pendingsearchList.clear()
            checkAllListSize()
            validate(this, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE, getString(R.string.service_unavable_please_try)))
        }

    }

    private fun getAllSearchChallan() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getChallanListForAll(this@PaymentSearchChallanList, inputType, inputValue, 1, engineNo, chassisNo)
        } catch (e: Exception) {
            e.printStackTrace()
            if (binding.progressBar.isVisible) {
                binding.progressBar.visibility = View.GONE
            }
            if (tabClicked == 0)
                checkAllListSize()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        )[EchallanViewModel::class.java]

        nexGenHolder = findViewById(R.id.nexGenHolder)

        if (inputType.isNotEmpty()) {
            when (inputType) {
                EchallanConstant.CHALLAN -> {
                    /*binding.numberEt.hint = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_ENTER_CHALLAN_NO,
                        getString(R.string.enter_challan_no)
                    )*/
                    binding.numberEt.hint = getString(R.string.enter_challan_notice_no)
                    ///binding.numberEt.hint = session.getPrefsData(LanguageKey.edit_enter_challan_no,"Enter Challan Number")
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(30))
                    binding.tabBarLl.visibility = View.GONE
                    binding.totalChallanCountTv.visibility = View.GONE
                }
                EchallanConstant.RC -> {
                    binding.numberEt.hint = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_ENTER_VEHICLE_NO,
                        getString(R.string.enter_vehicle_number)
                    )
                    ////binding.numberEt.hint = session.getPrefsData(LanguageKey.edit_enter_rc_no,"Enter Vehicle No.")
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(10))
                    binding.tabBarLl.visibility = View.GONE
                    binding.totalChallanCountTv.visibility = View.VISIBLE
                    binding.numberEt.inputType = InputType.TYPE_NULL
                }
                else -> {
                    binding.numberEt.hint = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_ENTER_DL_NO,
                        getString(R.string.enter_dl_number)
                    )
                    ////binding.numberEt.hint = session.getPrefsData(LanguageKey.edit_enter_dl_no,"Enter Driving Licence Number")
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(16))
                    binding.tabBarLl.visibility = View.GONE
                    binding.totalChallanCountTv.visibility = View.VISIBLE
                }
            }
        }

        if (inputValue.isNotEmpty()) {
            binding.numberEt.setText(inputValue)
        }

        binding.challanListRv.layoutManager = LinearLayoutManager(this)
        adapter = NewChallanSearchAdapter(
            this@PaymentSearchChallanList,
            arrayListOf(),
            0,
            inputType, langSession, serviceCode, chassisNo
        )

        binding.challanListRv.adapter = adapter

        binding.topHolder.mvvmBack.setOnClickListener { onBackPressed() }

        binding.allTv.setOnClickListener {
            tabClicked = 0
            binding.allTv.background = ContextCompat.getDrawable(
                this@PaymentSearchChallanList,
                R.drawable.rectangle_bg_15_with_two_corner
            )

            binding.pendingTv.background = ContextCompat.getDrawable(
                this@PaymentSearchChallanList,
                R.drawable.rectanlge_without_corner_unselected
            )
            binding.disposeTv.background = ContextCompat.getDrawable(
                this@PaymentSearchChallanList,
                R.drawable.rectangle_bg_two_corner_right
            )
            binding.allTv.setTextColor(
                ContextCompat.getColor(
                    this@PaymentSearchChallanList,
                    R.color.white
                )
            )
            binding.disposeTv.setTextColor(
                ContextCompat.getColor(
                    this@PaymentSearchChallanList,
                    R.color.dove_grey
                )
            )

            binding.pendingTv.setTextColor(
                ContextCompat.getColor(
                    this@PaymentSearchChallanList,
                    R.color.dove_grey
                )
            )

            when {
                allTotalChallan > 1 -> {
                    binding.totalChallanCountTv.text =
                        langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_TOTALS,
                            getString(R.string.total_challans)
                        ) + " " + allTotalChallan
                }
                allTotalChallan == 0 -> {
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
                        ) + " " + allTotalChallan
                }
            }
            retrieveList(challanList)
            checkAllListSize()
        }

        binding.pendingTv.setOnClickListener {
            tabClicked = 1
            binding.allTv.background = ContextCompat.getDrawable(
                this@PaymentSearchChallanList,
                R.drawable.rectangle_bg_two_corner_left_crystal_white
            )
            binding.pendingTv.background = ContextCompat.getDrawable(
                this@PaymentSearchChallanList,
                R.drawable.rectangle_without_corner_selected
            )
            binding.disposeTv.background = ContextCompat.getDrawable(
                this@PaymentSearchChallanList,
                R.drawable.rectangle_bg_two_corner_right
            )
            binding.pendingTv.setTextColor(
                ContextCompat.getColor(
                    this@PaymentSearchChallanList,
                    R.color.white
                )
            )
            binding.disposeTv.setTextColor(
                ContextCompat.getColor(
                    this@PaymentSearchChallanList,
                    R.color.dove_grey
                )
            )
            binding.allTv.setTextColor(
                ContextCompat.getColor(
                    this@PaymentSearchChallanList,
                    R.color.dove_grey
                )
            )

            when {
                pendingTotalChallan > 1 -> {
                    binding.totalChallanCountTv.text =
                        langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_TOTALS,
                            getString(R.string.total_challans)
                        ) + " " + pendingTotalChallan
                }
                pendingTotalChallan == 0 -> {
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
                        ) + " " + pendingTotalChallan
                }
            }

            retrieveList(pendingsearchList)
            checkAllListSize()
        }

        binding.disposeTv.setOnClickListener {
            tabClicked = 2
            binding.disposeTv.background = ContextCompat.getDrawable(
                this@PaymentSearchChallanList,
                R.drawable.rectangle_bg_15_right_dodger_blue
            )
            binding.allTv.background = ContextCompat.getDrawable(
                this@PaymentSearchChallanList,
                R.drawable.rectangle_bg_two_corner_left_crystal_white
            )
            binding.pendingTv.background = ContextCompat.getDrawable(
                this@PaymentSearchChallanList,
                R.drawable.rectangle_without_corner_left_unselected
            )

            binding.allTv.setTextColor(
                ContextCompat.getColor(
                    this@PaymentSearchChallanList,
                    R.color.dove_grey
                )
            )
            binding.pendingTv.setTextColor(
                ContextCompat.getColor(
                    this@PaymentSearchChallanList,
                    R.color.dove_grey
                )
            )
            binding.disposeTv.setTextColor(
                ContextCompat.getColor(
                    this@PaymentSearchChallanList,
                    R.color.white
                )
            )

            when {
                disposeTotalChallan > 1 -> {
                    binding.totalChallanCountTv.text =
                        langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_TOTALS,
                            getString(R.string.total_challans)
                        ) + " " + disposeTotalChallan
                }
                disposeTotalChallan == 0 -> {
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
                        ) + " " + disposeTotalChallan
                }
            }

            retrieveList(disposeChallanList)
            checkAllListSize()
        }


        binding.searchTv.setOnClickListener {
            val searchEtValue = binding.numberEt.text.toString().trim()

            if (!validateData()) {
                if (inputType == EchallanConstant.RC) {
                    onBackPressed()
                } else {
                    inputValue = searchEtValue
                    disposeChallanList = ArrayList()
                    pendingsearchList = ArrayList()
                    challanList = ArrayList()

                    allTotalChallan = 0
                    pendingTotalChallan = 0
                    disposeTotalChallan = 0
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
                        disposeChallanList.clear()
                        pendingsearchList.clear()
                        challanList.clear()
                        allTotalChallan = 0
                        pendingTotalChallan = 0
                        disposeTotalChallan = 0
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

        nexGenHolder.setOnClickListener {
            openHomeActivity()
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
        val networkCapabilities =
            connectivityManager.getNetworkCapabilities(activeNetwork)
        return networkCapabilities != null &&
                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    @SuppressLint("ObsoleteSdkInt")
    private fun callApi() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (isNetworkConnected()) {
                getAllSearchChallan()
            } else {
                validate(this, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE, getString(R.string.service_unavable_please_try)))
            }
        } else {
            getAllSearchChallan()
        }
    }


    private
    val inputTextWatcher: TextWatcher = object : TextWatcher {
        override fun beforeTextChanged(
            s: CharSequence?,
            start: Int,
            count: Int,
            after: Int
        ) {

        }

        override fun onTextChanged(
            s: CharSequence?,
            start: Int,
            before: Int,
            count: Int
        ) {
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
            } else if (charValue.size in 0..3) {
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

            /*else if (inputValue.length>=4){
                    if (!inputValue.matches(Regex("^[0-9]*$")) && !inputValue.matches(Regex("[a-zA-Z]+"))){
                        inputEt.error = getString(R.string.invalid_rc_no)
                        inputEt.requestFocus()
                        return true
                    }
                }*/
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

    @SuppressLint("SetTextI18n")
    private fun checkAllListSize() {

        if (tabClicked == 1 && pendingsearchList.size > 0) {
            when {
                pendingTotalChallan > 1 -> {
                    binding.totalChallanCountTv.text =
                        langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_TOTALS,
                            getString(R.string.total_challans)
                        ) + " " + pendingTotalChallan
                }
                pendingTotalChallan == 0 -> {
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
                        ) + " " + pendingTotalChallan
                }
            }
            binding.noChallanFoundTv.visibility = View.GONE
            binding.challanListRv.visibility = View.VISIBLE
        }else if (tabClicked == 1 && pendingsearchList.size == 0) {
            binding.totalChallanCountTv.text =
                langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                    getString(R.string.total_challan)
                ) + " 0"
            binding.noChallanFoundTv.visibility = View.VISIBLE
            binding.challanListRv.visibility = View.GONE
        }
        /*if (inputType == EchallanConstant.CHALLAN) {
            if (challanList.size == 0) {
                binding.noChallanFoundTv.visibility = View.VISIBLE
                binding.challanListRv.visibility = View.GONE
                binding.totalChallanCountTv.text =
                    langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                        getString(R.string.total_challan)
                    ) + " 0"
            } else {
                binding.noChallanFoundTv.visibility = View.GONE
                binding.challanListRv.visibility = View.VISIBLE
            }
        } else if (tabClicked == 0 && challanList.size > 0) {
            when {
                allTotalChallan > 1 -> {
                    binding.totalChallanCountTv.text =
                        langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_TOTALS,
                            getString(R.string.total_challans)
                        ) + " " + allTotalChallan
                }
                allTotalChallan == 0 -> {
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
                        ) + " " + allTotalChallan
                }
            }
            binding.noChallanFoundTv.visibility = View.GONE
            binding.challanListRv.visibility = View.VISIBLE
        } else if (tabClicked == 1 && pendingsearchList.size > 0) {
            when {
                pendingTotalChallan > 1 -> {
                    binding.totalChallanCountTv.text =
                        langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_TOTALS,
                            getString(R.string.total_challans)
                        ) + " " + pendingTotalChallan
                }
                pendingTotalChallan == 0 -> {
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
                        ) + " " + pendingTotalChallan
                }
            }
            binding.noChallanFoundTv.visibility = View.GONE
            binding.challanListRv.visibility = View.VISIBLE
        } else if (tabClicked == 2 && disposeChallanList.size > 0) {
            when {
                disposeTotalChallan > 1 -> {
                    binding.totalChallanCountTv.text =
                        langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_TOTALS,
                            getString(R.string.total_challans)
                        ) + " " + disposeTotalChallan
                }
                disposeTotalChallan == 0 -> {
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
                        ) + " " + disposeTotalChallan
                }
            }
            binding.noChallanFoundTv.visibility = View.GONE
            binding.challanListRv.visibility = View.VISIBLE
        } else if (tabClicked == 0 && challanList.size == 0) {
            binding.totalChallanCountTv.text =
                langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                    getString(R.string.total_challan)
                ) + " 0"
            binding.noChallanFoundTv.visibility = View.VISIBLE
            binding.challanListRv.visibility = View.GONE
        } else if (tabClicked == 1 && pendingsearchList.size == 0) {
            binding.totalChallanCountTv.text =
                langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                    getString(R.string.total_challan)
                ) + " 0"
            binding.noChallanFoundTv.visibility = View.VISIBLE
            binding.challanListRv.visibility = View.GONE
        } else if (tabClicked == 2 && disposeChallanList.size == 0) {
            binding.totalChallanCountTv.text =
                langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_TOTAL,
                    getString(R.string.total_challan)
                ) + " 0"
            binding.noChallanFoundTv.visibility = View.VISIBLE
            binding.challanListRv.visibility = View.GONE
        }*/
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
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