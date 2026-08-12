package com.nic.mparivahan.VahanServices.VahanApplicationStatus

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.activity.result.ActivityResultLauncher
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.SingletonInstance.InstanceObj
import com.nic.mparivahan.VahanServices.VahanAdapter.PendingTransactionAdapter
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanModel.PendingTransRegNoDataModel
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanRespository.VahanRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanService.VahanServiceConnection
import com.nic.mparivahan.VahanServices.VahanView.VahanGenerateOTPScreenV1
import com.nic.mparivahan.VahanServices.VahanView.VahanProcessWithAdharV1
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewM
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanViewMFactory
import com.nic.mparivahan.databinding.ActivityPendingTransactionListBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import org.json.JSONArray
import org.json.JSONObject
import java.lang.reflect.Type


class VahanVerifyPendingTransactionList : AppCompatActivity(), PendingTransactionAdapter.OnClickListner {

    private var selectedTab : String = ""
    private var inputNo : String = ""
    private var chassisNo: String = ""
    private lateinit var viewModel: ApplViewModel
    private lateinit  var retrofitService : ApplicationService
    lateinit var pDialog: ProgressDialog
    private var valueList : ArrayList<PendingTransRegNoDataModel> = ArrayList()
    private lateinit var adapter : PendingTransactionAdapter
    private lateinit var binding : ActivityPendingTransactionListBinding
    private var applNo: String = ""
    private lateinit var viewModelBeforePayment: VahanProViewModle
    private lateinit var retrofitServiceBeforePayment: VahanProService
    lateinit var viewModelRcDetails: VahanViewM
    lateinit var retrofitServiceRcDetails: VahanServiceConnection
    private var paymentUrl : String = ""
    //lateinit var reqBeforPayment: RequireDataForBePaymet
    private var pur_code : String = ""
    private var stateCd: String = ""
    private var regNo: String = ""
    private var OffCode: String = ""

