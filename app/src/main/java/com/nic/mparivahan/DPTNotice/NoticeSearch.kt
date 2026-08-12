package com.nic.mparivahan.DPTNotice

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
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.DB.DatabaseHelper
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.R
import com.nic.mparivahan.RC.Adapter.CreateRcChallanAdapter
import com.nic.mparivahan.RC.Model.Document
import com.nic.mparivahan.RC.RcInterface.RcService
import com.nic.mparivahan.RC.Repository.RcRepository
import com.nic.mparivahan.RC.ViewModel.RcViewModel
import com.nic.mparivahan.RC.ViewModel.RcViewModelFactory
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.databinding.ActivityNoticeSearchBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class NoticeSearch : AppCompatActivity() {

    private lateinit var binding: ActivityNoticeSearchBinding
    private var inputType: String = "Notice"
    lateinit var langSession: LanguageKeySession
    lateinit var databaseHelper: DatabaseHelper
    lateinit var mRcViewModel: RcViewModel
    lateinit var mRcService: RcService
    lateinit var dialog: ProgressDialog
    lateinit var arrayList:ArrayList<Document>
    lateinit var myRcAdapter:CreateRcChallanAdapter
    lateinit var sessionManager: UserSessionManager
    private var serviceName: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNoticeSearchBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@NoticeSearch)
        databaseHelper = DatabaseHelper.getInstance(this)
        dialog = ProgressDialog(this)
        dialog.setMessage(langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_WAIT, "Please wait..."))
        dialog.setCancelable(false)
        dialog.setCanceledOnTouchOutside(false)
        binding.recRcRecycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)



        initUI()

        /*
            Api response of my virtual rc
         */
        mRcViewModel.validateRcSucessLiveData.observe(this) {
            if (dialog.isShowing) {
                dialog.dismiss()
            }
            if (it.statusCode.equals(EchallanConstant.NP001, true)) {
                val intent = Intent(this, NoticeSearchList::class.java)
                intent.putExtra(EchallanConstant.INPUT_VALUE, binding.inputEt.text.toString())
                intent.putExtra(EchallanConstant.INPUT_TYPE, inputType)
                intent.putExtra(EchallanConstant.SERV_NAME, serviceName)
                startActivity(intent)
            } else if (it.statusCode.equals(EchallanConstant.NP985, true) || it.statusCode.equals(EchallanConstant.NR005, true)) {
                validate(this, it.statusDesc)
            }
            else if (it.statusCode == EchallanConstant.NR090)
            {
                Contstant.logout_msg(this, it.statusDesc, 1)
            }
            else if (it.statusCode == EchallanConstant.NR091)
            {
                Contstant.logout_msg(this, it.statusDesc, 2)
            }

            else
            {
                validate(this, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE, getString(R.string.service_unavable_please_try)))
            }

        }
        mRcViewModel.validateRcSucessLiveDataError.observe(this) {
            if (dialog.isShowing) {
                dialog.dismiss()
            }

            validate(this, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE, getString(R.string.service_unavable_please_try)))
        }
    }

    private fun initUI()
    {
        binding.topHolder.mvvmBack.setOnClickListener(View.OnClickListener {

            finish()
        })
        if (intent.hasExtra(EchallanConstant.SERV_NAME))
        {
            serviceName = intent.getStringExtra(EchallanConstant.SERV_NAME)!!
            binding.titleTv.text = serviceName
            binding.topHolder.vahanServiceLable.text = serviceName
        }
        sessionManager = UserSessionManager(this)
        mRcService = RcService.getInstance(this@NoticeSearch)
        mRcViewModel = ViewModelProvider(
            this,
            RcViewModelFactory(RcRepository(mRcService))
        )[RcViewModel::class.java]
        binding.virtualrcLayout.visibility = View.GONE
        binding.noticeNoRb.setOnClickListener {
            if (!binding.noticeNoRb.isSelected) {
                binding.virtualrcLayout.visibility = View.GONE
                binding.noticeNoRb.isChecked = true
                binding.noticeNoRb.isSelected = true
                binding.vehicleNoRb.isChecked = false
                binding.vehicleNoRb.isSelected = false
                binding.noticeServiceLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.inputEt.text?.clear()
                binding.inputEt.filters = arrayOf(InputFilter.LengthFilter(10))
                inputType = EchallanConstant.NOTICE
                binding.inputEt.hint = getString(R.string.enter_notice_number)
                binding.inputEt.error = null
                binding.vehicleDetailsLl.visibility = View.GONE

            } else {
                inputType = ""
                binding.virtualrcLayout.visibility = View.GONE
                binding.noticeNoRb.isChecked = false
                binding.noticeNoRb.isSelected = false
                binding.noticeServiceLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
            }
        }

        binding.vehicleNoRb.setOnClickListener {
            if (!binding.vehicleNoRb.isSelected) {
                binding.recRcRecycler.visibility = View.VISIBLE
                binding.virtualrcLayout.visibility = View.VISIBLE
                binding.noticeNoRb.isChecked = false
                binding.noticeNoRb.isSelected = false
                binding.vehicleNoRb.isChecked = true
                binding.vehicleNoRb.isSelected = true
                binding.noticeServiceLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.inputEt.text?.clear()
                binding.inputEt.filters = arrayOf(InputFilter.LengthFilter(10))
                binding.inputEt.hint = getString(R.string.enter_vehicle_number)
                inputType = EchallanConstant.RC
                binding.inputEt.error = null
                binding.vehicleDetailsLl.visibility = View.VISIBLE

            } else {
                inputType = ""
                binding.vehicleNoRb.isChecked = false
                binding.vehicleNoRb.isSelected = false
                binding.recRcRecycler.visibility = View.VISIBLE
                binding.virtualrcLayout.visibility = View.VISIBLE
                binding.vehicleNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
            }
        }

        binding.getDetailsTv.setOnClickListener {
            if (!validateData() && Utility.isNotNullEmpty(inputType))
            {
                if (inputType == EchallanConstant.RC)
                {
                    validateRcDetails()
                }else {
                    val intent = Intent(this, NoticeSearchList::class.java)
                    intent.putExtra(EchallanConstant.INPUT_VALUE, binding.inputEt.text.toString())
                    intent.putExtra(EchallanConstant.INPUT_TYPE, inputType)
                    intent.putExtra(EchallanConstant.SERV_NAME, serviceName)
                    startActivity(intent)
                }
            } else if (inputType == "") {
                validate(this, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_SELECT_ONE_SEARCH_TYPE, "Please select one search type"))
            }
        }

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

        binding.inputEt.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (s?.isNotEmpty() == true) {
                    binding.inputEt.error = null
                }
            }

            override fun afterTextChanged(s: Editable?) {

            }
        })

        showVirtualRc()

    }

    private fun validateData(): Boolean {
        val inputValue: String = binding.inputEt.text.toString().trim()
        val charValue = inputValue.toCharArray()

        if (inputType == EchallanConstant.RC) {
            if (inputValue.isEmpty()) {
                binding.inputEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_VEHICLE_NO, getString(R.string.please_enter_vehicle_no))
                binding.inputEt.requestFocus()
                return true
            } else if (charValue.size in 0..3) {
                binding.inputEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_MIN_CHAR_VEHICLE_NO, getString(R.string.rc_min_valid))
                binding.inputEt.requestFocus()
                return true
            }
            else if(inputValue.length>10)
            {
                binding.inputEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_RC_VALIDATION, getString(R.string.rc_text))
                binding.inputEt.requestFocus()
                return true
            }
            else if (!inputValue.matches(Regex("[a-zA-Z0-9]*"))) {
                binding.inputEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_INVALID_VEHICLE_NO, getString(R.string.invalid_rc_no))
                binding.inputEt.requestFocus()
                return true
            } else if (binding.chasisEt.text.toString().length < 5) {
                binding.chasisEt.error = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_VALID_CHASSIS_NO, "Please enter the valid last 5 digit of chassis no.")
                binding.chasisEt.requestFocus()
                return true
            } else if (binding.engineEt.text.toString().length < 5) {
                binding.engineEt.error  = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_VALID_ENGINE_NO, "Please enter the valid last 5 digit of engine no")
                binding.engineEt.requestFocus()
                return true
            }
        }else if (inputType == EchallanConstant.NOTICE) {
            if (inputValue.isEmpty()) {
                binding.inputEt.error = getString(R.string.please_enter_notice_no)
                binding.inputEt.requestFocus()
                return true
            }else if (inputValue.length < 5) {
                binding.inputEt.error = getString(R.string.enter_min_notice_no)
                binding.inputEt.requestFocus()
                return true
            }
        }

        return false
    }

    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        ok_button.text = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_OK_DIALOG_TEXT, getString(R.string.ok_txt))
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

    private fun showVirtualRc()
    {

        arrayList = databaseHelper.rcListForHomeAdapter as ArrayList<Document>
        if (arrayList.size > 0)
        {
            //Log.e("Arraylist","1---------------->")
            //binding.virtualrcLayout.visibility = View.VISIBLE
            binding.recRcRecycler.visibility = View.VISIBLE
            myRcAdapter = CreateRcChallanAdapter(arrayList, this, 15, "")
            binding.recRcRecycler.adapter = myRcAdapter
        }
        else
        {
            binding.recRcRecycler.visibility = View.GONE
            binding.virtualrcLayout.visibility = View.GONE
        }
    }

    /*
        Call api to validate vehicle no with engine no & chassis no
     */
    private fun validateRcDetails()
    {
        dialog.show()
        mRcViewModel.doRcValidate(
            binding.inputEt.text.toString(),
            sessionManager.getID().toString(),
            binding.chasisEt.text.toString(),
            binding.engineEt.text.toString(),this, Contstant.CHALLAN
        )
    }


}