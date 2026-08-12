package com.nic.mparivahan.Checkpost

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.InputFilter
import android.text.InputType
import android.text.TextWatcher
import android.text.method.DigitsKeyListener
import android.util.Log
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Checkpost.Adapter.CheckpostListAdapter
import com.nic.mparivahan.Checkpost.CheckPostModel.CheckPostReceiptDetailNew
import com.nic.mparivahan.Checkpost.CheckPostModel.CheckPostReceiptDetailNewItem
import com.nic.mparivahan.Checkpost.CheckPostModel.CheckPostReceiptModel
import com.nic.mparivahan.Checkpost.CheckPostRepository.CheckPostRepository
import com.nic.mparivahan.Checkpost.CheckPostRepository.CheckPostService
import com.nic.mparivahan.Checkpost.CheckPostRepository.CheckPostViewFactory
import com.nic.mparivahan.Checkpost.CheckPostViewModel.CheckPostViewModel
import com.nic.mparivahan.Conts.LanguageChange.Companion.checkpost_search_list
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.FancyServices.RunningAuctionModel.Data
import com.nic.mparivahan.databinding.ActivityCheckPostSearchListBinding

class CheckPostSearchList : AppCompatActivity() {
    var vehReciptNo: String = ""
    var stateCode:String=""
    var inputType: String = ""
    private lateinit var binding: ActivityCheckPostSearchListBinding
    lateinit var langSession: LanguageKeySession
    private lateinit var retrofitService: CheckPostService
    private lateinit var viewModel: CheckPostViewModel
    private lateinit var adapter: CheckpostListAdapter
    private var noticeSearchArray = ArrayList<CheckPostReceiptDetailNewItem>()
    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"
    var checkObj: CheckPostReceiptDetailNewItem? =null
    var checkObj2:CheckPostReceiptDetailNew?=null

    var pendingsearchList: ArrayList<CheckPostReceiptDetailNewItem> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckPostSearchListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        checkpost_search_list(this,binding)
        langSession = LanguageKeySession(this@CheckPostSearchList)
        vehReciptNo = intent.getStringExtra("vehReciptNo")!!
        stateCode= intent.getStringExtra("stateCode")!!
        inputType = intent.getStringExtra("inputType")!!
        Log.e("input1",inputType)
        Log.e("input12",stateCode)
        Log.e("input123",vehReciptNo)
        retrofitService = CheckPostService.getInstance(this)
        binding.topHolder.mvvmBack.setOnClickListener {

            finish()
        }


        /*
            Setting up blank adapter
         */
        binding.noticeListRv.layoutManager = LinearLayoutManager(this)
        adapter = CheckpostListAdapter(this, noticeSearchArray, inputType, langSession)
        binding.noticeListRv.adapter = adapter
        initUI()

        viewModel.checKPostSuccessModel.observe(this) {
            try {
                binding.progressBar.visibility = View.GONE
                binding.noNoticeFoundTv.visibility = View.GONE
                binding.noticeListRv.visibility = View.VISIBLE
                binding.totalNoticeCountTv.visibility = View.VISIBLE

                pendingsearchList =it as ArrayList<CheckPostReceiptDetailNewItem>
                retrieveList(pendingsearchList)


                //  checkObj = it.
           //     adapter
               // adapter.addList(it)

            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        viewModel.checkPostErrorModel.observe(this) {
            binding.progressBar.visibility = View.GONE
            binding.noNoticeFoundTv.visibility = View.VISIBLE
            binding.noticeListRv.visibility = View.GONE
            binding.totalNoticeCountTv.visibility = View.GONE

        }
        viewModel.checkPostVehcileModel.observe(this) {
            try {
                binding.progressBar.visibility = View.GONE
                binding.noNoticeFoundTv.visibility = View.GONE
                binding.noticeListRv.visibility = View.VISIBLE
                binding.totalNoticeCountTv.visibility = View.VISIBLE

               // checkObj2 = it
                pendingsearchList =it as ArrayList<CheckPostReceiptDetailNewItem>
                retrieveList(pendingsearchList)


            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        viewModel.checkPostVehicleErrorModel.observe(this) {
           if (!it.equals("SUCCESS")){}

            binding.progressBar.visibility = View.GONE
            binding.noNoticeFoundTv.visibility = View.VISIBLE
            binding.noticeListRv.visibility = View.GONE
            binding.totalNoticeCountTv.visibility = View.GONE
        }


    }

    @SuppressLint("NotifyDataSetChanged")
    private fun retrieveList(searchList: List<CheckPostReceiptDetailNewItem>) {

        adapter.apply {
            addList(searchList)
            notifyDataSetChanged()
        }
    }

    /*
     Declare all global variable
     */

    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            CheckPostViewFactory(CheckPostRepository(retrofitService))
        )[CheckPostViewModel::class.java]
        binding.numberEt.keyListener = DigitsKeyListener.getInstance(digit)
        binding.numberEt.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        if (inputType.isNotEmpty()) {
            when(inputType) {
                "Receipt" -> {
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(15))
                    binding.numberEt.hint = langSession.getPrefsData(
                        LanguageConstants.ENTER_FANCYRECPNO, this.getString(
                            R.string.enter_receipt_number
                        )
                    )
                    binding.tabBarLl.visibility = View.GONE
                }
                "Vehicle" -> {
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(15))
                    binding.numberEt.hint = getString(R.string.enter_vehicle_number)
                    binding.tabBarLl.visibility = View.GONE

                }
            }
        }
        if (vehReciptNo.isNotEmpty()) {
            binding.numberEt.setText(vehReciptNo)
        }

