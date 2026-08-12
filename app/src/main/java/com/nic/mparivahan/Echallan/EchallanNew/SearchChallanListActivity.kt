package com.nic.mparivahan.Echallan.EchallanNew

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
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
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.core.widget.NestedScrollView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.EchallanNew.Adapter.SearchChallanAdapter
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageChange.Companion.searchChallanStatusList
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.Model.ChallanListResultModal
import com.nic.mparivahan.Echallan.EchallanNew.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanRepository
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewFactory
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.SearchChallanStatusLayoutBinding

class SearchChallanListActivity : AppCompatActivity() {

    private lateinit var adapter: SearchChallanAdapter
    var inputValue: String = ""
    var inputType: String = ""

    var engineNo: String = ""
    var chassisNo: String = ""

    //Variable declaration
    var pendingsearchList: ArrayList<ChallanListResultModal> = ArrayList()
    var disposeChallanList: ArrayList<ChallanListResultModal> = ArrayList()
    var allChallanList: ArrayList<ChallanListResultModal> = ArrayList()
    var tabClicked: Int = 0
    var allTotalChallan: Int = 0
    var pendingTotalChallan: Int = 0
    var disposeTotalChallan: Int = 0
    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"

    //Pagination Process

    var offsetValue: Int = 1
    var totalPageOffsetValue: Int = 1
    var isLoading: Boolean = false

    private lateinit var binding: SearchChallanStatusLayoutBinding

