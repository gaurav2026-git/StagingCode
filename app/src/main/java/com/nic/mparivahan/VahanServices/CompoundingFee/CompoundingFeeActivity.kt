package com.nic.mparivahan.VahanServices.CompoundingFee

import android.annotation.SuppressLint
import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.view.KeyEvent
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Conts.Contstant
import com.nic.mparivahan.Conts.LanguageChange.Companion.compoundingFees
import com.nic.mparivahan.Conts.LanguageConstants
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.LanguageKeySession
import com.nic.mparivahan.Session.VahanSession
import com.nic.mparivahan.VahanServices.CompoundingFee.ComModle.ComFactory
import com.nic.mparivahan.VahanServices.CompoundingFee.ComModle.ComRespository
import com.nic.mparivahan.VahanServices.CompoundingFee.ComModle.ComViewModle
import com.nic.mparivahan.VahanServices.CompoundingFee.ComPayment.ComPaymentTaxActivity
import com.nic.mparivahan.VahanServices.CompoundingFee.CompoundModel.BeforePayForCompoundFee
import com.nic.mparivahan.VahanServices.CompoundingFee.CompoundModel.CompoundRequest
import com.nic.mparivahan.VahanServices.VahanConst.VContant
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.VAHAN_COMPOUNDFEE_OTHER_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.VAHAN_COMPOUNDFEE_PURPOSE_CODE
import com.nic.mparivahan.VahanServices.VahanConst.VContant.Companion.validate
import com.nic.mparivahan.VahanServices.VahanModel.NrvDetails
import com.nic.mparivahan.VahanServices.VahanRespository.VahanProRespository
import com.nic.mparivahan.VahanServices.VahanService.VahanProService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility.Companion.exitAppPopUp
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanProViewModle
import com.nic.mparivahan.databinding.ActivityCompoundingFee2Binding
import com.nic.mparivahan.dlservices.utilities.Utility

class CompoundingFeeActivity : AppCompatActivity() {
    lateinit var viewModel: VahanProViewModle
    lateinit var compoundViewModel: ComViewModle

    lateinit var retrofitService: VahanProService
    lateinit var feeService: CompoundFeeServices

    lateinit var pDialog: ProgressDialog
    lateinit var languageKeySession: LanguageKeySession
    lateinit var binding: ActivityCompoundingFee2Binding

    lateinit var rc_number: String
    lateinit var rcdetails: NrvDetails
    lateinit var off_code: String
    lateinit var aadhar_name: String
    lateinit var aadhar_address: String
    var isFaceless: Boolean = false

