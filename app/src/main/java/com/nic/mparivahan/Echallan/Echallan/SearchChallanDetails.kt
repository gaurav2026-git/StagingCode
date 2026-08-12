package com.nic.mparivahan.Echallan

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageChange.Companion.searchChallanDetails
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.Echallan.Model.SearchChallanResultModel
import com.nic.mparivahan.Echallan.Networking.SearchChallanService
import com.nic.mparivahan.Echallan.Repository.EchallanRepository
import com.nic.mparivahan.Echallan.Repository.EchallanViewFactory
import com.nic.mparivahan.Echallan.Repository.EchallanViewModel
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.databinding.SearchChallanDetailsBinding
import com.nic.mparivahan.dlservices.lib.AES
import com.nic.mparivahan.dlservices.utilities.Utility
import io.github.glailton.expandabletextview.EXPAND_TYPE_LAYOUT
import java.util.*

class SearchChallanDetails : AppCompatActivity() {

    private var selectedChallan: SearchChallanResultModel? = null
    private lateinit var binding: SearchChallanDetailsBinding
    private var inputType: String = ""
    //private lateinit var session: LanguageKeySession
    private lateinit var retrofitService: SearchChallanService
    private lateinit var viewModel: EchallanViewModel
    private var selectedButton = ""
    private var dlNo = ""
    private var challanPlace = ""
    private var challanNo = ""
    //private var stateCodeValue = ""
    private var chassisNo = ""

    @SuppressLint("SimpleDateFormat")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = SearchChallanDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        searchChallanDetails(this,binding)

        inputType= intent.getStringExtra(EchallanConstant.INPUT_TYPE)!!
        challanNo = intent.getStringExtra(EchallanConstant.CHALLAN_NO)!!
        dlNo = intent.getStringExtra(EchallanConstant.DL_NO)!!
        challanPlace = intent.getStringExtra(EchallanConstant.CHALLAN_PLACE)!!
        selectedChallan = intent.getParcelableExtra(EchallanConstant.SELECTED_DATA)
        if (intent.hasExtra(EchallanConstant.INPUT_CHASSIS_NO)) {
            chassisNo = intent.getStringExtra(EchallanConstant.INPUT_CHASSIS_NO)!!
        }
        //stateCodeValue = selectedChallan!!.docNo.trim().substring(0, 2)
        initUI()
        setValue(selectedChallan)
        //getChallanDetails(challanNo)