    lateinit var langSession: LanguageKeySession
    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel
    private lateinit var progressDialog: ProgressDialog

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = SearchChallanStatusLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@SearchChallanListActivity)

        searchChallanStatusList(this, binding)

        inputValue = intent.getStringExtra(EchallanConstant.INPUT_VALUE)!!
        inputType = intent.getStringExtra(EchallanConstant.INPUT_TYPE)!!
        if (intent.hasExtra(EchallanConstant.INPUT_ENGINE_NO)) {
            engineNo = intent.getStringExtra(EchallanConstant.INPUT_ENGINE_NO)!!
        }
        if (intent.hasExtra(EchallanConstant.INPUT_CHASSIS_NO)) {
            chassisNo = intent.getStringExtra(EchallanConstant.INPUT_CHASSIS_NO)!!
        }
        retrofitService = SearchChallanService.getInstanceForEchallan(this)

        initUI()
        callApi()

        viewModel.allChallanListSuccessModal.observe(this) {
            try {
                when {
                    it!!.statusCode == "MPR001" -> {
                        allChallanList = it.result
                        allTotalChallan = allChallanList.size
                        if (it.totalChallan > 20)
                            totalPageOffsetValue =
                                it.totalChallan / allChallanList.size

                        for (i in allChallanList.indices) {
                            if (allChallanList[i].status.equals("Pending", true)) {
                                pendingsearchList.add(allChallanList[i])
                            } else if (allChallanList[i].status.equals("Disposed", true) || allChallanList[i].status.equals("Cash", true)) {
                                disposeChallanList.add(allChallanList[i])
                            }
                        }

                        if (pendingsearchList.size > 0) {
                            pendingTotalChallan = pendingsearchList.size
                        }

                        if (disposeChallanList.size > 0) {
                            disposeTotalChallan = disposeChallanList.size
                        }

                        if (tabClicked == 0) {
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
                            if (offsetValue == 1) {
                                retrieveList(allChallanList)
                            } else
                                addMoreList(allChallanList)
                        }

                        isLoading = false
                        if (binding.progressBar.isVisible) {
                            binding.progressBar.visibility = View.GONE
                        }

                        if (tabClicked == 0) {
                            checkAllListSize()
                        }
                    }

                    it.statusCode == "MPR002" || it.statusCode == "MPR006" -> {
                        if (binding.progressBar.isVisible) {
                            binding.progressBar.visibility = View.GONE
                        }
                        allChallanList.clear()
                        if (tabClicked == 0) {
                            checkAllListSize()
                            validate(this, it.statusDesc)
                        }

                    }

                    else -> {
                        if (binding.progressBar.isVisible) {
                            binding.progressBar.visibility = View.GONE
                        }
                        allChallanList.clear()
                        if (tabClicked == 0) {
                            checkAllListSize()
                            validate(
                                this,
                                langSession.getPrefsData(
                                    EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                                    getString(R.string.service_unavable_please_try)
                                )
                            )
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (binding.progressBar.isVisible) {
                    binding.progressBar.visibility = View.GONE
                }
                allChallanList.clear()
                if (tabClicked == 0) {
                    checkAllListSize()
                    validate(
                        this,
                        langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                            getString(R.string.service_unavable_please_try)
                        )
                    )
                }
            }
        }

        viewModel.allChallanListErrorModal.observe(this) {
            if (binding.progressBar.isVisible) {
                binding.progressBar.visibility = View.GONE
            }
            allChallanList.clear()
            disposeChallanList.clear()
            pendingsearchList.clear()
            if (tabClicked == 0) {
                checkAllListSize()
                validate(
                    this,
                    langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                        getString(R.string.service_unavable_please_try)
                    )
                )
            }
        }
    }

    private fun getAllSearchChallan() {
        try {
            isLoading = true
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getChallanListForAll(
                this@SearchChallanListActivity,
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

            checkAllListSize()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        progressDialog = ProgressDialog(this@SearchChallanListActivity)
        progressDialog.setMessage("Please wait")
        progressDialog.setCanceledOnTouchOutside(false)
        progressDialog.setCancelable(false)
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        )[EchallanViewModel::class.java]

        binding.numberEt.keyListener = DigitsKeyListener.getInstance(digit)
        binding.numberEt.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)
        binding.challanListRv.isNestedScrollingEnabled = false


        if (inputType.isNotEmpty()) {
            when (inputType) {
                EchallanConstant.CHALLAN -> {
                    //binding.numberEt.hint = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_ENTER_CHALLAN_NO, getString(R.string.enter_challan_no))
                    binding.numberEt.hint = getString(R.string.enter_challan_notice_no)
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(30))
                    binding.tabBarLl.visibility = View.GONE
                    binding.totalChallanCountTv.visibility = View.GONE

                }

                EchallanConstant.RC -> {
                    binding.numberEt.hint = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_ENTER_VEHICLE_NO,
                        getString(R.string.enter_vehicle_number)
                    )
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(10))
                    binding.tabBarLl.visibility = View.VISIBLE
                    binding.totalChallanCountTv.visibility = View.VISIBLE
                }

                else -> {
                    binding.numberEt.hint = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_ENTER_DL_NO,
                        getString(R.string.enter_dl_number)
                    )
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(18))
                    binding.tabBarLl.visibility = View.VISIBLE
                    binding.totalChallanCountTv.visibility = View.VISIBLE
                }
            }
        }

        if (inputValue.isNotEmpty()) {
            binding.numberEt.setText(inputValue)
        }

        binding.challanListRv.layoutManager = LinearLayoutManager(this)
        adapter = SearchChallanAdapter(
            this@SearchChallanListActivity,
            arrayListOf(),
            0,
            inputType,
            langSession,
            chassisNo
        )

        binding.challanListRv.adapter = adapter

        binding.topHolder.mvvmBack.setOnClickListener { onBackPressed() }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        binding.allTv.setOnClickListener {
            progressDialog.show()
            tabClicked = 0
            offsetValue = 1
            totalPageOffsetValue = 1
            binding.allTv.background = ContextCompat.getDrawable(
                this@SearchChallanListActivity,
                R.drawable.rectangle_bg_15_with_two_corner
            )
            binding.pendingTv.background = ContextCompat.getDrawable(
                this@SearchChallanListActivity,
                R.drawable.rectanlge_without_corner_unselected
            )
            binding.disposeTv.background = ContextCompat.getDrawable(
                this@SearchChallanListActivity,
                R.drawable.rectangle_bg_two_corner_right
            )
            binding.allTv.setTextColor(
                ContextCompat.getColor(
                    this@SearchChallanListActivity,
                    R.color.white
                )
            )
            binding.disposeTv.setTextColor(
                ContextCompat.getColor(
                    this@SearchChallanListActivity,
                    R.color.dove_grey
                )
            )

            binding.pendingTv.setTextColor(
                ContextCompat.getColor(
                    this@SearchChallanListActivity,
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
            //retrieveList(allChallanList)
            adapter.updateList(allChallanList)
            if (progressDialog.isShowing) {
                progressDialog.dismiss()
            }
            /*binding.challanListRv.smoothScrollToPosition(0)
            nestedScrollListener()*/
        }

        binding.pendingTv.setOnClickListener {
            //binding.progressBar.visibility = View.VISIBLE
            progressDialog.show()
            tabClicked = 1
            offsetValue = 1
            totalPageOffsetValue = 1

            binding.allTv.background = ContextCompat.getDrawable(
                this@SearchChallanListActivity,
                R.drawable.rectangle_bg_two_corner_left_crystal_white
            )
            binding.pendingTv.background = ContextCompat.getDrawable(
                this@SearchChallanListActivity,
                R.drawable.rectangle_without_corner_selected
            )
            binding.disposeTv.background = ContextCompat.getDrawable(
                this@SearchChallanListActivity,
                R.drawable.rectangle_bg_two_corner_right
            )
            binding.pendingTv.setTextColor(
                ContextCompat.getColor(
                    this@SearchChallanListActivity,
                    R.color.white
                )
            )
            binding.disposeTv.setTextColor(
                ContextCompat.getColor(
                    this@SearchChallanListActivity,
                    R.color.dove_grey
                )
            )
            binding.allTv.setTextColor(
                ContextCompat.getColor(
                    this@SearchChallanListActivity,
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
            //retrieveList(pendingsearchList)
            adapter.updateList(pendingsearchList)
            if (progressDialog.isShowing) {
                progressDialog.dismiss()
            }
            /*binding.challanListRv.smoothScrollToPosition(0)
            nestedScrollListener()*/
        }

        binding.disposeTv.setOnClickListener {
            //binding.progressBar.visibility = View.VISIBLE
            progressDialog.show()
            tabClicked = 2
            offsetValue = 1
            totalPageOffsetValue = 1
            binding.disposeTv.background = ContextCompat.getDrawable(
                this@SearchChallanListActivity,
                R.drawable.rectangle_bg_15_right_dodger_blue
            )
            binding.allTv.background = ContextCompat.getDrawable(
                this@SearchChallanListActivity,
                R.drawable.rectangle_bg_two_corner_left_crystal_white
            )
            binding.pendingTv.background = ContextCompat.getDrawable(
                this@SearchChallanListActivity,
                R.drawable.rectangle_without_corner_left_unselected
            )

            binding.allTv.setTextColor(
                ContextCompat.getColor(
                    this@SearchChallanListActivity,
                    R.color.dove_grey
                )
            )
            binding.pendingTv.setTextColor(
                ContextCompat.getColor(
                    this@SearchChallanListActivity,
                    R.color.dove_grey
                )
            )
            binding.disposeTv.setTextColor(
                ContextCompat.getColor(
                    this@SearchChallanListActivity,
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
            //retrieveList(disposeChallanList)
            adapter.updateList(disposeChallanList)
            if (progressDialog.isShowing) {
                progressDialog.dismiss()
            }
            /*binding.challanListRv.smoothScrollToPosition(0)
            nestedScrollListener()*/
        }


        binding.searchTv.setOnClickListener {
            val searchEtValue = binding.numberEt.text.toString().trim()
            if (!validateData()) {
                if (inputType == EchallanConstant.RC) {
                    onBackPressed()
                } else {
                    inputValue = searchEtValue
                    disposeChallanList.clear()
                    pendingsearchList.clear()
                    allChallanList.clear()
                    offsetValue = 1
                    totalPageOffsetValue = 1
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
                        allChallanList.clear()
                        offsetValue = 1
                        totalPageOffsetValue = 1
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

        nestedScrollListener()
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun retrieveList(searchList: List<ChallanListResultModal>) {
        adapter.apply {
            addList(searchList)
            notifyDataSetChanged()
        }
        if (binding.progressBar.isVisible)
            binding.progressBar.visibility = View.GONE
    }

    private fun addMoreList(searchList: List<ChallanListResultModal>) {
        adapter.apply {
            addMoreList(searchList)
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
        if (isNetworkConnected()) {
            getAllSearchChallan()
        } else {
            validate(
                this,
                langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                    getString(R.string.service_unavable_please_try)
                )
            )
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
                    binding.numberEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_CHALLAN_NO, getString(R.string.please_enter_challan_no))
                    binding.numberEt.requestFocus()
                    return true
                }
                !isLetters(firstTwoDigit) -> {
                    binding.numberEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_ENTER_FIRST_TWO_CHAR_AS_STATE, getString(R.string.please_enter_correct_challan_no))
                    binding.numberEt.requestFocus()
                    return true
                }
                inputValue.length < 12 -> {
                    binding.numberEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_MIN_LENGTH_VALIDATION, getString(R.string.min_length_challan_no))
                    binding.numberEt.requestFocus()
                    return true
                }
                inputValue.length > 30 -> {
                    binding.numberEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_MAX_LENGTH_VALIDATION, getString(R.string.max_length_challan_no))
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

    private fun isLetters(string: String): Boolean {
        for (c in string) {
            if (c !in 'A'..'Z' && c !in 'a'..'z') {
                return false
            }
        }
        return true
    }

    @SuppressLint("SetTextI18n")
    private fun checkAllListSize() {
        if (inputType == EchallanConstant.CHALLAN) {
            if (allChallanList.size == 0) {
                binding.noChallanFoundTv.visibility = View.VISIBLE
                binding.challanListRv.visibility = View.GONE

            } else {
                binding.noChallanFoundTv.visibility = View.GONE
                binding.challanListRv.visibility = View.VISIBLE
            }
        } else if (tabClicked == 0 && allChallanList.size == 0) {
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
        } else if (tabClicked == 0 && allChallanList.size > 0) {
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
                            EchallanLanguageConstants.LABEL_CHALLAN_TOTALS,
                            getString(R.string.total_challans)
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
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    private fun nestedScrollListener() {
        binding.nestedScrollView.setOnScrollChangeListener(NestedScrollView.OnScrollChangeListener { v, _, scrollY, _, _ ->
            if (scrollY == v.getChildAt(0).measuredHeight - v.measuredHeight) {
                offsetValue++
                if (totalPageOffsetValue >= offsetValue) {
                    getAllSearchChallan()
                }
            }
        })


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
        txt_dialog.text = message
        val titleTv = d.findViewById(R.id.tv_title) as TextView
        titleTv.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_DIALOG_MPARIVAHAN,
            getString(R.string.app_name)
        )
        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }
}