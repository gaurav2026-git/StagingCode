package com.nic.mparivahan.bulkChallan

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.LanguageChange
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.DlCombineServices.MultiServiceConstants
import com.nic.mparivahan.Echallan.Echallan.ChallanLanguage.EchallanLanguageConstants
import com.nic.mparivahan.Echallan.Echallan.EchallanConstant
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.bulkChallan.models.AfterPaymentRequest
import com.nic.mparivahan.bulkChallan.models.AfterPaymentResponse
import com.nic.mparivahan.bulkChallan.models.MultipleChallan
import com.nic.mparivahan.bulkChallan.models.MultipleChallanX
import com.nic.mparivahan.bulkChallan.wrap.BulkModel
import com.nic.mparivahan.bulkChallan.wrap.bulkSecurity
import com.nic.mparivahan.bulkChallan.wrap.bulkinterface
import com.nic.mparivahan.bulkChallan.wrap.bulkrepo
import com.nic.mparivahan.bullChallan.SearchNumber
import com.nic.mparivahan.databinding.ActivityFeetAfterPaymentBinding
import com.nic.mparivahan.dlservices.utilities.Utility
import java.text.SimpleDateFormat
import java.util.Locale

class FeetAfterPayment : AppCompatActivity() {

    private lateinit var binding: ActivityFeetAfterPaymentBinding
    private lateinit var mbulkinterface: bulkinterface
    private lateinit var mbulkModel: BulkModel
    lateinit var pDialog: ProgressDialog
    private var encString = ""
    private var operation = ""
    private var paymentType: String = ""
    private var stateCd: String = ""
    private var deptTypeValue: String = ""
    private var selectedStateCode: String = ""
    lateinit var langSession: LanguageKeySession
    private lateinit var challanItemsList: List<MultipleChallan>
    private lateinit var verifyItemsList: List<MultipleChallan>

    private var did = ""
    private var mid = ""
    private var tid = ""
    private var recId = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFeetAfterPaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        LanguageChange.afterPayment(this@FeetAfterPayment, binding)

