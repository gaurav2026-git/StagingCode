package com.nic.mparivahan.VahanServices.MiscellaneousFeePayment


import android.annotation.SuppressLint
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.missclaneousFees
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.Dashboard.DashBoardUtils.DashUtils
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.CompoundingFee.ComPayment.ComPaymentTaxActivity
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPModel.MFPRequestModel
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPRepository.MFPRepository
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPService.MFPFactoryService
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPService.MFPService
import com.nic.mparivahan.VahanServices.MiscellaneousFeePayment.MFPViewModel.MFPViewModel
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.MISELL_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanPaymentModel.BeforePayReq
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanView.VahanVehicleDetailsService
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityMiscellaneousFeePaymentBinding

class MiscellaneousFeePayment : AppCompatActivity() {
    lateinit var binding: ActivityMiscellaneousFeePaymentBinding
    lateinit var mfpSaveToDraftViewModel: MFPViewModel
    lateinit var mfpSaveToDraftService: MFPService
    lateinit var viewModel: VahanProViewModle
    lateinit var languageKeySession: LanguageKeySession
    lateinit var pDialog: ProgressDialog
    lateinit var retrofitService: VahanProService
    lateinit var rc_number:String
    lateinit var officeCode:String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false
    var feeAmount:Double=0.0
    var fineAmount:Double=0.0
    var totalAmount:Double=0.0

