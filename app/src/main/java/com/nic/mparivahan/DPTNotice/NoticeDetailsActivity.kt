package com.nic.mparivahan.DPTNotice

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.DPTNotice.DataClass.DPTNoticeDataModel
import com.nic.mparivahan.DPTNotice.Repository.DPTNoticeRepository
import com.nic.mparivahan.DPTNotice.Repository.DTPNoticeViewFactory
import com.nic.mparivahan.DPTNotice.Repository.DTPNoticeViewModel
import com.nic.mparivahan.DPTNotice.Services.NoticeService
import com.nic.mparivahan.Echallan.DTPNoticePaymentWebView
import com.nic.mparivahan.Echallan.DTPNoticeVerifyWebView
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.databinding.ActivityNoticeDetailsBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class NoticeDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNoticeDetailsBinding
    lateinit var langSession: LanguageKeySession
    private var inputType: String = ""
    var selectedNoticeData: DPTNoticeDataModel? = null
    private lateinit var retrofitService: NoticeService
    private lateinit var viewModel: DTPNoticeViewModel
    private lateinit var dialog: ProgressDialog
    private var serviceName: String = ""
    private var serviceCode : String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNoticeDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@NoticeDetailsActivity)
        selectedNoticeData = intent.getParcelableExtra(EchallanConstant.SELECTED_DATA)
        inputType = intent.getStringExtra(EchallanConstant.INPUT_TYPE)!!
        retrofitService = NoticeService.getInstanceForNotice(this)
        dialog = ProgressDialog(this)
        dialog.setMessage(langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_GETTING_DETAILS, "Getting details..."))
        dialog.setCanceledOnTouchOutside(false)
        dialog.setCancelable(false)
        if (intent.hasExtra(EchallanConstant.SERV_NAME)){
            serviceName = intent.getStringExtra(EchallanConstant.SERV_NAME)!!
        }
        if (intent.hasExtra(EchallanConstant.SERVICE_CODE)) {
            serviceCode = intent.getStringExtra(EchallanConstant.SERVICE_CODE)!!
        }
        initUI()

        viewModel.dptNoticeVerifyPaymentModal.observe(this) {
            try {
                if (dialog.isShowing)
                    dialog.dismiss()

                if (it.status.equals(EchallanConstant.STATUS_SUCCESS, true)){
                    val intent = Intent(
                        this@NoticeDetailsActivity,
                        DTPNoticeVerifyWebView::class.java
                    )
                    intent.putExtra(EchallanConstant.PGI_URL, it.pgiUrl)
                    intent.putExtra(EchallanConstant.FROM_ACTIVITY, "noticeDetails")
                    intent.putExtra(EchallanConstant.SEARCHTYPE, serviceName)
                    intent.putExtra(EchallanConstant.SERVICE_CODE, serviceCode)
                    startActivity(intent)
                    finish()
                }else if (it?.status.equals(EchallanConstant.STATUS_ERROR, true)) {
                    paymentErrorMsg(this,  it?.message)
                }
            }catch (e: Exception){
                e.printStackTrace()
                if (dialog.isShowing)
                    dialog.dismiss()
            }
        }

        viewModel.dptNoticeListErrorModel.observe(this) {
            if (dialog.isShowing)
                dialog.dismiss()
        }

    }

    /*
        Declare global variable
     */
    private fun initUI() {
        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }
        viewModel = ViewModelProvider(
            this,
            DTPNoticeViewFactory(DPTNoticeRepository(retrofitService))
        )[DTPNoticeViewModel::class.java]
        binding.downloadNoticeTv.setOnClickListener{
            val intent = Intent(this@NoticeDetailsActivity, DownloadNoticeActivity::class.java)
            intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, selectedNoticeData?.pdf_url)
            intent.putExtra(EchallanConstant.CHALLAN_NO, selectedNoticeData?.doc_no)
            intent.putExtra(EchallanConstant.FROM_ACTIVITY, "noticeDetailsActivity")
            startActivity(intent)
        }

        if (Utility.isNotNullEmpty(serviceCode)) {
            if (serviceCode.equals("111", true) || serviceCode.equals("112", true) || serviceCode.equals("112", true)) {
                binding.topHolder.vahanServiceLable.text = langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_NOTICE_DETAILS, getString(
                        R.string.notice_details
                    )
                )
            }
        }

        if (Utility.isNotNullEmpty(serviceCode) && serviceCode == "111") {
            binding.payNowTv.visibility = View.INVISIBLE
        }

        binding.payNowTv.setOnClickListener {
            when(selectedNoticeData!!.payment_eligible){
                2 -> {
                    if(selectedNoticeData?.vcourt_eligible == 1){
                        val intent = Intent(this, NoticeVirtualCourtActivity::class.java)
                        intent.putExtra(EchallanConstant.CHALLAN_NO, selectedNoticeData?.challan_no)
                        startActivity(intent)
                    }else if (selectedNoticeData?.status_txt!!.isNotEmpty()) {
                        confirmPopUp(this@NoticeDetailsActivity, selectedNoticeData?.status_txt, 0)
                    }
                }

                0 -> {
                    confirmPopUp(this@NoticeDetailsActivity, langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_PAYMENT_VERIFICATION, getString(R.string.payment_verification_in_progress)), 1)

                }

                1 -> {
                    val intent =
                        Intent(this@NoticeDetailsActivity, DTPNoticePaymentWebView::class.java)
                    intent.putExtra(EchallanConstant.SELECTED_DATA, selectedNoticeData)
                    intent.putExtra(EchallanConstant.TYPE, inputType)
                    intent.putExtra(EchallanConstant.SERVICE_CODE, serviceCode)
                    startActivity(intent)
                }
            }
        }
        try {
            if (Utility.isNotNullEmpty(selectedNoticeData!!.owner_name))
                binding.ownerNameValue.text = selectedNoticeData!!.owner_name
            if (Utility.isNotNullEmpty(selectedNoticeData!!.doc_no))
                binding.dlRcValue.text = selectedNoticeData!!.doc_no
            binding.challanValue.text = selectedNoticeData!!.challan_no.toString()
            if (Utility.isNotNullEmpty(selectedNoticeData!!.date_time))
                binding.challanDateValue.text = selectedNoticeData!!.date_time
            if (Utility.isNotNullEmpty(selectedNoticeData!!.status))
                binding.paymentStatusValue.text = selectedNoticeData!!.status
            binding.amountValue.text = selectedNoticeData!!.amount.toString()

            if (Utility.isNotNullEmpty(selectedNoticeData!!.offence_name))
                binding.offenceValue.text = selectedNoticeData!!.offence_name

            if (Utility.isNotNullEmpty(selectedNoticeData!!.payment_eligible)){
                when(selectedNoticeData!!.payment_eligible){
                    0 -> {
                        binding.payNowTv.text = langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_VERIFY_PAYMENT, getString(
                                R.string.verify_payment))
                    }
                    1 -> {
                        binding.payNowTv.text = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PAY_NOW, getString(R.string.pay_now))

                    }
                    2 -> {
                        binding.payNowTv.text = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_PAY_STATUS, getString(R.string.status))

                    }
                }
            }else {
                binding.payNowTv.visibility = View.INVISIBLE
            }

            if (Utility.isNotNullEmpty(selectedNoticeData!!.pdf_url))
                binding.downloadNoticeTv.visibility = View.VISIBLE
            else
                binding.downloadNoticeTv.visibility = View.GONE

            if (selectedNoticeData!!.state_cd.isNotEmpty()) {
                binding.stateValue.text =
                    VContant.createStateList(selectedNoticeData!!.state_cd).toString().trim()
            }
        }catch (err: Exception) {
            err.printStackTrace()
        }
    }

    private fun confirmPopUp(context: Context, message: String?, fromVerifyPayment: Int) {
        val d = Dialog(context)
        d.setContentView(R.layout.confirm_echallan_msg_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val pop_up_close = d.findViewById(R.id.pop_up_close) as TextView
        val process = d.findViewById(R.id.process) as TextView
        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val close = d.findViewById(R.id.close) as TextView
        val btnHolderLl = d.findViewById(R.id.btnHolderLl) as LinearLayout

        val parivahan = d.findViewById(R.id.titleTv) as TextView

        parivahan.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_DIALOG_MPARIVAHAN,
            getString(R.string.app_name)
        )
        txt_dialog.text = message
        //close.text = getString(R.string.ok_text)
        close.text = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_OK_DIALOG_TEXT, getString(R.string.ok_txt))


        close.setOnClickListener {
            d.dismiss()
            if (fromVerifyPayment == 1){
                callVerifyPayment()
            }
        }


        d.show()
    }

    private fun callVerifyPayment() {
        try {
            dialog.show()
            viewModel.getVerifyPaymentStatus(selectedNoticeData!!.challan_no.toString())
        }catch (e: Exception){
            e.printStackTrace()
        }
    }

    private fun paymentErrorMsg(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.confirm_echallan_msg_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val close = d.findViewById(R.id.close) as TextView

        txt_dialog.text = message
        //close.text = getString(R.string.ok_text)
        close.text = langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_OK_DIALOG_TEXT, getString(R.string.ok_txt))

        val titleTv = d.findViewById(R.id.titleTv) as TextView
        titleTv.text = langSession.getPrefsData(
            EchallanLanguageConstants.LABEL_CHALLAN_DIALOG_MPARIVAHAN,
            getString(R.string.app_name)
        )
        close.setOnClickListener {
            d.dismiss()
            val intent = Intent(this, NoticeSearch::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }

        d.show()
    }


}