        /*viewModel.challanPdfData.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE

            if (it.status == 200) {
                if (selectedButton === "Challan") {
                    val pdfUrl = it.results.pdf_url
                    val decryptValue = AES.decrypt(pdfUrl, EchallanConstant.DECRYPT)
                    val intent =
                        Intent(this@SearchChallanDetails, PrintChallanWebView::class.java)
                    intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, decryptValue)
                    intent.putExtra(EchallanConstant.CHALLAN_RECEIPT_URL, "")
                    intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallan?.docNo)
                    intent.putExtra(EchallanConstant.FROM_ACTIVITY, "searchChallanDetails")
                    startActivity(intent)
                } else {
                    val pdfUrl = it.results.receipt_url
                    if (Utility.isNotNullEmpty(pdfUrl)) {
                        val decryptValue = AES.decrypt(pdfUrl, EchallanConstant.DECRYPT)
                        val intent = Intent(
                            this@SearchChallanDetails,
                            PrintChallanWebView::class.java
                        )
                        intent.putExtra(EchallanConstant.CHALLAN_PDF_URL, "")
                        intent.putExtra(EchallanConstant.CHALLAN_RECEIPT_URL, decryptValue)
                        intent.putExtra(EchallanConstant.CHALLAN_NO, selectedChallan?.docNo)
                        intent.putExtra(
                            EchallanConstant.FROM_ACTIVITY,
                            "searchChallanDetails"
                        )
                        startActivity(intent)
                    }else {
                        Toast.makeText(this@SearchChallanDetails, "Payment is pending so can't download receipt", Toast.LENGTH_SHORT)
                            .show()
                    }
                }
            }
        }

        viewModel.error.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE
        }*/
        /*viewModel.allChallanSuccessModel.observe(this) {
            try {
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE

                binding.parentLlHolder.visibility = View.VISIBLE
                if (it.status == 200) {
                    selectedChallan = it.result[0]
                    setValue(it.result[0])
                }
            } catch (e: Exception) {
                if (binding.progressBar.isVisible)
                    binding.progressBar.visibility = View.GONE
            }
        }

        viewModel.allChallanErrorModel.observe(this) {
            if (binding.progressBar.isVisible)
                binding.progressBar.visibility = View.GONE
            binding.parentLlHolder.visibility = View.VISIBLE
        }*/
    }

    /*fun getChallanDetails(challanNo: String) {
        try {
            binding.parentLlHolder.visibility = View.GONE
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getChallanDetails(this@SearchChallanDetails, challanNo, "", "")
        } catch (e: Exception) {
            e.printStackTrace()
            binding.parentLlHolder.visibility = View.VISIBLE
            binding.progressBar.visibility = View.GONE
        }
    }*/

    private fun initUI() {
        retrofitService = SearchChallanService.getInstanceForEchallan(this)
        viewModel = ViewModelProvider(
            this,
            EchallanViewFactory(EchallanRepository(retrofitService))
        )[EchallanViewModel::class.java]
        binding.topHolder.mvvmBack.setOnClickListener { onBackPressed() }
        binding.challanPrint1Tv.visibility = View.GONE
        binding.challanPrint1Tv.setOnClickListener {
            selectedButton = "Challan"
            callChallanPdfAPI()
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }
        binding.paymentReceiptTv.visibility = View.GONE
        binding.paymentReceiptTv.setOnClickListener {
            selectedButton = "Receipt"
            callChallanPdfAPI()
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    private fun callChallanPdfAPI() {
        try {
            binding.progressBar.visibility = View.VISIBLE
            viewModel.getChallanPdfData(
                this@SearchChallanDetails,
                selectedChallan?.challanNo!!, "", "", selectedChallan?.stateCd!!, selectedChallan?.docNo!!, "62", chassisNo
            )
        } catch (e: Exception) {
            e.printStackTrace()
            binding.progressBar.visibility = View.GONE
        }
    }


    private fun setValue(selectedChallan: SearchChallanResultModel?) {

        if (selectedChallan?.ownerName?.isNotEmpty()!!)
            binding.ownerNameValue.text = selectedChallan.ownerName

        if (selectedChallan.docNo.isNotEmpty())
            binding.dlRcValue.text = selectedChallan.docNo

        if (dlNo.length > 7)
            binding.dlNoValue.text = dlNo
        else
            binding.dlNoHolder.visibility = View.GONE

        if (selectedChallan.challanNo.isNotEmpty())
            binding.challanValue.text = selectedChallan.challanNo

        if (selectedChallan.dateTime.isNotEmpty())
            binding.challanDateValue.text =
                echallanUtils.dateformat_for_echallan(selectedChallan.dateTime)

        if (challanPlace.isNotEmpty())
            binding.challanPlaceValue.text = challanPlace

        var offenceStringValue = ""
        if (selectedChallan.offences.size > 0) {
            for (i in selectedChallan.offences.indices) {
                if (i == 0) {
                    offenceStringValue =
                        (i + 1).toString() + ". " + selectedChallan.offences[i].offenceName
                } else {
                    offenceStringValue += "\n" + (i + 1).toString() + ". " + selectedChallan.offences[i].offenceName
                }
            }
        }

        binding.expandableTv
            .setEllipsizedTextColor(ContextCompat.getColor(this, R.color.back_color))
        binding.expandableTv.setExpandType(EXPAND_TYPE_LAYOUT)
        binding.expandableTv.setReadLessText("Read More")
        binding.expandableTv.setReadLessText("Read Less")
        binding.expandableTv.setAnimationDuration(500)
        binding.expandableTv.text = offenceStringValue


        if (selectedChallan.amount.isNotEmpty())
            binding.amountValue.text = selectedChallan.amount

        if (selectedChallan.challanStatus.isNotEmpty())
            binding.paymentStatusValue.text = selectedChallan.challanStatus


        if (selectedChallan.paymentEligible == 3) {
            binding.paymentReceiptTv.visibility = View.GONE
            binding.receiptCb.isChecked = true
            binding.view2.setBackgroundColor(
                ContextCompat.getColor(
                    this@SearchChallanDetails,
                    R.color.dodger_blue_new
                )
            )
        } else {
            binding.paymentReceiptTv.visibility = View.GONE
            binding.paymentCb.isChecked = false
            binding.paymentView.setBackgroundColor(
                ContextCompat.getColor(
                    this@SearchChallanDetails,
                    R.color.geyser
                )
            )
        }

        if (selectedChallan.stateCd.isNotEmpty()) {
            binding.stateValue.text =
                VContant.createStateList(selectedChallan.stateCd).toString().trim()

        }

    }
}