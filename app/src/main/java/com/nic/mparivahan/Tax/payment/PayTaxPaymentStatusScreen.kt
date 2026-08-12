package com.nic.mparivahan.Tax.payment

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.APIController
import com.nic.mparivahan.Conts.Contstant.Companion.Nexgendebug
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.PdfViewer.PdfViewActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.Tax.Model.Afterpayment
import com.nic.mparivahan.Tax.MyViewModelFactory
import com.nic.mparivahan.Tax.PayTaxRepoitory
import com.nic.mparivahan.Tax.PaytaxService
import com.nic.mparivahan.Tax.ViewModel.PaytaxViewModel
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanVerifyPendingTransaction
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanLog.SaveVahanlog
import com.nic.mparivahan.VahanServices.VahanLog.VahanlTaxlogCapture
import com.nic.mparivahan.VahanServices.VahanLog.VahanlogCapture
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.databinding.ActivityPayTaxStatusScreenBinding

class PayTaxPaymentStatusScreen : AppCompatActivity() {
    lateinit var viewModel: PaytaxViewModel
    lateinit var retrofitService: PaytaxService
    lateinit var pDialog: ProgressDialog
    lateinit var enc_string: String
    private lateinit var binding: ActivityPayTaxStatusScreenBinding
    private var stateCd: String = ""
    private var offCd: String = ""
    private var receiptNo: String = ""
    var isDocUpload = false
    override fun onBackPressed()
    {
        exitAppPopUp(this, "Are you sure you want to leave?")
    }
    private var rcNo: String = ""
    private var purCd: String = ""
    lateinit var payment_response: Afterpayment
    var isFaceless: Boolean = false
  //  lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pay_tax_status_screen)
        binding = ActivityPayTaxStatusScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        var session = VahanSession(this)
        binding.topHolder.vahanServiceLable.text =  VContant.displayServiceName(this, session)
        retrofitService = PaytaxService.getInstance(this)
        viewModel =
            ViewModelProvider(this, MyViewModelFactory(PayTaxRepoitory(retrofitService))).get(
                PaytaxViewModel::class.java
            )
        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        pDialog.show()
        enc_string = intent.getStringExtra("EncString").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails

        viewModel.getafterpayment(enc_string)
        viewModel.Afterpaymentresponse.observe(this) {

            try
            {
                pDialog.dismiss()
                payment_response = it
                try
                {
                    SaveVahanlog.SaveVahanLogService(this, rcdetails, false, binding.applicationNoValueTv.text.toString(), payment_response.pur_CD.toString(), rcdetails.rc_regn_no!!.substring(0, 4))
                    VahanlTaxlogCapture.UpdatevahanLog(this,payment_response,VContant.vahanLogUpdatePayment)
                }
                catch (e:Exception)
                {
                    e.printStackTrace()
                }

                setData(it)

            } catch (e: Exception) {
                pDialog.dismiss()
                e.printStackTrace()
                binding.parentPayment.visibility = View.GONE
            }
        }

        viewModel.errorMessageap.observe(this) {
            pDialog.dismiss()
            binding.parentPayment.visibility = View.GONE
            pop_up_msg(this, "Please try after some time")

        }

        binding.topHolder.mvvmBack.setOnClickListener {
            exitAppPopUp(this, "Are you sure you want to leave?")
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        binding.topHolder.nexGenHolder.setOnClickListener {
            openHomeActivity()
        }

        binding.buttonTv.setOnClickListener {

            val application_no = binding.applicationNoValueTv.text.toString()
            val receiptUrl: String?
            if (application_no.length > 0)
            {

                if(Nexgendebug)
                {
                    receiptUrl = "https://staging.parivahan.gov.in/vahancapi-tax/api/" + "printreciept/$stateCd/$offCd/$application_no/$rcNo/$purCd"
                }
                else
                {
                    receiptUrl = APIController.getInstance().napixBase1+"vahancapi/tax/printreciept/$stateCd/$offCd/$application_no/$rcNo/$purCd"
                }
                if(!DashUtils.is_Null(receiptUrl))
                {
                    val intent = Intent(this, PdfViewActivity::class.java)
                    intent.putExtra("url", receiptUrl)
                    intent.putExtra("formType", "Tax Receipt")
                    intent.putExtra("applNo", rcNo + "_" + binding.applicationNoValueTv.text.toString())
                    startActivity(intent)
                }
            }
        }

        binding.tryAgain.setOnClickListener {
           // val vahanPendinTrans = Intent(this, VahanVerifyPendingTransaction::class.java)
           // startActivity(vahanPendinTrans)
            finish()
        }

        binding.nextButton.setOnClickListener {
            exitAppPopUp(this, "Are you sure you want to leave?")
        }

    }

