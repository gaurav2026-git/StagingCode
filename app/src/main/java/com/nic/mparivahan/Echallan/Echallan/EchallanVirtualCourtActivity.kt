package com.nic.mparivahan.Echallan

import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageChange.Companion.virtualCourtActivity
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Model.VirtualChallanResultModel
import com.nic.mparivahan.Echallan.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.Repository.EchallanRepository
import com.nic.mparivahan.Echallan.Repository.EchallanViewFactory
import com.nic.mparivahan.Echallan.Repository.EchallanViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.databinding.ActivityEchallanVirtualCourtBinding
import com.nic.mparivahan.dlservices.utilities.Utility


class EchallanVirtualCourtActivity : AppCompatActivity() {

    private var challanNo: String = ""
    private lateinit var binding: ActivityEchallanVirtualCourtBinding
    private lateinit var dialog: ProgressDialog

    //lateinit var session: LanguageKeySession
    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel

    lateinit var langSession: LanguageKeySession

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_echallan_virtual_court)
        binding = ActivityEchallanVirtualCourtBinding.inflate(layoutInflater)
        setContentView(binding.root)
        langSession = LanguageKeySession(this@EchallanVirtualCourtActivity)
        virtualCourtActivity(this, binding)
        retrofitService = SearchChallanService.getInstanceForEchallan(this)

        if (intent != null && intent.hasExtra(EchallanConstant.CHALLAN_NO)) {
            challanNo = intent.getStringExtra(EchallanConstant.CHALLAN_NO)!!
        }

        dialog = ProgressDialog(this)
        dialog.setMessage(
            langSession.getPrefsData(
                EchallanLanguageConstants.LABEL_CHALLAN_GETTING_DETAILS,
                "Getting details..."
            )
        )
        dialog.setCanceledOnTouchOutside(false)
        dialog.setCancelable(false)

        initView()
        if (Utility.isNotNullEmpty(challanNo)) {
            getVirtualCourtData()
        }

        viewModel.virtualCourtSuccessModel.observe(this) {
            try {
                if (dialog.isShowing) {
                    dialog.dismiss()
                }
                if (Utility.isNotNullEmpty(it.status) && it?.status.equals(EchallanConstant.STATUS_SUCCESS, true)) {
                    val result = it!!.result
                    setData(result)
                } else {
                    errorPopUp(
                        this@EchallanVirtualCourtActivity,
                        langSession.getPrefsData(
                            EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                            getString(R.string.service_unavable_please_try)
                        )
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
                if (dialog.isShowing) {
                    dialog.dismiss()
                }
                errorPopUp(
                    this@EchallanVirtualCourtActivity,
                    langSession.getPrefsData(
                        EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                        getString(R.string.service_unavable_please_try)
                    )
                )
            }
        }

        viewModel.virtualCourtErrorModel.observe(this) {
            if (dialog.isShowing) {
                dialog.dismiss()
            }
            errorPopUp(
                this@EchallanVirtualCourtActivity,
                langSession.getPrefsData(
                    EchallanLanguageConstants.LABEL_CHALLAN_RECORD_NOT_AVAILABLE,
                    getString(R.string.service_unavable_please_try)
                )
            )

        }
    }

    private fun initView() {
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        ).get(EchallanViewModel::class.java)
        binding.topHolder.mvvmBack.setOnClickListener { onBackPressed() }
        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.titleTv.visibility = View.GONE
    }

    private fun getVirtualCourtData() {
        try {
            if (dialog.isShowing) {
                dialog.dismiss()
            }
            dialog.show()
            viewModel.getEchallanVirtualData(this@EchallanVirtualCourtActivity, challanNo)
        } catch (e: Exception) {
            e.printStackTrace()
            if (dialog.isShowing) {
                dialog.dismiss()
            }
        }
    }

    private fun setData(result: VirtualChallanResultModel) {
        if (Utility.isNotNullEmpty(result.challan_no)) {
            binding.challanNoValueTv.text = result.challan_no
        }

        if (Utility.isNotNullEmpty(result.amount))
            binding.amountValueTv.text = result.amount

        if (Utility.isNotNullEmpty(result.court_address))
            binding.courtAddValueTv.text = result.court_address

        if (Utility.isNotNullEmpty(result.court_name))
            binding.courtNameValueTv.text = result.court_name

        if (Utility.isNotNullEmpty(result.forword_date))
            binding.sendToCourtValueTv.text = result.forword_date

        if (Utility.isNotNullEmpty(result.proceeding_data) && Utility.isNotNullEmpty(result.proceeding_data.date_of_proceeding)) {
            binding.proceedingDataLl.visibility = View.VISIBLE
            binding.tvProcessData.visibility = View.VISIBLE
            binding.tvStatusVirtCourt.visibility = View.VISIBLE
            binding.partyNameLl.visibility = View.VISIBLE
            binding.fineImposedLl.visibility = View.VISIBLE
            val proceedingData = result.proceeding_data

            if (Utility.isNotNullEmpty(proceedingData.date_of_proceeding))
                binding.proceedingDateValueTv.text = proceedingData.date_of_proceeding

            if (Utility.isNotNullEmpty(proceedingData.fine_imposed))
                binding.fineImposedValueTv.text = proceedingData.fine_imposed

            if (Utility.isNotNullEmpty(proceedingData.party_name))
                binding.partyNameValueTv.text = proceedingData.party_name
        } else {
            binding.proceedingDataLl.visibility = View.GONE
            binding.tvProcessData.visibility = View.GONE
            binding.tvStatusVirtCourt.visibility = View.GONE
            binding.partyNameLl.visibility = View.GONE
            binding.fineImposedLl.visibility = View.GONE
        }

        if (Utility.isNotNullEmpty(result.contested_data) && Utility.isNotNullEmpty(result.contested_data.challan_no)) {
            binding.contestedDataLl.visibility = View.VISIBLE
        } else
            binding.contestedDataLl.visibility = View.GONE

        if (Utility.isNotNullEmpty(result.transferred_to_court_data) && Utility.isNotNullEmpty(
                result.transferred_to_court_data.challan_no
            )
        ) {
            binding.transferredDataLl.visibility = View.VISIBLE
        } else
            binding.transferredDataLl.visibility = View.GONE
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun errorPopUp(context: Context, message: String?) {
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