    lateinit var nrvDetails: NrvDetails
    private var launcher: ActivityResultLauncher<Intent>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pending_transaction_list)
        binding = ActivityPendingTransactionListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        retrofitService = ApplicationService.getInstance(this)
        retrofitServiceBeforePayment = VahanProService.getInstance(this)
        retrofitServiceRcDetails = VahanServiceConnection.getInstance(this)

        if (intent != null)
        {
            if (intent.hasExtra("selectedTab"))
                selectedTab = intent.getStringExtra("selectedTab")!!

            if (intent.hasExtra("inputNo"))
                inputNo = intent.getStringExtra("inputNo")!!

            if (intent.hasExtra("chassisNo"))
                chassisNo = intent.getStringExtra("chassisNo")!!

            if (intent.hasExtra("listValue"))
            {
                val type: Type = object : TypeToken<ArrayList<PendingTransRegNoDataModel>>() {}.type
                valueList = Gson().fromJson(intent.getStringExtra("listValue"), type) as ArrayList<PendingTransRegNoDataModel>
            }
        }
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        initUI()

        viewModel.pendingTransTaxBreakUpSuccessModel.observe(this) {
            try
            {
                val jsonObj = JSONObject()
                jsonObj.put("renderChckBtn", it.renderChckBtn)
                jsonObj.put("renderFeeTable", it.renderFeeTable)
                jsonObj.put("renderTaxTable", it.renderTaxTable)
                jsonObj.put("state_cd", it.tax_pay_dobj[0].state_cd)

                val taxPayObj = JSONObject()
                taxPayObj.put("applNo", it.tax_pay_dobj[0].applNo)
                taxPayObj.put("finalTaxAmount", it.tax_pay_dobj[0].finalTaxAmount)
                taxPayObj.put("no_adv_units", it.tax_pay_dobj[0].no_adv_units)
                taxPayObj.put("off_cd", it.tax_pay_dobj[0].off_cd)
                taxPayObj.put("pur_cd", it.tax_pay_dobj[0].pur_cd)
                taxPayObj.put("regnNo", it.tax_pay_dobj[0].regnNo)
                taxPayObj.put("state_cd", it.tax_pay_dobj[0].state_cd)
                taxPayObj.put("taxPurcdDesc", it.tax_pay_dobj[0].taxPurcdDesc)
                taxPayObj.put("totalAmount", it.tax_pay_dobj[0].totalAmount)
                taxPayObj.put("totalPaybaleInterest", it.tax_pay_dobj[0].totalPaybaleInterest)
                taxPayObj.put("totalPaybalePenalty", it.tax_pay_dobj[0].totalPaybalePenalty)
                taxPayObj.put("totalPaybaleTax", it.tax_pay_dobj[0].totalPaybaleTax)
                taxPayObj.put("totalPaybaleTax1", it.tax_pay_dobj[0].totalPaybaleTax1)
                taxPayObj.put("totalPaybaleTax2", it.tax_pay_dobj[0].totalPaybaleTax2)
                taxPayObj.put("totalAmount", it.tax_pay_dobj[0].totalAmount)
                regNo  = it.tax_pay_dobj[0].regnNo
                val taxPayArray = JSONArray()
                taxPayArray.put(taxPayObj)
                jsonObj.put("tax_pay_dobj", taxPayArray)
                //viewModel.verifyPendingTransFromBank(this,jsonObj)
                Log.d("Pending Trans Req", jsonObj.toString())
                viewModel.verifyPendingTransFromBankNew(this,jsonObj)
            }
            catch (e: Exception){
                pDialog.dismiss()

                e.printStackTrace()
            }
        }

        viewModel.pendingTransTaxBreakUpError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            if (!it.equals("Error")){
                showErrorMsg(it)
            }else {
                showErrorMsg("Not able to verify payment from bank. Please try again later")
            }

        }

        viewModel.verifyBankTransactionSuccessModel.observe(this) {

            if(pDialog.isShowing)
            {
                pDialog.dismiss()
            }
            paymentUrl = it.returnUrl
            val p_code: String = if (pur_code.contains(".0"))
            {
                pur_code.substring(0, pur_code.length - 2).trim()
            }
            else
            {
                pur_code.trim()
            }
            // 01-10-2024--need to add the chassi no -

            val int_payment = Intent(this, VahanPendingTransactionPaymentRe::class.java)
            int_payment.putExtra("App_no", applNo)
            int_payment.putExtra("rc_number", regNo)
            int_payment.putExtra("purpose_code", pur_code)
            int_payment.putExtra("URL", paymentUrl)
            int_payment.putExtra("RC", regNo)
            startActivity(int_payment)
            finish()
        }

        /*
        New Check TO Bank APi Repsonse
         */
        viewModel.verifyBankTransactionSuccessModelNew.observe(this) {

            if(pDialog.isShowing)
            {
                pDialog.dismiss()
            }
            val p_code: String = if (pur_code.contains(".0"))
            {
                pur_code.substring(0, pur_code.length - 2).trim()
            }
            else
            {
                pur_code.trim()
            }
            // 01-10-2024--need to add the chassi no -

            val int_payment = Intent(this, VahanPendingTransactionPaymentRe::class.java)
            int_payment.putExtra("App_no", applNo)
            int_payment.putExtra("rc_number", regNo)
            int_payment.putExtra("purpose_code", pur_code)
            int_payment.putExtra("URL", it.data.pgiUrl)
            int_payment.putExtra("RC", regNo)
            int_payment.putExtra("PaymentType", it.data.transType)
            val finalEncData = when {
                !it.data.encData.isNullOrEmpty() -> it.data.encData
                !it.data.encryptedData.isNullOrEmpty() -> it.data.encryptedData
                else -> ""
            }
            int_payment.putExtra("EncData", finalEncData)
            startActivity(int_payment)
            finish()
        }

        viewModel.verifyBankTransactionErrorModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            if (!it.equals("Error")) {
                showErrorMsg(it)
            }else {
                showErrorMsg("Not able to verify payment from bank. Please try again later")
            }
        }



    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            VahanApplViewFactory(ApplicationRepository(retrofitService))
        )[ApplViewModel::class.java]

        viewModelBeforePayment = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitServiceBeforePayment)))[VahanProViewModle::class.java]
        viewModelRcDetails = ViewModelProvider(this, VahanViewMFactory(VahanRepository(retrofitServiceRcDetails)))[VahanViewM::class.java]
        binding.pendingTransactionRv.layoutManager = LinearLayoutManager(this)
        adapter = PendingTransactionAdapter(this, valueList, this)
        binding.pendingTransactionRv.adapter = adapter
        binding.topHolder.vahanServiceLable.text = "Verify Payment Status"

        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    override fun onClick(position: Int)
    {
        if (valueList.size>0)
        {
            applNo = valueList[position].transactionID
            pur_code = valueList[position].purCD
            stateCd = valueList[position].stateCD
            regNo = valueList[position].regnNo
            OffCode = valueList[position].offCD

            val chass = valueList[position].chassisNo.toString()
            chassisNo = chass.substring(chass.length.minus(5),chass.length)
            if (pDialog.isShowing)
            {
                pDialog.dismiss()
            }
            pDialog.show()
            viewModel.getTaxBreakForPendingTrans(this,valueList[position].purCD, valueList[position].transactionID, valueList[position].offCD, valueList[position].stateCD, valueList[position].regnNo)
        }
    }

    @SuppressLint("SetTextI18n")
    private fun showErrorMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog: TextView = d.findViewById(R.id.pop_up_msg)
        val ok_button: TextView = d.findViewById(R.id.pop_up_close)
        val cancle: TextView = d.findViewById(R.id.cancle)
        cancle.visibility = View.GONE
        ok_button.text = "Ok"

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

    // Auth Mode from the App -->
    fun passAuth(authMode:String,purCode:String,m_value:String)
    {
        if(authMode.trim().equals("Mobile",true))
        {
            try
            {
                val servSerlection = HashMap<String,String>()
                servSerlection.clear()
                servSerlection.put(VContant.M_VALUE,m_value)
                val intent = Intent(this, VahanGenerateOTPScreenV1::class.java)
                val genrateData =  InstanceObj.getGenDataObj(regNo,servSerlection,
                    OffCode,stateCd,chassisNo,
                    VContant.VERIFYPAYMENT_SCREEN,purCode)
                intent.putExtra(VContant.MOBAUTH, genrateData)
                launcher!!.launch(intent)
            }
            catch (e:Exception)
            {
                e.printStackTrace()
            }
        }
        else
        {
            try
            {
                val servSerlection = HashMap<String,String>()
                servSerlection.clear()
                servSerlection.put(VContant.M_VALUE,m_value)
                val intent = Intent(this, VahanProcessWithAdharV1::class.java)
                val genrateData =  InstanceObj.getGenDataObj(regNo,servSerlection,
                    OffCode,stateCd,chassisNo,
                    VContant.VERIFYPAYMENT_SCREEN,purCode)
                intent.putExtra(VContant.AAHARAUTH, genrateData)
                launcher!!.launch(intent)
            }
            catch (e:Exception)
            {
                e.printStackTrace()
            }

        }
    }

}