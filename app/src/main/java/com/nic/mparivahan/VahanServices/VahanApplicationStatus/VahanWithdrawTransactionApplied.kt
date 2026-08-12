package com.nic.mparivahan.VahanServices.VahanApplicationStatus

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.MyTextView
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanAdapter.VahanApplDisposeAdapter
import com.nic.mparivahan.VahanServices.VahanModel.ModifiedListOfDisposeApplModel
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplViewFactory
import com.nic.mparivahan.databinding.LayoutWithdrawnTransactionAppliedBinding
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat

class VahanWithdrawTransactionApplied : AppCompatActivity(), VahanApplDisposeAdapter.OnCheckBoxListner {

    private val mContext: Context = VahanWithdrawTransactionApplied@ this
    private lateinit var binding: LayoutWithdrawnTransactionAppliedBinding
    private var applNo: String = ""
    private var ownerName: String = ""
    private var stateCd: String = ""
    private var registratioNo : String = ""
    private lateinit var viewModel: ApplViewModel
    private lateinit var retrofitService : ApplicationService
    private var arrayList = ArrayList<ModifiedListOfDisposeApplModel>()
    private lateinit var adapter: VahanApplDisposeAdapter
    lateinit var disposeTranscationManager: RecyclerView.LayoutManager
    lateinit var pDialog: ProgressDialog

