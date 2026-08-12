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
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationOtpRepository
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import com.nic.mparivahan.VahanServices.VahanService.ApplicationServiceOtp
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplOtpViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplOtpViewFactory
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplViewFactory
import com.nic.mparivahan.databinding.LayoutApplicationOtpVerifyVahanServicesBinding


class VahanApplicationOtpVerify : AppCompatActivity() {

    private lateinit var binding: LayoutApplicationOtpVerifyVahanServicesBinding
    private var applNo: String = ""
    private var chassisNo: String = ""
    private var engineNo: String = ""
    private var regNo: String = ""
    private var mobileNo: String = ""
    private var otp: String = ""
    private var ownerName: String = ""
    private var stateCd: String = ""
    private var params: String = ""
    private var otpId: String = ""

    private lateinit var viewModel: ApplViewModel
    private lateinit  var retrofitService : ApplicationService

    private lateinit var otpViewModel: ApplOtpViewModel
    private lateinit  var otpRetrofitService:ApplicationServiceOtp

    lateinit var pDialog: ProgressDialog

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_application_otp_verify_vahan_services)
        binding = LayoutApplicationOtpVerifyVahanServicesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        retrofitService =   ApplicationService.getInstance(this)
        otpRetrofitService = ApplicationServiceOtp.getInstance(this)
        if (intent != null) {
            applNo = intent.getStringExtra("applicationNo")!!
            chassisNo = intent.getStringExtra("chassisNo")!!
            engineNo = intent.getStringExtra("engineNo")!!
            regNo = intent.getStringExtra("regNo")!!
            mobileNo = intent.getStringExtra("mobileNo")!!
            //otp = intent.getStringExtra("otp")!!
            ownerName = intent.getStringExtra("ownerName")!!
            stateCd = intent.getStringExtra("stateCd")!!
            params = intent.getStringExtra("Param")!!
            otpId = intent.getStringExtra("otpId")!!
        }

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        initUI()


        /* viewModel.appDisposeVerifySuccessModel.observe(this) {
             if (pDialog.isShowing) {
                 pDialog.dismiss()
             }

             var modelClass: ModifiedListOfDisposeApplModel
             val addArrayList: ArrayList<ModifiedListOfDisposeApplModel> = ArrayList()
             var transactionDate = ""
             for (i in it.indices) {
                 modelClass = ModifiedListOfDisposeApplModel(
                     it[i].transaction_no,
                     it[i].pur_cd,
                     it[i].regn_no,
                     it[i].application_status,
                     it[i].request_dt,
                     it[i].state_cd,
                     it[i].off_cd,
                     it[i].descr
                 )
                 addArrayList.addAll(listOf(modelClass))
                 transactionDate = it[i].request_dt
             }
             val intent = Intent(this, VahanWithdrawTransactionApplied::class.java)
             intent.putExtra("arrayList", addArrayList)
             intent.putExtra("applicationNo", applNo)
             intent.putExtra("ownerName", ownerName)
             intent.putExtra("stateCd", stateCd)
             intent.putExtra("regNo", regNo)
             intent.putExtra("transactionDate", transactionDate)
             startActivity(intent)
             finish()
         }
 */

        otpViewModel.getResendOtpResponse.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            try {
                when {
                    it.statusCode.equals("AL001", ignoreCase = true) -> {
                        pop_up_msg(this, "We have resent the OTP to your Mobile Number")
                    }
                    it.statusCode.equals("AL002", ignoreCase = true) -> {
                        pop_up_msg(this, it.statusDesc)
                    }
                    else -> {
                        pop_up_msg(this, it.statusDesc)

                    }
                }

            } catch (error: Exception) {
                pop_up_msg(this, "Unable to resent the OTP, Please try after some time")
            }

        }

        otpViewModel.getResendOtpError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            pop_up_msg(this, "Unable to resent the OTP, Please try after some time")
        }

        otpViewModel.otpVerifyResult.observe(this) {
            /*if (pDialog.isShowing) {
                pDialog.dismiss()
            }*/

            if (it.statusCode.equals("AL001", ignoreCase = true)) {
                callApplStatusApi(applNo, stateCd)
            } else {
                pop_up_msg(this, it.statusDesc)
            }
        }

        otpViewModel.otpVerifyError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            pop_up_msg(this, "Unable to Verify the OTP, Please try after some time")
        }

        otpViewModel.applStatusResponseSuccess.observe(this) {
            if (pDialog.isShowing){
                pDialog.dismiss()
            }
          //  Log.e("Application Status",it.toString())
            if (it.transList.size>0 ){
                val intent = Intent(this, VahanApplicationTransactionStatus::class.java)
                intent.putExtra("transList", Gson().toJson(it.transList))
                intent.putExtra("applicationNo", applNo)
                intent.putExtra("ownerName", ownerName)
                intent.putExtra("stateCd", stateCd)
                intent.putExtra("regNo", regNo)
                startActivity(intent)
                finish()
            }else {
                pop_up_msg(this, "No application status found for this application no.")
            }
        }

        otpViewModel.applStatusError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            pop_up_msg(this, "No application status found for this application no.")
        }
    }

    private fun callApplStatusApi(applNo: String, stateCd: String) {
        otpViewModel.getApplicationStatus(this,applNo, stateCd)
    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        viewModel = ViewModelProvider(
            this,
            VahanApplViewFactory(ApplicationRepository(retrofitService))
        ).get(ApplViewModel::class.java)

        otpViewModel = ViewModelProvider(
            this,
            VahanApplOtpViewFactory(ApplicationOtpRepository(otpRetrofitService))
        ).get(ApplOtpViewModel::class.java)


        if (applNo.isNotEmpty()) {
            binding.txtApplicationNoValue.text = applNo
        }

        if (chassisNo.isNotEmpty()) {
            binding.txtChassisNoValue.text = chassisNo
        }

        if (regNo.isNotEmpty()) {
            binding.txtEngineNoValue.text = regNo
        }

        if (params.isNotEmpty()) {
            binding.defaultOtpTv.text = params
            // binding.defaultOtpTv.text = "Dear User, Your OTP is $otp for mParivahan. Thanks, mParivahan Team"
        }

        binding.applicationStatusHeader.nexGenHolder.setOnClickListener { openHomeActivity() }

        binding.applicationStatusHeader.mvvmBack.setOnClickListener { onBackPressed() }


        binding.btnCancel.setOnClickListener { finish() }

        binding.btnVerify.setOnClickListener {
            if (binding.etOtp.text?.isNotEmpty()!!) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

                pDialog.show()
                otpViewModel.otpVerification(this,binding.etOtp.text.toString().trim(), otpId)
            } else {
                pop_up_msg(this, "Please enter the OTP")
            }

        }


        binding.txtResendOtp.setOnClickListener {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            pDialog.show()
            otpViewModel.getOtpResend(this,otpId)
        }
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

    private fun openHomeActivity() {
        val intent = Intent(this, DashBoard::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }

    override fun onBackPressed() {
        VUtility.exitAppPopUp(this, "Are you sure you want to leave?")

    }
}