package com.nic.mparivahan.VahanServices.CompoundingFee.ComPayment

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
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.NexGenCons.NapixCons
import com.nic.mparivahan.PdfViewer.PdfViewActivity
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.PaggingSession
import com.nic.mparivahan.Tax.Model.Afterpayment
import com.nic.mparivahan.Tax.MyViewModelFactory
import com.nic.mparivahan.Tax.PayTaxRepoitory
import com.nic.mparivahan.Tax.PaytaxService
import com.nic.mparivahan.Tax.ViewModel.PaytaxViewModel
import com.nic.mparivahan.VahanServices.VahanApplicationStatus.VahanVerifyPendingTransaction
import com.nic.mparivahan.VahanServices.VahanModel.AfterPaymentResponse
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityPayTaxStatusScreenBinding

class CompPaymentStatusScreen : AppCompatActivity() {
    lateinit var viewModel: VahanProViewModle
    lateinit var retrofitService: VahanProService
    lateinit var pDialog: ProgressDialog
    lateinit var enc_string: String
    private lateinit var binding: ActivityPayTaxStatusScreenBinding
    private var stateCd: String = ""
    private var offCd: String = ""
    private var receiptNo: String = ""
    var isDocUpload = false
    lateinit var languageSession: LanguageKeySession

    override fun onBackPressed()
    {
        exitAppPopUp(this, "Are you sure you want to leave?")
    }
    private var rcNo: String = ""
    private var purCd: String = ""
    lateinit var payment_response: AfterPaymentResponse
    var isFaceless: Boolean = false
    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isCheckPaymentPending = false


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pay_tax_status_screen)
        binding = ActivityPayTaxStatusScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        retrofitService = VahanProService.getInstance(this)
        viewModel = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(VahanProViewModle::class.java)
        languageSession = LanguageKeySession(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        pDialog.show()
        enc_string = intent.getStringExtra("EncString").toString()
        var Servicename = intent.extras?.get("ServiceName").toString()
        binding.topHolder.vahanServiceLable.text = Servicename
        viewModel.getAfterPayment(this,enc_string)
        viewModel.PaymentAfterLiveData.observe(this) {

            try {
                pDialog.dismiss()
                payment_response = it
                setData(it)
            } catch (e: Exception) {
                pDialog.dismiss()
                e.printStackTrace()
                binding.parentPayment.visibility = View.GONE
            }
        }

        viewModel.PaymentAfterLiveDataError.observe(this) {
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

                try
                {
                    receiptUrl = NapixCons.getNapixReceiptForm()+"printreciept/$stateCd/$offCd/$application_no/$rcNo/$purCd"
                    Log.e("receiptUrl",receiptUrl)
                    val intent = Intent(this, PdfViewActivity::class.java)
                    intent.putExtra("url", receiptUrl)
                    intent.putExtra("formType", "Fee Receipt")
                    intent.putExtra("applNo", rcNo + "_" + binding.applicationNoValueTv.text.toString())
                    startActivity(intent)
                }
                catch (e:Exception)
                {
                    e.printStackTrace()
                }
            }
            else
            {
                Log.e("receiptUrl","Not Calling...")

            }

        }

        binding.tryAgain.setOnClickListener {
            val vahanPendinTrans = Intent(this, VahanVerifyPendingTransaction::class.java)
            startActivity(vahanPendinTrans)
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
    private fun setData(it: AfterPaymentResponse?) {
        binding.parentPayment.visibility = View.VISIBLE

            try
            {
                if (it != null) {
                if (it?.regn_no?.isNotEmpty()!!)
                {
                    rcNo = it.regn_no
                    binding.registrationNoTv.text = it.regn_no
                }

                if (it.appl_no!!.isNotEmpty()){
                    binding.applicationNoValueTv.text = it.appl_no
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

                if (it.state_cd?.isNotEmpty()!!){
                    stateCd = it.state_cd
                }

                    if (it.off_cd?.isNotEmpty() == true){
                        offCd = it.off_cd
                    }

                    if (it.pur_cd?.isNotEmpty() == true){
                        purCd = it.pur_cd
                    }
                    if (it.status!!.isNotEmpty())
                    {
                        when
                        {
                            it.status.equals("S", true) ->
                            {
                                binding.paymentResponseIv.visibility = View.VISIBLE
                                binding.paymentResponseIv.setImageResource(R.drawable.verified)
                                binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
                                    LanguageConstants.lbl_Payment_Success,
                                    getString(R.string.payment_success)
                                )

                                binding.transactionStatusTv.text = languageSession.getPrefsData(
                                    LanguageConstants.lbl_Payment_Success,
                                    getString(R.string.payment_success)
                                )

                                binding.topHolder.vahanServiceLable.setTextColor(ContextCompat.getColor(this, R.color.green_new))
                                binding.buttonTv.text = languageSession.getPrefsData(
                                    LanguageConstants.download_fee_receipt,
                                    "Download Fee Receipt"
                                )


                                binding.tryAgain.visibility = View.GONE
                            }
                            it.status.equals("P", true) -> {
                                binding.paymentResponseIv.visibility = View.VISIBLE
                                binding.paymentResponseIv.setImageResource(R.drawable.new_pending)
                                binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
                                    LanguageConstants.payment_pending,
                                    getString(R.string.payment_pending)
                                )

                                binding.transactionStatusTv.text = languageSession.getPrefsData(
                                    LanguageConstants.payment_pending,
                                    getString(R.string.payment_pending)
                                )

                                binding.topHolder.vahanServiceLable.setTextColor(ContextCompat.getColor(this, R.color.blue_new))
                                binding.buttonTv.visibility = View.GONE
                                binding.nextButton.visibility = View.GONE
                                binding.tryAgain.visibility = View.VISIBLE
                                binding.downloadFormsTv.visibility = View.GONE
                                binding.receiptRelative.visibility = View.GONE
                            }
                            it.status.equals("F", true) -> {
                                binding.paymentResponseIv.visibility = View.VISIBLE
                                binding.paymentResponseIv.setImageResource(R.drawable.payment_failed)
                                binding.topHolder.vahanServiceLable.text = languageSession.getPrefsData(
                                    LanguageConstants.payment_failed,
                                    getString(R.string.payment_failed)
                                )

                                binding.transactionStatusTv.text = languageSession.getPrefsData(
                                    LanguageConstants.payment_failed,
                                    getString(R.string.payment_failed)
                                )

                                binding.topHolder.vahanServiceLable.setTextColor(ContextCompat.getColor(this, R.color.red_new))
                                binding.buttonTv.visibility = View.GONE
                                binding.nextButton.visibility = View.GONE
                                binding.tryAgain.visibility = View.VISIBLE
                                binding.downloadFormsTv.visibility = View.GONE
                                binding.receiptRelative.visibility = View.GONE

                            }
                        }
                    }
                    else
                    {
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