    private var isCheckBoxClicked = false
    private var transactionId : String = ""
    private var purCd : Int = 0
    private var regNo : String = ""
    private var selectedStateCd : String = ""
    private var offCd : Int = 0
    private var desc : String = ""
    private var transcationDateValue = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_withdrawn_transaction_applied)
        binding = LayoutWithdrawnTransactionAppliedBinding.inflate(layoutInflater)
        setContentView(binding.root)
        retrofitService= ApplicationService.getInstance(this)
        if (intent != null) {
            applNo = intent.getStringExtra("applicationNo")!!
            ownerName = intent.getStringExtra("ownerName")!!
            stateCd = intent.getStringExtra("stateCd")!!
            transcationDateValue = intent.getStringExtra("transactionDate")!!
            registratioNo = intent.getStringExtra("regNo")!!
            arrayList =
                (intent.getSerializableExtra("arrayList") as ArrayList<ModifiedListOfDisposeApplModel>?)!!
        }

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        initUI()

        viewModel.disposeApplSuccessModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            if (it[0] == "Application Dispose Sussessfully...") {
                val intent = Intent(this, VahanServiceWithdrawnAccepted::class.java)
                startActivity(intent)
                finish()
            } else {
                pop_up_msg(this, getString(R.string.service_unavable_please_try))
            }


        }

        viewModel.disposeApplErrorModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            if (!it.equals("Error")) {
                pop_up_msg(this, it)
            }else {
                pop_up_msg(this, getString(R.string.service_unavable_please_try))
            }
        }

    }

    @SuppressLint("SetTextI18n", "SimpleDateFormat")
    private fun initUI() {
        binding.idLayoutTitle.text = "Dispose Application"
        binding.applicationStatusHeader.vahanServiceLable.text  = "Dispose Application"
        viewModel = ViewModelProvider(
            this,
            VahanApplViewFactory(ApplicationRepository(retrofitService))
        ).get(ApplViewModel::class.java)

        if (applNo.isNotEmpty()) {
            binding.applNoValue.text = applNo
        }

        if (ownerName.isNotEmpty()) {
            binding.applicantNameValue.text = ownerName
        }

        if (stateCd.isNotEmpty()) {
            binding.stateValue.text = stateCd
        }

        if (registratioNo.isNotEmpty()){
            binding.registrationNoValue.text = registratioNo
        }

        if (transcationDateValue.isNotEmpty()){
            try {
                val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ")
                val outFormat = SimpleDateFormat("dd-MM-yyyy")
                val  date = inputFormat.parse(transcationDateValue)
                val  outValue = outFormat.format(date!!)
                if (outValue.isNotEmpty()) {
                    binding.applDateValue.text = outValue
                }else {
                    binding.applDateValue.text = ""
                }
            }catch (e: Exception){
                e.printStackTrace()
            }
        }

        binding.idWithdraw.alpha = 0.5f
        binding.idWithdraw.isEnabled = false
        binding.idAgreeTnC.alpha = 0.5f
        binding.idAgreeTnC.isEnabled = false

        if (arrayList.size > 0) {
            disposeTranscationManager =
                LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
            binding.transcationRv.layoutManager = disposeTranscationManager
            adapter = VahanApplDisposeAdapter(arrayList, this)
            binding.transcationRv.adapter = adapter
        }

        binding.idWithdraw.setOnClickListener {
            if (binding.idAgreeTnC.isChecked) {
                promptWithdrawServicesSelectionDialog()
            }else {
                Toast.makeText(this, "Please agree term & condition", Toast.LENGTH_SHORT).show()
            }
        }

        binding.idWithdrawCancel.setOnClickListener { onBackPressed() }
        binding.applicationStatusHeader.nexGenHolder.setOnClickListener { openHomeActivity() }

        binding.applicationStatusHeader.mvvmBack.setOnClickListener { onBackPressed() }


        binding.idAgreeTnC.setOnCheckedChangeListener { buttonView, isChecked ->
            if (isChecked && isCheckBoxClicked){
                binding.idWithdraw.alpha = 1f
                binding.idWithdraw.isEnabled = true
            }else {
                binding.idWithdraw.alpha = 0.5f
                binding.idWithdraw.isEnabled = false
            }
        }
    }

    private fun promptWithdrawServicesSelectionDialog() {

        val d = Dialog(mContext)
        d.setContentView(R.layout.dialog_withdraw_services_selection)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val dProceed = d.findViewById(R.id.dialogProceed) as CardView
        val dCancel = d.findViewById(R.id.dialogCancel) as CardView
        val selectedServiceTv = d.findViewById(R.id.selectedServiceTv) as MyTextView

        selectedServiceTv.text = desc
        dProceed.setOnClickListener {
            d.dismiss()
            callDisposeApi()
        }
        dCancel.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    private fun callDisposeApi() {
        if (pDialog.isShowing) {
            pDialog.dismiss()
        }

        pDialog.show()
        try {
            val jsonObj = JSONObject()
            jsonObj.put("transactionID", transactionId)
            jsonObj.put("pur_cd", purCd)
            jsonObj.put("regn_no", regNo)
            jsonObj.put("state_cd", selectedStateCd)
            jsonObj.put("off_cd", offCd)
            jsonObj.put("descr", desc)

            val jsonArray = JSONArray()
            jsonArray.put(jsonObj)
            Log.d("Dispose Req", jsonArray.toString())
            viewModel.disposeApp(this,jsonArray)
        } catch (e: Exception) {
            e.printStackTrace()
        }

    }

    override fun onCheckBoxSelected(position: Int, clickAble: Boolean) {
        if (clickAble){
            isCheckBoxClicked = true
            transactionId = arrayList[position].transaction_no
            purCd = arrayList[position].pur_cd
            regNo = arrayList[position].regn_no
            selectedStateCd = arrayList[position].state_cd
            offCd = arrayList[position].off_cd
            desc = arrayList[position].descr

            if (binding.idAgreeTnC.isChecked) {
                binding.idWithdraw.alpha = 1f
                binding.idWithdraw.isEnabled = true
            }

            binding.idAgreeTnC.alpha = 1f
            binding.idAgreeTnC.isEnabled = true
        }else{
            isCheckBoxClicked = false
            transactionId = ""
            purCd = 0
            regNo = ""
            selectedStateCd = ""
            offCd = 0
            desc = ""
            binding.idWithdraw.alpha = 0.5f
            binding.idWithdraw.isEnabled = false
            binding.idAgreeTnC.alpha = 0.5f
            binding.idAgreeTnC.isEnabled = false
        }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }

    override fun onBackPressed() {
        VUtility.exitAppPopUp(this, "Are you sure you want to leave?")

    }

}