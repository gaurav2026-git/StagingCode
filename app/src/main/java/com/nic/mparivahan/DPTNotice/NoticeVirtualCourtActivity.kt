package com.nic.mparivahan.DPTNotice

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.DPTNotice.DataClass.NoticeCourtProceedingDataModel
import com.nic.mparivahan.DPTNotice.DataClass.NoticeCourtStatusModel
import com.nic.mparivahan.DPTNotice.DataClass.NoticeVirtualCourtModel
import com.nic.mparivahan.DPTNotice.Repository.DPTNoticeRepository
import com.nic.mparivahan.DPTNotice.Repository.DTPNoticeViewFactory
import com.nic.mparivahan.DPTNotice.Repository.DTPNoticeViewModel
import com.nic.mparivahan.DPTNotice.Services.NoticeService
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityNoticeVirtualCourtBinding
import com.nic.mparivahan.dlservices.utilities.Utility

class NoticeVirtualCourtActivity: AppCompatActivity() {

    lateinit var langSession: LanguageKeySession
    private lateinit var binding: ActivityNoticeVirtualCourtBinding
    private lateinit var retrofitService: NoticeService
    private lateinit var viewModel: DTPNoticeViewModel
    private var challanNo: String = ""
    private lateinit var dialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNoticeVirtualCourtBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@NoticeVirtualCourtActivity)
        if (intent != null && intent.hasExtra(EchallanConstant.CHALLAN_NO)){
            challanNo = intent.getIntExtra(EchallanConstant.CHALLAN_NO, 0).toString()
        }
        dialog = ProgressDialog(this)
        dialog.setMessage(langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_GETTING_DETAILS, "Getting details..."))
        dialog.setCanceledOnTouchOutside(false)
        dialog.setCancelable(false)
        initUI()

        viewModel.dptNoticeVirtualCourtModel.observe(this) {
            try {
                if (dialog.isShowing) {
                    dialog.dismiss()
                }
                if (it.code == 200){
                    if (it.result.size> 0) {
                        setData(it)
                    }else {
                        errorPopUp(this@NoticeVirtualCourtActivity, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE, getString(
                            R.string.service_unavable_please_try)))
                    }
                }
            }catch (err: Exception){
                err.printStackTrace()
                if (dialog.isShowing) {
                    dialog.dismiss()
                }
                errorPopUp(this@NoticeVirtualCourtActivity, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE, getString(
                    R.string.service_unavable_please_try)))
            }
        }

        viewModel.dptNoticeListErrorModel.observe(this) {
            if (dialog.isShowing) {
                dialog.dismiss()
            }
            errorPopUp(this@NoticeVirtualCourtActivity, langSession.getPrefsData(EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE, getString(
                R.string.service_unavable_please_try)))
        }
    }

    /*
        Setting Virtual Court Data
     */
    private fun setData(it: NoticeVirtualCourtModel?) {
        if (it!!.result.size> 0){
            val courtData: NoticeCourtStatusModel = it.result[0]

            if (Utility.isNotNullEmpty(courtData.challan_no))
                binding.challanNoValueTv.text = courtData.challan_no.toString()
            if (Utility.isNotNullEmpty(courtData.amount))
                binding.amountValueTv.text = courtData.amount.toString()
            if (Utility.isNotNullEmpty(courtData.court_name))
                binding.courtNameValueTv.text = courtData.court_name
            if (Utility.isNotNullEmpty(courtData.court_address))
                binding.courtAddValueTv.text = courtData.court_address
            if (Utility.isNotNullEmpty(courtData.forword_date))
                binding.sendToCourtValueTv.text = courtData.forword_date
        }

        if (it.proceeding_data.size > 0){
            binding.proceedingDataLl.visibility = View.VISIBLE
            binding.tvProcessData.visibility = View.VISIBLE
            binding.tvStatusVirtCourt.visibility = View.VISIBLE
            binding.partyNameLl.visibility = View.VISIBLE
            binding.fineImposedLl.visibility = View.VISIBLE

            val proceedingData: NoticeCourtProceedingDataModel = it.proceeding_data[0]
            if (Utility.isNotNullEmpty(proceedingData.date_of_proceeding))
                binding.proceedingDateValueTv.text = proceedingData.date_of_proceeding
            if (Utility.isNotNullEmpty(proceedingData.fine_imposed))
                binding.fineImposedValueTv.text = proceedingData.fine_imposed
            if (Utility.isNotNullEmpty(proceedingData.party_name))
                binding.partyNameValueTv.text = proceedingData.party_name
        }else {
            binding.proceedingDataLl.visibility = View.GONE
            binding.tvProcessData.visibility = View.GONE
            binding.tvStatusVirtCourt.visibility = View.GONE
            binding.partyNameLl.visibility = View.GONE
            binding.fineImposedLl.visibility = View.GONE
        }


    }

    /*

     */
    private fun initUI() {
        binding.topHolder.mvvmBack.setOnClickListener{
            onBackPressed()
        }
        retrofitService = NoticeService.getInstanceForNotice(this)
        viewModel = ViewModelProvider(
            this,
            DTPNoticeViewFactory(DPTNoticeRepository(retrofitService))
        )[DTPNoticeViewModel::class.java]

        if (Utility.isNotNullEmpty(challanNo)) {
            getVirtualCourtData()
        }
    }

    private fun getVirtualCourtData() {
        try {
            if (dialog.isShowing){
                dialog.dismiss()
            }
            dialog.show()
            viewModel.getVirtualCourtData(challanNo)
        }catch (err: Exception){
            err.printStackTrace()
            if (dialog.isShowing){
                dialog.dismiss()
            }
        }
    }

    fun errorPopUp(context: Context, message: String?)
    {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView

        val parivahan = d.findViewById(R.id.tv_title) as TextView

        txt_dialog.text = message
        ok_button.setOnClickListener {
            d.dismiss()
            finish()
        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }
}