    override fun onBackPressed() {
        exitAppPopUp(
            this,
            languageKeySession.getPrefsData(
                LanguageConstants.ARE_YOU_SURE_YOU_WANT_TO_LEAVE,
                this.getString(R.string.are_you_sure_you_want_to_leave)
            )
        )
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
        if (event.action == KeyEvent.ACTION_DOWN) {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                exitAppPopUp(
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
        setContentView(R.layout.activity_compounding_fee2)
        binding = ActivityCompoundingFee2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        retrofitService = VahanProService.getInstance(this)
        feeService = CompoundFeeServices.getInstance(this)
        compoundingFees(this, binding)
        viewModel =
            ViewModelProvider(this, VahanProViewFactory(VahanProRespository(retrofitService))).get(
                VahanProViewModle::class.java
            )

        compoundViewModel = ViewModelProvider(
            this,
            ComFactory(ComRespository(feeService))
        )[ComViewModle::class.java]
        languageKeySession = LanguageKeySession(this)

        off_code = intent.getStringExtra("off_code").toString()
        isFaceless = intent.getBooleanExtra(VContant.NEXGEN_isFACELESS, false)
        aadhar_name = intent.getStringExtra(VContant.NEXGEN_addahar_name).toString()
        aadhar_address = intent.getStringExtra(VContant.NEXGEN_addahar_address).toString()
        rc_number = intent.getStringExtra("RC").toString()
        rcdetails = intent.getSerializableExtra("RcDetails") as NrvDetails

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)

        binding.applicationStatusHeader.vahanServiceLable.text = languageKeySession.getPrefsData(
            LanguageConstants.comp_FeePayment,
            getString(R.string.compoundFee)
        )


        binding.vehicleNumber.text = languageKeySession.getPrefsData(
            LanguageConstants.VEHICLE_NO2,
            "Vehicle No.:"
        ) + " " + rc_number
        //   binding.applicationStatusHeader.vahanServiceLable.text = LanguageChange.changeMultiLang(this,service_name.toString())
        binding.vehicleView.text = languageKeySession.getPrefsData(
            LanguageConstants.VIEW_VEHICLE_DETAILS,
            "View Vehicle Details"
        )
        binding.vehicleView.setPaintFlags(binding.vehicleView.paintFlags or Paint.UNDERLINE_TEXT_FLAG)
        try {
            pDialog.show()
            binding.paynow.isEnabled = false
            binding.paynow.alpha = .5f
            if (rcdetails.state_cd.toString().equals("DL", ignoreCase = true)) {
                viewModel.getfeesdetails(
                    this,
                    rc_number,
                    rcdetails.state_cd.toString(),
                    VAHAN_COMPOUNDFEE_PURPOSE_CODE.trim()
                )
            } else {
                viewModel.getfeesdetails(
                    this,
                    rc_number,
                    rcdetails.state_cd.toString(),
                    VAHAN_COMPOUNDFEE_OTHER_PURPOSE_CODE.trim()
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        viewModel.feesModleLiveData.observe(this) {
            pDialog.dismiss()
            try {
                binding.feeAmount.text = it[0].feeAmount.toString()
                binding.fineAmountTxt.text = it[0].fineAmount.toString()
                binding.totalAmountTxt.text = it[0].totalAmount.toString()
                binding.paynow.isEnabled = true
                binding.paynow.alpha = 1.0f
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        viewModel.feesModleLiveData_Error.observe(this) {

            pDialog.dismiss()
            //  validation_pop_up(this,"Unable to get the fee details, Please try after some time!")
        }

//Click Event for Paynow -->
        binding.paynow.setOnClickListener {
            if (binding.totalAmountTxt.text.length == 0) {

            } else {
                try {
                    pDialog.show()
                    if (rcdetails.state_cd.equals("DL", true)) {
                        val request = CompoundRequest(
                            " ",
                            binding.totalAmountTxt.text.toString().toDouble(),
                            rcdetails.rc_off_cd!!.toInt(),
                            VAHAN_COMPOUNDFEE_PURPOSE_CODE.toInt(),
                            rc_number,
                            "DL"
                        )
                        val gson = Gson()
                        compoundViewModel.compoundfeedl(gson.toJson(request))
                    } else {
                        val request = CompoundRequest(
                            " ",
                            binding.totalAmountTxt.text.toString().toDouble(),
                            rcdetails.rc_off_cd!!.toInt(),
                            VAHAN_COMPOUNDFEE_OTHER_PURPOSE_CODE.toInt(),
                            rc_number,
                            "DL"
                        )
                        val gson = Gson()
                        compoundViewModel.compoundfeeothers(gson.toJson(request))
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }

        compoundViewModel.comLiveData.observe(this) {
            if (Utility.isNotNullEmpty(it.data?.applNo)) {
                val purpose_code: String
                if (rcdetails.state_cd.equals("DL", true)) {
                    purpose_code = VAHAN_COMPOUNDFEE_PURPOSE_CODE
                } else {
                    purpose_code = VAHAN_COMPOUNDFEE_OTHER_PURPOSE_CODE
                }
                val vahanSession = VahanSession(this)

                if (binding.totalAmountTxt.text.length > 0) {
                    val gson = Gson()
                    val requestMisliness = it.data?.copy(
                        applNo = null,
                        feeCharge = (binding.totalAmountTxt.text.toString().toDouble()
                            .toInt()).toString(),
                        stateCode = "DL",
                        purposeCode = purpose_code,
                        regnNo = rc_number,
                        officeCode = rcdetails.rc_off_cd,
                        feesList = null
                    )
                    if (isFaceless) {
                        val paymentRequest = BeforePayForCompoundFee(
                            "",
                            false,
                            "A",
                            it.data?.applNo.toString(),
                            null,
                            0,
                            null,
                            "",
                            "",
                            null,
                            null,
                            0,
                            "",
                            1,
                            "",
                            "",
                            null,
                            off_code,
                            Contstant.getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0,
                            0,
                            rc_number,
                            "DL",
                            "DL",
                            "String",
                            "",
                            rcdetails.rc_vh_class_cd?.toString(),
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            vahanSession.getAadharTran(),
                            null,
                            requestMisliness,
                            null,
                            true,
                            0
                        )
                        viewModel.getBeforePaymentString(
                            this,
                            gson.toJson(paymentRequest).toString()
                        )
                    } else {
                        val paymentRequest = BeforePayForCompoundFee(
                            "",
                            false,
                            "M",
                            it.data?.applNo.toString(),
                            null,
                            0,
                            null,
                            "",
                            "",
                            null,
                            null,
                            0,
                            "",
                            1,
                            "",
                            "",
                            null,
                            off_code,
                            Contstant.getCurrenTime(),
                            "",
                            "",
                            purpose_code,
                            "",
                            "",
                            0,
                            0,
                            rc_number,
                            "DL",
                            "DL",
                            "String",
                            "",
                            rcdetails.rc_vh_class_cd?.toString(),
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            "",
                            null,
                            requestMisliness,
                            null,
                            true,
                            0
                        )
                        viewModel.getBeforePaymentString(
                            this,
                            gson.toJson(paymentRequest).toString()
                        )
                    }
                }
            } else {
                pDialog.dismiss()
                VUtility.ValidationDiloge(this, it.apiMessage?.message.toString())
            }

        }
        compoundViewModel.comLiveDataError.observe(this) {

            pDialog.dismiss()

        }


        viewModel.PaymentBeforeLiveData.observe(this) {

            pDialog.dismiss()
            if (!it.returnUrl.isNullOrEmpty()) {
                try {
                    val int_payment = Intent(this, ComPaymentTaxActivity::class.java)
                    int_payment.putExtra("url", it.returnUrl)
                    int_payment.putExtra("ServiceName", getString(R.string.compoundFee))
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
                validate(
                    this,
                    getString(R.string.service_unavable_please_try)
                )

            } else {
                validate(this, it.toString())
            }

        }
    }
}