        langSession = LanguageKeySession(this)
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        var languageSession = LanguageKeySession(this@FeetAfterPayment)
        binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
            LanguageConstants.fleet_payment,
            "Fleet Payment"
        )

        did = Settings.Secure.getString(this@FeetAfterPayment.contentResolver, Settings.Secure.ANDROID_ID)
        val UserSessionManager = UserSessionManager(this@FeetAfterPayment)
        mid = UserSessionManager.getMobileNo()
        tid = UserSessionManager.getCitizenToken()
        recId = UserSessionManager.getID().toLong()

        if (intent !== null) {

            selectedStateCode = intent.getStringExtra("selectedStateCode")!!
            operation = intent.getStringExtra("operation")!!

            if (intent.hasExtra(EchallanConstant.AFTER_PAYMENT_STRING)) {
                encString = intent.getStringExtra(EchallanConstant.AFTER_PAYMENT_STRING)!!
            }
            if (intent.hasExtra(EchallanConstant.PAYMENTTYPE))
                paymentType = intent.getStringExtra(EchallanConstant.PAYMENTTYPE)!!

            if (intent.hasExtra(EchallanConstant.STATECD))
                stateCd = intent.getStringExtra(EchallanConstant.STATECD)!!

            if (intent.hasExtra(EchallanConstant.DTPCD))
                deptTypeValue = intent.getStringExtra(EchallanConstant.DTPCD)!!

            if (operation == "verify") {
                verifyItemsList = intent.getParcelableArrayListExtra(EchallanConstant.SELECTED_DATA) ?: emptyList()
            }else{
                challanItemsList = intent.getParcelableArrayListExtra(EchallanConstant.SELECTED_DATA) ?: emptyList()
            }
        }
        initUI()

        mbulkModel.mAfterPaymentResponse.observe(this) {
            Log.d("mAfterPaymentResponse", it.toString())

            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            if (it.statusCode == "EPAY001" || it.statusCode == "EPAY204") {
                setData(it)
            } else {
                popUpMsg(it.statusDesc)
            }
        }
    }

    private fun initUI() {
        binding.topHolder.mvvmBack.setOnClickListener {
            onBackPressed()
        }

        binding.topHolder.nexGenHolder.setOnClickListener { openHomeActivity() }

        mbulkinterface = bulkinterface.mInterface(this)
        mbulkModel = ViewModelProvider(
            this,
            bulkSecurity(bulkrepo(mbulkinterface))
        )[BulkModel::class.java]

        if(operation == "verify"){
            //Toast.makeText(this@FeetAfterPayment, "verify", Toast.LENGTH_LONG).show()
            callVerifyPaymentApi()
        }else{
            //Toast.makeText(this@FeetAfterPayment, "payment", Toast.LENGTH_LONG).show()
            callAfterPaymentApi()
        }

    }

    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        val intent1 = Intent(this@FeetAfterPayment, SearchNumber::class.java)
        intent1.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent1)
        finish()
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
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

    private fun callAfterPaymentApi() {
        try {
            pDialog.show()
            var deptType = 0
            if (deptTypeValue == "Traffic") {
                deptType = 1
            }

            val multipleChallanList = challanItemsList.map {
                MultipleChallanX(
                    challanNo = it.challanNo,
                    offCode = it.offCode,
                    regnNo = it.regnNo
                )
            }

            val requestPayload = AfterPaymentRequest(
                deptType = deptType,
                encData = encString,
                multipleChallanList = multipleChallanList,
                pgiType = paymentType,
                stateCd = selectedStateCode,

                did = did,
                mid = mid,
                tid = tid,
                recordId = recId.toString()
            )

            val jsonLog = Gson().toJson(requestPayload)
            Log.d("API_PAYLOAD", jsonLog)

            mbulkModel.afterPayment(this@FeetAfterPayment, requestPayload)

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun callVerifyPaymentApi() {
//        try {
            pDialog.show()
            var deptType = 0
            if (deptTypeValue == "Traffic") {
                deptType = 1
            }

            val multipleChallanList = verifyItemsList.map {
                MultipleChallanX(
                    challanNo = it.challanNo,
                    offCode = it.offCode,
                    regnNo = it.regnNo
                )
            }

            val requestPayload = AfterPaymentRequest(
                deptType = deptType,
                encData = encString,
                multipleChallanList = multipleChallanList,
                pgiType = paymentType,
                stateCd = selectedStateCode,

                did = did,
                mid = mid,
                tid = tid,
                recordId = recId.toString()
            )
            val jsonLog = Gson().toJson(requestPayload)
            Log.d("API_PAYLOAD_VERIFY", jsonLog)

            mbulkModel.afterPayment(this@FeetAfterPayment, requestPayload)

//        } catch (e: Exception) {
//            e.printStackTrace()
//        }
    }

    @SuppressLint("SimpleDateFormat", "SetTextI18n")
    private fun setData(it: AfterPaymentResponse) {
        if (it?.paymentStatus!!.isNotEmpty()) {
            if (it.paymentStatus.equals(
                    EchallanConstant.CASH,
                    true
                ) || it.paymentStatus.equals(
                    EchallanConstant.SUCCESS,
                    true
                ) || it.paymentStatus.equals("success", true)
            ) {
                binding.paymentResponseIv.setImageResource(R.drawable.verified)
                binding.transactionStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.TITEL_CHALLAN_TRANS_SUCCESS,
                    getString(R.string.transaction_success)
                )
                binding.transactionStatusTv.setTextColor(
                    ContextCompat.getColor(
                        this,
                        R.color.green_new
                    )
                )
                binding.buttonTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.BTN_GO_BACK,
                    "Home"
                )
            } else if (it.paymentStatus.equals(
                    EchallanConstant.PENDING,
                    true
                ) || it.paymentStatus.equals("pending", true)
            ) {
                binding.paymentResponseIv.setImageResource(R.drawable.new_pending)
                binding.transactionStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.TITEL_CHALLAN_TRANS_PENDING,
                    getString(R.string.transaction_pending)
                )
                binding.transactionStatusTv.setTextColor(
                    ContextCompat.getColor(
                        this,
                        R.color.blue_new
                    )
                )
                binding.buttonTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.BTN_GO_BACK,
                    "Go Back"
                )
            } else if (it.paymentStatus.equals(
                    EchallanConstant.FAILED,
                    true
                ) || it.paymentStatus.equals("failed", true)
            ) {
                binding.paymentResponseIv.setImageResource(R.drawable.payment_failed)
                binding.transactionStatusTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.TITEL_CHALLAN_TRANS_FAILED,
                    getString(R.string.transaction_failed)
                )
                binding.transactionStatusTv.setTextColor(
                    ContextCompat.getColor(
                        this,
                        R.color.red_new
                    )
                )
                binding.buttonTv.text = langSession.getPrefsData(
                    EchallanLanguageConstants.BTN_TRY_AGAIN,
                    getString(R.string.payment_try_again)
                )
            }
        }

        if (Utility.isNotNullEmpty(it.amount))
            binding.amountValueTv.text = it.amount
        else
            binding.amountValueTv.text = "NA"

        if (Utility.isNotNullEmpty(it.transId))
            binding.transactionIdTv.text = it.transId
        else
            binding.transactionIdTv.text = "NA"

        if (Utility.isNotNullEmpty(it.paymentId))
            binding.paymentIdValueTv.text = it.paymentId
        else
            binding.paymentIdValueTv.text = "NA"

        var inputFormattedPaymentDate: String? = ""
        try {
            if (Utility.isNotNullEmpty(it.paymentDt)) {
                val inputFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault())
                val outputFormat = SimpleDateFormat("yyyy-MM-dd hh:mm:ss", Locale.getDefault())

                inputFormattedPaymentDate = if (it.paymentDt != "") {
                    val inputPaymentDate = inputFormat.parse(it.paymentDt)
                    inputPaymentDate?.let { outputFormat.format(it) }
                } else {
                    ""
                }
            }
        } catch (err: Exception) {
            err.printStackTrace()
        }
        if (Utility.isNotNullEmpty(inputFormattedPaymentDate))
            binding.paymentDateValueTv.text = inputFormattedPaymentDate
        else
            binding.paymentDateValueTv.text = "NA"

        if (Utility.isNotNullEmpty(it.paymentStatus))
            binding.statusValueTv.text = it.paymentStatus
        else
            binding.statusValueTv.text = "NA"

        if (Utility.isNotNullEmpty(it.paymentStatus)) {
            if (it.paymentStatus.equals("pending", true)) {
                binding.reasonValueTv.text = "Awaiting Bank Confirmation"
            } else if (it.paymentStatus.equals("failed", true)) {
                binding.reasonValueTv.text = "Failed"
            } else if (it.paymentStatus.equals("success", true)) {
                binding.reasonRl.visibility = View.GONE
                binding.bankRefRl.visibility = View.VISIBLE
                if (Utility.isNotNullEmpty(it.bankRefNo)) {
                    binding.bankRefValueTv.text = it.bankRefNo
                } else {
                    binding.bankRefValueTv.text = "NA"
                }
            }

        } else {
            binding.reasonValueTv.text = "NA"
        }
    }
}