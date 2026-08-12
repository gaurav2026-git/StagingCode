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
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat.getColor
import androidx.core.content.ContextCompat.getDrawable
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.DPTNotice.DataClass.DPTNoticeDataModel
import com.nic.mparivahan.DPTNotice.Repository.DPTNoticeRepository
import com.nic.mparivahan.DPTNotice.Repository.DTPNoticeViewFactory
import com.nic.mparivahan.DPTNotice.Repository.DTPNoticeViewModel
import com.nic.mparivahan.DPTNotice.Services.NoticeService
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.EchallanNew.Adapter.NoticeChallanRcAdapter
import com.nic.mparivahan.Echallan.EchallanNew.Adapter.NoticeSearchListAdapter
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
import com.nic.mparivahan.databinding.NoticeChallanVehicleSearchListBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class NoticeChallanVehicleSearchList : AppCompatActivity() {

    private lateinit var binding: NoticeChallanVehicleSearchListBinding
    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel
    lateinit var langSession: LanguageKeySession

    //For Challan
    var pendingChallanList: ArrayList<ChallanListResultModal> = ArrayList()
    var disposeChallanList: ArrayList<ChallanListResultModal> = ArrayList()
    var allChallanList: ArrayList<ChallanListResultModal> = ArrayList()

    //For Notice
    var pendingNoticeList: ArrayList<DPTNoticeDataModel> = ArrayList()
    var disposeNoticeList: ArrayList<DPTNoticeDataModel> = ArrayList()

    var tabClicked: Int = 0
    var allTotalChallanListCount: Int = 0
    var pendingTotalChallanListCount: Int = 0
    var disposeTotalChallanListCount: Int = 0
    var totalNoticeListCount: Int = 0
    var pendingTotalNoticeListCount: Int = 0
    var disposeTotalNoticeListCount: Int = 0

    var inputValue: String = ""
    var inputType: String = ""
    var engineNo: String = ""
    var chassisNo: String = ""

    private lateinit var adapter: NoticeChallanRcAdapter

    //For Notice
    private lateinit var noticeService: NoticeService
    private lateinit var noticeViewModel: DTPNoticeViewModel
    private lateinit var noticeAdapter: NoticeSearchListAdapter
    private var noticeSearchArray = ArrayList<DPTNoticeDataModel>()
    var filteredList: ArrayList<DPTNoticeDataModel> = ArrayList()
    private var serviceCode: String = ""
    private var serviceName: String = ""

    private var challanNo = ""
    private var stateCodeValue = ""
    private var challanStateCdValue = ""
    private var selectedChallanNo: String = ""
    private lateinit var viewModelAddMob: VahanProViewModle
    private lateinit var retrofitServiceAddMob: VahanProService
    private lateinit var sessionManager: UserSessionManager
    lateinit var viewModelv1: VahanProViewModle
    lateinit var proservice: VahanProService
    var rcNo = ""
    var d: Dialog? = null

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = NoticeChallanVehicleSearchListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        sessionManager = UserSessionManager(this@NoticeChallanVehicleSearchList)
        if (intent.hasExtra(EchallanConstant.SERVICE_CODE)) {
            serviceCode = intent.getStringExtra(EchallanConstant.SERVICE_CODE)!!
        }
        if (intent.hasExtra(EchallanConstant.SERVICE_NAME)) {
            serviceName = intent.getStringExtra(EchallanConstant.SERVICE_NAME)!!
        }
        langSession = LanguageKeySession(this@NoticeChallanVehicleSearchList)
        inputValue = intent.getStringExtra(EchallanConstant.INPUT_VALUE)!!
        inputType = intent.getStringExtra(EchallanConstant.INPUT_TYPE)!!
        if (intent.hasExtra(EchallanConstant.INPUT_ENGINE_NO)) {
            engineNo = intent.getStringExtra(EchallanConstant.INPUT_ENGINE_NO)!!
        }
        if (intent.hasExtra(EchallanConstant.INPUT_CHASSIS_NO)) {
            chassisNo = intent.getStringExtra(EchallanConstant.INPUT_CHASSIS_NO)!!
        }
        d = Dialog(this)
        retrofitService = SearchChallanService.getInstanceForEchallan(this)
        retrofitServiceAddMob = VahanProService.getInstance(this)
        noticeService = NoticeService.getInstanceForNotice(this)
        proservice = VahanProService.getInstance(this)
        if (Utility.isNotNullEmpty(serviceCode)) {
            if (serviceCode.equals("111", true)) {
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_STATUS_TITLE, getString(
                        R.string.challan_notice_status
                    )
                )
            } else if (serviceCode.equals("112", true)) {
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_PAYMENT_TITLE, getString(
                        R.string.challan_notice_payment_title
                    )
                )
            } else if (serviceCode.equals("114", true)) {
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_ECHALLAN_DOWNLOAD_TITLE, getString(
                        R.string.challan_notice_download_title
                    )
                )
            } else if (serviceCode.equals("115", true)) {
                binding.tabBarLl.visibility = View.GONE
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    LanguageConstants.View_Payment_Receipt,
                    getString(R.string.view_payment_receipt)
                )
            } else if (serviceCode.equals("113", true)) {
                binding.tabBarLl.visibility = View.GONE
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_VERIFY_PAYMENT_STATUS,
                    getString(R.string.verify_challan_payment)
                )
            }
        }

        /*
            Setting up blank adapter
         */
        binding.noticeListRv.layoutManager = LinearLayoutManager(this)
        noticeAdapter = NoticeSearchListAdapter(
            this,
            noticeSearchArray,
            inputType,
            langSession,
            "",
            serviceCode
        )
        binding.noticeListRv.adapter = noticeAdapter

        binding.challanListRv.layoutManager = LinearLayoutManager(this)
        adapter = NoticeChallanRcAdapter(
            this@NoticeChallanVehicleSearchList,
            arrayListOf(),
            0,
            inputType, langSession, serviceCode, this@NoticeChallanVehicleSearchList, chassisNo
        )

        binding.challanListRv.adapter = adapter

        initUI()

        viewModel.allChallanListSuccessModal.observe(this) {
            try {
                when {
                    it!!.statusCode == "MPR001" -> {
                        allChallanList = it.result
                        allTotalChallanListCount = allChallanList.size

                        for (i in allChallanList.indices) {
                            if (serviceCode.equals("115", true)) {
                                if (allChallanList[i].status.equals("Disposed", true) || allChallanList[i].status.equals("Cash", true)) {
                                    disposeChallanList.add(allChallanList[i])
                                }
                            } else if (serviceCode.equals("113", true)) {
                                if (allChallanList[i].status.equals("Pending", true)) {
                                    pendingChallanList.add(allChallanList[i])
                                }
                            } else {
                                if (allChallanList[i].status.equals("Pending", true)) {
                                    pendingChallanList.add(allChallanList[i])
                                } else if (allChallanList[i].status.equals("Disposed", true) || allChallanList[i].status.equals("Cash", true)) {
                                    disposeChallanList.add(allChallanList[i])
                                }
                            }

                        }

                        if (pendingChallanList.size > 0) {
                            pendingTotalChallanListCount = pendingChallanList.size
                        }

                        if (disposeChallanList.size > 0) {
                            disposeTotalChallanListCount = disposeChallanList.size
                        }

                        Log.d("Disposed List Count", disposeTotalChallanListCount.toString())
                        if (tabClicked == 0 && binding.tabBarLl.visibility == View.VISIBLE) {
                            val totalCount = allTotalChallanListCount + totalNoticeListCount
                            binding.totalChallanCountTv.text = "Total Challan/Notice: $totalCount"
                            retrieveList(allChallanList)
                        } else if (serviceCode.equals("115", true)) {
                            val totalCount = disposeTotalChallanListCount + totalNoticeListCount
                            binding.totalChallanCountTv.text = "Total Challan/Notice: $totalCount"
                            retrieveList(disposeChallanList)
                        } else if (serviceCode.equals("113", true)) {
                            val totalCount = pendingTotalChallanListCount + totalNoticeListCount
                            binding.totalChallanCountTv.text = "Total Challan/Notice: $totalCount"
                            retrieveList(pendingChallanList)
                        }

                        //isLoading = false
                        if (binding.progressBar.isVisible) {
                            binding.progressBar.visibility = View.GONE
                        }

                        if (tabClicked == 0 && binding.tabBarLl.visibility == View.VISIBLE) {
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
            pendingChallanList.clear()
            checkAllListSize()
            validate(
                this,
                langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                    getString(R.string.service_unavable_please_try)
                )
            )
        }

        noticeViewModel.dptNoticeListModel.observe(this) {
            try {
                binding.progressBar.visibility = View.GONE
                binding.noticeListRv.visibility = View.VISIBLE
                if (it!!.code.equals(EchallanConstant.STATUS_SUCCESS, true)) {
                    if (serviceCode.equals("113", true)) {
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

                    totalNoticeListCount = noticeSearchArray.size

                    val totalCount = allTotalChallanListCount + totalNoticeListCount
                    binding.totalChallanCountTv.text = "Total Challan/Notice: $totalCount"

                    for (i in noticeSearchArray.indices) {
                        if (noticeSearchArray[i].status.equals("Pending", true)) {
                            pendingNoticeList.add(noticeSearchArray[i])
                        } else if (noticeSearchArray[i].status.equals("Disposed", true) || noticeSearchArray[i].status.equals("Cash", true)) {
                            disposeNoticeList.add(noticeSearchArray[i])
                        }
                    }

                    if (pendingNoticeList.size > 0) {
                        pendingTotalNoticeListCount = pendingNoticeList.size
                    }

                    if (disposeNoticeList.size > 0) {
                        disposeTotalNoticeListCount = disposeNoticeList.size
                    }
                    if (noticeSearchArray.size > 0) {
                        binding.noticeListRv.visibility = View.VISIBLE
                        noticeAdapter.addList(noticeSearchArray)

                    } else {
                        /*if (serviceName == EchallanConstant.VERIFY_PAYMENT_STATUS) {
                            binding.noNoticeFoundTv.text = getString(R.string.no_transcation_found)
                        }*/
                        binding.noticeListRv.visibility = View.GONE
                    }
                    checkAllListSize()

                }
            } catch (err: Exception) {
                err.printStackTrace()
                checkAllListSize()
            }
        }

        noticeViewModel.dptNoticeListErrorModel.observe(this) {
            binding.progressBar.visibility = View.GONE
            binding.noticeListRv.visibility = View.GONE
            checkAllListSize()
        }

        viewModel.challanPdfData.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE

            if (it.statusCode == "EPAY001") {
                val receiptUrl: String = if (serviceCode.equals("114", true)) {
                    it.challanPrintUrl
                } else {
                    it.receiptPrintUrl
                }
                if (Utility.isNotNullEmpty(receiptUrl)) {
                    //val decryptValue = AES.decrypt(receiptUrl, EchallanConstant.DECRYPT)
                    val intent =
                        Intent(this@NoticeChallanVehicleSearchList, PrintChallanWebView::class.java)
                    if (serviceCode.equals("114", true)) {
                        intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, receiptUrl)
                        intent.putExtra(EchallanConstant.CHALLAN_RECEIPT_URL, "")
                        intent.putExtra(EchallanConstant.FROM_ACTIVITY, "printChallan")
                    } else if (serviceCode.equals("115", true)) {
                        intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, "")
                        intent.putExtra(EchallanConstant.CHALLAN_RECEIPT_URL, receiptUrl)
                        intent.putExtra(EchallanConstant.FROM_ACTIVITY, "printReceiptActivity")
                    }
                    intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallanNo)
                    startActivity(intent)
                } else {
                    Toast.makeText(
                        this@NoticeChallanVehicleSearchList,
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

    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        )[EchallanViewModel::class.java]

        noticeViewModel = ViewModelProvider(
            this,
            DTPNoticeViewFactory(DPTNoticeRepository(noticeService))
        )[DTPNoticeViewModel::class.java]

        viewModelAddMob = ViewModelProvider(
            this,
            VahanProViewFactory(VahanProRespository(retrofitServiceAddMob))
        )[VahanProViewModle::class.java]
        viewModelv1 =
            ViewModelProvider(
                this,
                VahanProViewFactory(VahanProRespository(proservice))
            )[VahanProViewModle::class.java]
        binding.allTv.setOnClickListener {
            tabClicked = 0
            binding.allTv.background = getDrawable(
                this@NoticeChallanVehicleSearchList,
                R.drawable.rectangle_bg_15_with_two_corner
            )

            binding.pendingTv.background = getDrawable(
                this@NoticeChallanVehicleSearchList,
                R.drawable.rectanlge_without_corner_unselected
            )
            binding.disposeTv.background = getDrawable(
                this@NoticeChallanVehicleSearchList,
                R.drawable.rectangle_bg_two_corner_right
            )
            binding.allTv.setTextColor(
                getColor(
                    this@NoticeChallanVehicleSearchList,
                    R.color.white
                )
            )
            binding.disposeTv.setTextColor(
                getColor(
                    this@NoticeChallanVehicleSearchList,
                    R.color.dove_grey
                )
            )

            binding.pendingTv.setTextColor(
                getColor(
                    this@NoticeChallanVehicleSearchList,
                    R.color.dove_grey
                )
            )

            retrieveList(allChallanList)
            updateNoticeList(noticeSearchArray)
            checkAllListSize()
        }

        binding.pendingTv.setOnClickListener {
            tabClicked = 1
            binding.allTv.background = getDrawable(
                this@NoticeChallanVehicleSearchList,
                R.drawable.rectangle_bg_two_corner_left_crystal_white
            )
            binding.pendingTv.background = getDrawable(
                this@NoticeChallanVehicleSearchList,
                R.drawable.rectangle_without_corner_selected
            )
            binding.disposeTv.background = getDrawable(
                this@NoticeChallanVehicleSearchList,
                R.drawable.rectangle_bg_two_corner_right
            )
            binding.pendingTv.setTextColor(
                getColor(
                    this@NoticeChallanVehicleSearchList,
                    R.color.white
                )
            )
            binding.disposeTv.setTextColor(
                getColor(
                    this@NoticeChallanVehicleSearchList,
                    R.color.dove_grey
                )
            )
            binding.allTv.setTextColor(
                getColor(
                    this@NoticeChallanVehicleSearchList,
                    R.color.dove_grey
                )
            )
            retrieveList(pendingChallanList)
            updateNoticeList(pendingNoticeList)
            checkAllListSize()
        }

        binding.disposeTv.setOnClickListener {
            tabClicked = 2
            binding.disposeTv.background = getDrawable(
                this@NoticeChallanVehicleSearchList,
                R.drawable.rectangle_bg_15_right_dodger_blue
            )
            binding.allTv.background = getDrawable(
                this@NoticeChallanVehicleSearchList,
                R.drawable.rectangle_bg_two_corner_left_crystal_white
            )
            binding.pendingTv.background = getDrawable(
                this@NoticeChallanVehicleSearchList,
                R.drawable.rectangle_without_corner_left_unselected
            )

            binding.allTv.setTextColor(
                getColor(
                    this@NoticeChallanVehicleSearchList,
                    R.color.dove_grey
                )
            )
            binding.pendingTv.setTextColor(
                getColor(
                    this@NoticeChallanVehicleSearchList,
                    R.color.dove_grey
                )
            )
            binding.disposeTv.setTextColor(
                getColor(
                    this@NoticeChallanVehicleSearchList,
                    R.color.white
                )
            )

            retrieveList(disposeChallanList)
            updateNoticeList(disposeNoticeList)
            checkAllListSize()
        }

        callApi()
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
                validate(
                    this,
                    langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                        getString(R.string.service_unavable_please_try)
                    )
                )
            }
        } else {
            getAllSearchChallan()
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

    private fun getAllSearchChallan() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getChallanListForAll(
                this@NoticeChallanVehicleSearchList,
                inputType,
                inputValue,
                1,
                engineNo,
                chassisNo
            )
            noticeViewModel.getNoticeUsingRcNo(EchallanConstant.RC, inputValue)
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
    private fun checkAllListSize() {
        var challanCountValue = 0
        var noticeCountValue = 0
        when (tabClicked) {
            0 -> {
                challanCountValue = allTotalChallanListCount
                noticeCountValue = totalNoticeListCount
            }

            1 -> {
                challanCountValue = pendingTotalChallanListCount
                noticeCountValue = pendingTotalNoticeListCount
            }

            2 -> {
                challanCountValue = disposeTotalChallanListCount
                noticeCountValue = disposeTotalNoticeListCount
            }
        }
        val totalCount = challanCountValue + noticeCountValue
        if (challanCountValue == 0) {
            binding.challanDetailsTv.visibility = View.GONE
        } else {
            binding.challanDetailsTv.visibility = View.VISIBLE
        }

        if (noticeCountValue == 0) {
            binding.noticeDetailsTv.visibility = View.GONE
        } else {
            binding.noticeDetailsTv.visibility = View.VISIBLE
        }
        binding.totalChallanCountTv.text = "Total Challan/Notice: $totalCount"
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

    @SuppressLint("NotifyDataSetChanged")
    private fun updateNoticeList(list: ArrayList<DPTNoticeDataModel>) {
        noticeAdapter.apply {
            addList(list)
            notifyDataSetChanged()
        }
    }

    @SuppressLint("HardwareIds")
    fun fetchMobileNo(vehicleNo: String, challanNoValue: String, challanStateCd: String) {
        try {
            challanNo = challanNoValue
            stateCodeValue = vehicleNo.trim().substring(0, 2)
            challanStateCdValue = challanStateCd
            rcNo = vehicleNo
            binding.progressBar.visibility = View.VISIBLE
            if (stateCodeValue.equals("AP", true)) {
                callChallanPdfAPI(challanNoValue, "", "")
            } else {
                Log.d("Input Type", inputType + "a")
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

    fun callChallanPdfAPI(challanNo: String, otp: String, otpId: String) {
        try {
            selectedChallanNo = challanNo
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getChallanPdfData(
                this@NoticeChallanVehicleSearchList,
                challanNo, otp, otpId, challanStateCdValue, rcNo, "62", chassisNo
            )
        } catch (e: Exception) {
            e.printStackTrace()
            binding.progressBar.visibility = View.GONE
        }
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

    /*
    PopUp for entering chassis no
     */
    @SuppressLint("SetTextI18n", "HardwareIds")
    fun popUpForEnterChassisNo() {
        val d = Dialog(this@NoticeChallanVehicleSearchList)
        d.setContentView(R.layout.dialog_enter_chassis_no_new)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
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