    override fun onBackPressed()
    {
        //super.onBackPressed()

        VUtility.exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )

    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN)
        {
            if (keyCode == KeyEvent.KEYCODE_BACK)
            {
                VUtility.exitAppPopUp(
                    this,
                    languageKeySession.getPrefsData(
                        LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                        this.getString(R.string.are_you_sure_you_want_to_leave)
                    )
                )

                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // setContentView(R.layout.activity_miscellaneous_fee_payment)
        binding = ActivityMiscellaneousFeePaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)
        mfpSaveToDraftService = MFPService.getInstance(this)
        languageKeySession = LanguageKeySession(this)

        pDialog = ProgressDialog(this)
        pDialog.setMessage(languageKeySession.getPrefsData(
            LanguageConstants.label_challan_please_wait, this.getString(
                R.string.loading_msg
            )
        ))
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)
        missclaneousFees(this,binding)
        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails


        retrofitService =  VahanProService.getInstance(this)
        viewModel = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService)))[VahanProViewModle::class.java]

        val session = VahanSession(this)
        binding.topHolder.vahanServiceLable.text = VContant.displayServiceName(this, session)

        binding.topHolder.mvvmBack.setOnClickListener {

            VUtility.exitAppPopUp(
                this, languageKeySession.getPrefsData(
                    LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE, this.getString(
                        R.string.are_you_sure_you_want_to_leave
                    )
                )
            )

        }

        binding.vehicleNumberTv.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        )+" "+rc_number

        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details")
        binding.vehicleView.paintFlags = binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        binding.vehicleView.setOnClickListener {
            val intent = Intent(this, VahanVehicleDetailsService::class.java)
            intent.putExtra("RC", rc_number)
            intent.putExtra("RcDetails", rcdetails)
            intent.putExtra(VContant.NEXGEN_isFACELESS, isFaceless);
            intent?.putExtra(VContant.NEXGEN_addahar_name, aadhar_name);
            intent?.putExtra(VContant.NEXGEN_addahar_address, aadhar_address);
            startActivity(intent)
        }

        mfpSaveToDraftViewModel= ViewModelProvider(this, MFPFactoryService(
            MFPRepository(mfpSaveToDraftService)))[MFPViewModel::class.java]
        viewModel = ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService)))[VahanProViewModle::class.java]


        binding.btnSubmit.setOnClickListener {

            if (binding.feeAmount.text.length < 2) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_FEE_AMOUNT, this.getString(
                            R.string.please_enter_fee_amount
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else if (binding.fineAmount.text.length < 2) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_FINE_AMOUNT, this.getString(
                            R.string.please_enter_fine_amount
                        )
                    ), Toast.LENGTH_LONG
                ).show()

            } else if (binding.totalAmount.text.length < 2) {
                Toast.makeText(
                    this, languageKeySession.getPrefsData(
                        LanguageConstants.PLEASE_ENTER_TOTAL_AMOUNT, this.getString(
                            R.string.please_enter_total_amount
                        )
                    ), Toast.LENGTH_LONG
                ).show()
            } else {
                try {
                    pDialog.show()
                    val saveToDraft = MFPRequestModel(
                        "",
                        binding.totalAmount.text.toString().toDouble(),
                        off_code.toInt(),
                        MISELL_PURPOSE_CODE.toInt(),
                        rc_number,
                        rcdetails.state_cd.toString()
                    )
                    mfpSaveToDraftViewModel.mfpSaveToDraft(saveToDraft)

                } catch (e: Exception) {
                    e.printStackTrace()
                }

            }
        }

        mfpSaveToDraftViewModel.mfpSavetoDraftSuccess.observe(this) {

            if (!DashUtils.is_Null(it.data?.applNo))
            {
                val feedraft = MFPRequestModel(it.data?.applNo,binding.totalAmount.text.toString().toDouble(),
                    it.data?.offCd!!.toInt(),it.data.purCd,it.data.regnNo.toString(),it.data.stateCd.toString())
                val vahanSession = VahanSession(this)
                if(isFaceless)
                {
                    val gson = Gson()
                    val paymentRequest = BeforePayReq("A",it.data?.applNo.toString(), null, 22, null, "", "", null , null , 0, "", 1, "", "", null, off_code, Contstant.getCurrenTime(), "", "", MISELL_PURPOSE_CODE, "", "", 0.0, 0, rc_number, rcdetails.state_cd.toString(), "", "", "", rcdetails.rc_vh_class_cd?.toInt(),null,null,null,null,null,null,vahanSession.getAadharTran(),null,feedraft)
                    viewModel.getBeforePaymentString(this,gson.toJson(paymentRequest).toString())
                }
                else
                {
                    val gson = Gson()
                    val paymentRequest = BeforePayReq("M",it.data?.applNo.toString(), null, 22, null, "", "", null , null , 0, "", 1, "", "", null, off_code, Contstant.getCurrenTime(), "", "", MISELL_PURPOSE_CODE, "", "", 0.0, 0, rc_number, rcdetails.state_cd.toString(), "", "", "", rcdetails.rc_vh_class_cd?.toInt(),null,null,null,null,null,null,vahanSession.getAadharTran(),null,feedraft)
                    viewModel.getBeforePaymentString(this,gson.toJson(paymentRequest).toString())
                }
            }
            else
            {
                pDialog.dismiss()
                VContant.validate(this,it.apiMessage?.developerMessage)
            }
        }

        mfpSaveToDraftViewModel.mfpSavetoDraftError.observe(this){

            pDialog.dismiss()
        }


        viewModel.PaymentBeforeLiveData.observe(this) {

            pDialog.dismiss()
            if (!it.returnUrl.isNullOrEmpty()) {
                try {
                    val int_payment = Intent(this, ComPaymentTaxActivity::class.java)
                    int_payment.putExtra("url", it.returnUrl)
                    int_payment.putExtra("ServiceName", "Miscellaneous Fee Payment")
                    startActivity(int_payment)
                    finish()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }

        viewModel.PaymentBeforeLiveDataError.observe(this) {
            pDialog.dismiss()
            if (it.equals("Error")) {
                VContant.validate(
                    this,
                    getString(R.string.service_unavable_please_try)
                )

            } else {
                VContant.validate(this, it.toString())
            }

        }

        binding.feeAmount.addTextChangedListener (object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

                if(binding.feeAmount.text.toString().isNotEmpty() && binding.fineAmount.text.toString().isNotEmpty()) {
                    feeAmount = binding.feeAmount.text.toString().toDouble()
                    fineAmount = binding.fineAmount.text.toString().toDouble()
                    totalAmount = feeAmount + fineAmount
                    binding.totalAmount.text = totalAmount.toString()
                }
                else if(binding.feeAmount.text.toString().isEmpty() && binding.fineAmount.text.toString().isNotEmpty()){
                    feeAmount = 0.0
                    fineAmount = binding.fineAmount.text.toString().toDouble()
                    totalAmount = feeAmount + fineAmount
                    binding.totalAmount.text = totalAmount.toString()
                }
                else if(binding.feeAmount.text.toString().isEmpty() && binding.fineAmount.text.toString().isEmpty()){
                    feeAmount = 0.0
                    fineAmount = 0.0
                    totalAmount = feeAmount + fineAmount
                    binding.totalAmount.text = totalAmount.toString()
                }
                else if(binding.feeAmount.text.toString().isNotEmpty() && binding.fineAmount.text.toString().isEmpty()){
                    feeAmount = binding.feeAmount.text.toString().toDouble()
                    fineAmount = 0.0
                    totalAmount = feeAmount + fineAmount
                    binding.totalAmount.text = totalAmount.toString()
                }
            }
            override fun afterTextChanged(s: Editable?) {
            }
        })
        binding.fineAmount.addTextChangedListener(object :TextWatcher{
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

                if(binding.fineAmount.text.toString().isNotEmpty() && binding.feeAmount.text.toString().isNotEmpty()) {

                    feeAmount = binding.feeAmount.text.toString().toDouble()
                    fineAmount = binding.fineAmount.text.toString().toDouble()
                    totalAmount = feeAmount + fineAmount
                    binding.totalAmount.text = totalAmount.toString()
                }
                else if(binding.feeAmount.text.toString().isNotEmpty() && binding.fineAmount.text.toString().isEmpty()){
                    feeAmount = binding.feeAmount.text.toString().toDouble()
                    fineAmount = 0.0
                    totalAmount = feeAmount + fineAmount
                    binding.totalAmount.text = totalAmount.toString()
                }
                else if(binding.feeAmount.text.toString().isEmpty() && binding.fineAmount.text.toString().isEmpty()){
                    feeAmount = 0.0
                    fineAmount = 0.0
                    totalAmount = feeAmount + fineAmount
                    binding.totalAmount.text = totalAmount.toString()
                }
                else if(binding.feeAmount.text.toString().isEmpty() && binding.fineAmount.text.toString().isNotEmpty()){
                    feeAmount = 0.0
                    fineAmount = binding.fineAmount.text.toString().toDouble()
                    totalAmount = feeAmount + fineAmount
                    binding.totalAmount.text = totalAmount.toString()
                }
            }

            override fun afterTextChanged(s: Editable?)
            {


            }

        })

    }
}