    @SuppressLint("SetTextI18n")
    private fun popUpErrorSlotMsg(it: String?) {
        val d = Dialog(this)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView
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

    @SuppressLint("SuspiciousIndentation")
    private fun setData(it: Afterpayment?) {
        binding.parentPayment.visibility = View.VISIBLE

            try
            {
                if (it != null) {
                if (it?.regn_NO?.isNotEmpty()!!)
                {
                    rcNo = it.regn_NO
                    binding.registrationNoTv.text = it.regn_NO
                }

                if (it.trans_NO!!.isNotEmpty()){
                    binding.applicationNoValueTv.text = it.trans_NO
                }

                if (it.rcpt_NO != null && it.rcpt_NO.isNotEmpty()){
                    receiptNo = it.rcpt_NO
                    binding.receiptNoValueTv.text = it.rcpt_NO
                }

                if (it.owner_name!!.isNotEmpty()){
                    binding.ownerNameValueTv.text = it.owner_name
                }


                if (it != null) {
                    binding.amountValueTv.text = it.rcpt_amt.toString()
                }

                if (it.state_CD?.isNotEmpty()!!){
                    stateCd = it.state_CD
                }

                if (it.off_CD > 0){
                    offCd = it.off_CD.toString()
                }

                if (it.pur_CD > 0){
                    purCd = it.pur_CD.toString()
                }
                    if (it.response_CODE!!.isNotEmpty()) {
                        when {
                            it.response_CODE.equals("S", true) -> {
                                binding.paymentResponseIv.  visibility = View.VISIBLE
                                binding.paymentResponseIv.setImageResource(R.drawable.verified)
                                binding.transactionStatusTv.text = getString(R.string.payment_success)
                                binding.transactionStatusTv.setTextColor(ContextCompat.getColor(this, R.color.green_new))
                                binding.buttonTv.text = getString(R.string.print_receipt)
                                binding.tryAgain.visibility = View.GONE
                                binding.nextButton.visibility = View.GONE

                            }
                            it.response_CODE.equals("P", true) -> {
                                binding.paymentResponseIv.  visibility = View.VISIBLE
                                binding.paymentResponseIv.setImageResource(R.drawable.new_pending)
                                binding.transactionStatusTv.text = getString(R.string.payment_pending)
                                binding.transactionStatusTv.setTextColor(ContextCompat.getColor(this, R.color.blue_new))
                                binding.buttonTv.visibility = View.GONE
                                binding.nextButton.visibility = View.GONE
                                binding.tryAgain.visibility = View.VISIBLE
                                binding.downloadFormsTv.visibility = View.GONE
                                binding.receiptRelative.visibility = View.GONE
                            }
                            it.response_CODE.equals("F", true) -> {
                                binding.paymentResponseIv.visibility = View.VISIBLE
                                binding.paymentResponseIv.setImageResource(R.drawable.payment_failed)
                                binding.transactionStatusTv.text = getString(R.string.payment_failed)
                                binding.transactionStatusTv.setTextColor(ContextCompat.getColor(this, R.color.red_new))
                                binding.buttonTv.visibility = View.GONE
                                binding.nextButton.visibility = View.GONE
                                binding.tryAgain.visibility = View.VISIBLE
                                binding.downloadFormsTv.visibility = View.GONE
                                binding.receiptRelative.visibility = View.GONE

                            }
                        }
                    } else {
                        binding.buttonTv.visibility = View.GONE
                        binding.nextButton.visibility = View.GONE
                        binding.tryAgain.visibility = View.GONE
                        binding.downloadFormsTv.visibility = View.GONE
                        binding.receiptRelative.visibility = View.GONE
                        binding.linerRec.visibility = View.GONE
                        validate(this, getString(R.string.service_unavable_please_try))

                    }
                }

            }
            catch (e:Exception)
            {
                binding.transactionStatusTv.visibility= View.GONE
                binding.buttonTv.visibility = View.GONE
                binding.nextButton.visibility = View.GONE
                binding.tryAgain.visibility = View.GONE
                binding.downloadFormsTv.visibility = View.GONE
                binding.receiptRelative.visibility = View.GONE
                validate(this, getString(R.string.service_unavable_please_try))

            }
    }

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    fun exitAppPopUp(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.exit_app_diloge)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val cancle = d.findViewById(R.id.cancle) as TextView

        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            val intent = Intent(this, DashBoard::class.java)
            val session = PaggingSession(this)
            session.savePage(1)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()

        }

        cancle.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


    fun validate(context: Context, message: String?) {
        val d = Dialog(context)
        d.setContentView(R.layout.msg_dialog)
        d.setCanceledOnTouchOutside(false)
        d.setCancelable(false)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        txt_dialog.text = message

        ok_button.setOnClickListener {
            d.dismiss()
            //  (context as Activity).finish()
        }
        d.show()
    }

    fun pop_up_msg(context: Context?, message: String?) {
        val d = Dialog(context!!)
        d.setContentView(R.layout.msg_dialog)
        d.window!!.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val txt_dialog = d.findViewById(R.id.pop_up_msg) as TextView
        val ok_button = d.findViewById(R.id.pop_up_close) as TextView
        val parivahan = d.findViewById(R.id.tv_title) as TextView
        txt_dialog.text = message


        ok_button.setOnClickListener {
            d.dismiss()
        }
        d.show()
    }


}