package com.nic.mparivahan.VahanServices.VahanApplicationStatus

import android.annotation.SuppressLint
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.nic.mparivahan.Dashboard.ui.DashBoard
import com.nic.mparivahan.R
import com.nic.mparivahan.Session.UserSessionManager
import com.nic.mparivahan.VahanServices.VahanModel.ModifiedListOfDisposeApplModel
import com.nic.mparivahan.VahanServices.VahanRespository.ApplicationRepository
import com.nic.mparivahan.VahanServices.VahanService.ApplicationService
import com.nic.mparivahan.VahanServices.VahanUtils.VUtility
import com.nic.mparivahan.VahanServices.VahanViewModel.ApplViewModel
import com.nic.mparivahan.VahanServices.VahanViewModel.VahanApplViewFactory
import com.nic.mparivahan.databinding.LayoutApplicationOtpVerifyVahanServicesBinding

class VahanWithdrawOtpVerify : AppCompatActivity() {

    private lateinit var binding: LayoutApplicationOtpVerifyVahanServicesBinding
    private var applNo: String = ""
    private var chassisNo: String = ""
    private var engineNo: String = ""
    private var regNo: String = ""
    private var mobileNo: String = ""
    private var otp: Int = 0
    private var ownerName: String = ""
    private var stateCd: String = ""

    private lateinit var viewModel: ApplViewModel
    private lateinit var retrofitService: ApplicationService

    lateinit var pDialog: ProgressDialog

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout_application_otp_verify_vahan_services)
        binding = LayoutApplicationOtpVerifyVahanServicesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        retrofitService = ApplicationService.getInstance(this)

        if (intent != null) {
            applNo = intent.getStringExtra("applicationNo")!!
            chassisNo = intent.getStringExtra("chassisNo")!!
            engineNo = intent.getStringExtra("engineNo")!!
            regNo = intent.getStringExtra("regNo")!!
            mobileNo = intent.getStringExtra("mobileNo")!!
            otp = intent.getIntExtra("otp", 0)
            ownerName = intent.getStringExtra("ownerName")!!
            stateCd = intent.getStringExtra("stateCd")!!
        }

        pDialog = ProgressDialog(this)
        pDialog.setMessage("Please wait...")
        pDialog.setCancelable(false)
        pDialog.setCanceledOnTouchOutside(false)


        initUI()

        viewModel.appDisposeOtpSuccessModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            otp = it.recordId
            pop_up_msg(this, "We have resent the OTP to your Mobile Number")


        }

        viewModel.appDisposeOtpErrorModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
        }

        viewModel.appDisposeVerifySuccessModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            try {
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
            }catch (e: Exception){
                e.printStackTrace()
                pop_up_msg(this, getString(R.string.service_unavable_please_try))
            }
        }

        viewModel.appDisposeVerifyErrorModel.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            if (!it.equals("Error")) {
                pop_up_msg(this, it)
            } else {
                pop_up_msg(this, "No Online application is available for withdrawal.")
            }
        }

        viewModel.otpVerifyResult.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            try {
                if (it.statusCode.equals("AL001", ignoreCase = true)) {
                    pDialog.show()
                    viewModel.verifyOtp(this,regNo, applNo, binding.etOtp.text.toString())
                } else {
                    pop_up_msg(this, it.statusDesc)
                }
            } catch (error: Exception) {
                pop_up_msg(this, "Unable to Verify the OTP, Please try after some time")

            }

        }

        viewModel.otpVerifyError.observe(this) {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }
            pop_up_msg(this, "Unable to Verify the OTP, Please try after some time")

        }

    }

    @SuppressLint("SetTextI18n")
    private fun initUI() {
        binding.idLayoutTitle.text = "Dispose Application"
        binding.applicationStatusHeader.vahanServiceLable.text = "Dispose Application"
        viewModel = ViewModelProvider(
            this,
            VahanApplViewFactory(ApplicationRepository(retrofitService))
        ).get(ApplViewModel::class.java)

        if (applNo.isNotEmpty()) {
            binding.txtApplicationNoValue.text = applNo
        }

        if (chassisNo.isNotEmpty()) {
            binding.txtChassisNoValue.text = "xxxxxxx$chassisNo"
        }

        if (regNo.isNotEmpty()) {
            binding.txtEngineNoValue.text = regNo
        }

        try {
            val strPattern = "\\d(?=\\d{4})"
            var mobile_Sec = ""

            for (phoneNumber in mobileNo) {
                mobile_Sec =
                    mobileNo.replace("[^0-9]".toRegex(), "").replace(strPattern.toRegex(), "X")
            }

            binding.defaultOtpTv.text = "OTP has been sent to your mobile \n+91 $mobile_Sec"
        } catch (e: Exception) {
            e.printStackTrace()
        }

        binding.applicationStatusHeader.nexGenHolder.setOnClickListener { openHomeActivity() }

        binding.applicationStatusHeader.mvvmBack.setOnClickListener { onBackPressed() }


        binding.btnCancel.setOnClickListener { finish() }

        binding.btnVerify.setOnClickListener {
            if (binding.etOtp.text?.isNotEmpty()!!) {
                if (pDialog.isShowing) {
                    pDialog.dismiss()
                }

                if (binding.etOtp.text.toString().length < 4) {
                    pop_up_msg(this, "Please enter the valid OTP")

                } else {
                    pDialog.show()
                    viewModel.otpVerification(this,binding.etOtp.text.toString(), otp.toString())

                }


            } else {
                pop_up_msg(this, "Please enter the valid OTP")
            }

        }

        binding.txtResendOtp.setOnClickListener {
            if (pDialog.isShowing) {
                pDialog.dismiss()
            }

            pDialog.show()
            val session = UserSessionManager(this)
            viewModel.getMobileOtp(this,mobileNo, session.getID())
        }

        binding.showPassword.setOnClickListener {

            if (binding.etOtp.transformationMethod.equals(PasswordTransformationMethod.getInstance())) {
                binding.showPassword.setImageResource(R.drawable.pass_visible);
                binding.etOtp.transformationMethod = HideReturnsTransformationMethod.getInstance();
            } else {
                binding.showPassword.setImageResource(R.drawable.mvvm_visibility);
                binding.etOtp.transformationMethod = PasswordTransformationMethod.getInstance();

            }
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