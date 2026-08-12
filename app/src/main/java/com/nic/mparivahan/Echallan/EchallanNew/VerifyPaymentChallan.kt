package com.nic.mparivahan.Echallan.EchallanNew

import ai.protectt.app.security.main.AppProtecttInteractor
import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Account.CitizenLogin
import com.nic.mparivahan.Account.GenerateSecurity
import com.nic.mparivahan.Account.Model.SecurityViewModal
import com.nic.mparivahan.Account.NewUserIdRequest
import com.nic.mparivahan.Account.Repository.SecurityRepo
import com.nic.mparivahan.Account.SecurityFactory
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.Contstant.Companion.CHALLAN
import com.nic.mparivahan.Conts.Contstant.Companion.randomString
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Dl.Model.DLDocument
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageChange.Companion.paymentSearchDetails
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.EchallanConstants.EchallanConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Adapter.CreateRcChallanAdapter
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.SarthiSession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivitySearchChallanNewBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class VerifyPaymentChallan : AppCompatActivity() {

    private var inputType: String = EchallanConstant.RC
    lateinit var databaseHelper: DatabaseHelper
    lateinit var arrayList: ArrayList<Document>
    lateinit var myRcAdapter: CreateRcChallanAdapter

    private lateinit var binding: ActivitySearchChallanNewBinding
    lateinit var session: LanguageKeySession
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService: RcService
    lateinit var dialog: ProgressDialog
    lateinit var sessionManager: UserSessionManager
    lateinit var langSession: LanguageKeySession
    private var serviceName: String = ""
    private var serviceCode: String = ""

    //Protect AI change
    private lateinit var mSecurityViewModal: SecurityViewModal
    private lateinit var mGenerateSecurity: GenerateSecurity

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchChallanNewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@VerifyPaymentChallan)
        paymentSearchDetails(this, binding)
        if (intent.hasExtra("Service_name")) {
            serviceName = intent.getStringExtra("Service_name")!!
        }
        if (intent.hasExtra("Service_code")) {
            serviceCode = intent.getStringExtra("Service_code")!!
        }
        dialog = ProgressDialog(this)
        dialog.setMessage(
            langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_WAIT,
                "Please wait..."
            )
        )
        dialog.setCancelable(false)
        dialog.setCanceledOnTouchOutside(false)
        databaseHelper = DatabaseHelper.getInstance(this)

        //Protect AI change
        mGenerateSecurity = GenerateSecurity.getInstance(this@VerifyPaymentChallan)
        mSecurityViewModal = ViewModelProvider(
            this,
            SecurityFactory(SecurityRepo(mGenerateSecurity))
        )[SecurityViewModal::class.java]

        binding.recRcRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        EchallanConstants.changeToUpperCase(this, binding.engineEt)
        EchallanConstants.changeToUpperCase(this, binding.inputEt)
        EchallanConstants.changeToUpperCase(this, binding.chasisEt)

        initUI()
        show_virtual_Rc()
        binding.topheader.vahanServiceLable.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_VERIFY_PAYMENT_STATUS,
            getString(R.string.verify_challan_payment)
        )


        mRcViewModel.validateRcSucessLiveData.observe(this) {
            if (dialog.isShowing) {
                dialog.dismiss()
            }
            if (it.statusCode.equals(EchallanConstant.NP001, true)) {
                val intent = Intent(this, NoticeChallanVehicleSearchList::class.java)
                intent.putExtra(EchallanConstant.INPUT_VALUE, binding.inputEt.text.toString())
                intent.putExtra(EchallanConstant.INPUT_TYPE, inputType)
                intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO, binding.chasisEt.text.toString())
                intent.putExtra(EchallanConstant.INPUT_ENGINE_NO, binding.engineEt.text.toString())
                intent.putExtra(EchallanConstant.SERVICE_CODE, serviceCode)
                startActivity(intent)
            } else if (it.statusCode.equals(EchallanConstant.NP985, true) || it.statusCode.equals(
                    EchallanConstant.NR005,
                    true
                )
            ) {
                validate(this, it.statusDesc)
            } else if (it.statusCode == EchallanConstant.NR090) {
                Contstant.logout_msg(this, it.statusDesc, 1)
            } else if (it.statusCode == EchallanConstant.NR091) {
                Contstant.logout_msg(this, it.statusDesc, 2)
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
        mRcViewModel.validateRcSucessLiveDataError.observe(this) {
            if (dialog.isShowing) {
                dialog.dismiss()
            }

            validate(
                this,
                langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                    getString(R.string.service_unavable_please_try)
                )
            )
        }

        //Protect AI change
        mSecurityViewModal.mUpdateApiResponse.observe(this) {
            dialog.dismiss()
            try {
                if (it.statusCode == "TSSP001") {
                    Contstant.keyAfterLogin = AppProtecttInteractor.getProtecttTrust(
                        it.data.toString(),
                        applicationContext,
                        "prod"
                    )
                    binding.virtualrcLayout.visibility = View.VISIBLE
                    binding.recRcRecycler.visibility = View.VISIBLE
                    myRcAdapter = this?.let { CreateRcChallanAdapter(arrayList, it, 13, "") }!!
                    binding.recRcRecycler.adapter = myRcAdapter

                } else {
                    Toast.makeText(
                        this@VerifyPaymentChallan,
                        it.statusDesc,
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@VerifyPaymentChallan,
                    getString(R.string.something_please_try_after_some_time),
                    Toast.LENGTH_LONG
                ).show()
            }

        }

        mSecurityViewModal.errorM.observe(this) {
            dialog.dismiss()
            Toast.makeText(
                this@VerifyPaymentChallan,
                getString(R.string.something_please_try_after_some_time),
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        sessionManager = UserSessionManager(this)
        mRcService = RcService.getInstance(this@VerifyPaymentChallan)
        mRcViewModel = ViewModelProvider(
            this,
            RcViewModelFactory(RcRepository(mRcService))
        )[RcViewModel::class.java]
        binding.topTitleTv.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_VERIFY_PAYMENT_STATUS,
            "Verify Payment Status"
        )

        binding.topBtnHolderLl.visibility = View.GONE

        binding.paymentStatusRl.visibility = View.GONE

        binding.challanDetailTv.visibility = View.GONE

        binding.challanNoRb.setOnClickListener {
            if (!(binding.challanNoRb.isSelected)) {

                binding.recRcRecycler.visibility = View.GONE
                binding.virtualrcLayout.visibility = View.GONE
                binding.virtualDlView.visibility = View.GONE
                binding.challanNoRb.isChecked = true
                binding.challanNoRb.isSelected = true
                binding.challanNoLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.vehicleNoRb.isChecked = false
                binding.vehicleNoRb.isSelected = false
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.dLNoRb.isChecked = false
                binding.dLNoRb.isSelected = false
                binding.drivingLicenseLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.inputEt.text?.clear()
                binding.engineEt.text?.clear()
                binding.chasisEt.text?.clear()
                binding.inputEt.filters = arrayOf(InputFilter.LengthFilter(30))
                binding.inputEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_PLACEHOLDER_TITLE,
                    getString(R.string.enter_challan_notice_no)
                )
                inputType = EchallanConstant.CHALLAN
                binding.inputEt.error = null
                binding.vehicleDetailsLl.visibility = View.GONE
            } else {
                inputType = ""
                binding.challanNoRb.isChecked = false
                binding.challanNoRb.isSelected = false
                binding.challanNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
            }
        }

        binding.vehicleNoRb.setOnClickListener {
            if (!(binding.vehicleNoRb.isSelected)) {
                binding.challanNoRb.isChecked = false
                binding.challanNoRb.isSelected = false
                binding.challanNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.vehicleNoRb.isChecked = true
                binding.vehicleNoRb.isSelected = true
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.dLNoRb.isChecked = false
                binding.dLNoRb.isSelected = false
                binding.drivingLicenseLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.inputEt.text?.clear()
                binding.engineEt.text?.clear()
                binding.chasisEt.text?.clear()
                binding.inputEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_VEHICLE_NO,
                    getString(R.string.enter_vehicle_number)
                )
                //inputEt.setHint(R.string.enter_vehicle_number)
                binding.inputEt.filters = arrayOf(InputFilter.LengthFilter(10))
                ////binding.inputEt.hint = session.getPrefsData(LanguageKey.edit_enter_rc_no,"Enter Vehicle No.")
                inputType = EchallanConstant.RC
                binding.inputEt.error = null
                binding.vehicleDetailsLl.visibility = View.VISIBLE
                binding.virtualDlView.visibility = View.GONE

                show_virtual_Rc()
            } else {
                inputType = ""
                binding.vehicleDetailsLl.visibility = View.GONE
                binding.vehicleNoRb.isChecked = false
                binding.vehicleNoRb.isSelected = false
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.recRcRecycler.visibility = View.GONE
                binding.virtualrcLayout.visibility = View.GONE
            }
        }

        binding.dLNoRb.setOnClickListener {
            if (!(binding.dLNoRb.isSelected)) {
                binding.challanNoRb.isChecked = false
                binding.challanNoRb.isSelected = false
                binding.recRcRecycler.visibility = View.GONE
                binding.virtualrcLayout.visibility = View.GONE

                binding.challanNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.vehicleNoRb.isChecked = false
                binding.vehicleNoRb.isSelected = false
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.dLNoRb.isChecked = true
                binding.dLNoRb.isSelected = true
                binding.drivingLicenseLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.inputEt.text?.clear()
                binding.engineEt.text?.clear()
                binding.chasisEt.text?.clear()
                binding.inputEt.hint = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_ENTER_DL_NO,
                    getString(R.string.enter_dl_number)
                )
                //inputEt.setHint(R.string.enter_dl_number)
                binding.inputEt.filters = arrayOf(InputFilter.LengthFilter(18))
                ////binding.inputEt.hint = session.getPrefsData(LanguageKey.edit_enter_dl_no,"Enter Driving Licence Number")
                inputType = EchallanConstant.DL
                binding.inputEt.error = null
                binding.vehicleDetailsLl.visibility = View.GONE
                showingVirtualDl()

            } else {
                inputType = ""
                binding.dLNoRb.isChecked = false
                binding.dLNoRb.isSelected = false
                binding.drivingLicenseLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.virtualDlView.visibility = View.GONE

            }
        }

        binding.inputEt.addTextChangedListener(inputTextWatcher)
        binding.chasisEt.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                if (p0 != null) {
                    if (p0.isNotEmpty()) {
                        binding.chasisEt.error = null
                    }
                }
            }

            override fun afterTextChanged(p0: Editable?) {

            }

        })
        binding.engineEt.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                if (p0 != null) {
                    if (p0.isNotEmpty()) {
                        binding.engineEt.error = null
                    }
                }
            }

            override fun afterTextChanged(p0: Editable?) {

            }

        })

        binding.getDetailsTv.setOnClickListener {
            if (!validateData() && Utility.isNotNullEmpty(inputType)) {
                if (inputType == EchallanConstant.RC) {
                    validateRcDetails()
                } else {
                    val intent = Intent(this, VerifyPaymentChallanList::class.java)
                    intent.putExtra(EchallanConstant.INPUT_VALUE, binding.inputEt.text.toString())
                    intent.putExtra(EchallanConstant.INPUT_TYPE, inputType)
                    intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO, "")
                    intent.putExtra(EchallanConstant.INPUT_ENGINE_NO, "")
                    startActivity(intent)
                }
            } else if (inputType == "") {
                validate(
                    this,
                    langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_SELECT_ONE_SEARCH_TYPE,
                        "Please select one search type"
                    )
                )
            }
        }

        binding.viewdetails.setOnClickListener {

            val intent = Intent(this, VerifyPaymentChallanList::class.java)
            intent.putExtra(EchallanConstant.INPUT_VALUE, binding.rcNumber.text.toString())
            intent.putExtra(EchallanConstant.INPUT_TYPE, EchallanConstant.DL)
            intent.putExtra(EchallanConstant.INPUT_CHASSIS_NO, "")
            intent.putExtra(EchallanConstant.INPUT_ENGINE_NO, "")
            startActivity(intent)
        }


        binding.topheader.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topheader.nexGenHolder.setOnClickListener { openHomeActivity() }
    }

    private fun validateRcDetails() {
        dialog.show()
        mRcViewModel.doRcValidate(
            binding.inputEt.text.toString(),
            sessionManager.getID().toString(),
            binding.chasisEt.text.toString(),
            binding.engineEt.text.toString(), this, CHALLAN
        )
    }

    private fun validateData(): Boolean {

        var sarSession = SarthiSession(this@VerifyPaymentChallan)

        var firstTwoDigit = ""
        val inputValue: String = binding.inputEt.text.toString().trim()
        val charValue = inputValue.toCharArray()
        if (inputValue.isNotEmpty() && inputValue.length > 2) {
            firstTwoDigit = binding.inputEt.text.toString().trim().substring(0, 2)
        }
        //Log.v("Two", firstTwoDigit)

        if(binding.inputEt.text.isNotEmpty()){
            if (firstTwoDigit != sarSession.getStateCode()) {
                val currentState = Contstant.getStateNameByCode(sarSession.getStateCode())
                val stateName = Contstant.getStateNameByCode(firstTwoDigit)
                validate(
                    this@VerifyPaymentChallan,
                    "Kindly change the state from $currentState to $stateName from Home Screen & proceed for further process"
                )
                return true
            }
        }

        if (inputType == EchallanConstant.CHALLAN) {
            if (inputValue.isEmpty()) {
                binding.inputEt.error = getString(R.string.please_enter_challan_notice_no)
                binding.inputEt.requestFocus()
                return true
            } else {
                val inputChallanNumber = inputValue.toIntOrNull()
                if (inputChallanNumber !== null) {
                    if (inputChallanNumber < 5) {
                        binding.inputEt.error = getString(R.string.enter_min_notice_no)
                        binding.inputEt.requestFocus()
                        return true
                    }
                } else {
                    if (!isLetters(firstTwoDigit)) {
                        binding.inputEt.error = langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_ENTER_FIRST_TWO_CHAR_AS_STATE,
                            getString(R.string.please_enter_correct_challan_no)
                        )
                        binding.inputEt.requestFocus()
                        return true
                    } else if (inputValue.length < 12) {
                        binding.inputEt.error = langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_MIN_LENGTH_VALIDATION,
                            getString(R.string.min_length_challan_no)
                        )
                        binding.inputEt.requestFocus()
                        return true
                    } else if (inputValue.length > 30) {
                        binding.inputEt.error = langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_MAX_LENGTH_VALIDATION,
                            getString(R.string.max_length_challan_no)
                        )
                        binding.inputEt.requestFocus()
                        return true
                    }
                }
            }
            /*when {
                inputValue.isEmpty() -> {
                    binding.inputEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_CHALLAN_NO, getString(R.string.please_enter_challan_no))
                    binding.inputEt.requestFocus()
                    return true
                }
                !isLetters(firstTwoDigit) -> {
                    binding.inputEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_ENTER_FIRST_TWO_CHAR_AS_STATE, getString(R.string.please_enter_correct_challan_no))
                    binding.inputEt.requestFocus()
                    return true
                }
                inputValue.length < 12 -> {
                    binding.inputEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_MIN_LENGTH_VALIDATION, getString(R.string.min_length_challan_no))
                    binding.inputEt.requestFocus()
                    return true
                }
                inputValue.length > 30 -> {
                    binding.inputEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_MAX_LENGTH_VALIDATION, getString(R.string.max_length_challan_no))
                    binding.inputEt.requestFocus()
                    return true
                }
            }*/
        } else if (inputType == EchallanConstant.RC) {
            if (inputValue.isEmpty()) {
                binding.inputEt.error = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_VEHICLE_NO,
                    getString(R.string.please_enter_vehicle_no)
                )
                binding.inputEt.requestFocus()
                return true
            } else if (charValue.size in 0..3) {
                binding.inputEt.error = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_MIN_CHAR_VEHICLE_NO,
                    getString(R.string.rc_min_valid)
                )
                binding.inputEt.requestFocus()
                return true
            } else if (inputValue.length > 10) {
                binding.inputEt.error = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_RC_VALIDATION,
                    getString(R.string.rc_text)
                )
                binding.inputEt.requestFocus()
                return true
            } else if (!inputValue.matches(Regex("[a-zA-Z0-9]*"))) {
                binding.inputEt.error = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_INVALID_VEHICLE_NO,
                    getString(R.string.invalid_rc_no)
                )
                binding.inputEt.requestFocus()
                return true
            }
            /*else if (binding.chasisEt.text.toString().length < 5) {
                binding.chasisEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_VALID_CHASSIS_NO, "Please enter the valid last 5 digit of chassis no.")
                binding.chasisEt.requestFocus()
                return true
            } else if (binding.engineEt.text.toString().length < 5) {
                binding.engineEt.error  = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_VALID_ENGINE_NO, "Please enter the valid last 5 digit of engine no")
                binding.engineEt.requestFocus()
                return true
            }*/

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
                    binding.inputEt.error = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_VALID_DL_NO,
                        getString(R.string.please_enter_valid_dl_number)
                    )
                    binding.inputEt.requestFocus()
                    return true
                }

                inputValue.length < 10 -> {
                    binding.inputEt.error = langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_MIN_CHAR_DL_VALIDATION,
                        "Please enter minimum 10 characters of DL number"
                    )
                    binding.inputEt.requestFocus()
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
                binding.inputEt.error = null
            }
        }

        override fun afterTextChanged(s: Editable?) {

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

    fun show_virtual_Rc() {

        arrayList = databaseHelper.getRcListForHomeAdapter() as ArrayList<Document>
        if (arrayList.size > 0) {
            Log.e("Arraylist", "1---------------->")

            //Protect AI change
            dialog.show()
            Contstant.keySet = randomString(10)
            var request = generateRequest()
            mSecurityViewModal.generateUserIdApi(request)
        } else {
            binding.recRcRecycler.visibility = View.GONE
            binding.virtualrcLayout.visibility = View.GONE
        }
    }


    fun showingVirtualDl() {
        if (databaseHelper.getDLDetailsList() != null) {
            try {

//                if(topTitleTv.text.toString().equals("Verify Payment Status"))
//                {
//
//                }
                binding.viewdetails.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_VERIFY_PAYMENT_STATUS,
                    "Verify Payment Status"
                )
                binding.tvVehicleNo.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_DL_NO,
                    "Driving Licence No"
                )
                binding.myDlLicence.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_MY_DL_NUMBER,
                    getString(R.string.my_driving_license)
                )

                val dldetsils: ArrayList<DLDocument> = databaseHelper.getDLDetailsList()
                if (dldetsils[0].dldetails != null) {
                    binding.virtualDlView.visibility = View.VISIBLE
                    binding.rcNumber.text = dldetsils[0].dldetails?.dlobj?.dlLicno
                }
            } catch (error: Exception) {
                error.printStackTrace()
            }
        } else {
            binding.virtualDlView.visibility = View.GONE
        }

    }

    private fun generateRequest(): NewUserIdRequest {
        val mm = UserSessionManager(this@VerifyPaymentChallan)
        return NewUserIdRequest(
            citizenLogin = CitizenLogin(
                ctzRecordId = mm.getID().toInt(), ctzMobile = mm.getMobileNo()
            ), recordId = mm.getID().toInt(), mid = mm.getMobileNo(), cgid = Contstant.keySet
        )
    }

}