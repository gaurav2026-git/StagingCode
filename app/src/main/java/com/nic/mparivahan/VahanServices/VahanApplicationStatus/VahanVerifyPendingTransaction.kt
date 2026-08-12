package com.nic.mparivahan.VahanServices.VahanApplicationStatus

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageChange.Companion.vahanVerifyPaymentStatus
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplViewFactory
import com.nic.mparivahan.databinding.ActivityVerifyPendingTransactionBinding

class VahanVerifyPendingTransaction : AppCompatActivity() {

    private lateinit var binding: ActivityVerifyPendingTransactionBinding
    private var selectedTab = "Transaction"
    private lateinit var viewModel: ApplViewModel
    private lateinit  var retrofitService : ApplicationService
    lateinit var pDialog: ProgressDialog
    lateinit var languageSession:LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify_pending_transaction)
        binding = ActivityVerifyPendingTransactionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        vahanVerifyPaymentStatus(this,binding)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        languageSession = LanguageKeySession(this)
        retrofitService =  ApplicationService.getInstance(this)

        binding.mHeader.mvvmBack.setOnClickListener {
            finish()
        }

        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageSession.getPrefsData(LanguageConstants.label_challan_please_wait,"Please wait..."))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        initUI()
        viewModel.pendingDetailsRegNoSuccessModel.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()

            val gson = Gson()
            if (it.size>0)
            {
                val intent = Intent(this, VahanVerifyPendingTransactionList::class.java)
                intent.putExtra("selectedTab", selectedTab)
                intent.putExtra("inputNo", binding.inputEt.text.toString())
                intent.putExtra("listValue", gson.toJson(it))
                startActivity(intent)
            }
            else
            {
                showErrorMsg(   this,languageSession.getPrefsData(
                    LanguageConstants.no_pending_trans,
                    "No pending transaction found for this application no."))
            }
        }

        viewModel.pendingDetailsTransNoSuccessModel.observe(this)
        {
            if (pDialog.isShowing)
                pDialog.dismiss()

            val gson = Gson()
            if (it.size>0)
            {
                val intent = Intent(this, VahanVerifyPendingTransactionList::class.java)
                intent.putExtra("selectedTab", selectedTab)
                intent.putExtra("inputNo", binding.inputEt.text.toString())
                intent.putExtra("listValue", gson.toJson(it))
                startActivity(intent)
            }
            else
            {
                showErrorMsg( this,languageSession.getPrefsData(
                    LanguageConstants.no_pending_trans,
                    "No pending transaction found for this application no."))
            }
        }

        viewModel.pendingDetailsErrorModel.observe(this) {
            if (pDialog.isShowing)
                pDialog.dismiss()

            if(it.toString().equals("ERROR"))
            {
                showErrorMsg( this,languageSession.getPrefsData(
                    LanguageConstants.no_pending_trans,
                    "No pending transaction found for this application no."))
            }
            else
            {
                showErrorMsg(this,it.toString())
            }

        }

    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            VahanApplViewFactory(ApplicationRepository(retrofitService))
        ).get(ApplViewModel::class.java)

        var languageSession = LanguageKeySession(this)


        binding.transactionNoRb.setOnClickListener {
            if (!binding.transactionNoRb.isSelected){
                binding.transactionNoRb.isChecked = true
                binding.transactionNoRb.isSelected = true
                binding.transactionNoLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.rcNoRb.isChecked = false
                binding.rcNoRb.isSelected = false
                binding.inputEt.setText("")
                binding.rcNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.inputChasisEt.visibility = View.GONE
                binding.firstInputTv.text =  languageSession.getPrefsData(
                    LanguageConstants.VAHAN_APPLICATION_NO,
                    "Application Number"
                )
                binding.chassisTv.visibility = View.GONE
                binding.inputEt.hint =  languageSession.getPrefsData(
                    LanguageConstants.lbl_vahan_enter_application_number,
                    "Enter Application Number"
                )
                selectedTab = "Transaction"
            }else {
                binding.transactionNoRb.isChecked = false
                binding.transactionNoRb.isSelected = false
                binding.transactionNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)

            }
        }

        binding.rcNoRb.setOnClickListener {
            if (!binding.rcNoRb.isSelected){
                binding.rcNoRb.isChecked = true
                binding.rcNoRb.isSelected = true
                binding.rcNoLl.setBackgroundResource(R.drawable.corner_circle_14_selected)
                binding.transactionNoRb.isChecked = false
                binding.transactionNoRb.isSelected = false
                binding.transactionNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)
                binding.inputChasisEt.visibility = View.VISIBLE
                binding.inputEt.hint = languageSession.getPrefsData(
                    LanguageConstants.VAHAN_ENTER_REGISTRATION_NO,
                    "Enter Registration Number"
                )
                binding.inputEt.setText("")
                selectedTab = "RC"
                binding.firstInputTv.text =  languageSession.getPrefsData(
                    LanguageConstants.VAHAN_REGISTRATION_NO,
                    "Registration Number"
                )
                binding.chassisTv.visibility = View.VISIBLE
            }else {
                binding.rcNoRb.isChecked = false
                binding.rcNoRb.isSelected = false
                binding.rcNoLl.setBackgroundResource(R.drawable.corner_circle_bg_14)

            }
        }

        binding.inputEt.addTextChangedListener(object : TextWatcher{
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (s!!.isNotEmpty()){
                    binding.inputEt.error = null
                }
            }

            override fun afterTextChanged(s: Editable?) {

            }

        })

        binding.inputChasisEt.addTextChangedListener(object : TextWatcher{
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (s!!.isNotEmpty()){
                    binding.inputChasisEt.error = null
                }
            }

            override fun afterTextChanged(s: Editable?) {

            }

        })

        binding.getDetailsTv.setOnClickListener {
            if (selectedTab == "Transaction")
            {
                if (binding.inputEt.text.isEmpty())
                {
                    binding.inputEt.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_APPLICATION,this.getString(R.string.please_enter_valid_app_no))
                    binding.inputEt.requestFocus()
                }
                else
                {
                    getListUsingTransactionID(binding.inputEt.text.toString())
                }
            }
            else
            {
                if (binding.inputEt.text.isEmpty())
                {
                    binding.inputEt.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_REG,this.getString(R.string.please_enter_reg_no))
                    binding.inputEt.requestFocus()
                }
                else if (binding.inputChasisEt.isVisible && binding.inputChasisEt.text.isEmpty()){
                    binding.inputChasisEt.error = languageSession.getPrefsData(LanguageConstants.PLEASE_ENTER_CHASSI,this.getString(R.string.please_enter_chassis_no))
                    binding.inputChasisEt.requestFocus()
                }
                else if (binding.inputChasisEt.isVisible && binding.inputChasisEt.text.toString().length<5) {
                    binding.inputChasisEt.error = languageSession.getPrefsData(LanguageConstants.INVALID_CHASSI,this.getString(R.string.invalid_chassis_no))
                    binding.inputChasisEt.requestFocus()
                }
                else
                {
                    getListUsingRcNo(binding.inputEt.text.toString(), binding.inputChasisEt.text.toString())
                }
            }
        }

        binding.mHeader.mvvmBack.setOnClickListener { onBackPressed() }

        binding.mHeader.llHome.setOnClickListener {
            openHomeActivity()
        }
    }

    private fun getListUsingRcNo(rcNo: String, chassisNo: String) {
        if (pDialog.isShowing)
            pDialog.dismiss()
        pDialog.show()

        viewModel.getPendingDetailsByRegNo(this,rcNo, chassisNo)
    }

    private fun getListUsingTransactionID(transactionNo: String) {
        if (pDialog.isShowing)
            pDialog.dismiss()
        pDialog.show()

        viewModel.getPendingDetailsByTransNo(this,transactionNo)
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    @SuppressLint("SetTextI18n")
    private fun showErrorMsg(context: Context,it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        var languageSession =LanguageKeySession(context)

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val tv_title = d.findViewById(R.id.tv_title) as TextView

        val cancle = d.findViewById(R.id.cancle) as TextView
        cancle.visibility = View.GONE
        ok_button.text = languageSession.getPrefsData(LanguageConstants.BTN_OK,getString(R.string.ok_text))
        tv_title.text = languageSession.getPrefsData(LanguageConstants.NEXTPARIVAHAN,"NextGen mParivahan")


        ok_button.background = ContextCompat.getDrawable(this, R.drawable.shape_red)
        ok_button.setTextColor(ContextCompat.getColor(this, R.color.white))
        txt_dialog.text = it

        ok_button.setOnClickListener {
            d.dismiss()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }
}