        binding.searchTv.setOnClickListener {
            if (inputType == "Vehicle" && !validateData()) {
                vehReciptNo = binding.numberEt.text.toString().trim()
                callNoticeSearchApi()

            }else if (inputType == "Receipt" && !validateData()){
                vehReciptNo = binding.numberEt.text.toString().trim()
                callNoticeSearchApi()

            }else {
                if(inputType=="Receipt")
                {
                binding.numberEt.error = langSession.getPrefsData(
                    LanguageConstants.PLS_ENTER_FANCYRECPNO, this.getString(
                        R.string.please_enter_rcpt_no
                    )
                )
                binding.numberEt.requestFocus()
                return@setOnClickListener}
                else{



                    binding.numberEt.error = langSession.getPrefsData(
                        LanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_VEHICLE_NO, this.getString(
                            R.string.please_enter_vehicle_no
                        )
                    )
                    binding.numberEt.requestFocus()
                    return@setOnClickListener
                }
            }
        }

        binding.numberEt.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                if (inputType == "Vehicle") {
                    onBackPressed()
                }else if (inputType == "Receipt" && !validateData()){
                    vehReciptNo = binding.numberEt.text.toString().trim()
                    callNoticeSearchApi()
                }else {
                    binding.numberEt.error = langSession.getPrefsData(
                        LanguageConstants.PLS_ENTER_FANCYRECPNO, this.getString(
                            R.string.please_enter_rcpt_no
                        )
                    )
                    binding.numberEt.requestFocus()
                    return@setOnEditorActionListener true
                }
                return@setOnEditorActionListener true
            }
            false
        }

        binding.numberEt.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (s?.isNotEmpty() == true) {
                    binding.numberEt.error = null
                }
            }

            override fun afterTextChanged(s: Editable?) {

            }
        })

        callNoticeSearchApi()
    }

    private fun callNoticeSearchApi() {
        if (isNetworkConnected()) {
            if (inputType == "Receipt") {
                callSearchUsingNoticeNo()

            } else if (inputType == "Vehicle") {
                callSearchUsingRcNo()
            }
        }else {
            validate(this, langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE, getString(
                    R.string.service_unavable_please_try)))
        }
    }

    /*
        Call search api using Rc no
     */
    private fun callSearchUsingRcNo() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getCheckpotsUsingVehicleNo(stateCode,vehReciptNo)

            //viewModel.getNoticeUsingRcNo("RC", inputValue)
        } catch (err: Exception) {
            err.printStackTrace()
        }
    }

    /*
        Call search api using notice no
     */
    private fun callSearchUsingNoticeNo() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getCheckpotsUsingReceiptNo(vehReciptNo)


        } catch (err: Exception) {
            err.printStackTrace()
        }
    }

    /*
        Validate entered data is valid or not
     */
    private fun validateData(): Boolean {
        val inputValue: String = binding.numberEt.text.toString().trim()
        if (inputType == "Receipt") {
            if (inputValue.isEmpty()) {
                binding.numberEt.error = langSession.getPrefsData(
                    LanguageConstants.PLS_ENTER_FANCYRECPNO, this.getString(
                        R.string.please_enter_rcpt_no
                    )
                )
                binding.numberEt.requestFocus()
                return true
            }else if (inputValue.length < 5) {
                binding.numberEt.error = langSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_RCPT_NO5_CHAR, this.getString(
                        R.string.please_enter5_char_rcpt_no
                    )
                )
                binding.numberEt.requestFocus()
                return true
            }
        }
        if (inputType == "Vehicle") {
            if (inputValue.isEmpty()) {
                binding.numberEt.error = langSession.getPrefsData(
                    LanguageConstants.LABEL_CHALLAN_PLEASE_ENTER_VEHICLE_NO, this.getString(
                        R.string.please_enter_vehicle_no
                    )
                )
                binding.numberEt.requestFocus()
                return true
            }else if (inputValue.length < 5) {

                binding.numberEt.error = langSession.getPrefsData(
                    LanguageConstants.PLEASE_ENTER_VEHICLE_NO5_CHAR, this.getString(
                        R.string.please_enter5_char_vehicle_no
                    )
                )

                binding.numberEt.requestFocus()
                return true
            }
        }

        return false
    }

    /*
    Check Network Connection
     */
    private fun isNetworkConnected(): Boolean {

        val connectivityManager =
            getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val activeNetwork = connectivityManager.activeNetwork
        val networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
        return networkCapabilities != null &&
                networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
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
            EchallanLanguageConstants.LABEL_CHALLAN_OK_DIALOG_TEXT, getString(
                R.string.ok_txt))
        txt_dialog.text = message
        val titleTv = d.findViewById(R.id.tv_title) as TextView
        titleTv.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_DIALOG_MPARIVAHAN,
            getString(R.string.app_name)
        )
        ok_button.setOnClickListener {
            d.dismiss()
            // finish()


        }
        d.show()
    }

}