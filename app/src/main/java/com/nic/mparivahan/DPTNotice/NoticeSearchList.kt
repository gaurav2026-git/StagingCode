package com.nic.mparivahan.DPTNotice

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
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
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.DPTNotice.DataClass.DPTNoticeDataModel
import com.nic.mparivahan.DPTNotice.Repository.DPTNoticeRepository
import com.nic.mparivahan.DPTNotice.Repository.DTPNoticeViewFactory
import com.nic.mparivahan.DPTNotice.Repository.DTPNoticeViewModel
import com.nic.mparivahan.DPTNotice.Services.NoticeService
import com.nic.mparivahan.Echallan.Adapter.NoticeSearchListAdapter
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityNoticeSearchListBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class NoticeSearchList : AppCompatActivity() {

    var inputValue: String = ""
    var inputType: String = ""
    private lateinit var binding: ActivityNoticeSearchListBinding
    lateinit var langSession: LanguageKeySession
    private lateinit var retrofitService: NoticeService
    private lateinit var viewModel: DTPNoticeViewModel
    private lateinit var adapter: NoticeSearchListAdapter
    private var noticeSearchArray = ArrayList<DPTNoticeDataModel>()
    var filteredList: ArrayList<DPTNoticeDataModel> = ArrayList()
    private val digit = "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890"
    private var serviceName: String = ""
    private var serviceCode: String = ""

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNoticeSearchListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@NoticeSearchList)
        inputValue = intent.getStringExtra(EchallanConstant.INPUT_VALUE)!!
        inputType = intent.getStringExtra(EchallanConstant.INPUT_TYPE)!!
        retrofitService = NoticeService.getInstanceForNotice(this)
        if (intent.hasExtra(EchallanConstant.SERV_NAME)) {
            serviceName = intent.getStringExtra(EchallanConstant.SERV_NAME)!!
            binding.titleTv.text = serviceName
        }
        if (intent.hasExtra(EchallanConstant.SERVICE_CODE)) {
            serviceCode = intent.getStringExtra(EchallanConstant.SERVICE_CODE)!!
        }
        if (Utility.isNotNullEmpty(serviceCode)) {
            if (serviceCode.equals("111", true)) {
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_STATUS_TITLE, getString(
                        R.string.challan_notice_status
                    )
                )
            } else if (serviceCode.equals("112", true)) {
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_PAYMENT_TITLE,
                    getString(R.string.challan_notice_payment_title)
                )
            } else if (serviceCode.equals("114", true)) {
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_DOWNLOAD_TITLE,
                    getString(R.string.challan_notice_download_title)
                )
            }
        }

        /*
            Setting up blank adapter
         */
        binding.noticeListRv.layoutManager = LinearLayoutManager(this)
        adapter =
            NoticeSearchListAdapter(
                this,
                noticeSearchArray,
                inputType,
                langSession,
                serviceName,
                serviceCode
            )
        binding.noticeListRv.adapter = adapter
        initUI()

        viewModel.dptNoticeListModel.observe(this) {
            try {
                binding.progressBar.visibility = View.GONE
                binding.noNoticeFoundTv.visibility = View.GONE
                binding.noticeListRv.visibility = View.VISIBLE
                //binding.totalNoticeCountTv.visibility = View.VISIBLE
                if (it!!.code.equals(EchallanConstant.STATUS_SUCCESS, true)) {
                    if (serviceName == EchallanConstant.VERIFY_PAYMENT_STATUS) {
                        filteredList = it.data
                        if (filteredList.size > 0) {
                            for (i in filteredList.indices) {
                                if (filteredList[i].payment_eligible == 0) {
                                    noticeSearchArray.add(filteredList[i])
                                }
                            }
                        }
                    } else {
                        noticeSearchArray = it.data
                    }

                    if (noticeSearchArray.size > 1) {
                        binding.totalNoticeCountTv.text =
                            getString(R.string.total_notices) + noticeSearchArray.size
                    } else {
                        binding.totalNoticeCountTv.text =
                            getString(R.string.total_notice) + ": " + noticeSearchArray.size
                    }

                    if (noticeSearchArray.size > 0) {
                        //binding.totalNoticeCountTv.visibility = View.VISIBLE
                        binding.noNoticeFoundTv.visibility = View.GONE
                        binding.noticeListRv.visibility = View.VISIBLE
                        adapter.addList(noticeSearchArray)

                    } else {
                        //binding.totalNoticeCountTv.visibility = View.GONE
                        binding.noNoticeFoundTv.visibility = View.VISIBLE
                        if (serviceName == EchallanConstant.VERIFY_PAYMENT_STATUS) {
                            binding.noNoticeFoundTv.text = getString(R.string.no_transcation_found)
                        }
                        binding.noticeListRv.visibility = View.GONE
                    }


                }
            } catch (err: Exception) {
                err.printStackTrace()
            }
        }

        viewModel.dptNoticeListErrorModel.observe(this) {
            binding.progressBar.visibility = View.GONE
            binding.noNoticeFoundTv.visibility = View.VISIBLE
            binding.noticeListRv.visibility = View.GONE
            binding.totalNoticeCountTv.visibility = View.GONE
        }

    }

    /*
     Declare all global variable
     */

    private fun initUI() {
        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }
        viewModel = ViewModelProvider(
            this,
            DTPNoticeViewFactory(DPTNoticeRepository(retrofitService))
        )[DTPNoticeViewModel::class.java]
        binding.numberEt.keyListener = DigitsKeyListener.getInstance(digit)
        binding.numberEt.setRawInputType(InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS)

        if (inputType.isNotEmpty()) {
            when (inputType) {
                EchallanConstant.NOTICE -> {
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(10))
                    binding.numberEt.hint = getString(R.string.enter_notice_number)
                }

                EchallanConstant.RC -> {
                    binding.numberEt.filters = arrayOf(InputFilter.LengthFilter(10))
                    binding.numberEt.hint = getString(R.string.enter_vehicle_number)

                }
            }
        }
        if (inputValue.isNotEmpty()) {
            binding.numberEt.setText(inputValue)
        }

        binding.searchTv.setOnClickListener {
            if (inputType == EchallanConstant.RC) {
                onBackPressed()
            } else if (inputType == EchallanConstant.NOTICE && !validateData()) {
                inputValue = binding.numberEt.text.toString().trim()
                callNoticeSearchApi()
            } else {
                binding.numberEt.error = getString(R.string.please_enter_notice_no)
                binding.numberEt.requestFocus()
                return@setOnClickListener
            }
        }

        binding.numberEt.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                if (inputType == EchallanConstant.RC) {
                    onBackPressed()
                } else if (inputType == EchallanConstant.NOTICE && !validateData()) {
                    inputValue = binding.numberEt.text.toString().trim()
                    callNoticeSearchApi()
                } else {
                    binding.numberEt.error = getString(R.string.please_enter_notice_no)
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
            if (inputType == EchallanConstant.NOTICE) {
                callSearchUsingNoticeNo()
            } else if (inputType == EchallanConstant.RC) {
                callSearchUsingRcNo()
            }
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

    /*
        Call search api using Rc no
     */
    private fun callSearchUsingRcNo() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getNoticeUsingRcNo(EchallanConstant.RC, inputValue)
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
            viewModel.getNoticeUsingNoticeNo(EchallanConstant.NOTICE, inputValue)
        } catch (err: Exception) {
            err.printStackTrace()
        }
    }

    /*
        Validate entered data is valid or not
     */
    private fun validateData(): Boolean {
        val inputValue: String = binding.numberEt.text.toString().trim()
        if (inputType == EchallanConstant.NOTICE) {
            if (inputValue.isEmpty()) {
                binding.numberEt.error = getString(R.string.please_enter_notice_no)
                binding.numberEt.requestFocus()
                return true
            } else if (inputValue.length < 5) {
                binding.numberEt.error = getString(R.string.enter_min_notice_no)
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