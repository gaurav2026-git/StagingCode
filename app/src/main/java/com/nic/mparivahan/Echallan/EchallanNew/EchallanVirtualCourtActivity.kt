package com.nic.mparivahan.Echallan.EchallanNew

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
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageChange.Companion.virtualCourtActivity
import com.nic.mparivahan.Echallan.EchallanNew.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.EchallanNew.Model.VirtualChallanResultModel
import com.nic.mparivahan.Echallan.EchallanNew.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanRepository
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewFactory
import com.nic.mparivahan.Echallan.EchallanNew.Repository.EchallanViewModel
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
                if (Utility.isNotNullEmpty(it.statusCode) && it?.statusCode.equals("MPR001", true)) {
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
        if (Utility.isNotNullEmpty(result.challanNo)) {
            binding.challanNoValueTv.text = result.challanNo
        }

        if (Utility.isNotNullEmpty(result.amount))
            binding.amountValueTv.text = result.amount

        if (Utility.isNotNullEmpty(result.courtAddress))
            binding.courtAddValueTv.text = result.courtAddress

        if (Utility.isNotNullEmpty(result.courtName))
            binding.courtNameValueTv.text = result.courtName

        if (Utility.isNotNullEmpty(result.forwordDate))
            binding.sendToCourtValueTv.text = result.forwordDate

        if (Utility.isNotNullEmpty(result.proceedingData) && Utility.isNotNullEmpty(result.proceedingData.dateOfProceeding)) {
            binding.proceedingDataLl.visibility = View.VISIBLE
            binding.tvProcessData.visibility = View.VISIBLE
            binding.tvStatusVirtCourt.visibility = View.VISIBLE
            binding.partyNameLl.visibility = View.VISIBLE
            binding.fineImposedLl.visibility = View.VISIBLE
            val proceedingData = result.proceedingData

            if (Utility.isNotNullEmpty(proceedingData.dateOfProceeding))
                binding.proceedingDateValueTv.text = proceedingData.dateOfProceeding

            if (Utility.isNotNullEmpty(proceedingData.fineImposed))
                binding.fineImposedValueTv.text = proceedingData.fineImposed

            if (Utility.isNotNullEmpty(proceedingData.partyName))
                binding.partyNameValueTv.text = proceedingData.partyName
        } else {
            binding.proceedingDataLl.visibility = View.GONE
            binding.tvProcessData.visibility = View.GONE
            binding.tvStatusVirtCourt.visibility = View.GONE
            binding.partyNameLl.visibility = View.GONE
            binding.fineImposedLl.visibility = View.GONE
        }

        if (Utility.isNotNullEmpty(result.contestedData) && Utility.isNotNullEmpty(result.contestedData.challanNo)) {
            binding.contestedDataLl.visibility = View.VISIBLE
        } else
            binding.contestedDataLl.visibility = View.GONE

        if (Utility.isNotNullEmpty(result.transferredToCourtData) && Utility.isNotNullEmpty(
                result.transferredToCourtData.challanNo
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